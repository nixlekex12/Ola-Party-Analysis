package com.yy.hiyo.channel.plugins.innerpk.pk.seatbottom;

import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.helper.a;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.PkSeatBottomPresenter;
import com.yy.hiyo.channel.plugins.innerpk.services.b;
import com.yy.hiyo.channel.plugins.innerpk.services.data.AudioInnerPkDataImpl;
import com.yy.hiyo.pk.base.audio.bean.f;
import com.yy.hiyo.pk.base.audio.bean.h;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class InnerPkSeatBottomPresenter extends PkSeatBottomPresenter {

    @NotNull
    private final j l;

    public InnerPkSeatBottomPresenter() {
        this.l = k.b(new InnerPkSeatBottomPresenter$mBinder$2(this));
    }

    private final a Hf() {
        return (a) this.l.getValue();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.PkSeatBottomPresenter
    public void Cf(@NotNull final Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "next");
        m.l("FTA_InnerPk_InnerPkSeatBottomPresenter", "quit pk", new Object[0]);
        ((b) getChannel().c3(b.class)).Th(e(), new InnerPkSeatBottomPresenter$quitPk$1(r4));
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.PkSeatBottomPresenter
    protected void Df() {
        Hf().d(((b) getChannel().c3(b.class)).Nh(e()));
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.PkSeatBottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Hf().a();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.PkSeatBottomPresenter, com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public boolean ua(int r1) {
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.PkSeatBottomPresenter
    protected void uf() {
    }

    @KvoMethodAnnotation(name = "kvo_pkHeartBean", sourceClass = AudioInnerPkDataImpl.class)
    public final void updateHeart(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        f r3 = (f) r2.o();
        if (r3 == null) goto L9;
        wf(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.PkSeatBottomPresenter
    public void xf(@NotNull final Function1<? super Boolean, Unit> r11) {
        Intrinsics.checkNotNullParameter(r11, "next");
        h r0 = jf().getPkPunishment();
        if (r0 == null) goto L8;
        String r1 = r0.b();
        if (r1 == null) goto L8;
        String r4 = r1;
    L9:
        h r2 = jf().getPkPunishment();
        if (r2 == null) goto L15;
        String r3 = r2.a();
        if (r3 == null) goto L15;
        String r7 = r3;
    L16:
        ((b) getChannel().c3(b.class)).bi(e(), r4, 0, r7, true, new InnerPkSeatBottomPresenter$invitePk$1(r11, this));
        return;
    L15:
        r7 = "";
    L8:
        r4 = "";
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.PkSeatBottomPresenter
    protected boolean yf() {
        return true;
    }
}
