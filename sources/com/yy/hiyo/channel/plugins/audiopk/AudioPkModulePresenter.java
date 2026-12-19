package com.yy.hiyo.channel.plugins.audiopk;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter;
import com.yy.hiyo.channel.plugins.audiopk.invite.AudioPkInvitePresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.media.LinkMicMediaPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkPresenter;
import com.yy.hiyo.pk.base.audio.bean.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class AudioPkModulePresenter extends IAudioPkModulePresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {

    @NotNull
    public static final a h = null;

    @NotNull
    private static final String i = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
        i = "AudioPkModulePresenter";
    }

    public AudioPkModulePresenter() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final AudioPkContext sf() {
        if (((c) ((AudioPkPresenter) getPresenter(AudioPkPresenter.class)).getMvpContext()).isDestroy() == false) goto L5;
        return null;
    L5:
        T r0 = ((AudioPkPresenter) getPresenter(AudioPkPresenter.class)).getMvpContext();
        if ((r0 instanceof AudioPkContext) == true) goto L8;
        return null;
    L8:
        return (AudioPkContext) r0;
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter
    public void jf() {
        ((AudioPkInvitePresenter) getPresenter(AudioPkInvitePresenter.class)).zf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter
    public int kf() {
        if (nf() != 1) goto L17;
        AudioPkContext r0 = sf();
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

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter
    public long lf() {
        AudioPkContext r0 = sf();
        if (r0 == null) goto L8;
        com.yy.hiyo.pk.base.audio.a r1 = r0.n();
        if (r1 == null) goto L8;
        return r1.getPkFinishTime();
    L8:
        m.l(i, "getPkFinishTimeTamp error 0", new Object[0]);
        return 0;
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter
    @NotNull
    public String mf() {
        AudioPkContext r0 = sf();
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

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter
    public int nf() {
        AudioPkContext r0 = sf();
        if (r0 == null) goto L11;
        com.yy.hiyo.pk.base.audio.a r1 = r0.n();
        if (r1 == null) goto L11;
        if (r1.getPkState() != 100) goto L10;
        return 1;
    L10:
        return 0;
    L11:
        m.l(i, "getPkState error 0", new Object[0]);
        return 0;
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter
    public void pf(@NotNull NotifyDataDefine.a r3) {
        Intrinsics.checkNotNullParameter(r3, "notify");
        if (getChannel().R2().yf().mode != 16) goto L6;
        ((LinkMicMediaPresenter) getPresenter(LinkMicMediaPresenter.class)).Bf(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter
    public void qf(@NotNull com.yy.hiyo.channel.cbase.module.audiopk.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        ((AudioPkInvitePresenter) getPresenter(AudioPkInvitePresenter.class)).Kf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter
    public void rf(@NotNull com.yy.hiyo.channel.cbase.module.audiopk.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        ((AudioPkInvitePresenter) getPresenter(AudioPkInvitePresenter.class)).Pf(r2);
    }
}
