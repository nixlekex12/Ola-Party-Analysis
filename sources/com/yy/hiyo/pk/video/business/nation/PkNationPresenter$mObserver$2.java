package com.yy.hiyo.pk.video.business.nation;

import androidx.lifecycle.u;
import com.yy.base.logger.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.show.api.pk.PkPhaseInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class PkNationPresenter$mObserver$2 extends Lambda implements Function0<u<PkPhaseInfo>> {
    final /* synthetic */ PkNationPresenter this$0;

    PkNationPresenter$mObserver$2(PkNationPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PkNationPresenter r0, PkPhaseInfo r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(PkNationPresenter r5, PkPhaseInfo r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        long r0 = PkNationPresenter.access$getMOpponentUid$p(r5);
        Long r2 = r6.other_pk_info.uid;
        if (r2 != null) goto L6;
    L12:
        PkNationPresenter.access$showPkNationView(r5);
        m.l(PkNationPresenter.TAG, "On PkPhaseInfo Changed! ", new Object[0]);
        return;
    L6:
        if (r0 != r2.longValue()) goto L12;
        long r1 = PkNationPresenter.access$getMOwnerUid$p(r5);
        Long r7 = r6.pk_info.uid;
        if (r7 == null) goto L12;
        if (r1 != r7.longValue()) goto L12;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u<PkPhaseInfo> invoke() {
        final PkNationPresenter r0 = this.this$0;
        return new b(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ u<PkPhaseInfo> invoke() {
        return invoke();
    }
}
