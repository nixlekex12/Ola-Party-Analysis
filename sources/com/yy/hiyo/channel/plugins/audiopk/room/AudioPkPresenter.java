package com.yy.hiyo.channel.plugins.audiopk.room;

import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.plugins.audiopk.pk.AudioPkReportTrack;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class AudioPkPresenter extends AbsPluginPresenter implements t {

    @NotNull
    private final a l;

    public static final class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ AudioPkPresenter a;

        a(AudioPkPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void JI(boolean r1, @Nullable ChannelDetailInfo r2, @Nullable x r3) {
            if (r1 == false) goto L5;
            AudioPkPresenter.tf(this.a);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    public AudioPkPresenter() {
        this.l = new a(this);
    }

    public static final /* synthetic */ void tf(AudioPkPresenter r0) {
        r0.uf();
    }

    private final void uf() {
        m.l("FTAPk_AudioPkPresenter", "ReCheckCurrentPkState", new Object[0]);
        AudioPkContext r0 = vf();
        if (r0 == null) goto L8;
        com.yy.hiyo.pk.base.audio.d r1 = r0.o();
        if (r1 == null) goto L9;
        com.yy.hiyo.pk.base.audio.d.a.b(r1, e(), null, 2, null);
        return;
    L9:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final AudioPkContext vf() {
        T r0 = getMvpContext();
        if ((r0 instanceof AudioPkContext) == true) goto L7;
        return null;
    L7:
        return (AudioPkContext) r0;
    }

    private final void wf() {
        z.i().p(com.yy.framework.core.e.e, this);
    }

    private final void yf() {
        z.i().t(com.yy.framework.core.e.e, this);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        xf();
        wf();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        getChannel().R2().Y2(this.l);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    @NotNull
    public com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a jf(@Nullable GameInfo r1, @Nullable GameInfo r2) {
        com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a r3 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a();
        r3.a = false;
        r3.b = x0.k(R.string.tips_forbid_change_plugin);
        return r3;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        if (r3 == null) goto L12;
        Object r0 = r3.b;
        if (r0 != null) goto L6;
        return;
    L6:
        if (com.yy.framework.core.e.e != r3.a) goto L14;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r0).booleanValue() == false) goto L10;
        m.l("FTAPk_AudioPkPresenter", "N_FOREGROUND_CHANGE: true -> checkCurrentPkState", new Object[0]);
        uf();
        return;
    L10:
        m.l("FTAPk_AudioPkPresenter", "N_FOREGROUND_CHANGE: false -> checkCurrentPkState", new Object[0]);
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        yf();
        getChannel().R2().k1(this.l);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public void xf() {
        AudioPkContext r0 = vf();
        boolean r1 = false;
        if (r0 == null) goto L8;
        if (r0.m() != 10) goto L8;
        r1 = true;
    L8:
        if (r1 == false) goto L10;
        AudioPkReportTrack.a.x("0", "1");
        return;
    L10:
        AudioPkReportTrack.a.x("1", "0");
    }
}
