package com.yy.hiyo.channel.plugins.radio.video;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hago.media.MEAudienceLinkMic;
import com.yy.hago.media.MEBizCode;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.common.MediaExtraInfoSendPresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.module.main.enter.KeepAlivePresenter;
import com.yy.hiyo.channel.plugins.radio.RadioNewPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.LinkStreamAudiencePresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.hiyo.voice.base.bean.LinkMicRoleEnum;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import com.yy.mediaservice.PlaybackStatus;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.mediaservice.b0;
import com.yy.mediaservice.d0;
import com.yy.mediaservice.rtc.bean.PreviewMode;
import com.yy.mediaservice.rtc.bean.PreviewQuality;
import com.yy.mediaservice.w0;
import com.yy.mediaservice.x;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import net.ihago.channel.srv.mgr.JoinMicType;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class UserLinkMicPresenter extends VideoLinkMicPresenter implements com.yy.hiyo.linkmic.base.c {

    @Nullable
    private com.yy.hiyo.linkmic.base.bean.a n;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.live.b o;
    private boolean p;

    @Nullable
    private com.yy.hiyo.linkmic.base.bean.b q;
    private volatile boolean r;

    @NotNull
    private final b s;

    @NotNull
    private final c t;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LinkMicRoleEnum.values().length];
            r0[LinkMicRoleEnum.Anchor.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[LinkMicRoleEnum.Audience.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[LinkMicRoleEnum.LinkMicAudience.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class b implements b0 {
        final /* synthetic */ UserLinkMicPresenter a;

        b(UserLinkMicPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(UserLinkMicPresenter r0) {
            b(r0);
        }

        private static final void b(UserLinkMicPresenter r8) {
            Intrinsics.checkNotNullParameter(r8, "this$0");
            com.yy.hiyo.linkmic.base.bean.b r0 = r8.Zf();
            boolean r1 = false;
            if (r0 == null) goto L10;
            Long r2 = r0.h();
            long r3 = com.yy.appbase.account.b.n();
            if (r2 == null) goto L10;
            if (r2.longValue() != r3) goto L10;
            r1 = true;
        L10:
            if (r1 == true) goto L13;
            RadioPage.b1(r8.Bf(), false, null, null, 6, null);
            return;
        }

        @Override // com.yy.mediaservice.b0
        public void Ie(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlaybackStatus r3) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            Intrinsics.checkNotNullParameter(r3, "status");
        }

        @Override // com.yy.mediaservice.b0
        public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "stream");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            final UserLinkMicPresenter r4 = this.a;
            u.W(new l(r4));
        }

        @Override // com.yy.mediaservice.b0
        public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "stream");
        }

        @Override // com.yy.mediaservice.b0
        public void Xd(@Nullable String r1, @NotNull MediaEntity r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.mediaservice.b0
        public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2) {
            Intrinsics.checkNotNullParameter(r2, "stream");
        }

        @Override // com.yy.mediaservice.b0
        public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlayerErrorReason r3) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            Intrinsics.checkNotNullParameter(r3, "reason");
            this.a.xf();
        }
    }

    public static final class c extends w0 {
        final /* synthetic */ UserLinkMicPresenter a;

        c(UserLinkMicPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r5, int r6, int r7) {
            Intrinsics.checkNotNullParameter(r5, "stream");
            if (((RadioPresenter) this.a.getPresenter(RadioPresenter.class)).Df() == 8) goto L5;
            return;
        L5:
            if (this.a.mf() == false) goto L16;
            int r8 = this.a.Wf();
            JoinMicType r0 = JoinMicType.JAT_VIDEO;
            if (r8 != r0.getValue()) goto L17;
            com.yy.base.logger.m.l("UserLinkMicPresenter", "changeLinkModeUI onVideoSizeChanged:" + r6 + " x " + r7, new Object[0]);
            com.yy.hiyo.linkmic.base.e r9 = UserLinkMicPresenter.Tf(this.a);
            if (r6 <= r7) goto L12;
            if (r9 == null) goto L18;
            r9.c(false, r0.getValue());
            return;
        L18:
            return;
        L12:
            if (r9 == null) goto L20;
            r9.e();
            return;
        L20:
            return;
        L17:
            return;
        }
    }

    public UserLinkMicPresenter() {
        this.s = new b(this);
        this.t = new c(this);
    }

    public static /* synthetic */ void Sf(UserLinkMicPresenter r0, com.yy.hiyo.linkmic.base.bean.b r1, boolean r2) {
        eg(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.linkmic.base.e Tf(UserLinkMicPresenter r0) {
        return r0.Yf();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.module.radio.live.b Uf(UserLinkMicPresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ boolean Vf(UserLinkMicPresenter r0) {
        return r0.p;
    }

    private final com.yy.hiyo.linkmic.base.e Yf() {
        com.yy.appbase.media.b r0 = yf();
        if ((r0 instanceof com.yy.hiyo.linkmic.base.e) == true) goto L7;
        return null;
    L7:
        return (com.yy.hiyo.linkmic.base.e) r0;
    }

    private final com.yy.mediaservice.room.a ag() {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.hgrouter.service.b r1 = r0.U(x.class);
        Intrinsics.e(r1);
        return x.a.a((x) r1, e(), false, 2, null);
    }

    private final void dg(final boolean r2, final com.yy.hiyo.linkmic.base.bean.b r3) {
        u.W(new j(this, r3, r2));
    }

    private static final void eg(UserLinkMicPresenter r5, com.yy.hiyo.linkmic.base.bean.b r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$info");
        if (r5.isDestroyed() == false) goto L6;
        return;
    L6:
        if (r5.kg(r6) == true) goto L21;
        com.yy.base.logger.m.l("UserLinkMicPresenter", "handleAudienceWatch:" + r7 + " uid: " + r6.e() + ", other uid: " + r6.h(), new Object[0]);
        if (r7 == false) goto L16;
        ((RadioPresenter) r5.getPresenter(RadioPresenter.class)).Vf(8);
        if (r5.ig() == true) goto L12;
    L19:
        r5.og(2);
        return;
    L12:
        if (r5.kg(r6) == true) goto L19;
        com.yy.hiyo.linkmic.base.e r8 = r5.Yf();
        if (r8 == null) goto L19;
    L18:
        r8.c(false, r6.i());
        goto L19
    L16:
        ((RadioPresenter) r5.getPresenter(RadioPresenter.class)).Vf(9);
        r8 = r5.Yf();
        if (r8 == null) goto L19;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void fg(LinkMicRoleEnum r4, String r5, Long r6) {
        this.q = null;
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).qg(0);
        int r7 = a.a[r4.ordinal()];
        if (r7 != 1) goto L5;
        ((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).tf();
        if (r6 == null) goto L26;
        long r8 = r6.longValue();
        com.yy.mediaservice.room.a r9 = ag();
        if (r9 == null) goto L26;
    L20:
        r9.E(r8, false);
    L26:
        z.i().l(y.a(com.yy.hiyo.channel.cbase.module.radio.c.c));
        return;
    L5:
        if (r7 == 2) goto L13;
        if (r7 != 3) goto L26;
        Bf().P0(false);
        this.r = false;
        ((d0) ServiceManagerProxy.getService(d0.class)).ON();
        com.yy.mediaservice.room.a r10 = ag();
        if (r10 == null) goto L26;
        r10.d0(1);
        goto L26
    L13:
        if (((ChannelPageContext) getMvpContext()).Eb(LinkStreamAudiencePresenter.class) == false) goto L26;
        if (((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).pf() == false) goto L26;
        ((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).tf();
        if (r6 == null) goto L26;
        r8 = r6.longValue();
        r9 = ag();
        if (r9 == null) goto L26;
        goto L20
    }

    private final void gg() {
        com.yy.hiyo.linkmic.base.bean.b r0 = Zf();
        boolean r1 = false;
        if (r0 == null) goto L10;
        Long r2 = r0.h();
        long r3 = com.yy.appbase.account.b.n();
        if (r2 == null) goto L10;
        if (r2.longValue() != r3) goto L10;
        r1 = true;
    L10:
        if (r1 == true) goto L12;
        return;
    L12:
        if (Wf() != JoinMicType.JAT_VIDEO.getValue()) goto L16;
        com.yy.weight.extensions.k.w(this, new UserLinkMicPresenter$initAudienceMicFilter$1(this));
        return;
    }

    private final void hg() {
        if (this.n != null) goto L5;
        this.n = new com.yy.hiyo.linkmic.base.bean.a(e(), new com.yy.hiyo.channel.plugins.radio.video.linkmic.a(this), new com.yy.hiyo.channel.plugins.radio.video.linkmic.b(this));
    L5:
        com.yy.hiyo.linkmic.base.d r0 = (com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class);
        com.yy.hiyo.linkmic.base.bean.a r1 = this.n;
        Intrinsics.e(r1);
        Nf(r0.getLinkMicHandler(r1));
        com.yy.hiyo.linkmic.base.e r2 = Yf();
        if (r2 == null) goto L9;
        r2.onCreate();
    L9:
        if (yf() == null) goto L11;
        return;
    L11:
        if (com.yy.base.g.f == false) goto L15;
        ToastUtils.q(com.yy.base.g.b, "module not exist", 0);
        return;
    }

    private final boolean ig() {
        if (((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Uf() <= ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Tf()) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean kg(com.yy.hiyo.linkmic.base.bean.b r6) {
        long r0 = com.yy.appbase.account.b.n();
        Long r2 = r6.e();
        if (r2 != null) goto L6;
    L7:
        long r1 = com.yy.appbase.account.b.n();
        Long r7 = r6.h();
        if (r7 != null) goto L11;
    L13:
        return false;
    L11:
        if (r1 != r7.longValue()) goto L13;
    L14:
        return true;
    L6:
        if (r0 == r2.longValue()) goto L14;
        goto L7
    }

    private final void og(final int r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.weight.extensions.k.w(this, new UserLinkMicPresenter$notifyLinkMicTypeChanged$1(this, r2));
    }

    private final void rg(int r9, int r10) {
        JoinMicStatus r1 = JoinMicStatus.JOIN_MIC_GOING;
        if (r9 != r1.getValue()) goto L5;
        MediaEntity.Builder r11 = new MediaEntity.Builder();
        r11.bizCode = MEBizCode.KAudienceLinkMic.getValue();
        MEAudienceLinkMic r12 = new MEAudienceLinkMic.Builder().status(Integer.valueOf(r1.getValue())).joinMicType(Integer.valueOf(r10)).build();
        byte[] r3 = MEAudienceLinkMic.ADAPTER.encode(r12);
        r11.info = ByteString.Companion.of$default(ByteString.Companion, r3, 0, 0, 3, null);
        MediaExtraInfoSendPresenter r13 = (MediaExtraInfoSendPresenter) getPresenter(MediaExtraInfoSendPresenter.class);
        MediaEntity r14 = r11.build();
        Intrinsics.checkNotNullExpressionValue(r14, "entity.build()");
        r13.mf(r14);
        return;
    L5:
        ((MediaExtraInfoSendPresenter) getPresenter(MediaExtraInfoSendPresenter.class)).nf(MEBizCode.KAudienceLinkMic.getValue());
    }

    private final void sg(LinkMicRoleEnum r6, String r7, Long r8) {
        long r0 = com.yy.appbase.account.b.n();
        if (r8 != null) goto L6;
    L7:
        if (r8 == null) goto L9;
        long r1 = r8.longValue();
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).qg(r1);
    L9:
        int r9 = a.a[r6.ordinal()];
        if (r9 != 1) goto L12;
        if (r8 == null) goto L39;
        long r10 = r8.longValue();
        com.yy.mediaservice.room.a r11 = ag();
        if (r11 == null) goto L40;
    L28:
        r11.E(r10, true);
        return;
    L40:
        return;
    L39:
        return;
    L12:
        if (r9 != 2) goto L14;
        com.yy.hiyo.voice.base.mediav1.bean.c r12 = ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Rf();
        if (r12 == null) goto L22;
        StreamType r13 = r12.d();
    L24:
        if (r13 == StreamType.STREAM_TYPE_CDN) goto L35;
        if (r8 == null) goto L36;
        r10 = r8.longValue();
        r11 = ag();
        if (r11 != null) goto L28;
        return;
    L36:
        return;
    L35:
        return;
    L22:
        r13 = null;
        goto L24
    L14:
        if (r9 != 3) goto L41;
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).jg();
        com.yy.mediaservice.room.a r14 = ag();
        if (r14 == null) goto L33;
        r14.U(1);
        return;
    L33:
        return;
    L41:
        return;
    L6:
        if (r8.longValue() == r0) goto L9;
        goto L7
    }

    private final void tg(com.yy.hiyo.linkmic.base.bean.b r4) {
        this.q = r4;
        boolean r1 = jg();
        RadioPresenter r0 = (RadioPresenter) getPresenter(RadioPresenter.class);
        if (r1 == false) goto L5;
        int r2 = 11;
    L6:
        r0.Vf(r2);
        sg(Af(r4), e(), r4.h());
        og(1);
        com.yy.hiyo.linkmic.base.e r3 = Yf();
        if (r3 == null) goto L10;
        r3.c(false, r4.i());
        return;
    L10:
        return;
    L5:
        r2 = 10;
        goto L6
    }

    private final void ug(LinkMicRoleEnum r5, String r6, long r7, ViewGroup r9) {
        getPresenter(LinkStreamAudiencePresenter.class);
        if (r7 == com.yy.appbase.account.b.n()) goto L5;
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).qg(r7);
    L5:
        int r8 = a.a[r5.ordinal()];
        if (r8 == 1) goto L29;
        StreamType r10 = null;
        if (r8 != 2) goto L10;
        com.yy.hiyo.voice.base.mediav1.bean.c r11 = ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Rf();
        if (r11 == null) goto L22;
        r10 = r11.d();
    L22:
        if (r10 != StreamType.STREAM_TYPE_RTC) goto L26;
        ((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).sf(r9);
        com.yy.hiyo.linkmic.base.bean.b r12 = Zf();
        if (r12 == null) goto L33;
        dg(false, r12);
        return;
    L33:
        return;
    L26:
        com.yy.hiyo.linkmic.base.bean.b r13 = Zf();
        if (r13 == null) goto L35;
        dg(true, r13);
        return;
    L35:
        return;
    L10:
        if (r8 != 3) goto L37;
        Bf().P0(true);
        c0 r14 = ServiceManagerProxy.d();
        Intrinsics.e(r14);
        com.hgrouter.service.b r15 = r14.U(x.class);
        Intrinsics.e(r15);
        com.yy.mediaservice.room.a r16 = x.a.a((x) r15, e(), false, 2, null);
        if (r16 == null) goto L15;
        r16.U(1);
    L15:
        this.r = true;
        z.i().l(y.a(com.yy.hiyo.channel.cbase.module.radio.c.c));
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).jg();
        com.yy.mediaservice.rtc.bean.b r17 = new com.yy.mediaservice.rtc.bean.b.a(e()).i(true).e(PreviewMode.CONNECT).f(true).g(PreviewQuality.EXTREMELY_LOW).b(false).a();
        c0 r18 = ServiceManagerProxy.d();
        Intrinsics.e(r18);
        d0 r19 = (d0) r18.U(d0.class);
        if (r19 == null) goto L31;
        r19.TE(r9, r17);
        return;
    L31:
        return;
    L37:
        return;
    L29:
        ((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).sf(r9);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter
    protected boolean Ef(int r2) {
        if (r2 != 9) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        If((com.yy.hiyo.channel.plugins.voiceroom.b) r1, r2);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter
    public void Hf(@NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.Hf(r2);
        ((RadioPresenter) r2.getPresenter(RadioPresenter.class)).l5(this, true);
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Kf(this.t);
        ((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).kf(this.s);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter
    public void If(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.If(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        if (getChannel().R2().yf().isVideoMode() == false) goto L9;
        hg();
        return;
    }

    @Override // com.yy.hiyo.linkmic.base.c
    public void R6(@NotNull com.yy.hiyo.linkmic.base.bean.b r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        if (zf() != null) goto L5;
    L16:
        com.yy.base.logger.m.d("UserLinkMicPresenter", "stopLinMic info is null, isDestroyed:" + isDestroyed(), new Object[0]);
        return;
    L5:
        if (isDestroyed() == true) goto L16;
        boolean r1 = getChannel().R2().yf().isVideoMode();
        RadioPresenter r0 = (RadioPresenter) getPresenter(RadioPresenter.class);
        if (r1 == false) goto L10;
        r0.Vf(1);
    L11:
        com.yy.base.logger.m.l("UserLinkMicPresenter", "stopLinMic info, Enum:" + Af(r5) + ", cid:" + e() + ", joinUid:" + r5.h(), new Object[0]);
        if (((RadioNewPresenter) getPresenter(RadioNewPresenter.class)).d7() == false) goto L14;
        rg(JoinMicStatus.JOIN_MIC_STATUS_NONE.getValue(), JoinMicType.JOIN_MIC_TYPE_NONE.getValue());
    L14:
        this.q = null;
        fg(Af(r5), e(), r5.h());
        getChannel().t3().R(null);
        og(0);
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Gh();
        xf();
        ((KeepAlivePresenter) getPresenter(KeepAlivePresenter.class)).Df(KeepAlivePresenter.p.a());
        return;
    L10:
        r0.Vf(0);
        goto L11
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter
    protected void Rf(@NotNull com.yy.appbase.media.c r7, @NotNull View r8, int r9) {
        Intrinsics.checkNotNullParameter(r7, "info");
        Intrinsics.checkNotNullParameter(r8, "container");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.linkmic.base.bean.b r10 = Zf();
        if (r10 != null) goto L8;
        return;
    L8:
        if (kg(r10) == false) goto L10;
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Vf(r9);
    L10:
        int r11 = r10.i();
        if (r11 != 1) goto L13;
        sg(Af(r10), e(), r10.h());
        getChannel().t3().R(r10);
        og(1);
        return;
    L13:
        if (r11 != 2) goto L23;
        og(2);
        Long r12 = r10.h();
        if (r12 == null) goto L18;
        long r3 = r12.longValue();
        ug(Af(r10), e(), r3, (ViewGroup) r8);
    L18:
        getChannel().t3().R(r10);
        return;
    }

    @Override // com.yy.hiyo.linkmic.base.c
    public void V9(@NotNull com.yy.hiyo.linkmic.base.bean.b r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        com.yy.base.logger.m.l("UserLinkMicPresenter", "startLinkMic %s", new Object[]{r6});
        if (isDestroyed() == false) goto L6;
        com.yy.base.logger.m.d("UserLinkMicPresenter", "isDestroyed", new Object[0]);
        xf();
        return;
    L6:
        this.q = r6;
        Of(r6);
        com.yy.base.logger.m.l("UserLinkMicPresenter", "startLinkMic info, Enum:" + Af(r6) + ", cid:" + e() + ",joinUid:" + r6.h() + ", anchorUid:" + r6.e(), new Object[0]);
        if (kg(r6) == false) goto L20;
        if (r6.i() != 2) goto L12;
        int r0 = 7;
    L15:
        uf(r6, r0);
        if (((RadioNewPresenter) getPresenter(RadioNewPresenter.class)).d7() == false) goto L18;
        rg(JoinMicStatus.JOIN_MIC_GOING.getValue(), r6.i());
    L18:
        gg();
    L25:
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Gh();
        ((KeepAlivePresenter) getPresenter(KeepAlivePresenter.class)).Af(KeepAlivePresenter.p.a());
        return;
    L12:
        if (jg() == false) goto L14;
        r0 = 11;
        goto L15
    L14:
        r0 = 10;
        goto L15
    L20:
        if (r6.i() != 2) goto L23;
        uf(r6, 8);
        goto L25
    L23:
        if (r6.i() != 1) goto L25;
        tg(r6);
        goto L25
    }

    public final int Wf() {
        com.yy.hiyo.linkmic.base.e r0 = Yf();
        if (r0 == null) goto L6;
        return r0.b();
    L6:
        return JoinMicType.JOIN_MIC_TYPE_NONE.getValue();
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.c Xf() {
        return bf();
    }

    @Nullable
    public final com.yy.hiyo.linkmic.base.bean.b Zf() {
        return this.q;
    }

    @NotNull
    public final ViewGroup bg() {
        return Bf().u0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.linkmic.base.c
    public void c2(@NotNull com.yy.hiyo.linkmic.base.bean.b r8) {
        Intrinsics.checkNotNullParameter(r8, "info");
        boolean r4 = false;
        if (zf() != null) goto L5;
    L62:
        com.yy.base.logger.m.d("UserLinkMicPresenter", "changeLinkMicModel info is null, isDestroyed:" + isDestroyed(), new Object[0]);
        return;
    L5:
        if (isDestroyed() == true) goto L62;
        this.q = r8;
        com.yy.base.logger.m.l("UserLinkMicPresenter", "changeLinkMicModel info, Enum:" + Af(r8) + ", cid:" + e() + ",joinUid:" + r8.h() + ", anchorUid:" + r8.e() + ", mode:" + r8.i(), new Object[0]);
        if (((RadioNewPresenter) getPresenter(RadioNewPresenter.class)).d7() == false) goto L10;
        rg(JoinMicStatus.JOIN_MIC_GOING.getValue(), r8.i());
    L10:
        int r2 = r8.i();
        if (r2 == 1) goto L21;
        if (r2 == 2) goto L15;
    L60:
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Gh();
        return;
    L15:
        if (kg(r8) == false) goto L17;
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Vf(7);
        og(2);
    L17:
        ViewGroup r6 = Bf().s();
        Long r0 = r8.h();
        if (r0 == null) goto L20;
        ug(Af(r8), e(), r0.longValue(), r6);
    L20:
        getChannel().t3().R(r8);
        gg();
        goto L60
    L21:
        boolean r3 = jg();
        RadioPresenter r1 = (RadioPresenter) getPresenter(RadioPresenter.class);
        if (r3 == false) goto L24;
        int r5 = 11;
    L25:
        r1.Vf(r5);
        int r7 = a.a[Af(r8).ordinal()];
        if (r7 == 1) goto L43;
        if (r7 == 2) goto L35;
        if (r7 != 3) goto L48;
        Bf().P0(false);
        this.r = false;
        z.i().l(y.a(com.yy.hiyo.channel.cbase.module.radio.c.c));
        ((d0) ServiceManagerProxy.getService(d0.class)).ON();
        com.yy.mediaservice.room.a r9 = ag();
        if (r9 == null) goto L48;
        r9.U(1);
    L48:
        getChannel().t3().R(r8);
        og(1);
        if (kg(r8) == true) goto L60;
        com.yy.hiyo.voice.base.mediav1.bean.c r10 = ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Rf();
        if (r10 == null) goto L53;
        StreamType r11 = r10.d();
    L55:
        if (r11 != StreamType.STREAM_TYPE_CDN) goto L57;
        r4 = true;
    L57:
        com.yy.hiyo.linkmic.base.e r12 = Yf();
        if (r12 == null) goto L60;
        r12.c(r4, r8.i());
        goto L60
    L53:
        r11 = null;
        goto L55
    L35:
        if (((ChannelPageContext) getMvpContext()).Eb(LinkStreamAudiencePresenter.class) == false) goto L48;
        if (((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).pf() == false) goto L48;
        ((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).tf();
        Long r13 = r8.h();
        if (r13 == null) goto L48;
        long r14 = r13.longValue();
        com.yy.mediaservice.room.a r15 = ag();
        if (r15 == null) goto L48;
    L42:
        r15.E(r14, true);
        goto L48
    L43:
        ((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).tf();
        Long r16 = r8.h();
        if (r16 == null) goto L48;
        r14 = r16.longValue();
        r15 = ag();
        if (r15 == null) goto L48;
    L24:
        r5 = 10;
        goto L25
    }

    @NotNull
    public final ViewGroup cg() {
        return Bf().c0();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        Hf((ChannelPageContext) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter
    public int jf() {
        return 0;
    }

    public final boolean jg() {
        com.yy.hiyo.linkmic.base.bean.b r0 = Zf();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.i() != 2) goto L7;
    L8:
        Long r1 = r0.h();
        long r2 = com.yy.appbase.account.b.n();
        if (r1 != null) goto L12;
        return false;
    L12:
        if (r1.longValue() != r2) goto L17;
        return true;
    L17:
        return false;
    L7:
        if (r0.i() == 1) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter
    public long kf() {
        return 0;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter
    @NotNull
    public String lf() {
        return "";
    }

    public final boolean lg() {
        return this.r;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter, com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter
    public boolean mf() {
        com.yy.hiyo.linkmic.base.e r0 = Yf();
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isLinkMic());
    L7:
        return com.yy.appbase.extension.a.a(r1);
    L5:
        r1 = null;
        goto L7
    }

    public final boolean mg() {
        com.yy.hiyo.linkmic.base.e r0 = Yf();
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.d());
    L7:
        return com.yy.appbase.extension.a.a(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter, com.yy.hiyo.channel.base.service.plugin.a.b
    public void n9(@Nullable String r2, boolean r3) {
        super.n9(r2, r3);
        if (r3 == false) goto L6;
        hg();
        return;
    L6:
        if (mf() == false) goto L8;
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Vf(0);
        return;
    L8:
        com.yy.hiyo.linkmic.base.bean.b r4 = this.q;
        if (r4 == null) goto L14;
        fg(Af(r4), r2, r4.h());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter
    public boolean nf() {
        return false;
    }

    public final boolean ng() {
        com.yy.hiyo.linkmic.base.bean.b r0 = Zf();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.i() != 2) goto L14;
        Long r1 = r0.h();
        long r2 = com.yy.appbase.account.b.n();
        if (r1 != null) goto L10;
        return false;
    L10:
        if (r1.longValue() != r2) goto L15;
        return true;
    L15:
        return false;
    L14:
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.r = false;
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).hg(this.t);
        ((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).rf(this.s);
        xf();
        com.yy.hiyo.linkmic.base.bean.b r0 = this.q;
        if (r0 == null) goto L5;
        fg(Af(r0), e(), r0.h());
    L5:
        com.yy.hiyo.linkmic.base.e r1 = Yf();
        if (r1 == null) goto L8;
        r1.onDestroy();
    L8:
        Nf(null);
        ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class)).cleanLinkMicHandler();
        this.o = null;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        Hf((ChannelPageContext) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter
    public boolean pf() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void pg() {
        if (((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).uf() == false) goto L7;
        ToastUtils.r(x0.k(R.string.tips_radio_cloud_game_cannot_linkmic));
        return;
    L7:
        if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L9;
        return;
    L9:
        if (((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).mf() == true) goto L13;
        com.yy.hiyo.linkmic.base.e r0 = Yf();
        if (r0 == null) goto L16;
        r0.a(((RadioNewPresenter) getPresenter(RadioNewPresenter.class)).d7());
        return;
    L16:
        return;
    L13:
        ToastUtils.l(((ChannelPageContext) getMvpContext()).getContext(), R.string.short_tips_link_mic_not_allow_in_pk);
    }

    public final void qg() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("UserLinkMicPresenter", "resetLinkMicStatus", new Object[0]);
        Bf().G0(false, false);
    }
}
