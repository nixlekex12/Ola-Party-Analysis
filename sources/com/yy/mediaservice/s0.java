package com.yy.mediaservice;

import android.os.SystemClock;
import com.thunder.livesdk.ThunderRtcVideoTransParam;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.hago.media.MediaEntity;
import com.yy.hago.media.MediaEntitySend;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.voice.base.MediaConstant$AudioStatus;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class s0 implements a0 {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final CopyOnWriteArrayList<com.yy.mediaservice.rtc.callback.a> d;

    @NotNull
    private final CopyOnWriteArrayList<com.yy.mediaservice.rtc.callback.b> e;

    @NotNull
    private final CopyOnWriteArrayList<com.yy.mediaservice.rtc.callback.d> f;
    private long g;
    private long h;
    private final long i;
    private long j;
    private final long k;

    @NotNull
    private MediaConstant$AudioStatus l;

    public s0(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        this.a = r2;
        this.b = r4;
        this.c = "RtcEventHandler";
        this.d = new CopyOnWriteArrayList();
        this.e = new CopyOnWriteArrayList();
        this.f = new CopyOnWriteArrayList();
        com.yy.hiyo.channel.base.bean.l.a r3 = com.yy.hiyo.channel.base.bean.l.b;
        this.i = r3.k();
        this.k = r3.b();
        this.l = MediaConstant$AudioStatus.AUDIO_SILENT;
    }

    private final <T extends com.yy.mediaservice.rtc.callback.c> void b(CopyOnWriteArrayList<T> r2, T r3) {
        if (r2.contains(r3) == true) goto L6;
        r2.add(r3);
        return;
    }

    private final <T extends com.yy.mediaservice.rtc.callback.c> void g(CopyOnWriteArrayList<T> r1, T r2) {
        r1.remove(r2);
    }

    @Override // com.yy.mediaservice.a0
    public void J(@Nullable String r3, @Nullable String r4, @Nullable ArrayList<ThunderRtcVideoTransParam> r5) {
        Iterator<T> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.mediaservice.rtc.callback.d) r0.next()).J(r3, r4, r5);
        goto L4
    }

    @Override // com.yy.mediaservice.a0
    public void P() {
        Iterator<T> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.mediaservice.rtc.callback.d) r0.next()).P();
        goto L4
    }

    @Override // com.yy.mediaservice.a0
    public void R0(@Nullable String r3, @NotNull com.yy.hiyo.voice.base.bean.e r4) {
        Intrinsics.checkNotNullParameter(r4, "stats");
        Iterator<T> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.mediaservice.rtc.callback.d) r0.next()).R0(r3, r4);
        goto L4
    }

    @Override // com.yy.mediaservice.a0
    public void S0(@NotNull List<com.yy.hiyo.voice.base.mediav1.bean.d> r20, int r21) {
        Intrinsics.checkNotNullParameter(r20, "audioVolumeInfos");
        long r3 = SystemClock.elapsedRealtime();
        long r5 = this.h;
        if (r5 > 0) goto L5;
    L7:
        this.h = r3;
        HashMap r1 = new HashMap();
        HashMap r6 = new HashMap();
        Iterator<T> r2 = r20.iterator();
    L9:
        if (r2.hasNext() == false) goto L26;
        com.yy.hiyo.voice.base.mediav1.bean.d r7 = (com.yy.hiyo.voice.base.mediav1.bean.d) r2.next();
        long r10 = -1;
        String r13 = r7.b();     // Catch: NumberFormatException -> L19
        if (r13 == null) goto L17;
        String r14 = kotlin.text.h.J(r13, " ", "", false, 4, null);     // Catch: NumberFormatException -> L19
        if (r14 == null) goto L17;
        r10 = Long.parseLong(r14);     // Catch: NumberFormatException -> L19
    L18:
        boolean r15 = true;
    L20:
        if (r15 == false) goto L9;
        if (r7.c() <= 16) goto L24;
        r1.put(Long.valueOf(r10), 1);
    L25:
        r6.put(Long.valueOf(r10), Integer.valueOf(r7.a()));
        goto L9
    L24:
        r1.put(Long.valueOf(r10), 0);
    L17:
        r10 = 0;
    L19:
        com.yy.base.logger.m.d(this.c, "onPlayVolumeIndication, invalid uid: " + r7.b(), new Object[0]);
        r15 = false;
        goto L20
    L26:
        long r11 = this.g;
        if (r11 != 0) goto L29;
    L30:
        this.g = r3;
        com.yy.base.logger.m.l(this.c, "onAudioVolumeIndication: " + r1, new Object[0]);
    L31:
        Iterator<T> r4 = this.e.iterator();
    L33:
        if (r4.hasNext() == false) goto L35;
        com.yy.mediaservice.rtc.callback.b r8 = (com.yy.mediaservice.rtc.callback.b) r4.next();
        r8.onSpeakingChanged(r1);
        r8.onAudioPlayTimestamp(r6);
        goto L33
    L35:
        return;
    L29:
        if ((r3 - r11) < 700) goto L31;
    L5:
        if ((r3 - r5) >= this.i) goto L7;
    }

    @Override // com.yy.mediaservice.a0
    public void T0(@Nullable String r4, int r5) {
        com.yy.base.logger.m.l(this.c, "onPublishStreamToCDNStatus,[url:" + r4 + ", errorCode:" + r5 + "]:", new Object[0]);
        com.yy.yylite.commonbase.hiido.i.I("publishstream", 0, String.valueOf(r5));
        if (r5 != 0) goto L5;
        return;
    L5:
        if (com.yy.base.g.f == false) goto L7;
        ToastUtils.q(com.yy.base.g.b, "推流到cdn失败", 1);
    L7:
        StatisContent r6 = new StatisContent();
        r6.h("act", "hagoperf");
        r6.h("sfield", this.b);
        r6.f("ifield", r5);
        r6.h("perftype", "publishstream");
        com.yy.yylite.commonbase.hiido.i.M(r6);
    }

    @Override // com.yy.mediaservice.a0
    public void U0(@Nullable byte[] r5, @Nullable String r6) {
        Iterator<T> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.mediaservice.rtc.callback.b) r0.next()).onRecvUserAppMsgData(r5, r6);
        goto L4
    L6:
        if (r5 != null) goto L8;
        return;
    L8:
        if (r5.length != 0) goto L10;
        boolean r1 = true;
    L12:
        if ((!r1) == false) goto L40;
        MediaEntitySend r7 = MediaEntitySend.ADAPTER.decode(r5);     // Catch: Exception -> L31
        if (r7 == null) goto L16;
        List<MediaEntity> r2 = r7.sendInfo;     // Catch: Exception -> L31
    L17:
        if (r2 == null) goto L41;
        List<MediaEntity> r3 = r7.sendInfo;     // Catch: Exception -> L31
        Intrinsics.checkNotNullExpressionValue(r3, "decode.sendInfo");     // Catch: Exception -> L31
        if ((!r3.isEmpty()) == false) goto L42;
        Iterator<T> r4 = this.e.iterator();     // Catch: Exception -> L31
    L21:
        if (r4.hasNext() == false) goto L44;
        com.yy.mediaservice.rtc.callback.b r8 = (com.yy.mediaservice.rtc.callback.b) r4.next();     // Catch: Exception -> L31
        List<MediaEntity> r9 = r7.sendInfo;     // Catch: Exception -> L31
        if (r9 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue(r9, "sendInfo");     // Catch: Exception -> L31
        Iterator<T> r10 = r9.iterator();     // Catch: Exception -> L31
    L27:
        if (r10.hasNext() == false) goto L21;
        r8.onRecvMediaExtraInfo(r6, (MediaEntity) r10.next());     // Catch: Exception -> L31
        goto L27
    L44:
        return;
    L42:
        return;
    L41:
        return;
    L16:
        r2 = null;
    L43:
        return;
    L40:
        return;
    L10:
        r1 = false;
        goto L12
    }

    public final void a(@NotNull com.yy.mediaservice.rtc.callback.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        b(this.e, r2);
    }

    public final void c(@NotNull com.yy.mediaservice.rtc.callback.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        b(this.d, r2);
    }

    public final void d(@NotNull com.yy.mediaservice.rtc.callback.d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        b(this.f, r2);
    }

    public final void e() {
        this.d.clear();
        this.e.clear();
        this.f.clear();
    }

    public final void f(@NotNull com.yy.mediaservice.rtc.callback.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        g(this.e, r2);
    }

    public final void h(@NotNull com.yy.mediaservice.rtc.callback.d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        g(this.f, r2);
    }

    @Override // com.yy.mediaservice.a0
    public void onAudioCapture3AData(@Nullable byte[] r9, int r10, int r11, int r12, boolean r13) {
        CopyOnWriteArrayList<com.yy.mediaservice.rtc.callback.b> r0 = this.e;
        if (r0 == null) goto L8;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        ((com.yy.mediaservice.rtc.callback.b) r1.next()).onAudioCapture3AData(r9, r10, r11, r12, r13);
        goto L6
    L10:
        return;
    }

    @Override // com.yy.mediaservice.a0
    public void onAudioCapturePcmData(@Nullable byte[] r3, int r4, int r5, int r6) {
        Iterator<T> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.mediaservice.rtc.callback.b) r0.next()).onAudioCapturePcmData(r3, r4, r5, r6);
        goto L4
    }

    @Override // com.yy.mediaservice.a0
    public void onAudioPlayData(@Nullable byte[] r13, long r14, long r16, @Nullable String r18, long r19) {
        Iterator<T> r1 = this.e.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((com.yy.mediaservice.rtc.callback.b) r1.next()).onAudioPlayData(r13, r14, r16, r18, r19);
        goto L4
    }

    @Override // com.yy.mediaservice.a0
    public void onAudioPlaySpectrumData(@Nullable byte[] r3) {
        Iterator<T> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.mediaservice.rtc.callback.b) r0.next()).onAudioPlaySpectrumData(r3);
        goto L4
    }

    @Override // com.yy.mediaservice.a0
    public void onCaptureVolumeIndication(int r8, int r9, int r10) {
        long r0 = SystemClock.elapsedRealtime();
        long r2 = this.j;
        if (r2 > 0) goto L5;
    L7:
        this.j = r0;
        HashMap r1 = new HashMap();
        if (r8 <= 16) goto L13;
        r1.put(Long.valueOf(this.a), 1);
        if (r10 <= 16) goto L12;
        MediaConstant$AudioStatus r11 = MediaConstant$AudioStatus.AUDIO_SPEAKING;
    L15:
        if (r11 == this.l) goto L20;
        this.l = r11;
        Iterator<T> r12 = this.e.iterator();
    L18:
        if (r12.hasNext() == false) goto L20;
        ((com.yy.mediaservice.rtc.callback.b) r12.next()).onAudioCaptureStatusChange(this.l);
    L20:
        Iterator<T> r13 = this.e.iterator();
    L22:
        if (r13.hasNext() == false) goto L24;
        com.yy.mediaservice.rtc.callback.b r14 = (com.yy.mediaservice.rtc.callback.b) r13.next();
        r14.onSpeakingChanged(r1);
        r14.onAudioCaptureTimestamp(r9);
        goto L22
    L24:
        return;
    L12:
        r11 = MediaConstant$AudioStatus.AUDIO_SOUNDING;
        goto L15
    L13:
        r1.put(Long.valueOf(this.a), 0);
        r11 = MediaConstant$AudioStatus.AUDIO_SILENT;
        goto L15
    L5:
        if ((r0 - r2) >= this.k) goto L7;
    }

    @Override // com.yy.mediaservice.a0
    public void onFirstLocalVideoFrameSent(int r3) {
        if (p1.G(this.b) == false) goto L6;
        com.yy.voice.yyvoicemanager.d.a.e(this.b, r3);
        return;
    }

    @Override // com.yy.mediaservice.a0
    public void onJoinRoomSuccess(@Nullable String r2, @Nullable String r3, int r4) {
        Iterator<T> r5 = this.d.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        ((com.yy.mediaservice.rtc.callback.a) r5.next()).J4(r2, r4);
        goto L4
    }

    @Override // com.yy.mediaservice.a0
    public void onRecvMediaExtraInfo(@Nullable String r1, @Nullable ByteBuffer r2, int r3) {
        if (r2 == null) goto L4;
        byte[] r4 = r2.array();
    L5:
        U0(r4, r1);
        return;
    L4:
        r4 = null;
        goto L5
    }

    @Override // com.yy.mediaservice.a0
    public void onRemoteVideoPlay(@NotNull String r3, int r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r3, "uid");
        Iterator<T> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.mediaservice.rtc.callback.d) r0.next()).onRemoteVideoPlay(r3, r4, r5, r6);
        goto L4
    }

    @Override // com.yy.mediaservice.a0
    public void onRemoteVideoStopped(@NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "uid");
        Iterator<T> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.mediaservice.rtc.callback.d) r0.next()).onRemoteVideoStopped(r3, r4);
        goto L4
    }

    @Override // com.yy.mediaservice.a0
    public void onVideoSizeChanged(@NotNull String r3, int r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r3, "uid");
        Iterator<T> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.mediaservice.rtc.callback.d) r0.next()).onVideoSizeChanged(r3, r4, r5, r6);
        goto L4
    }
}
