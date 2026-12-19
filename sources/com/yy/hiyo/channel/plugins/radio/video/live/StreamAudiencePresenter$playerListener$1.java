package com.yy.hiyo.channel.plugins.radio.video.live;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.mediaservice.PlaybackStatus;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.mediaservice.b0;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class StreamAudiencePresenter$playerListener$1 implements b0 {
    final /* synthetic */ StreamAudiencePresenter a;

    StreamAudiencePresenter$playerListener$1(StreamAudiencePresenter r1) {
        this.a = r1;
    }

    public static /* synthetic */ void a(StreamAudiencePresenter r0, com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
        b(r0, r1, r2, r3);
    }

    private static final void b(StreamAudiencePresenter r2, com.yy.hiyo.voice.base.mediav1.bean.c r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$stream");
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.channel.cbase.module.radio.c.d));
        Iterator r6 = StreamAudiencePresenter.uf(r2).iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        ((b0) r6.next()).W2(r3, r4, r5);
        goto L4
    }

    @Override // com.yy.mediaservice.b0
    public void Ie(@NotNull final com.yy.hiyo.voice.base.mediav1.bean.c r4, @NotNull final PlaybackStatus r5) {
        Intrinsics.checkNotNullParameter(r4, "stream");
        Intrinsics.checkNotNullParameter(r5, "status");
        com.yy.base.logger.m.l("StreamAudiencePresenter", "onPlaybackStatusChanged " + r5, new Object[0]);
        if (r5 != PlaybackStatus.END) goto L5;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.channel.cbase.module.radio.c.g, this.a.e()));
    L5:
        final StreamAudiencePresenter r1 = this.a;
        com.yy.weight.extensions.k.w(this, new StreamAudiencePresenter$playerListener$1$onPlaybackStatusChanged$1(r1, r4, r5));
    }

    @Override // com.yy.mediaservice.b0
    public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "stream");
        com.yy.base.logger.m.l("StreamAudiencePresenter", "onPlaySucceed " + r6 + ' ' + r7, new Object[0]);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.channel.cbase.module.radio.c.f));
        StreamAudiencePresenter.Cf(this.a, r5, r6, r7);
        if (StreamAudiencePresenter.sf(this.a) == false) goto L6;
        com.yy.hiyo.channel.plugins.radio.w.a.c(StreamAudiencePresenter.tf(this.a));
        StreamAudiencePresenter.Ef(this.a, false);
        return;
    }

    @Override // com.yy.mediaservice.b0
    public void W2(@NotNull final com.yy.hiyo.voice.base.mediav1.bean.c r4, final int r5, final int r6) {
        Intrinsics.checkNotNullParameter(r4, "stream");
        com.yy.base.logger.m.l("StreamAudiencePresenter", "onSurfaceSizeChanged " + r5 + ' ' + r6, new Object[0]);
        final StreamAudiencePresenter r0 = this.a;
        com.yy.base.taskexecutor.u.W(new y(r0, r4, r5, r6));
    }

    @Override // com.yy.mediaservice.b0
    public void Xd(@Nullable final String r3, @NotNull final MediaEntity r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        final StreamAudiencePresenter r1 = this.a;
        com.yy.weight.extensions.k.w(this, new StreamAudiencePresenter$playerListener$1$onReceiveMediaExtra$1(r1, r3, r4));
    }

    @Override // com.yy.mediaservice.b0
    public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3) {
        Intrinsics.checkNotNullParameter(r3, "stream");
        this.a.getChannel().v().mChannelTimingStat.f();
        Iterator r0 = StreamAudiencePresenter.uf(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((b0) r0.next()).fe(r3);
        goto L4
    L6:
        com.yy.base.taskexecutor.u.Y(StreamAudiencePresenter.vf(this.a));
    }

    @Override // com.yy.mediaservice.b0
    public void l9(@NotNull final com.yy.hiyo.voice.base.mediav1.bean.c r20, @NotNull final PlayerErrorReason r21) {
        Intrinsics.checkNotNullParameter(r20, "stream");
        Intrinsics.checkNotNullParameter(r21, "reason");
        com.yy.base.logger.m.l("StreamAudiencePresenter", "onPlayerError " + r21, new Object[0]);
        if (StreamAudiencePresenter.sf(this.a) == false) goto L6;
        StreamAudiencePresenter.Ef(this.a, false);
        return;
    L6:
        boolean r5 = true;
        StreamAudiencePresenter.Gf(this.a, true);
        StreamAudiencePresenter.Af(this.a).a(true, r20);
        if (this.a.Of().length() > 0) goto L10;
        r5 = false;
    L10:
        if (r5 == false) goto L27;
        VideoStreamManager r3 = StreamAudiencePresenter.yf(this.a);
        if (r3 != null) goto L14;
        Intrinsics.x("streamManager");
        VideoStreamManager r6 = null;
    L15:
        com.yy.hiyo.voice.base.mediav1.bean.c r14 = VideoStreamManager.h(r6, this.a.Of(), StreamAudiencePresenter.Af(this.a).f(), StreamAudiencePresenter.Af(this.a).e(), null, 8, null);
        if (r14 == null) goto L27;
        StreamAudiencePresenter r4 = this.a;
        z r7 = StreamAudiencePresenter.zf(r4);
        if (r7 != null) goto L20;
        Intrinsics.x("streamPlayer");
        r7 = null;
    L20:
        r7.l();
        RadioPage r8 = r4.Sf();
        if (r8 == null) goto L27;
        com.yy.base.taskexecutor.u.Y(StreamAudiencePresenter.wf(r4));
        z r9 = StreamAudiencePresenter.zf(r4);
        if (r9 != null) goto L25;
        Intrinsics.x("streamPlayer");
        z r13 = null;
    L26:
        z.j(r13, r14, r8.s0(), null, 4, null);
        StreamAudiencePresenter.Gf(r4, false);
        goto L27
    L25:
        r13 = r9;
        goto L26
    L14:
        r6 = r3;
    L27:
        final StreamAudiencePresenter r10 = this.a;
        com.yy.weight.extensions.k.w(this, new StreamAudiencePresenter$playerListener$1$onPlayerError$2(r10, r20, r21));
    }
}
