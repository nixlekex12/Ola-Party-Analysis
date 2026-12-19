package com.yy.mediaservice.rtccomponent;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.thunder.livesdk.ThunderAudioFilePlayer;
import com.thunder.livesdk.ThunderEngine;
import com.thunder.livesdk.ThunderRtcConstant;
import com.venus.Venus;
import com.yy.appbase.unifyconfig.config.a7;
import com.yy.appbase.unifyconfig.config.fd;
import com.yy.base.logger.m;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.broadcast.IBroadcastComponentApi;
import tv.athena.live.base.manager.LiveRoomComponentManager;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class f implements c {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final List<Integer> c = null;

    @Nullable
    private LiveRoomComponentManager a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
        c = new ArrayList();
    }

    public f(@Nullable LiveRoomComponentManager r1) {
        this.a = r1;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public void a(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "uid");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L9;
        r1.setRemoteAudioStreamsVolume(r3, r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer addSubscribe(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        Intrinsics.checkNotNullParameter(r4, "uid");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.addSubscribe(r3, r4);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public void b(long r3, @NotNull float[] r5, @NotNull float[] r6) {
        Intrinsics.checkNotNullParameter(r5, "position");
        Intrinsics.checkNotNullParameter(r6, "axisForward");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L10;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L11;
        ThunderEngine r2 = r1.getThunderEngine();
        if (r2 == null) goto L12;
        r2.updateAudioUidPosition(String.valueOf(r3), r5, r6);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public void c(boolean r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L10;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L11;
        ThunderEngine r2 = r1.getThunderEngine();
        if (r2 == null) goto L12;
        r2.enableVoicePosition(r3);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public ThunderAudioFilePlayer createAudioFilePlayer() {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.createAudioFilePlayer();
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public void d(float r4) {
        m.l("TbAudioComponent", "setAudioReceiveRange:" + r4, new Object[0]);
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L10;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L11;
        ThunderEngine r2 = r1.getThunderEngine();
        if (r2 == null) goto L12;
        r2.setAudioReceiveRange(r4);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer e(@NotNull com.yy.hiyo.voice.base.bean.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        ThunderRtcConstant.CompressorParam r0 = new ThunderRtcConstant.CompressorParam();
        r0.mAttackTime = r3.f;
        r0.mKnee = r3.d;
        r0.mMakeupGain = r3.b;
        r0.mRatio = r3.c;
        r0.mReleaseTime = r3.e;
        r0.mThreshold = r3.a;
        LiveRoomComponentManager r4 = this.a;
        if (r4 == null) goto L7;
        IBroadcastComponentApi r5 = (IBroadcastComponentApi) r4.b(IBroadcastComponentApi.class);
        if (r5 == null) goto L7;
        return r5.setCompressorParam(r0);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public void enableAudioDataIndication(boolean r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L9;
        r1.enableAudioDataIndication(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public void enableAudioPlaySpectrum(boolean r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L9;
        r1.enableAudioPlaySpectrum(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public void enableCapturePcmDataCallBack(boolean r3, int r4, int r5) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L9;
        r1.enableCapturePcmDataCallBack(r3, r4, r5);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer enableCaptureVolumeIndication(int r3, int r4, int r5, int r6) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.enableCaptureVolumeIndication(r3, r4, r5, r6);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public void enableRenderPcmDataCallBack(boolean r3, int r4, int r5) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L9;
        r1.enableRenderPcmDataCallBack(r3, r4, r5);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public int f(@NotNull String[] r6) {
        Intrinsics.checkNotNullParameter(r6, "modelPathList");
        m.l("TbAudioComponent", "start initLipSync", new Object[0]);
        ArrayList r1 = new ArrayList();
        List<Integer> r3 = c;
        if ((!r3.isEmpty()) == false) goto L5;
        r1.addAll(r3);
    L5:
        Iterator r2 = r1.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        q(((Number) r2.next()).intValue());
        goto L7
    L9:
        int r7 = Venus.initLipSync(r6);
        if (r7 <= 0) goto L12;
        c.add(Integer.valueOf(r7));
    L12:
        m.l("TbAudioComponent", "initLipSync:" + r7, new Object[0]);
        a7 r0 = fd.b.b();
        Venus.setLipSyncConfig(r7, "bs_post_smooth", r0.a());
        Venus.setLipSyncConfig(r7, "head_post_smooth", r0.d());
        Venus.setLipSyncConfig(r7, "head_post_alpha", r0.c());
        Venus.setLipSyncConfig(r7, "jawDrop", r0.e());
        Venus.setLipSyncConfig(r7, "jawThrust", r0.g());
        Venus.setLipSyncConfig(r7, "pucker", r0.h());
        Venus.setLipSyncConfig(r7, "use_random_pose", r0.i());
        Venus.setLipSyncConfig(r7, "jawDropLipTowards", r0.f());
        Venus.setLipSyncConfig(r7, "funneler", r0.b());
        return r7;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public void j(boolean r4) {
        m.l("TbAudioComponent", "enableLipSync:" + r4, new Object[0]);
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L10;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L11;
        ThunderEngine r2 = r1.getThunderEngine();
        if (r2 == null) goto L12;
        r2.enableCapture3ADataCallBack(r4, 16000, 1, true);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public int k(@Nullable byte[] r3) {
        ByteBuffer r4 = ByteBuffer.wrap(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "wrap(msgData)");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L9;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L9;
        ThunderEngine r2 = r1.getThunderEngine();
        if (r2 == null) goto L9;
        Integer r5 = Integer.valueOf(r2.sendAudioMediaExtraInfo(r4, r4.remaining()));
    L10:
        if (r5 != null) goto L14;
        return -1;
    L14:
        return r5.intValue();
    L9:
        r5 = null;
        goto L10
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer l(@NotNull com.yy.hiyo.voice.base.bean.f r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        ThunderRtcConstant.ReverbExParameter r0 = new ThunderRtcConstant.ReverbExParameter();
        r0.mRoomSize = r3.a;
        r0.mPreDelay = r3.b;
        r0.mReverberance = r3.c;
        r0.mHfDamping = r3.d;
        r0.mToneLow = r3.e;
        r0.mToneHigh = r3.f;
        r0.mWetGain = r3.g;
        r0.mDryGain = r3.h;
        r0.mStereoWidth = r3.i;
        LiveRoomComponentManager r4 = this.a;
        if (r4 == null) goto L7;
        IBroadcastComponentApi r5 = (IBroadcastComponentApi) r4.b(IBroadcastComponentApi.class);
        if (r5 == null) goto L7;
        return r5.setReverbExParameter(r0);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public int n(boolean r3) {
        if (r3 == false) goto L9;
        LiveRoomComponentManager r4 = this.a;
        if (r4 == null) goto L15;
        IBroadcastComponentApi r5 = (IBroadcastComponentApi) r4.b(IBroadcastComponentApi.class);
        if (r5 != null) goto L17;
        return -1;
    L17:
        return r5.startRecordBackgroundSound();
    L15:
        return -1;
    L9:
        LiveRoomComponentManager r6 = this.a;
        if (r6 == null) goto L18;
        IBroadcastComponentApi r7 = (IBroadcastComponentApi) r6.b(IBroadcastComponentApi.class);
        if (r7 != null) goto L14;
        return -1;
    L14:
        return r7.stopRecordBackgroundSound();
    L18:
        return -1;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer o(@NotNull com.yy.hiyo.voice.base.bean.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        ThunderRtcConstant.LimterParam r0 = new ThunderRtcConstant.LimterParam();
        r0.fAttack = r3.e;
        r0.fCeiling = r3.a;
        r0.fLookahead = r3.f;
        r0.fLookaheadRatio = r3.g;
        r0.fPreGain = r3.c;
        r0.fRMS = r3.h;
        r0.fRelease = r3.d;
        r0.fStLink = r3.i;
        r0.fThreshold = r3.b;
        LiveRoomComponentManager r4 = this.a;
        if (r4 == null) goto L7;
        IBroadcastComponentApi r5 = (IBroadcastComponentApi) r4.b(IBroadcastComponentApi.class);
        if (r5 == null) goto L7;
        return r5.setLimiterParam(r0);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public synchronized void q(int r6) {
        monitor-enter(this);
        m.l("TbAudioComponent", "destroyLipSync", new Object[0]);     // Catch: Throwable -> L14
        if (r6 <= 0) goto L11;
        List<Integer> r0 = c;     // Catch: Throwable -> L14
        if (r0.contains(Integer.valueOf(r6)) == false) goto L11;
        r0.remove(Integer.valueOf(r6));     // Catch: Exception -> L9 Throwable -> L14
    L9:
        e = move-exception;
        m.d("TbAudioComponent", "e:" + e, new Object[0]);     // Catch: Throwable -> L14
    L11:
        Venus.destoryLipSync(r6);     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer removeSubscribe(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        Intrinsics.checkNotNullParameter(r4, "uid");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.removeSubscribe(r3, r4);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer setAudioConfig(int r3, int r4, int r5) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setAudioConfig(r3, r4, r5);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public void setAudioSourceType(int r5) {
        int r2 = 2;
        if ((r5 & 3) != 3) goto L6;
    L14:
        LiveRoomComponentManager r6 = this.a;
        if (r6 == null) goto L22;
        IBroadcastComponentApi r7 = (IBroadcastComponentApi) r6.b(IBroadcastComponentApi.class);
        if (r7 == null) goto L23;
        r7.setAudioSourceType(r2);
        return;
    L23:
        return;
    L22:
        return;
    L6:
        if ((r5 & 1) != 1) goto L9;
        r2 = 0;
        goto L14
    L9:
        if ((r5 & 2) != 2) goto L12;
        r2 = 1;
        goto L14
    L12:
        if (com.yy.base.g.f == true) goto L21;
        r2 = 10;
        goto L14
    L21:
        throw new Exception("illegal audio source to convert to publish mode");
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer setAudioVolumeIndication(int r3, int r4, int r5, int r6) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setAudioVolumeIndication(r3, r4, r5, r6);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer setEnableCompressor(boolean r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setEnableCompressor(r3);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer setEnableEqualizer(boolean r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setEnableEqualizer(r3);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer setEnableLimiter(boolean r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setEnableLimiter(r3);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer setEnableReverb(boolean r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setEnableReverb(r3);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer setEqGains(@NotNull int[] r3) {
        Intrinsics.checkNotNullParameter(r3, "gains");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setEqGains(r3);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public void setExternalAudioProcessor(long r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L9;
        r1.setExternalAudioProcessor(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer setMicVolume(int r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setMicVolume(r3);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public void setSoundEffect(int r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L9;
        r1.setSoundEffect(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer setVoiceChanger(int r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setVoiceChanger(r3);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Boolean startAudioSaver(@NotNull String r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "fileName");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return Boolean.valueOf(r1.startAudioSaver(r3, r4, r5));
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer stopAllRemoteAudioStreams(boolean r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.stopAllRemoteAudioStreams(r3);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Boolean stopAudioSaver() {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return Boolean.valueOf(r1.stopAudioSaver());
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer stopLocalAudioStream(boolean r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.stopLocalAudioStream(r3);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer stopRemoteAudioStream(@NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "uid");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.stopRemoteAudioStream(r3, r4);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    public int u(boolean r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setEnableInEarMonitor(r3);
    L7:
        return -1;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @NotNull
    public com.yy.mediaservice.rtc.bean.a w(int r9, @Nullable byte[] r10, int r11, int r12, int r13, boolean r14) {
        Venus.VN_LipSyncData r7 = new Venus.VN_LipSyncData();
        Venus.applyLipSync(r9, r10, r11, r13, r12, r14, r7);
        com.yy.mediaservice.rtc.bean.a r15 = new com.yy.mediaservice.rtc.bean.a();
        r15.c(r7.blendshapes53());
        r15.d(r7.head_pose);
        return r15;
    }

    @Override // com.yy.mediaservice.rtccomponent.c
    @Nullable
    public Integer z(@NotNull float[] r3) {
        Intrinsics.checkNotNullParameter(r3, "gains");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setEqGainsParam(r3);
    L7:
        return null;
    }
}
