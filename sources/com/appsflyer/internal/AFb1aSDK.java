package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1aSDK implements AFb1bSDK {
    private static final int AFInAppEventParameterName = 0;
    public AFb1iSDK AFInAppEventType;
    public final AFc1ySDK AFKeystoreWrapper;
    private AFc1qSDK AFLogger;
    private AFe1fSDK AFLogger$LogLevel;
    private AFd1xSDK AFVersionDeclaration;
    private AFf1kSDK AppsFlyer2dXConversionCallback;
    private ScheduledExecutorService afDebugLog;
    private PurchaseHandler afErrorLog;
    private AFb1ySDK afErrorLogForExcManagerOnly;
    private AFb1dSDK afInfoLog;
    private AFc1tSDK afRDLog;
    private AFe1tSDK afWarnLog;
    private AFf1eSDK getLevel;
    private AFe1pSDK init;
    private AFa1bSDK onAppOpenAttributionNative;
    private AFa1gSDK onAttributionFailureNative;
    private AFa1iSDK onConversionDataSuccess;
    private AFf1sSDK onDeepLinkingNative;
    private AFc1sSDK onInstallConversionDataLoadedNative;
    private AFc1cSDK onInstallConversionFailureNative;
    private AFb1tSDK onResponse;
    private AFb1sSDK onResponseErrorNative;
    private AFb1eSDK onResponseNative;
    private ExecutorService valueOf;
    private ExecutorService values;

    static class AFa1ySDK implements ThreadFactory {
        private static final AtomicInteger AFInAppEventType = null;
        private final AtomicInteger AFInAppEventParameterName;

        static {
            AFInAppEventType = new AtomicInteger();
        }

        public AFa1ySDK() {
            this.AFInAppEventParameterName = new AtomicInteger();
            AFInAppEventType.incrementAndGet();
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable r6) {
            int r0 = AFInAppEventType.get();
            int r1 = this.AFInAppEventParameterName.incrementAndGet();
            StringBuilder r3 = new StringBuilder("queue-");
            r3.append(r0);
            r3.append("-");
            r3.append(r1);
            return new com.yy.base.taskexecutor.hook.f(r6, r3.toString(), "\u200bcom.appsflyer.internal.AFb1aSDK$AFa1ySDK", "com.appsflyer.internal.AFb1aSDK$AFa1ySDK#newThread");
        }
    }

    static {
        AFInAppEventParameterName = (int) TimeUnit.SECONDS.toMillis(30);
    }

    public AFb1aSDK() {
        this.AFKeystoreWrapper = new AFc1ySDK();
    }

    public static /* synthetic */ void a(Runnable r0, ThreadPoolExecutor r1) {
        valueOf(r0, r1);
    }

    @NonNull
    private synchronized AFc1sSDK onAppOpenAttribution() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.onInstallConversionDataLoadedNative != null) goto L6;
        this.onInstallConversionDataLoadedNative = new AFc1sSDK(this);     // Catch: Throwable -> L9
    L6:
        AFc1sSDK r0 = this.onInstallConversionDataLoadedNative;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @NonNull
    private synchronized AFc1qSDK onResponse() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.AFLogger != null) goto L6;
        this.AFLogger = new AFc1qSDK(new AFc1lSDK(AFInAppEventParameterName), AFKeystoreWrapper());     // Catch: Throwable -> L9
    L6:
        AFc1qSDK r0 = this.AFLogger;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    private static /* synthetic */ void valueOf(Runnable r0, ThreadPoolExecutor r1) {
        r1.getQueue().put(r0);     // Catch: InterruptedException -> L4
        return;
    L4:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("could not create executor for queue", e);
        Thread.currentThread().interrupt();
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized AFb1dSDK AFInAppEventParameterName() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.afInfoLog != null) goto L10;
        AFc1ySDK r1 = init();     // Catch: Throwable -> L13
        Context r3 = this.AFKeystoreWrapper.valueOf;     // Catch: Throwable -> L13
        if (r3 == null) goto L9;
        this.afInfoLog = new AFb1dSDK(r1, new AFb1gSDK(AFa1dSDK.AFInAppEventParameterName(r3)));     // Catch: Throwable -> L13
        goto L10
    L9:
        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");     // Catch: Throwable -> L13
    L10:
        AFb1dSDK r0 = this.afInfoLog;     // Catch: Throwable -> L13
        monitor-exit(this);
        return r0;
    }

    @NonNull
    public final synchronized ExecutorService AFInAppEventType() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.values != null) goto L6;
        this.values = com.yy.base.taskexecutor.hook.a.h("\u200bcom.appsflyer.internal.AFb1aSDK", "com.appsflyer.internal.AFb1aSDK#AFInAppEventType");     // Catch: Throwable -> L9
    L6:
        ExecutorService r0 = this.values;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized ExecutorService AFKeystoreWrapper() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.valueOf != null) goto L6;
        this.valueOf = com.yy.base.taskexecutor.hook.a.b("\u200bcom.appsflyer.internal.AFb1aSDK", "com.appsflyer.internal.AFb1aSDK#AFKeystoreWrapper");     // Catch: Throwable -> L9
    L6:
        ExecutorService r0 = this.valueOf;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized AFc1tSDK AFLogger() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.afRDLog != null) goto L6;
        AFb1uSDK r5 = new AFb1uSDK(afErrorLog());     // Catch: Throwable -> L9
        AFe1uSDK r7 = new AFe1uSDK(AFInAppEventParameterName(), r5);     // Catch: Throwable -> L9
        this.afRDLog = new AFc1tSDK(new AFe1vSDK(), AFInAppEventParameterName(), onInstallConversionDataLoadedNative(), r5, new AFc1nSDK(onResponse(), AFInAppEventParameterName(), AppsFlyerProperties.getInstance(), onAppOpenAttributionNative()), r7, afWarnLog());     // Catch: Throwable -> L9
    L6:
        AFc1tSDK r0 = this.afRDLog;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final AFe1tSDK AFLogger$LogLevel() {
        if (this.afWarnLog != null) goto L10;
        Context r1 = this.AFKeystoreWrapper.valueOf;
        if (r1 == null) goto L8;
        this.afWarnLog = new AFb1lSDK(r1);
        goto L10
    L8:
        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
    L10:
        return this.afWarnLog;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final AFf1eSDK AFVersionDeclaration() {
        if (this.getLevel != null) goto L10;
        Context r1 = this.AFKeystoreWrapper.valueOf;
        if (r1 == null) goto L8;
        this.getLevel = new AFf1fSDK(r1);
        goto L10
    L8:
        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
    L10:
        return this.getLevel;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final AFf1sSDK AppsFlyer2dXConversionCallback() {
        if (this.onDeepLinkingNative != null) goto L6;
        this.onDeepLinkingNative = new AFf1qSDK();
    L6:
        return this.onDeepLinkingNative;
    }

    @NonNull
    public final synchronized AFb1tSDK afDebugLog() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.onResponse != null) goto L6;
        this.onResponse = new AFb1tSDK(init(), AFInAppEventParameterName());     // Catch: Throwable -> L9
    L6:
        AFb1tSDK r0 = this.onResponse;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final AFb1fSDK afErrorLog() {
        Context r1 = this.AFKeystoreWrapper.valueOf;
        if (r1 == null) goto L7;
        return new AFb1gSDK(AFa1dSDK.AFInAppEventParameterName(r1));
    L7:
        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized AFf1kSDK afErrorLogForExcManagerOnly() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.AppsFlyer2dXConversionCallback != null) goto L6;
        this.AppsFlyer2dXConversionCallback = new AFf1kSDK();     // Catch: Throwable -> L9
    L6:
        AFf1kSDK r0 = this.AppsFlyer2dXConversionCallback;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized PurchaseHandler afInfoLog() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.afErrorLog != null) goto L6;
        this.afErrorLog = new PurchaseHandler(this);     // Catch: Throwable -> L9
    L6:
        PurchaseHandler r0 = this.afErrorLog;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized AFe1fSDK afRDLog() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.AFLogger$LogLevel != null) goto L6;
        this.AFLogger$LogLevel = new AFe1fSDK(afErrorLog());     // Catch: Throwable -> L9
    L6:
        AFe1fSDK r0 = this.AFLogger$LogLevel;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized AFd1xSDK afWarnLog() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.AFVersionDeclaration != null) goto L6;
        com.yy.base.taskexecutor.hook.g r0 = new com.yy.base.taskexecutor.hook.g(2, 6, 300, TimeUnit.SECONDS, new AnonymousClass4(), new AFa1ySDK(), "\u200bcom.appsflyer.internal.AFb1aSDK", "com.appsflyer.internal.AFb1aSDK#afWarnLog");     // Catch: Throwable -> L9
        r0.setRejectedExecutionHandler(new f());     // Catch: Throwable -> L9
        this.AFVersionDeclaration = new AFd1xSDK(r0);     // Catch: Throwable -> L9
    L6:
        AFd1xSDK r1 = this.AFVersionDeclaration;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r1;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized AFb1ySDK getLevel() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.afErrorLogForExcManagerOnly != null) goto L6;
        this.afErrorLogForExcManagerOnly = new AFb1vSDK();     // Catch: Throwable -> L9
    L6:
        AFb1ySDK r0 = this.afErrorLogForExcManagerOnly;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized AFc1ySDK init() {
        monitor-enter(this);
        AFc1ySDK r0 = this.AFKeystoreWrapper;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized AFc1cSDK onAppOpenAttributionNative() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.onInstallConversionFailureNative != null) goto L6;
        this.onInstallConversionFailureNative = new AFc1cSDK(AFInAppEventParameterName(), afErrorLog());     // Catch: Throwable -> L9
    L6:
        AFc1cSDK r0 = this.onInstallConversionFailureNative;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final AFa1iSDK onAttributionFailureNative() {
        if (this.onConversionDataSuccess != null) goto L6;
        this.onConversionDataSuccess = new AFa1iSDK();
    L6:
        return this.onConversionDataSuccess;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final AFb1eSDK onConversionDataSuccess() {
        if (this.onResponseNative != null) goto L6;
        this.onResponseNative = new AFa1wSDK();
    L6:
        return this.onResponseNative;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final /* synthetic */ AFc1wSDK onDeepLinking() {
        return onAppOpenAttribution();
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final AFa1gSDK onDeepLinkingNative() {
        if (this.onAttributionFailureNative != null) goto L6;
        this.onAttributionFailureNative = new AFa1kSDK();
    L6:
        return this.onAttributionFailureNative;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized AFe1pSDK onInstallConversionDataLoadedNative() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.init != null) goto L6;
        this.init = new AFe1pSDK(init(), new AFe1wSDK());     // Catch: Throwable -> L9
    L6:
        AFe1pSDK r0 = this.init;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized AFa1bSDK onInstallConversionFailureNative() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.onAppOpenAttributionNative != null) goto L6;
        this.onAppOpenAttributionNative = new AFa1jSDK(init());     // Catch: Throwable -> L9
    L6:
        AFa1bSDK r0 = this.onAppOpenAttributionNative;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized AFb1sSDK onResponseErrorNative() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.onResponseErrorNative != null) goto L6;
        this.onResponseErrorNative = new AFb1sSDK(this);     // Catch: Throwable -> L9
    L6:
        AFb1sSDK r0 = this.onResponseErrorNative;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final AFb1iSDK onResponseNative() {
        if (this.AFInAppEventType != null) goto L6;
        this.AFInAppEventType = new AFb1jSDK(AFInAppEventType(), onResponseErrorNative());
    L6:
        return this.AFInAppEventType;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final AFc1nSDK valueOf() {
        return new AFc1nSDK(onResponse(), AFInAppEventParameterName(), AppsFlyerProperties.getInstance(), onAppOpenAttributionNative());
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    @NonNull
    public final synchronized ScheduledExecutorService values() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.afDebugLog != null) goto L6;
        this.afDebugLog = com.yy.base.taskexecutor.hook.a.f(2, "\u200bcom.appsflyer.internal.AFb1aSDK", "com.appsflyer.internal.AFb1aSDK#values");     // Catch: Throwable -> L9
    L6:
        ScheduledExecutorService r0 = this.afDebugLog;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }
}
