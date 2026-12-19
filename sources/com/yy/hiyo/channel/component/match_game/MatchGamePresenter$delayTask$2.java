package com.yy.hiyo.channel.component.match_game;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class MatchGamePresenter$delayTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ MatchGamePresenter this$0;

    MatchGamePresenter$delayTask$2(MatchGamePresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(MatchGamePresenter r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(MatchGamePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        MatchGamePresenter.lf(r1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final MatchGamePresenter r0 = this.this$0;
        return new b(r0);
    }
}
