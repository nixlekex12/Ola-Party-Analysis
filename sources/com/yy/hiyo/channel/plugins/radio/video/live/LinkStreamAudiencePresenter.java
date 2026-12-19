package com.yy.hiyo.channel.plugins.radio.video.live;

import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.BaseModulePresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.video.UserLinkMicPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import com.yy.hiyo.voice.base.mediav1.bean.StreamSubType;
import com.yy.mediaservice.PlaybackStatus;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.mediaservice.b0;
import com.yy.mediaservice.d0;
import com.yy.mediaservice.m0;
import com.yy.mediaservice.rtc.bean.PreviewMode;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class LinkStreamAudiencePresenter extends BaseModulePresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {

    @NotNull
    public static final a n = null;

    @Nullable
    private com.yy.mediaservice.g h;
    private volatile boolean i;

    @NotNull
    private String j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final LinkStreamAudiencePresenter$mainStreamPlayerListener$1 l;

    @NotNull
    private final b m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements b0 {
        final /* synthetic */ LinkStreamAudiencePresenter a;

        b(LinkStreamAudiencePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.b0
        public void Ie(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, @NotNull PlaybackStatus r4) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Intrinsics.checkNotNullParameter(r4, "status");
            Iterator r0 = LinkStreamAudiencePresenter.jf(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).Ie(r3, r4);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Iterator r0 = LinkStreamAudiencePresenter.jf(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).J3(r3, r4, r5);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Iterator r0 = LinkStreamAudiencePresenter.jf(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).W2(r3, r4, r5);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void Xd(@Nullable String r3, @NotNull MediaEntity r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Iterator r0 = LinkStreamAudiencePresenter.jf(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).Xd(r3, r4);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Iterator r0 = LinkStreamAudiencePresenter.jf(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).fe(r3);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, @NotNull PlayerErrorReason r4) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Intrinsics.checkNotNullParameter(r4, "reason");
            Iterator r0 = LinkStreamAudiencePresenter.jf(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).l9(r3, r4);
            goto L4
        }
    }

    static {
        n = new a(null);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.yy.hiyo.channel.plugins.radio.video.live.LinkStreamAudiencePresenter$mainStreamPlayerListener$1] */
    public LinkStreamAudiencePresenter() {
        this.j = "";
        this.k = kotlin.k.b(LinkStreamAudiencePresenter$listeners$2.INSTANCE);
        this.l = new LinkStreamAudiencePresenter$mainStreamPlayerListener$1(this);
        this.m = new b(this);
    }

    public static final /* synthetic */ HashSet jf(LinkStreamAudiencePresenter r0) {
        return r0.mf();
    }

    private final com.yy.appbase.media.c lf() {
        UserLinkMicPresenter r0 = (UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class);
        com.yy.hiyo.pk.base.video.create.bean.a r1 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.linkmic.base.bean.b r2 = r0.Zf();
    L6:
        if (r2 != null) goto L12;
        VideoPkPresenter r3 = (VideoPkPresenter) getPresenter(VideoPkPresenter.class);
        if (r3 == null) goto L11;
        r1 = r3.cg();
    L11:
        return r1;
    L12:
        return r2;
    L5:
        r2 = null;
        goto L6
    }

    private final HashSet<b0> mf() {
        return (HashSet) this.k.getValue();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        qf((ChannelPageContext) r1);
    }

    public final void kf(@NotNull b0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        mf().add(r2);
    }

    @Nullable
    protected final RadioPage nf() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        if ((r0 instanceof RadioPage) == true) goto L7;
        return null;
    L7:
        return (RadioPage) r0;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).hg(this.l);
        com.yy.mediaservice.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        qf((ChannelPageContext) r1);
    }

    public final boolean pf() {
        return this.i;
    }

    public void qf(@NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Kf(this.l);
    }

    public final void rf(@NotNull b0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        mf().remove(r2);
    }

    public final void sf(@NotNull ViewGroup r14) {
        Intrinsics.checkNotNullParameter(r14, "container");
        if (this.i == false) goto L5;
        return;
    L5:
        RadioPage r0 = nf();
        if (r0 == null) goto L8;
        r0.P0(true);
    L8:
        com.yy.appbase.media.c r1 = lf();
        if (r1 != null) goto L11;
    L42:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.channel.cbase.module.radio.c.c));
        return;
    L11:
        if (r1.b() == false) goto L19;
        g0 r2 = (g0) ServiceManagerProxy.getService(g0.class);
        Long r3 = r1.d();
        if (r3 == null) goto L15;
        long r4 = r3.longValue();
    L16:
        String r5 = r2.u3(r4).avatar;
        RadioPage r6 = nf();
        if (r6 == null) goto L22;
        r6.a1(true, Boolean.valueOf(CommonExtensionsKt.k(r5)), r5);
    L22:
        this.i = true;
        if (r1.d() != null) goto L25;
        return;
    L25:
        c0 r7 = ServiceManagerProxy.d();
        Intrinsics.e(r7);
        com.hgrouter.service.b r8 = r7.U(d0.class);
        Intrinsics.e(r8);
        ((d0) r8).I4(PreviewMode.CONNECT);
        m0 r9 = new m0(false, null, 0, null, 15, null);
        if (r1.c() == false) goto L29;
        r9.a().putString("cid", r1.a());
        r9.a().putBoolean("subscribe", true);
    L29:
        if (this.h != null) goto L31;
        com.yy.mediaservice.x r10 = (com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class);
        String r11 = getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r11, "channel.channelId");
        this.h = r10.Vw(r11);
    L31:
        com.yy.mediaservice.g r12 = this.h;
        if (r12 == null) goto L34;
        r12.a(this.m);
    L34:
        Long r13 = r1.d();
        if (r13 == null) goto L38;
        String r15 = r13.toString();
        if (r15 == null) goto L38;
    L39:
        this.j = r15;
        com.yy.mediaservice.g r16 = this.h;
        if (r16 == null) goto L42;
        r16.c(r14, new com.yy.hiyo.voice.base.mediav1.bean.b(StreamSubType.STREAM_SUBTYPE_THUNDER_RAW, String.valueOf(r1.d()), 0, 0, 0, null, 56, null), r9);
    L38:
        r15 = "";
        goto L39
    L15:
        r4 = 0;
        goto L16
    L19:
        RadioPage r17 = nf();
        if (r17 == null) goto L22;
        RadioPage.b1(r17, true, null, null, 6, null);
        goto L22
    }

    public final void tf() {
        if (this.i == false) goto L7;
        this.i = false;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.channel.cbase.module.radio.c.c));
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        com.hgrouter.service.b r2 = r1.U(d0.class);
        Intrinsics.e(r2);
        ((d0) r2).I4(PreviewMode.NORMAL);
        RadioPage r3 = nf();
        if (r3 == null) goto L7;
        r3.P0(false);
    L7:
        com.yy.mediaservice.g r0 = this.h;
        if (r0 == null) goto L10;
        r0.stop();
    L10:
        com.yy.mediaservice.g r4 = this.h;
        if (r4 == null) goto L13;
        r4.b(this.m);
    L13:
        this.j = "";
    }
}
