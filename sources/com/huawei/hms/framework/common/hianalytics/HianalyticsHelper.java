package com.huawei.hms.framework.common.hianalytics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.utils.HMSBIInitializer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public class HianalyticsHelper {
    private static final String DEAULT_HA_SERVICE_TAG = "_default_config_tag";
    private static final String HWID_HA_SERVICE_TAG = "hms_hwid";
    private static final String TAG = "HianalyticsHelper";
    private static final int TYPE_MAINTF = 1;
    private static final String USER_EXPERIENCE_INVOLVED = "user_experience_involved";
    private static final int USER_EXPERIENCE_ON = 1;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile HianalyticsHelper instance;
    private HiAnalyticsInstance defaultInstance;
    private HiAnalyticsInstance hInstance;
    private String haTag;
    private boolean hasHMSBI;
    private boolean hasHianalytics;
    private boolean isEnablePrivacyPolicy;
    private ExecutorService reportExecutor;

    private static class HianalyticsRunnable implements Runnable {
        private final HianalyticsBaseData data;
        private final String event;

        HianalyticsRunnable(HianalyticsBaseData r1, String r2) {
            this.data = r1;
            this.event = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            HianalyticsHelper.getInstance().onEvent(this.data.get(), this.event);
        }
    }

    private HianalyticsHelper() {
        this.haTag = HWID_HA_SERVICE_TAG;
        this.reportExecutor = ExecutorsUtils.newSingleThreadExecutor("report_ha");
        HiAnalyticsManager.getInitFlag(DEAULT_HA_SERVICE_TAG);     // Catch: Throwable -> L5
        this.hasHianalytics = true;     // Catch: Throwable -> L5
    L7:
        if (this.hasHianalytics == true) goto L9;
        tryHMSBIInit(ContextHolder.getAppContext());
    L9:
        Logger.v(TAG, "this time the ha %s, mini %s", new Object[]{Boolean.valueOf(this.hasHianalytics), Boolean.valueOf(this.hasHMSBI)});
        return;
    L5:
        Logger.i(TAG, "Hianalytics sdk not found");
        this.hasHianalytics = false;
        goto L7
    }

    public static HianalyticsHelper getInstance() {
        if (instance != null) goto L15;
        monitor-enter(HianalyticsHelper.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new HianalyticsHelper();     // Catch: Throwable -> L11
    L9:
        monitor-exit(HianalyticsHelper.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    private boolean isHianalyticsOk() {
        if (HiAnalyticsManager.getInitFlag(DEAULT_HA_SERVICE_TAG) == false) goto L13;
        if (this.defaultInstance != null) goto L8;
        this.defaultInstance = HiAnalyticsManager.getInstanceByTag(DEAULT_HA_SERVICE_TAG);
    L8:
        if (this.defaultInstance != null) goto L20;
        return false;
    L20:
        return true;
    L13:
        if (this.hInstance != null) goto L16;
        this.hInstance = HiAnalyticsManager.getInstanceByTag(this.haTag);
    L16:
        if (this.hInstance != null) goto L21;
        return false;
    L21:
        return true;
    }

    private void onNewEvent(Context r4, String r5, Map r6, int r7) {
        if (r4 == null) goto L13;
        if (r6 == null) goto L15;
        Logger.v(TAG, "data = %s", new Object[]{r6});
        HiAnalyticsUtils.getInstance().onNewEvent(r4, r5, r6, r7);     // Catch: Throwable -> L8 NoSuchMethodError -> L9
    L16:
        return;
    L9:
        Logger.w(TAG, "may be you need upgrade stats sdk");
        return;
    L8:
        Logger.i(TAG, "the stats has other error,pls check it");
        return;
    L15:
        return;
    }

    private void tryHMSBIInit(Context r2) {
        if (r2 != null) goto L12;
        Logger.i(TAG, "the appContext hasn't init");
        return;
    L12:
        HMSBIInitializer.getInstance(r2).initBI();     // Catch: Throwable -> L8 NoClassDefFoundError -> L9
        this.hasHMSBI = true;     // Catch: Throwable -> L8 NoClassDefFoundError -> L9
    L14:
        return;
    L9:
        String r3 = "maybe you need add base sdk!";
    L10:
        Logger.w(TAG, r3);
        return;
    L8:
        r3 = "the hms base has other error!";
        goto L10
    }

    public void enablePrivacyPolicy(boolean r1) {
        this.isEnablePrivacyPolicy = r1;
    }

    public void executeReportHa(HianalyticsBaseData r3, String r4) {
        getReportExecutor().execute(new HianalyticsRunnable(r3, r4));
    }

    public ExecutorService getReportExecutor() {
        return this.reportExecutor;
    }

    public boolean isEnableReport(Context r2) {
        if (this.hasHMSBI == false) goto L7;
        return true;
    L7:
        if (this.hasHianalytics == true) goto L11;
        return false;
    L11:
        return isEnableReportNoSeed(r2);
    }

    public boolean isEnableReportNoSeed(Context r6) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
            	at java.base/java.util.Objects.checkIndex(Unknown Source)
            	at java.base/java.util.ArrayList.get(Unknown Source)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            */
        /*
            this = this;
            boolean r0 = r5.hasHMSBI
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            boolean r0 = r5.hasHianalytics
            r2 = 0
            java.lang.String r3 = "HianalyticsHelper"
            if (r0 != 0) goto L13
            java.lang.String r6 = "Hianalytics sdk need to be initialized"
        Lf:
            com.huawei.hms.framework.common.Logger.i(r3, r6)
            return r2
        L13:
            if (r6 != 0) goto L18
            java.lang.String r6 = "HianalyticsHelper context can't be null"
            goto Lf
        L18:
            boolean r0 = r5.isEnablePrivacyPolicy
            if (r0 == 0) goto L21
            boolean r6 = r5.isHianalyticsOk()
            return r6
        L21:
            android.content.ContentResolver r6 = r6.getContentResolver()
            java.lang.String r0 = "user_experience_involved"
            r4 = -1
            int r6 = android.provider.Settings.Secure.getInt(r6, r0, r4)     // Catch: java.lang.Throwable -> L33 java.lang.IllegalStateException -> L36
            if (r6 != r1) goto L3b
            boolean r6 = r5.isHianalyticsOk()     // Catch: java.lang.Throwable -> L33 java.lang.IllegalStateException -> L36
            return r6
        L33:
            java.lang.String r6 = "the setting has other error"
            goto L38
        L36:
            java.lang.String r6 = "the setting has illegalStateException"
        L38:
            com.huawei.hms.framework.common.Logger.w(r3, r6)
        L3b:
            java.lang.String r6 = "user experience involved needs to be opened"
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.common.hianalytics.HianalyticsHelper.isEnableReportNoSeed(android.content.Context):boolean");
    }

    public void onEvent(LinkedHashMap<String, String> r2) {
        onEvent(r2, HianalyticsBaseData.EVENT_ID);
    }

    public void onEvent(LinkedHashMap<String, String> r2, String r3) {
        onEvent(r2, r3, 1);
    }

    public void onEvent(LinkedHashMap<String, String> r5, String r6, int r7) {
        if (this.hasHMSBI == false) goto L5;
        onNewEvent(ContextHolder.getAppContext(), r6, r5, r7);
    L9:
        if (this.hasHianalytics == true) goto L11;
        return;
    L11:
        if (r5 != null) goto L13;
        return;
    L13:
        Logger.v(TAG, "data = %s", new Object[]{r5});
        if (HiAnalyticsManager.getInitFlag(DEAULT_HA_SERVICE_TAG) == false) goto L18;
        HiAnalyticsInstance r8 = this.defaultInstance;
        if (r8 == null) goto L18;
    L20:
        r8.onEvent(1, r6, r5);
        return;
    L18:
        r8 = this.hInstance;
        if (r8 != null) goto L20;
        Logger.e(TAG, "the ha has error,has init but is null!");
        return;
    L5:
        if (r7 != 0) goto L9;
        Logger.v(TAG, "the base sdk isn't exsit, and reportType is %s", new Object[]{Integer.valueOf(r7)});
    }

    public void reportData(Context r1, LinkedHashMap<String, String> r2, String r3, int r4) {
        if (isEnableReportNoSeed(r1) == true) goto L5;
        return;
    L5:
        onEvent(r2, r3, r4);
    }

    public void reportException(final Throwable r5, final String r6) {
        if (getInstance().isEnableReport(ContextHolder.getAppContext()) == true) goto L5;
        return;
    L5:
        final String r1 = Thread.currentThread().getName();
        this.reportExecutor.submit(new AnonymousClass1(this, r1, r5, r6));     // Catch: Exception -> L8 RejectedExecutionException -> L9
    L14:
        return;
    L9:
        Logger.i(TAG, "reportException error RejectedExecutionException");
        return;
    L8:
        Logger.i(TAG, "reportException error!", new Object[]{r5});
    }

    public void setHaTag(String r1) {
        this.haTag = r1;
    }
}
