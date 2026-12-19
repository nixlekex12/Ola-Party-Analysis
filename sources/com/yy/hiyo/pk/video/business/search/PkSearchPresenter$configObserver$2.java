package com.yy.hiyo.pk.video.business.search;

import androidx.lifecycle.u;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class PkSearchPresenter$configObserver$2 extends Lambda implements Function0<u<com.yy.hiyo.pk.video.data.entity.h>> {
    final /* synthetic */ PkSearchPresenter this$0;

    PkSearchPresenter$configObserver$2(PkSearchPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PkSearchPresenter r0, com.yy.hiyo.pk.video.data.entity.h r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(PkSearchPresenter r1, com.yy.hiyo.pk.video.data.entity.h r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        return;
    L5:
        PkSearchPresenter.access$setConfig(r1, r2);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u<com.yy.hiyo.pk.video.data.entity.h> invoke() {
        final PkSearchPresenter r0 = this.this$0;
        return new j(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ u<com.yy.hiyo.pk.video.data.entity.h> invoke() {
        return invoke();
    }
}
