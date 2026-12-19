package com.yy.base.env;

import android.content.Context;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.bridge.FrameworkBridge;
import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import com.yy.base.taskexecutor.threadpool.YYNormalThreadPoolExecutor;
import com.yy.base.utils.d1;
import com.yy.base.utils.u;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements com.yy.base.bridge.d {

    @NotNull
    public static final a a = null;

    @Nullable
    private static b b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@Nullable b r1) {
            d.i(r1);
        }
    }

    public interface b {
        boolean z1();
    }

    static {
        a = new a(null);
    }

    public d() {
    }

    public static /* synthetic */ com.yy.base.bridge.c h(Context r0) {
        return j(r0);
    }

    public static final /* synthetic */ void i(b r0) {
        b = r0;
    }

    private static final com.yy.base.bridge.c j(Context r1) {
        return new com.yy.framework.core.ui.dialog.frame.h(r1);
    }

    public static final void k(@Nullable b r1) {
        a.a(r1);
    }

    @Override // com.yy.base.bridge.d
    public int a() {
        return com.yy.base.utils.g.c();
    }

    @Override // com.yy.base.bridge.d
    public boolean b() {
        return com.yy.base.utils.g.e();
    }

    @Override // com.yy.base.bridge.d
    @NotNull
    public ExecutorService c() {
        if (com.yy.base.g.f == false) goto L5;
        YYNormalThreadPoolExecutor.UncaughtThrowableStrategy r0 = YYNormalThreadPoolExecutor.UncaughtThrowableStrategy.THROW;
    L6:
        YYNormalThreadPoolExecutor.UncaughtThrowableStrategy r8 = r0;
        int r2 = u.f();
        if (com.yy.base.g.c() == false) goto L10;
        int r1 = u.f();
    L13:
        if (r1 > r2) goto L15;
        r1 = r2 + 1;
    L15:
        YYNormalThreadPoolExecutor r3 = new YYNormalThreadPoolExecutor(r2, r1, 30, TimeUnit.SECONDS, new com.yy.base.taskexecutor.a("GracePoolExecutor"), r8);
        ThreadPoolManager.m().e(r3, "Grace");
        return r3;
    L10:
        if (com.yy.base.g.e != 2) goto L12;
        r1 = 32;
        goto L13
    L12:
        r1 = 64;
        goto L13
    L5:
        r0 = YYNormalThreadPoolExecutor.UncaughtThrowableStrategy.LOG;
        goto L6
    }

    @Override // com.yy.base.bridge.d
    @NotNull
    public com.yy.yylite.hiido.bridge.a d() {
        b r0 = b;
        if (r0 == null) goto L5;
        boolean r1 = r0.z1();
    L6:
        if (r1 == false) goto L8;
        String r2 = "b156b506d02ff7378eefad7e354b79f7";
    L9:
        com.yy.yylite.hiido.bridge.a.C2735a r3 = new com.yy.yylite.hiido.bridge.a.C2735a().a("HagoParty-android").b(r2).f(50402);
        String r4 = com.yy.base.utils.a.d(com.yy.base.g.b);
        Intrinsics.checkNotNullExpressionValue(r4, "getChannelID(RuntimeContext.sApplicationContext)");
        return r3.d(r4).e(r1).c();
    L8:
        r2 = "2d48c594e0244dc0a8e06483a9fc3d47";
        goto L9
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.base.bridge.d
    @NotNull
    public FrameworkBridge.b e() {
        return new c();
    }

    @Override // com.yy.base.bridge.d
    public boolean f() {
        if (d1.q() == true) goto L5;
        return false;
    L5:
        if (d1.g("init_hg_router_async", false) == false) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.base.bridge.d
    public boolean g() {
        return com.yy.base.bridge.d.a.a(this);
    }

    @Override // com.yy.base.bridge.d
    @Nullable
    public c0 getServiceManager() {
        return ServiceManagerProxy.d();
    }
}
