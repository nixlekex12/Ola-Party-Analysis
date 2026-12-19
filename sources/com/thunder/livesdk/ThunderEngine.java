package com.thunder.livesdk;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.inmobi.commons.core.configs.CrashConfig;
import com.thunder.livesdk.audio.IAudioEncodedFrameObserver;
import com.thunder.livesdk.audio.IAudioFrameObserver;
import com.thunder.livesdk.helper.ThunderNative;
import com.thunder.livesdk.log.ThunderLog;
import com.thunder.livesdk.video.IVideoCaptureFrameObserver;
import com.thunder.livesdk.video.IVideoCaptureObserver;
import com.thunder.livesdk.video.IVideoDecodeObserver;
import com.thunder.livesdk.video.g;
import com.yy.mediaframework.VideoLibAPI;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import com.yy.mediaframework.model.Rect;
import com.yy.videoplayer.decoder.YYVideoLibMgr;
import com.yy.videoplayer.utils.n;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderEngine {
    private static com.thunder.livesdk.system.d mForeBackgroundListener = null;
    private static NotificationHandler mHandler = null;
    private static com.thunder.livesdk.helper.f mHttpsRequestHandler = null;
    private static boolean mIsInited = false;
    private static boolean mIsLoadVideo = true;
    private static com.thunder.livesdk.system.e mNetStateService;
    private static ThunderNative.NotificationDispatcher mNotificationDispatcher;
    private static ThunderPublisher mPublisher;
    private static ThunderAudioKaraokeEventHandler mRtcAudioKaraokeEventHandler;
    private static ThunderEventHandler mRtcEventHandler;
    private static IThunderMediaExtraInfoCallback mThunderMediaExtraInfoCallback;
    private static int s_audioPlaySpectrumCount;
    private static int s_captureVolumeNotifyCount;
    private static int s_playDataNotifyCount;
    private static int s_playVolumeNotifyCount;
    private static int s_privateCallbackNotificationCount;
    private static int s_remoteAudioStatsNotificationCount;
    private static int s_remoteVideoStatsNotificationCount;
    private static int s_sendMediaExtraInfoCount;
    private Set<ThunderAudioFilePlayer> mAudioFilePlayerSet;
    private Set<ThunderAudioPcmPlayer> mAudioPcmPlayerSet;
    private Map<String, Long> mAudioUidPositionUpdateTime;
    private a mExternalVideoSource;

    private static class NotificationHandler extends Handler {
        private final WeakReference<ThunderEngine> mThunderEngine;

        public NotificationHandler(ThunderEngine r2) {
            this.mThunderEngine = new WeakReference(r2);
        }

        public NotificationHandler(ThunderEngine r1, Looper r2) {
            super(r2);
            this.mThunderEngine = new WeakReference(r1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r26) {
            if (this.mThunderEngine.get() != null) goto L5;
            return;
        L5:
            if (ThunderEngine.access$000() != null) goto L231;
            return;
        L231:
        L228:
            e = move-exception;
            StringWriter r6 = new StringWriter();
            e.printStackTrace(new PrintWriter(r6));
            ThunderLog.error("yrtc", String.format("handleMessage err=%s", new Object[]{r6.toString()}));
            return;
        L10:
            switch(r26.what) {
                case 0: goto L226;
                case 1: goto L225;
                case 2: goto L224;
                case 3: goto L223;
                case 4: goto L222;
                case 5: goto L221;
                case 6: goto L220;
                case 7: goto L219;
                case 8: goto L218;
                case 9: goto L217;
                case 10: goto L213;
                case 11: goto L203;
                case 12: goto L199;
                case 13: goto L195;
                case 14: goto L194;
                case 15: goto L193;
                case 16: goto L192;
                case 17: goto L191;
                case 18: goto L187;
                case 19: goto L178;
                case 20: goto L169;
                case 21: goto L168;
                case 22: goto L167;
                case 23: goto L166;
                case 24: goto L165;
                case 25: goto L164;
                case 26: goto L163;
                case 27: goto L162;
                case 28: goto L161;
                case 29: goto L160;
                case 30: goto L157;
                case 31: goto L153;
                case 32: goto L150;
                case 33: goto L147;
                case 34: goto L144;
                case 35: goto L142;
                case 36: goto L141;
                case 37: goto L138;
                case 38: goto L131;
                case 39: goto L125;
                case 40: goto L118;
                case 41: goto L114;
                case 42: goto L110;
                case 43: goto L106;
                case 44: goto L100;
                case 45: goto L97;
                case 46: goto L91;
                case 47: goto L88;
                case 48: goto L85;
                case 49: goto L82;
                case 50: goto L79;
                case 51: goto L76;
                case 52: goto L73;
                case 53: goto L70;
                case 54: goto L62;
                case 55: goto L59;
                case 56: goto L56;
                case 57: goto L53;
                case 58: goto L44;
                case 59: goto L41;
                case 60: goto L38;
                case 61: goto L32;
                case 62: goto L26;
                case 63: goto L25;
                case 64: goto L22;
                case 65: goto L19;
                case 66: goto L16;
                case 67: goto L13;
                case 68: goto L12;
                default: goto L348;
            };
        L12:
            ThunderNotification.ThunderJoinRoomStatus r1 = (ThunderNotification.ThunderJoinRoomStatus) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onJoinRoomStatus(r1.getmRoomName(), r1.getmUid(), r1.getmStatus(), r1.getmElapsedTime());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.ThunderJoinRoomStatus room %s, uid %s, status %d, elapsedTime %d", new Object[]{r1.getmRoomName(), r1.getmUid(), Integer.valueOf(r1.getmStatus()), Integer.valueOf(r1.getmElapsedTime())});     // Catch: Exception -> L228
            return;
        L13:
            ThunderNotification.ThunderKaraokeRecordPitch r2 = (ThunderNotification.ThunderKaraokeRecordPitch) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$1000() == null) goto L239;
            ThunderEngine.access$1000().onKaraokeRecordPitch(r2.getVal(), r2.getCurrentTimeMs());     // Catch: Exception -> L228
            return;
        L239:
            return;
        L16:
            ThunderNotification.ThunderKaraokeScoreOfLastLine r3 = (ThunderNotification.ThunderKaraokeScoreOfLastLine) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$1000() == null) goto L241;
            ThunderEngine.access$1000().onKaraokeScoreOfLastLine(r3.getScore(), r3.getSumScore(), r3.getMaxScore(), r3.getCurrentLineId());     // Catch: Exception -> L228
            return;
        L241:
            return;
        L19:
            ThunderNotification.ThunderKaraokePlayAndRecordVolume r4 = (ThunderNotification.ThunderKaraokePlayAndRecordVolume) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$1000() == null) goto L243;
            ThunderEngine.access$1000().onKaraokePlayAndRecordVolume(r4.getPlayVolume(), r4.getRecordVolume(), r4.getCurrentTimeMs());     // Catch: Exception -> L228
            return;
        L243:
            return;
        L22:
            ThunderNotification.ThunderKaraokePlayStatus r5 = (ThunderNotification.ThunderKaraokePlayStatus) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$1000() == null) goto L245;
            ThunderEngine.access$1000().onKaraokePlayStatus(r5.getStatus(), r5.getErrorCode());     // Catch: Exception -> L228
            return;
        L245:
            return;
        L25:
            ThunderNotification.ThunderAudioCapture3AData r7 = (ThunderNotification.ThunderAudioCapture3AData) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onAudioCapture3AData(r7.getData(), r7.getLen(), r7.getSampleRate(), r7.getChannel(), r7.getVad());     // Catch: Exception -> L228
            return;
        L26:
            ThunderNotification.LocalVideoPublishStatus r8 = (ThunderNotification.LocalVideoPublishStatus) r26.obj;     // Catch: Exception -> L228
            if (ThunderLog.isInfoValid() == false) goto L30;
            ThunderLog.info("yrtc", "ThunderNotification.LocalVideoPublishStatus status=%d", new Object[]{Integer.valueOf(r8.getLocalVideoPublishStatus())});     // Catch: Exception -> L228
        L30:
            if (ThunderEngine.access$000() == null) goto L248;
            ThunderEngine.access$000().onLocalVideoPublishStatus(r8.getLocalVideoPublishStatus());     // Catch: Exception -> L228
            return;
        L248:
            return;
        L32:
            ThunderNotification.LocalAudioPublishStatus r9 = (ThunderNotification.LocalAudioPublishStatus) r26.obj;     // Catch: Exception -> L228
            if (ThunderLog.isInfoValid() == false) goto L36;
            ThunderLog.info("yrtc", "ThunderNotification.LocalAudioPublishStatus status=%d", new Object[]{Integer.valueOf(r9.getLocalAudioPublishStatus())});     // Catch: Exception -> L228
        L36:
            if (ThunderEngine.access$000() == null) goto L250;
            ThunderEngine.access$000().onLocalAudioPublishStatus(r9.getLocalAudioPublishStatus());     // Catch: Exception -> L228
            return;
        L250:
            return;
        L38:
            ThunderNotification.ThunderSwitchVideoTransIdResult r10 = (ThunderNotification.ThunderSwitchVideoTransIdResult) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L252;
            ThunderLog.release("yrtc", "ThunderNotification.ThunderSwitchVideoTransIdResult uid=%s dstTransId=%d currTransId=%d status=%d", new Object[]{r10.getUid(), Integer.valueOf(r10.getDstTransId()), Integer.valueOf(r10.getCurrTransId()), Integer.valueOf(r10.getStatus())});     // Catch: Exception -> L228
            ThunderRtcConstant.ThunderSwitchVideoTransIdResult r11 = new ThunderRtcConstant.ThunderSwitchVideoTransIdResult();     // Catch: Exception -> L228
            r11.dstTransId = r10.getDstTransId();     // Catch: Exception -> L228
            r11.currentTransId = r10.getCurrTransId();     // Catch: Exception -> L228
            r11.status = r10.getStatus();     // Catch: Exception -> L228
            ThunderEngine.access$000().onSwitchVideoTransIdResult(r10.getUid(), r11);     // Catch: Exception -> L228
            return;
        L252:
            return;
        L41:
            ThunderNotification.ThunderSetSubscribeVideoTransIdResult r12 = (ThunderNotification.ThunderSetSubscribeVideoTransIdResult) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L254;
            ThunderLog.release("yrtc", "ThunderNotification.ThunderSetSubscribeVideoTransIdResult uid=%s bizTransId=%d realTransId=%d", new Object[]{r12.getUid(), Integer.valueOf(r12.getBizTransId()), Integer.valueOf(r12.getRealTransId())});     // Catch: Exception -> L228
            ThunderEngine.access$000().onSetSubscribeVideoTransIdResult(r12.getUid(), r12.getBizTransId(), r12.getRealTransId());     // Catch: Exception -> L228
            return;
        L254:
            return;
        L44:
            ThunderNotification.ThunderRemoteVideoTransId r13 = (ThunderNotification.ThunderRemoteVideoTransId) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L256;
            String r14 = r13.getRoomId();     // Catch: Exception -> L228
            String r15 = r13.getUid();     // Catch: Exception -> L228
            ArrayList<ThunderRtcVideoTransParam> r16 = r13.getParams();     // Catch: Exception -> L228
            Iterator<ThunderRtcVideoTransParam> r17 = r16.iterator();     // Catch: Exception -> L228
        L48:
            if (r17.hasNext() == false) goto L52;
            ThunderRtcVideoTransParam r18 = r17.next();     // Catch: Exception -> L228
            if (r18 == null) goto L48;
            ThunderLog.release("yrtc", "ThunderNotification.ThunderVideoTransParam roomId=%s uid=%s size=%d param=%s", new Object[]{r14, r15, Integer.valueOf(r16.size()), r18.toString()});     // Catch: Exception -> L228
            goto L48
        L52:
            ThunderLog.release("yrtc", "ThunderNotification.ThunderVideoTransParam roomId=%s uid=%s size=%d", new Object[]{r14, r15, Integer.valueOf(r16.size())});     // Catch: Exception -> L228
            ThunderEngine.access$000().onRemoteVideoTransId(r14, r15, r16);     // Catch: Exception -> L228
            return;
        L256:
            return;
        L53:
            ThunderNotification.ThunderLocalSpeakingState r19 = (ThunderNotification.ThunderLocalSpeakingState) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L258;
            ThunderEngine.access$000().onLocalSpeakingState(r19.getState());     // Catch: Exception -> L228
            return;
        L258:
            return;
        L56:
            ThunderNotification.ThunderUserRoleChanged r20 = (ThunderNotification.ThunderUserRoleChanged) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L260;
            int r21 = r20.getOldRole();     // Catch: Exception -> L228
            int r22 = r20.getNewRole();     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.ThunderUserRoleChanged oldRole=%d newRole=%d", new Object[]{Integer.valueOf(r21), Integer.valueOf(r22)});     // Catch: Exception -> L228
            ThunderEngine.access$000().onUserRoleChanged(r21, r22);     // Catch: Exception -> L228
            return;
        L260:
            return;
        L59:
            ThunderNotification.ThunderAudioRecordState r23 = (ThunderNotification.ThunderAudioRecordState) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L262;
            ThunderEngine.access$000().onAudioRecordState(r23.getErrorCode(), r23.getDuration());     // Catch: Exception -> L228
            return;
        L262:
            return;
        L62:
            ThunderNotification.ThunderPrivateCallBack r24 = (ThunderNotification.ThunderPrivateCallBack) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() != null) goto L65;
            return;
        L65:
            if ((ThunderEngine.access$908() % 10) == 0) goto L67;
        L69:
            ThunderEngine.access$000().onParamsCallback(r24.getmKey(), r24.getmJsonStr());     // Catch: Exception -> L228
            return;
        L67:
            if (ThunderLog.isInfoValid() == false) goto L69;
            ThunderLog.info("yrtc", "ThunderNotification.PrivateCallBack key:%d jsonStr:%s", new Object[]{Integer.valueOf(r24.getmKey()), r24.getmJsonStr()});     // Catch: Exception -> L228
            goto L69
        L70:
            ThunderNotification.ThunderVideoCaptureExposureChanged r25 = (ThunderNotification.ThunderVideoCaptureExposureChanged) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L266;
            ThunderLog.release("yrtc", "ThunderNotification.ThunderVideoCaptureExposureChanged posX = %d, poxY = %d, w = %d, h = %d", new Object[]{Integer.valueOf(r25.getPosX()), Integer.valueOf(r25.getPosY()), Integer.valueOf(r25.getWidth()), Integer.valueOf(r25.getHeight())});     // Catch: Exception -> L228
            ThunderEngine.access$000().onCameraExposureAreaChanged(new Rect(r25.getPosX(), r25.getPosY(), r25.getPosX() + r25.getWidth(), r25.getPosY() - r25.getHeight()));     // Catch: Exception -> L228
            return;
        L266:
            return;
        L73:
            ThunderNotification.ThunderVideoCaptureFocusChanged r27 = (ThunderNotification.ThunderVideoCaptureFocusChanged) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L268;
            ThunderLog.release("yrtc", "ThunderNotification.ThunderVideoCaptureFocusChanged posX = %d, poxY = %d, w = %d, h = %d", new Object[]{Integer.valueOf(r27.getPosX()), Integer.valueOf(r27.getPosY()), Integer.valueOf(r27.getWidth()), Integer.valueOf(r27.getHeight())});     // Catch: Exception -> L228
            ThunderEngine.access$000().onCameraFocusAreaChanged(new Rect(r27.getPosX(), r27.getPosY(), r27.getPosX() + r27.getWidth(), r27.getPosY() - r27.getHeight()));     // Catch: Exception -> L228
            return;
        L268:
            return;
        L76:
            ThunderNotification.ThunderAudioOutputDeviceTestVolume r28 = (ThunderNotification.ThunderAudioOutputDeviceTestVolume) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L270;
            ThunderEngine.access$000().onAudioOutputDeviceTestVolume(r28.getVolume());     // Catch: Exception -> L228
            return;
        L270:
            return;
        L79:
            ThunderNotification.ThunderAudioInputDeviceTestVolume r29 = (ThunderNotification.ThunderAudioInputDeviceTestVolume) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L272;
            ThunderEngine.access$000().onAudioInputDeviceTestVolume(r29.getVolume());     // Catch: Exception -> L228
            return;
        L272:
            return;
        L82:
            ThunderNotification.ThunderEchoDetectResult r30 = (ThunderNotification.ThunderEchoDetectResult) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L274;
            ThunderLog.release("yrtc", "ThunderNotification.ThunderEchoDetectResult value = %b", new Object[]{Boolean.valueOf(r30.getValue())});     // Catch: Exception -> L228
            ThunderEngine.access$000().onEchoDetectResult(r30.getValue());     // Catch: Exception -> L228
            return;
        L274:
            return;
        L85:
            ThunderNotification.ThunderHowlingDetectResult r31 = (ThunderNotification.ThunderHowlingDetectResult) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L276;
            ThunderLog.release("yrtc", "ThunderNotification.ThunderHowlingDetectResult value = %b", new Object[]{Boolean.valueOf(r31.getValue())});     // Catch: Exception -> L228
            ThunderEngine.access$000().onHowlingDetectResult(r31.getValue());     // Catch: Exception -> L228
            return;
        L276:
            return;
        L88:
            ThunderNotification.ThunderAudioRouteChanged r32 = (ThunderNotification.ThunderAudioRouteChanged) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L278;
            ThunderLog.release("yrtc", "ThunderNotification.ThunderAudioRouteChanged Routing = %d", new Object[]{Integer.valueOf(r32.getRouting())});     // Catch: Exception -> L228
            ThunderEngine.access$000().onAudioRouteChanged(r32.getRouting());     // Catch: Exception -> L228
            return;
        L278:
            return;
        L91:
            ThunderNotification.LocalVideoStatusChanged r33 = (ThunderNotification.LocalVideoStatusChanged) r26.obj;     // Catch: Exception -> L228
            if (ThunderLog.isInfoValid() == false) goto L95;
            ThunderLog.info("yrtc", "ThunderNotification.LocalVideoStatusChanged status=%d errorReason=%d", new Object[]{Integer.valueOf(r33.getLocalVideoStreamStatus()), Integer.valueOf(r33.getLocalVideoStreamError())});     // Catch: Exception -> L228
        L95:
            if (ThunderEngine.access$000() == null) goto L280;
            ThunderEngine.access$000().onLocalVideoStatusChanged(r33.getLocalVideoStreamStatus(), r33.getLocalVideoStreamError());     // Catch: Exception -> L228
            return;
        L280:
            return;
        L97:
            ThunderNotification.ThunderDeviceStats r34 = (ThunderNotification.ThunderDeviceStats) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L282;
            ThunderEventHandler.DeviceStats r35 = new ThunderEventHandler.DeviceStats();     // Catch: Exception -> L228
            r35.cpuTotalUsage = r34.getCpuTotalUsage();     // Catch: Exception -> L228
            r35.cpuAppUsage = r34.getCpuAppUsage();     // Catch: Exception -> L228
            r35.memoryAppUsage = r34.getMemoryAppUsage();     // Catch: Exception -> L228
            r35.memoryTotalUsage = r34.getMemoryTotalUsage();     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.ThunderDeviceStats cpuTotalUsage=%f cpuAppUsage=%f memoryAppUsage=%f memoryTotalUsage=%f", new Object[]{Double.valueOf(r35.cpuTotalUsage), Double.valueOf(r35.cpuAppUsage), Double.valueOf(r35.memoryAppUsage), Double.valueOf(r35.memoryTotalUsage)});     // Catch: Exception -> L228
            ThunderEngine.access$000().onDeviceStats(r35);     // Catch: Exception -> L228
            return;
        L282:
            return;
        L100:
            ThunderNotification.LocalAudioStatusChanged r36 = (ThunderNotification.LocalAudioStatusChanged) r26.obj;     // Catch: Exception -> L228
            if (ThunderLog.isInfoValid() == false) goto L104;
            ThunderLog.info("yrtc", "ThunderNotification.LocalAudioStatusChanged status=%d errorReason=%d", new Object[]{Integer.valueOf(r36.getLocalAudioStreamStatus()), Integer.valueOf(r36.getLocalAudioStreamErrorReason())});     // Catch: Exception -> L228
        L104:
            if (ThunderEngine.access$000() == null) goto L284;
            ThunderEventHandler.LocalAudioStatusChanged r37 = new ThunderEventHandler.LocalAudioStatusChanged();     // Catch: Exception -> L228
            r37.status = r36.getLocalAudioStreamStatus();     // Catch: Exception -> L228
            r37.errorReason = r36.getLocalAudioStreamErrorReason();     // Catch: Exception -> L228
            ThunderEngine.access$000().onLocalAudioStatusChanged(r37.status, r37.errorReason);     // Catch: Exception -> L228
            return;
        L284:
            return;
        L106:
            ThunderNotification.ThunderRemoteVideoStateChanged r38 = (ThunderNotification.ThunderRemoteVideoStateChanged) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L286;
            if (r38 == null) goto L287;
            ThunderEngine.access$000().onRemoteVideoStateChangedOfUid(r38.getUid(), r38.getState(), r38.getReason(), r38.getElapsedTime());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_RemoteVideoStateChanged uid %s, state %d, reason %d, elapsedTime %d", new Object[]{r38.getUid(), Integer.valueOf(r38.getState()), Integer.valueOf(r38.getReason()), Integer.valueOf(r38.getElapsedTime())});     // Catch: Exception -> L228
            return;
        L287:
            return;
        L286:
            return;
        L110:
            ThunderNotification.ThunderRemoteAudioPlay r39 = (ThunderNotification.ThunderRemoteAudioPlay) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L289;
            if (r39 == null) goto L290;
            ThunderEngine.access$000().onRemoteAudioPlay(r39.getUid(), r39.getElapsedTime());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_RemoteAudioStateChanged uid %s, elapsedTime %d", new Object[]{r39.getUid(), Integer.valueOf(r39.getElapsedTime())});     // Catch: Exception -> L228
            return;
        L290:
            return;
        L289:
            return;
        L114:
            ThunderNotification.ThunderRemoteAudioStateChanged r40 = (ThunderNotification.ThunderRemoteAudioStateChanged) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L292;
            if (r40 == null) goto L293;
            ThunderEngine.access$000().onRemoteAudioStateChangedOfUid(r40.getUid(), r40.getState(), r40.getReason(), r40.getElapsedTime());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_RemoteAudioStateChanged uid %s, state %d, reason %d, elapsedTime %d", new Object[]{r40.getUid(), Integer.valueOf(r40.getState()), Integer.valueOf(r40.getReason()), Integer.valueOf(r40.getElapsedTime())});     // Catch: Exception -> L228
            return;
        L293:
            return;
        L292:
            return;
        L118:
            ThunderNotification.RemoteAudioStats r41 = (ThunderNotification.RemoteAudioStats) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L295;
            ThunderEventHandler.RemoteAudioStats r42 = new ThunderEventHandler.RemoteAudioStats();     // Catch: Exception -> L228
            r42.quality = r41.getQuality();     // Catch: Exception -> L228
            r42.networkTransportDelay = r41.getNetworkTransportDelay();     // Catch: Exception -> L228
            r42.jitterBufferDelay = r41.getJitterBufferDelay();     // Catch: Exception -> L228
            r42.totalDelay = r41.getTotalDelay();     // Catch: Exception -> L228
            r42.frameLossRate = r41.getFrameLossRate();     // Catch: Exception -> L228
            r42.numChannels = r41.getNumChannels();     // Catch: Exception -> L228
            r42.receivedSampleRate = r41.getReceivedSampleRate();     // Catch: Exception -> L228
            r42.receivedBitrate = r41.getReceivedBitrate();     // Catch: Exception -> L228
            r42.totalFrozenTime = r41.getFrozenTime();     // Catch: Exception -> L228
            r42.frozenRate = r41.getFrozenRate();     // Catch: Exception -> L228
            ThunderEngine.access$000().onRemoteAudioStatsOfUid(r41.getUid(), r42);     // Catch: Exception -> L228
            if ((ThunderEngine.access$808() % 10) == 0) goto L123;
            return;
        L123:
            if (ThunderLog.isInfoValid() == false) goto L297;
            ThunderLog.info("ycallback-Java", "kThunderAPINotification_RemoteAudioStats: uid %s quality %d networkTransportDelay %d jitterBufferDelay %d totalDelay %d frameLossRate %d numChannels %d receivedSampleRate %d receivedBitrate %d frozenTime %d frozenRate %d", new Object[]{r41.getUid(), Integer.valueOf(r41.getQuality()), Integer.valueOf(r41.getNetworkTransportDelay()), Integer.valueOf(r41.getJitterBufferDelay()), Integer.valueOf(r41.getTotalDelay()), Integer.valueOf(r41.getFrameLossRate()), Integer.valueOf(r41.getNumChannels()), Integer.valueOf(r41.getReceivedSampleRate()), Integer.valueOf(r41.getReceivedBitrate()), Integer.valueOf(r41.getFrozenTime()), Integer.valueOf(r41.getFrozenRate())});     // Catch: Exception -> L228
            return;
        L297:
            return;
        L295:
            return;
        L125:
            ThunderNotification.ThunderLocalAudioStats r43 = (ThunderNotification.ThunderLocalAudioStats) r26.obj;     // Catch: Exception -> L228
            if (ThunderLog.isInfoValid() == false) goto L129;
            ThunderLog.info("yrtc", String.format("ThunderNotification.ThunderLocalAudioStats encodedBitrate=%d channels=%d sendSampleRate=%d sendBitRate=%d enableVad=%d", new Object[]{Integer.valueOf(r43.getEncodedBitrate()), Integer.valueOf(r43.getNumChannels()), Integer.valueOf(r43.getSampleRate()), Integer.valueOf(r43.getSendBitRate()), Integer.valueOf(r43.getEnableVad())}));     // Catch: Exception -> L228
        L129:
            if (ThunderEngine.access$000() == null) goto L299;
            ThunderEventHandler.LocalAudioStats r44 = new ThunderEventHandler.LocalAudioStats();     // Catch: Exception -> L228
            r44.encodedBitrate = r43.getEncodedBitrate();     // Catch: Exception -> L228
            r44.numChannels = r43.getNumChannels();     // Catch: Exception -> L228
            r44.sendSampleRate = r43.getSampleRate();     // Catch: Exception -> L228
            r44.sendBitrate = r43.getSendBitRate();     // Catch: Exception -> L228
            r44.enableVad = r43.getEnableVad();     // Catch: Exception -> L228
            ThunderEngine.access$000().onLocalAudioStats(r44);     // Catch: Exception -> L228
            return;
        L299:
            return;
        L131:
            ThunderNotification.RemoteVideoStats r45 = (ThunderNotification.RemoteVideoStats) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L301;
            ThunderEventHandler.RemoteVideoStats r46 = new ThunderEventHandler.RemoteVideoStats();     // Catch: Exception -> L228
            r46.delay = r45.getDelay();     // Catch: Exception -> L228
            r46.width = r45.getWidth();     // Catch: Exception -> L228
            r46.height = r45.getHeight();     // Catch: Exception -> L228
            r46.receivedBitrate = r45.getReceivedBitrate();     // Catch: Exception -> L228
            r46.decoderOutputFrameRate = r45.getDecoderFrameRate();     // Catch: Exception -> L228
            r46.rendererOutputFrameRate = r45.getRenderFrameRate();     // Catch: Exception -> L228
            r46.packetLossRate = r45.getPacketLossRate();     // Catch: Exception -> L228
            r46.rxStreamType = r45.getRxStreamType();     // Catch: Exception -> L228
            r46.totalFrozenTime = r45.getFrozenTime();     // Catch: Exception -> L228
            r46.frozenRate = r45.getFrozenRate();     // Catch: Exception -> L228
            r46.codecType = r45.getCodecType();     // Catch: Exception -> L228
            r46.decodedType = r45.getDecodedType();     // Catch: Exception -> L228
            r46.dynamicRangeType = r45.getDynamicRangType();     // Catch: Exception -> L228
            ThunderEngine.access$000().onRemoteVideoStatsOfUid(r45.getUid(), r46);     // Catch: Exception -> L228
            if ((ThunderEngine.access$708() % 10) == 0) goto L136;
            return;
        L136:
            if (ThunderLog.isInfoValid() == false) goto L303;
            ThunderLog.info("ycallback-Java", "kThunderAPINotification_RemoteVideoStats: uid %s delay %d width %d height %d receivedBitrate %d decoderFrameRate %d renderFrameRate %d packetLossRate %d rxStreamType %d frozenTime %d frozenRate %dcodecType %d decodedType %d dynamicRangeType %d", new Object[]{r45.getUid(), Integer.valueOf(r45.getDelay()), Integer.valueOf(r45.getWidth()), Integer.valueOf(r45.getHeight()), Integer.valueOf(r45.getReceivedBitrate()), Integer.valueOf(r45.getDecoderFrameRate()), Integer.valueOf(r45.getRenderFrameRate()), Integer.valueOf(r45.getPacketLossRate()), Integer.valueOf(r45.getRxStreamType()), Integer.valueOf(r45.getFrozenTime()), Integer.valueOf(r45.getFrozenRate()), Integer.valueOf(r45.getCodecType()), Integer.valueOf(r45.getDecodedType()), Integer.valueOf(r45.getDynamicRangType())});     // Catch: Exception -> L228
            return;
        L303:
            return;
        L301:
            return;
        L138:
            ThunderNotification.ThunderLocalVideoStats r47 = (ThunderNotification.ThunderLocalVideoStats) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$000() == null) goto L305;
            ThunderEventHandler.LocalVideoStats r48 = new ThunderEventHandler.LocalVideoStats();     // Catch: Exception -> L228
            r48.sentBitrate = r47.getSendBitrate();     // Catch: Exception -> L228
            r48.sentFrameRate = r47.getSendFrameRate();     // Catch: Exception -> L228
            r48.renderOutputFrameRate = r47.getRenderOutputFrameRate();     // Catch: Exception -> L228
            r48.targetBitRate = r47.getTargetBitrate();     // Catch: Exception -> L228
            r48.targetFrameRate = r47.getTargetFrameRate();     // Catch: Exception -> L228
            r48.qualityAdaptIndication = r47.getQualityAdaptIndicat();     // Catch: Exception -> L228
            r48.encoderOutputFrameRate = r47.getEncodeFrameRate();     // Catch: Exception -> L228
            r48.encodedBitrate = r47.getBitrate();     // Catch: Exception -> L228
            r48.encodedFrameWidth = r47.getWidth();     // Catch: Exception -> L228
            r48.encodedFrameHeight = r47.getHeight();     // Catch: Exception -> L228
            r48.encodedFrameCount = r47.getEncodedFrameCount();     // Catch: Exception -> L228
            r48.encodedType = r47.getEncodedType();     // Catch: Exception -> L228
            r48.codecType = r47.getCodec();     // Catch: Exception -> L228
            r48.configBitRate = r47.getConfigBitRate();     // Catch: Exception -> L228
            r48.configFrameRate = r47.getConfigFrameRate();     // Catch: Exception -> L228
            r48.configWidth = r47.getConfigWidth();     // Catch: Exception -> L228
            r48.configHeight = r47.getConfigHeight();     // Catch: Exception -> L228
            r48.dynamicRangeType = r47.getDynamicRangeType();     // Catch: Exception -> L228
            ThunderEngine.access$000().onLocalVideoStats(r48);     // Catch: Exception -> L228
            return;
        L305:
            return;
        L141:
            ThunderEngine.access$000().onVideoCaptureStatus(((ThunderNotification.ThunderVideoCaptureStatus) r26.obj).getStatus());     // Catch: Exception -> L228
            return;
        L142:
            ThunderEngine.access$000().onAudioCaptureStatus(((ThunderNotification.ThunderAudioCaptureStatus) r26.obj).getStatus());     // Catch: Exception -> L228
            return;
        L153:
            ThunderNotification.ThunderAudioExtraFailStatus r49 = (ThunderNotification.ThunderAudioExtraFailStatus) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$600() == null) goto L156;
            ThunderEngine.access$600().onSendMediaExtraInfoFailedStatus(r49.getStatus());     // Catch: Exception -> L228
        L156:
            ThunderLog.release("yrtc", "kThunderNotification_AudioExtraFailStatus status %d", new Object[]{Integer.valueOf(r49.getStatus())});     // Catch: Exception -> L228
            return;
        L157:
            ThunderNotification.ThunderAudioExtraInfo r50 = (ThunderNotification.ThunderAudioExtraInfo) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$600() == null) goto L316;
            ByteBuffer r51 = ByteBuffer.wrap(r50.getExtraInfo());     // Catch: Exception -> L228
            IThunderMediaExtraInfoCallback r52 = ThunderEngine.access$600();     // Catch: Exception -> L228
            String r53 = r50.getUid();     // Catch: Exception -> L228
            int r54 = r51.remaining();     // Catch: Exception -> L228
        L152:
            r52.onRecvMediaExtraInfo(r53, r51, r54);     // Catch: Exception -> L228
            return;
        L316:
            return;
        L160:
            ThunderNotification.ThunderNetworkQuality r55 = (ThunderNotification.ThunderNetworkQuality) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onNetworkQuality(r55.getUid(), r55.getTxQuality(), r55.getRxQuality());     // Catch: Exception -> L228
            return;
        L161:
            ThunderNotification.ThunderUserOffline r56 = (ThunderNotification.ThunderUserOffline) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onUserOffline(r56.getUid(), r56.getReason());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_UserOffline uid %s reason %d", new Object[]{r56.getUid(), Integer.valueOf(r56.getReason())});     // Catch: Exception -> L228
            return;
        L162:
            ThunderNotification.ThunderUserJoined r57 = (ThunderNotification.ThunderUserJoined) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onUserJoined(r57.getUid(), r57.getElapsedTime());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_UserJoined uid %s", new Object[]{r57.getUid()});     // Catch: Exception -> L228
            return;
        L163:
            ThunderNotification.ThunderPublishStreamToCdnStatus r58 = (ThunderNotification.ThunderPublishStreamToCdnStatus) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onPublishStreamToCDNStatus(r58.getUrl(), r58.getErrorCode());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_PublishStreamToCdnStatus url %s, errorCode %d", new Object[]{r58.getUrl(), Integer.valueOf(r58.getErrorCode())});     // Catch: Exception -> L228
            return;
        L164:
            ThunderNotification.ThunderNetworkStateChange r59 = (ThunderNotification.ThunderNetworkStateChange) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onNetworkTypeChanged(r59.getStatus());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_NetworkStateChange status %d", new Object[]{Integer.valueOf(r59.getStatus())});     // Catch: Exception -> L228
            return;
        L165:
            ThunderEngine.access$000().onRoomStats((ThunderNotification.RoomStats) r26.obj);     // Catch: Exception -> L228
            return;
        L166:
            ThunderNotification.ThunderConnectionLost r60 = (ThunderNotification.ThunderConnectionLost) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onConnectionLost();     // Catch: Exception -> L228
            return;
        L167:
            ThunderEngine.access$000().onConnectionStatus(((ThunderNotification.ThunderConnectionStatus) r26.obj).getStatus());     // Catch: Exception -> L228
            return;
        L168:
            ThunderNotification.ThunderVideoSizeChange r61 = (ThunderNotification.ThunderVideoSizeChange) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onVideoSizeChanged(r61.getUid(), r61.getWidth(), r61.getHeight(), 0);     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_VideoSizeChange uid %s, w %d, h %d", new Object[]{r61.getUid(), Integer.valueOf(r61.getWidth()), Integer.valueOf(r61.getHeight())});     // Catch: Exception -> L228
            return;
        L169:
            ThunderNotification.ThunderRemoteAudioStopped r62 = (ThunderNotification.ThunderRemoteAudioStopped) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onRemoteAudioStopped(r62.getUid(), r62.isbStop());     // Catch: Exception -> L228
            ThunderEventHandler r63 = ThunderEngine.access$000();     // Catch: Exception -> L228
            String r64 = r62.getRoomId();     // Catch: Exception -> L228
            String r110 = r62.getUid();     // Catch: Exception -> L228
            if (r62.isbStop() == true) goto L172;
            boolean r111 = true;
        L173:
            r63.onRemoteAudioArrived(r64, r110, r111);     // Catch: Exception -> L228
            Object[] r65 = new Object[3];     // Catch: Exception -> L228
            r65[0] = r62.getRoomId();     // Catch: Exception -> L228
            r65[1] = r62.getUid();     // Catch: Exception -> L228
            if (r62.isbStop() == true) goto L176;
            boolean r66 = true;
        L177:
            r65[2] = Boolean.valueOf(r66);     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_RemoteAudioArrived roomId %s, uid %s, arrive %b", r65);     // Catch: Exception -> L228
            return;
        L176:
            r66 = false;
            goto L177
        L172:
            r111 = false;
            goto L173
        L178:
            ThunderNotification.ThunderRemoteVideoStopped r67 = (ThunderNotification.ThunderRemoteVideoStopped) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onRemoteVideoStopped(r67.getUid(), r67.isbStop());     // Catch: Exception -> L228
            ThunderEventHandler r68 = ThunderEngine.access$000();     // Catch: Exception -> L228
            String r69 = r67.getRoomId();     // Catch: Exception -> L228
            String r112 = r67.getUid();     // Catch: Exception -> L228
            if (r67.isbStop() == true) goto L181;
            boolean r113 = true;
        L182:
            r68.onRemoteVideoArrived(r69, r112, r113);     // Catch: Exception -> L228
            Object[] r70 = new Object[3];     // Catch: Exception -> L228
            r70[0] = r67.getRoomId();     // Catch: Exception -> L228
            r70[1] = r67.getUid();     // Catch: Exception -> L228
            if (r67.isbStop() == true) goto L185;
            boolean r71 = true;
        L186:
            r70[2] = Boolean.valueOf(r71);     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_RemoteVideoArrived roomId %s, uid %s, arrive %b", r70);     // Catch: Exception -> L228
            return;
        L185:
            r71 = false;
            goto L186
        L181:
            r113 = false;
            goto L182
        L187:
            ThunderNotification.ThunderHttpsRequest r72 = (ThunderNotification.ThunderHttpsRequest) r26.obj;     // Catch: Exception -> L228
            if (ThunderEngine.access$500() == null) goto L190;
            ThunderEngine.access$500().e(r72.getUrl(), r72.getTarget());     // Catch: Exception -> L228
        L190:
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_HttpsRequest, url %s, target %d", new Object[]{r72.getUrl(), Integer.valueOf(r72.getTarget())});     // Catch: Exception -> L228
            return;
        L191:
            ThunderNotification.ThunderAudioRenderPcmData r73 = (ThunderNotification.ThunderAudioRenderPcmData) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onAudioRenderPcmData(r73.getData(), r73.getLen(), r73.getDuration(), r73.getSampleRate(), r73.getChannel());     // Catch: Exception -> L228
            return;
        L192:
            ThunderNotification.ThunderAppMsgDataFailStatus r74 = (ThunderNotification.ThunderAppMsgDataFailStatus) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onSendAppMsgDataFailedStatus(r74.getStatus());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_AppMsgDataFailStatus status %d", new Object[]{Integer.valueOf(r74.getStatus())});     // Catch: Exception -> L228
            return;
        L193:
            ThunderNotification.ThunderUserAppMsgData r75 = (ThunderNotification.ThunderUserAppMsgData) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onRecvUserAppMsgData(r75.getMsgData().getBytes(), r75.getUid());     // Catch: Exception -> L228
            return;
        L194:
            ThunderNotification.ThunderAudioCapturePcmData r76 = (ThunderNotification.ThunderAudioCapturePcmData) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onAudioCapturePcmData(r76.getData(), r76.getLen(), r76.getSampleRate(), r76.getChannel());     // Catch: Exception -> L228
            return;
        L195:
            ThunderEngine.access$000().onAudioPlaySpectrumData(((ThunderNotification.ThunderAudioPlaySpectrumData) r26.obj).getData());     // Catch: Exception -> L228
            if ((ThunderEngine.access$400() % 500) != 0) goto L198;
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_AudioPlaySpectrumData");     // Catch: Exception -> L228
        L198:
            ThunderEngine.access$404();     // Catch: Exception -> L228
            return;
        L199:
            ThunderNotification.ThunderAudioPlayData r77 = (ThunderNotification.ThunderAudioPlayData) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onAudioPlayData(r77.getData(), r77.getCpt(), r77.getPts(), r77.getUid(), r77.getDuration());     // Catch: Exception -> L228
            if ((ThunderEngine.access$300() % 500) != 0) goto L202;
            ThunderLog.release("yrtc", "ThunderNotification.ThunderAudioPlayData cpt %d, pts %d, uid %s, duration %d", new Object[]{Integer.valueOf(r77.getCpt()), Integer.valueOf(r77.getPts()), r77.getUid(), Integer.valueOf(r77.getDuration())});     // Catch: Exception -> L228
        L202:
            ThunderEngine.access$304();     // Catch: Exception -> L228
            return;
        L203:
            ThunderNotification.ThunderAudioPlayVolume r78 = (ThunderNotification.ThunderAudioPlayVolume) r26.obj;     // Catch: Exception -> L228
            HashSet<ThunderEventHandler.AudioVolumeInfo> r79 = r78.getVolumes();     // Catch: Exception -> L228
            if (r79 != null) goto L207;
        L212:
            ThunderLog.error("yrtc", "ThunderNotification.ThunderAudioPlayVolume size %d totalVolume %d", new Object[]{0, Integer.valueOf(r78.getTotalVolume())});     // Catch: Exception -> L228
            return;
        L207:
            if (r79.isEmpty() == true) goto L212;
            ThunderEngine.access$000().onPlayVolumeIndication((ThunderEventHandler.AudioVolumeInfo[]) r79.toArray(new ThunderEventHandler.AudioVolumeInfo[r79.size()]), r78.getTotalVolume());     // Catch: Exception -> L228
            if ((ThunderEngine.access$200() % CrashConfig.DEFAULT_MAX_NO_OF_LINES) != 0) goto L211;
            ThunderLog.release("yrtc", "ThunderNotification.ThunderAudioPlayVolume size %d totalVolume %d", new Object[]{Integer.valueOf(r78.getVolumes().size()), Integer.valueOf(r78.getTotalVolume())});     // Catch: Exception -> L228
        L211:
            ThunderEngine.access$204();     // Catch: Exception -> L228
            return;
        L213:
            ThunderNotification.ThunderAudioCaptureVolume r80 = (ThunderNotification.ThunderAudioCaptureVolume) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onCaptureVolumeIndication(r80.getmVolume(), r80.getmCpt(), r80.getmMicVolume());     // Catch: Exception -> L228
            if ((ThunderEngine.access$100() % CrashConfig.DEFAULT_MAX_NO_OF_LINES) != 0) goto L216;
            ThunderLog.release("yrtc", "ThunderNotification.ThunderAudioCaptureVolume totalVolume %d, cpt %d, micVolume %d", new Object[]{Integer.valueOf(r80.getmVolume()), Integer.valueOf(r80.getmCpt()), Integer.valueOf(r80.getmMicVolume())});     // Catch: Exception -> L228
        L216:
            ThunderEngine.access$104();     // Catch: Exception -> L228
            return;
        L217:
            ThunderNotification.ThunderTokenWillExpire r81 = (ThunderNotification.ThunderTokenWillExpire) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onTokenWillExpire(r81.getToken().getBytes());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.ThunderTokenWillExpire %s", new Object[]{r81.getToken()});     // Catch: Exception -> L228
            return;
        L218:
            ThunderNotification.ThunderTokenRequest r82 = (ThunderNotification.ThunderTokenRequest) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onTokenRequested();     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.ThunderTokenRequest");     // Catch: Exception -> L228
            return;
        L219:
            ThunderNotification.ThunderUserBanned r83 = (ThunderNotification.ThunderUserBanned) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onUserBanned(r83.isbBanned());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.ThunderUserBanned bBanned %b", new Object[]{Boolean.valueOf(r83.isbBanned())});     // Catch: Exception -> L228
            return;
        L220:
            ThunderNotification.ThunderSdkAuthRes r84 = (ThunderNotification.ThunderSdkAuthRes) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onSdkAuthResult(r84.getmResult());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.ThunderSdkAuthRes result %d", new Object[]{Integer.valueOf(r84.getmResult())});     // Catch: Exception -> L228
            return;
        L221:
            ThunderNotification.ThunderBizAuthStreamRes r85 = (ThunderNotification.ThunderBizAuthStreamRes) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onBizAuthResult(r85.isbPublish(), r85.getmResult());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.ThunderBizAuthRes bPublish %b, result %d", new Object[]{Boolean.valueOf(r85.isbPublish()), Integer.valueOf(r85.getmResult())});     // Catch: Exception -> L228
            ThunderEngine.access$000().onBizAuthStreamResult(r85.isbPublish(), r85.getmStreamType(), r85.getmResult());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.ThunderBizAuthStreamRes bPublish %b, type %d, result %d", new Object[]{Boolean.valueOf(r85.isbPublish()), Integer.valueOf(r85.getmStreamType()), Integer.valueOf(r85.getmResult())});     // Catch: Exception -> L228
            return;
        L222:
            ThunderNotification.ThunderRemoteVideoPlay r86 = (ThunderNotification.ThunderRemoteVideoPlay) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onRemoteVideoPlay(r86.getmUid(), r86.getmWith(), r86.getmHeigh(), r86.getmElapsedTime());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_RemoteVideoPlay uid %s, with %d, heigh %d, elapsedTime %d", new Object[]{r86.getmUid(), Integer.valueOf(r86.getmWith()), Integer.valueOf(r86.getmHeigh()), Integer.valueOf(r86.getmElapsedTime())});     // Catch: Exception -> L228
            return;
        L223:
            ThunderNotification.ThunderLeaveRoom r87 = (ThunderNotification.ThunderLeaveRoom) r26.obj;     // Catch: Exception -> L228
            ThunderEventHandler.RoomStats r88 = new ThunderEventHandler.RoomStats();     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.kThunderNotification_LeaveRoom");     // Catch: Exception -> L228
            ThunderEngine.access$000().onLeaveRoom(r88);     // Catch: Exception -> L228
            return;
        L224:
            ThunderNotification.ThunderJoinRoomSuccess r89 = (ThunderNotification.ThunderJoinRoomSuccess) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onJoinRoomStatus(r89.getmRoomName(), r89.getmUid(), 3, r89.getmElapsedTime());     // Catch: Exception -> L228
            ThunderEngine.access$000().onJoinRoomSuccess(r89.getmRoomName(), r89.getmUid(), r89.getmElapsedTime());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.ThunderJoinRoomSucces room %s, uid %s, elapsedTime %d", new Object[]{r89.getmRoomName(), r89.getmUid(), Integer.valueOf(r89.getmElapsedTime())});     // Catch: Exception -> L228
            return;
        L225:
            ThunderNotification.ThunderFirstAudioFrameSend r90 = (ThunderNotification.ThunderFirstAudioFrameSend) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onFirstLocalAudioFrameSent(r90.getElapsedTime());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.ThunderFirstAudioFrameSend elapsedTime %d", new Object[]{Integer.valueOf(r90.getElapsedTime())});     // Catch: Exception -> L228
            return;
        L226:
            ThunderNotification.ThunderFirstVideoFrameSend r91 = (ThunderNotification.ThunderFirstVideoFrameSend) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$000().onFirstLocalVideoFrameSent(r91.getElapsedTime());     // Catch: Exception -> L228
            ThunderLog.release("yrtc", "ThunderNotification.ThunderFirstVideoFrameSend elapsedTime %d", new Object[]{Integer.valueOf(r91.getElapsedTime())});     // Catch: Exception -> L228
            return;
        L348:
            return;
        L144:
            if (ThunderEngine.access$600() == null) goto L309;
            ThunderNotification.ThunderMixAudioExtraInfo r92 = (ThunderNotification.ThunderMixAudioExtraInfo) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$600().onRecvMixAudioInfo(r92.getmUid(), r92.getMixAudioExtraInfos());     // Catch: Exception -> L228
            return;
        L309:
            return;
        L147:
            if (ThunderEngine.access$600() == null) goto L311;
            ThunderNotification.ThunderMixVideoExtraInfo r93 = (ThunderNotification.ThunderMixVideoExtraInfo) r26.obj;     // Catch: Exception -> L228
            ThunderEngine.access$600().onRecvMixVideoInfo(r93.getmUid(), r93.getMixExtraInfos());     // Catch: Exception -> L228
            return;
        L311:
            return;
        L150:
            if (ThunderEngine.access$600() == null) goto L313;
            ThunderNotification.ThunderVideoExtraInfo r94 = (ThunderNotification.ThunderVideoExtraInfo) r26.obj;     // Catch: Exception -> L228
            r51 = ByteBuffer.wrap(r94.getExtraInfo());     // Catch: Exception -> L228
            r52 = ThunderEngine.access$600();     // Catch: Exception -> L228
            r53 = r94.getUid();     // Catch: Exception -> L228
            r54 = r51.remaining();     // Catch: Exception -> L228
            goto L152
        }
    }

    private static class SingleonHolder {
        private static ThunderEngine INSTANCE;

        static {
            INSTANCE = new ThunderEngine(null);
        }

        private SingleonHolder() {
        }

        static /* synthetic */ ThunderEngine access$1200() {
            return INSTANCE;
        }

        static /* synthetic */ ThunderEngine access$1202(ThunderEngine r0) {
            INSTANCE = r0;
            return r0;
        }
    }

    static {
        loadLibrarys(1);
    }

    private ThunderEngine() {
        this.mAudioFilePlayerSet = new TreeSet();
        this.mAudioPcmPlayerSet = new TreeSet();
        this.mExternalVideoSource = null;
        this.mAudioUidPositionUpdateTime = new HashMap();
        mPublisher = new ThunderPublisher();
    }

    /* synthetic */ ThunderEngine(AnonymousClass1 r1) {
        this();
    }

    public static boolean IsLoadVideo() {
        return mIsLoadVideo;
    }

    static /* synthetic */ ThunderEventHandler access$000() {
        return mRtcEventHandler;
    }

    static /* synthetic */ int access$100() {
        return s_captureVolumeNotifyCount;
    }

    static /* synthetic */ ThunderAudioKaraokeEventHandler access$1000() {
        return mRtcAudioKaraokeEventHandler;
    }

    static /* synthetic */ int access$104() {
        int r0 = s_captureVolumeNotifyCount + 1;
        s_captureVolumeNotifyCount = r0;
        return r0;
    }

    static /* synthetic */ int access$200() {
        return s_playVolumeNotifyCount;
    }

    static /* synthetic */ int access$204() {
        int r0 = s_playVolumeNotifyCount + 1;
        s_playVolumeNotifyCount = r0;
        return r0;
    }

    static /* synthetic */ int access$300() {
        return s_playDataNotifyCount;
    }

    static /* synthetic */ int access$304() {
        int r0 = s_playDataNotifyCount + 1;
        s_playDataNotifyCount = r0;
        return r0;
    }

    static /* synthetic */ int access$400() {
        return s_audioPlaySpectrumCount;
    }

    static /* synthetic */ int access$404() {
        int r0 = s_audioPlaySpectrumCount + 1;
        s_audioPlaySpectrumCount = r0;
        return r0;
    }

    static /* synthetic */ com.thunder.livesdk.helper.f access$500() {
        return mHttpsRequestHandler;
    }

    static /* synthetic */ IThunderMediaExtraInfoCallback access$600() {
        return mThunderMediaExtraInfoCallback;
    }

    static /* synthetic */ int access$708() {
        int r0 = s_remoteVideoStatsNotificationCount;
        s_remoteVideoStatsNotificationCount = r0 + 1;
        return r0;
    }

    static /* synthetic */ int access$808() {
        int r0 = s_remoteAudioStatsNotificationCount;
        s_remoteAudioStatsNotificationCount = r0 + 1;
        return r0;
    }

    static /* synthetic */ int access$908() {
        int r0 = s_privateCallbackNotificationCount;
        s_privateCallbackNotificationCount = r0 + 1;
        return r0;
    }

    private void cleanAllAudioFilePlayer() {
        Iterator<ThunderAudioFilePlayer> r0 = this.mAudioFilePlayerSet.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().destroyAudioFilePlayer();
        goto L4
    L6:
        this.mAudioFilePlayerSet.clear();
    }

    private void cleanAllAudioPcmPlayer() {
        Iterator<ThunderAudioPcmPlayer> r0 = this.mAudioPcmPlayerSet.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().destroyAudioPcmPlayer();
        goto L4
    L6:
        this.mAudioPcmPlayerSet.clear();
    }

    public static synchronized ThunderEngine createEngine(Context r10, String r11, long r12, ThunderEventHandler r14) {
        monitor-enter(ThunderEngine.class);
        ThunderEngine r13 = createRtcEngine(r10, r11, r12, -1, -1, 1, r14, null);     // Catch: Throwable -> L8
        monitor-exit(ThunderEngine.class);
        return r13;
    L8:
        th = move-exception;
        throw th;
    }

    public static synchronized ThunderEngine createEngine(ThunderEngineConfig r10) {
        monitor-enter(ThunderEngine.class);
        ThunderEngine r11 = createRtcEngine(r10.context, r10.appId, r10.sceneId, r10.areaType, r10.serverDomain, r10.loadVideo, r10.handler, null);     // Catch: Throwable -> L7
        monitor-exit(ThunderEngine.class);
        return r11;
    L7:
        th = move-exception;
        throw th;
    }

    private static synchronized ThunderEngine createRtcEngine(Context r14, String r15, long r16, int r18, int r19, int r20, ThunderEventHandler r21, Looper r22) {
        monitor-enter(ThunderEngine.class);
    L44:
        th = move-exception;
        throw th;
    L5:
        if (mIsInited == true) goto L7;
        loadLibrarys(r20);     // Catch: Throwable -> L44
    L7:
        ThunderNative.YYSetLoadVideoState(mIsLoadVideo);     // Catch: Throwable -> L44
        long r8 = Long.parseLong(r15);     // Catch: NumberFormatException -> L41 Throwable -> L44
    L11:
        if (SingleonHolder.access$1200() != null) goto L14;
        SingleonHolder.access$1202(new ThunderEngine());     // Catch: Throwable -> L44
    L14:
        if (mHandler != null) goto L19;
        if (r22 == null) goto L17;
        mHandler = new NotificationHandler(SingleonHolder.access$1200(), r22);     // Catch: Throwable -> L44
        goto L19
    L17:
        mHandler = new NotificationHandler(SingleonHolder.access$1200());     // Catch: Throwable -> L44
    L19:
        if (mIsInited == true) goto L38;
        mRtcEventHandler = r21;     // Catch: Throwable -> L44
        mHttpsRequestHandler = new com.thunder.livesdk.helper.f();     // Catch: Throwable -> L44
        if (mIsLoadVideo == false) goto L23;
        n.l(com.thunder.livesdk.video.e.a());     // Catch: Throwable -> L44
    L23:
        com.thunder.livesdk.system.e r1 = mNetStateService;     // Catch: Throwable -> L44
        if (r1 == null) goto L26;
        r1.b();     // Catch: Throwable -> L44
    L26:
        com.thunder.livesdk.system.d r2 = mForeBackgroundListener;     // Catch: Throwable -> L44
        if (r2 == null) goto L29;
        r2.c();     // Catch: Throwable -> L44
    L29:
        ThunderNative.NotificationDispatcher r3 = new AnonymousClass1();     // Catch: Throwable -> L44
        mNotificationDispatcher = r3;     // Catch: Throwable -> L44
        r3.registerNotificationHandler(mHandler);     // Catch: Throwable -> L44
        e r12 = new e(r14);     // Catch: Throwable -> L44
        if (mIsLoadVideo == false) goto L33;
        YYVideoLibMgr.instance().init(r14, "1.0", "Thunder", Build.VERSION.RELEASE, Build.MODEL, null);     // Catch: Throwable -> L44
        VideoLibAPI.instance().initVideoLib(r8, r16, r14);     // Catch: Throwable -> L44
    L33:
        if (ThunderNative.init(r8, r16, r18, r19, r14, r12, mNotificationDispatcher) >= 0) goto L37;
        ThunderLog.error("yrtc", "init failed");     // Catch: Throwable -> L44
        monitor-exit(ThunderEngine.class);
        return null;
    L37:
        com.thunder.livesdk.system.e r4 = new com.thunder.livesdk.system.e(r14);     // Catch: Throwable -> L44
        mNetStateService = r4;     // Catch: Throwable -> L44
        r4.h();     // Catch: Throwable -> L44
        com.thunder.livesdk.system.d r5 = new com.thunder.livesdk.system.d(r14);     // Catch: Throwable -> L44
        mForeBackgroundListener = r5;     // Catch: Throwable -> L44
        r5.d();     // Catch: Throwable -> L44
        mIsInited = true;     // Catch: Throwable -> L44
    L38:
        ThunderEngine r0 = SingleonHolder.access$1200();     // Catch: Throwable -> L44
        monitor-exit(ThunderEngine.class);
        return r0;
    L41:
        Log.e("yrtc", "init failed, appid is not number");     // Catch: Throwable -> L44
        return null;
    }

    public static synchronized ThunderEngine createWithLoop(Context r10, String r11, long r12, ThunderEventHandler r14, Looper r15) {
        monitor-enter(ThunderEngine.class);
        ThunderEngine r13 = createRtcEngine(r10, r11, r12, -1, -1, 1, r14, r15);     // Catch: Throwable -> L8
        monitor-exit(ThunderEngine.class);
        return r13;
    L8:
        th = move-exception;
        throw th;
    }

    public static synchronized ThunderEngine createWithLoop(ThunderEngineConfig r10, Looper r11) {
        monitor-enter(ThunderEngine.class);
        ThunderEngine r12 = createRtcEngine(r10.context, r10.appId, r10.sceneId, r10.areaType, r10.loadVideo, r10.serverDomain, r10.handler, r11);     // Catch: Throwable -> L7
        monitor-exit(ThunderEngine.class);
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void destroyEngine() {
        monitor-enter(ThunderEngine.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (mIsInited == false) goto L10;
        SingleonHolder.access$1200().setVideoWatermark(null);     // Catch: Throwable -> L12
        SingleonHolder.access$1200().setLocalVideoMirrorMode(0);     // Catch: Throwable -> L12
        SingleonHolder.access$1200().cleanAllAudioFilePlayer();     // Catch: Throwable -> L12
        SingleonHolder.access$1200().cleanAllAudioPcmPlayer();     // Catch: Throwable -> L12
        SingleonHolder.access$1200().resetRtcEngine();     // Catch: Throwable -> L12
        SingleonHolder.access$1202(null);     // Catch: Throwable -> L12
        ThunderNative.YYSetLoadVideoState(false);     // Catch: Throwable -> L12
        ThunderNative.fini();     // Catch: Throwable -> L12
        if (mIsLoadVideo == false) goto L9;
        YYVideoLibMgr.instance().deInit("Thunder");     // Catch: Throwable -> L12
    L9:
        mIsLoadVideo = false;     // Catch: Throwable -> L12
        mIsInited = false;     // Catch: Throwable -> L12
    L10:
        monitor-exit(ThunderEngine.class);
    }

    public static ThunderDefaultCamera getDefaluteCamera() {
        if (mIsLoadVideo == true) goto L5;
        return null;
    L5:
        ThunderPublisher r0 = mPublisher;
        if (r0 != null) goto L8;
        return null;
    L8:
        return r0.getDefaluteCamera();
    }

    private String getPrintString(Object r1) {
        if (r1 != null) goto L6;
        return "";
    L6:
        return r1.toString();
    }

    private String getPrintString(String r1) {
        if (r1 != null) goto L6;
        return "";
    L6:
        return r1;
    }

    private String getPrintString(byte[] r1) {
        if (r1 != null) goto L6;
        return "";
    L6:
        return r1.toString();
    }

    public static String getVersion() {
        return ThunderNative.getVersion();
    }

    protected static void loadLibrarys(int r1) {
        com.yy.hiyo.aab.aop.a.d("c++_shared");     // Catch: Throwable -> L5
    L20:
        com.yy.hiyo.aab.aop.a.d("ffmpeg-neon");     // Catch: Throwable -> L8
    L28:
        com.yy.hiyo.aab.aop.a.d("yydec265");     // Catch: Throwable -> L11
    L26:
        com.yy.hiyo.aab.aop.a.d("tnn_android");     // Catch: Throwable -> L14
    L15:
        mIsLoadVideo = true;
        com.yy.hiyo.aab.aop.a.d("thunder");     // Catch: Throwable -> L18
        return;
    L18:
        Log.e("yrtc", "load thunder failed!");
        return;
    L14:
        Log.e("yrtc", "fullvideo flavor load tnn_android failed!");
    L11:
        Log.e("yrtc", "fullvideo flavor load yydec265 failed!");
    L8:
        Log.e("yrtc", "fullvideo flavor load ffmpeg-neon failed!");
    L5:
        Log.e("yrtc", "fullvideo flavor load c++_shared failed!");
        goto L20
    }

    public static int registerCustomServiceChannel(IThunderCustomServiceChannel r0) {
        return ThunderNative.registerCustomServiceChannel(r0);
    }

    private void resetRtcEngine() {
        mHandler = null;
        mRtcEventHandler = null;
        com.thunder.livesdk.helper.f r1 = mHttpsRequestHandler;
        if (r1 == null) goto L5;
        r1.f();
        mHttpsRequestHandler = null;
    L5:
        s_captureVolumeNotifyCount = 0;
        s_playVolumeNotifyCount = 0;
        s_playDataNotifyCount = 0;
        s_audioPlaySpectrumCount = 0;
        s_sendMediaExtraInfoCount = 0;
        if (mIsLoadVideo == true) goto L8;
    L10:
        mPublisher = null;
        mThunderMediaExtraInfoCallback = null;
        com.thunder.livesdk.system.e r2 = mNetStateService;
        if (r2 == null) goto L13;
        r2.b();
    L13:
        com.thunder.livesdk.system.d r3 = mForeBackgroundListener;
        if (r3 == null) goto L16;
        r3.c();
    L16:
        mNetStateService = null;
        mForeBackgroundListener = null;
        return;
    L8:
        if (mPublisher.getDefaluteCamera() == null) goto L10;
        ThunderPreviewConfig r4 = (ThunderPreviewConfig) mPublisher.getDefaluteCamera().getCaptureConfig();
        r4.cameraPosition = 0;
        r4.captureOrientation = 0;
        goto L10
    }

    public static int setLogCallback(IThunderLogCallback r0) {
        return ThunderNative.setLogCallback(r0);
    }

    public static int setLogFilePath(String r0) {
        return ThunderNative.setLogFilePath(r0);
    }

    public static int setLogLevel(int r0) {
        ThunderLog.setLogLevel(r0);
        return ThunderNative.setLogLevel(r0);
    }

    public int adaptToSystemKaraoke(boolean r4) {
        ThunderLog.release("yrtc", "adaptToSystemKaraoke: %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.adaptToSystemKaraoke(r4);
    }

    public int addPublishOriginStreamUrl(String r5) {
        ThunderLog.release("yrtc", "addPublishOriginStreamUrl %s", new Object[]{r5});
        return ThunderNative.updatePublishOriginStreamUrl(true, r5);
    }

    public int addPublishTranscodingStreamUrl(String r5, String r6) {
        ThunderLog.release("yrtc", "addPublishTranscodingStreamUrl taskId %s, url %s", new Object[]{r5, r6});
        return ThunderNative.updatePublishTranscodingStreamUrl(r5, true, r6);
    }

    public int addSubscribe(String r5, String r6) {
        ThunderLog.release("yrtc", "addSubscribe roomId %s, uid %s", new Object[]{r5, r6});
        return ThunderNative.subscribeUser(true, r5, r6);
    }

    public Bitmap captureLocalScreenShot() {
        ThunderLog.release("yrtc", "captureLocalScreenShot");
        return ThunderNative.captureLocalScreenShot();
    }

    public Bitmap captureRemoteScreenShot(String r4) {
        ThunderLog.release("yrtc", "captureRemoteScreenShot uid: %b", new Object[]{r4});
        return ThunderNative.captureRemoteScreenShot(r4);
    }

    public int changeRemoteVideoStreamType(String r3, int r4) {
        ThunderLog.release("yrtc", "changeRemoteVideoStreamType: UID:" + r3 + " type:" + r4);
        return ThunderNative.changeRemoteVideoStreamType(r3, r4);
    }

    public ThunderAudioFilePlayer createAudioFilePlayer() {
        ThunderLog.release("yrtc", "createAudioFilePlayer");
        ThunderAudioFilePlayer r0 = new ThunderAudioFilePlayer();
        this.mAudioFilePlayerSet.add(r0);
        return r0;
    }

    public ThunderAudioPcmPlayer createAudioPcmPlayer() {
        ThunderLog.release("yrtc", "createAudioPcmPlayer");
        ThunderAudioPcmPlayer r0 = new ThunderAudioPcmPlayer();
        this.mAudioPcmPlayerSet.add(r0);
        return r0;
    }

    public void destroyAudioFilePlayer(ThunderAudioFilePlayer r4) {
        ThunderLog.release("yrtc", "destroyAudioFilePlayer: %s", new Object[]{getPrintString(r4)});
        if (r4 != null) goto L6;
        ThunderLog.release("yrtc", "destroyAudioFilePlayer null");
        return;
    L6:
        r4.destroyAudioFilePlayer();
        this.mAudioFilePlayerSet.remove(r4);
    }

    public void destroyAudioPcmPlayer(ThunderAudioPcmPlayer r4) {
        ThunderLog.release("yrtc", "destroyAudioPcmPlayer: %s", new Object[]{getPrintString(r4)});
        if (r4 != null) goto L6;
        ThunderLog.release("yrtc", "destroyAudioPcmPlayer null");
        return;
    L6:
        r4.destroyAudioPcmPlayer();
        this.mAudioPcmPlayerSet.remove(r4);
    }

    @Deprecated
    public int disableAudioEngine() {
        ThunderLog.release("yrtc", "disableAudioEngine");
        return ThunderNative.startPublishAudio(false);
    }

    @Deprecated
    public int disableVideoEngine() {
        ThunderLog.release("yrtc", "disableVideoEngine ");
        return 0;
    }

    public int enableAGC(boolean r4) {
        ThunderLog.release("yrtc", "enableAGC %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableAGC(r4);
    }

    public int enableAIDenoise(boolean r4) {
        ThunderLog.release("yrtc", "enableAIDenoise %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableAIDenoise(r4);
    }

    public void enableAudioDataIndication(boolean r4) {
        ThunderLog.release("yrtc", "enableAudioDataIndication %b", new Object[]{Boolean.valueOf(r4)});
        ThunderNative.enableAudioDataIndication(r4);
    }

    @Deprecated
    public int enableAudioEngine() {
        ThunderLog.release("yrtc", "enableAudioEngine ");
        return ThunderNative.startPublishAudio(true);
    }

    public void enableAudioPlaySpectrum(boolean r4) {
        ThunderLog.release("yrtc", "enableAudioPlaySpectrum %b", new Object[]{Boolean.valueOf(r4)});
        ThunderNative.enableAudioPlaySpectrum(r4);
    }

    public void enableCapture3ADataCallBack(boolean r4, int r5, int r6, boolean r7) {
        ThunderLog.release("yrtc", "enableCapture3ADataCallBack %b , %d, %d, %b", new Object[]{Boolean.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6), Boolean.valueOf(r7)});
        ThunderNative.enableCapture3ADataCallBack(r4, r5, r6, r7);
    }

    public void enableCapturePcmDataCallBack(boolean r4, int r5, int r6) {
        ThunderLog.release("yrtc", "enableCapturePcmDataCallBack %b , %d, %d", new Object[]{Boolean.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6)});
        ThunderNative.enableCapturePcmDataCallBack(r4, r5, r6);
    }

    public int enableCaptureVolumeIndication(int r4, int r5, int r6, int r7) {
        ThunderLog.release("yrtc", "enableCaptureVolumeIndication: interval=%d,moreThanThd=%d, lessThanThd=%d, smooth=%d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6), Integer.valueOf(r7)});
        return ThunderNative.setCaptureVolumeInterval(r4, r5, r6, r7);
    }

    public int enableEchoDetector(Boolean r4) {
        ThunderLog.release("yrtc", "enableEchoDetector %b", new Object[]{r4});
        return ThunderNative.enableEchoDetector(r4.booleanValue());
    }

    public int enableHowlingDetector(Boolean r4) {
        ThunderLog.release("yrtc", "enableHowlingDetector %b", new Object[]{r4});
        return ThunderNative.enableHowlingDetector(r4.booleanValue());
    }

    public int enableKaraokeAccompanyPublish(boolean r3) {
        ThunderLog.release("yrtc", "enableKaraokeAccompanyPublish");
        return ThunderNative.enableKaraokeAccompanyPublish(r3);
    }

    public int enableKaraokeMixFilePlay(boolean r3) {
        ThunderLog.release("yrtc", "enableKaraokeMixFilePlay");
        return ThunderNative.enableKaraokeMixFilePlay(r3);
    }

    public int enableKaraokeScore(boolean r3) {
        ThunderLog.release("yrtc", "enableKaraokeScore");
        return ThunderNative.enableKaraokeScore(r3);
    }

    public int enableKaraokeVolumeNotify(boolean r3, int r4) {
        ThunderLog.release("yrtc", "enableKaraokeVolumeNotify");
        return ThunderNative.enableKaraokeVolumeNotify(r3, r4);
    }

    public int enableLocalAudioCapture(boolean r4) {
        ThunderLog.release("yrtc", "enableLocalAudioCapture: %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.startAudioCapture(r4);
    }

    public int enableLocalAudioEncoder(boolean r4) {
        ThunderLog.release("yrtc", "enableLocalAudioEncoder: %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.startAudioEncode(r4);
    }

    public int enableLocalAudioPublisher(boolean r4) {
        ThunderLog.release("yrtc", "enableLocalAudioPublisher: %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.startPushAudioStream(r4);
    }

    public int enableLocalDualStreamMode(boolean r4) {
        ThunderLog.release("yrtc", "enableLocalDualStreamMode  enbaled:%b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableLocalDualStreamMode(r4);
    }

    public int enableLocalSpeakingDetector(Boolean r4) {
        ThunderLog.release("yrtc", "enableLocalSpeakingDetector %b", new Object[]{r4});
        return ThunderNative.enableLocalSpeakingDetector(r4.booleanValue());
    }

    public int enableLocalVideoCapture(boolean r4) {
        ThunderLog.release("yrtc", "enableLocalVideoCapture %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.startVideoCapture(r4);
    }

    public int enableLoudspeaker(boolean r4) {
        ThunderLog.release("yrtc", "enableLoudspeaker: %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableLoudSpeaker(r4);
    }

    public int enableMicDenoise(boolean r4) {
        ThunderLog.release("yrtc", "enableMicDenoise %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableMicDenoise(r4);
    }

    public int enableMixVideoExtraInfo(boolean r4) {
        ThunderLog.release("yrtc", "enableMixVideoExtraInfo %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableMixVideoExtraInfo(r4);
    }

    public boolean enableRenderPcmDataCallBack(boolean r4, int r5, int r6) {
        ThunderLog.release("yrtc", "enableRenderPcmDataCallBack %b , %d, %d", new Object[]{Boolean.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6)});
        return ThunderNative.enableRenderPcmDataCallBack(r4, r5, r6);
    }

    @Deprecated
    public int enableVideoEngine() {
        ThunderLog.release("yrtc", "enableVideoEngine ");
        return 0;
    }

    public int enableVoicePosition(boolean r4) {
        ThunderLog.release("yrtc", "enableVoicePosition: enable=%b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableVoicePosition(r4);
    }

    public int enableWebSdkCompatibility(boolean r4) {
        ThunderLog.release("yrtc", "enableWebSdkCompatibility %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableWebSdkCompatibility(r4);
    }

    public ArrayList<ThunderVideoEncodeParamConfiguration> getAllVideoEncoderParam() {
        ArrayList<ThunderVideoEncodeParamConfiguration> r0 = ThunderNative.getAllVideoEncoderParam();
        Iterator<ThunderVideoEncodeParamConfiguration> r1 = r0.iterator();
        String r2 = "";
    L4:
        if (r1.hasNext() == false) goto L6;
        r2 = r2 + r1.next().toString() + ", ";
        goto L4
    L6:
        ThunderLog.release("yrtc", "getAllVideoEncoderParam paramList [%s]", new Object[]{r2});
        return r0;
    }

    public float getCameraMaxZoomFactor() {
        ThunderLog.release("yrtc", "getCameraMaxZoomFactor");
        return ThunderNative.getCameraMaxZoomFactor();
    }

    public int getConnectionStatus() {
        return ThunderNative.getConnectionStatus();
    }

    public int getPlayingVideoTransId(String r3) {
        ThunderLog.release("yrtc", "getPlayingVideoTransId");
        return ThunderNative.getPlayingVideoTransId(r3);
    }

    public int getVideoCaptureOrientation() {
        return ThunderNative.getOrientation();
    }

    public ThunderVideoEncodeParam getVideoEncoderParam(ThunderVideoEncoderConfiguration r6) {
        if (r6 != null) goto L6;
        ThunderLog.release("yrtc", "getVideoEncoderParam null params");
        return null;
    L6:
        ThunderVideoEncodeParam r1 = ThunderNative.getVideoEncoderParamByGear(r6.playType, r6.publishMode);
        ThunderLog.release("yrtc", "getVideoEncoderParam playType %d, publishMode %d", new Object[]{Integer.valueOf(r6.playType), Integer.valueOf(r6.publishMode)});
        return r1;
    }

    public long getkaraokeCurrentTime() {
        ThunderLog.release("yrtc", "getkaraokeCurrentTime");
        return ThunderNative.getkaraokeCurrentTime();
    }

    public long getkaraokeTotalTime() {
        ThunderLog.release("yrtc", "getkaraokeTotalTime");
        return ThunderNative.getkaraokeTotalTime();
    }

    public boolean isAudioCaptureEnabled() {
        ThunderLog.release("yrtc", "isAudioCaptureEnabled");
        if (ThunderNative.isAudioCaptureEnabled() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean isCameraAutoFocusFaceModeSupported() {
        ThunderLog.release("yrtc", "isCameraAutoFocusFaceModeSupported");
        return ThunderNative.isCameraAutoFocusFaceModeSupported();
    }

    public boolean isCameraExposurePositionSupported() {
        ThunderLog.release("yrtc", "isCameraExposurePositionSupported");
        return ThunderNative.isCameraManualExposurePositionSupported();
    }

    public boolean isCameraFocusSupported() {
        ThunderLog.release("yrtc", "isCameraFocusSupported");
        return ThunderNative.isCameraManualFocusPositionSupported();
    }

    public boolean isCameraOpen() {
        ThunderLog.release("yrtc", "isCameraOpen");
        return ThunderNative.isCameraOpen();
    }

    public boolean isCameraTorchSupported() {
        ThunderLog.release("yrtc", "isCameraTorchSupported");
        return ThunderNative.isCameraTorchSupported();
    }

    public boolean isCameraZoomSupported() {
        ThunderLog.release("yrtc", "isCameraZoomSupported");
        return ThunderNative.isCameraZoomSupported();
    }

    public boolean isFrontCamera() {
        ThunderLog.release("yrtc", "isFrontCamera");
        return ThunderNative.isFrontCamera();
    }

    public boolean isLoudspeakerEnabled() {
        ThunderLog.release("yrtc", "isLoudspeakerEnabled");
        return ThunderNative.getLoudSpeakerEnabled();
    }

    public boolean isMicDenoiseEnabled() {
        boolean r0 = ThunderNative.micDenoiseEnabled();
        ThunderLog.release("yrtc", "isMicDenoiseEnabled %b", new Object[]{Boolean.valueOf(r0)});
        return r0;
    }

    public int joinRoom(byte[] r4, String r5, String r6) {
        ThunderLog.release("yrtc", "joinRoom: roomName=%s, uid=%s, token=%s", new Object[]{r5, r6, getPrintString(r4)});
        return ThunderNative.joinRoom(r4, r5, r6);
    }

    public int karaokePause() {
        ThunderLog.release("yrtc", "karaokePause");
        return ThunderNative.karaokePause();
    }

    public int karaokeResume() {
        ThunderLog.release("yrtc", "karaokeResume");
        return ThunderNative.karaokeResume();
    }

    public int karaokeSeek(long r4) {
        ThunderLog.release("yrtc", "karaokeSeek %d", new Object[]{Long.valueOf(r4)});
        return ThunderNative.karaokeSeek(r4);
    }

    public int karaokeStart(ThunderAudioKaraokeEventHandler r3) {
        ThunderLog.release("yrtc", "karaokeStart");
        if (r3 == null) goto L6;
        mRtcAudioKaraokeEventHandler = r3;
    L6:
        return ThunderNative.karaokeStart();
    }

    public int karaokeStop() {
        ThunderLog.release("yrtc", "karaokeStop");
        if (mRtcAudioKaraokeEventHandler == null) goto L6;
        mRtcAudioKaraokeEventHandler = null;
    L6:
        return ThunderNative.karaokeStop();
    }

    public int leaveRoom() {
        this.mAudioUidPositionUpdateTime.clear();
        ThunderLog.release("yrtc", "leaveRoom");
        return ThunderNative.leaveRoom();
    }

    public int openKaraokeAccompanyFiles(String r4, String r5) {
        ThunderLog.release("yrtc", "openKaraokeAccompanyFiles: accompanyFile=%s, mixerFile=%s", new Object[]{getPrintString(r4), getPrintString(r5)});
        return ThunderNative.openKaraokeAccompanyFiles(r4, r5);
    }

    public int openMicCapture() {
        ThunderLog.release("yrtc", "openMicCapture");
        return ThunderNative.initStartCapture();
    }

    public int pushCustomAudioFrame(byte[] r2, long r3) {
        if (r2 != null) goto L4;
        return -13;
    L4:
        if (r2.length != 0) goto L7;
        return -13;
    L7:
        return ThunderNative.pushCustomAudioFrame(r2, r3);
    }

    public int registerAudioEncodedFrameObserver(IAudioEncodedFrameObserver r3) {
        ThunderLog.release("yrtc", "registerAudioEncodedFrameObserver " + r3);
        return ThunderNative.registerAudioEncodedFrameObserver(r3);
    }

    public int registerAudioFrameObserver(IAudioFrameObserver r3) {
        ThunderLog.release("yrtc", "registerAudioFrameObserver " + r3);
        ThunderNative.registerAudioFrameObserver(r3);
        return 0;
    }

    public int registerAudioFrameObserverExtra(IThunderAudioFrameObserver r3) {
        ThunderLog.release("yrtc", "registerAudioFrameObserverExtra " + r3);
        ThunderNative.registerAudioFrameObserverExtra(r3);
        return 0;
    }

    public int registerVideoCaptureFrameDataObserver(IVideoCaptureFrameObserver r3) {
        ThunderLog.release("yrtc", "registerVideoCaptureFrameObserver");
        if (mIsLoadVideo == true) goto L7;
        return -7;
    L7:
        return g.c().a(r3);
    }

    public int registerVideoCaptureFrameObserver(IVideoCaptureObserver r3) {
        ThunderLog.release("yrtc", "registerVideoCaptureFrameObserver");
        if (mIsLoadVideo == true) goto L7;
        return -7;
    L7:
        return g.c().b(r3);
    }

    public int registerVideoCaptureTextureObserver(IGPUProcess r3) {
        ThunderLog.release("yrtc", "registerVideoCaptureTextureObserver");
        b.c().h(r3);
        return 0;
    }

    public int registerVideoDecodeFrameObserver(String r4, IVideoDecodeObserver r5) {
        ThunderLog.release("yrtc", "registerVideoDecodeFrameObserver uid %s, %s", new Object[]{r4, r5});
        return ThunderNative.setVideoFrameObserver(r4, r5);
    }

    public int removeLiveTranscodingTask(String r4) {
        ThunderLog.release("yrtc", "removeLiveTranscodingTask taskId %s", new Object[]{r4});
        return ThunderNative.removeLiveTranscodingTask(r4);
    }

    public int removePublishOriginStreamUrl(String r5) {
        ThunderLog.release("yrtc", "removePublishOriginStreamUrl %s", new Object[]{r5});
        return ThunderNative.updatePublishOriginStreamUrl(false, r5);
    }

    public int removePublishTranscodingStreamUrl(String r5, String r6) {
        ThunderLog.release("yrtc", "removePublishTranscodingStreamUrl taskId %s, url %s", new Object[]{r5, r6});
        return ThunderNative.updatePublishTranscodingStreamUrl(r5, false, r6);
    }

    public int removeSubscribe(String r5, String r6) {
        ThunderLog.release("yrtc", "removeSubscribe roomId %s, uid %s", new Object[]{r5, r6});
        return ThunderNative.subscribeUser(false, r5, r6);
    }

    public int sendAudioMediaExtraInfo(ByteBuffer r4, int r5) {
        if (r4 != null) goto L8;
        String r6 = "sendAudioMediaExtraInfo: data is null";
    L5:
        ThunderLog.release("yrtc", r6);
        return -13;
    L8:
        if (r4.remaining() >= r5) goto L10;
        r6 = "sendAudioMediaExtraInfo: dataLen large than data.remaining()";
        goto L5
    L10:
        byte[] r0 = new byte[r5];
        r4.get(r0, 0, r5);
        return ThunderNative.sendAudioMediaExtraInfo(r0);
    }

    public int sendMediaExtraInfo(ByteBuffer r6, int r7) {
        int r0 = s_sendMediaExtraInfoCount;
        if ((r0 % CrashConfig.DEFAULT_MAX_NO_OF_LINES) != 0) goto L5;
        ThunderLog.release("yrtc", "sendMediaExtraInfo count: %d", new Object[]{Integer.valueOf(r0)});
    L5:
        s_sendMediaExtraInfoCount++;
        if (r6 != null) goto L11;
        String r8 = "sendMediaExtraInfo: data is null";
    L8:
        ThunderLog.release("yrtc", r8);
        return -13;
    L11:
        if (r6.remaining() >= r7) goto L13;
        r8 = "sendMediaExtraInfo: dataLen large than data.remaining()";
        goto L8
    L13:
        byte[] r1 = new byte[r7];
        r6.get(r1, 0, r7);
        return ThunderNative.sendMediaExtraInfo(-1, r1);
    }

    public int sendUserAppMsgData(byte[] r5) {
        if (r5 != null) goto L5;
    L9:
        ThunderLog.release("yrtc", "sendUserAppMsgData: msgData is null or length is 0");
        return -13;
    L5:
        if (r5.length == 0) goto L9;
        ThunderLog.release("yrtc", "sendUserAppMsgData %s", new Object[]{new String(r5)});
        return ThunderNative.sendUserAppMsgData(r5);
    }

    public int setAIParameter(String r4) {
        ThunderLog.release("yrtc", "setAIParameter [%s]", new Object[]{r4});
        return ThunderNative.setAIParameter(r4);
    }

    public int setArea(int r4) {
        ThunderLog.release("yrtc", "setArea: area=%d", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.setAreaType(r4);
    }

    public int setAudioCapture3ADataCallbackIntervalMs(int r4) {
        ThunderLog.release("yrtc", "setAudioCapture3ADataCallbackIntervalMs  %d", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.setAudioCapture3ADataCallbackIntervalMs(r4);
    }

    public int setAudioConfig(int r4, int r5, int r6) {
        ThunderLog.release("yrtc", "setAudioConfig: profile=%d, commutMode=%d, scenarioMode=%d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6)});
        return ThunderNative.setAudioConfig(r4, r5, r6);
    }

    public void setAudioPlaySpectrumInfo(int r4, int r5) {
        ThunderLog.release("yrtc", "setAudioPlaySpectrumInfo %d, %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)});
        ThunderNative.setAudioPlaySpectrumInfo(r4, r5);
    }

    public int setAudioReceiveRange(float r4) {
        ThunderLog.release("yrtc", "setAudioReceiveRange: range=%f", new Object[]{Float.valueOf(r4)});
        return ThunderNative.setAudioReceiveRange(r4);
    }

    public int setAudioSourceType(int r4) {
        ThunderLog.release("yrtc", "setAudioSourceType: mode %d", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.setAudioPublishMode(r4);
    }

    public int setAudioSourceTypeEx(int r4) {
        ThunderLog.release("yrtc", "setAudioSourceTypeEx: mode %d", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.setAudioPublishModeEx(r4);
    }

    public int setAudioVolumeIndication(int r4, int r5, int r6, int r7) {
        ThunderLog.release("yrtc", "setAudioVolumeIndication: interval=%d,moreThanThd=%d, lessThanThd=%d, smooth=%d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6), Integer.valueOf(r7)});
        return ThunderNative.setPlayVolumeInterval(r4, r5, r6, r7);
    }

    public int setCameraAutoFocusFaceModeEnabled(boolean r4) {
        ThunderLog.release("yrtc", "setCameraAutoFocusFaceModeEnabled %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.setCameraAutoFocusFaceModeEnabled(r4);
    }

    public int setCameraExposurePosition(float r3, float r4) {
        ThunderLog.release("yrtc", "setCameraExposurePosition");
        return ThunderNative.setCameraExposurePosition(r3, r4);
    }

    public int setCameraFocusPositionInPreview(float r3, float r4) {
        ThunderLog.release("yrtc", "setCameraFocusPositionInPreview");
        return ThunderNative.setCameraFocusPosition(r3, r4);
    }

    public int setCameraTorchOn(boolean r4) {
        ThunderLog.release("yrtc", "setCameraTorchOn %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.setCameraTorchOn(r4);
    }

    public int setCameraZoomFactor(float r1) {
        return ThunderNative.setCameraZoomFactor(r1);
    }

    public int setCaptureReplaceImage(Bitmap r3) {
        ThunderLog.release("yrtc", "setCaptureReplaceImage");
        return ThunderNative.setCaptureReplaceImage(r3);
    }

    public int setCompressorParam(ThunderRtcConstant.CompressorParam r7) {
        ThunderLog.release("yrtc", "setCompressorParam");
        if (r7 != null) goto L7;
        return -13;
    L7:
        return ThunderNative.setCompressorParam(r7.mThreshold, r7.mMakeupGain, r7.mRatio, r7.mKnee, r7.mReleaseTime, r7.mAttackTime);
    }

    public int setCustomAudioSource(boolean r4, int r5, int r6) {
        ThunderLog.release("yrtc", "setCustomAudioSource enable %b, sampleRate %d, channel %d", new Object[]{Boolean.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6)});
        return ThunderNative.setCustomAudioSource(r4, r5, r6);
    }

    public int setCustomVideoSource(ThunderCustomVideoSource r4) {
        ThunderLog.release("yrtc", "setCustomVideoSource");
        if (ThunderNative.getUserRole() == 1) goto L6;
        ThunderLog.warn("yrtc", "setCustomVideoSource not anchor");
        return -31;
    L6:
        if (r4 == null) goto L24;
        if ((r4 instanceof ThunderDefaultCamera) == true) goto L24;
        if ((r4 instanceof ScreenRecordSource) == true) goto L13;
        a r0 = this.mExternalVideoSource;
        if (r0 != null) goto L17;
    L18:
        a r1 = new a(r4);
        this.mExternalVideoSource = r1;
        if ((r4 instanceof ThunderExternalVideoSource) == false) goto L22;
        r1.b(((ThunderExternalVideoSource) r4).getThunderVideoBufferType());
    L22:
        return ThunderNative.attachVideoCapture(this.mExternalVideoSource, 2);
    L17:
        if (r0.equals(r4) == true) goto L22;
    L13:
        return ThunderNative.attachVideoCapture(((ScreenRecordSource) r4).mScreenCapture, 1);
    L24:
        if (r4 == null) goto L28;
        return ThunderNative.attachVideoCapture(r4, 0);
    L28:
        return ThunderNative.attachVideoCapture(mPublisher.getDefaluteCamera(), 0);
    }

    public int setDefaultRemoteVideoStreamType(int r3) {
        ThunderLog.release("yrtc", "setDefaultRemoteVideoStreamType  type:" + r3);
        return ThunderNative.setDefaultRemoteVideoStreamType(r3);
    }

    public int setEarMonitoringVolume(int r4) {
        ThunderLog.release("yrtc", "setEarMonitoringVolume: %d", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.setEarMonitoringVolume(r4);
    }

    public int setEnableCompressor(boolean r4) {
        ThunderLog.release("yrtc", "setEnableCompressor %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableCompressor(r4);
    }

    public int setEnableEqualizer(boolean r4) {
        ThunderLog.release("yrtc", "setEnableEqualizer %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableEqualizer(r4);
    }

    public int setEnableInEarMonitor(boolean r4) {
        ThunderLog.release("yrtc", "setEnableInEarMonitor: %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableInEarMonitor(r4);
    }

    public int setEnableLimiter(boolean r4) {
        ThunderLog.release("yrtc", "setEnableLimiter %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableLimiter(r4);
    }

    public int setEnableReverb(boolean r4) {
        ThunderLog.release("yrtc", "setEnableReverb %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.enableReverb(r4);
    }

    public int setEqGains(int[] r3) {
        ThunderLog.release("yrtc", "setEqGains");
        if (r3 != null) goto L7;
        return -13;
    L7:
        return ThunderNative.setGqGains(r3);
    }

    public int setEqGainsParam(float[] r3) {
        ThunderLog.release("yrtc", "setEqGainsParam");
        if (r3 != null) goto L7;
        return -13;
    L7:
        return ThunderNative.setEqGainsParam(r3);
    }

    public void setExternalAudioProcessor(long r3) {
        ThunderLog.release("yrtc", "setExternalAudioProcessor");
        ThunderNative.setExternalAudioProcessor(r3);
    }

    public int setKaraokeFilePlayVolume(int r4) {
        ThunderLog.release("yrtc", "setKaraokeFilePlayVolume %d", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.setKaraokeFilePlayVolume(r4);
    }

    public int setKaraokeLineInfoFile(String r4) {
        ThunderLog.release("yrtc", "setKaraokeLineInfoFile %s", new Object[]{getPrintString(r4)});
        return ThunderNative.setKaraokeLineInfoFile(r4);
    }

    public int setKaraokeScoreTimeRangeFile(String r4) {
        ThunderLog.release("yrtc", "setKaraokeScoreTimeRangeFile %s", new Object[]{getPrintString(r4)});
        return ThunderNative.setKaraokeScoreTimeRangeFile(r4);
    }

    public int setLimiterParam(ThunderRtcConstant.LimterParam r10) {
        ThunderLog.release("yrtc", "setLimiterParam");
        if (r10 != null) goto L7;
        return -13;
    L7:
        return ThunderNative.setLimiterParameter(r10.fCeiling, r10.fThreshold, r10.fPreGain, r10.fRelease, r10.fAttack, r10.fLookahead, r10.fLookaheadRatio, r10.fRMS, r10.fStLink);
    }

    public int setLiveTranscodingTask(String r4, LiveTranscoding r5) {
        ThunderLog.release("yrtc", "setLiveTranscodingTask taskId %s", new Object[]{r4});
        return ThunderNative.setLiveTranscodingTask(r4, r5);
    }

    public int setLocalCanvasScaleMode(int r4) {
        ThunderLog.release("yrtc", "setLocalCanvasScaleMode mode: %d", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.setLocalVideoCanvasMode(r4);
    }

    public int setLocalVideoCanvas(ThunderVideoCanvas r5) {
        if (r5 != null) goto L6;
        ThunderLog.release("yrtc", "setLocalVideoCanvas null canvas");
        return -13;
    L6:
        ThunderLog.release("yrtc", "setLocalVideoCanvas view:%s, renderMode:%d, uid:%s, seatIndex:%d", new Object[]{getPrintString(r5.mView), Integer.valueOf(r5.mRenderMode), r5.mUid, Integer.valueOf(r5.mSeatIndex)});
        return ThunderNative.setLocalVideoCanvas(r5.mView, r5.mRenderMode);
    }

    public int setLocalVideoMirrorMode(int r4) {
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("yrtc", "setLocalVideoMirrorMode %d", new Object[]{Integer.valueOf(r4)});
    L6:
        return ThunderNative.setLocalVideoMirrorMode(r4);
    }

    public int setLoudSpeakerVolume(int r4) {
        ThunderLog.release("yrtc", "setSpeakerphoneVolume: %d", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.setSpeakerVolume(r4);
    }

    public int setMediaExtraInfoCallback(IThunderMediaExtraInfoCallback r4) {
        ThunderLog.release("yrtc", "setMediaExtraInfoCallback");
        mThunderMediaExtraInfoCallback = r4;
        if (r4 != null) goto L5;
        String r5 = "null";
    L6:
        ThunderNative.makeBehaviorEvent("sdk_api", "setMediaExtraInfoCallback", r5, 2);
        return 0;
    L5:
        r5 = "not null";
        goto L6
    }

    public int setMediaMode(int r4) {
        ThunderLog.release("yrtc", "setMediaMode: mode=%d ", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.setMediaMode(r4);
    }

    public int setMicVolume(int r4) {
        ThunderLog.release("yrtc", "setMicVolume: %d", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.setMicVolume(r4);
    }

    public int setMixedAudioFrameParameters(int r4, int r5, int r6) {
        ThunderLog.release("yrtc", "setMixedAudioFrameParameters sampleRate %d, channel %d, samplesPerCall %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6)});
        return ThunderNative.setMixedAudioFrameParameters(r4, r5, r6);
    }

    public int setMultiVideoViewLayout(ThunderMultiVideoViewParam r5) {
        if (r5 == null) goto L6;
        ThunderLog.release("yrtc", "setMultiVideoViewLayout mViewId:%d, view:%s, BitMap:%s, coordinate:%s", new Object[]{Integer.valueOf(r5.mViewId), getPrintString(r5.mView), getPrintString(r5.mBgBitmap), getPrintString(r5.mBgViewPosition)});
        return ThunderNative.initMultiPlayerViewLayout(r5, r5.mViewId, r5.mView);
    L6:
        ThunderLog.release("yrtc", "setMultiVideoViewLayout null");
        return -13;
    }

    public int setParameters(String r2) {
        if (r2 != null) goto L4;
        return -13;
    L4:
        if (r2.isEmpty() == false) goto L7;
        return -13;
    L7:
        return ThunderNative.setParameters(r2);
    }

    public int setPlaybackAudioFrameParameters(int r4, int r5, int r6, int r7) {
        ThunderLog.release("yrtc", "setPlaybackAudioFrameParameters sampleRate %d, channel %d, mode %d, samplesPerCall %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6), Integer.valueOf(r7)});
        return ThunderNative.setPlaybackAudioFrameParameters(r4, r5, r6, r7);
    }

    public int setRecordBackgroundSoundVolume(int r5) {
        ThunderLog.release("yrtc", "setRecordBackgroundSoundVolume: %d", new Object[]{Integer.valueOf(r5)});
        if (Build.VERSION.SDK_INT >= 29) goto L5;
        return 0;
    L5:
        return ThunderNative.setRecordBackgroundSoundVolume(r5);
    }

    public int setRecordingAudioFrameParameters(int r4, int r5, int r6, int r7) {
        ThunderLog.release("yrtc", "setRecordingAudioFrameParameters sampleRate %d, channel %d, mode %d, samplesPerCall %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6), Integer.valueOf(r7)});
        return ThunderNative.setRecordingAudioFrameParameters(r4, r5, r6, r7);
    }

    public int setRemoteAudioStreamsVolume(String r4, int r5) {
        ThunderLog.release("yrtc", "setRemoteAudioStreamsVolume: uid=%s, volume=%d", new Object[]{getPrintString(r4), Integer.valueOf(r5)});
        return ThunderNative.setRemoteAudioStreamVolume(r4, r5);
    }

    public int setRemoteCanvasMode(String r4, int r5, int r6) {
        ThunderLog.release("yrtc", "setRemoteCanvasMode uid: %s, renderMode: %d, mirrorMode: %d", new Object[]{r4, Integer.valueOf(r5), Integer.valueOf(r6)});
        return ThunderNative.setRemoteVideoCanvasMode(r4, r5, r6);
    }

    public int setRemoteCanvasScaleMode(String r5, int r6) {
        ThunderLog.release("yrtc", "setRemoteCanvasScaleMode uid: %s, mode: %d", new Object[]{r5, Integer.valueOf(r6)});
        return ThunderNative.setRemoteVideoCanvasMode(r5, r6, 0);
    }

    public int setRemotePlayType(int r4) {
        ThunderLog.release("yrtc", "setRemotePlayType %d", new Object[]{Integer.valueOf(r4)});
        return 0;
    }

    public int setRemoteUidVoicePosition(String r4, int r5, int r6) {
        ThunderLog.release("yrtc", "setRemoteUidVoicePosition: uid=%s, azimuth=%d, gain=%d", new Object[]{getPrintString(r4), Integer.valueOf(r5), Integer.valueOf(r6)});
        return ThunderNative.setRemoteUidVoicePosition(r4, r5, r6);
    }

    public int setRemoteUidVoicePositionExtra(String r4, int r5, int r6, float r7) {
        ThunderLog.release("yrtc", "setRemoteUidVoicePositionExtra: uid=%s, azimuth=%d, elevation=%d, distance=%f", new Object[]{getPrintString(r4), Integer.valueOf(r5), Integer.valueOf(r6), Float.valueOf(r7)});
        return ThunderNative.setRemoteUidVoicePositionExtra(r4, r5, r6, r7);
    }

    public int setRemoteVideoCanvas(ThunderVideoCanvas r5) {
        if (r5 != null) goto L6;
        ThunderLog.release("yrtc", "setRemoteVideoCanvas null canvas");
        return -13;
    L6:
        ThunderLog.release("yrtc", "setRemoteVideoCanvas view:%s, renderMode:%d, uid:%s, mSeatIndex:%d", new Object[]{getPrintString(r5.mView), Integer.valueOf(r5.mRenderMode), r5.mUid, Integer.valueOf(r5.mSeatIndex)});
        return ThunderNative.setRemoteVideoCanvas(r5.mView, r5.mRenderMode, r5.mUid, r5.mSeatIndex);
    }

    public int setReverbExParameter(ThunderRtcConstant.ReverbExParameter r10) {
        ThunderLog.release("yrtc", "setReverbExParameter");
        if (r10 != null) goto L7;
        return -13;
    L7:
        return ThunderNative.setReverbExParameter(r10.mRoomSize, r10.mPreDelay, r10.mReverberance, r10.mHfDamping, r10.mToneLow, r10.mToneHigh, r10.mWetGain, r10.mDryGain, r10.mStereoWidth);
    }

    @Deprecated
    public int setRoomConfig(int r5, int r6) {
        ThunderLog.release("yrtc", "setRoomConfig: config=%d roomConfig:%d", new Object[]{Integer.valueOf(r5), Integer.valueOf(r6)});
        ThunderNative.setMediaMode(r5);
        ThunderNative.setRoomMode(r6);
        return 0;
    }

    public int setRoomMode(int r4) {
        ThunderLog.release("yrtc", "setRoomMode: mode=%d ", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.setRoomMode(r4);
    }

    public int setRtcDefaultTransIdInAuto(int r3) {
        ThunderLog.release("yrtc", "setRtcDefaultTransIdInAuto defaultTransIdInAuto " + r3);
        return ThunderNative.setRtcDefaultTransIdInAuto(r3);
    }

    public void setSceneId(long r4) {
        ThunderLog.release("yrtc", "setSceneId %d", new Object[]{Long.valueOf(r4)});
        ThunderNative.setSceneId(r4);
    }

    public void setSoundEffect(int r4) {
        ThunderLog.release("yrtc", "ThunderEngine::setSoundEffect %d", new Object[]{Integer.valueOf(r4)});
        ThunderNative.setSoundEffect(r4);
    }

    public int setSubscribeVideoTransId(String r4, int r5) {
        ThunderLog.release("yrtc", "setSubscribeVideoTransId uid %s transId %d", new Object[]{r4, Integer.valueOf(r5)});
        return ThunderNative.setSubscribeVideoTransId(r4, r5);
    }

    public int setUse64bitUid(boolean r4) {
        ThunderLog.release("yrtc", "setUse64bitUid %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.setUse64bitUid(r4);
    }

    public int setVideoCaptureOrientation(int r4) {
        ThunderLog.release("yrtc", "setVideoCaptureOrientation orientation %d", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.setOrientation(r4);
    }

    public int setVideoEncoderConfig(ThunderVideoEncoderConfiguration r5) {
        if (r5 != null) goto L6;
        ThunderLog.release("yrtc", "setVideoEncoderConfig null params");
        return -13;
    L6:
        ThunderLog.release("yrtc", "setVideoEncoderConfig, playType %d, publishMode %d", new Object[]{Integer.valueOf(r5.playType), Integer.valueOf(r5.publishMode)});
        return ThunderNative.setVideoEncoderConfig(r5);
    }

    public int setVideoEncoderParameters(ThunderVideoEncoderParam r5, List<ThunderRtcVideoTransParam> r6) {
        if (r5 != null) goto L7;
        if (r6 != null) goto L7;
        return -13;
    L7:
        if (r6 == null) goto L15;
        Iterator<ThunderRtcVideoTransParam> r2 = r6.iterator();
    L10:
        if (r2.hasNext() == false) goto L15;
        if (r2.next() != null) goto L10;
        ThunderLog.release("yrtc", "setVideoEncoderParameters null param");
        return -13;
    L15:
        ThunderLog.release("yrtc", "setVideoEncoderParameters encodeParam " + r5 + " videoTransParam " + r6);
        return ThunderNative.setVideoEncoderParameters(r5, r6);
    }

    public int setVideoWatermark(ThunderBoltImage r5) {
        if (r5 == null) goto L17;
        int r1 = r5.height;
        if (r1 <= 0) goto L15;
        int r2 = r5.width;
        if (r2 <= 0) goto L15;
        if (r2 > 1920) goto L15;
        if (r1 > 1920) goto L15;
        if (r5.x < 0) goto L15;
        if (r5.y >= 0) goto L17;
    L15:
        ThunderLog.release("yrtc", "setVideoWatermark invalid params, x %d, y %d, w %d, h %d ", new Object[]{Integer.valueOf(r5.x), Integer.valueOf(r5.y), Integer.valueOf(r5.width), Integer.valueOf(r5.height)});
        return -13;
    L17:
        ThunderLog.release("yrtc", "setVideoWatermark");
        return ThunderNative.setPubWatermark(r5);
    }

    public int setVoiceChangeParam(ThunderRtcConstant.VoiceChangeParam r21) {
        ThunderLog.release("yrtc", "setVoiceChangeParam");
        if (r21 != null) goto L7;
        return -13;
    L7:
        return ThunderNative.setVoiceChangeParam(r21.bPitchFormantShiftOn, r21.fPitchSmoothRatio, r21.fPitchSimitone, r21.fFormantSimitone, r21.bHarmonicsOn, r21.fHarmonicShift, r21.fHarmonicRatio, r21.bSoundTouchOn, r21.fSoundTouchsimitone, r21.bTremoloOn, r21.fTremoloSeepd, r21.fTremoloDepth, r21.bPhaserOn, r21.fPhaserFreq, r21.bEchoOn, r21.fEchoDelay, r21.fEchoDecay, r21.iEchoNumLoop);
    }

    public void setVoiceChanger(int r4) {
        ThunderLog.release("yrtc", "ThunderEngine::setVoiceChanger %d", new Object[]{Integer.valueOf(r4)});
        ThunderNative.setVoiceChanger(r4);
    }

    public int setVoicePitch(float r4) {
        ThunderLog.release("yrtc", "setVoicePitch %f", new Object[]{Float.valueOf(r4)});
        return ThunderNative.setVoicePitch(r4);
    }

    public int setkaraokePitchTolerate(float r4, float r5) {
        ThunderLog.release("yrtc", "setkaraokePitchTolerate %f %f", new Object[]{Float.valueOf(r4), Float.valueOf(r5)});
        return ThunderNative.setkaraokePitchTolerate(r4, r5);
    }

    public int startAudioRecord(String r4, int r5, int r6, int r7) {
        ThunderLog.release("yrtc", "startAudioRecord: fileName=%s, saverMode=%d, sampleRate=%d, quality=%d", new Object[]{getPrintString(r4), Integer.valueOf(r5), Integer.valueOf(r6), Integer.valueOf(r7)});
        if (r4.isEmpty() == false) goto L7;
        return -13;
    L7:
        return ThunderNative.startAudioRecord(r4, r5, r6, r7);
    }

    public boolean startAudioSaver(String r5, int r6, int r7) {
        ThunderLog.release("yrtc", "startAudioSaver: fileName=%s, saverMode=%d, fileMode=%d", new Object[]{getPrintString(r5), Integer.valueOf(r6), Integer.valueOf(r7)});
        if (r5.isEmpty() == false) goto L6;
        return false;
    L6:
        return ThunderNative.startAudioSaver(r5, r6, r7);
    }

    public int startInputDeviceTest() {
        ThunderLog.release("yrtc", "startInputDeviceTest");
        return ThunderNative.startInputDeviceTest();
    }

    public int startLocalVideoPreview() {
        ThunderLog.release("yrtc", "startLocalVideoPreview");
        return ThunderNative.startLocalVideoPreview(true);
    }

    public int startOutputDeviceTest(String r3) {
        ThunderLog.release("yrtc", "startOutputDeviceTest");
        return ThunderNative.startOutputDeviceTest(r3);
    }

    @Deprecated
    public int startRecordBackgroundSound(MediaProjection r3) {
        ThunderLog.release("yrtc", "startRecordBackgroundSound ");
        if (Build.VERSION.SDK_INT >= 29) goto L5;
        return -14;
    L5:
        return ThunderNative.startRecordBackgroundSound(r3);
    }

    public int startVideoPreview() {
        ThunderLog.release("yrtc", "startVideoPreview");
        return ThunderNative.startPreview(true);
    }

    public int stopAllRemoteAudioStreams(boolean r5) {
        ThunderLog.release("yrtc", "stopAllRemoteAudioStreams: %b", new Object[]{Boolean.valueOf(r5)});
        return ThunderNative.stopAllRemoteStreams(false, r5);
    }

    public int stopAllRemoteVideoStreams(boolean r5) {
        ThunderLog.release("yrtc", "stopAllRemoteVideoStreams  stop: %b", new Object[]{Boolean.valueOf(r5)});
        return ThunderNative.stopAllRemoteStreams(true, r5);
    }

    public int stopAudioRecord() {
        ThunderLog.release("yrtc", "stopAudioRecord");
        return ThunderNative.stopAudioRecord();
    }

    public boolean stopAudioSaver() {
        ThunderLog.release("yrtc", "stopAudioSaver");
        return ThunderNative.stopAudioSaver();
    }

    public int stopInputDeviceTest() {
        ThunderLog.release("yrtc", "stopInputDeviceTest");
        return ThunderNative.stopInputDeviceTest();
    }

    public int stopLocalAudioStream(boolean r5) {
        ThunderLog.release("yrtc", "stopLocalAudioStream: %b", new Object[]{Boolean.valueOf(r5)});
        return ThunderNative.startPublishAudio(!r5);
    }

    public int stopLocalAudioStreamEx(boolean r5, boolean r6) {
        ThunderLog.release("yrtc", "stopLocalFileAudioStream: %b disableMicCapture: %b", new Object[]{Boolean.valueOf(r5), Boolean.valueOf(r6)});
        boolean r7 = !r5;
        if (r6 == false) goto L7;
        return ThunderNative.startPublishFileAudio(r7);
    L7:
        return ThunderNative.startPublishAudio(r7);
    }

    public int stopLocalVideoPreview() {
        ThunderLog.release("yrtc", "stopLocalVideoPreview");
        return ThunderNative.startLocalVideoPreview(false);
    }

    public int stopLocalVideoStream(boolean r6) {
        ThunderLog.release("yrtc", "stopLocalVideoStream: %b", new Object[]{Boolean.valueOf(r6)});
        if (r6 == true) goto L5;
        int r7 = ThunderNative.startVideoEncode(true);
        if (r7 == 0) goto L9;
        return r7;
    L9:
        int r8 = ThunderNative.startPushVideoStream(true);
        if (r8 == 0) goto L12;
        ThunderNative.startVideoEncode(false);
    L12:
        return r8;
    L5:
        return ThunderNative.startVideoEncode(false) | ThunderNative.startPushVideoStream(false);
    }

    public int stopOutputDeviceTest() {
        ThunderLog.release("yrtc", "stopOutputDeviceTest");
        return ThunderNative.stopOutputDeviceTest();
    }

    @Deprecated
    public int stopRecordBackgroundSound() {
        ThunderLog.release("yrtc", "stopRecordBackgroundSound");
        if (Build.VERSION.SDK_INT >= 29) goto L5;
        return 0;
    L5:
        return ThunderNative.stopRecordBackgroundSound();
    }

    public int stopRemoteAudioStream(String r4, boolean r5) {
        ThunderLog.release("yrtc", "stopRemoteAudioStream: uid=%s, %b", new Object[]{r4, Boolean.valueOf(r5)});
        return ThunderNative.stopRemoteAudioStream(r4, r5);
    }

    public int stopRemoteVideoStream(String r4, boolean r5) {
        ThunderLog.release("yrtc", "stopRemoteVideoStream Uid: %s, stop: %b", new Object[]{r4, Boolean.valueOf(r5)});
        return ThunderNative.stopRemoteVideoStream(r4, r5);
    }

    public int stopVideoPreview() {
        ThunderLog.release("yrtc", "stopVideoPreview");
        return ThunderNative.startPreview(false);
    }

    public int subscribeRoom(String r5) {
        ThunderLog.release("yrtc", "subscribeRoom roomId %s", new Object[]{r5});
        return ThunderNative.subscribeRoom(true, r5);
    }

    public int switchAudienceMode(int r4) {
        ThunderLog.release("yrtc", "switchAudienceMode %d", new Object[]{Integer.valueOf(r4)});
        return ThunderNative.switchAudienceMode(r4);
    }

    public int switchFrontCamera(boolean r4) {
        ThunderLog.release("yrtc", "switchFrontCamera %b", new Object[]{Boolean.valueOf(r4)});
        return ThunderNative.switchFrontCamera(r4);
    }

    public int switchUserRole(int r3) {
        ThunderLog.release("yrtc", "switchUserRole: role:" + r3);
        return ThunderNative.switchUserRole(r3);
    }

    public int syncMediaPlayingProgress(int r5) {
        ThunderLog.release("yrtc", "syncMediaPlayingProgress %d", new Object[]{Integer.valueOf(r5)});
        return (int) ThunderNative.sendAudioFilePlayerInfo(0, r5, 0);
    }

    public int unsubscribeRoom(String r5) {
        ThunderLog.release("yrtc", "unsubscribeRoom roomId %s", new Object[]{r5});
        return ThunderNative.subscribeRoom(false, r5);
    }

    public int updateAudioUidPosition(String r8, float[] r9, float[] r10) {
        if (this.mAudioUidPositionUpdateTime.containsKey(r8) == false) goto L5;
        long r3 = Long.valueOf(this.mAudioUidPositionUpdateTime.get(r8).longValue()).longValue();
    L6:
        long r5 = System.currentTimeMillis();
        if (r3 != 0) goto L9;
    L12:
        this.mAudioUidPositionUpdateTime.put(r8, Long.valueOf(r5));
        return ThunderNative.updateAudioUidPosition(r8, r9, r10);
    L9:
        if ((r5 - r3) >= 100) goto L12;
        return 0;
    L5:
        r3 = 0;
        goto L6
    }

    public int updateToken(byte[] r4) {
        ThunderLog.release("yrtc", "updateToken: %s ", new Object[]{getPrintString(r4)});
        return ThunderNative.updateToken(r4);
    }
}
