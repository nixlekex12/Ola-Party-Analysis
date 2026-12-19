package com.thunder.livesdk;

import com.yy.mediaframework.model.Rect;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ThunderEventHandler {

    public static class AudioVolumeInfo {
        public int originalVolume;
        public int pts;
        public String uid;
        public int volume;

        public AudioVolumeInfo() {
        }
    }

    public static class DeviceStats {
        public double cpuAppUsage;
        public double cpuTotalUsage;
        public double memoryAppUsage;
        public double memoryTotalUsage;

        public DeviceStats() {
        }
    }

    public static class LocalAudioStats {
        public int enableVad;
        public int encodedBitrate;
        public int numChannels;
        public int sendBitrate;
        public int sendSampleRate;

        public LocalAudioStats() {
        }
    }

    public static class LocalAudioStatusChanged {
        public int errorReason;
        public int status;

        public LocalAudioStatusChanged() {
        }
    }

    public static class LocalVideoStats {
        public int codecType;
        public int configBitRate;
        public int configFrameRate;
        public int configHeight;
        public int configWidth;
        public int dynamicRangeType;
        public int encodedBitrate;
        public int encodedFrameCount;
        public int encodedFrameHeight;
        public int encodedFrameWidth;
        public int encodedType;
        public int encoderOutputFrameRate;
        public int qualityAdaptIndication;
        public int renderOutputFrameRate;
        public int sentBitrate;
        public int sentFrameRate;
        public int targetBitRate;
        public int targetFrameRate;

        public LocalVideoStats() {
        }
    }

    public static class MixAudioInfo {
        public String uid;
        public int volume;

        public MixAudioInfo() {
        }
    }

    public static class MixVideoInfo {
        public float alpha;
        public int cropH;
        public int cropW;
        public int cropX;
        public int cropY;
        public int height;
        public int layoutH;
        public int layoutW;
        public int layoutX;
        public int layoutY;
        public String uid;
        public int width;
        public int zOrder;

        public MixVideoInfo() {
        }
    }

    public static class RemoteAudioStats {
        public int frameLossRate;
        public int frozenRate;
        public int jitterBufferDelay;
        public int networkTransportDelay;
        public int numChannels;
        public int quality;
        public int receivedBitrate;
        public int receivedSampleRate;
        public int totalDelay;
        public int totalFrozenTime;

        public RemoteAudioStats() {
        }
    }

    public static class RemoteVideoStats {
        public int codecType;
        public int decodedType;
        public int decoderOutputFrameRate;
        public int delay;
        public int dynamicRangeType;
        public int frozenRate;
        public int height;
        public int packetLossRate;
        public int receivedBitrate;
        public int rendererOutputFrameRate;
        public int rxStreamType;
        public int totalFrozenTime;
        public int width;

        public RemoteVideoStats() {
        }
    }

    public static class RoomStats {
        public int temp;

        public RoomStats() {
        }
    }

    public ThunderEventHandler() {
    }

    public void onAudioCapture3AData(byte[] r1, int r2, int r3, int r4, boolean r5) {
    }

    public void onAudioCapturePcmData(byte[] r1, int r2, int r3, int r4) {
    }

    public void onAudioCaptureStatus(int r1) {
    }

    public void onAudioInputDeviceTestVolume(int r1) {
    }

    public void onAudioOutputDeviceTestVolume(int r1) {
    }

    public void onAudioPlayData(byte[] r1, long r2, long r4, String r6, long r7) {
    }

    public void onAudioPlaySpectrumData(byte[] r1) {
    }

    public void onAudioQuality(String r1, int r2, short r3, short r4) {
    }

    public void onAudioRecordState(int r1, int r2) {
    }

    public void onAudioRenderPcmData(byte[] r1, int r2, long r3, int r5, int r6) {
    }

    public void onAudioRouteChanged(int r1) {
    }

    public void onBizAuthResult(boolean r1, int r2) {
    }

    public void onBizAuthStreamResult(boolean r1, int r2, int r3) {
    }

    public void onCameraExposureAreaChanged(Rect r1) {
    }

    public void onCameraFocusAreaChanged(Rect r1) {
    }

    public void onCaptureVolumeIndication(int r1, int r2, int r3) {
    }

    public void onConnectionInterrupted() {
    }

    public void onConnectionLost() {
    }

    public void onConnectionStatus(int r1) {
    }

    public void onDeviceStats(DeviceStats r1) {
    }

    public void onEchoDetectResult(boolean r1) {
    }

    public void onError(int r1) {
    }

    public void onFirstLocalAudioFrameSent(int r1) {
    }

    public void onFirstLocalVideoFrameSent(int r1) {
    }

    public void onHowlingDetectResult(boolean r1) {
    }

    public void onJoinRoomStatus(String r1, String r2, int r3, int r4) {
    }

    public void onJoinRoomSuccess(String r1, String r2, int r3) {
    }

    public void onLeaveRoom(RoomStats r1) {
    }

    public void onLocalAudioPublishStatus(int r1) {
    }

    public void onLocalAudioStats(LocalAudioStats r1) {
    }

    public void onLocalAudioStatusChanged(int r1, int r2) {
    }

    public void onLocalSpeakingState(int r1) {
    }

    public void onLocalVideoPublishStatus(int r1) {
    }

    public void onLocalVideoStats(LocalVideoStats r1) {
    }

    public void onLocalVideoStatusChanged(int r1, int r2) {
    }

    public void onNetworkQuality(String r1, int r2, int r3) {
    }

    public void onNetworkTypeChanged(int r1) {
    }

    public void onParamsCallback(int r1, String r2) {
    }

    public void onPlayVolumeIndication(AudioVolumeInfo[] r1, int r2) {
    }

    public void onPublishStreamToCDNStatus(String r1, int r2) {
    }

    public void onRecvUserAppMsgData(byte[] r1, String r2) {
    }

    public void onRemoteAudioArrived(String r1, String r2, boolean r3) {
    }

    public void onRemoteAudioPlay(String r1, int r2) {
    }

    public void onRemoteAudioStateChangedOfUid(String r1, int r2, int r3, int r4) {
    }

    public void onRemoteAudioStatsOfUid(String r1, RemoteAudioStats r2) {
    }

    public void onRemoteAudioStopped(String r1, boolean r2) {
    }

    public void onRemoteVideoArrived(String r1, String r2, boolean r3) {
    }

    public void onRemoteVideoPlay(String r1, int r2, int r3, int r4) {
    }

    public void onRemoteVideoStateChangedOfUid(String r1, int r2, int r3, int r4) {
    }

    public void onRemoteVideoStatsOfUid(String r1, RemoteVideoStats r2) {
    }

    public void onRemoteVideoStopped(String r1, boolean r2) {
    }

    public void onRemoteVideoTransId(String r1, String r2, ArrayList<ThunderRtcVideoTransParam> r3) {
    }

    public void onRoomStats(ThunderNotification.RoomStats r1) {
    }

    public void onSdkAuthResult(int r1) {
    }

    public void onSendAppMsgDataFailedStatus(int r1) {
    }

    public void onSetSubscribeVideoTransIdResult(String r1, int r2, int r3) {
    }

    public void onSwitchVideoTransIdResult(String r1, ThunderRtcConstant.ThunderSwitchVideoTransIdResult r2) {
    }

    public void onTokenRequested() {
    }

    public void onTokenWillExpire(byte[] r1) {
    }

    public void onUserBanned(boolean r1) {
    }

    public void onUserJoined(String r1, int r2) {
    }

    public void onUserOffline(String r1, int r2) {
    }

    public void onUserRoleChanged(int r1, int r2) {
    }

    public void onVideoCaptureStatus(int r1) {
    }

    public void onVideoSizeChanged(String r1, int r2, int r3, int r4) {
    }
}
