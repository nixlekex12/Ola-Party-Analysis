package com.yy.hiyo.channel.plugins.audiopk.pk;

import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbsAudioPkPresenter extends BaseChannelPresenter<b, AudioPkContext> implements a {
    public AbsAudioPkPresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(c r1, boolean r2) {
        mf((b) r1, r2);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void T5(@NotNull String r1, int r2, int r3) {
        a.C1545a.f(this, r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final com.yy.hiyo.pk.base.audio.a jf() {
        return ((AudioPkContext) getMvpContext()).n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final com.yy.hiyo.pk.base.audio.b kf() {
        if ((((AudioPkContext) getMvpContext()).n() instanceof com.yy.hiyo.pk.base.audio.b) == false) goto L6;
        com.yy.hiyo.pk.base.audio.a r0 = ((AudioPkContext) getMvpContext()).n();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.pk.base.audio.AudioPkExtData");
        return (com.yy.hiyo.pk.base.audio.b) r0;
    L6:
        return null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void la(c r1) {
        pf((b) r1);
    }

    public final void lf(@NotNull com.yy.hiyo.channel.plugins.audiopk.room.b r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "page");
    }

    public final void mf(@NotNull b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        lf((com.yy.hiyo.channel.plugins.audiopk.room.b) r2, r3);
    }

    public final void nf(@NotNull com.yy.hiyo.channel.plugins.audiopk.room.b r2) {
        Intrinsics.checkNotNullParameter(r2, "page");
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkEnd(@NotNull String r1) {
        a.C1545a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkPunish(@NotNull String r1) {
        a.C1545a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkShowResult(@NotNull String r1) {
        a.C1545a.c(this, r1);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkStart(@NotNull String r1) {
        a.C1545a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPking(@NotNull String r1) {
        a.C1545a.e(this, r1);
    }

    public final void pf(@Nullable b r2) {
        super.la(r2);
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.room.AudioPkPage");
        nf((com.yy.hiyo.channel.plugins.audiopk.room.b) r2);
    }
}
