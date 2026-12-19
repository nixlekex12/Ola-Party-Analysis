package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.apm.insight.ICommonParams;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class ConfigManager {
    private String mAlogUploadUrl;
    private String mAsanReportUploadUrl;
    private boolean mBlockMonitorEnable;
    private long mBlockMonitorInterval;
    private String mConfigUrl;
    private String mCoreDumpUrl;
    private com.apm.insight.e mEncryptImpl;
    private boolean mEnsureEnable;
    private boolean mEnsureWithLogcat;
    private String mExceptionUploadUrl;
    private boolean mIsDebugMode;
    private String mJavaCrashUploadUrl;
    private long mLaunchCrashInterval;
    private String mLaunchCrashUploadUrl;
    private int mLogcatDumpCount;
    private int mLogcatLevel;
    private boolean mNativeCrashMiniDump;
    private String mNativeCrashUploadUrl;
    private String mNativeMemUrl;
    private ThreadPoolExecutor mThreadPoolExecutor;
    private boolean reportErrorEnable;

    public ConfigManager() {
        this.reportErrorEnable = true;
        this.mNativeMemUrl = "";
        this.mCoreDumpUrl = "";
        this.mJavaCrashUploadUrl = "";
        this.mLaunchCrashUploadUrl = "";
        this.mExceptionUploadUrl = "";
        this.mConfigUrl = "";
        this.mNativeCrashUploadUrl = "";
        this.mAlogUploadUrl = "";
        this.mAsanReportUploadUrl = "";
        this.mLaunchCrashInterval = 8000;
        this.mEncryptImpl = new AnonymousClass1(this);
        this.mLogcatDumpCount = 512;
        this.mLogcatLevel = 1;
        this.mNativeCrashMiniDump = true;
        this.mEnsureEnable = true;
        this.mEnsureWithLogcat = false;
        this.mBlockMonitorInterval = 1000;
        this.mBlockMonitorEnable = false;
        this.mIsDebugMode = false;
    }

    public static void setDefaultCommonParams(ICommonParams r1, Context r2) {
        com.apm.insight.i.a(new d(r2, r1));
    }

    public static void updateDid(final String r2) {
        p.b().a(new AnonymousClass2(r2));
    }

    public String getAlogUploadUrl() {
        return this.mAlogUploadUrl;
    }

    public String getAsanReportUploadUrl() {
        return this.mAsanReportUploadUrl;
    }

    public long getBlockInterval() {
        return this.mBlockMonitorInterval;
    }

    public String getConfigUrl() {
        return this.mConfigUrl;
    }

    public String getCoreDumpUrl() {
        return this.mCoreDumpUrl;
    }

    @NonNull
    public com.apm.insight.e getEncryptImpl() {
        return this.mEncryptImpl;
    }

    public String getExceptionUploadUrl() {
        return this.mExceptionUploadUrl;
    }

    public Set<String> getFilterThreadSet() {
        return com.apm.insight.l.j.a();
    }

    public String getJavaCrashUploadUrl() {
        return this.mJavaCrashUploadUrl;
    }

    public long getLaunchCrashInterval() {
        return this.mLaunchCrashInterval;
    }

    public String getLaunchCrashUploadUrl() {
        return this.mLaunchCrashUploadUrl;
    }

    public int getLogcatDumpCount() {
        return this.mLogcatDumpCount;
    }

    public int getLogcatLevel() {
        return this.mLogcatLevel;
    }

    public String getNativeCrashUploadUrl() {
        return this.mNativeCrashUploadUrl;
    }

    public String getNativeMemUrl() {
        return this.mNativeMemUrl;
    }

    public ThreadPoolExecutor getThreadPoolExecutor() {
        return this.mThreadPoolExecutor;
    }

    public boolean isApmExists() {
        return com.apm.insight.k.a.c();
    }

    public boolean isBlockMonitorEnable() {
        return this.mBlockMonitorEnable;
    }

    public boolean isCrashIgnored(final String r3) {
        f r1 = new AnonymousClass3(this, r3);     // Catch: Throwable -> L13
        if (n.a("java_crash_ignore", r1) == false) goto L8;
        return true;
    L8:
        if (com.apm.insight.l.p.b(com.apm.insight.i.g()) == false) goto L11;
        com.apm.insight.k.a.d();     // Catch: Throwable -> L13
        return n.a("java_crash_ignore", r1);
    L11:
        return false;
    L16:
        return false;
    }

    public boolean isDebugMode() {
        return this.mIsDebugMode;
    }

    public boolean isEnsureEnable() {
        return this.mEnsureEnable;
    }

    public boolean isEnsureWithLogcat() {
        return this.mEnsureWithLogcat;
    }

    public boolean isNativeCrashMiniDump() {
        return this.mNativeCrashMiniDump;
    }

    public boolean isReportErrorEnable() {
        return this.reportErrorEnable;
    }

    public void setAlogUploadUrl(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        this.mAlogUploadUrl = r2;
    }

    public void setBlockMonitorEnable(boolean r1) {
        this.mBlockMonitorEnable = r1;
    }

    public void setBlockMonitorInterval(long r1) {
        this.mBlockMonitorInterval = r1;
    }

    public void setConfigUrl(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        this.mConfigUrl = r2;
    }

    public void setCurrentProcessName(String r1) {
        com.apm.insight.l.a.a(r1);
    }

    public void setDebugMode(boolean r1) {
        this.mIsDebugMode = r1;
    }

    public void setEncryptImpl(com.apm.insight.e r1) {
        if (r1 == null) goto L5;
        this.mEncryptImpl = r1;
        return;
    }

    public void setEnsureEnable(boolean r1) {
        this.mEnsureEnable = r1;
    }

    public void setEnsureWithLogcat(boolean r1) {
        this.mEnsureWithLogcat = r1;
    }

    public void setJavaCrashUploadUrl(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        this.mJavaCrashUploadUrl = r2;
    }

    public void setLaunchCrashInterval(long r4) {
        if (r4 <= 0) goto L6;
        this.mLaunchCrashInterval = r4;
        return;
    }

    public void setLaunchCrashUrl(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return;
    L5:
        this.mExceptionUploadUrl = r6;
        int r0 = r6.indexOf("//");
        if (r0 != (-1)) goto L8;
        String r7 = r6.substring(0, r6.indexOf("/") + 1) + "monitor/collect/c/exception/dump_collection";
    L9:
        this.mLaunchCrashUploadUrl = r7;
        return;
    L8:
        r7 = r6.substring(0, r6.indexOf("/", r0 + 2) + 1) + "monitor/collect/c/exception/dump_collection";
        goto L9
    }

    public void setLogcatDumpCount(int r1) {
        if (r1 <= 0) goto L5;
        this.mLogcatDumpCount = r1;
        return;
    }

    public void setLogcatLevel(int r2) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 > 4) goto L8;
        this.mLogcatLevel = r2;
        return;
    }

    public void setNativeCrashUrl(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        this.mNativeCrashUploadUrl = r2;
    }

    public void setReportErrorEnable(boolean r1) {
        this.reportErrorEnable = r1;
    }

    public void setThreadPoolExecutor(ThreadPoolExecutor r1) {
        this.mThreadPoolExecutor = r1;
    }
}
