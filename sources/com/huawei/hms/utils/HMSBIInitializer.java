package com.huawei.hms.utils;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.huawei.hianalytics.process.HiAnalyticsConfig;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.hms.framework.network.grs.IQueryUrlCallBack;
import com.huawei.hms.hatool.HmsHiAnalyticsUtils;
import com.huawei.hms.stats.c;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class HMSBIInitializer {
    public static final Object d = null;
    public static HMSBIInitializer e;
    public static HiAnalyticsInstance f;
    public final Context a;
    public AtomicBoolean b;
    public boolean c;

    public class a implements IQueryUrlCallBack {
        public final /* synthetic */ HMSBIInitializer a;

        public a(HMSBIInitializer r1) {
            this.a = r1;
        }

        @Override // com.huawei.hms.framework.network.grs.IQueryUrlCallBack
        public void onCallBackFail(int r3) {
            HMSLog.e("HMSBIInitializer", "get grs failed, the errorcode is " + r3);
            HMSBIInitializer.c(this.a).set(false);
        }

        @Override // com.huawei.hms.framework.network.grs.IQueryUrlCallBack
        public void onCallBackSuccess(String r9) {
            if (TextUtils.isEmpty(r9) == false) goto L5;
        L9:
            HMSBIInitializer.c(this.a).set(false);
            return;
        L5:
            if (HMSBIInitializer.a(this.a) == true) goto L7;
            HmsHiAnalyticsUtils.init(HMSBIInitializer.b(this.a), false, false, false, r9, "com.huawei.hwid");
        L8:
            HMSLog.i("HMSBIInitializer", "BI URL acquired successfully");
            goto L9
        L7:
            HiAnalyticsConfig r0 = new HiAnalyticsConfig.Builder().setEnableImei(false).setEnableUDID(false).setEnableSN(false).setCollectURL(r9).build();
            HiAnalyticsConfig r10 = new HiAnalyticsConfig.Builder().setEnableImei(false).setEnableUDID(false).setEnableSN(false).setCollectURL(r9).build();
            HMSBIInitializer.a(new HiAnalyticsInstance.Builder(HMSBIInitializer.b(this.a)).setOperConf(r0).setMaintConf(r10).create(HiAnalyticsConstant.HA_SERVICE_TAG));
            HMSBIInitializer.a().setAppid("com.huawei.hwid");
            goto L8
        }
    }

    public class b extends AsyncTask<String, Integer, Void> {
        public final /* synthetic */ HMSBIInitializer a;

        public b(HMSBIInitializer r1) {
            this.a = r1;
        }

        public /* synthetic */ b(HMSBIInitializer r1, a r2) {
            this(r1);
        }

        public Void a(String... r3) {
            HMSBIInitializer.a(this.a, r3[0]);
            return null;
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Void doInBackground(String[] r1) {
            return a(r1);
        }
    }

    static {
        d = new Object();
    }

    public HMSBIInitializer(Context r3) {
        this.b = new AtomicBoolean(false);
        this.a = r3;
        this.c = c.a();
    }

    public static /* synthetic */ HiAnalyticsInstance a() {
        return f;
    }

    public static /* synthetic */ HiAnalyticsInstance a(HiAnalyticsInstance r0) {
        f = r0;
        return r0;
    }

    public static /* synthetic */ void a(HMSBIInitializer r0, String r1) {
        r0.a(r1);
    }

    public static /* synthetic */ boolean a(HMSBIInitializer r0) {
        return r0.c;
    }

    public static /* synthetic */ Context b(HMSBIInitializer r0) {
        return r0.a;
    }

    public static /* synthetic */ AtomicBoolean c(HMSBIInitializer r0) {
        return r0.b;
    }

    public static HMSBIInitializer getInstance(Context r2) {
        Object r0 = d;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (e != null) goto L10;
        Context r1 = r2.getApplicationContext();     // Catch: Throwable -> L13
        if (r1 == null) goto L9;
        e = new HMSBIInitializer(r1);     // Catch: Throwable -> L13
        goto L10
    L9:
        e = new HMSBIInitializer(r2);     // Catch: Throwable -> L13
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return e;
    }

    public final void a(String r4) {
        HMSLog.i("HMSBIInitializer", "Start to query GRS");
        GrsBaseInfo r0 = new GrsBaseInfo();
        r0.setIssueCountry(r4);
        new GrsClient(this.a, r0).ayncGetGrsUrl("com.huawei.cloud.opensdkhianalytics", "ROOTV2", new a(this));
    }

    public HiAnalyticsInstance getAnalyticsInstance() {
        return f;
    }

    public void initBI() {
        if (this.c == true) goto L5;
        boolean r0 = HmsHiAnalyticsUtils.getInitFlag();
    L6:
        HMSLog.i("HMSBIInitializer", "Builder->biInitFlag :" + r0);
        if (r0 == false) goto L10;
        return;
    L10:
        if (com.huawei.hms.stats.a.c(this.a) == false) goto L13;
        return;
    L13:
        if (this.b.compareAndSet(false, true) == false) goto L25;
        String r1 = GrsApp.getInstance().getIssueCountryCode(this.a);
        if (TextUtils.isEmpty(r1) == true) goto L18;
        r1 = r1.toUpperCase(Locale.ENGLISH);
    L18:
        if (GrsBaseInfo.CountryCodeSource.UNKNOWN.equalsIgnoreCase(r1) == false) goto L20;
    L23:
        HMSLog.e("HMSBIInitializer", "Failed to get device issue country");
        this.b.set(false);
        return;
    L20:
        if (TextUtils.isEmpty(r1) == true) goto L23;
        new b(this, null).execute(new String[]{r1});
        return;
    L25:
        return;
    L5:
        r0 = HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
        goto L6
    }

    public boolean isInit() {
        if (this.c == true) goto L7;
        return HmsHiAnalyticsUtils.getInitFlag();
    L7:
        return HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
    }
}
