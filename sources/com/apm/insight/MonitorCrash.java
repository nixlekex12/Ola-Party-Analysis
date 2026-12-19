package com.apm.insight;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.l.q;
import com.apm.insight.runtime.o;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MonitorCrash {
    private static volatile boolean sAppMonitorCrashInit;
    Config mConfig;
    AttachUserData mCustomData;
    AttachUserData mCustomLongData;
    HeaderParams mParams;
    HashMap<String, String> mTagMap;

    public class Config {
        String mAid;
        String mChannel;
        String mDeviceId;
        String[] mPackageName;
        String mSSID;
        String[] mSoList;
        String[] mThreadList;
        String mUID;
        long mVersionInt;
        String mVersionStr;
        final /* synthetic */ MonitorCrash this$0;

        public Config(MonitorCrash r3) {
            this.this$0 = r3;
            this.mVersionInt = -1;
        }

        public Config setChannel(String r1) {
            this.mChannel = r1;
            com.apm.insight.j.b.d();
            return this;
        }

        public Config setDeviceId(String r1) {
            this.mDeviceId = r1;
            com.apm.insight.j.b.d();
            return this;
        }

        public Config setPackageName(String r3) {
            return setPackageName(new String[]{r3});
        }

        public Config setPackageName(String... r1) {
            this.mPackageName = r1;
            com.apm.insight.j.b.d();
            return this;
        }

        public Config setSSID(String r1) {
            this.mSSID = r1;
            com.apm.insight.j.b.d();
            return this;
        }

        public Config setSoList(String[] r1) {
            this.mSoList = r1;
            com.apm.insight.j.b.d();
            return this;
        }

        public Config setThreadList(String[] r1) {
            this.mThreadList = r1;
            com.apm.insight.j.b.d();
            return this;
        }

        public Config setUID(String r1) {
            this.mUID = r1;
            com.apm.insight.j.b.d();
            return this;
        }
    }

    public interface HeaderParams {
        Map<String, Object> getCommonParams();
    }

    static {
    }

    private MonitorCrash(Context r2, String r3, long r4, String r6) {
        this.mTagMap = new HashMap();
        Config r0 = new Config(this);
        this.mConfig = r0;
        r0.mAid = r3;
        r0.mVersionInt = r4;
        r0.mVersionStr = r6;
        h.a(r2, this);
    }

    private MonitorCrash(String r2, long r3, String r5, String... r6) {
        this.mTagMap = new HashMap();
        Config r0 = new Config(this);
        this.mConfig = r0;
        r0.mAid = r2;
        r0.mVersionInt = r3;
        r0.mVersionStr = r5;
        r0.mPackageName = r6;
        h.a(this);
    }

    @Nullable
    public static MonitorCrash init(Context r15, String r16, long r17, String r19) {
        if (sAppMonitorCrashInit == false) goto L5;
        return null;
    L5:
        monitor-enter(MonitorCrash.class);
    L13:
        th = move-exception;
        throw th;
    L7:
        if (sAppMonitorCrashInit == true) goto L11;
        sAppMonitorCrashInit = true;     // Catch: Throwable -> L13
        o.a(r15, true, true, true, true, 0);     // Catch: Throwable -> L13
        MonitorCrash r0 = new MonitorCrash(r15, r16, r17, r19);     // Catch: Throwable -> L13
        monitor-exit(MonitorCrash.class);     // Catch: Throwable -> L13
        return r0;
    L11:
        monitor-exit(MonitorCrash.class);     // Catch: Throwable -> L13
        return null;
    }

    public static MonitorCrash initSDK(Context r14, String r15, long r16, String r18, String r19) {
        o.a(r14, true, true, true, true, 0);
        MonitorCrash r1 = new MonitorCrash(r15, r16, r18, new String[]{r19});
        r1.config().setPackageName(r19);
        return r1;
    }

    public static MonitorCrash initSDK(Context r14, String r15, long r16, String r18, String r19, String[] r20) {
        o.a(r14, true, true, true, true, 0);
        MonitorCrash r1 = new MonitorCrash(r15, r16, r18, new String[]{r19});
        r1.config().setPackageName(r19).setSoList(r20);
        return r1;
    }

    public static MonitorCrash initSDK(Context r13, String r14, long r15, String r17, String... r18) {
        o.a(r13, true, true, true, true, 0);
        MonitorCrash r0 = new MonitorCrash(r14, r15, r17, r18);
        r0.config().setPackageName(r18);
        return r0;
    }

    public static MonitorCrash initSDK(Context r13, String r14, long r15, String r17, String[] r18, String[] r19) {
        o.a(r13, true, true, true, true, 0);
        MonitorCrash r0 = new MonitorCrash(r14, r15, r17, r18);
        r0.config().setPackageName(r18).setSoList(r19);
        return r0;
    }

    public MonitorCrash addTags(String r2, String r3) {
        this.mTagMap.put(r2, r3);
        return this;
    }

    @NonNull
    public Config config() {
        return this.mConfig;
    }

    public void registerCrashCallback(ICrashCallback r3, CrashType r4) {
        if (this != h.b) goto L5;
        o.a(r3, r4);
        return;
    L5:
        o.a(new b(this.mConfig.mAid, r3), r4);
    }

    public void registerOOMCallback(IOOMCallback r3) {
        if (this != h.b) goto L5;
        o.a(r3);
        return;
    L5:
        o.a(new b(this.mConfig.mAid, r3));
    }

    public void reportCustomErr(String r8, String r9, Throwable r10) {
        com.apm.insight.f.b.a(this, r10, r8, true, null, r9, "core_exception_monitor");
    }

    public MonitorCrash setCustomDataCallback(AttachUserData r1) {
        this.mCustomData = r1;
        return this;
    }

    public MonitorCrash setReportUrl(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return this;
    L5:
        int r0 = r4.indexOf("://");
        if (r0 >= 0) goto L8;
        int r1 = 8;
        r4 = "https://" + r4;
    L9:
        int r2 = r4.indexOf("/", r1);
        if (r2 < 0) goto L12;
        r4 = r4.substring(0, r2);
    L12:
        q.a("set url " + r4);
        i.i().setLaunchCrashUrl(r4 + "/monitor/collect/c/exception");
        i.i().setJavaCrashUploadUrl(r4 + "/monitor/collect/c/crash");
        i.i().setNativeCrashUrl(r4 + "/monitor/collect/c/native_bin_crash");
        i.i().setConfigUrl(r4 + "/settings/get");
        return this;
    L8:
        r1 = r0 + 3;
        goto L9
    }

    public MonitorCrash withOtherHeaders(@Nullable HeaderParams r1) {
        this.mParams = r1;
        return this;
    }
}
