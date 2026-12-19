package com.yy.appbase.unifyconfig.config.opt.thread;

import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class ThreadOptConfigData {
    public boolean cachedThreadPoolSwitch;
    public boolean comGoogleFirebaseSwitch;
    public boolean enable;
    public boolean handlerThreadSwtich;
    public boolean normalThreadPoolSwitch;
    public boolean oneThreadSwitch;
    public boolean scheduledThreadPoolSwitch;
    public boolean singleThreadScheduledSwitch;
    public boolean singleThreadSwtich;
    public List<String> tagsUseOurThread;

    public ThreadOptConfigData() {
        this.enable = true;
        this.oneThreadSwitch = true;
        this.handlerThreadSwtich = true;
        this.singleThreadSwtich = true;
        this.singleThreadScheduledSwitch = true;
        this.normalThreadPoolSwitch = true;
        this.cachedThreadPoolSwitch = true;
        this.scheduledThreadPoolSwitch = true;
        this.tagsUseOurThread = getDefaultTags();
    }

    private static List<String> getDefaultTags() {
        ArrayList r0 = new ArrayList();
        r0.add("zxing");
        r0.add("com.google.android.gms:play-services-ads");
        r0.add("com.google.android.gms:play-services-ads-lite");
        r0.add("com.google.android.gms:play-services-measurement-sdk-api");
        r0.add("com.google.android.gms:play-services-basement");
        r0.add("com.google.android.datatransport:transport-runtime");
        r0.add("com.google.firebase:firebase-messaging");
        r0.add("com.google.firebase:firebase-config");
        r0.add("com.google.firebase:firebase-installations");
        r0.add("com.appsflyer:af-android-sdk");
        r0.add("com.squareup.leakcanary:plumber-android");
        r0.add("androidx.arch.core:core-runtime");
        r0.add("com.yy.android.gslbsdk:gslb");
        r0.add("com.hiyo.android.yyabtestsdk:yyabtestsdk");
        r0.add("com.yy.android.yypushsdk:yypush");
        r0.add("com.yy.jpush:jpush");
        r0.add("com.yy.android.hiidostatsdk:hiido_statis");
        r0.add("com.yy.android.hiidostatsdk:hiido_statis_abroad");
        r0.add("com.yy.argo:argo");
        r0.add("com.hiyo.sdk.revenuesdk:baseapi");
        r0.add("com.hiyo.tv.athena:statistics");
        r0.add("com.hiyo.tv.athena:klog");
        r0.add("com.hiyo.tv.athena:live-core");
        r0.add("com.rtc.thunder:thunderbolt-fullvideo");
        r0.add("com.yy.platform:yyservicesdk");
        return r0;
    }

    public synchronized List<String> getTagsUseOurThread() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.comGoogleFirebaseSwitch == true) goto L6;
        this.tagsUseOurThread.remove("com.google.firebase:firebase-messaging");     // Catch: Throwable -> L9
        this.tagsUseOurThread.remove("com.google.firebase:firebase-config");     // Catch: Throwable -> L9
        this.tagsUseOurThread.remove("com.google.firebase:firebase-installations");     // Catch: Throwable -> L9
    L6:
        List<String> r0 = this.tagsUseOurThread;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }
}
