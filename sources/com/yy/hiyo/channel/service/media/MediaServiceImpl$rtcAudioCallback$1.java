package com.yy.hiyo.channel.service.media;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.jc;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.voice.base.MediaConstant$AudioStatus;
import com.yy.mediaservice.x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MediaServiceImpl$rtcAudioCallback$1 implements com.yy.mediaservice.rtc.callback.b {
    final /* synthetic */ MediaServiceImpl a;
    final /* synthetic */ com.yy.hiyo.channel.base.service.j b;

    MediaServiceImpl$rtcAudioCallback$1(MediaServiceImpl r1, com.yy.hiyo.channel.base.service.j r2) {
        this.a = r1;
        this.b = r2;
    }

    public static /* synthetic */ void a(MediaServiceImpl r0, com.yy.hiyo.channel.base.service.j r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(MediaServiceImpl r0, com.yy.hiyo.channel.base.service.j r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void c(MediaServiceImpl r0, com.yy.hiyo.channel.base.service.j r1) {
        e(r0, r1);
    }

    private static final void d(MediaServiceImpl r1, com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$channel");
        if (MediaServiceImpl.oi(r1) == true) goto L6;
        MediaServiceImpl.Ni(r1, true);
        com.yy.hiyo.channel.base.utils.c.c(r2.e()).a("Media Audio PlayTimestamp  Receive", new Object[0]);
        return;
    }

    private static final void e(MediaServiceImpl r1, com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$channel");
        if (MediaServiceImpl.ki(r1) == true) goto L6;
        MediaServiceImpl.Mi(r1, true);
        com.yy.hiyo.channel.base.utils.c.c(r2.e()).a("Media Audio PlaySpectrumData Receive", new Object[0]);
        return;
    }

    private static final void f(MediaServiceImpl r1, com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$channel");
        if (MediaServiceImpl.oi(r1) == true) goto L6;
        MediaServiceImpl.Ni(r1, true);
        com.yy.hiyo.channel.base.utils.c.c(r2.e()).a("Media Audio PlayTimestamp Receive", new Object[0]);
        return;
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCapture3AData(@Nullable byte[] r1, int r2, int r3, int r4, boolean r5) {
        com.yy.mediaservice.rtc.callback.b.a.a(this, r1, r2, r3, r4, r5);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCapturePcmData(@Nullable byte[] r1, int r2, int r3, int r4) {
        com.yy.mediaservice.rtc.callback.b.a.b(this, r1, r2, r3, r4);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCaptureStatusChange(@NotNull MediaConstant$AudioStatus r1) {
        com.yy.mediaservice.rtc.callback.b.a.c(this, r1);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCaptureTimestamp(int r3) {
        com.yy.mediaservice.rtc.callback.b.a.d(this, r3);
        final MediaServiceImpl r4 = this.a;
        final com.yy.hiyo.channel.base.service.j r0 = this.b;
        u.W(new k(r4, r0));
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlayData(@Nullable byte[] r1, long r2, long r4, @Nullable String r6, long r7) {
        com.yy.mediaservice.rtc.callback.b.a.e(this, r1, r2, r4, r6, r7);
        if (MediaServiceImpl.hi(this.a) == true) goto L6;
        MediaServiceImpl.Hi(this.a, true);
        com.yy.hiyo.channel.base.utils.c.c(this.b.e()).a("Media Audio PlayData Receive", new Object[0]);
        return;
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlaySpectrumData(@Nullable byte[] r3) {
        com.yy.mediaservice.rtc.callback.b.a.f(this, r3);
        final MediaServiceImpl r4 = this.a;
        final com.yy.hiyo.channel.base.service.j r0 = this.b;
        u.W(new j(r4, r0));
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlayTimestamp(@NotNull Map<Long, Integer> r3) {
        Intrinsics.checkNotNullParameter(r3, "audioVolumeMap");
        com.yy.mediaservice.rtc.callback.b.a.g(this, r3);
        final MediaServiceImpl r4 = this.a;
        final com.yy.hiyo.channel.base.service.j r0 = this.b;
        u.W(new i(r4, r0));
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onRecvMediaExtraInfo(@Nullable String r1, @Nullable MediaEntity r2) {
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onRecvUserAppMsgData(@Nullable byte[] r1, @Nullable String r2) {
        com.yy.mediaservice.rtc.callback.b.a.i(this, r1, r2);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onSpeakingChanged(@NotNull final Map<Long, Integer> r8) {
        Intrinsics.checkNotNullParameter(r8, "speakList");
        com.yy.mediaservice.rtc.callback.b.a.j(this, r8);
        com.yy.base.logger.m.o();
        if (jc.b.c() == false) goto L5;
        final MediaServiceImpl r3 = this.a;
        com.yy.weight.extensions.k.w(this, new MediaServiceImpl$rtcAudioCallback$1$onSpeakingChanged$1(r3, r8));
    L19:
        c0 r0 = ServiceManagerProxy.d();
        String r4 = null;
        if (r0 == null) goto L28;
        x r1 = (x) r0.U(x.class);
        if (r1 == null) goto L28;
        String r5 = this.b.e();
        Intrinsics.checkNotNullExpressionValue(r5, "channel.channelId");
        com.yy.mediaservice.room.a r2 = x.a.a(r1, r5, false, 2, null);
        if (r2 == null) goto L28;
        if (r2.R(1) != true) goto L28;
        boolean r6 = true;
    L29:
        if (r6 == false) goto L33;
        Integer r9 = r8.get(Long.valueOf(com.yy.appbase.account.b.n()));
        if (r9 == null) goto L33;
        int r10 = r9.intValue();
    L34:
        int r7 = MediaServiceImpl.ui(this.a).get();
        if (r7 == r10) goto L37;
        boolean r11 = true;
    L39:
        if (MediaServiceImpl.ui(this.a).compareAndSet(r7, r10) == false) goto L34;
        if (r11 == false) goto L62;
        if (r10 != 1) goto L43;
        boolean r12 = true;
    L44:
        MediaServiceImpl r13 = this.a;
        com.yy.hiyo.channel.base.service.plugin.a r14 = this.b.R2();
        if (r14 == null) goto L49;
        ChannelPluginData r15 = r14.yf();
        if (r15 == null) goto L49;
        r4 = r15.getPluginId();
    L49:
        if (r4 != null) goto L51;
        r4 = "";
    L51:
        MediaServiceImpl.Ui(r13, r12, false, r4);
        if (r12 == false) goto L54;
        com.yy.base.env.l.r0(this.b.e(), 1);
        return;
    L54:
        com.yy.base.env.l.s0(this.b.e(), 1);
        return;
    L43:
        r12 = false;
        goto L44
    L62:
        return;
    L37:
        r11 = false;
    L33:
        r10 = 0;
    L28:
        r6 = false;
        goto L29
    L5:
        MediaServiceImpl.Fi(this.a).clear();
        if (r.g(r8) == true) goto L18;
        Iterator<Long> r16 = r8.keySet().iterator();
    L9:
        if (r16.hasNext() == false) goto L18;
        long r17 = r16.next().longValue();
        HashMap r18 = MediaServiceImpl.Fi(this.a);
        Long r19 = Long.valueOf(r17);
        Integer r20 = r8.get(Long.valueOf(r17));
        if (r20 != null) goto L14;
    L16:
        boolean r21 = false;
    L17:
        r18.put(r19, Boolean.valueOf(r21));
        goto L9
    L14:
        if (r20.intValue() != 1) goto L16;
        r21 = true;
    L18:
        MediaServiceImpl.si(this.a).setSpeakList(MediaServiceImpl.Fi(this.a));
        goto L19
    }
}
