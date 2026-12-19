package com.yy.hiyo.pk.video.business.invite;

import androidx.lifecycle.u;
import com.yy.hiyo.pk.video.business.invite.ui.PkInvitePanel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class PkInvitePresenter$configObserver$2 extends Lambda implements Function0<u<com.yy.hiyo.pk.video.data.entity.h>> {
    final /* synthetic */ PkInvitePresenter this$0;

    PkInvitePresenter$configObserver$2(PkInvitePresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PkInvitePresenter r0, com.yy.hiyo.pk.video.data.entity.h r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(PkInvitePresenter r1, com.yy.hiyo.pk.video.data.entity.h r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        return;
    L5:
        PkInvitePresenter.access$setConfig(r1, r2);
        if (PkInvitePresenter.access$isFromActivityMatch$p(r1) == false) goto L12;
        PkInvitePanel r3 = PkInvitePresenter.access$getInvitePanel$p(r1);
        if (r3 == null) goto L10;
        r3.A(PkInvitePresenter.access$getActivityId$p(r1));
    L10:
        PkInvitePresenter.access$setFromActivityMatch$p(r1, false);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u<com.yy.hiyo.pk.video.data.entity.h> invoke() {
        final PkInvitePresenter r0 = this.this$0;
        return new g(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ u<com.yy.hiyo.pk.video.data.entity.h> invoke() {
        return invoke();
    }
}
