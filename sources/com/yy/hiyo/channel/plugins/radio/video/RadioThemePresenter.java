package com.yy.hiyo.channel.plugins.radio.video;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.ProtoAdapter;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hago.media.MEAudienceLinkMic;
import com.yy.hago.media.MEBizCode;
import com.yy.hago.media.MEVideoPK;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.sticker.StickerPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.LinkStreamAudiencePresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.mediaservice.PlaybackStatus;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.mediaservice.b0;
import com.yy.mediaservice.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import net.ihago.channel.srv.mgr.JoinMicType;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class RadioThemePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements b0, com.yy.hiyo.channel.base.service.plugin.a.b, t {

    @NotNull
    public static final a l = null;
    private int h;
    private int i;
    private volatile boolean j;

    @NotNull
    private final b k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.mediaservice.rtc.callback.e {
        final /* synthetic */ RadioThemePresenter a;

        b(RadioThemePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.callback.e, com.yy.mediaservice.rtc.callback.b
        public void onRecvMediaExtraInfo(@Nullable String r2, @Nullable MediaEntity r3) {
            super.onRecvMediaExtraInfo(r2, r3);
            if (r3 == null) goto L6;
            RadioThemePresenter r4 = this.a;
            RadioThemePresenter.nf(r4, r3, r4.qf());
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ RadioThemePresenter a;

        public c(RadioThemePresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RadioThemePresenter.sf(this.a, false, 1, null);
        }
    }

    static {
        l = new a(null);
    }

    public RadioThemePresenter() {
        this.k = new b(this);
    }

    private final void Af() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IMediaComponent::class.java)");
        com.yy.mediaservice.room.a r1 = x.a.a((x) r0, e(), false, 2, null);
        if (r1 == null) goto L6;
        r1.c0(this.k);
        return;
    }

    private final void Df() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IMediaComponent::class.java)");
        com.yy.mediaservice.room.a r1 = x.a.a((x) r0, e(), false, 2, null);
        if (r1 == null) goto L6;
        r1.T(this.k);
        return;
    }

    public static /* synthetic */ void jf(MediaEntity r0, RadioThemePresenter r1) {
        wf(r0, r1);
    }

    public static /* synthetic */ void kf(RadioThemePresenter r0) {
        zf(r0);
    }

    public static /* synthetic */ void lf(MediaEntity r0, RadioThemePresenter r1) {
        yf(r0, r1);
    }

    public static /* synthetic */ void mf(RadioThemePresenter r0) {
        xf(r0);
    }

    public static final /* synthetic */ void nf(RadioThemePresenter r0, MediaEntity r1, RadioPage r2) {
        r0.vf(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void rf(boolean r12) {
        if (getChannel().R2().yf().isVideoMode() == true) goto L6;
        Bf(5);
        return;
    L6:
        int r6 = 3;
        if (getChannel().t3().N() == false) goto L32;
        com.yy.base.logger.m.l("RadioThemePresenter", "chang theme for anchor", new Object[0]);
        if (((ChannelPageContext) getMvpContext()).Eb(VideoPkPresenter.class) == true) goto L11;
    L13:
        boolean r0 = false;
    L14:
        if (r0 == false) goto L18;
        com.yy.base.logger.m.l("RadioThemePresenter", "confirm anchor pk", new Object[0]);
    L16:
        int r1 = 2;
    L69:
        if (r1 != 4) goto L71;
        if (r12 == false) goto L71;
    L72:
        int r2 = this.i;
        if (r2 != 1) goto L75;
        com.yy.base.logger.m.l("RadioThemePresenter", "confirm pk by sei", new Object[0]);
        r6 = 2;
    L78:
        if (r12 == false) goto L80;
        this.j = true;
    L80:
        Bf(r6);
        return;
    L75:
        if (r2 != 2) goto L77;
        com.yy.base.logger.m.l("RadioThemePresenter", "confirm linking mic by sei", new Object[0]);
    L77:
        r6 = r1;
    L71:
        if (r1 != 0) goto L77;
    L18:
        if (((ChannelPageContext) getMvpContext()).Eb(UserLinkMicPresenter.class) == false) goto L27;
        com.yy.hiyo.linkmic.base.bean.b r3 = ((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).Zf();
        if (r3 != null) goto L22;
    L24:
        boolean r4 = false;
    L25:
        if (r4 == false) goto L27;
        boolean r5 = true;
    L28:
        if (r5 == false) goto L67;
        com.yy.base.logger.m.l("RadioThemePresenter", "confirm anchor video linking", new Object[0]);
    L30:
        r1 = 3;
    L67:
        r1 = 1;
        goto L69
    L22:
        if (r3.i() != 2) goto L24;
        r4 = true;
    L27:
        r5 = false;
        goto L28
    L11:
        if (((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).mf() == false) goto L13;
        r0 = true;
        goto L14
    L32:
        if (((ChannelPageContext) getMvpContext()).Eb(StreamAudiencePresenter.class) == true) goto L34;
        r1 = 0;
        goto L69
    L34:
        if (((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Uf() <= ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Tf()) goto L36;
        boolean r7 = true;
    L37:
        if (r7 == false) goto L39;
    L43:
        ChannelPageContext r8 = (ChannelPageContext) getMvpContext();
        if (r7 == false) goto L63;
        if (r8.Eb(VideoPkPresenter.class) == true) goto L48;
    L50:
        boolean r9 = false;
    L51:
        if (r9 == false) goto L54;
        com.yy.base.logger.m.l("RadioThemePresenter", "confirm pk", new Object[0]);
        goto L16
    L54:
        if (((ChannelPageContext) getMvpContext()).Eb(UserLinkMicPresenter.class) == true) goto L56;
    L58:
        boolean r10 = false;
    L59:
        if (r10 == false) goto L61;
        com.yy.base.logger.m.l("RadioThemePresenter", "confirm linking mic", new Object[0]);
        goto L30
    L61:
        r1 = 4;
        goto L69
    L56:
        if (((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).mf() == false) goto L58;
        r10 = true;
        goto L59
    L48:
        if (((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).mf() == false) goto L50;
        r9 = true;
        goto L51
    L63:
        if (r8.Eb(UserLinkMicPresenter.class) == false) goto L67;
        if (((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).lg() == false) goto L67;
        com.yy.base.logger.m.l("RadioThemePresenter", "confirm audience linking mic", new Object[0]);
        goto L30
    L39:
        if (((ChannelPageContext) getMvpContext()).Eb(LinkStreamAudiencePresenter.class) == false) goto L43;
        if (((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).pf() == false) goto L43;
        com.yy.base.logger.m.l("RadioThemePresenter", "video linking for watching two video", new Object[0]);
        r7 = true;
        goto L43
    L36:
        r7 = false;
        goto L37
    }

    static /* synthetic */ void sf(RadioThemePresenter r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        r0.rf(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleBgChange");
    }

    private final void vf(final MediaEntity r2, RadioPage r3) {
        if (this.j == false) goto L5;
        return;
    L5:
        if (getChannel().R2().yf().isVideoMode() == false) goto L30;
        Integer r4 = r2.bizCode;     // Catch: Exception -> L21
        int r0 = MEBizCode.kVideoPK.getValue();     // Catch: Exception -> L21
        if (r4 != null) goto L11;
    L14:
        Integer r5 = r2.bizCode;     // Catch: Exception -> L21
        int r1 = MEBizCode.KAudienceLinkMic.getValue();     // Catch: Exception -> L21
        if (r5 != null) goto L18;
        return;
    L18:
        if (r5.intValue() != r1) goto L29;
        Runnable r6 = new g(r2, this);     // Catch: Exception -> L21
    L13:
        u.q(r6);     // Catch: Exception -> L21
        return;
    L29:
        return;
    L11:
        if (r4.intValue() != r0) goto L14;
        r6 = new f(r2, this);     // Catch: Exception -> L21
    L21:
        e = move-exception;
        com.yy.base.logger.m.e("RadioThemePresenter", e);
        return;
    }

    private static final void wf(MediaEntity r2, final RadioThemePresenter r3) {
        Intrinsics.checkNotNullParameter(r2, "$info");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ProtoAdapter<MEVideoPK> r0 = MEVideoPK.ADAPTER;
        ByteString r4 = r2.info;
        Intrinsics.checkNotNullExpressionValue(r4, "info.info");
        Boolean r5 = r0.decode(r4).isLinkMic;
        Intrinsics.checkNotNullExpressionValue(r5, "pk.isLinkMic");
        if (r5.booleanValue() == false) goto L6;
        u.W(new h(r3));
        return;
    }

    private static final void xf(RadioThemePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        r1.i = 1;
        r1.rf(true);
    }

    private static final void yf(MediaEntity r2, final RadioThemePresenter r3) {
        Intrinsics.checkNotNullParameter(r2, "$info");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ProtoAdapter<MEAudienceLinkMic> r0 = MEAudienceLinkMic.ADAPTER;
        ByteString r4 = r2.info;
        Intrinsics.checkNotNullExpressionValue(r4, "info.info");
        MEAudienceLinkMic r5 = r0.decode(r4);
        Integer r1 = r5.status;
        int r6 = JoinMicStatus.JOIN_MIC_GOING.getValue();
        if (r1 != null) goto L6;
        return;
    L6:
        if (r1.intValue() != r6) goto L14;
        Integer r7 = r5.joinMicType;
        int r8 = JoinMicType.JAT_VIDEO.getValue();
        if (r7 != null) goto L11;
        return;
    L11:
        if (r7.intValue() != r8) goto L15;
        r3.i = 2;
        u.W(new i(r3));
        return;
    L15:
        return;
    }

    private static final void zf(RadioThemePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        r1.rf(true);
    }

    protected final void Bf(int r9) {
        int r1 = this.h;
        if (r1 != r9) goto L6;
        return;
    L6:
        if (r9 == 1) goto L23;
        if (r9 != 2) goto L9;
        RadioPage.S0(qf(), true, false, 2, null);
        androidx.lifecycle.t<com.yy.hiyo.channel.base.bean.theme.a> r0 = ((ThemePresenter) getPresenter(ThemePresenter.class)).Q9();
        com.yy.hiyo.channel.base.bean.theme.a r2 = new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.audio_pk_blue_vs_red_bg_min, com.yy.hiyo.pk.base.a.a, false);
    L24:
        r0.q(r2);
    L25:
        this.h = r9;
        return;
    L9:
        if (r9 != 3) goto L11;
        RadioPage.S0(qf(), true, false, 2, null);
        r0 = ((ThemePresenter) getPresenter(ThemePresenter.class)).Q9();
        r2 = new com.yy.hiyo.channel.base.bean.theme.a(com.yy.hiyo.channel.module.main.enter.p.c(), com.yy.hiyo.channel.plugins.radio.a.a);
        goto L24
    L11:
        if (r9 != 4) goto L13;
        if (r1 == 2) goto L20;
        if (r1 == 3) goto L27;
        RadioPage.S0(qf(), true, false, 2, null);
        r0 = ((ThemePresenter) getPresenter(ThemePresenter.class)).Q9();
        r2 = new com.yy.hiyo.channel.base.bean.theme.a(com.yy.hiyo.channel.module.main.enter.p.c());
        goto L24
    L27:
        return;
    L20:
        return;
    L13:
        if (r9 != 5) goto L25;
        RadioPage.S0(qf(), false, false, 2, null);
        ((ThemePresenter) getPresenter(ThemePresenter.class)).Q9().q(new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_radio_channel));
        ((StickerPresenter) getPresenter(StickerPresenter.class)).rf(0);
        goto L25
    L23:
        RadioPage.S0(qf(), false, false, 2, null);
        r0 = ((ThemePresenter) getPresenter(ThemePresenter.class)).Q9();
        r2 = pf();
        goto L24
    }

    public void Cf() {
        com.yy.base.logger.m.l("RadioThemePresenter", "setToDefaultTheme", new Object[0]);
        if (getChannel().R2().yf().isVideoMode() == true) goto L5;
        int r0 = 5;
    L6:
        Bf(r0);
        return;
    L5:
        r0 = 1;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        uf((com.yy.hiyo.channel.plugins.voiceroom.b) r1, r2);
    }

    @Override // com.yy.mediaservice.b0
    public void Ie(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlaybackStatus r3) {
        Intrinsics.checkNotNullParameter(r2, "stream");
        Intrinsics.checkNotNullParameter(r3, "status");
    }

    @Override // com.yy.mediaservice.b0
    public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "stream");
        sf(this, false, 1, null);
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, com.yy.hiyo.channel.base.bean.x r3) {
        com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
    }

    @Override // com.yy.mediaservice.b0
    public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "stream");
        sf(this, false, 1, null);
    }

    @Override // com.yy.mediaservice.b0
    public void Xd(@Nullable String r1, @NotNull MediaEntity r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        vf(r2, qf());
    }

    @Override // com.yy.mediaservice.b0
    public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "stream");
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
        com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        tf((ChannelPageContext) r1);
    }

    @Override // com.yy.mediaservice.b0
    public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlayerErrorReason r3) {
        Intrinsics.checkNotNullParameter(r2, "stream");
        Intrinsics.checkNotNullParameter(r3, "reason");
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public void n9(@Nullable String r2, boolean r3) {
        com.yy.hiyo.channel.base.service.plugin.b.d(this, r2, r3);
        sf(this, false, 1, null);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r6) {
        if (r6 == null) goto L5;
        Integer r7 = Integer.valueOf(r6.a);
    L6:
        int r1 = com.yy.hiyo.channel.cbase.module.radio.c.e;
        if (r7 != null) goto L10;
    L12:
        int r2 = com.yy.hiyo.channel.cbase.module.radio.c.c;
        if (r7 != null) goto L16;
    L18:
        boolean r3 = false;
    L19:
        if (r3 == false) goto L21;
    L20:
        boolean r8 = true;
    L28:
        if (r8 == false) goto L31;
        sf(this, false, 1, null);
        return;
    L31:
        return;
    L21:
        int r4 = com.yy.hiyo.channel.cbase.module.radio.c.g;
        if (r7 != null) goto L25;
    L27:
        r8 = false;
        goto L28
    L25:
        if (r7.intValue() != r4) goto L27;
    L16:
        if (r7.intValue() != r2) goto L18;
    L11:
        r3 = true;
        goto L19
    L10:
        if (r7.intValue() != r1) goto L12;
    L5:
        r7 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        z.i().t(com.yy.hiyo.channel.cbase.module.radio.c.c, this);
        z.i().t(com.yy.hiyo.channel.cbase.module.radio.c.g, this);
        z.i().t(com.yy.hiyo.channel.cbase.module.radio.c.e, this);
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).hg(this);
        Df();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        tf((ChannelPageContext) r1);
    }

    @NotNull
    protected com.yy.hiyo.channel.base.bean.theme.a pf() {
        return new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_black_cc);
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
        com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
    }

    @NotNull
    protected final RadioPage qf() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        return (RadioPage) r0;
    }

    public void tf(@NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.c, this);
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.e, this);
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.g, this);
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Kf(this);
        Af();
    }

    public void uf(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        u.X(com.yy.hiyo.mvp.base.callback.n.f(this, new c(this)), 0);
        return;
    }
}
