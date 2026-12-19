package com.yy.hiyo.channel.plugins.innerpk.pk.timer;

import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.event.kvo.helper.a;
import com.yy.hiyo.channel.plugins.audiopk.pk.timer.PkTimerPresenter;
import com.yy.hiyo.channel.plugins.innerpk.services.data.AudioInnerPkDataImpl;
import com.yy.hiyo.pk.base.audio.bean.f;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class InnerPkTimerPresenter extends PkTimerPresenter {

    @NotNull
    private final j m;

    public InnerPkTimerPresenter() {
        this.m = k.b(new InnerPkTimerPresenter$mBinder$2(this));
    }

    private final a Lf() {
        return (a) this.m.getValue();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.timer.PkTimerPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Lf().a();
    }

    @KvoMethodAnnotation(name = "kvo_pkHeartBean", sourceClass = AudioInnerPkDataImpl.class)
    public final void updateHeart(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        f r3 = (f) r2.o();
        if (r3 == null) goto L9;
        xf(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.timer.PkTimerPresenter
    protected void yf() {
        Lf().d(((com.yy.hiyo.channel.plugins.innerpk.services.b) getChannel().c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class)).Nh(e()));
    }
}
