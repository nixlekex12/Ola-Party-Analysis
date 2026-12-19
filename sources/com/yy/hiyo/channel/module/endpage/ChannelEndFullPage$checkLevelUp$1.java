package com.yy.hiyo.channel.module.endpage;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import com.yy.hiyo.channel.module.endpage.stasrtlevelupgrade.StarLevelUpgradePage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class ChannelEndFullPage$checkLevelUp$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ChannelEndFullPage $endPage;
    final /* synthetic */ StarLevelUpgradePage $page;
    final /* synthetic */ ChannelEndFullPage this$0;

    ChannelEndFullPage$checkLevelUp$1(ChannelEndFullPage r1, ChannelEndFullPage r2, StarLevelUpgradePage r3) {
        this.$endPage = r1;
        this.this$0 = r2;
        this.$page = r3;
        super(0);
    }

    public static /* synthetic */ void a(StarLevelUpgradePage r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(StarLevelUpgradePage r2) {
        Intrinsics.checkNotNullParameter(r2, "$page");
        if (r2.getParent() != null) goto L5;
        return;
    L5:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$endPage.setAlpha(0.0f);
        com.yy.weight.extensions.k.Y(this.$endPage);
        ViewCompat.e(this.$endPage).b(1.0f).o();
        ChannelEndFullPage r0 = this.this$0;
        final StarLevelUpgradePage r1 = this.$page;
        r0.post(new j(r1));
    }
}
