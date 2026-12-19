package com.yy.hiyo.pk.video.business.region;

import androidx.lifecycle.u;
import biz.ActivityEntry;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class PkRegionPresenter$mDataObserver$2 extends Lambda implements Function0<u<ActivityEntry>> {
    final /* synthetic */ PkRegionPresenter this$0;

    PkRegionPresenter$mDataObserver$2(PkRegionPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PkRegionPresenter r0, ActivityEntry r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(PkRegionPresenter r1, ActivityEntry r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (PkRegionPresenter.access$isShowing$p(r1) == false) goto L6;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        PkRegionPresenter.access$showActivity(r1, r2);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u<ActivityEntry> invoke() {
        final PkRegionPresenter r0 = this.this$0;
        return new g(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ u<ActivityEntry> invoke() {
        return invoke();
    }
}
