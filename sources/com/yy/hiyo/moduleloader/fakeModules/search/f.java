package com.yy.hiyo.moduleloader.fakeModules.search;

import com.yy.appbase.aab.DMFLaunchController;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import com.yy.hiyo.aab.DFM;
import com.yy.hiyo.moduleloader.p;
import com.yy.hiyo.search.dfm.FakeSearchLaunchController;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends com.yy.appbase.core.b implements com.yy.appbase.aab.b {
    public f() {
    }

    public static /* synthetic */ com.yy.hiyo.search.base.a g(m r0, c0 r1) {
        return l(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.search.base.b h(m r0, c0 r1) {
        return k(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.search.base.c i(m r0, c0 r1) {
        return j(r0, r1);
    }

    private static final com.yy.hiyo.search.base.c j(m r0, c0 r1) {
        return new g();
    }

    private static final com.yy.hiyo.search.base.b k(m r0, c0 r1) {
        return new b();
    }

    private static final com.yy.hiyo.search.base.a l(m r0, c0 r1) {
        return new a();
    }

    @Override // com.yy.appbase.aab.b
    @NotNull
    public <T extends DMFLaunchController> Class<T> a() {
        return FakeSearchLaunchController.class;
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(com.yy.hiyo.search.base.c.class, new c());
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        r1.a(com.yy.hiyo.search.base.b.class, new d());
    L8:
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L12;
        r2.a(com.yy.hiyo.search.base.a.class, new e());
        return;
    }

    @Override // com.yy.appbase.aab.b
    @NotNull
    public String b() {
        return "com.yy.hiyo.search.SearchModuleLoader";
    }

    @Override // com.yy.appbase.aab.b
    @NotNull
    public <T extends DMFLaunchController> T c(@NotNull m r2, @Nullable int[] r3) {
        Intrinsics.checkNotNullParameter(r2, "env");
        return new FakeSearchLaunchController(r2, r3);
    }

    @Override // com.yy.appbase.aab.b
    @NotNull
    public DFM d() {
        return DFM.SEARCH;
    }

    @Override // com.yy.appbase.aab.b
    @NotNull
    public int[] e() {
        return new int[]{com.yy.appbase.a.F};
    }

    @Override // com.yy.appbase.aab.b
    @NotNull
    public com.yy.appbase.core.c f() {
        com.yy.appbase.core.c r0 = p.a.c();
        Intrinsics.e(r0);
        return r0;
    }
}
