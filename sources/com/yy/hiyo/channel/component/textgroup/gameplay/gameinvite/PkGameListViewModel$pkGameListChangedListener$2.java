package com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite;

import com.yy.hiyo.game.service.callback.x;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class PkGameListViewModel$pkGameListChangedListener$2 extends Lambda implements Function0<x> {
    final /* synthetic */ PkGameListViewModel this$0;

    PkGameListViewModel$pkGameListChangedListener$2(PkGameListViewModel r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PkGameListViewModel r0, List r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(PkGameListViewModel r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        PkGameListViewModel.cf(r2);
        return;
    L11:
        PkGameListViewModel.bf(r2).q(com.yy.architecture.b.c(r3));
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        PkGameListViewModel.df(r2, r3);
        return;
    L5:
        if (r3.isEmpty() == true) goto L8;
        r0 = false;
        goto L9
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final x invoke() {
        final PkGameListViewModel r0 = this.this$0;
        return new i(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ x invoke() {
        return invoke();
    }
}
