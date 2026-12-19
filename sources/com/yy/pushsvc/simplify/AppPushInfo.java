package com.yy.pushsvc.simplify;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.yy.pushsvc.report.YYPushReportStatisticsHttp;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.ReportThirdTokenOption;
import com.yy.pushsvc.util.StringUtil;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public class AppPushInfo {
    private static boolean enableFetchOutlineMsg = false;
    private static volatile boolean getUnreadMsgFlag = false;
    private static volatile int getUnreadMsgMaxNum = 3;
    private static volatile boolean isDealFcmToken = false;
    private static volatile boolean isNeedStartAccountSync = false;
    private static volatile String mAppVersion = "";
    private static volatile Reference<Context> mContextRef = null;
    private static volatile String mFcmToken = "";
    private static boolean mHiidoDelegate = false;
    private static volatile String mLogPath = null;
    private static int mMainVer = 3;
    private static volatile Boolean mOppoPassthroughEnable = null;
    private static volatile String mPushDomain = null;
    private static volatile Integer mPushLifecycleStatSample = null;
    private static int mSubVer = 0;
    private static int mSubVer2 = 0;
    private static volatile int mSyncPeriod = 900;
    private static volatile Boolean mTestEnv = null;
    private static volatile boolean mUseBindFetchOutlineService = false;
    private static volatile boolean mUseHuawei = true;
    private static volatile boolean mUseXiaomi = true;
    private static String mXiaomiID = "";
    private static String mXiaomiKey = "";
    private static volatile int mYYKey = 0;
    private static volatile String mYYPushVersion = "";
    private static final ReportThirdTokenOption sThirdTokenReportOption = null;
    private static boolean useHttpFetchOutlineMsg;

    static {
        mContextRef = new WeakReference(null);
        sThirdTokenReportOption = new ReportThirdTokenOption();
    }

    private AppPushInfo() {
    }

    public static /* synthetic */ void a(Context r0) {
        lambda$preload$0(r0);
    }

    private static void checkContext(Context r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (mContextRef.get() == null) goto L7;
        return;
    L7:
        monitor-enter(AppPushInfo.class);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (mContextRef.get() != null) goto L11;
        mContextRef = new WeakReference(r2.getApplicationContext());     // Catch: Throwable -> L13
    L11:
        monitor-exit(AppPushInfo.class);     // Catch: Throwable -> L13
    }

    public static int getAccountSyncPeriod() {
        return mSyncPeriod;
    }

    public static String getAppVersion() {
        return mAppVersion;
    }

    public static String getFcmToken() {
        return mFcmToken;
    }

    public static synchronized String getHiidoAppId(Context r5) {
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
            java.lang.Class<com.yy.pushsvc.simplify.AppPushInfo> r0 = com.yy.pushsvc.simplify.AppPushInfo.class
            monitor-enter(r0)
            r1 = 0
            boolean r2 = com.yy.pushsvc.simplify.AppPushInfo.mHiidoDelegate     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            if (r2 == 0) goto L40
            android.content.pm.PackageManager r2 = r5.getPackageManager()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r3 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r5 = r2.getApplicationInfo(r5, r3)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            android.os.Bundle r5 = r5.metaData     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.lang.String r2 = "hiido_appId"
            java.lang.String r3 = ""
            java.lang.String r1 = r5.getString(r2, r3)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            goto L40
        L21:
            r5 = move-exception
            goto L46
        L23:
            r5 = move-exception
            com.yy.pushsvc.util.PushLog r2 = com.yy.pushsvc.util.PushLog.inst()     // Catch: java.lang.Throwable -> L21
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L21
            r3.<init>()     // Catch: java.lang.Throwable -> L21
            java.lang.String r4 = "AppPushInfo.getHiidoAppId exception: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L21
            java.lang.String r5 = com.yy.pushsvc.util.StringUtil.exception2String(r5)     // Catch: java.lang.Throwable -> L21
            r3.append(r5)     // Catch: java.lang.Throwable -> L21
            java.lang.String r5 = r3.toString()     // Catch: java.lang.Throwable -> L21
            r2.log(r5)     // Catch: java.lang.Throwable -> L21
        L40:
            if (r1 != 0) goto L44
            java.lang.String r1 = ""
        L44:
            monitor-exit(r0)
            return r1
        L46:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yy.pushsvc.simplify.AppPushInfo.getHiidoAppId(android.content.Context):java.lang.String");
    }

    public static synchronized String getHiidoAppKey(Context r5) {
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
            java.lang.Class<com.yy.pushsvc.simplify.AppPushInfo> r0 = com.yy.pushsvc.simplify.AppPushInfo.class
            monitor-enter(r0)
            r1 = 0
            boolean r2 = com.yy.pushsvc.simplify.AppPushInfo.mHiidoDelegate     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            if (r2 == 0) goto L40
            android.content.pm.PackageManager r2 = r5.getPackageManager()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r3 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r5 = r2.getApplicationInfo(r5, r3)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            android.os.Bundle r5 = r5.metaData     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.lang.String r2 = "hiido_appKey"
            java.lang.String r3 = "4b04df0edd0bbc0881cfe72233e0be63"
            java.lang.String r1 = r5.getString(r2, r3)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            goto L40
        L21:
            r5 = move-exception
            goto L46
        L23:
            r5 = move-exception
            com.yy.pushsvc.util.PushLog r2 = com.yy.pushsvc.util.PushLog.inst()     // Catch: java.lang.Throwable -> L21
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L21
            r3.<init>()     // Catch: java.lang.Throwable -> L21
            java.lang.String r4 = "AppPushInfo.getHiidoAppKey exception: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L21
            java.lang.String r5 = com.yy.pushsvc.util.StringUtil.exception2String(r5)     // Catch: java.lang.Throwable -> L21
            r3.append(r5)     // Catch: java.lang.Throwable -> L21
            java.lang.String r5 = r3.toString()     // Catch: java.lang.Throwable -> L21
            r2.log(r5)     // Catch: java.lang.Throwable -> L21
        L40:
            if (r1 != 0) goto L44
            java.lang.String r1 = "4b04df0edd0bbc0881cfe72233e0be63"
        L44:
            monitor-exit(r0)
            return r1
        L46:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yy.pushsvc.simplify.AppPushInfo.getHiidoAppKey(android.content.Context):java.lang.String");
    }

    public static boolean getIsNeedAccountSync() {
        return isNeedStartAccountSync;
    }

    public static String getLogPath() {
        if (mLogPath != null) goto L19;
        monitor-enter(AppPushInfo.class);
        Context r1 = mContextRef.get();     // Catch: Throwable -> L15
        if (mLogPath != null) goto L13;
        if (r1 == null) goto L13;
        mLogPath = PushSetting.getString(r1, "push_log_path", r1.getFilesDir().getAbsolutePath());     // Catch: Exception -> L11 Throwable -> L15
    L11:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L15
    L13:
        monitor-exit(AppPushInfo.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L19:
        return mLogPath;
    }

    public static String getOpushAppSecret(Context r4) {
        ApplicationInfo r5 = r4.getPackageManager().getApplicationInfo(r4.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Exception -> L8
        if (r5.metaData.containsKey("OPUSH_APPSECRET") == true) goto L12;
        PushLog.inst().log("AppPushInfo.getOpushAppSecret metaData has no OPUSH_APPSECRET");     // Catch: Exception -> L8
        return null;
    L12:
        return r5.metaData.getString("OPUSH_APPSECRET");
    L8:
        e = move-exception;
        PushLog.inst().log("AppPushInfo.getOpushAppSecret exception: " + StringUtil.exception2String(e));
        return null;
    }

    public static String getOpushAppkey(Context r4) {
        ApplicationInfo r5 = r4.getPackageManager().getApplicationInfo(r4.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Exception -> L8
        if (r5.metaData.containsKey("OPUSH_APPKEY") == true) goto L12;
        PushLog.inst().log("AppPushInfo.getOpushAppkey metaData has no OPUSH_APPKEY");     // Catch: Exception -> L8
        return null;
    L12:
        return r5.metaData.getString("OPUSH_APPKEY");
    L8:
        e = move-exception;
        PushLog.inst().log("AppPushInfo.getOpushAppkey error: " + StringUtil.exception2String(e));
        return null;
    }

    public static String getPushDomain() {
        if (mPushDomain != null) goto L16;
        monitor-enter(AppPushInfo.class);
        Context r1 = mContextRef.get();     // Catch: Throwable -> L12
        if (mPushDomain != null) goto L10;
        if (r1 == null) goto L10;
        mPushDomain = PushSetting.getString(r1, "push_domain", "ihago.net");     // Catch: Throwable -> L12
    L10:
        monitor-exit(AppPushInfo.class);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L16:
        return mPushDomain;
    }

    public static String getPushEfoxAppId(Context r4) {
        if (r4 != null) goto L14;
        return "";
    L14:
        ApplicationInfo r5 = r4.getPackageManager().getApplicationInfo(r4.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Exception -> L11
        String r1 = r5.metaData.getString("EFOX_PUSH_APPID");     // Catch: Exception -> L11
        if (TextUtils.isEmpty(r1) == false) goto L16;
        int r6 = r5.metaData.getInt("EFOX_PUSH_APPID");     // Catch: Exception -> L11
        if (r6 == 0) goto L17;
        return String.valueOf(r6);
    L17:
        return r1;
    L16:
        return r1;
    L11:
        e = move-exception;
        PushLog.inst().log("AppPushInfo.getYYKey error: " + StringUtil.exception2String(e));
        return "";
    }

    public static int getPushLifecycleStatSample() {
        if (mPushLifecycleStatSample != null) goto L16;
        monitor-enter(AppPushInfo.class);
        Context r2 = mContextRef.get();     // Catch: Throwable -> L12
        if (mPushLifecycleStatSample != null) goto L10;
        if (r2 == null) goto L10;
        mPushLifecycleStatSample = Integer.valueOf(PushSetting.getInt(r2, "push_lifecycle_stat_sample", 4));     // Catch: Throwable -> L12
    L10:
        monitor-exit(AppPushInfo.class);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L16:
        if (mPushLifecycleStatSample != null) goto L19;
        return 4;
    L19:
        return mPushLifecycleStatSample.intValue();
    }

    public static String getPushReceiverAction(Context r2) {
        return "com.yy.pushsrv." + getYYKey(r2);
    }

    public static int getSDKVersion() {
        return Build.VERSION.SDK_INT;
    L4:
        th = move-exception;
        PushLog.inst().log("AppPushInfo.getSDKVersion error: " + Log.getStackTraceString(th));
        return 0;
    }

    public static ReportThirdTokenOption getThirdTokenReportOption() {
        return sThirdTokenReportOption;
    }

    public static boolean getUnreadMsgFlag() {
        return getUnreadMsgFlag;
    }

    public static int getUnreadMsgMaxNum() {
        return getUnreadMsgMaxNum;
    }

    public static boolean getUseHuawei() {
        return mUseHuawei;
    }

    public static boolean getUseXiaomi() {
        return mUseXiaomi;
    }

    public static String getXiaomiID() {
        return mXiaomiID;
    }

    public static String getXiaomiKey() {
        return mXiaomiKey;
    }

    public static String getYYAuthTicket(Context r4) {
        if (r4 != null) goto L10;
        return "";
    L10:
        return r4.getApplicationContext().getPackageManager().getApplicationInfo(r4.getApplicationContext().getPackageName(), TJ.FLAG_FORCESSE3).metaData.getString("PushAuthUniTicket", "");
    L7:
        e = move-exception;
        PushLog.inst().log("AppPushInfo.getYYAuthTicket error: " + Log.getStackTraceString(e));
        return "";
    }

    public static int getYYKey(Context r3) {
        if (mYYKey > 0) goto L5;
        if (r3 == null) goto L8;
        ApplicationInfo r4 = r3.getPackageManager().getApplicationInfo(r3.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Exception -> L16
        int r1 = r4.metaData.getInt("appKey");     // Catch: Exception -> L16
        if (r1 != 0) goto L14;
        String r5 = r4.metaData.getString("appKey");     // Catch: Exception -> L16
        if (StringUtil.isNullOrEmpty(r5) == true) goto L14;
        r1 = Integer.parseInt(r5);     // Catch: Exception -> L16
    L14:
        mYYKey = r1;     // Catch: Exception -> L16
        return mYYKey;
    L16:
        e = move-exception;
        PushLog.inst().log("AppPushInfo.getYYKey error: " + StringUtil.exception2String(e));
        return mYYKey;
    L8:
        return mYYKey;
    L5:
        return mYYKey;
    }

    public static String getYYPushVersion(Context r3) {
        if (TextUtils.isEmpty(mYYPushVersion) == false) goto L5;
        if (r3 == null) goto L8;
        mYYPushVersion = r3.getPackageManager().getApplicationInfo(r3.getPackageName(), TJ.FLAG_FORCESSE3).metaData.getString("pushsdkversion");     // Catch: Exception -> L11
    L14:
        return mYYPushVersion;
    L11:
        e = move-exception;
        PushLog.inst().log("AppPushInfo.getPushSdkVersion error: " + StringUtil.exception2String(e));
        goto L14
    L8:
        return mYYPushVersion;
    L5:
        return mYYPushVersion;
    }

    public static int getYYPushVersionNo() {
        String r0 = mYYPushVersion;
        if (StringUtil.isNullOrEmpty(r0) == true) goto L7;
        String[] r1 = r0.split("\\.|-|_");
        if (r1.length < 3) goto L7;
        mMainVer = Integer.parseInt(r1[0]);
        mSubVer = Integer.parseInt(r1[1]);
        mSubVer2 = Integer.parseInt(r1[2]);
    L7:
        return (mSubVer2 + (mSubVer * 1000)) + ((mMainVer * 1000) * 1000);
    }

    public static synchronized boolean isDealFcmToken() {
        monitor-enter(AppPushInfo.class);
        boolean r1 = isDealFcmToken;     // Catch: Throwable -> L7
        monitor-exit(AppPushInfo.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static boolean isEnableFetchOutlineMsg() {
        return enableFetchOutlineMsg;
    }

    public static boolean isOppoPassthroughEnable() {
        if (mOppoPassthroughEnable != null) goto L16;
        monitor-enter(AppPushInfo.class);
        Context r2 = mContextRef.get();     // Catch: Throwable -> L12
        if (mOppoPassthroughEnable != null) goto L10;
        if (r2 == null) goto L10;
        mOppoPassthroughEnable = Boolean.valueOf(PushSetting.getBoolean(r2, "push_oppo_passthrough_enable", false));     // Catch: Throwable -> L12
    L10:
        monitor-exit(AppPushInfo.class);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L16:
        if (mOppoPassthroughEnable != null) goto L19;
        return false;
    L19:
        return mOppoPassthroughEnable.booleanValue();
    }

    public static boolean isTestEnv() {
        if (mTestEnv != null) goto L16;
        monitor-enter(AppPushInfo.class);
        Context r2 = mContextRef.get();     // Catch: Throwable -> L12
        if (mTestEnv != null) goto L10;
        if (r2 == null) goto L10;
        mTestEnv = Boolean.valueOf(PushSetting.getBoolean(r2, "push_test_env", false));     // Catch: Throwable -> L12
    L10:
        monitor-exit(AppPushInfo.class);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L16:
        if (mTestEnv != null) goto L19;
        return false;
    L19:
        return mTestEnv.booleanValue();
    }

    public static boolean isUseBindFetchOutlineService() {
        return mUseBindFetchOutlineService;
    }

    public static boolean isUseHttpFetchOutlineMsg() {
        return useHttpFetchOutlineMsg;
    }

    private static /* synthetic */ void lambda$preload$0(Context r0) {
        checkContext(r0);
        getPushLifecycleStatSample();
        getLogPath();
        isTestEnv();
        getPushDomain();
    }

    public static void preload(final Context r2) {
        PushThreadPool.getPool().execute(new a(r2));
    }

    public static void saveFcmToken(String r0) {
        mFcmToken = r0;
    }

    public static void setAccountSyncPeriod(int r0) {
        mSyncPeriod = r0;
    }

    public static void setAppVersion(String r0) {
        mAppVersion = r0;
    }

    public static void setEnableFetchOutlineMsg(boolean r0) {
        enableFetchOutlineMsg = r0;
    }

    public static void setFetchOutlineUseHttp(boolean r0) {
        useHttpFetchOutlineMsg = r0;
    }

    public static void setGetUnreadMsgMaxNum(int r0) {
        getUnreadMsgMaxNum = r0;
    }

    public static synchronized void setHiidoDelegate(boolean r1) {
        monitor-enter(AppPushInfo.class);
        mHiidoDelegate = r1;     // Catch: Throwable -> L7
        monitor-exit(AppPushInfo.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void setIsDealFcmToken() {
        monitor-enter(AppPushInfo.class);
        isDealFcmToken = true;     // Catch: Throwable -> L8
        monitor-exit(AppPushInfo.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static void setIsNeedAccountSync(boolean r0) {
        isNeedStartAccountSync = r0;
    }

    public static void setLogPath(Context r1, String r2) {
        checkContext(r1);
        mLogPath = r2;
        if (r1 != null) goto L5;
        r1 = mContextRef.get();
    L5:
        PushSetting.setString(r1, "push_log_path", r2);
    }

    public static void setOppoPassthroughEnable(Context r1, boolean r2) {
        checkContext(r1);
        mOppoPassthroughEnable = Boolean.valueOf(r2);
        if (r1 != null) goto L6;
        r1 = mContextRef.get();
    L6:
        PushSetting.setBoolean(r1, "push_oppo_passthrough_enable", r2);
    }

    public static void setPushDomain(Context r1, String r2) {
        checkContext(r1);
        mPushDomain = r2;
        if (r1 != null) goto L6;
        r1 = mContextRef.get();
    L6:
        PushSetting.setString(r1, "push_domain", r2);
    }

    public static void setPushLifecycleStatSample(Context r1, int r2) {
        checkContext(r1);
        mPushLifecycleStatSample = Integer.valueOf(r2);
        if (r1 != null) goto L5;
        r1 = mContextRef.get();
    L5:
        PushSetting.setInt(r1, "push_lifecycle_stat_sample", r2);
    }

    public static void setStatisticsReportEnable(boolean r1) {
        YYPushReportStatisticsHttp.getInstance().setEnableReport(r1);
    }

    public static void setTestEnv(Context r1, boolean r2) {
        checkContext(r1);
        mTestEnv = Boolean.valueOf(r2);
        if (r1 != null) goto L5;
        r1 = mContextRef.get();
    L5:
        PushSetting.setBoolean(r1, "push_test_env", r2);
    }

    public static void setUnreadMsgFlag(boolean r0) {
        getUnreadMsgFlag = r0;
    }

    public static void setUseBindFetchOutlineService(boolean r0) {
        mUseBindFetchOutlineService = r0;
    }

    public static void setUseHuawei(boolean r0) {
        mUseHuawei = r0;
    }

    public static void setUseXiaomi(boolean r0) {
        mUseXiaomi = r0;
    }

    public static void setXiaomiId(String r0) {
        mXiaomiID = r0;
    }

    public static void setXiaomiKey(String r0) {
        mXiaomiKey = r0;
    }
}
