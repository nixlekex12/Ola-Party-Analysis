package com.yy.hiyo.pk.video.business.ranking;

import androidx.lifecycle.u;
import com.yy.base.logger.m;
import com.yy.hiyo.pk.video.data.entity.q;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class PkRankingPresenter$mRankingDataObserver$2 extends Lambda implements Function0<u<q>> {
    final /* synthetic */ PkRankingPresenter this$0;

    PkRankingPresenter$mRankingDataObserver$2(PkRankingPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PkRankingPresenter r0, q r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(PkRankingPresenter r3, q r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l(com.yy.appbase.extensions.b.a(r3), "onUpdateRankingData server: " + r4, new Object[0]);
        PkRankingPresenter.access$onUpdateRankingData(r3, r4.b(), r4.a());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u<q> invoke() {
        final PkRankingPresenter r0 = this.this$0;
        return new d(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ u<q> invoke() {
        return invoke();
    }
}
