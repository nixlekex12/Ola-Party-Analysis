package com.yy.hiyo.channel.plugins.audiopk.room.seat;

import com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkContributionPresenter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class AudioPkSeatPresenter$pendingDismissDialogTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ AudioPkSeatPresenter this$0;

    AudioPkSeatPresenter$pendingDismissDialogTask$2(AudioPkSeatPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(AudioPkSeatPresenter r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(AudioPkSeatPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (AudioPkSeatPresenter.Yg(r1).m() == false) goto L6;
        AudioPkSeatPresenter.Yg(r1).a();
    L6:
        if (AudioPkSeatPresenter.ah(r1) == true) goto L9;
        ((PkContributionPresenter) r1.getPresenter(PkContributionPresenter.class)).fg();
        return;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final AudioPkSeatPresenter r0 = this.this$0;
        return new i(r0);
    }
}
