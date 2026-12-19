package com.yy.hiyo.bbs.service;

import androidx.lifecycle.LiveData;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class BbsService$createTagPermission$2 extends Lambda implements Function0<androidx.lifecycle.r<Boolean>> {
    public static final BbsService$createTagPermission$2 INSTANCE = null;

    static {
        INSTANCE = new BbsService$createTagPermission$2();
    }

    BbsService$createTagPermission$2() {
        super(0);
    }

    public static /* synthetic */ void a(Function1 r0, Object r1) {
        invoke$lambda$1(r0, r1);
    }

    public static /* synthetic */ void b(Function1 r0, Object r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void invoke$lambda$1(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final androidx.lifecycle.r<Boolean> invoke() {
        com.yy.hiyo.bbs.base.service.g r0 = (com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class);
        final LiveData<com.yy.hiyo.bbs.base.bean.b> r1 = r0.w1();
        final LiveData<com.yy.hiyo.bbs.base.bean.n0> r2 = r0.Yr();
        final androidx.lifecycle.r<Boolean> r3 = new androidx.lifecycle.r();
        final Function1<com.yy.hiyo.bbs.base.bean.b, Unit> r4 = new AnonymousClass1(r2, r3);
        r3.r(r1, new a(r4));
        final Function1<com.yy.hiyo.bbs.base.bean.n0, Unit> r5 = new AnonymousClass2(r1, r3);
        r3.r(r2, new b(r5));
        return r3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ androidx.lifecycle.r<Boolean> invoke() {
        return invoke();
    }
}
