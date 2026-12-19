package tv.athena.live.basesdk.thunderblotwrapper;

import com.thunder.livesdk.ThunderEventHandler;
import com.thunder.livesdk.ThunderNotification;
import com.thunder.livesdk.ThunderRtcVideoTransParam;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
public abstract class a extends ThunderEventHandler {
    public a() {
    }

    public void e() {
    }

    public void f() {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioCapture3AData(byte[] r1, int r2, int r3, int r4, boolean r5) {
        super.onAudioCapture3AData(r1, r2, r3, r4, r5);
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioCapturePcmData(byte[] r1, int r2, int r3, int r4) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioCaptureStatus(int r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioPlayData(byte[] r1, long r2, long r4, String r6, long r7) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioPlaySpectrumData(byte[] r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioQuality(String r1, int r2, short r3, short r4) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioRenderPcmData(byte[] r1, int r2, long r3, int r5, int r6) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioRouteChanged(int r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onBizAuthResult(boolean r1, int r2) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onCaptureVolumeIndication(int r1, int r2, int r3) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onConnectionInterrupted() {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onConnectionLost() {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onConnectionStatus(int r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onError(int r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onFirstLocalAudioFrameSent(int r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onFirstLocalVideoFrameSent(int r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onJoinRoomSuccess(String r1, String r2, int r3) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onLeaveRoom(ThunderEventHandler.RoomStats r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onLocalAudioStats(ThunderEventHandler.LocalAudioStats r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onLocalVideoStats(ThunderEventHandler.LocalVideoStats r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onNetworkQuality(String r1, int r2, int r3) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onNetworkTypeChanged(int r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onPlayVolumeIndication(ThunderEventHandler.AudioVolumeInfo[] r1, int r2) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onPublishStreamToCDNStatus(String r1, int r2) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRecvUserAppMsgData(byte[] r1, String r2) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRemoteAudioStatsOfUid(String r1, ThunderEventHandler.RemoteAudioStats r2) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRemoteAudioStopped(String r1, boolean r2) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRemoteVideoPlay(String r1, int r2, int r3, int r4) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRemoteVideoStatsOfUid(String r1, ThunderEventHandler.RemoteVideoStats r2) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRemoteVideoStopped(String r1, boolean r2) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRemoteVideoTransId(String r1, String r2, ArrayList<ThunderRtcVideoTransParam> r3) {
        super.onRemoteVideoTransId(r1, r2, r3);
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRoomStats(ThunderNotification.RoomStats r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onSdkAuthResult(int r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onSendAppMsgDataFailedStatus(int r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onTokenRequested() {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onTokenWillExpire(byte[] r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onUserBanned(boolean r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onUserJoined(String r1, int r2) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onUserOffline(String r1, int r2) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onVideoCaptureStatus(int r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onVideoSizeChanged(String r1, int r2, int r3, int r4) {
    }
}
