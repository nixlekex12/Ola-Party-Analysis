package tv.athena.live.api.broadcast;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.thunder.livesdk.IThunderMediaExtraInfoCallback;
import com.thunder.livesdk.LiveTranscoding;
import com.thunder.livesdk.ThunderAudioFilePlayer;
import com.thunder.livesdk.ThunderCustomVideoSource;
import com.thunder.livesdk.ThunderEngine;
import com.thunder.livesdk.ThunderMultiVideoViewParam;
import com.thunder.livesdk.ThunderRtcConstant;
import com.thunder.livesdk.ThunderVideoCanvas;
import com.thunder.livesdk.ThunderVideoEncoderConfiguration;
import com.thunder.livesdk.video.IVideoCaptureObserver;
import com.yy.liveplatform.proto.nano.LpfMedia;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.broadcast.bean.AthCatonPromptInfo;
import tv.athena.live.api.broadcast.bean.StartLiveParams;
import tv.athena.live.api.broadcast.bean.StartPreviewParams;
import tv.athena.live.api.wath.MediaType;
import tv.athena.live.base.arch.b;
import tv.athena.live.basesdk.thunderblotwrapper.a;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IBroadcastComponentApi extends b {

    @Metadata
    public static final class DefaultImpls {
        public static /* synthetic */ void isPushToCDN$default(IBroadcastComponentApi r0, MediaType r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 1) == 0) goto L6;
            r1 = MediaType.MT_AV;
        L6:
            r0.isPushToCDN(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isPushToCDN");
        }

        public static /* synthetic */ void startLive$default(IBroadcastComponentApi r7, String r8, String r9, String r10, int r11, IDataCallback r12, Integer r13, int r14, Object r15) {
            if (r15 != null) goto L9;
            if ((r14 & 32) == 0) goto L6;
            r13 = 2;
        L6:
            r7.startLive(r8, r9, r10, r11, r12, r13);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startLive");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void stopLive$default(IBroadcastComponentApi r1, String r2, IDataCallback r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 1) == 0) goto L7;
            r2 = null;
        L7:
            if ((r4 & 2) == 0) goto L9;
            r3 = null;
        L9:
            r1.stopLive(r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopLive");
        }
    }

    @Metadata
    public interface SnapshotListener {
        void onCaptureLocalScreenShot(int r1, @Nullable String r2, @Nullable Bitmap r3);
    }

    @Nullable
    /* synthetic */ Integer addPublishOriginStreamUrl(@NotNull String r1);

    @Nullable
    /* synthetic */ Integer addPublishTranscodingStreamUrl(@NotNull String r1, @NotNull String r2);

    @Nullable
    /* synthetic */ Integer addSubscribe(@NotNull String r1, @NotNull String r2);

    @Nullable
    /* synthetic */ Bitmap captureLocalScreenShot();

    void captureLocalScreenShot(@NotNull String r1, int r2, int r3, int r4, @NotNull SnapshotListener r5);

    void changeLiveMediaType(int r1, @NotNull IDataCallback<LpfMedia.UpdateMediaTypeResp> r2);

    void changeLiveRoomType(int r1, @NotNull IDataCallback<LpfMedia.ChangeLiveRoomTypeResp> r2);

    void checkLivePermission(int r1, @NotNull IDataCallback<LpfMedia.CheckLivePermissionResp> r2);

    @Nullable
    /* synthetic */ ThunderAudioFilePlayer createAudioFilePlayer();

    /* synthetic */ void destroyAudioFilePlayer(@NotNull ThunderAudioFilePlayer r1);

    @Nullable
    /* synthetic */ Integer disableAudioEngine();

    @Nullable
    /* synthetic */ Integer disableVideoEngine();

    /* synthetic */ int enableAGC(boolean r1);

    @Deprecated
    void enableAudio(boolean r1);

    /* synthetic */ void enableAudioDataIndication(boolean r1);

    @Nullable
    /* synthetic */ Integer enableAudioEngine();

    /* synthetic */ void enableAudioPlaySpectrum(boolean r1);

    @Nullable
    /* synthetic */ Integer enableAudioVolumeIndication(int r1, int r2, int r3, int r4);

    /* synthetic */ void enableCapturePcmDataCallBack(boolean r1, int r2, int r3);

    @Nullable
    /* synthetic */ Integer enableCaptureVolumeIndication(int r1, int r2, int r3, int r4);

    @Nullable
    /* synthetic */ Integer enableLocalVideoCapture(boolean r1);

    /* synthetic */ void enableRenderPcmDataCallBack(boolean r1, int r2, int r3);

    @Nullable
    /* synthetic */ Integer enableVideoEngine();

    @Override // tv.athena.live.base.arch.b
    /* synthetic */ Class<? extends b> getApiKey();

    @Nullable
    IAudioFilePlayer getAudioFilePlayer();

    /* synthetic */ int getPlayingVideoTransId(@NotNull String r1);

    @Nullable
    /* synthetic */ ThunderEngine getThunderEngine();

    /* synthetic */ int getVideoCaptureOrientation();

    void isPushToCDN(@Nullable MediaType r1, boolean r2);

    void observeLivePublishQuality(boolean r1, @Nullable ILivePublishQualityListener r2);

    void onDestroy();

    void onLeave();

    void openScreenCap(@NotNull FragmentActivity r1, @NotNull Function1<? super Integer, Unit> r2);

    void registerAbsThunderEventListener(@NotNull a r1);

    /* synthetic */ int registerVideoCaptureFrameObserver(@NotNull IVideoCaptureObserver r1);

    @Nullable
    /* JADX INFO: renamed from: registerVideoCaptureFrameObserver, reason: collision with other method in class */
    /* synthetic */ Integer mo1010registerVideoCaptureFrameObserver(@Nullable IVideoCaptureObserver r1);

    /* synthetic */ int registerVideoCaptureTextureObserver(@NotNull IGPUProcess r1);

    @Nullable
    /* JADX INFO: renamed from: registerVideoCaptureTextureObserver, reason: collision with other method in class */
    /* synthetic */ Integer mo1011registerVideoCaptureTextureObserver(@Nullable IGPUProcess r1);

    @Nullable
    /* synthetic */ Integer removeLiveTranscodingTask(@NotNull String r1);

    @Nullable
    /* synthetic */ Integer removePublishOriginStreamUrl(@NotNull String r1);

    @Nullable
    /* synthetic */ Integer removeSubscribe(@NotNull String r1, @NotNull String r2);

    /* synthetic */ int sendMediaExtraInfo(@NotNull ByteBuffer r1, int r2);

    @Nullable
    /* synthetic */ Integer sendUserAppMsgData(@NotNull byte[] r1);

    @Nullable
    /* synthetic */ Integer setATHRtcVideoTransConfig(@NotNull tv.athena.live.basesdk.config.a r1);

    @Nullable
    /* synthetic */ Integer setArea(int r1);

    @Nullable
    /* synthetic */ Integer setAudioConfig(int r1, int r2, int r3);

    /* synthetic */ void setAudioSourceType(int r1);

    @Nullable
    /* synthetic */ Integer setAudioVolumeIndication(int r1, int r2, int r3, int r4);

    @Nullable
    /* synthetic */ Integer setCompressorParam(@NotNull ThunderRtcConstant.CompressorParam r1);

    void setCustomVideoCamera(@Nullable tv.athena.live.vsprotocol.a r1);

    /* synthetic */ int setCustomVideoSource(@NotNull ThunderCustomVideoSource r1);

    @Nullable
    /* synthetic */ Integer setEnableCompressor(boolean r1);

    @Nullable
    /* synthetic */ Integer setEnableEqualizer(boolean r1);

    /* synthetic */ int setEnableInEarMonitor(boolean r1);

    @Nullable
    /* synthetic */ Integer setEnableLimiter(boolean r1);

    @Nullable
    /* synthetic */ Integer setEnableReverb(boolean r1);

    @Nullable
    /* synthetic */ Integer setEqGains(@NotNull int[] r1);

    @Nullable
    /* synthetic */ Integer setEqGainsParam(@NotNull float[] r1);

    /* synthetic */ void setExternalAudioProcessor(long r1);

    @Nullable
    /* synthetic */ Integer setLimiterParam(@NotNull ThunderRtcConstant.LimterParam r1);

    @Nullable
    /* synthetic */ Integer setLiveTranscodingTask(@NotNull String r1, @NotNull LiveTranscoding r2);

    @Nullable
    /* synthetic */ Integer setLocalCanvasScaleMode(int r1);

    @Nullable
    /* synthetic */ Integer setLocalVideoCanvas(@NotNull ThunderVideoCanvas r1);

    @Nullable
    /* synthetic */ Integer setLocalVideoMirrorMode(int r1);

    /* synthetic */ int setMediaExtraInfoCallback(@NotNull IThunderMediaExtraInfoCallback r1);

    @Nullable
    /* synthetic */ Integer setMediaMode(int r1);

    @Nullable
    /* synthetic */ Integer setMicVolume(int r1);

    /* synthetic */ void setMultiVideoViewLayout(@NotNull ThunderMultiVideoViewParam r1);

    @Nullable
    /* synthetic */ Integer setParameters(@NotNull String r1);

    void setPreviewZOrderOnTop(boolean r1);

    /* synthetic */ int setRecordBackgroundSoundVolume(int r1);

    /* synthetic */ void setRemoteAudioStreamsVolume(@NotNull String r1, int r2);

    @Nullable
    /* synthetic */ Integer setRemoteCanvasScaleMode(@NotNull String r1, int r2);

    /* synthetic */ void setRemotePlayType(int r1);

    @Nullable
    /* synthetic */ Integer setRemoteVideoCanvas(@NotNull ThunderVideoCanvas r1);

    @Nullable
    /* synthetic */ Integer setReverbExParameter(@NotNull ThunderRtcConstant.ReverbExParameter r1);

    @Deprecated
    @Nullable
    /* synthetic */ Integer setRoomConfig(int r1, int r2);

    /* synthetic */ void setRoomMode(int r1);

    @Nullable
    /* synthetic */ Integer setRtcDefaultTransIdInAuto(int r1);

    /* synthetic */ void setSceneId(long r1);

    /* synthetic */ void setSoundEffect(int r1);

    @Nullable
    /* synthetic */ Integer setSubscribeVideoTransId(@NotNull String r1, int r2);

    @Nullable
    /* synthetic */ Integer setUse64bitUid(boolean r1);

    /* synthetic */ int setVideoCaptureOrientation(int r1);

    @Nullable
    /* synthetic */ Integer setVideoEncoderConfig(@NotNull ThunderVideoEncoderConfiguration r1);

    @Nullable
    /* synthetic */ Integer setVoiceChanger(int r1);

    /* synthetic */ boolean startAudioSaver(@NotNull String r1, int r2, int r3);

    void startLive(@NotNull String r1, @NotNull String r2, @Nullable String r3, int r4, @Nullable IDataCallback<Integer> r5, @Nullable Integer r6);

    void startLive(@NotNull StartLiveParams r1);

    @Deprecated
    void startPreview(@Nullable ViewGroup r1, int r2, @NotNull AthCatonPromptInfo r3);

    void startPreview(@Nullable ViewGroup r1, @NotNull StartPreviewParams r2, @NotNull AthCatonPromptInfo r3);

    int startRecordBackgroundSound();

    @Nullable
    /* synthetic */ Integer startVideoPreview();

    @Nullable
    /* synthetic */ Integer stopAllRemoteAudioStreams(boolean r1);

    @Nullable
    /* synthetic */ Integer stopAllRemoteVideoStreams(boolean r1);

    /* synthetic */ boolean stopAudioSaver();

    void stopLive();

    void stopLive(@Nullable String r1, @Nullable IDataCallback<LpfMedia.EndLiveResp> r2);

    void stopLive(@Nullable IDataCallback<LpfMedia.EndLiveResp> r1);

    @Nullable
    /* synthetic */ Integer stopLocalAudioStream(boolean r1);

    @Nullable
    /* synthetic */ Integer stopLocalVideoStream(boolean r1);

    void stopPreview();

    /* synthetic */ int stopRecordBackgroundSound();

    @Nullable
    /* synthetic */ Integer stopRemoteAudioStream(@NotNull String r1, boolean r2);

    @Nullable
    /* synthetic */ Integer stopRemoteVideoStream(@NotNull String r1, boolean r2);

    @Nullable
    /* synthetic */ Integer stopVideoPreview();

    @Deprecated
    void switchCamera();

    @Nullable
    /* synthetic */ Integer switchFrontCamera(boolean r1);

    void switchLocalVideoContainer(@Nullable ViewGroup r1);

    void takeMic(boolean r1);

    void unRegisterAbsThunderEventListener(@NotNull a r1);

    void unRegisterAllAbsThunderEventListener();

    @Nullable
    /* synthetic */ Integer updateToken(@NotNull byte[] r1);

    void uploadCoverUrl(@NotNull String r1, @Nullable IDataCallback<String> r2);
}
