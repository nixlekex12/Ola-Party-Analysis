package com.yy.hiyo.pk.video.business.follow;

import androidx.lifecycle.u;
import com.yy.base.logger.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.show.api.pk.PkPhaseInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class PkFollowPresenter$mObserver$2 extends Lambda implements Function0<u<PkPhaseInfo>> {
    final /* synthetic */ PkFollowPresenter this$0;

    PkFollowPresenter$mObserver$2(PkFollowPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PkFollowPresenter r0, PkPhaseInfo r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(PkFollowPresenter r5, PkPhaseInfo r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        long r0 = PkFollowPresenter.access$getMOpponentUid$p(r5);
        Long r2 = r6.other_pk_info.uid;
        if (r2 != null) goto L6;
    L7:
        Long r1 = r6.other_pk_info.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "it.other_pk_info.uid");
        long r3 = r1.longValue();
        String r4 = r6.other_pk_info.room_id;
        Intrinsics.checkNotNullExpressionValue(r4, "it.other_pk_info.room_id");
        PkFollowPresenter.access$updateOpponentInfo(r5, r3, r4);
    L8:
        long r7 = PkFollowPresenter.access$getMOwnerUid$p(r5);
        Long r8 = r6.pk_info.uid;
        if (r8 != null) goto L12;
    L13:
        Long r9 = r6.pk_info.uid;
        Intrinsics.checkNotNullExpressionValue(r9, "it.pk_info.uid");
        PkFollowPresenter.access$updateOwnerInfo(r5, r9.longValue());
    L14:
        m.l(r5.getTAG(), "PkRoomDatachange mOwnerId：" + PkFollowPresenter.access$getMOwnerUid$p(r5) + " ,mOpponentUid=" + PkFollowPresenter.access$getMOpponentUid$p(r5), new Object[0]);
        return;
    L12:
        if (r7 == r8.longValue()) goto L14;
    L6:
        if (r0 == r2.longValue()) goto L8;
        goto L7
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u<PkPhaseInfo> invoke() {
        final PkFollowPresenter r0 = this.this$0;
        return new a(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ u<PkPhaseInfo> invoke() {
        return invoke();
    }
}
