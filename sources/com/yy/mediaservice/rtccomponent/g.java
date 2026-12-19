package com.yy.mediaservice.rtccomponent;

import com.thunder.livesdk.IThunderMediaExtraInfoCallback;
import com.thunder.livesdk.ThunderEventHandler;
import com.thunder.livesdk.ThunderRtcVideoTransParam;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.mediaservice.a0;
import com.yy.voice.debug.MediaDebugInfoKey;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class g extends tv.athena.live.basesdk.thunderblotwrapper.a implements IThunderMediaExtraInfoCallback {

    @Nullable
    private a0 a;

    @NotNull
    private final com.yy.hiyo.voice.base.bean.e b;

    public g() {
        this.b = new com.yy.hiyo.voice.base.bean.e(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, null);
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a
    public void e() {
        super.e();
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.P();
        return;
    }

    public final void g(@Nullable a0 r1) {
        this.a = r1;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onAudioCapture3AData(@Nullable byte[] r7, int r8, int r9, int r10, boolean r11) {
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.onAudioCapture3AData(r7, r8, r9, r10, r11);
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onAudioCapturePcmData(@Nullable byte[] r2, int r3, int r4, int r5) {
        super.onAudioCapturePcmData(r2, r3, r4, r5);
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.onAudioCapturePcmData(r2, r3, r4, r5);
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onAudioPlayData(@Nullable byte[] r11, long r12, long r14, @Nullable String r16, long r17) {
        super.onAudioPlayData(r11, r12, r14, r16, r17);
        a0 r1 = this.a;
        if (r1 == null) goto L6;
        r1.onAudioPlayData(r11, r12, r14, r16, r17);
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onAudioPlaySpectrumData(@Nullable byte[] r2) {
        super.onAudioPlaySpectrumData(r2);
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.onAudioPlaySpectrumData(r2);
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onCaptureVolumeIndication(int r2, int r3, int r4) {
        super.onCaptureVolumeIndication(r2, r3, r4);
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.onCaptureVolumeIndication(r2, r3, r4);
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onFirstLocalVideoFrameSent(int r2) {
        super.onFirstLocalVideoFrameSent(r2);
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.onFirstLocalVideoFrameSent(r2);
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onJoinRoomSuccess(@Nullable String r2, @Nullable String r3, int r4) {
        super.onJoinRoomSuccess(r2, r3, r4);
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.onJoinRoomSuccess(r2, r3, r4);
        return;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onLocalVideoPublishStatus(int r4) {
        super.onLocalVideoPublishStatus(r4);
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        if (r4 != 1) goto L9;
        com.yy.voice.debug.a r5 = (com.yy.voice.debug.a) ServiceManagerProxy.getService(com.yy.voice.debug.a.class);
        if (r5 == null) goto L14;
        r5.eB(com.yy.appbase.account.b.n(), new HashMap());
        return;
    L14:
        return;
    L9:
        com.yy.voice.debug.a r6 = (com.yy.voice.debug.a) ServiceManagerProxy.getService(com.yy.voice.debug.a.class);
        if (r6 == null) goto L16;
        r6.ro(com.yy.appbase.account.b.n());
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onLocalVideoStats(@Nullable ThunderEventHandler.LocalVideoStats r10) {
        super.onLocalVideoStats(r10);
        if (com.yy.base.utils.g.e() == false) goto L24;
        if (r10 == null) goto L25;
        com.yy.voice.debug.a r0 = (com.yy.voice.debug.a) ServiceManagerProxy.getService(com.yy.voice.debug.a.class);
        if (r0 == null) goto L26;
        long r1 = com.yy.appbase.account.b.n();
        HashMap<MediaDebugInfoKey, String> r3 = new HashMap();
        r3.put(MediaDebugInfoKey.UID, String.valueOf(com.yy.appbase.account.b.n()));
        MediaDebugInfoKey r4 = MediaDebugInfoKey.CONFIG_RESOLUTION;
        StringBuilder r5 = new StringBuilder();
        r5.append(r10.configWidth);
        r5.append('X');
        r5.append(r10.configHeight);
        r3.put(r4, r5.toString());
        MediaDebugInfoKey r6 = MediaDebugInfoKey.ENCODE_RESOLUTION;
        StringBuilder r7 = new StringBuilder();
        r7.append(r10.encodedFrameWidth);
        r7.append('X');
        r7.append(r10.encodedFrameHeight);
        r3.put(r6, r7.toString());
        MediaDebugInfoKey r8 = MediaDebugInfoKey.ENCODE_TYPE;
        int r9 = r10.encodedType;
        String r11 = "未知";
        if (r9 == 1) goto L12;
        if (r9 == 2) goto L11;
        String r12 = "未知";
    L13:
        r3.put(r8, r12);
        MediaDebugInfoKey r13 = MediaDebugInfoKey.CODEC_TYPE;
        int r14 = r10.codecType;
        if (r14 == 1) goto L21;
        if (r14 != 2) goto L17;
        r11 = "H264";
    L22:
        r3.put(r13, r11);
        r3.put(MediaDebugInfoKey.CONFIG_ENCODE_RATE, String.valueOf(r10.configBitRate));
        r3.put(MediaDebugInfoKey.ENCODE_RATE, String.valueOf(r10.encodedBitrate));
        r3.put(MediaDebugInfoKey.SEND_ENCODE_RATE, String.valueOf(r10.sentBitrate));
        r3.put(MediaDebugInfoKey.CONFIG_FRAME_RATE, String.valueOf(r10.configFrameRate));
        r3.put(MediaDebugInfoKey.FRAME_RATE, String.valueOf(r10.encoderOutputFrameRate));
        r3.put(MediaDebugInfoKey.SEND_FRAME_RATE, String.valueOf(r10.sentFrameRate));
        Unit r15 = Unit.a;
        r0.eB(r1, r3);
        return;
    L17:
        if (r14 != 3) goto L22;
        r11 = "H265";
        goto L22
    L21:
        r11 = "VP8";
        goto L22
    L11:
        r12 = "软编";
        goto L13
    L12:
        r12 = "硬编";
        goto L13
    L26:
        return;
    L25:
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onNetworkQuality(@Nullable String r1, int r2, int r3) {
        super.onNetworkQuality(r1, r2, r3);
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onPlayVolumeIndication(@Nullable ThunderEventHandler.AudioVolumeInfo[] r9, int r10) {
        super.onPlayVolumeIndication(r9, r10);
        ArrayList r0 = new ArrayList();
        if (r9 == null) goto L12;
        ArrayList r1 = new ArrayList(r9.length);
        int r2 = 0;
        int r3 = r9.length;
    L5:
        if (r2 >= r3) goto L7;
        ThunderEventHandler.AudioVolumeInfo r4 = r9[r2];
        r1.add(new com.yy.hiyo.voice.base.mediav1.bean.d(r4.uid, r4.volume, r4.pts));
        r2 = r2 + 1;
        goto L5
    L7:
        r0.addAll(r1);
        a0 r11 = this.a;
        if (r11 == null) goto L13;
        r11.S0(r0, r10);
        return;
    L13:
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onPublishStreamToCDNStatus(@Nullable String r2, int r3) {
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.T0(r2, r3);
        return;
    }

    @Override // com.thunder.livesdk.IThunderMediaExtraInfoCallback
    public void onRecvMediaExtraInfo(@Nullable String r2, @Nullable ByteBuffer r3, int r4) {
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.onRecvMediaExtraInfo(r2, r3, r4);
        return;
    }

    @Override // com.thunder.livesdk.IThunderMediaExtraInfoCallback
    public void onRecvMixAudioInfo(@Nullable String r1, @Nullable ArrayList<ThunderEventHandler.MixAudioInfo> r2) {
    }

    @Override // com.thunder.livesdk.IThunderMediaExtraInfoCallback
    public void onRecvMixVideoInfo(@Nullable String r1, @Nullable ArrayList<ThunderEventHandler.MixVideoInfo> r2) {
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onRecvUserAppMsgData(@Nullable byte[] r2, @Nullable String r3) {
        super.onRecvUserAppMsgData(r2, r3);
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.U0(r2, r3);
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onRemoteVideoPlay(@NotNull String r2, int r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "uid");
        super.onRemoteVideoPlay(r2, r3, r4, r5);
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.onRemoteVideoPlay(r2, r3, r4, r5);
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onRemoteVideoStatsOfUid(@Nullable String r3, @Nullable ThunderEventHandler.RemoteVideoStats r4) {
        super.onRemoteVideoStatsOfUid(r3, r4);
        if (r4 == null) goto L8;
        this.b.n(r4.delay);
        this.b.k(r4.codecType);
        this.b.l(r4.decodedType);
        this.b.m(r4.decoderOutputFrameRate);
        this.b.o(r4.frozenRate);
        this.b.p(r4.height);
        this.b.v(r4.width);
        this.b.q(r4.packetLossRate);
        this.b.r(r4.receivedBitrate);
        this.b.s(r4.rendererOutputFrameRate);
        this.b.t(r4.rxStreamType);
        this.b.u(r4.totalFrozenTime);
        a0 r5 = this.a;
        if (r5 == null) goto L9;
        r5.R0(r3, this.b);
        return;
    L9:
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onRemoteVideoStopped(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "uid");
        super.onRemoteVideoStopped(r2, r3);
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.onRemoteVideoStopped(r2, r3);
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onRemoteVideoTransId(@Nullable String r2, @Nullable String r3, @Nullable ArrayList<ThunderRtcVideoTransParam> r4) {
        super.onRemoteVideoTransId(r2, r3, r4);
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.J(r2, r3, r4);
        return;
    }

    @Override // com.thunder.livesdk.IThunderMediaExtraInfoCallback
    public void onSendMediaExtraInfoFailedStatus(int r1) {
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onVideoSizeChanged(@NotNull String r2, int r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "uid");
        super.onVideoSizeChanged(r2, r3, r4, r5);
        a0 r0 = this.a;
        if (r0 == null) goto L6;
        r0.onVideoSizeChanged(r2, r3, r4, r5);
        return;
    }
}
