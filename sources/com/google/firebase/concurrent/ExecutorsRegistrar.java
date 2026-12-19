package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.annotations.concurrent.Lightweight;
import com.google.firebase.annotations.concurrent.UiThread;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Lazy;
import com.google.firebase.components.Qualified;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {
    static final Lazy<ScheduledExecutorService> BG_EXECUTOR = null;
    static final Lazy<ScheduledExecutorService> BLOCKING_EXECUTOR = null;
    static final Lazy<ScheduledExecutorService> LITE_EXECUTOR = null;
    private static final Lazy<ScheduledExecutorService> SCHEDULER = null;

    static {
        BG_EXECUTOR = new Lazy(new t());
        LITE_EXECUTOR = new Lazy(new u());
        BLOCKING_EXECUTOR = new Lazy(new v());
        SCHEDULER = new Lazy(new w());
    }

    public ExecutorsRegistrar() {
    }

    public static /* synthetic */ ScheduledExecutorService a(ComponentContainer r0) {
        return lambda$getComponents$5(r0);
    }

    public static /* synthetic */ ScheduledExecutorService b() {
        return lambda$static$3();
    }

    private static StrictMode.ThreadPolicy bgPolicy() {
        StrictMode.ThreadPolicy.Builder r0 = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int r1 = Build.VERSION.SDK_INT;
        if (r1 < 23) goto L8;
        n.a(r0);
        if (r1 < 26) goto L8;
        o.a(r0);
    L8:
        return r0.penaltyLog().build();
    }

    public static /* synthetic */ ScheduledExecutorService c() {
        return lambda$static$2();
    }

    public static /* synthetic */ ScheduledExecutorService d() {
        return lambda$static$1();
    }

    public static /* synthetic */ Executor e(ComponentContainer r0) {
        return lambda$getComponents$7(r0);
    }

    public static /* synthetic */ ScheduledExecutorService f(ComponentContainer r0) {
        return lambda$getComponents$6(r0);
    }

    private static ThreadFactory factory(String r2, int r3) {
        return new CustomThreadFactory(r2, r3, null);
    }

    private static ThreadFactory factory(String r1, int r2, StrictMode.ThreadPolicy r3) {
        return new CustomThreadFactory(r1, r2, r3);
    }

    public static /* synthetic */ ScheduledExecutorService g() {
        return lambda$static$0();
    }

    public static /* synthetic */ ScheduledExecutorService h(ComponentContainer r0) {
        return lambda$getComponents$4(r0);
    }

    private static /* synthetic */ ScheduledExecutorService lambda$getComponents$4(ComponentContainer r0) {
        return BG_EXECUTOR.get();
    }

    private static /* synthetic */ ScheduledExecutorService lambda$getComponents$5(ComponentContainer r0) {
        return BLOCKING_EXECUTOR.get();
    }

    private static /* synthetic */ ScheduledExecutorService lambda$getComponents$6(ComponentContainer r0) {
        return LITE_EXECUTOR.get();
    }

    private static /* synthetic */ Executor lambda$getComponents$7(ComponentContainer r0) {
        return UiExecutor.INSTANCE;
    }

    private static /* synthetic */ ScheduledExecutorService lambda$static$0() {
        return scheduled(com.yy.base.taskexecutor.hook.a.e(4, factory("Firebase Background", 10, bgPolicy()), "\u200bcom.google.firebase.concurrent.ExecutorsRegistrar", "com.google.firebase.concurrent.ExecutorsRegistrar#lambda$static$0"));
    }

    private static /* synthetic */ ScheduledExecutorService lambda$static$1() {
        return scheduled(com.yy.base.taskexecutor.hook.a.e(Math.max(2, Runtime.getRuntime().availableProcessors()), factory("Firebase Lite", 0, litePolicy()), "\u200bcom.google.firebase.concurrent.ExecutorsRegistrar", "com.google.firebase.concurrent.ExecutorsRegistrar#lambda$static$1"));
    }

    private static /* synthetic */ ScheduledExecutorService lambda$static$2() {
        return scheduled(com.yy.base.taskexecutor.hook.a.c(factory("Firebase Blocking", 11), "\u200bcom.google.firebase.concurrent.ExecutorsRegistrar", "com.google.firebase.concurrent.ExecutorsRegistrar#lambda$static$2"));
    }

    private static /* synthetic */ ScheduledExecutorService lambda$static$3() {
        return com.yy.base.taskexecutor.hook.a.k(factory("Firebase Scheduler", 0), "\u200bcom.google.firebase.concurrent.ExecutorsRegistrar", "com.google.firebase.concurrent.ExecutorsRegistrar#lambda$static$3");
    }

    private static StrictMode.ThreadPolicy litePolicy() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    private static ScheduledExecutorService scheduled(ExecutorService r2) {
        return new DelegatingScheduledExecutorService(r2, SCHEDULER.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Arrays.asList(new Component[]{Component.builder(Qualified.qualified(Background.class, ScheduledExecutorService.class), new Qualified[]{Qualified.qualified(Background.class, ExecutorService.class), Qualified.qualified(Background.class, Executor.class)}).factory(new p()).build(), Component.builder(Qualified.qualified(Blocking.class, ScheduledExecutorService.class), new Qualified[]{Qualified.qualified(Blocking.class, ExecutorService.class), Qualified.qualified(Blocking.class, Executor.class)}).factory(new q()).build(), Component.builder(Qualified.qualified(Lightweight.class, ScheduledExecutorService.class), new Qualified[]{Qualified.qualified(Lightweight.class, ExecutorService.class), Qualified.qualified(Lightweight.class, Executor.class)}).factory(new r()).build(), Component.builder(Qualified.qualified(UiThread.class, Executor.class)).factory(new s()).build()});
    }
}
