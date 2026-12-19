package com.yy.hiyo.pk.video.business.bottom;

import androidx.lifecycle.u;
import com.yy.base.utils.r;
import com.yy.hiyo.pk.video.data.entity.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class PkBottomPresenter$configObserver$2 extends Lambda implements Function0<u<h>> {
    final /* synthetic */ PkBottomPresenter this$0;

    PkBottomPresenter$configObserver$2(PkBottomPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PkBottomPresenter r0, h r1) {
        invoke$lambda$1(r0, r1);
    }

    private static final void invoke$lambda$1(PkBottomPresenter r2, h r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L5;
        return;
    L5:
        if (r.f(r3.d()) == true) goto L10;
        PkBottomPresenter.access$setConfig$p(r2, r3);
        h r0 = PkBottomPresenter.access$getConfig$p(r2);
        Intrinsics.e(r0);
        r0.n(false);
        PkBottomPresenter.access$setMCachePkDuration$p(r2, r3.b());
        PkBottomPresenter.access$resumePunishment(r2);
        h r4 = PkBottomPresenter.access$getConfig$p(r2);
        Intrinsics.e(r4);
        PkBottomPresenter.access$setInvitePanelConfig(r2, r4);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u<h> invoke() {
        final PkBottomPresenter r0 = this.this$0;
        return new d(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ u<h> invoke() {
        return invoke();
    }
}
