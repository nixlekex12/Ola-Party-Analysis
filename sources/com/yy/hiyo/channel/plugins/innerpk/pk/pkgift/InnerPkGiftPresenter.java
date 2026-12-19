package com.yy.hiyo.channel.plugins.innerpk.pk.pkgift;

import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.event.kvo.helper.a;
import com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.AudioPKGiftPresenter;
import com.yy.hiyo.channel.plugins.innerpk.services.data.AudioInnerPkDataImpl;
import com.yy.hiyo.pk.base.audio.bean.c;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class InnerPkGiftPresenter extends AudioPKGiftPresenter {

    @NotNull
    private final j o;

    public InnerPkGiftPresenter() {
        this.o = k.b(new InnerPkGiftPresenter$binder$2(this));
    }

    private final a Ff() {
        return (a) this.o.getValue();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.AudioPKGiftPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Ff().a();
    }

    @KvoMethodAnnotation(name = "kvo_pkGiftAction", sourceClass = AudioInnerPkDataImpl.class)
    public final void updatePkGiftAction(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Cf((c) r2.o());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.AudioPKGiftPresenter
    public void xf() {
        Ff().d(((com.yy.hiyo.channel.plugins.innerpk.services.b) getChannel().c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class)).Nh(e()));
    }
}
