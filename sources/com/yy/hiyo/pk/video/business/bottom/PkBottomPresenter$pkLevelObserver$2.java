package com.yy.hiyo.pk.video.business.bottom;

import androidx.lifecycle.u;
import com.yy.hiyo.pk.video.business.invite.ui.PkReInviteDialog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class PkBottomPresenter$pkLevelObserver$2 extends Lambda implements Function0<u<com.yy.hiyo.pk.video.data.entity.d>> {
    final /* synthetic */ PkBottomPresenter this$0;

    PkBottomPresenter$pkLevelObserver$2(PkBottomPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PkBottomPresenter r0, com.yy.hiyo.pk.video.data.entity.d r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(PkBottomPresenter r1, com.yy.hiyo.pk.video.data.entity.d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PkReInviteDialog r3 = PkBottomPresenter.access$getMReInvitePanel$p(r1);
        if (r3 == null) goto L6;
        r3.U(r2);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u<com.yy.hiyo.pk.video.data.entity.d> invoke() {
        final PkBottomPresenter r0 = this.this$0;
        return new f(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ u<com.yy.hiyo.pk.video.data.entity.d> invoke() {
        return invoke();
    }
}
