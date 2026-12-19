package com.yy.hiyo.pk.video.business.bottom;

import android.text.TextUtils;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.model.i;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class PkBottomPresenter$inviteObserver$2 extends Lambda implements Function0<u<com.yy.hiyo.pk.video.data.entity.c>> {
    final /* synthetic */ PkDataManager $dataManager;
    final /* synthetic */ PkBottomPresenter this$0;

    PkBottomPresenter$inviteObserver$2(PkBottomPresenter r1, PkDataManager r2) {
        this.this$0 = r1;
        this.$dataManager = r2;
        super(0);
    }

    public static /* synthetic */ void a(PkBottomPresenter r0, PkDataManager r1, com.yy.hiyo.pk.video.data.entity.c r2) {
        invoke$lambda$0(r0, r1, r2);
    }

    private static final void invoke$lambda$0(PkBottomPresenter r8, PkDataManager r9, com.yy.hiyo.pk.video.data.entity.c r10) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$dataManager");
        if (r10 != null) goto L5;
        return;
    L5:
        m.l(PkBottomPresenter.TAG, "it.inviteInfo.operation " + r10.b().operation + ", otherUid:" + r10.b().from_uid, new Object[0]);
        long r4 = PkBottomPresenter.access$getMCacheOtherUid$p(r8);
        Long r0 = r10.b().from_uid;
        if (r0 != null) goto L9;
    L10:
        m.d(PkBottomPresenter.TAG, "not equals curOtherUid:" + PkBottomPresenter.access$getMCacheOtherUid$p(r8), new Object[0]);
        return;
    L9:
        if (r4 != r0.longValue()) goto L10;
        Integer r1 = r10.b().operation;
        if (r1 != null) goto L16;
    L18:
        if (r1 == null) goto L27;
        if (r1.intValue() != 2) goto L27;
        if (TextUtils.isEmpty(r10.b().punish_text) == true) goto L25;
        i r11 = r9.q();
        String r2 = r10.b().punish_text;
        Intrinsics.checkNotNullExpressionValue(r2, "it.inviteInfo.punish_text");
        r11.U(r2, 0);
    L25:
        com.yy.base.taskexecutor.u.Z(PkBottomPresenter.access$getTimeRunnable(r8));
        PkBottomPresenter.access$removeView(r8);
        PkReportTrack r12 = PkReportTrack.a;
        long r3 = r10.a().getUid();
        String r13 = r10.b().punish_text;
        Intrinsics.checkNotNullExpressionValue(r13, "it.inviteInfo.punish_text");
        r12.H(r3, r13);
        return;
    L27:
        if (r1 == null) goto L33;
        if (r1.intValue() != 3) goto L33;
        ToastUtils.m(com.yy.base.g.b, R.string.tips_tittle_other_refuse, 0);
        com.yy.base.taskexecutor.u.Z(PkBottomPresenter.access$getTimeRunnable(r8));
        PkBottomPresenter.changeInviteState$default(r8, 1, null, 2, null);
        PkReportTrack.a.K(r10.a().getUid());
        return;
    L33:
        if (r1 != null) goto L36;
        return;
    L36:
        if (r1.intValue() != 4) goto L42;
        com.yy.base.taskexecutor.u.Z(PkBottomPresenter.access$getTimeRunnable(r8));
        PkBottomPresenter.changeInviteState$default(r8, 1, null, 2, null);
        return;
    L42:
        return;
    L16:
        if (r1.intValue() != 1) goto L18;
        Long r14 = r10.b().ttl;
        Intrinsics.checkNotNullExpressionValue(r14, "it.inviteInfo.ttl");
        PkBottomPresenter.access$setMCurCount$p(r8, r14.longValue());
        PkBottomPresenter.access$setMCount$p(r8, PkBottomPresenter.access$getMCurCount$p(r8));
        com.yy.base.taskexecutor.u.Z(PkBottomPresenter.access$getTimeRunnable(r8));
        com.yy.base.taskexecutor.u.X(PkBottomPresenter.access$getTimeRunnable(r8), 990);
        PkBottomPresenter.access$changeInviteState(r8, 2, r10.b());
        PkReportTrack.a.J(r10.a().getUid());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u<com.yy.hiyo.pk.video.data.entity.c> invoke() {
        final PkBottomPresenter r0 = this.this$0;
        final PkDataManager r1 = this.$dataManager;
        return new e(r0, r1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ u<com.yy.hiyo.pk.video.data.entity.c> invoke() {
        return invoke();
    }
}
