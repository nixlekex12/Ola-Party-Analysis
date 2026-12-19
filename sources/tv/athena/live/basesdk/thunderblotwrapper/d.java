package tv.athena.live.basesdk.thunderblotwrapper;

import android.graphics.Bitmap;
import android.media.projection.MediaProjection;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.thunder.livesdk.IThunderMediaExtraInfoCallback;
import com.thunder.livesdk.LiveTranscoding;
import com.thunder.livesdk.ThunderAudioFilePlayer;
import com.thunder.livesdk.ThunderCustomVideoSource;
import com.thunder.livesdk.ThunderEngine;
import com.thunder.livesdk.ThunderMultiVideoViewParam;
import com.thunder.livesdk.ThunderRtcConstant;
import com.thunder.livesdk.ThunderVideoCanvas;
import com.thunder.livesdk.ThunderVideoEncodeParam;
import com.thunder.livesdk.ThunderVideoEncoderConfiguration;
import com.thunder.livesdk.video.IVideoCaptureObserver;
import com.yy.liveplatform.proto.nano.LpfConfig;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.utils.n;
import tv.athena.live.utils.t;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class d {
    private static final String f = "ThunderHandle";
    public static final a g = null;
    private ThunderEngine a;
    private boolean b;
    private boolean c;
    private ThunderVideoEncoderConfiguration d;
    private LpfConfig.ThunderVideoEncoderParam e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
        f = "ThunderHandle";
    }

    public d() {
        this.d = new ThunderVideoEncoderConfiguration();
    }

    private final boolean s() {
        if (this.c == false) goto L6;
        tv.athena.live.utils.a.c(f, "you should use this method before joinRoom (你需要进入调用joinRoom 前调用该方法)");
    L6:
        return this.c;
    }

    private final int u() {
        tv.athena.live.utils.a.f(f, this + " you should init mYYLiveRtcEngine");
        return Integer.MIN_VALUE;
    }

    public final void A(@NotNull tv.athena.live.basesdk.thunderblotwrapper.a r2) {
        Intrinsics.g(r2, "listener");
        e.h.c().g(r2);
    }

    public boolean A0(@NotNull String r5, int r6, int r7) {
        Intrinsics.g(r5, "fileName");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        tv.athena.live.utils.a.f(f, "startAudioSaver fileName = " + r5 + ",saverMode = " + r6 + ",fileMode= " + r7);
        return r0.startAudioSaver(r5, r6, r7);
    L5:
        return false;
    }

    public int B(@NotNull IVideoCaptureObserver r5) {
        Intrinsics.g(r5, "observer");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        int r1 = r0.registerVideoCaptureFrameObserver(r5);
        tv.athena.live.utils.a.f(f, "registerVideoCaptureFrameObserver( " + r5 + ") ; value = " + r1);
        return r1;
    L6:
        return u();
    }

    public final int B0(@NotNull MediaProjection r4) {
        Intrinsics.g(r4, "mediaProjection");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        int r5 = r0.startRecordBackgroundSound(r4);
        tv.athena.live.utils.a.f(f, "startRecordBackgroundSound; value = " + r5);
        return r5;
    L6:
        return u();
    }

    @NotNull
    public Integer C(@Nullable IVideoCaptureObserver r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.registerVideoCaptureFrameObserver(r5);
        tv.athena.live.utils.a.f(f, "registerVideoCaptureFrameObserver (" + r5 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer C0() {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L7;
        int r1 = r0.startVideoPreview();
        if (r1 != 0) goto L9;
        e.h.c().e();
    L9:
        return Integer.valueOf(r1);
    L7:
        r1 = u();
        goto L9
    }

    public int D(@NotNull IGPUProcess r5) {
        Intrinsics.g(r5, "observer");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        int r1 = r0.registerVideoCaptureTextureObserver(r5);
        tv.athena.live.utils.a.f(f, "registerVideoCaptureTextureObserver( " + r5 + ") ; value = " + r1);
        return r1;
    L6:
        return u();
    }

    @NotNull
    public Integer D0(boolean r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.stopAllRemoteAudioStreams(r5);
        tv.athena.live.utils.a.f(f, "stopAllRemoteAudioStreams(" + r5 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer E(@Nullable IGPUProcess r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.registerVideoCaptureTextureObserver(r5);
        tv.athena.live.utils.a.f(f, "registerVideoCaptureTextureObserver (" + r5 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer E0(boolean r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.stopAllRemoteVideoStreams(r5);
        tv.athena.live.utils.a.f(f, "stopAllRemoteVideoStreams(" + r5 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @Nullable
    public Integer F(@NotNull String r5) {
        Intrinsics.g(r5, "taskId");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.removeLiveTranscodingTask(r5);
        tv.athena.live.utils.a.f(f, "removeLiveTranscodingTask( " + r5 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    public boolean F0() {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        tv.athena.live.utils.a.f(f, "stopAudioSaver ");
        return r0.stopAudioSaver();
    L5:
        return false;
    }

    @Nullable
    public Integer G(@NotNull String r5) {
        Intrinsics.g(r5, RemoteMessageConst.Notification.URL);
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.removePublishOriginStreamUrl(r5);
        tv.athena.live.utils.a.f(f, "removePublishOriginStreamUrl( " + r5 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer G0(boolean r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L10;
        int r1 = r0.stopLocalAudioStream(r5);
        tv.athena.live.utils.a.f(f, "stopLocalAudioStream(" + r5 + ") ; value = " + r1);
        if (r5 == true) goto L9;
        if (r1 != 0) goto L8;
        n.G(System.currentTimeMillis());
    L12:
        return Integer.valueOf(r1);
    L8:
        n.k(String.valueOf(r1), 0);
        goto L12
    L9:
        n.o();
        n.x();
        goto L12
    L10:
        r1 = u();
        goto L12
    }

    @NotNull
    public Integer H(@NotNull String r5, @NotNull String r6) {
        Intrinsics.g(r5, "roomId");
        Intrinsics.g(r6, "uid");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.removeSubscribe(r5, r6);
        tv.athena.live.utils.a.f(f, "removeSubscribe(" + r5 + ", " + r6 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer H0(boolean r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L10;
        int r1 = r0.stopLocalVideoStream(r5);
        tv.athena.live.utils.a.f(f, "stopLocalVideoStream (" + r5 + ") ; value = " + r1);
        if (r5 == true) goto L9;
        if (r1 != 0) goto L8;
        n.H(System.currentTimeMillis());
    L12:
        return Integer.valueOf(r1);
    L8:
        n.m(String.valueOf(r1), 0);
        goto L12
    L9:
        n.p();
        n.B();
        goto L12
    L10:
        r1 = u();
        goto L12
    }

    public int I(@NotNull ByteBuffer r5, int r6) {
        Intrinsics.g(r5, RemoteMessageConst.DATA);
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        int r1 = r0.sendMediaExtraInfo(r5, r6);
        tv.athena.live.utils.a.f(f, "sendMediaExtraInfo(" + r5 + ',' + r6 + ") ; value = " + r1);
        return r1;
    L6:
        return u();
    }

    public int I0() {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        int r1 = r0.stopRecordBackgroundSound();
        tv.athena.live.utils.a.f(f, "stopRecordBackgroundSound; value = " + r1);
        return r1;
    L6:
        return u();
    }

    @NotNull
    public Integer J(@NotNull byte[] r5) {
        Intrinsics.g(r5, "msgData");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.sendUserAppMsgData(r5);
        tv.athena.live.utils.a.f(f, "sendUserAppMsgData value = " + r1 + " ; " + r5);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer J0(@NotNull String r5, boolean r6) {
        Intrinsics.g(r5, "uid");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.stopRemoteAudioStream(r5, r6);
        tv.athena.live.utils.a.f(f, "stopRemoteAudioStream (" + r5 + ", " + r6 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @Nullable
    public Integer K(@NotNull tv.athena.live.basesdk.config.a r2) {
        Intrinsics.g(r2, "config");
        new StringBuilder().append("setATHRtcVideoTransConfig playType = ");
        throw null;
    }

    @NotNull
    public Integer K0(@NotNull String r7, boolean r8) {
        Intrinsics.g(r7, "uid");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L7;
        int r1 = r0.stopRemoteVideoStream(r7, r8);
        tv.athena.live.utils.a.f(f, "stopRemoteVideoStream (" + r7 + ", " + r8 + ") ; value = " + r1);
        if (r8 == false) goto L9;
        n r9 = n.k;
        n.b(String.valueOf(r9.c(r7)), 0, 2, null);
        r9.A(r7);
    L9:
        return Integer.valueOf(r1);
    L7:
        r1 = u();
        goto L9
    }

    @NotNull
    public Integer L(int r2) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L7;
        if (r0 != null) goto L6;
        Intrinsics.r();
    L6:
        int r3 = r0.setArea(r2);
    L9:
        return Integer.valueOf(r3);
    L7:
        r3 = u();
        goto L9
    }

    @NotNull
    public Integer L0() {
        e.h.c().f();
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.stopVideoPreview();
        tv.athena.live.utils.a.f(f, "stopVideoPreview value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer M(int r5, int r6, int r7) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setAudioConfig(r5, r6, r7);
        tv.athena.live.utils.a.f(f, "setAudioConfig(" + r5 + ", " + r6 + ", " + r7 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer M0(boolean r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.switchFrontCamera(r5);
        tv.athena.live.utils.a.f(f, "switchFrontCamera(" + r5 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    public void N(int r2) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L8;
        if (r0 != null) goto L6;
        Intrinsics.r();
    L6:
        r0.setAudioSourceType(r2);
        return;
    }

    public final void N0() {
        e.h.c().h();
    }

    @NotNull
    public Integer O(int r2, int r3, int r4, int r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r6 = r0.setAudioVolumeIndication(r2, r3, r4, r5);
        tv.athena.live.utils.a.f(f, "setAudioVolumeIndication value = " + r6);
    L7:
        return Integer.valueOf(r6);
    L5:
        r6 = u();
        goto L7
    }

    public final void O0(@NotNull tv.athena.live.basesdk.thunderblotwrapper.a r2) {
        Intrinsics.g(r2, "listener");
        e.h.c().i(r2);
    }

    @NotNull
    public Integer P(@NotNull ThunderRtcConstant.CompressorParam r5) {
        Intrinsics.g(r5, RemoteMessageConst.MessageBody.PARAM);
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setCompressorParam(r5);
        tv.athena.live.utils.a.f(f, "setEnableCompressor value = " + r1 + " ; " + r5);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer P0(@NotNull byte[] r2) {
        Intrinsics.g(r2, "token");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L7;
        if (r0 != null) goto L6;
        Intrinsics.r();
    L6:
        int r3 = r0.updateToken(r2);
    L9:
        return Integer.valueOf(r3);
    L7:
        r3 = u();
        goto L9
    }

    public int Q(@NotNull ThunderCustomVideoSource r5) {
        Intrinsics.g(r5, "videoSource");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        int r1 = r0.setCustomVideoSource(r5);
        tv.athena.live.utils.a.f(f, "setCustomVideoSource(" + r5 + ") ; value = " + r1);
        return r1;
    L6:
        return u();
    }

    @NotNull
    public Integer R(boolean r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setEnableCompressor(r5);
        tv.athena.live.utils.a.f(f, "setEnableCompressor value = " + r1 + " ; " + r5);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer S(boolean r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setEnableEqualizer(r5);
        tv.athena.live.utils.a.f(f, "setEnableEqualizer value = " + r1 + " ; " + r5);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    public int T(boolean r4) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        int r5 = r0.setEnableInEarMonitor(r4);
        tv.athena.live.utils.a.f(f, "setEnableInEarMonitor; value = " + r5);
        return r5;
    L6:
        return u();
    }

    @NotNull
    public Integer U(boolean r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setEnableLimiter(r5);
        tv.athena.live.utils.a.f(f, "setEnableLimiter value = " + r1 + " ; " + r5);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer V(boolean r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setEnableReverb(r5);
        tv.athena.live.utils.a.f(f, "setEnableReverb value = " + r1 + " ; " + r5);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer W(@NotNull int[] r5) {
        Intrinsics.g(r5, "gains");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setEqGains(r5);
        tv.athena.live.utils.a.f(f, "setEqGains value = " + r1 + " ; " + r5);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer X(@NotNull float[] r5) {
        Intrinsics.g(r5, "gains");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setEqGainsParam(r5);
        tv.athena.live.utils.a.f(f, "setEqGainsParam value = " + r1 + " ; " + r5);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    public void Y(long r4) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        r0.setExternalAudioProcessor(r4);
        tv.athena.live.utils.a.f(f, "setExternalAudioProcessor eap = " + r4 + ' ');
        return;
    }

    @NotNull
    public Integer Z(@NotNull ThunderRtcConstant.LimterParam r5) {
        Intrinsics.g(r5, RemoteMessageConst.MessageBody.PARAM);
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setLimiterParam(r5);
        tv.athena.live.utils.a.f(f, "setLimiterParam value = " + r1 + " ; " + r5);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @Nullable
    public Integer a(@NotNull String r5) {
        Intrinsics.g(r5, RemoteMessageConst.Notification.URL);
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.addPublishOriginStreamUrl(r5);
        tv.athena.live.utils.a.f(f, "addPublishOriginStreamUrl( " + r5 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @Nullable
    public Integer a0(@NotNull String r5, @NotNull LiveTranscoding r6) {
        Intrinsics.g(r5, "taskId");
        Intrinsics.g(r6, "transcoding");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setLiveTranscodingTask(r5, r6);
        tv.athena.live.utils.a.f(f, "setLiveTranscodingTask( " + r5 + ", " + r6 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @Nullable
    public Integer b(@NotNull String r5, @NotNull String r6) {
        Intrinsics.g(r5, "taskId");
        Intrinsics.g(r6, RemoteMessageConst.Notification.URL);
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.addPublishTranscodingStreamUrl(r5, r6);
        tv.athena.live.utils.a.f(f, "addPublishTranscodingStreamUrl(" + r5 + ", " + r6 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer b0(int r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setLocalCanvasScaleMode(r5);
        tv.athena.live.utils.a.f(f, "setLocalCanvasScaleMode( " + r5 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer c(@NotNull String r5, @NotNull String r6) {
        Intrinsics.g(r5, "roomId");
        Intrinsics.g(r6, "uid");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.addSubscribe(r5, r6);
        tv.athena.live.utils.a.f(f, "addSubscrible(" + r5 + ", " + r6 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer c0(@NotNull ThunderVideoCanvas r5) {
        Intrinsics.g(r5, "localThunderVideoCanvas");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setLocalVideoCanvas(r5);
        tv.athena.live.utils.a.f(f, "setLocalVideoCanvas(" + r5 + ") value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @Nullable
    public Bitmap d() {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        Bitmap r1 = r0.captureLocalScreenShot();
        tv.athena.live.utils.a.f(f, "captureLocalScreenShot " + r1);
        return r1;
    L6:
        return null;
    }

    @NotNull
    public Integer d0(int r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setLocalVideoMirrorMode(r5);
        tv.athena.live.utils.a.f(f, "setLocalVideoMirrorMode (" + r5 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @Nullable
    public ThunderAudioFilePlayer e() {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        tv.athena.live.utils.a.f(f, "createAudioFilePlayer");
        return r0.createAudioFilePlayer();
    L5:
        return null;
    }

    public int e0(@NotNull IThunderMediaExtraInfoCallback r5) {
        Intrinsics.g(r5, "callback");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        int r1 = r0.setMediaExtraInfoCallback(r5);
        tv.athena.live.utils.a.f(f, "setMediaExtraInfoCallback(" + r5 + ") ; value = " + r1);
        return r1;
    L6:
        return u();
    }

    public void f(@NotNull ThunderAudioFilePlayer r4) {
        Intrinsics.g(r4, "audioFilePlayer");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        tv.athena.live.utils.a.f(f, "destroyAudioFilePlayer");
        r0.destroyAudioFilePlayer(r4);
        return;
    }

    @NotNull
    public Integer f0(int r5) {
        if (s() == true) goto L5;
        int r0 = u();
        ThunderEngine r1 = this.a;
        if (r1 == null) goto L9;
        tv.athena.live.utils.a.f(f, "setMediaMode(" + r5 + ')');
        r0 = r1.setMediaMode(r5);
    L9:
        tv.athena.live.utils.a.f(f, "setMediaMode return " + r0);
        return Integer.valueOf(r0);
    L5:
        return Integer.valueOf(u());
    }

    @NotNull
    public Integer g() {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.disableAudioEngine();
        tv.athena.live.utils.a.f(f, "disableAudioEngine value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @Nullable
    public Integer g0(int r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setMicVolume(r5);
        tv.athena.live.utils.a.f(f, "setMicVolume( " + r5 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer h() {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.disableVideoEngine();
        tv.athena.live.utils.a.f(f, "disableVideoEnginee value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    public void h0(@NotNull ThunderMultiVideoViewParam r5) {
        Intrinsics.g(r5, "params");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        tv.athena.live.utils.a.f(f, "setMultiVideoViewLayout (" + r5 + ')');
        r0.setMultiVideoViewLayout(r5);
        return;
    }

    public int i(boolean r4) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        int r5 = r0.enableAGC(r4);
        tv.athena.live.utils.a.f(f, "enableAGC; value = " + r5);
        return r5;
    L6:
        return u();
    }

    @NotNull
    public Integer i0(@NotNull String r5) {
        Intrinsics.g(r5, "options");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setParameters(r5);
        tv.athena.live.utils.a.f(f, "setParameters value = " + r1 + " ; " + r5);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    public void j(boolean r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        tv.athena.live.utils.a.f(f, "enableAudioDataIndication( " + r5 + ')');
        r0.enableAudioDataIndication(r5);
        return;
    }

    public int j0(int r4) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        int r5 = r0.setRecordBackgroundSoundVolume(r4);
        tv.athena.live.utils.a.f(f, "setRecordBackgroundSoundVolume; value = " + r5);
        return r5;
    L6:
        return u();
    }

    @NotNull
    public Integer k() {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.enableAudioEngine();
        tv.athena.live.utils.a.f(f, "enableAudioEngine value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    public void k0(@NotNull String r4, int r5) {
        Intrinsics.g(r4, "uid");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        r0.setRemoteAudioStreamsVolume(r4, r5);
        tv.athena.live.utils.a.f(f, "setRemoteAudioStreamsVolume; uid = " + r4 + "; volume = " + r5);
        return;
    }

    public void l(boolean r4) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        r0.enableAudioPlaySpectrum(r4);
        tv.athena.live.utils.a.f(f, "enableAudioPlaySpectrum enable = " + r4 + ' ');
        return;
    }

    @NotNull
    public Integer l0(@NotNull String r5, int r6) {
        Intrinsics.g(r5, "uid");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setRemoteCanvasScaleMode(r5, r6);
        tv.athena.live.utils.a.f(f, "setRemoteCanvasScaleMode (" + r5 + ", " + r6 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer m(int r2, int r3, int r4, int r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r6 = r0.setAudioVolumeIndication(r2, r3, r4, r5);
        tv.athena.live.utils.a.f(f, "enableAudioVolumeIndication value = " + r6);
    L7:
        return Integer.valueOf(r6);
    L5:
        r6 = u();
        goto L7
    }

    public void m0(int r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        tv.athena.live.utils.a.f(f, "setRemotePlayType   = (" + r5 + ')');
        r0.setRemotePlayType(r5);
        return;
    }

    public void n(boolean r4, int r5, int r6) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        r0.enableCapturePcmDataCallBack(r4, r5, r6);
        tv.athena.live.utils.a.f(f, "enableCapturePcmDataCallBack enable = " + r4 + " ; " + r5 + " ; " + r6);
        return;
    }

    @NotNull
    public Integer n0(@NotNull ThunderVideoCanvas r8) {
        Intrinsics.g(r8, "remoteView");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L8;
        tv.athena.live.constants.b.a r1 = tv.athena.live.constants.b.c;
        r1.c(r1.a() + 1);
        String r2 = f;
        tv.athena.live.utils.a.f(r2, "Play Count Statistics ThunderPlayCount = " + r1.a() + " , VodPlayCount = " + r1.b());
        int r3 = r0.setRemoteVideoCanvas(r8);
        tv.athena.live.utils.a.f(r2, "setRemoteVideoCanvas (" + r8 + ") ; value = " + r3);
        t.d.a("startFromSetThunderView");
        n r4 = n.k;
        if (r3 == 0) goto L7;
        String r5 = r8.mUid;
        Intrinsics.d(r5, "remoteView.mUid");
        n.q(String.valueOf(r4.c(r5)), String.valueOf(r3), 0);
        String r9 = r8.mUid;
        Intrinsics.d(r9, "remoteView.mUid");
        r4.A(r9);
    L10:
        return Integer.valueOf(r3);
    L7:
        String r10 = r8.mUid;
        Intrinsics.d(r10, "remoteView.mUid");
        r4.I(r10, System.currentTimeMillis());
        goto L10
    L8:
        r3 = u();
        goto L10
    }

    @NotNull
    public Integer o(int r2, int r3, int r4, int r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r6 = r0.enableCaptureVolumeIndication(r2, r3, r4, r5);
        tv.athena.live.utils.a.f(f, "enableCaptureVolumeIndication value = " + r6);
    L7:
        return Integer.valueOf(r6);
    L5:
        r6 = u();
        goto L7
    }

    @NotNull
    public Integer o0(@NotNull ThunderRtcConstant.ReverbExParameter r5) {
        Intrinsics.g(r5, RemoteMessageConst.MessageBody.PARAM);
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setReverbExParameter(r5);
        tv.athena.live.utils.a.f(f, "setReverbExParameter value = " + r1 + " ; " + r5);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer p(boolean r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.enableLocalVideoCapture(r5);
        tv.athena.live.utils.a.f(f, "enableLocalVideoCapture (" + r5 + ')');
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @Deprecated
    @NotNull
    public Integer p0(int r2, int r3) {
        if (s() == true) goto L5;
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L11;
        if (r0 != null) goto L10;
        Intrinsics.r();
    L10:
        int r4 = r0.setRoomConfig(r2, r3);
    L13:
        return Integer.valueOf(r4);
    L11:
        r4 = u();
        goto L13
    L5:
        return Integer.valueOf(u());
    }

    public void q(boolean r5, int r6, int r7) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        boolean r1 = r0.enableRenderPcmDataCallBack(r5, r6, r7);
        tv.athena.live.utils.a.f(f, "enableRenderPcmDataCallBack value = " + r1 + " ; " + r5 + ", " + r6 + ", " + r7);
        return;
    }

    public void q0(int r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        tv.athena.live.utils.a.f(f, "setRoomMode (" + r5 + ')');
        r0.setRoomMode(r5);
        return;
    }

    @NotNull
    public Integer r() {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.enableVideoEngine();
        tv.athena.live.utils.a.f(f, "enableVideoEngine value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @Nullable
    public Integer r0(int r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setRtcDefaultTransIdInAuto(r5);
        tv.athena.live.utils.a.f(f, "setRtcDefaultTransIdInAuto value = " + r1 + " ,defaultTransIdInAuto = " + r5);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    public void s0(long r2) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        r0.setSceneId(r2);
        return;
    }

    public int t(@NotNull String r2) {
        Intrinsics.g(r2, "uid");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L7;
        return r0.getPlayingVideoTransId(r2);
    L7:
        return u();
    }

    public void t0(int r2) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        r0.setSoundEffect(r2);
        return;
    }

    @Nullable
    public Integer u0(@NotNull String r5, int r6) {
        Intrinsics.g(r5, "uid");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.setSubscribeVideoTransId(r5, r6);
        tv.athena.live.utils.a.f(f, "setSubscribeVideoTransId value = " + r1 + " ,uid = " + r5 + " ,subTransId = " + r6);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @Nullable
    public ThunderEngine v() {
        return this.a;
    }

    @NotNull
    public Integer v0(boolean r2) {
        if (s() == true) goto L5;
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L11;
        if (r0 != null) goto L10;
        Intrinsics.r();
    L10:
        int r3 = r0.setUse64bitUid(r2);
    L13:
        return Integer.valueOf(r3);
    L11:
        r3 = u();
        goto L13
    L5:
        return Integer.valueOf(u());
    }

    @Nullable
    public final ThunderVideoEncodeParam w() {
        tv.athena.live.utils.a.f(f, "getThunderVideoEncodeParam : " + this + ' ' + this.e);
        LpfConfig.ThunderVideoEncoderParam r0 = this.e;
        if (r0 == null) goto L6;
        ThunderVideoEncodeParam r1 = new ThunderVideoEncodeParam();
        r1.width = r0.width;
        r1.height = r0.height;
        r1.frameRate = r0.frameRate;
        r1.codeRate = r0.bitrate;
        return r1;
    L6:
        ThunderEngine r2 = this.a;
        if (r2 != null) goto L9;
        return null;
    L9:
        return r2.getVideoEncoderParam(this.d);
    }

    public int w0(int r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L7;
        int r1 = r0.setVideoCaptureOrientation(r5);
        tv.athena.live.utils.a.f(f, "setVideoCaptureOrientation " + r5 + ' ' + r1);
        return r1;
    L7:
        return u();
    }

    public int x() {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L6;
        int r1 = r0.getVideoCaptureOrientation();
        tv.athena.live.utils.a.f(f, "getVideoCaptureOrientation; value = " + r1);
        return r1;
    L6:
        return u();
    }

    @Nullable
    public Integer x0(@NotNull ThunderVideoEncoderConfiguration r5) {
        Intrinsics.g(r5, "yyVideoConfig");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        this.d = r5;
        this.e = null;
        int r1 = r0.setVideoEncoderConfig(r5);
        tv.athena.live.utils.a.f(f, "setVideoEncoderConfig( " + r5 + ") ; value = " + r1);
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer y(@NotNull byte[] r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.g(r3, "token");
        Intrinsics.g(r4, "roomName");
        Intrinsics.g(r5, "uid");
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L14;
        this.c = true;
        if (r0 != null) goto L7;
        Intrinsics.r();
    L7:
        int r6 = r0.joinRoom(r3, r4, r5);
        if (r6 == 0) goto L10;
        n.g(String.valueOf(r6), 0);
    L12:
        return Integer.valueOf(r6);
    L10:
        n.F(System.currentTimeMillis());
        this.b = true;
        goto L12
    L14:
        return Integer.valueOf(u());
    }

    @Nullable
    public Integer y0(int r5) {
        ThunderEngine r0 = this.a;
        if (r0 == null) goto L5;
        r0.setVoiceChanger(r5);
        int r1 = 0;
        tv.athena.live.utils.a.f(f, "setVoiceChanger( " + r5 + ") ; value = 0");
    L7:
        return Integer.valueOf(r1);
    L5:
        r1 = u();
        goto L7
    }

    @NotNull
    public Integer z() {
        if (this.a == null) goto L11;
        this.c = false;
        if (this.b == true) goto L7;
        n.h();
    L7:
        ThunderEngine r0 = this.a;
        if (r0 != null) goto L10;
        Intrinsics.r();
    L10:
        int r1 = r0.leaveRoom();
    L13:
        return Integer.valueOf(r1);
    L11:
        r1 = u();
        goto L13
    }

    public final void z0(@Nullable ThunderEngine r4) {
        tv.athena.live.utils.a.f(f, "ThunderHandle : " + this);
        this.a = r4;
    }
}
