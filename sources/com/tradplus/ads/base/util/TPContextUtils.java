package com.tradplus.ads.base.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TPContextUtils {
    private static TPContextUtils instance;
    private List<Activity> activities;
    private boolean isApplicationContext;
    private boolean isRefreshActivity;
    private Context mApplicationContext;

    public TPContextUtils(Context r2) {
        this.isRefreshActivity = false;
        init(r2);
    }

    static /* synthetic */ List access$000(TPContextUtils r0) {
        return r0.activities;
    }

    static /* synthetic */ boolean access$100(TPContextUtils r0) {
        return r0.isRefreshActivity;
    }

    static /* synthetic */ Context access$200(TPContextUtils r0) {
        return r0.mApplicationContext;
    }

    public static TPContextUtils getInstance(Context r1) {
        if (instance != null) goto L6;
        instance = new TPContextUtils(r1);
    L6:
        return instance;
    }

    private void init(Context r2) {
        this.mApplicationContext = r2.getApplicationContext();
        startTopActivity(r2);
    }

    private void startTopActivity(Context r3) {
        ArrayList r0 = new ArrayList();
        this.activities = r0;
        if ((r3 instanceof Activity) == false) goto L5;
        r0.add((Activity) r3);
    L5:
        Context r4 = this.mApplicationContext;
        if ((r4 instanceof Application) == false) goto L9;
        this.isApplicationContext = true;
        ((Application) r4).registerActivityLifecycleCallbacks(new AnonymousClass1(this));
        return;
    }

    public Context compareContext(Context r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof Activity) == false) goto L8;
        return r3;
    L8:
        List<Activity> r4 = this.activities;
        if (r4 != null) goto L11;
    L14:
        return null;
    L11:
        if (r4.size() <= 0) goto L14;
        return this.activities.get(0);
    }

    public boolean compareContextWithApplication(Context r1) {
        if ((r1 instanceof Application) == false) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isApplicationContext() {
        return this.isApplicationContext;
    }

    public void setApplicationContext(boolean r1) {
        this.isApplicationContext = r1;
    }

    public void setRefreshActivity(boolean r1) {
        this.isRefreshActivity = r1;
    }
}
