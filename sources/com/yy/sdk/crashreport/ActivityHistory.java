package com.yy.sdk.crashreport;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final enum ActivityHistory extends Enum<ActivityHistory> {
    private static final /* synthetic */ ActivityHistory[] $VALUES = null;
    public static final ActivityHistory INSTANCE = null;
    private int count;
    private final List<String> mHistory;
    private int mLastTrimLevel;

    class a implements Application.ActivityLifecycleCallbacks {
        final /* synthetic */ ActivityHistory a;

        a(ActivityHistory r1) {
            this.a = r1;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r1, Bundle r2) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity r2) {
            ActivityHistory.access$100(this.a, r2);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity r1) {
            ActivityHistory.access$008(this.a);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity r1) {
            ActivityHistory.access$010(this.a);
        }
    }

    class b implements ComponentCallbacks2 {
        final /* synthetic */ ActivityHistory a;

        b(ActivityHistory r1) {
            this.a = r1;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration r1) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            f.b("History", "low memory");
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int r3) {
            f.b("History", "trim level: " + r3);
            ActivityHistory.access$202(this.a, r3);
            if (r3 != 20) goto L6;
            this.a.addRecord("BACKGROUND");
            return;
        }
    }

    static {
        ActivityHistory r0 = new ActivityHistory("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new ActivityHistory[]{r0};
    }

    private ActivityHistory(String r1, int r2) {
        super(r1, r2);
        this.mHistory = new ArrayList();
        this.mLastTrimLevel = 0;
        this.count = 0;
    }

    static /* synthetic */ int access$008(ActivityHistory r2) {
        int r0 = r2.count;
        r2.count = r0 + 1;
        return r0;
    }

    static /* synthetic */ int access$010(ActivityHistory r2) {
        int r0 = r2.count;
        r2.count = r0 - 1;
        return r0;
    }

    static /* synthetic */ void access$100(ActivityHistory r0, Activity r1) {
        r0.addRecord(r1);
    }

    static /* synthetic */ int access$202(ActivityHistory r0, int r1) {
        r0.mLastTrimLevel = r1;
        return r1;
    }

    private void addRecord(Activity r1) {
        addRecord(r1.getClass().getSimpleName());
    }

    private boolean isBackgroundAction(String r2) {
        return r2.startsWith("BACKGROUND:");
    }

    public static ActivityHistory valueOf(String r1) {
        return (ActivityHistory) Enum.valueOf(ActivityHistory.class, r1);
    }

    public static ActivityHistory[] values() {
        return (ActivityHistory[]) $VALUES.clone();
    }

    public void addRecord(String r4) {
        this.mHistory.add(r4 + ":" + System.currentTimeMillis());
        if (this.mHistory.size() <= 15) goto L6;
        this.mHistory.remove(0);
        return;
    }

    public String getHistory() {
        String r0 = "";
        List<String> r1 = this.mHistory;
        monitor-enter(r1);
        int r2 = this.mHistory.size() - 1;     // Catch: Throwable -> L14
    L5:
        if (r2 < 0) goto L9;
        String r3 = this.mHistory.get(r2);     // Catch: Throwable -> L14
        if ((r0.length() + r3.length()) > 500) goto L9;
        r0 = r3 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + r0;     // Catch: Throwable -> L14
        r2 = r2 - 1;     // Catch: Throwable -> L14
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L14
        if (r0.endsWith(HiAnalyticsConstant.REPORT_VAL_SEPARATOR) == true) goto L13;
        return r0;
    L13:
        return r0.substring(0, r0.length() - 1);
    L14:
        th = move-exception;
        throw th;
    }

    public int getLastTrimLevel() {
        return this.mLastTrimLevel;
    }

    public void init(Context r3) {
        if ((r3 instanceof Application) == false) goto L6;
        ((Application) r3).registerActivityLifecycleCallbacks(new a(this));
        r3.registerComponentCallbacks(new b(this));
        return;
    }

    public boolean isForeground() {
        if (this.count != 0) goto L6;
        return false;
    L6:
        return true;
    }
}
