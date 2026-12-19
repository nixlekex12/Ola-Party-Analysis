package com.yy.hiyo.gamelist.home.adapter.item.gameevaluate;

import android.text.Spannable;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class GameEvaluateItemHolder$onBindView$1 extends Lambda implements Function1<Spannable, Unit> {
    final /* synthetic */ GameEvaluateItemHolder this$0;

    GameEvaluateItemHolder$onBindView$1(GameEvaluateItemHolder r1) {
        this.this$0 = r1;
        super(1);
    }

    public static /* synthetic */ void a(GameEvaluateItemHolder r0, Spannable r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(GameEvaluateItemHolder r1, Spannable r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$it");
        GameEvaluateItemHolder.Z(r1, r2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Spannable r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull final Spannable r4) {
        Intrinsics.checkNotNullParameter(r4, "it");
        GameEvaluateItemHolder.Y(this.this$0).setText(r4);
        YYTextView r0 = GameEvaluateItemHolder.Y(this.this$0);
        final GameEvaluateItemHolder r1 = this.this$0;
        r0.post(new b(r1, r4));
    }
}
