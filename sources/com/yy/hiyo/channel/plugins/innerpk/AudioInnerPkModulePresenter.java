package com.yy.hiyo.channel.plugins.innerpk;

import android.util.Pair;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.module.audiopk.IAudioInnerPkModulePresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.innerpk.invite.InnerPkInvitePresenter;
import com.yy.hiyo.channel.plugins.innerpk.room.AudioInnerPkPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import com.yy.hiyo.pk.base.audio.bean.i;
import com.yy.hiyo.pk.base.audio.bean.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AudioInnerPkModulePresenter extends IAudioInnerPkModulePresenter<b, ChannelPageContext<b>> {
    public AudioInnerPkModulePresenter() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final AudioPkContext qf() {
        if (((c) ((AudioInnerPkPresenter) getPresenter(AudioInnerPkPresenter.class)).getMvpContext()).isDestroy() == false) goto L5;
        return null;
    L5:
        T r0 = ((AudioInnerPkPresenter) getPresenter(AudioInnerPkPresenter.class)).getMvpContext();
        if ((r0 instanceof AudioPkContext) == true) goto L8;
        return null;
    L8:
        return (AudioPkContext) r0;
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioInnerPkModulePresenter
    public void jf(@NotNull String r3, @NotNull final Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        ((com.yy.hiyo.channel.plugins.innerpk.services.b) getChannel().c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class)).Zh(r3, new AudioInnerPkModulePresenter$getInnerPkEntry$1(r4));
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioInnerPkModulePresenter
    public int kf() {
        if (nf() != 1) goto L17;
        AudioPkContext r0 = qf();
        if (r0 == null) goto L19;
        com.yy.hiyo.pk.base.audio.a r1 = r0.n();
        if (r1 == null) goto L20;
        i r2 = r1.getOwnPkScore();
        long r3 = 0;
        if (r2 == null) goto L11;
        long r4 = r2.b();
    L12:
        i r5 = r1.getOtherPkScore();
        if (r5 == null) goto L16;
        r3 = r5.b();
    L16:
        return Math.min((int) r4, (int) r3);
    L11:
        r4 = 0;
        goto L12
    L20:
        return 0;
    L19:
        return 0;
    L17:
        return 0;
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioInnerPkModulePresenter
    public long lf() {
        AudioPkContext r0 = qf();
        if (r0 == null) goto L8;
        com.yy.hiyo.pk.base.audio.a r1 = r0.n();
        if (r1 == null) goto L8;
        return r1.getPkFinishTime();
    L8:
        m.l("FTA_InnerPk_AudioInnerPkModulePresenter", "getPkFinishTimeTamp error 0", new Object[0]);
        return 0;
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioInnerPkModulePresenter
    @NotNull
    public String mf() {
        AudioPkContext r0 = qf();
        if (r0 == null) goto L9;
        com.yy.hiyo.pk.base.audio.a r1 = r0.n();
        if (r1 == null) goto L11;
        String r2 = r1.getPkId();
        if (r2 == null) goto L12;
        return r2;
    L12:
        return "";
    L11:
        return "";
    L9:
        return "";
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioInnerPkModulePresenter
    public int nf() {
        AudioPkContext r0 = qf();
        if (r0 == null) goto L11;
        com.yy.hiyo.pk.base.audio.a r1 = r0.n();
        if (r1 == null) goto L11;
        if (r1.getPkState() != 100) goto L10;
        return 1;
    L10:
        return 0;
    L11:
        m.l("FTA_InnerPk_AudioInnerPkModulePresenter", "getPkState error 0", new Object[0]);
        return 0;
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioInnerPkModulePresenter
    @NotNull
    public Pair<List<Long>, List<Long>> pf() {
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = ((com.yy.hiyo.channel.plugins.innerpk.services.b) getChannel().c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class)).Nh(e()).getOwnSeats().iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        j r4 = (j) r3.next();
        Long r8 = r4.d().uid;
        Intrinsics.checkNotNullExpressionValue(r8, "it.user.uid");
        if (r8.longValue() <= 0) goto L4;
        Long r5 = r4.d().uid;
        Intrinsics.checkNotNullExpressionValue(r5, "it.user.uid");
        r1.add(r5);
        goto L4
    L8:
        Iterator<T> r0 = ((com.yy.hiyo.channel.plugins.innerpk.services.b) getChannel().c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class)).Nh(e()).getOtherSeats().iterator();
    L10:
        if (r0.hasNext() == false) goto L15;
        j r6 = (j) r0.next();
        Long r7 = r6.d().uid;
        Intrinsics.checkNotNullExpressionValue(r7, "it.user.uid");
        if (r7.longValue() <= 0) goto L10;
        Long r9 = r6.d().uid;
        Intrinsics.checkNotNullExpressionValue(r9, "it.user.uid");
        r2.add(r9);
        goto L10
    L15:
        return new Pair(r1, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioInnerPkModulePresenter
    public void showInvitePanel() {
        ((InnerPkInvitePresenter) getPresenter(InnerPkInvitePresenter.class)).showInvitePanel();
    }
}
