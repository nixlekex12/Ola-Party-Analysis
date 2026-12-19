package com.yy.hiyo.share.hagoshare.selectpage.main.domain;

import androidx.lifecycle.t;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.kvomodule.module.ImModule;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class GetRecentSessionUseCase {
    public GetRecentSessionUseCase() {
    }

    public static /* synthetic */ void a(Function1 r0, Object r1) {
        c(r0, r1);
    }

    private static final void c(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    public final void b(@NotNull final com.yy.base.callback.a<List<com.yy.hiyo.share.hagoshare.selectpage.main.data.a>> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        t<List<?>> r0 = ((ImModule) e.i(ImModule.class)).f0();
        final Function1<List<?>, Unit> r1 = new GetRecentSessionUseCase$invoke$1(r3);
        r0.k(new c(r1));
    }
}
