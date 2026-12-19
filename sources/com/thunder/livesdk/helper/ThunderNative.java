package com.thunder.livesdk.helper;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import com.applovin.mediation.MaxErrorCodes;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import com.thunder.livesdk.IThunderAudioFrameObserver;
import com.thunder.livesdk.IThunderCustomServiceChannel;
import com.thunder.livesdk.IThunderLogCallback;
import com.thunder.livesdk.LiveTranscoding;
import com.thunder.livesdk.ThunderAudioFilePlayer;
import com.thunder.livesdk.ThunderAudioPcmPlayer;
import com.thunder.livesdk.ThunderBoltImage;
import com.thunder.livesdk.ThunderEngine;
import com.thunder.livesdk.ThunderEventHandler;
import com.thunder.livesdk.ThunderMultiVideoViewParam;
import com.thunder.livesdk.ThunderNotification;
import com.thunder.livesdk.ThunderPublishVideoConfig;
import com.thunder.livesdk.ThunderRtcVideoTransParam;
import com.thunder.livesdk.ThunderVideoEncodeParam;
import com.thunder.livesdk.ThunderVideoEncodeParamConfiguration;
import com.thunder.livesdk.ThunderVideoEncoderConfiguration;
import com.thunder.livesdk.ThunderVideoEncoderParam;
import com.thunder.livesdk.TranscodingImage;
import com.thunder.livesdk.TranscodingText;
import com.thunder.livesdk.TranscodingTimestamp;
import com.thunder.livesdk.audio.IAudioEncodedFrameObserver;
import com.thunder.livesdk.audio.IAudioFrameObserver;
import com.thunder.livesdk.log.ThunderLog;
import com.thunder.livesdk.video.IVideoDecodeObserver;
import com.thunder.livesdk.video.ThunderPublishLowStreamVideoConfig;
import com.thunder.livesdk.video.serviceConfig.VideoConfigManager;
import com.thunder.livesdk.video.serviceConfig.VideoLiveConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderNative {
    private static Boolean isInit;
    private static int s_audioCaptureVolumeNotificationCount;
    private static int s_audioExtraInfoNotificationCount;
    private static int s_audioPlayVolumeNotificationCount;
    private static IThunderLogCallback s_logCallback;
    private static NotificationDispatcher s_notificationDispatcher;
    private static ReentrantLock s_notificationLock;
    private static int s_playRuntimeNotificationCount;
    private static int s_publishRuntimeNotificationCount;

    /* JADX INFO: renamed from: com.thunder.livesdk.helper.ThunderNative$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public interface NotificationDispatcher {
        Object[] collectNotificationHandlers();

        void registerNotificationHandler(Handler r1);

        void unregisterNotificationHandler(Handler r1);
    }

    private static class YLEAttachVideoCapture extends YLEBase {
        private int capType;
        private Object capture;

        public YLEAttachVideoCapture(Object r2, int r3) {
            super(null);
            this.event = 94;
            this.capture = r2;
            this.capType = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(ThunderNative.access$100(this.capture));
            pushInt(this.capType);
            return super.marshall();
        }
    }

    private static class YLEAudioFileEnablePublish extends YLEBase {
        private long ctx;
        private boolean enable;

        YLEAudioFileEnablePublish(long r2, boolean r4) {
            super(null);
            this.event = 46;
            this.ctx = r2;
            this.enable = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEAudioFileEventCommon extends YLEBase {
        private long ctx;

        YLEAudioFileEventCommon(int r2, long r3) {
            super(null);
            this.event = r2;
            this.ctx = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            return super.marshall();
        }
    }

    private static class YLEAudioFileOpen extends YLEBase {
        private long ctx;
        private String path;

        YLEAudioFileOpen(long r2, String r4) {
            super(null);
            this.event = 35;
            this.path = r4;
            this.ctx = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushString16(this.path);
            return super.marshall();
        }
    }

    private static class YLEAudioFileSeek extends YLEBase {
        private long ctx;
        private long timeMS;

        YLEAudioFileSeek(long r2, long r4) {
            super(null);
            this.event = 41;
            this.ctx = r2;
            this.timeMS = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushInt(this.timeMS);
            return super.marshall();
        }
    }

    private static class YLEAudioFileSelectAudioTrack extends YLEBase {
        private int audioTrack;
        private long ctx;

        YLEAudioFileSelectAudioTrack(long r2, int r4) {
            super(null);
            this.ctx = r2;
            this.audioTrack = r4;
            this.event = 54;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushInt(this.audioTrack);
            return super.marshall();
        }
    }

    private static class YLEAudioFileSetLooping extends YLEBase {
        private long ctx;
        private int cycle;

        YLEAudioFileSetLooping(long r2, int r4) {
            super(null);
            this.ctx = r2;
            this.cycle = r4;
            this.event = 60;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushInt(this.cycle);
            return super.marshall();
        }
    }

    private static class YLEAudioFileSetPlayVolume extends YLEBase {
        private long ctx;
        private int volume;

        YLEAudioFileSetPlayVolume(long r2, int r4) {
            super(null);
            this.event = 44;
            this.ctx = r2;
            this.volume = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushInt(this.volume);
            return super.marshall();
        }
    }

    private static class YLEAudioFileSetPlayerLocalVolume extends YLEBase {
        private long ctx;
        private int volume;

        YLEAudioFileSetPlayerLocalVolume(long r2, int r4) {
            super(null);
            this.event = 56;
            this.ctx = r2;
            this.volume = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushInt(this.volume);
            return super.marshall();
        }
    }

    private static class YLEAudioFileSetPlayerPublishVolume extends YLEBase {
        private long ctx;
        private int volume;

        YLEAudioFileSetPlayerPublishVolume(long r2, int r4) {
            super(null);
            this.event = 57;
            this.ctx = r2;
            this.volume = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushInt(this.volume);
            return super.marshall();
        }
    }

    private static class YLEAudioFileSetPosition extends YLEBase {
        private int azimuth;
        private long ctx;
        private float distance;
        private int elevation;

        YLEAudioFileSetPosition(long r2, int r4, int r5, float r6) {
            super(null);
            this.event = 151;
            this.ctx = r2;
            this.azimuth = r4;
            this.elevation = r5;
            this.distance = r6;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushInt(this.azimuth);
            pushInt(this.elevation);
            pushString16(String.valueOf(this.distance * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLEAudioFileSetSemitone extends YLEBase {
        private long ctx;
        private float val;

        YLEAudioFileSetSemitone(long r2, float r4) {
            super(null);
            this.event = 45;
            this.ctx = r2;
            this.val = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushString16(String.valueOf(this.val * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLEAudioFileSetTempo extends YLEBase {
        private long ctx;
        private float val;

        YLEAudioFileSetTempo(long r2, float r4) {
            super(null);
            this.event = 150;
            this.ctx = r2;
            this.val = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushInt((int) (this.val * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLEAudioPcmPlayerOpen extends YLEBase {
        private int channels;
        private long ctx;
        private String path;
        private int sampleRate;

        YLEAudioPcmPlayerOpen(long r2, String r4, int r5, int r6) {
            super(null);
            this.event = 219;
            this.path = r4;
            this.ctx = r2;
            this.sampleRate = r5;
            this.channels = r6;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushString16(this.path);
            pushInt(this.sampleRate);
            pushInt(this.channels);
            return super.marshall();
        }
    }

    private static class YLEAudioPcmSetTotalTime extends YLEBase {
        private long ctx;
        private long timeMS;

        YLEAudioPcmSetTotalTime(long r2, long r4) {
            super(null);
            this.event = 220;
            this.ctx = r2;
            this.timeMS = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushInt(this.timeMS);
            return super.marshall();
        }
    }

    private static class YLEAudioSetExternalProcessor extends YLEBase {
        private long eap;

        YLEAudioSetExternalProcessor(long r2) {
            super(null);
            this.event = 47;
            this.eap = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.eap);
            return super.marshall();
        }
    }

    private static class YLEBase extends a {
        int event;

        private YLEBase() {
        }

        /* synthetic */ YLEBase(AnonymousClass1 r1) {
            this();
        }

        int event() {
            return this.event;
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEChangeRemoteVideoStreamType extends YLEBase {
        private int type;
        private String uid;

        public YLEChangeRemoteVideoStreamType(String r2, int r3) {
            super(null);
            this.event = 130;
            this.uid = r2;
            this.type = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.uid);
            pushInt(this.type);
            return super.marshall();
        }
    }

    public static class YLEChangeScreenLiveMode extends YLEBase {
        private boolean bPicMode;
        private Object bitmap;

        public YLEChangeScreenLiveMode(boolean r2, Object r3) {
            super(null);
            this.event = 26;
            this.bPicMode = r2;
            this.bitmap = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bPicMode));
            pushInt64(ThunderNative.access$100(this.bitmap));
            return super.marshall();
        }
    }

    private static class YLECreateAudioFilePlayer extends YLEBase {
        private Object obj;

        YLECreateAudioFilePlayer(Object r2) {
            super(null);
            this.event = 50;
            this.obj = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(ThunderNative.access$100(this.obj));
            return super.marshall();
        }
    }

    private static class YLECreateAudioPcmPlayer extends YLEBase {
        private Object obj;

        YLECreateAudioPcmPlayer(Object r2) {
            super(null);
            this.event = 218;
            this.obj = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(ThunderNative.access$100(this.obj));
            return super.marshall();
        }
    }

    private static class YLEEnableAIDenoise extends YLEBase {
        private boolean enable;

        YLEEnableAIDenoise(boolean r2) {
            super(null);
            this.event = 153;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableAudioAGC extends YLEBase {
        private boolean enable;

        YLEEnableAudioAGC(boolean r2) {
            super(null);
            this.event = 147;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableAudioDataIndication extends YLEBase {
        private boolean enable;

        YLEEnableAudioDataIndication(boolean r2) {
            super(null);
            this.event = 49;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableAudioFileVolumeCallback extends YLEBase {
        private long ctx;
        private boolean enable;
        private int interval;

        YLEEnableAudioFileVolumeCallback(long r2, boolean r4, int r5) {
            super(null);
            this.event = 53;
            this.ctx = r2;
            this.enable = r4;
            this.interval = r5;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.ctx);
            pushBool(Boolean.valueOf(this.enable));
            pushInt(this.interval);
            return super.marshall();
        }
    }

    private static class YLEEnableAudioPlaySpectrum extends YLEBase {
        private boolean enable;

        YLEEnableAudioPlaySpectrum(boolean r2) {
            super(null);
            this.event = 112;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableCapture3ADataCallBack extends YLEBase {
        private boolean aecQuality;
        private boolean enable;
        private int room;
        private int sampleRate;

        YLEEnableCapture3ADataCallBack(boolean r2, int r3, int r4, boolean r5) {
            super(null);
            this.event = 160;
            this.enable = r2;
            this.sampleRate = r3;
            this.room = r4;
            this.aecQuality = r5;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            pushInt(this.sampleRate);
            pushInt(this.room);
            pushBool(Boolean.valueOf(this.aecQuality));
            return super.marshall();
        }
    }

    private static class YLEEnableCapturePcmDataCallBack extends YLEBase {
        private boolean enable;
        private int room;
        private int sampleRate;

        YLEEnableCapturePcmDataCallBack(boolean r2, int r3, int r4) {
            super(null);
            this.event = 48;
            this.enable = r2;
            this.sampleRate = r3;
            this.room = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            pushInt(this.sampleRate);
            pushInt(this.room);
            return super.marshall();
        }
    }

    private static class YLEEnableCompressor extends YLEBase {
        private boolean enable;

        YLEEnableCompressor(boolean r2) {
            super(null);
            this.event = LocationRequest.PRIORITY_LOW_POWER;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableEchoDetector extends YLEBase {
        private boolean enable;

        YLEEnableEchoDetector(boolean r2) {
            super(null);
            this.event = 135;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableEqualizer extends YLEBase {
        private boolean enable;

        YLEEnableEqualizer(boolean r2) {
            super(null);
            this.event = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableHowlingDetector extends YLEBase {
        private boolean enable;

        YLEEnableHowlingDetector(boolean r2) {
            super(null);
            this.event = 126;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableKaraokeAccompanyPublish extends YLEBase {
        private boolean enable;

        YLEEnableKaraokeAccompanyPublish(boolean r2) {
            super(null);
            this.event = 243;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableKaraokeMixFilePlay extends YLEBase {
        private boolean enableMix;

        YLEEnableKaraokeMixFilePlay(boolean r2) {
            super(null);
            this.event = 240;
            this.enableMix = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enableMix));
            return super.marshall();
        }
    }

    private static class YLEEnableKaraokeScore extends YLEBase {
        private boolean enable;

        YLEEnableKaraokeScore(boolean r2) {
            super(null);
            this.event = 242;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableKaraokeVolumeNotify extends YLEBase {
        private boolean enable;
        private int interval;

        YLEEnableKaraokeVolumeNotify(boolean r2, int r3) {
            super(null);
            this.event = 241;
            this.enable = r2;
            this.interval = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            pushInt(this.interval);
            return super.marshall();
        }
    }

    private static class YLEEnableLimiter extends YLEBase {
        private boolean enable;

        YLEEnableLimiter(boolean r2) {
            super(null);
            this.event = 119;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableLocalDualStreamMode extends YLEBase {
        private boolean enbaled;

        public YLEEnableLocalDualStreamMode(boolean r2) {
            super(null);
            this.event = TJ.FLAG_FORCESSE3;
            this.enbaled = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enbaled));
            return super.marshall();
        }
    }

    private static class YLEEnableLocalSpeakingDetector extends YLEBase {
        private boolean enable;

        YLEEnableLocalSpeakingDetector(boolean r2) {
            super(null);
            this.event = 154;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableLogCallback extends YLEBase {
        private boolean bCallback;

        public YLEEnableLogCallback(boolean r2) {
            super(null);
            this.event = 70;
            this.bCallback = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bCallback));
            return super.marshall();
        }
    }

    private static class YLEEnableLoudSpeaker extends YLEBase {
        private boolean bEnable;

        public YLEEnableLoudSpeaker(boolean r2) {
            super(null);
            this.event = 99;
            this.bEnable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bEnable));
            return super.marshall();
        }
    }

    private static class YLEEnableMicDenoise extends YLEBase {
        private boolean enable;

        YLEEnableMicDenoise(boolean r2) {
            super(null);
            this.event = 137;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableMixVideoExtraInfo extends YLEBase {
        private boolean enable;

        YLEEnableMixVideoExtraInfo(boolean r2) {
            super(null);
            this.event = 64;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableRenderPcmDataCallBack extends YLEBase {
        private boolean enable;
        private int room;
        private int sampleRate;

        YLEEnableRenderPcmDataCallBack(boolean r2, int r3, int r4) {
            super(null);
            this.event = 52;
            this.enable = r2;
            this.sampleRate = r3;
            this.room = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            pushInt(this.sampleRate);
            pushInt(this.room);
            return super.marshall();
        }
    }

    private static class YLEEnableReverb extends YLEBase {
        private boolean enable;

        YLEEnableReverb(boolean r2) {
            super(null);
            this.event = 106;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableVideoPublishBufferProcess extends YLEBase {
        private boolean bBufferMode;

        YLEEnableVideoPublishBufferProcess(boolean r2) {
            super(null);
            this.event = 182;
            this.bBufferMode = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bBufferMode));
            return super.marshall();
        }
    }

    private static class YLEEnableVoicePosition extends YLEBase {
        private boolean enable;

        YLEEnableVoicePosition(boolean r2) {
            super(null);
            this.event = 114;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnableWebSdkCompatibility extends YLEBase {
        private boolean enable;

        YLEEnableWebSdkCompatibility(boolean r2) {
            super(null);
            this.event = 19;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEEnterBackground extends YLEBase {
        private int reverse;

        YLEEnterBackground() {
            super(null);
            this.event = 98;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.reverse);
            return super.marshall();
        }
    }

    private static class YLEEnterForeground extends YLEBase {
        private int reverse;

        YLEEnterForeground() {
            super(null);
            this.event = 97;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.reverse);
            return super.marshall();
        }
    }

    private static class YLEGetAbroadNetWorkStrategy extends YLEBase {
        YLEGetAbroadNetWorkStrategy() {
            super(null);
            this.event = 180;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEGetAppCpuSupportMode extends YLEBase {
        YLEGetAppCpuSupportMode() {
            super(null);
            this.event = 118;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEGetBeautifyLevel extends YLEBase {
        YLEGetBeautifyLevel() {
            super(null);
            this.event = 34;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEGetCameraMaxZoomFactor extends YLEBase {
        public YLEGetCameraMaxZoomFactor() {
            super(null);
            this.event = 206;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEGetConnectionStatus extends YLEBase {
        YLEGetConnectionStatus() {
            super(null);
            this.event = 124;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEGetH264SupportMode extends YLEBase {
        YLEGetH264SupportMode() {
            super(null);
            this.event = 20;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEGetH265SupportMode extends YLEBase {
        YLEGetH265SupportMode() {
            super(null);
            this.event = 18;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEGetHardDecodeRenderMode extends YLEBase {
        YLEGetHardDecodeRenderMode() {
            super(null);
            this.event = 181;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEGetLoudSpeakerEnabled extends YLEBase {
        private int reverse;

        YLEGetLoudSpeakerEnabled() {
            super(null);
            this.event = 100;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.reverse);
            return super.marshall();
        }
    }

    private static class YLEGetOrientation extends YLEBase {
        YLEGetOrientation() {
            super(null);
            this.event = 28;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEGetPlayingVideoTransId extends YLEBase {
        private String uid;

        public YLEGetPlayingVideoTransId(String r2) {
            super(null);
            this.event = 158;
            this.uid = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.uid);
            return super.marshall();
        }
    }

    private static class YLEGetUserRole extends YLEBase {
        public YLEGetUserRole() {
            super(null);
            this.event = 216;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEGetkaraokeCurrentTime extends YLEBase {
        YLEGetkaraokeCurrentTime() {
            super(null);
            this.event = 236;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEGetkaraokeTotalTime extends YLEBase {
        YLEGetkaraokeTotalTime() {
            super(null);
            this.event = 237;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEInitMultiPlayerViewLayout extends YLEBase {
        private Object multiParam;
        private Object view;
        private int viewId;

        YLEInitMultiPlayerViewLayout(Object r2, int r3, Object r4) {
            super(null);
            this.event = 23;
            this.multiParam = r2;
            this.viewId = r3;
            this.view = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(ThunderNative.access$100(this.multiParam));
            pushInt(this.viewId);
            pushInt64(ThunderNative.access$100(this.view));
            return super.marshall();
        }
    }

    private static class YLEInitStartCapture extends YLEBase {
        public YLEInitStartCapture() {
            super(null);
            this.event = 246;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEIsAudioCaptureEnabled extends YLEBase {
        YLEIsAudioCaptureEnabled() {
            super(null);
            this.event = 136;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEIsCameraAutoFocusFaceModeSupported extends YLEBase {
        public YLEIsCameraAutoFocusFaceModeSupported() {
            super(null);
            this.event = 211;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEIsCameraManualExposurePositionSupported extends YLEBase {
        public YLEIsCameraManualExposurePositionSupported() {
            super(null);
            this.event = MaxErrorCodes.NO_FILL;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEIsCameraManualFocusPositionSupported extends YLEBase {
        public YLEIsCameraManualFocusPositionSupported() {
            super(null);
            this.event = 203;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEIsCameraOpen extends YLEBase {
        public YLEIsCameraOpen() {
            super(null);
            this.event = 201;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEIsCameraTorchSupported extends YLEBase {
        public YLEIsCameraTorchSupported() {
            super(null);
            this.event = 208;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEIsCameraZoomSupported extends YLEBase {
        public YLEIsCameraZoomSupported() {
            super(null);
            this.event = 205;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEIsFrontCamera extends YLEBase {
        public YLEIsFrontCamera() {
            super(null);
            this.event = 202;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEIsMicDenoiseEnable extends YLEBase {
        YLEIsMicDenoiseEnable() {
            super(null);
            this.event = 138;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEJoinLiveEngineRoom extends YLEBase {
        private String roomId;
        private byte[] token;
        private String uid;

        public YLEJoinLiveEngineRoom(byte[] r2, String r3, String r4) {
            super(null);
            this.event = 6;
            this.token = r2;
            this.roomId = r3;
            this.uid = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBytes(this.token);
            pushString16(this.roomId);
            pushString16(this.uid);
            return super.marshall();
        }
    }

    private static class YLEKaraokePause extends YLEBase {
        YLEKaraokePause() {
            super(null);
            this.event = 231;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEKaraokeResume extends YLEBase {
        YLEKaraokeResume() {
            super(null);
            this.event = 232;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEKaraokeSeek extends YLEBase {
        private long timeMS;

        YLEKaraokeSeek(long r2) {
            super(null);
            this.event = 233;
            this.timeMS = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.timeMS);
            return super.marshall();
        }
    }

    private static class YLEKaraokeStart extends YLEBase {
        YLEKaraokeStart() {
            super(null);
            this.event = 229;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEKaraokeStop extends YLEBase {
        YLEKaraokeStop() {
            super(null);
            this.event = 230;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLELeaveRoom extends YLEBase {
        private int reverse;

        YLELeaveRoom() {
            super(null);
            this.event = 7;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.reverse);
            return super.marshall();
        }
    }

    private static class YLELogText extends YLEBase {
        private int level;
        private int module;
        private String tag;
        private String text;

        YLELogText(int r2, int r3, String r4, String r5) {
            super(null);
            this.event = 3;
            this.level = r2;
            this.module = r3;
            this.tag = r4;
            this.text = r5;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.level);
            pushInt(this.module);
            pushString16(this.tag);
            pushString32(this.text);
            return super.marshall();
        }
    }

    private static class YLEMakeBehaviorEvent extends YLEBase {
        private int level;
        private String name;
        private String oval;
        private String val;

        YLEMakeBehaviorEvent(String r2, String r3, String r4, int r5) {
            super(null);
            this.event = 120;
            this.name = r2;
            this.val = r3;
            this.oval = r4;
            this.level = r5;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.name);
            pushString16(this.val);
            pushString16(this.oval);
            pushInt(this.level);
            return super.marshall();
        }
    }

    private static class YLENotifyNetworkState extends YLEBase {
        private int state;

        YLENotifyNetworkState(int r2) {
            super(null);
            this.event = 96;
            this.state = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.state);
            return super.marshall();
        }
    }

    private static class YLEOpenKaraokeAccompanyFiles extends YLEBase {
        private String accompanyFile;
        private String mixerFile;

        YLEOpenKaraokeAccompanyFiles(String r2, String r3) {
            super(null);
            this.event = 228;
            this.accompanyFile = r2;
            this.mixerFile = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.accompanyFile);
            pushString16(this.mixerFile);
            return super.marshall();
        }
    }

    private static class YLEPrefetchStreams extends YLEBase {
        private LinkedList<String> roomIds;
        private String uid;

        YLEPrefetchStreams(String r2, LinkedList<String> r3) {
            super(null);
            this.event = 121;
            this.uid = r2;
            this.roomIds = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.uid);
            int r0 = this.roomIds.size();
            pushInt(r0);
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L6;
            pushString16(this.roomIds.get(r1));
            r1 = r1 + 1;
            goto L3
        L6:
            return super.marshall();
        }
    }

    private static class YLEPushCustomAudioFrame extends YLEBase {
        private byte[] data;
        private long timeStamp;

        public YLEPushCustomAudioFrame(byte[] r2, long r3) {
            super(null);
            this.event = 90;
            this.data = r2;
            this.timeStamp = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBytes(this.data);
            pushInt64(this.timeStamp);
            return super.marshall();
        }
    }

    private static class YLEQueryStreams extends YLEBase {
        private LinkedList<String> roomIds;

        YLEQueryStreams(LinkedList<String> r2) {
            super(null);
            this.event = 122;
            this.roomIds = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            int r0 = this.roomIds.size();
            pushInt(r0);
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L6;
            pushString16(this.roomIds.get(r1));
            r1 = r1 + 1;
            goto L3
        L6:
            return super.marshall();
        }
    }

    private static class YLERemoveLiveTranscodingTask extends YLEBase {
        private String taskId;

        public YLERemoveLiveTranscodingTask(String r2) {
            super(null);
            this.event = 73;
            this.taskId = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.taskId);
            return super.marshall();
        }
    }

    private static class YLESdkInit extends YLEBase {
        long appId;
        int areaType;
        com.thunder.livesdk.e info;
        long sceneId;
        int serverDomain;

        YLESdkInit(long r2, long r4, int r6, int r7, com.thunder.livesdk.e r8) {
            super(null);
            this.event = 1;
            this.appId = r2;
            this.sceneId = r4;
            this.areaType = r6;
            this.serverDomain = r7;
            this.info = r8;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.appId);
            pushInt(this.sceneId);
            pushInt(this.areaType);
            pushInt(this.serverDomain);
            pushString16(this.info.a);
            pushString16(this.info.b);
            pushString16(this.info.c);
            pushString16(this.info.d);
            pushString16(this.info.e);
            pushString16(this.info.g);
            pushInt64(this.info.f);
            return super.marshall();
        }
    }

    private static class YLESendAudioFilePlayerInfo extends YLEBase {
        private int currentMs;
        private int totalMs;
        private int volume;

        YLESendAudioFilePlayerInfo(int r2, int r3, int r4) {
            super(null);
            this.event = 61;
            this.volume = r2;
            this.currentMs = r3;
            this.totalMs = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.volume);
            pushInt(this.currentMs);
            pushInt(this.totalMs);
            return super.marshall();
        }
    }

    private static class YLESendAudioMediaExtraInfo extends YLEBase {
        private byte[] extraInfo;

        YLESendAudioMediaExtraInfo(long r1, byte[] r3) {
            super(null);
            this.event = 63;
            this.extraInfo = r3;
        }

        YLESendAudioMediaExtraInfo(byte[] r2) {
            super(null);
            this.event = 161;
            this.extraInfo = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBytes(this.extraInfo);
            return super.marshall();
        }
    }

    private static class YLESendMediaExtraInfo extends YLEBase {
        private byte[] extraInfo;
        private long timStamp;

        YLESendMediaExtraInfo(long r2, byte[] r4) {
            super(null);
            this.event = 63;
            this.timStamp = r2;
            this.extraInfo = r4;
        }

        YLESendMediaExtraInfo(byte[] r3) {
            super(null);
            this.event = 63;
            this.timStamp = -1;
            this.extraInfo = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(this.timStamp);
            pushBytes(this.extraInfo);
            return super.marshall();
        }
    }

    private static class YLESendPrivateMediaExtraData extends YLEBase {
        private String extraData;

        YLESendPrivateMediaExtraData(String r2) {
            super(null);
            this.event = 213;
            this.extraData = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.extraData);
            return super.marshall();
        }
    }

    private static class YLESendUserAppMsgData extends YLEBase {
        private byte[] msgData;

        YLESendUserAppMsgData(byte[] r2) {
            super(null);
            this.event = 62;
            this.msgData = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBytes(this.msgData);
            return super.marshall();
        }
    }

    private static class YLESetAIParameter extends YLEBase {
        private String jsonContent;

        YLESetAIParameter(String r2) {
            super(null);
            this.event = 224;
            this.jsonContent = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.jsonContent);
            return super.marshall();
        }
    }

    private static class YLESetAreaType extends YLEBase {
        private int areaType;

        YLESetAreaType(int r2) {
            super(null);
            this.event = 8;
            this.areaType = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.areaType);
            return super.marshall();
        }
    }

    private static class YLESetAudioCapture3ADataCallbackIntervalMs extends YLEBase {
        private int intervalMS;

        YLESetAudioCapture3ADataCallbackIntervalMs(int r2) {
            super(null);
            this.event = 244;
            this.intervalMS = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.intervalMS);
            return super.marshall();
        }
    }

    private static class YLESetAudioConfig extends YLEBase {
        private int commutMode;
        private int profile;
        private int scenarioMode;

        public YLESetAudioConfig(int r2, int r3, int r4) {
            super(null);
            this.event = 86;
            this.profile = r2;
            this.commutMode = r3;
            this.scenarioMode = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.profile);
            pushInt(this.commutMode);
            pushInt(this.scenarioMode);
            return super.marshall();
        }
    }

    private static class YLESetAudioPlaySpectrumInfo extends YLEBase {
        private int notifyIntervalMS;
        private int spectrumLen;

        YLESetAudioPlaySpectrumInfo(int r2, int r3) {
            super(null);
            this.event = 113;
            this.spectrumLen = r2;
            this.notifyIntervalMS = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.spectrumLen);
            pushInt(this.notifyIntervalMS);
            return super.marshall();
        }
    }

    private static class YLESetAudioPublishMode extends YLEBase {
        private int sourceType;

        public YLESetAudioPublishMode(int r2) {
            super(null);
            this.event = 87;
            this.sourceType = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.sourceType);
            return super.marshall();
        }
    }

    private static class YLESetAudioPublishModeEx extends YLEBase {
        private int sourceTypeEx;

        public YLESetAudioPublishModeEx(int r2) {
            super(null);
            this.event = 162;
            this.sourceTypeEx = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.sourceTypeEx);
            return super.marshall();
        }
    }

    private static class YLESetAudioReceiveRange extends YLEBase {
        private float range;

        public YLESetAudioReceiveRange(float r2) {
            super(null);
            this.event = 226;
            this.range = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(String.valueOf(this.range * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLESetCameraAutoFocusFaceModeEnabled extends YLEBase {
        private boolean enable;

        public YLESetCameraAutoFocusFaceModeEnabled(boolean r2) {
            super(null);
            this.event = 212;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLESetCameraExposurePosition extends YLEBase {
        private float posX;
        private float posY;

        public YLESetCameraExposurePosition(float r2, float r3) {
            super(null);
            this.event = 210;
            this.posX = r2;
            this.posY = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(String.valueOf(this.posX * 1000000.0f));
            pushString16(String.valueOf(this.posY * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLESetCameraFocusPosition extends YLEBase {
        private float posX;
        private float posY;

        public YLESetCameraFocusPosition(float r2, float r3) {
            super(null);
            this.event = 209;
            this.posX = r2;
            this.posY = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(String.valueOf(this.posX * 1000000.0f));
            pushString16(String.valueOf(this.posY * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLESetCameraTorchOn extends YLEBase {
        private boolean isOn;

        public YLESetCameraTorchOn(boolean r2) {
            super(null);
            this.event = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
            this.isOn = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.isOn));
            return super.marshall();
        }
    }

    private static class YLESetCameraZoomConfig extends YLEBase {
        private float zoomFactor;

        public YLESetCameraZoomConfig(float r2) {
            super(null);
            this.event = 207;
            this.zoomFactor = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(String.valueOf(this.zoomFactor * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLESetCameraZoomFactor extends YLEBase {
        private float zoomFactor;

        public YLESetCameraZoomFactor(float r2) {
            super(null);
            this.event = 207;
            this.zoomFactor = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(String.valueOf(this.zoomFactor * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLESetCaptureVolumeInterval extends YLEBase {
        private int interval;
        private int lessThanThd;
        private int moreThanThd;
        private int smooth;

        YLESetCaptureVolumeInterval(int r2, int r3, int r4, int r5) {
            super(null);
            this.event = 10;
            this.interval = r2;
            this.moreThanThd = r3;
            this.lessThanThd = r4;
            this.smooth = r5;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.interval);
            pushInt(this.moreThanThd);
            pushInt(this.lessThanThd);
            pushInt(this.smooth);
            return super.marshall();
        }
    }

    private static class YLESetCompressorParam extends YLEBase {
        private int mattackTime;
        private int mknee;
        private int mmakeupGain;
        private int mratio;
        private int mreleaseTime;
        private int mthreshold;

        YLESetCompressorParam(int r2, int r3, int r4, int r5, int r6, int r7) {
            super(null);
            this.event = LocationRequest.PRIORITY_NO_POWER;
            this.mthreshold = r2;
            this.mmakeupGain = r3;
            this.mratio = r4;
            this.mknee = r5;
            this.mreleaseTime = r6;
            this.mattackTime = r7;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.mthreshold);
            pushInt(this.mmakeupGain);
            pushInt(this.mratio);
            pushInt(this.mknee);
            pushInt(this.mreleaseTime);
            pushInt(this.mattackTime);
            return super.marshall();
        }
    }

    private static class YLESetCrashEvent extends YLEBase {
        YLESetCrashEvent() {
            super(null);
            this.event = 184;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLESetCustomAudioSource extends YLEBase {
        private boolean bEnable;
        private int channel;
        private int sampleRate;

        public YLESetCustomAudioSource(boolean r2, int r3, int r4) {
            super(null);
            this.event = 88;
            this.bEnable = r2;
            this.sampleRate = r3;
            this.channel = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bEnable));
            pushInt(this.sampleRate);
            pushInt(this.channel);
            return super.marshall();
        }
    }

    private static class YLESetCustomPublishAppid extends YLEBase {
        private int pubAppid;

        public YLESetCustomPublishAppid(int r2) {
            super(null);
            this.event = 142;
            this.pubAppid = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.pubAppid);
            return super.marshall();
        }
    }

    private static class YLESetCustomStreamName extends YLEBase {
        private String streamName;
        private int streamType;

        public YLESetCustomStreamName(int r2, String r3) {
            super(null);
            this.event = 140;
            this.streamType = r2;
            this.streamName = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.streamType);
            pushString16(this.streamName);
            return super.marshall();
        }
    }

    private static class YLESetCustomVideoPublishConfig extends YLEBase {
        private int bitrate;
        private int fps;
        private int height;
        private LinkedList<ThunderPublishLowStreamVideoConfig> lowCfgs;
        private int playType;
        private int publishMode;
        private int width;

        public YLESetCustomVideoPublishConfig(int r2, int r3, int r4, int r5, int r6, int r7, LinkedList<ThunderPublishLowStreamVideoConfig> r8) {
            super(null);
            this.event = 127;
            this.playType = r2;
            this.publishMode = r3;
            this.width = r4;
            this.height = r5;
            this.bitrate = r6;
            this.fps = r7;
            this.lowCfgs = r8;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.playType);
            pushInt(this.publishMode);
            pushInt(this.width);
            pushInt(this.height);
            pushInt(this.bitrate);
            pushInt(this.fps);
            pushInt(this.lowCfgs.size());
            Iterator<ThunderPublishLowStreamVideoConfig> r0 = this.lowCfgs.iterator();
        L4:
            if (r0.hasNext() == false) goto L7;
            ThunderPublishLowStreamVideoConfig r1 = r0.next();
            pushInt(r1.type);
            pushInt(r1.encodeResolutionWidth);
            pushInt(r1.encodeResolutionHeight);
            pushInt(r1.encodeBitrate);
            pushInt(r1.encodeFrameRate);
            goto L4
        L7:
            return super.marshall();
        }
    }

    private static class YLESetDefaultRemoteVideoStreamType extends YLEBase {
        private int type;

        public YLESetDefaultRemoteVideoStreamType(int r2) {
            super(null);
            this.event = 129;
            this.type = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.type);
            return super.marshall();
        }
    }

    private static class YLESetEqGains extends YLEBase {
        private float mBand0;
        private float mBand1;
        private float mBand2;
        private float mBand3;
        private float mBand4;
        private float mBand5;
        private float mBand6;
        private float mBand7;
        private float mBand8;
        private float mBand9;
        private float mPreamp;

        YLESetEqGains(int[] r2) {
            super(null);
            this.event = 103;
            this.mPreamp = r2[0];
            this.mBand0 = r2[1];
            this.mBand1 = r2[2];
            this.mBand2 = r2[3];
            this.mBand3 = r2[4];
            this.mBand4 = r2[5];
            this.mBand5 = r2[6];
            this.mBand6 = r2[7];
            this.mBand7 = r2[8];
            this.mBand8 = r2[9];
            this.mBand9 = r2[10];
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(String.valueOf(this.mPreamp * 1000000.0f));
            pushString16(String.valueOf(this.mBand0 * 1000000.0f));
            pushString16(String.valueOf(this.mBand1 * 1000000.0f));
            pushString16(String.valueOf(this.mBand2 * 1000000.0f));
            pushString16(String.valueOf(this.mBand3 * 1000000.0f));
            pushString16(String.valueOf(this.mBand4 * 1000000.0f));
            pushString16(String.valueOf(this.mBand5 * 1000000.0f));
            pushString16(String.valueOf(this.mBand6 * 1000000.0f));
            pushString16(String.valueOf(this.mBand7 * 1000000.0f));
            pushString16(String.valueOf(this.mBand8 * 1000000.0f));
            pushString16(String.valueOf(this.mBand9 * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLESetEqGainsParam extends YLEBase {
        private float mBand0;
        private float mBand1;
        private float mBand2;
        private float mBand3;
        private float mBand4;
        private float mBand5;
        private float mBand6;
        private float mBand7;
        private float mBand8;
        private float mBand9;
        private float mPreamp;

        YLESetEqGainsParam(float[] r2) {
            super(null);
            this.event = 103;
            this.mPreamp = r2[0];
            this.mBand0 = r2[1];
            this.mBand1 = r2[2];
            this.mBand2 = r2[3];
            this.mBand3 = r2[4];
            this.mBand4 = r2[5];
            this.mBand5 = r2[6];
            this.mBand6 = r2[7];
            this.mBand7 = r2[8];
            this.mBand8 = r2[9];
            this.mBand9 = r2[10];
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(String.valueOf(this.mPreamp * 1000000.0f));
            pushString16(String.valueOf(this.mBand0 * 1000000.0f));
            pushString16(String.valueOf(this.mBand1 * 1000000.0f));
            pushString16(String.valueOf(this.mBand2 * 1000000.0f));
            pushString16(String.valueOf(this.mBand3 * 1000000.0f));
            pushString16(String.valueOf(this.mBand4 * 1000000.0f));
            pushString16(String.valueOf(this.mBand5 * 1000000.0f));
            pushString16(String.valueOf(this.mBand6 * 1000000.0f));
            pushString16(String.valueOf(this.mBand7 * 1000000.0f));
            pushString16(String.valueOf(this.mBand8 * 1000000.0f));
            pushString16(String.valueOf(this.mBand9 * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLESetHardwareDecodeStatus extends YLEBase {
        private int mHardwareDecodeStatus;

        YLESetHardwareDecodeStatus(int r2) {
            super(null);
            this.event = 183;
            this.mHardwareDecodeStatus = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.mHardwareDecodeStatus);
            return super.marshall();
        }
    }

    private static class YLESetHttpsBinaryResponse extends YLEBase {
        private int errCode;
        private String reqUrl;
        private byte[] response;
        private int statusCode;
        private int target;

        YLESetHttpsBinaryResponse(String r2, byte[] r3, int r4, int r5, int r6) {
            super(null);
            this.event = 11;
            this.reqUrl = r2;
            this.response = r3;
            this.statusCode = r4;
            this.errCode = r5;
            this.target = r6;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.reqUrl);
            pushBytes(this.response);
            pushInt(this.statusCode);
            pushInt(this.errCode);
            pushInt(this.target);
            return super.marshall();
        }
    }

    private static class YLESetHttpsTextResponse extends YLEBase {
        private int errCode;
        private String reqUrl;
        private String response;
        private int statusCode;
        private int target;

        YLESetHttpsTextResponse(String r2, String r3, int r4, int r5, int r6) {
            super(null);
            this.event = 11;
            this.reqUrl = r2;
            this.response = r3;
            this.statusCode = r4;
            this.errCode = r5;
            this.target = r6;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.reqUrl);
            pushString16(this.response);
            pushInt(this.statusCode);
            pushInt(this.errCode);
            pushInt(this.target);
            return super.marshall();
        }
    }

    private static class YLESetKaraokeFilePlayVolume extends YLEBase {
        private int volume;

        YLESetKaraokeFilePlayVolume(int r2) {
            super(null);
            this.event = 238;
            this.volume = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.volume);
            return super.marshall();
        }
    }

    private static class YLESetKaraokeLineInfoFile extends YLEBase {
        private String lineInfoFile;

        YLESetKaraokeLineInfoFile(String r2) {
            super(null);
            this.event = 235;
            this.lineInfoFile = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.lineInfoFile);
            return super.marshall();
        }
    }

    private static class YLESetKaraokeScoreTimeRangeFile extends YLEBase {
        private String scoreTimeRangeFile;

        YLESetKaraokeScoreTimeRangeFile(String r2) {
            super(null);
            this.event = 234;
            this.scoreTimeRangeFile = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.scoreTimeRangeFile);
            return super.marshall();
        }
    }

    private static class YLESetLimiterParameter extends YLEBase {
        private float m_fAttack;
        private float m_fCeiling;
        private float m_fLookahead;
        private float m_fLookaheadRatio;
        private float m_fPreGain;
        private float m_fRMS;
        private float m_fRelease;
        private float m_fStLink;
        private float m_fThreshold;

        YLESetLimiterParameter(float r2, float r3, float r4, float r5, float r6, float r7, float r8, float r9, float r10) {
            super(null);
            this.event = 108;
            this.m_fCeiling = r2;
            this.m_fRelease = r5;
            this.m_fLookaheadRatio = r8;
            this.m_fThreshold = r3;
            this.m_fAttack = r6;
            this.m_fRMS = r9;
            this.m_fPreGain = r4;
            this.m_fLookahead = r7;
            this.m_fStLink = r10;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(String.valueOf(this.m_fCeiling * 1000000.0f));
            pushString16(String.valueOf(this.m_fRelease * 1000000.0f));
            pushString16(String.valueOf(this.m_fLookaheadRatio * 1000000.0f));
            pushString16(String.valueOf(this.m_fThreshold * 1000000.0f));
            pushString16(String.valueOf(this.m_fAttack * 1000000.0f));
            pushString16(String.valueOf(this.m_fRMS * 1000000.0f));
            pushString16(String.valueOf(this.m_fPreGain * 1000000.0f));
            pushString16(String.valueOf(this.m_fLookahead * 1000000.0f));
            pushString16(String.valueOf(this.m_fStLink * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLESetLiveTranscodingTask extends YLEBase {
        private String taskId;
        private LiveTranscoding transcoding;

        public YLESetLiveTranscodingTask(String r2, LiveTranscoding r3) {
            super(null);
            this.event = 72;
            this.taskId = r2;
            this.transcoding = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.taskId);
            pushInt(this.transcoding.getTransCodingMode());
            if (this.transcoding.getCustomTranscodingOptions() == null) goto L5;
            pushInt(this.transcoding.getCustomTranscodingOptions().videoCodecType);
            pushInt(this.transcoding.getCustomTranscodingOptions().videoBitrate);
            pushInt(this.transcoding.getCustomTranscodingOptions().videoFps);
            pushInt(this.transcoding.getCustomTranscodingOptions().videoGop);
            pushInt(this.transcoding.getCustomTranscodingOptions().videoWidth);
            pushInt(this.transcoding.getCustomTranscodingOptions().videoHeight);
            pushInt(this.transcoding.getCustomTranscodingOptions().audioCodecType);
            pushInt(this.transcoding.getCustomTranscodingOptions().audioSample);
            pushInt(this.transcoding.getCustomTranscodingOptions().audioBitrate);
            int r0 = this.transcoding.getCustomTranscodingOptions().audioChannel;
        L6:
            pushInt(r0);
            if (this.transcoding.getUsers() != null) goto L9;
        L15:
            pushInt(0);
        L16:
            pushString16(this.transcoding.getAudioUrl());
            pushString16(this.transcoding.getLyricUrl());
            pushString16(this.transcoding.getMediaUrl());
            if (this.transcoding.getMediaUrl().isEmpty() == false) goto L19;
        L21:
            pushInt(this.transcoding.getBackgroundColor());
            TranscodingImage r1 = this.transcoding.getBackgroundImage();
            if (r1 == null) goto L28;
            String r4 = r1.url;
            if (r4 == null) goto L28;
            if (r4.isEmpty() == true) goto L28;
            pushString16(r1.url);
            pushInt(r1.scale);
        L29:
            TranscodingTimestamp r2 = this.transcoding.getTimestamp();
            if (r2 == null) goto L36;
            String r5 = r2.format;
            if (r5 == null) goto L36;
            if (r5.isEmpty() == true) goto L36;
            pushString16(r2.format);
            pushInt(r2.x);
            pushInt(r2.y);
            pushString16(r2.font);
            pushInt(r2.size);
            pushInt(r2.color);
            pushInt(r2.backgroundColor);
            pushString16(String.valueOf(r2.alpha * 1000000.0f));
        L37:
            ArrayList<TranscodingText> r3 = this.transcoding.getTexts();
            if (r3 != null) goto L40;
        L46:
            pushInt(0);
        L47:
            ArrayList<TranscodingImage> r6 = this.transcoding.getImages();
            if (r6 != null) goto L50;
        L56:
            pushInt(0);
        L58:
            return super.marshall();
        L50:
            if (r6.isEmpty() == true) goto L56;
            pushInt(this.transcoding.getImageCount());
            Iterator<TranscodingImage> r7 = r6.iterator();
        L54:
            if (r7.hasNext() == false) goto L58;
            TranscodingImage r8 = r7.next();
            pushInt(r8.x);
            pushInt(r8.y);
            pushInt(r8.width);
            pushInt(r8.height);
            pushString16(r8.url);
            pushInt(r8.scale);
            pushString16(String.valueOf(r8.alpha * 1000000.0f));
            goto L54
        L40:
            if (r3.isEmpty() == true) goto L46;
            pushInt(this.transcoding.getTextCount());
            Iterator<TranscodingText> r9 = r3.iterator();
        L44:
            if (r9.hasNext() == false) goto L47;
            TranscodingText r10 = r9.next();
            pushInt(r10.x);
            pushInt(r10.y);
            pushString16(r10.content);
            pushString16(r10.font);
            pushInt(r10.size);
            pushInt(r10.color);
            pushInt(r10.backgroundColor);
            pushString16(String.valueOf(r10.alpha * 1000000.0f));
        L36:
            pushString16("");
        L28:
            pushString16("");
            goto L29
        L19:
            if (this.transcoding.getMediaStreamLayout() == null) goto L21;
            LiveTranscoding.MediaStreamLayout r11 = this.transcoding.getMediaStreamLayout();
            pushInt(r11.layoutX);
            pushInt(r11.layoutY);
            pushInt(r11.layoutW);
            pushInt(r11.layoutH);
            pushInt(r11.zOrder);
            pushBool(Boolean.valueOf(r11.bCrop));
            pushInt(r11.cropX);
            pushInt(r11.cropY);
            pushInt(r11.cropW);
            pushInt(r11.cropH);
            pushString16(String.valueOf(r11.alpha * 1000000.0f));
            goto L21
        L9:
            if (this.transcoding.getUsers().isEmpty() == true) goto L15;
            pushInt(this.transcoding.getUserCount());
            Iterator<LiveTranscoding.TranscodingUser> r12 = this.transcoding.getUsers().iterator();
        L13:
            if (r12.hasNext() == false) goto L16;
            LiveTranscoding.TranscodingUser r13 = r12.next();
            pushString16(r13.uid);
            pushString16(r13.roomId);
            pushBool(Boolean.valueOf(r13.bStandard));
            pushInt(r13.layoutX);
            pushInt(r13.layoutY);
            pushInt(r13.layoutW);
            pushInt(r13.layoutH);
            pushInt(r13.zOrder);
            pushBool(Boolean.valueOf(r13.bCrop));
            pushInt(r13.cropX);
            pushInt(r13.cropY);
            pushInt(r13.cropW);
            pushInt(r13.cropH);
            pushString16(String.valueOf(r13.alpha * 1000000.0f));
            goto L13
        L5:
            pushInt(0);
            pushInt(0);
            pushInt(0);
            pushInt(0);
            pushInt(0);
            pushInt(0);
            pushInt(0);
            pushInt(44100);
            pushInt(64);
            r0 = 2;
            goto L6
        }
    }

    private static class YLESetLocalVideoCanvas extends YLEBase {
        private int scaleMode;
        private Object view;

        public YLESetLocalVideoCanvas(Object r2, int r3) {
            super(null);
            this.event = 76;
            this.view = r2;
            this.scaleMode = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(ThunderNative.access$100(this.view));
            pushInt(this.scaleMode);
            return super.marshall();
        }
    }

    private static class YLESetLocalVideoCanvasMode extends YLEBase {
        private int mode;

        public YLESetLocalVideoCanvasMode(int r2) {
            super(null);
            this.event = 77;
            this.mode = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.mode);
            return super.marshall();
        }
    }

    private static class YLESetLocalVideoMirrorMode extends YLEBase {
        private int mode;

        YLESetLocalVideoMirrorMode(int r2) {
            super(null);
            this.event = 33;
            this.mode = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.mode);
            return super.marshall();
        }
    }

    private static class YLESetLogFilePath extends YLEBase {
        private String filePath;

        public YLESetLogFilePath(String r2) {
            super(null);
            this.event = 69;
            this.filePath = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.filePath);
            return super.marshall();
        }
    }

    private static class YLESetLogLevel extends YLEBase {
        private int logLevel;

        public YLESetLogLevel(int r2) {
            super(null);
            this.event = 68;
            this.logLevel = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.logLevel);
            return super.marshall();
        }
    }

    private static class YLESetMediaMode extends YLEBase {
        private int mediaMode;

        public YLESetMediaMode(int r2) {
            super(null);
            this.event = 65;
            this.mediaMode = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.mediaMode);
            return super.marshall();
        }
    }

    private static class YLESetMicVolume extends YLEBase {
        private int volume;

        YLESetMicVolume(int r2) {
            super(null);
            this.event = 25;
            this.volume = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.volume);
            return super.marshall();
        }
    }

    private static class YLESetMixedAudioFrameParameters extends YLEBase {
        private int channel;
        private int sampleRate;
        private int samplesPerCall;

        YLESetMixedAudioFrameParameters(int r2, int r3, int r4) {
            super(null);
            this.event = 14;
            this.sampleRate = r2;
            this.channel = r3;
            this.samplesPerCall = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.sampleRate);
            pushInt(this.channel);
            pushInt(this.samplesPerCall);
            return super.marshall();
        }
    }

    private static class YLESetOrientation extends YLEBase {
        private int orientation;

        YLESetOrientation(int r2) {
            super(null);
            this.event = 27;
            this.orientation = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.orientation);
            return super.marshall();
        }
    }

    private static class YLESetParameters extends YLEBase {
        private String options;

        YLESetParameters(String r2) {
            super(null);
            this.event = 191;
            this.options = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.options);
            return super.marshall();
        }
    }

    private static class YLESetPlayVolumeInterval extends YLEBase {
        private int interval;
        private int lessThanThd;
        private int moreThanThd;
        private int smooth;

        YLESetPlayVolumeInterval(int r2, int r3, int r4, int r5) {
            super(null);
            this.event = 9;
            this.interval = r2;
            this.moreThanThd = r3;
            this.lessThanThd = r4;
            this.smooth = r5;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.interval);
            pushInt(this.moreThanThd);
            pushInt(this.lessThanThd);
            pushInt(this.smooth);
            return super.marshall();
        }
    }

    private static class YLESetPlaybackAudioFrameParameters extends YLEBase {
        private int mode;
        private int room;
        private int sampleRate;
        private int samplesPerCall;

        YLESetPlaybackAudioFrameParameters(int r2, int r3, int r4, int r5) {
            super(null);
            this.event = 13;
            this.sampleRate = r2;
            this.room = r3;
            this.mode = r4;
            this.samplesPerCall = r5;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.sampleRate);
            pushInt(this.room);
            pushInt(this.mode);
            pushInt(this.samplesPerCall);
            return super.marshall();
        }
    }

    private static class YLESetPubWatermark extends YLEBase {
        private int height;
        private String imageUrl;
        private int width;
        private int x;
        private int y;

        public YLESetPubWatermark(ThunderBoltImage r2) {
            super(null);
            this.event = 89;
            if (r2 == null) goto L6;
            this.x = r2.x;
            this.y = r2.y;
            this.width = r2.width;
            this.height = r2.height;
            this.imageUrl = r2.url;
            return;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.x);
            pushInt(this.y);
            pushInt(this.width);
            pushInt(this.height);
            pushString16(this.imageUrl);
            return super.marshall();
        }
    }

    private static class YLESetRecordBackgroundSoundVolume extends YLEBase {
        private int volume;

        YLESetRecordBackgroundSoundVolume(int r2) {
            super(null);
            this.event = 223;
            this.volume = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.volume);
            return super.marshall();
        }
    }

    private static class YLESetRecordingAudioFrameParameters extends YLEBase {
        private int mode;
        private int room;
        private int sampleRate;
        private int samplesPerCall;

        YLESetRecordingAudioFrameParameters(int r2, int r3, int r4, int r5) {
            super(null);
            this.event = 12;
            this.sampleRate = r2;
            this.room = r3;
            this.mode = r4;
            this.samplesPerCall = r5;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.sampleRate);
            pushInt(this.room);
            pushInt(this.mode);
            pushInt(this.samplesPerCall);
            return super.marshall();
        }
    }

    private static class YLESetRemoteAudioStreamVolume extends YLEBase {
        private String uid;
        private int volume;

        public YLESetRemoteAudioStreamVolume(String r2, int r3) {
            super(null);
            this.event = 15;
            this.uid = r2;
            this.volume = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.uid);
            pushInt(this.volume);
            return super.marshall();
        }
    }

    private static class YLESetRemoteUidVoicePosition extends YLEBase {
        private int azimuth;
        private int gain;
        private String uid;

        public YLESetRemoteUidVoicePosition(String r2, int r3, int r4) {
            super(null);
            this.event = 22;
            this.uid = r2;
            this.azimuth = r3;
            this.gain = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.uid);
            pushInt(this.azimuth);
            pushInt(this.gain);
            return super.marshall();
        }
    }

    private static class YLESetRemoteUidVoicePositionExtra extends YLEBase {
        private int azimuth;
        private float distance;
        private int elevation;
        private String uid;

        public YLESetRemoteUidVoicePositionExtra(String r2, int r3, int r4, float r5) {
            super(null);
            this.event = 225;
            this.uid = r2;
            this.azimuth = r3;
            this.elevation = r4;
            this.distance = r5;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.uid);
            pushInt(this.azimuth);
            pushInt(this.elevation);
            pushString16(String.valueOf(this.distance * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLESetRemoteVideoCanvas extends YLEBase {
        private int renderMode;
        private int seatIndex;
        private String uid;
        private Object view;

        public YLESetRemoteVideoCanvas(Object r2, int r3, String r4, int r5) {
            super(null);
            this.event = 74;
            this.view = r2;
            this.renderMode = r3;
            this.uid = r4;
            this.seatIndex = r5;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(ThunderNative.access$100(this.view));
            pushInt(this.renderMode);
            pushString16(this.uid);
            pushInt(this.seatIndex);
            return super.marshall();
        }
    }

    private static class YLESetRemoteVideoCanvasMode extends YLEBase {
        private int mirrorMode;
        private int renderMode;
        private String uid;

        public YLESetRemoteVideoCanvasMode(String r2, int r3, int r4) {
            super(null);
            this.event = 75;
            this.uid = r2;
            this.renderMode = r3;
            this.mirrorMode = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.uid);
            pushInt(this.renderMode);
            pushInt(this.mirrorMode);
            return super.marshall();
        }
    }

    private static class YLESetReverbExParameter extends YLEBase {
        private float mDryGain;
        private float mHfDamping;
        private float mPreDelay;
        private float mReverberance;
        private float mRoomSize;
        private float mStereoWidth;
        private float mToneHigh;
        private float mToneLow;
        private float mWetGain;

        YLESetReverbExParameter(float r2, float r3, float r4, float r5, float r6, float r7, float r8, float r9, float r10) {
            super(null);
            this.event = 107;
            this.mRoomSize = r2;
            this.mPreDelay = r3;
            this.mReverberance = r4;
            this.mHfDamping = r5;
            this.mToneLow = r6;
            this.mToneHigh = r7;
            this.mWetGain = r8;
            this.mDryGain = r9;
            this.mStereoWidth = r10;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(String.valueOf(this.mRoomSize * 1000000.0f));
            pushString16(String.valueOf(this.mPreDelay * 1000000.0f));
            pushString16(String.valueOf(this.mReverberance * 1000000.0f));
            pushString16(String.valueOf(this.mHfDamping * 1000000.0f));
            pushString16(String.valueOf(this.mToneLow * 1000000.0f));
            pushString16(String.valueOf(this.mToneHigh * 1000000.0f));
            pushString16(String.valueOf(this.mWetGain * 1000000.0f));
            pushString16(String.valueOf(this.mDryGain * 1000000.0f));
            pushString16(String.valueOf(this.mStereoWidth * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLESetRoomMode extends YLEBase {
        private int roomMode;

        public YLESetRoomMode(int r2) {
            super(null);
            this.event = 66;
            this.roomMode = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.roomMode);
            return super.marshall();
        }
    }

    private static class YLESetRtcDefaultTransIdInAuto extends YLEBase {
        private int defaultTransId;

        public YLESetRtcDefaultTransIdInAuto(int r2) {
            super(null);
            this.event = 156;
            this.defaultTransId = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.defaultTransId);
            return super.marshall();
        }
    }

    private static class YLESetSceneId extends YLEBase {
        private long sceneId;

        YLESetSceneId(long r2) {
            super(null);
            this.event = 2;
            this.sceneId = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.sceneId);
            return super.marshall();
        }
    }

    private static class YLESetSidAndSubsid extends YLEBase {
        private int sid;
        private int subsid;

        public YLESetSidAndSubsid(int r2, int r3) {
            super(null);
            this.event = 117;
            this.sid = r2;
            this.subsid = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.sid);
            pushInt(this.subsid);
            return super.marshall();
        }
    }

    private static class YLESetSoundEffect extends YLEBase {
        private int soundEffectMode;

        YLESetSoundEffect(int r2) {
            super(null);
            this.event = 115;
            this.soundEffectMode = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.soundEffectMode);
            return super.marshall();
        }
    }

    private static class YLESetSpeakerVolume extends YLEBase {
        private int volume;

        YLESetSpeakerVolume(int r2) {
            super(null);
            this.event = 17;
            this.volume = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.volume);
            return super.marshall();
        }
    }

    private static class YLESetSubscribeGroupInThunder extends YLEBase {
        private boolean bSubscribe;

        public YLESetSubscribeGroupInThunder(boolean r2) {
            super(null);
            this.event = 141;
            this.bSubscribe = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bSubscribe));
            return super.marshall();
        }
    }

    private static class YLESetSubscribeVideoTransId extends YLEBase {
        private int subTransId;
        private String uid;

        public YLESetSubscribeVideoTransId(String r2, int r3) {
            super(null);
            this.event = 157;
            this.uid = r2;
            this.subTransId = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.uid);
            pushInt(this.subTransId);
            return super.marshall();
        }
    }

    private static class YLESetThunderboltPublishGroup extends YLEBase {
        private boolean isPublishGroup;

        YLESetThunderboltPublishGroup(boolean r2) {
            super(null);
            this.event = 32;
            this.isPublishGroup = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.isPublishGroup));
            return super.marshall();
        }
    }

    private static class YLESetThunderboltSubscribeGroup extends YLEBase {
        private boolean bSubscribe;

        public YLESetThunderboltSubscribeGroup(boolean r2) {
            super(null);
            this.event = 79;
            this.bSubscribe = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bSubscribe));
            return super.marshall();
        }
    }

    private static class YLESetUse64bitUid extends YLEBase {
        private boolean bUser64bitUid;

        public YLESetUse64bitUid(boolean r2) {
            super(null);
            this.event = 67;
            this.bUser64bitUid = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bUser64bitUid));
            return super.marshall();
        }
    }

    private static class YLESetUseTextureView extends YLEBase {
        boolean mUseTextureView;

        YLESetUseTextureView(boolean r2) {
            super(null);
            this.event = 186;
            this.mUseTextureView = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.mUseTextureView));
            return super.marshall();
        }
    }

    private static class YLESetVideoCommonConfigMode extends YLEBase {
        private int mode;

        YLESetVideoCommonConfigMode(int r2) {
            super(null);
            this.event = 185;
            this.mode = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.mode);
            return super.marshall();
        }
    }

    private static class YLESetVideoEncoderConfig extends YLEBase {
        private int playType;
        private int publishMode;

        public YLESetVideoEncoderConfig(int r2, int r3) {
            super(null);
            this.event = 95;
            this.playType = r2;
            this.publishMode = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.playType);
            pushInt(this.publishMode);
            return super.marshall();
        }
    }

    private static class YLESetVideoEncoderParameters extends YLEBase {
        private List<ThunderRtcVideoTransParam> thunderRtcVideoTransParam;
        private ThunderVideoEncoderParam videoEncoderParam;

        public YLESetVideoEncoderParameters(ThunderVideoEncoderParam r2, List<ThunderRtcVideoTransParam> r3) {
            super(null);
            this.event = 155;
            this.videoEncoderParam = r2;
            this.thunderRtcVideoTransParam = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.videoEncoderParam.width);
            pushInt(this.videoEncoderParam.height);
            pushInt(this.videoEncoderParam.frameRate);
            pushInt(this.videoEncoderParam.bitrate);
            pushInt(this.videoEncoderParam.minBitrate);
            pushInt(this.videoEncoderParam.degradationStrategy);
            pushInt(this.videoEncoderParam.cameraOutputStrategy);
            List<ThunderRtcVideoTransParam> r0 = this.thunderRtcVideoTransParam;
            if (r0 == null) goto L5;
            int r1 = r0.size();
        L6:
            pushInt(r1);
            List<ThunderRtcVideoTransParam> r2 = this.thunderRtcVideoTransParam;
            if (r2 == null) goto L13;
            Iterator<ThunderRtcVideoTransParam> r3 = r2.iterator();
        L10:
            if (r3.hasNext() == false) goto L13;
            ThunderRtcVideoTransParam r4 = r3.next();
            pushInt(r4.rtcVideoTransId);
            pushInt(r4.width);
            pushInt(r4.height);
            pushInt(r4.frameRate);
            pushInt(r4.bitrate);
            pushInt(r4.codecType);
            pushInt(r4.audienceMode);
        L13:
            return super.marshall();
        L5:
            r1 = 0;
            goto L6
        }
    }

    private static class YLESetVideoPlayType extends YLEBase {
        private boolean checkJoined;
        private int remotePlayType;

        YLESetVideoPlayType(int r2, boolean r3) {
            super(null);
            this.event = 24;
            this.remotePlayType = r2;
            this.checkJoined = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.remotePlayType);
            pushBool(Boolean.valueOf(this.checkJoined));
            return super.marshall();
        }
    }

    private static class YLESetVoiceChangeParameter extends YLEBase {
        private boolean m_bEchoOn;
        private boolean m_bHarmonicsOn;
        private boolean m_bPhaserOn;
        private boolean m_bPitchFormantShiftOn;
        private boolean m_bSoundTouchOn;
        private boolean m_bTremoloOn;
        private float m_fEchoDecay;
        private float m_fEchoDelay;
        private float m_fFormantSimitone;
        private float m_fHarmonicRatio;
        private float m_fHarmonicShift;
        private float m_fPhaserFreq;
        private float m_fPitchSimitone;
        private float m_fPitchSmoothRatio;
        private float m_fSoundTouchsimitone;
        private float m_fTremoloDepth;
        private float m_fTremoloSeepd;
        private int m_iEchoNumLoop;

        YLESetVoiceChangeParameter(boolean r3, float r4, float r5, float r6, boolean r7, float r8, float r9, boolean r10, float r11, boolean r12, float r13, float r14, boolean r15, float r16, boolean r17, float r18, float r19, int r20) {
            super(null);
            this.event = 217;
            this.m_bPitchFormantShiftOn = r3;
            this.m_fPitchSmoothRatio = r4;
            this.m_fPitchSimitone = r5;
            this.m_fFormantSimitone = r6;
            this.m_bHarmonicsOn = r7;
            this.m_fHarmonicShift = r8;
            this.m_fHarmonicRatio = r9;
            this.m_bSoundTouchOn = r10;
            this.m_fSoundTouchsimitone = r11;
            this.m_bTremoloOn = r12;
            this.m_fTremoloSeepd = r13;
            this.m_fTremoloDepth = r14;
            this.m_bPhaserOn = r15;
            this.m_fPhaserFreq = r16;
            this.m_bEchoOn = r17;
            this.m_fEchoDelay = r18;
            this.m_fEchoDecay = r19;
            this.m_iEchoNumLoop = r20;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.m_bPitchFormantShiftOn));
            pushString16(String.valueOf(this.m_fPitchSmoothRatio * 1000000.0f));
            pushString16(String.valueOf(this.m_fPitchSimitone * 1000000.0f));
            pushString16(String.valueOf(this.m_fFormantSimitone * 1000000.0f));
            pushBool(Boolean.valueOf(this.m_bHarmonicsOn));
            pushString16(String.valueOf(this.m_fHarmonicShift * 1000000.0f));
            pushString16(String.valueOf(this.m_fHarmonicRatio * 1000000.0f));
            pushBool(Boolean.valueOf(this.m_bSoundTouchOn));
            pushString16(String.valueOf(this.m_fSoundTouchsimitone * 1000000.0f));
            pushBool(Boolean.valueOf(this.m_bTremoloOn));
            pushString16(String.valueOf(this.m_fTremoloSeepd * 1000000.0f));
            pushString16(String.valueOf(this.m_fTremoloDepth * 1000000.0f));
            pushBool(Boolean.valueOf(this.m_bPhaserOn));
            pushString16(String.valueOf(this.m_fPhaserFreq * 1000000.0f));
            pushBool(Boolean.valueOf(this.m_bEchoOn));
            pushString16(String.valueOf(this.m_fEchoDelay * 1000000.0f));
            pushString16(String.valueOf(this.m_fEchoDecay * 1000000.0f));
            pushInt(this.m_iEchoNumLoop);
            return super.marshall();
        }
    }

    private static class YLESetVoiceChanger extends YLEBase {
        private int voiceChangerMode;

        YLESetVoiceChanger(int r2) {
            super(null);
            this.event = 116;
            this.voiceChangerMode = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.voiceChangerMode);
            return super.marshall();
        }
    }

    private static class YLESetVoicePitch extends YLEBase {
        private float pitch;

        YLESetVoicePitch(float r2) {
            super(null);
            this.event = 125;
            this.pitch = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(String.valueOf(this.pitch * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLESetkaraokePitchTolerate extends YLEBase {
        private float highValue;
        private float lowValue;

        YLESetkaraokePitchTolerate(float r2, float r3) {
            super(null);
            this.event = 239;
            this.lowValue = r2;
            this.highValue = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(String.valueOf(this.lowValue * 1000000.0f));
            pushString16(String.valueOf(this.highValue * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLEStartAudioCapture extends YLEBase {
        private boolean bStart;

        public YLEStartAudioCapture(boolean r2) {
            super(null);
            this.event = 133;
            this.bStart = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bStart));
            return super.marshall();
        }
    }

    private static class YLEStartAudioEncode extends YLEBase {
        private boolean bStart;

        public YLEStartAudioEncode(boolean r2) {
            super(null);
            this.event = 134;
            this.bStart = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bStart));
            return super.marshall();
        }
    }

    private static class YLEStartAudioRecord extends YLEBase {
        private String fileName;
        private int quality;
        private int sampleRate;
        private int saverMode;

        YLEStartAudioRecord(String r2, int r3, int r4, int r5) {
            super(null);
            this.event = 148;
            this.fileName = r2;
            this.saverMode = r3;
            this.sampleRate = r4;
            this.quality = r5;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.fileName);
            pushInt(this.saverMode);
            pushInt(this.sampleRate);
            pushInt(this.quality);
            return super.marshall();
        }
    }

    private static class YLEStartAudioSaver extends YLEBase {
        private int fileMode;
        private String fileName;
        private int saverMode;

        YLEStartAudioSaver(String r2, int r3, int r4) {
            super(null);
            this.event = 110;
            this.fileName = r2;
            this.saverMode = r3;
            this.fileMode = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.fileName);
            pushInt(this.saverMode);
            pushInt(this.fileMode);
            return super.marshall();
        }
    }

    private static class YLEStartInputDeviceTest extends YLEBase {
        YLEStartInputDeviceTest() {
            super(null);
            this.event = 143;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEStartLocalVideoPreview extends YLEBase {
        private boolean bStart;

        public YLEStartLocalVideoPreview(boolean r2) {
            super(null);
            this.event = 214;
            this.bStart = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bStart));
            return super.marshall();
        }
    }

    private static class YLEStartOutputDeviceTest extends YLEBase {
        private String filePath;

        YLEStartOutputDeviceTest(String r2) {
            super(null);
            this.event = 145;
            this.filePath = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.filePath);
            return super.marshall();
        }
    }

    private static class YLEStartPreview extends YLEBase {
        private boolean bEnable;

        public YLEStartPreview(boolean r2) {
            super(null);
            this.event = 93;
            this.bEnable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bEnable));
            return super.marshall();
        }
    }

    private static class YLEStartPublishAudio extends YLEBase {
        private boolean bStart;

        public YLEStartPublishAudio(boolean r2) {
            super(null);
            this.event = 84;
            this.bStart = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bStart));
            return super.marshall();
        }
    }

    private static class YLEStartPublishFileAudio extends YLEBase {
        private boolean bStart;

        public YLEStartPublishFileAudio(boolean r2) {
            super(null);
            this.event = 245;
            this.bStart = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bStart));
            return super.marshall();
        }
    }

    private static class YLEStartPushAudioStream extends YLEBase {
        private boolean bStart;

        public YLEStartPushAudioStream(boolean r2) {
            super(null);
            this.event = 85;
            this.bStart = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bStart));
            return super.marshall();
        }
    }

    private static class YLEStartPushVideoStream extends YLEBase {
        private boolean bEnable;

        public YLEStartPushVideoStream(boolean r2) {
            super(null);
            this.event = 92;
            this.bEnable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bEnable));
            return super.marshall();
        }
    }

    private static class YLEStartRecordBackgroundSound extends YLEBase {
        private Object pProjection;

        public YLEStartRecordBackgroundSound(Object r2) {
            super(null);
            this.event = 221;
            this.pProjection = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt64(ThunderNative.access$100(this.pProjection));
            return super.marshall();
        }
    }

    private static class YLEStartVideoCapture extends YLEBase {
        private boolean bStart;

        public YLEStartVideoCapture(boolean r2) {
            super(null);
            this.event = 30;
            this.bStart = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bStart));
            return super.marshall();
        }
    }

    private static class YLEStartVideoEncode extends YLEBase {
        private boolean bEnable;

        public YLEStartVideoEncode(boolean r2) {
            super(null);
            this.event = 91;
            this.bEnable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bEnable));
            return super.marshall();
        }
    }

    private static class YLEStopAllRemoteStreams extends YLEBase {
        private boolean bStop;
        private boolean bVideo;

        public YLEStopAllRemoteStreams(boolean r2, boolean r3) {
            super(null);
            this.event = 80;
            this.bVideo = r2;
            this.bStop = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bVideo));
            pushBool(Boolean.valueOf(this.bStop));
            return super.marshall();
        }
    }

    private static class YLEStopAudioRecord extends YLEBase {
        YLEStopAudioRecord() {
            super(null);
            this.event = 149;
        }
    }

    private static class YLEStopAudioSaver extends YLEBase {
        YLEStopAudioSaver() {
            super(null);
            this.event = 111;
        }
    }

    private static class YLEStopInputDeviceTest extends YLEBase {
        YLEStopInputDeviceTest() {
            super(null);
            this.event = 144;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEStopOutputDeviceTest extends YLEBase {
        YLEStopOutputDeviceTest() {
            super(null);
            this.event = 146;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }
    }

    private static class YLEStopRecordBackgroundSound extends YLEBase {
        private boolean bStart;

        public YLEStopRecordBackgroundSound() {
            super(null);
            this.event = 222;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bStart));
            return super.marshall();
        }
    }

    private static class YLEStopRemoteAudioStream extends YLEBase {
        private boolean bStop;
        private String uid;

        public YLEStopRemoteAudioStream(String r2, boolean r3) {
            super(null);
            this.event = 81;
            this.uid = r2;
            this.bStop = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.uid);
            pushBool(Boolean.valueOf(this.bStop));
            return super.marshall();
        }
    }

    private static class YLEStopRemoteVideoStream extends YLEBase {
        private boolean bStop;
        private String uid;

        public YLEStopRemoteVideoStream(String r2, boolean r3) {
            super(null);
            this.event = 82;
            this.uid = r2;
            this.bStop = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.uid);
            pushBool(Boolean.valueOf(this.bStop));
            return super.marshall();
        }
    }

    private static class YLESubscribeRoom extends YLEBase {
        private boolean bSubscribe;
        private String roomId;

        public YLESubscribeRoom(boolean r2, String r3) {
            super(null);
            this.event = 215;
            this.bSubscribe = r2;
            this.roomId = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bSubscribe));
            pushString16(this.roomId);
            return super.marshall();
        }
    }

    private static class YLESubscribeUser extends YLEBase {
        private boolean bSubscribe;
        private String roomId;
        private String uid;

        public YLESubscribeUser(boolean r2, String r3, String r4) {
            super(null);
            this.event = 78;
            this.bSubscribe = r2;
            this.roomId = r3;
            this.uid = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bSubscribe));
            pushString16(this.roomId);
            pushString16(this.uid);
            return super.marshall();
        }
    }

    private static class YLESwitchAudienceMode extends YLEBase {
        private int audienceMode;

        public YLESwitchAudienceMode(int r2) {
            super(null);
            this.event = 159;
            this.audienceMode = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.audienceMode);
            return super.marshall();
        }
    }

    private static class YLESwitchFrontCamera extends YLEBase {
        private boolean bFront;

        public YLESwitchFrontCamera(boolean r2) {
            super(null);
            this.event = 83;
            this.bFront = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bFront));
            return super.marshall();
        }
    }

    private static class YLESwitchUserRole extends YLEBase {
        private int role;

        public YLESwitchUserRole(int r2) {
            super(null);
            this.event = 152;
            this.role = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.role);
            return super.marshall();
        }
    }

    private static class YLEUpdateAudioUidPosition extends YLEBase {
        private float axisForwardX;
        private float axisForwardY;
        private float axisForwardZ;
        private float positionX;
        private float positionY;
        private float positionZ;
        private String uid;

        public YLEUpdateAudioUidPosition(String r3, float[] r4, float[] r5) {
            super(null);
            this.event = 227;
            this.uid = r3;
            this.positionX = r4[0];
            this.positionY = r4[1];
            this.positionZ = r4[2];
            this.axisForwardX = r5[0];
            this.axisForwardY = r5[1];
            this.axisForwardZ = r5[2];
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.uid);
            pushString16(String.valueOf(this.positionX * 1000000.0f));
            pushString16(String.valueOf(this.positionY * 1000000.0f));
            pushString16(String.valueOf(this.positionZ * 1000000.0f));
            pushString16(String.valueOf(this.axisForwardX * 1000000.0f));
            pushString16(String.valueOf(this.axisForwardY * 1000000.0f));
            pushString16(String.valueOf(this.axisForwardZ * 1000000.0f));
            return super.marshall();
        }
    }

    private static class YLEUpdatePublishOriginStreamUrl extends YLEBase {
        private boolean bAdd;
        private String srcUrl;

        public YLEUpdatePublishOriginStreamUrl(boolean r2, String r3) {
            super(null);
            this.event = 31;
            this.bAdd = r2;
            this.srcUrl = r3;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.bAdd));
            pushString16(this.srcUrl);
            return super.marshall();
        }
    }

    private static class YLEUpdatePublishTranscodingStreamUrl extends YLEBase {
        private boolean bAdd;
        private String taskId;
        private String transcodingUrl;

        public YLEUpdatePublishTranscodingStreamUrl(String r2, boolean r3, String r4) {
            super(null);
            this.event = 71;
            this.taskId = r2;
            this.bAdd = r3;
            this.transcodingUrl = r4;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.taskId);
            pushBool(Boolean.valueOf(this.bAdd));
            pushString16(this.transcodingUrl);
            return super.marshall();
        }
    }

    private static class YLEUpdateToken extends YLEBase {
        byte[] token;

        YLEUpdateToken(byte[] r2) {
            super(null);
            this.event = 5;
            this.token = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBytes(this.token);
            return super.marshall();
        }
    }

    private static class YLEVideoFrameObserverStringUid extends YLEBase {
        private Object observer;
        private String uid;

        YLEVideoFrameObserverStringUid(String r2, Object r3) {
            super(null);
            this.event = 21;
            this.observer = r3;
            this.uid = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushString16(this.uid);
            pushInt64(ThunderNative.access$100(this.observer));
            return super.marshall();
        }
    }

    private static class YLEadaptToSystemKaraoke extends YLEBase {
        private boolean enable;

        YLEadaptToSystemKaraoke(boolean r2) {
            super(null);
            this.event = 132;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEenableInEarMonitor extends YLEBase {
        private boolean enable;

        YLEenableInEarMonitor(boolean r2) {
            super(null);
            this.event = 101;
            this.enable = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushBool(Boolean.valueOf(this.enable));
            return super.marshall();
        }
    }

    private static class YLEsetEarMonitoringVolume extends YLEBase {
        private int volume;

        YLEsetEarMonitoringVolume(int r2) {
            super(null);
            this.event = 131;
            this.volume = r2;
        }

        @Override // com.thunder.livesdk.helper.ThunderNative.YLEBase, com.thunder.livesdk.helper.Marshallable
        public byte[] marshall() {
            pushInt(this.volume);
            return super.marshall();
        }
    }

    private static class YLNAppMsgDataFailStatus extends YLNBase {
        private YLNAppMsgDataFailStatus() {
        }

        /* synthetic */ YLNAppMsgDataFailStatus(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderAppMsgDataFailStatus(popInt());
        }
    }

    private static class YLNAudioCapture3AData extends YLNBase {
        private YLNAudioCapture3AData() {
        }

        /* synthetic */ YLNAudioCapture3AData(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r7) {
            super.unmarshall(r7);
            this.notification = new ThunderNotification.ThunderAudioCapture3AData(popBytes32(), popInt(), popInt(), popInt(), popBool().booleanValue());
        }
    }

    private static class YLNAudioCapturePcmData extends YLNBase {
        private YLNAudioCapturePcmData() {
        }

        /* synthetic */ YLNAudioCapturePcmData(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r5) {
            super.unmarshall(r5);
            this.notification = new ThunderNotification.ThunderAudioCapturePcmData(popBytes32(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNAudioCaptureStatus extends YLNBase {
        private YLNAudioCaptureStatus() {
        }

        /* synthetic */ YLNAudioCaptureStatus(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderAudioCaptureStatus(popInt());
        }
    }

    private static class YLNAudioCaptureVolume extends YLNBase {
        private YLNAudioCaptureVolume() {
        }

        /* synthetic */ YLNAudioCaptureVolume(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r4) {
            super.unmarshall(r4);
            this.notification = new ThunderNotification.ThunderAudioCaptureVolume(popInt(), popInt(), popInt());
        }
    }

    private static class YLNAudioExtraFailStatus extends YLNBase {
        private YLNAudioExtraFailStatus() {
        }

        /* synthetic */ YLNAudioExtraFailStatus(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderAudioExtraFailStatus(popInt());
        }
    }

    private static class YLNAudioExtraInfo extends YLNBase {
        private YLNAudioExtraInfo() {
        }

        /* synthetic */ YLNAudioExtraInfo(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.ThunderAudioExtraInfo(popString16(), popBytes());
        }
    }

    private static class YLNAudioInputDeviceTestVolume extends YLNBase {
        private YLNAudioInputDeviceTestVolume() {
        }

        /* synthetic */ YLNAudioInputDeviceTestVolume(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderAudioInputDeviceTestVolume(popInt());
        }
    }

    private static class YLNAudioOutputDeviceTestVolume extends YLNBase {
        private YLNAudioOutputDeviceTestVolume() {
        }

        /* synthetic */ YLNAudioOutputDeviceTestVolume(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderAudioOutputDeviceTestVolume(popInt());
        }
    }

    private static class YLNAudioPlayData extends YLNBase {
        private YLNAudioPlayData() {
        }

        /* synthetic */ YLNAudioPlayData(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r8) {
            super.unmarshall(r8);
            this.notification = new ThunderNotification.ThunderAudioPlayData(popString16(), popInt(), popInt(), popInt(), popInt(), popBytes32());
        }
    }

    private static class YLNAudioPlaySpectrumData extends YLNBase {
        private YLNAudioPlaySpectrumData() {
        }

        /* synthetic */ YLNAudioPlaySpectrumData(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderAudioPlaySpectrumData(popBytes32());
        }
    }

    private static class YLNAudioPlayVolume extends YLNBase {
        private YLNAudioPlayVolume() {
        }

        /* synthetic */ YLNAudioPlayVolume(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r5) {
            super.unmarshall(r5);
            int r6 = popInt();
            HashSet r0 = new HashSet();
            if (r6 <= 0) goto L7;
            int r1 = 0;
        L5:
            if (r1 >= r6) goto L7;
            ThunderEventHandler.AudioVolumeInfo r2 = new ThunderEventHandler.AudioVolumeInfo();
            r2.uid = popString16();
            r2.originalVolume = popInt();
            r2.volume = popInt();
            r2.pts = popInt();
            r0.add(r2);
            r1 = r1 + 1;
        L7:
            this.notification = new ThunderNotification.ThunderAudioPlayVolume(popInt(), r0);
        }
    }

    private static class YLNAudioRecordState extends YLNBase {
        private YLNAudioRecordState() {
        }

        /* synthetic */ YLNAudioRecordState(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.ThunderAudioRecordState(popInt(), popInt());
        }
    }

    private static class YLNAudioRenderPcmData extends YLNBase {
        private YLNAudioRenderPcmData() {
        }

        /* synthetic */ YLNAudioRenderPcmData(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r7) {
            super.unmarshall(r7);
            byte[] r2 = popBytes32();
            this.notification = new ThunderNotification.ThunderAudioRenderPcmData(popInt(), r2, popInt(), popInt(), popInt());
        }
    }

    private static class YLNAudioRouteChanged extends YLNBase {
        private YLNAudioRouteChanged() {
        }

        /* synthetic */ YLNAudioRouteChanged(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderAudioRouteChanged(popInt());
        }
    }

    private static class YLNBase extends Marshallable {
        Object notification;

        public YLNBase() {
            super(false);
        }

        public Object get() {
            return this.notification;
        }
    }

    private static class YLNBizAuthRes extends YLNBase {
        private YLNBizAuthRes() {
        }

        /* synthetic */ YLNBizAuthRes(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r4) {
            super.unmarshall(r4);
            this.notification = new ThunderNotification.ThunderBizAuthStreamRes(popBool().booleanValue(), popInt(), popInt());
        }
    }

    private static class YLNConnectionLost extends YLNBase {
        private YLNConnectionLost() {
        }

        /* synthetic */ YLNConnectionLost(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r1) {
            super.unmarshall(r1);
            this.notification = new ThunderNotification.ThunderConnectionLost();
        }
    }

    private static class YLNConnectionStatus extends YLNBase {
        private YLNConnectionStatus() {
        }

        /* synthetic */ YLNConnectionStatus(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderConnectionStatus(popInt());
        }
    }

    private static class YLNDeviceStats extends YLNBase {
        private YLNDeviceStats() {
        }

        /* synthetic */ YLNDeviceStats(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r27) {
            super.unmarshall(r27);
            int r1 = popInt();
            int r2 = popInt();
            int r3 = popInt();
            int r4 = popInt();
            if (com.thunder.livesdk.video.a.a.compareTo("8.0") < 0) goto L5;
            this.notification = new ThunderNotification.ThunderDeviceStats(((double) r1) / 100.0d, 0.0d, ((double) r3) / 100.0d, ((double) r4) / 100.0d);
            return;
        L5:
            this.notification = new ThunderNotification.ThunderDeviceStats(((double) r1) / 100.0d, ((double) r2) / 100.0d, ((double) r3) / 100.0d, ((double) r4) / 100.0d);
        }
    }

    private static class YLNEchoDetectResult extends YLNBase {
        private YLNEchoDetectResult() {
        }

        /* synthetic */ YLNEchoDetectResult(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderEchoDetectResult(popBool().booleanValue());
        }
    }

    private static class YLNFirstAudioFrameSend extends YLNBase {
        private YLNFirstAudioFrameSend() {
        }

        /* synthetic */ YLNFirstAudioFrameSend(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderFirstAudioFrameSend(popInt());
        }
    }

    private static class YLNFirstVideoFrameSend extends YLNBase {
        private YLNFirstVideoFrameSend() {
        }

        /* synthetic */ YLNFirstVideoFrameSend(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderFirstVideoFrameSend(popInt());
        }
    }

    private static class YLNHowlingDetectResult extends YLNBase {
        private YLNHowlingDetectResult() {
        }

        /* synthetic */ YLNHowlingDetectResult(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderHowlingDetectResult(popBool().booleanValue());
        }
    }

    private static class YLNHttpsRequest extends YLNBase {
        private YLNHttpsRequest() {
        }

        /* synthetic */ YLNHttpsRequest(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.ThunderHttpsRequest(popString16(), popInt());
        }
    }

    private static class YLNJoinRoomStatus extends YLNBase {
        private YLNJoinRoomStatus() {
        }

        /* synthetic */ YLNJoinRoomStatus(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r5) {
            super.unmarshall(r5);
            this.notification = new ThunderNotification.ThunderJoinRoomStatus(popString16(), popString16(), popInt(), popInt());
        }
    }

    private static class YLNJoinRoomSuccess extends YLNBase {
        private YLNJoinRoomSuccess() {
        }

        /* synthetic */ YLNJoinRoomSuccess(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r4) {
            super.unmarshall(r4);
            this.notification = new ThunderNotification.ThunderJoinRoomSuccess(popString16(), popString16(), popInt());
        }
    }

    private static class YLNKaraokePlayAndRecordVolume extends YLNBase {
        private YLNKaraokePlayAndRecordVolume() {
        }

        /* synthetic */ YLNKaraokePlayAndRecordVolume(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r5) {
            super.unmarshall(r5);
            this.notification = new ThunderNotification.ThunderKaraokePlayAndRecordVolume(popInt(), popInt(), popInt());
        }
    }

    private static class YLNKaraokePlayStatus extends YLNBase {
        private YLNKaraokePlayStatus() {
        }

        /* synthetic */ YLNKaraokePlayStatus(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.ThunderKaraokePlayStatus(popInt(), popInt());
        }
    }

    private static class YLNKaraokeRecordPitch extends YLNBase {
        private YLNKaraokeRecordPitch() {
        }

        /* synthetic */ YLNKaraokeRecordPitch(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r4) {
            super.unmarshall(r4);
            this.notification = new ThunderNotification.ThunderKaraokeRecordPitch(popInt(), popInt());
        }
    }

    private static class YLNKaraokeScoreOfLastLine extends YLNBase {
        private YLNKaraokeScoreOfLastLine() {
        }

        /* synthetic */ YLNKaraokeScoreOfLastLine(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r5) {
            super.unmarshall(r5);
            this.notification = new ThunderNotification.ThunderKaraokeScoreOfLastLine(popInt(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNLeaveRoom extends YLNBase {
        private YLNLeaveRoom() {
        }

        /* synthetic */ YLNLeaveRoom(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r1) {
            super.unmarshall(r1);
            this.notification = new ThunderNotification.ThunderLeaveRoom();
        }
    }

    private static class YLNLocalAudioPublishStatus extends YLNBase {
        private YLNLocalAudioPublishStatus() {
        }

        /* synthetic */ YLNLocalAudioPublishStatus(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.LocalAudioPublishStatus(popInt());
        }
    }

    private static class YLNLocalAudioStats extends YLNBase {
        private YLNLocalAudioStats() {
        }

        /* synthetic */ YLNLocalAudioStats(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r7) {
            super.unmarshall(r7);
            this.notification = new ThunderNotification.ThunderLocalAudioStats(popInt(), popInt(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNLocalAudioStatusChanged extends YLNBase {
        private YLNLocalAudioStatusChanged() {
        }

        /* synthetic */ YLNLocalAudioStatusChanged(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.LocalAudioStatusChanged(popInt(), popInt());
        }
    }

    private static class YLNLocalSpeakingState extends YLNBase {
        private YLNLocalSpeakingState() {
        }

        /* synthetic */ YLNLocalSpeakingState(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderLocalSpeakingState(popInt());
        }
    }

    private static class YLNLocalVideoPublishStatus extends YLNBase {
        private YLNLocalVideoPublishStatus() {
        }

        /* synthetic */ YLNLocalVideoPublishStatus(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.LocalVideoPublishStatus(popInt());
        }
    }

    private static class YLNLocalVideoStats extends YLNBase {
        private YLNLocalVideoStats() {
        }

        /* synthetic */ YLNLocalVideoStats(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r21) {
            super.unmarshall(r21);
            this.notification = new ThunderNotification.ThunderLocalVideoStats(popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNLocalVideoStatusChanged extends YLNBase {
        private YLNLocalVideoStatusChanged() {
        }

        /* synthetic */ YLNLocalVideoStatusChanged(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.LocalVideoStatusChanged(popInt(), popInt());
        }
    }

    private static class YLNMixAudioExtraInfo extends YLNBase {
        private YLNMixAudioExtraInfo() {
        }

        /* synthetic */ YLNMixAudioExtraInfo(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r6) {
            super.unmarshall(r6);
            String r7 = popString16();
            ArrayList r0 = new ArrayList();
            int r1 = popInt();
            if (r1 <= 0) goto L7;
            int r2 = 0;
        L5:
            if (r2 >= r1) goto L7;
            ThunderEventHandler.MixAudioInfo r3 = new ThunderEventHandler.MixAudioInfo();
            r3.uid = popString16();
            r3.volume = popInt();
            r0.add(r3);
            r2 = r2 + 1;
        L7:
            this.notification = new ThunderNotification.ThunderMixAudioExtraInfo(r7, r0);
        }
    }

    private static class YLNMixVideoExtraInfo extends YLNBase {
        private YLNMixVideoExtraInfo() {
        }

        /* synthetic */ YLNMixVideoExtraInfo(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r7) {
            super.unmarshall(r7);
            String r8 = popString16();
            ArrayList r0 = new ArrayList();
            int r1 = popInt();
            if (r1 <= 0) goto L7;
            int r2 = 0;
        L5:
            if (r2 >= r1) goto L7;
            ThunderEventHandler.MixVideoInfo r3 = new ThunderEventHandler.MixVideoInfo();
            r3.uid = popString16();
            r3.width = popInt();
            r3.height = popInt();
            r3.cropX = popInt();
            r3.cropY = popInt();
            r3.cropW = popInt();
            r3.cropH = popInt();
            r3.layoutX = popInt();
            r3.layoutY = popInt();
            r3.layoutW = popInt();
            r3.layoutH = popInt();
            r3.zOrder = popInt();
            r3.alpha = popInt() / 100.0f;
            r0.add(r3);
            r2 = r2 + 1;
        L7:
            this.notification = new ThunderNotification.ThunderMixVideoExtraInfo(r8, r0);
        }
    }

    private static class YLNNetworkQuality extends YLNBase {
        private YLNNetworkQuality() {
        }

        /* synthetic */ YLNNetworkQuality(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r4) {
            super.unmarshall(r4);
            this.notification = new ThunderNotification.ThunderNetworkQuality(popString16(), popInt(), popInt());
        }
    }

    private static class YLNNetworkStateChange extends YLNBase {
        private YLNNetworkStateChange() {
        }

        /* synthetic */ YLNNetworkStateChange(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderNetworkStateChange(popInt());
        }
    }

    private static class YLNOnBlackCodecConfig extends YLNBase {
        private YLNOnBlackCodecConfig() {
        }

        /* synthetic */ YLNOnBlackCodecConfig(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            VideoConfigManager.instance().notifyBlackCodecConfig(popString16());
        }
    }

    private static class YLNOnVideoConfig extends YLNBase {
        private YLNOnVideoConfig() {
        }

        /* synthetic */ YLNOnVideoConfig(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r15) {
            super.unmarshall(r15);
            HashMap<Integer, VideoLiveConfig> r16 = new HashMap();
            int r0 = popInt();
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L11;
            int r3 = popInt();
            VideoLiveConfig r4 = new VideoLiveConfig();
            r4.entEncode = popInt();
            r4.bframeswitch = popInt();
            r4.intervalSecs = popInt();
            int r5 = popInt();
            ArrayList r6 = new ArrayList();
            int r7 = 0;
        L5:
            if (r7 >= r5) goto L10;
            VideoLiveConfig.ResolutionInfo r8 = new VideoLiveConfig.ResolutionInfo(r4);
            r8.key = popInt();
            r8.isDefault = popInt();
            r8.width = popInt();
            r8.height = popInt();
            r8.frameRate = popInt();
            r8.bframeNum = popInt();
            r8.encode_id = popInt();
            r8.encode_param = popString16();
            r8.previewWidth = popInt();
            r8.previewHeight = popInt();
            r8.previewFrameRate = popInt();
            r8.codeRate = popInt();
            r8.maxrate = popInt();
            r8.minrate = popInt();
            r8.currate = popInt();
            r8.description = popString16();
            r8.transcoding = popInt();
            int r9 = popInt();
            ArrayList r10 = new ArrayList();
            int r11 = 0;
        L7:
            if (r11 >= r9) goto L9;
            VideoLiveConfig.ModifyInfo r12 = new VideoLiveConfig.ModifyInfo(r4);
            r12.width = popInt();
            r12.height = popInt();
            r12.maxCodeRate = popInt();
            r12.minCodeRate = popInt();
            r12.encode_id = popInt();
            r12.encode_param = popString16();
            r12.maxFrameRate = popInt();
            r12.minFrameRate = popInt();
            r10.add(r12);
            r11 = r11 + 1;
            goto L7
        L9:
            r8.modifyConfig = r10;
            r6.add(r8);
            r7 = r7 + 1;
            goto L5
        L10:
            r4.resolutions = r6;
            r16.put(Integer.valueOf(r3), r4);
            r2 = r2 + 1;
            goto L3
        L11:
            VideoConfigManager.instance().notifyVideoConfig(r16);
        }
    }

    private static class YLNPrivateCallBack extends YLNBase {
        private YLNPrivateCallBack() {
        }

        /* synthetic */ YLNPrivateCallBack(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.ThunderPrivateCallBack(popInt(), popString16());
        }
    }

    private static class YLNPublishStreamToCdnStatus extends YLNBase {
        private YLNPublishStreamToCdnStatus() {
        }

        /* synthetic */ YLNPublishStreamToCdnStatus(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.ThunderPublishStreamToCdnStatus(popString16(), popInt());
        }
    }

    private static class YLNRemoteAudioPlay extends YLNBase {
        private YLNRemoteAudioPlay() {
        }

        /* synthetic */ YLNRemoteAudioPlay(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.ThunderRemoteAudioPlay(popString16(), popInt());
        }
    }

    private static class YLNRemoteAudioStateChanged extends YLNBase {
        private YLNRemoteAudioStateChanged() {
        }

        /* synthetic */ YLNRemoteAudioStateChanged(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r5) {
            super.unmarshall(r5);
            this.notification = new ThunderNotification.ThunderRemoteAudioStateChanged(popString16(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNRemoteAudioStats extends YLNBase {
        private YLNRemoteAudioStats() {
        }

        /* synthetic */ YLNRemoteAudioStats(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r13) {
            super.unmarshall(r13);
            this.notification = new ThunderNotification.RemoteAudioStats(popString16(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNRemoteAudioStopped extends YLNBase {
        private YLNRemoteAudioStopped() {
        }

        /* synthetic */ YLNRemoteAudioStopped(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r4) {
            super.unmarshall(r4);
            this.notification = new ThunderNotification.ThunderRemoteAudioStopped(popString16(), popString16(), popBool().booleanValue());
        }
    }

    private static class YLNRemoteVideoPlay extends YLNBase {
        private YLNRemoteVideoPlay() {
        }

        /* synthetic */ YLNRemoteVideoPlay(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r5) {
            super.unmarshall(r5);
            this.notification = new ThunderNotification.ThunderRemoteVideoPlay(popString16(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNRemoteVideoStateChanged extends YLNBase {
        private YLNRemoteVideoStateChanged() {
        }

        /* synthetic */ YLNRemoteVideoStateChanged(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r5) {
            super.unmarshall(r5);
            this.notification = new ThunderNotification.ThunderRemoteVideoStateChanged(popString16(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNRemoteVideoStats extends YLNBase {
        private YLNRemoteVideoStats() {
        }

        /* synthetic */ YLNRemoteVideoStats(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r17) {
            super.unmarshall(r17);
            this.notification = new ThunderNotification.RemoteVideoStats(popString16(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNRemoteVideoStopped extends YLNBase {
        private YLNRemoteVideoStopped() {
        }

        /* synthetic */ YLNRemoteVideoStopped(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r4) {
            super.unmarshall(r4);
            this.notification = new ThunderNotification.ThunderRemoteVideoStopped(popString16(), popString16(), popBool().booleanValue());
        }
    }

    private static class YLNRemoteVideoTransId extends YLNBase {
        private YLNRemoteVideoTransId() {
        }

        /* synthetic */ YLNRemoteVideoTransId(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r7) {
            super.unmarshall(r7);
            new String();
            new String();
            ArrayList r8 = new ArrayList();
            String r0 = popString16();
            String r1 = popString16();
            int r2 = popInt();
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L5;
            ThunderRtcVideoTransParam r4 = new ThunderRtcVideoTransParam();
            r4.rtcVideoTransId = popInt();
            r4.width = popInt();
            r4.height = popInt();
            r4.frameRate = popInt();
            r4.bitrate = popInt();
            r4.codecType = popInt();
            r4.audienceMode = popInt();
            r4.transDynamicRangeType = popInt();
            r8.add(r4);
            r3 = r3 + 1;
            goto L3
        L5:
            this.notification = new ThunderNotification.ThunderRemoteVideoTransId(r0, r1, r8);
        }
    }

    private static class YLNRoomStats extends YLNBase {
        private YLNRoomStats() {
        }

        /* synthetic */ YLNRoomStats(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r21) {
            super.unmarshall(r21);
            this.notification = new ThunderNotification.RoomStats(popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNSdkAuthRes extends YLNBase {
        private YLNSdkAuthRes() {
        }

        /* synthetic */ YLNSdkAuthRes(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderSdkAuthRes(popInt());
        }
    }

    private static class YLNSetSubscribeVideoTransIdResult extends YLNBase {
        private YLNSetSubscribeVideoTransIdResult() {
        }

        /* synthetic */ YLNSetSubscribeVideoTransIdResult(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r4) {
            super.unmarshall(r4);
            new String();
            this.notification = new ThunderNotification.ThunderSetSubscribeVideoTransIdResult(popString16(), popInt(), popInt());
        }
    }

    private static class YLNSwitchVideoTransIdResult extends YLNBase {
        private YLNSwitchVideoTransIdResult() {
        }

        /* synthetic */ YLNSwitchVideoTransIdResult(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r5) {
            super.unmarshall(r5);
            new String();
            this.notification = new ThunderNotification.ThunderSwitchVideoTransIdResult(popString16(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNTokenRequest extends YLNBase {
        private YLNTokenRequest() {
        }

        /* synthetic */ YLNTokenRequest(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r1) {
            super.unmarshall(r1);
            this.notification = new ThunderNotification.ThunderTokenRequest();
        }
    }

    private static class YLNTokenWillExpire extends YLNBase {
        private YLNTokenWillExpire() {
        }

        /* synthetic */ YLNTokenWillExpire(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderTokenWillExpire(popString16());
        }
    }

    private static class YLNUserAppMsgData extends YLNBase {
        private YLNUserAppMsgData() {
        }

        /* synthetic */ YLNUserAppMsgData(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r4) {
            super.unmarshall(r4);
            this.notification = new ThunderNotification.ThunderUserAppMsgData(popInt(), popString16UTF8(), popString16());
        }
    }

    private static class YLNUserBanned extends YLNBase {
        private YLNUserBanned() {
        }

        /* synthetic */ YLNUserBanned(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderUserBanned(popBool().booleanValue());
        }
    }

    private static class YLNUserJoined extends YLNBase {
        private YLNUserJoined() {
        }

        /* synthetic */ YLNUserJoined(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.ThunderUserJoined(popString16(), popInt());
        }
    }

    private static class YLNUserOffline extends YLNBase {
        private YLNUserOffline() {
        }

        /* synthetic */ YLNUserOffline(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.ThunderUserOffline(popString16(), popInt());
        }
    }

    private static class YLNUserRoleChanged extends YLNBase {
        private YLNUserRoleChanged() {
        }

        /* synthetic */ YLNUserRoleChanged(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.ThunderUserRoleChanged(popInt(), popInt());
        }
    }

    private static class YLNVideoCaptureExposureChanged extends YLNBase {
        private YLNVideoCaptureExposureChanged() {
        }

        /* synthetic */ YLNVideoCaptureExposureChanged(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r5) {
            super.unmarshall(r5);
            this.notification = new ThunderNotification.ThunderVideoCaptureExposureChanged(popInt(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNVideoCaptureFocusChanged extends YLNBase {
        private YLNVideoCaptureFocusChanged() {
        }

        /* synthetic */ YLNVideoCaptureFocusChanged(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r5) {
            super.unmarshall(r5);
            this.notification = new ThunderNotification.ThunderVideoCaptureFocusChanged(popInt(), popInt(), popInt(), popInt());
        }
    }

    private static class YLNVideoCaptureStatus extends YLNBase {
        private YLNVideoCaptureStatus() {
        }

        /* synthetic */ YLNVideoCaptureStatus(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r2) {
            super.unmarshall(r2);
            this.notification = new ThunderNotification.ThunderVideoCaptureStatus(popInt());
        }
    }

    private static class YLNVideoExtraInfo extends YLNBase {
        private YLNVideoExtraInfo() {
        }

        /* synthetic */ YLNVideoExtraInfo(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r3) {
            super.unmarshall(r3);
            this.notification = new ThunderNotification.ThunderVideoExtraInfo(popString16(), popBytes());
        }
    }

    private static class YLNVideoSizeChange extends YLNBase {
        private YLNVideoSizeChange() {
        }

        /* synthetic */ YLNVideoSizeChange(AnonymousClass1 r1) {
            this();
        }

        @Override // com.thunder.livesdk.helper.Marshallable
        public void unmarshall(byte[] r4) {
            super.unmarshall(r4);
            this.notification = new ThunderNotification.ThunderVideoSizeChange(popString16(), popInt(), popInt());
        }
    }

    static {
        isInit = Boolean.FALSE;
        s_audioCaptureVolumeNotificationCount = 0;
        s_audioPlayVolumeNotificationCount = 0;
        s_playRuntimeNotificationCount = 0;
        s_publishRuntimeNotificationCount = 0;
        s_audioExtraInfoNotificationCount = 0;
    }

    public ThunderNative() {
    }

    private static native String LiveEngineTranscodingCfgByMode(int r0);

    private static native Object ThunderCaptureLocalScreenShot();

    private static native Object ThunderCaptureRemoteScreenShot(String r0);

    private static native Object ThunderGetAllVideoEncoderParam();

    private static native Object ThunderGetVideoEncoderParamByGear(int r0, int r1);

    private static native int ThunderSetCaptureReplaceImage(Object r0);

    private static long YLEProcess(YLEBase r5) {
        d r0 = new d(4096, e.a());
        byte[] r1 = r5.HPmarshall(r0);
        ByteBuffer r2 = r0.b();
        int r3 = r2.position();
        long r4 = YYLiveSdkProcess(r5.event(), r1, r3);
        r2.position(0);
        r0.c();
        return r4;
    }

    private static native long YYLiveObjectToPtr(Object r0);

    private static native int YYLiveRegisterAudioEncodedObserver(IAudioEncodedFrameObserver r0);

    private static native void YYLiveRegisterAudioObserver(IAudioFrameObserver r0);

    private static native void YYLiveRegisterAudioObserverExtra(IThunderAudioFrameObserver r0);

    private static native int YYLiveRegisterCustomServiceChannel(IThunderCustomServiceChannel r0);

    private static native void YYLiveSdkFini();

    private static native String YYLiveSdkGetVersion();

    private static native int YYLiveSdkGetVersionInt();

    private static native int YYLiveSdkInit(Context r0, byte[] r1, int r2);

    private static native long YYLiveSdkProcess(int r0, byte[] r1, int r2);

    public static native void YYSetCFunctionPoints(long[] r0);

    public static native void YYSetLoadVideoState(boolean r0);

    static /* synthetic */ long access$100(Object r2) {
        return YYLiveObjectToPtr(r2);
    }

    public static int adaptToSystemKaraoke(boolean r2) {
        return (int) YLEProcess(new YLEadaptToSystemKaraoke(r2));
    }

    public static int attachVideoCapture(Object r1, int r2) {
        return (int) YLEProcess(new YLEAttachVideoCapture(r1, r2));
    }

    public static void audioFileClose(long r2) {
        YLEProcess(new YLEAudioFileEventCommon(36, r2));
    }

    public static void audioFileEnablePublish(long r1, boolean r3) {
        YLEProcess(new YLEAudioFileEnablePublish(r1, r3));
    }

    public static long audioFileGetAudioTrackCount(long r2) {
        return YLEProcess(new YLEAudioFileEventCommon(55, r2));
    }

    public static long audioFileGetCurrentPlayTime(long r2) {
        return YLEProcess(new YLEAudioFileEventCommon(43, r2));
    }

    public static long audioFileGetPlayerLocalVolume(long r2) {
        return YLEProcess(new YLEAudioFileEventCommon(58, r2));
    }

    public static long audioFileGetPlayerPublishVolume(long r2) {
        return YLEProcess(new YLEAudioFileEventCommon(59, r2));
    }

    public static long audioFileGetTotalTime(long r2) {
        return YLEProcess(new YLEAudioFileEventCommon(42, r2));
    }

    public static void audioFileInfoCallback(Object r1, int r2, int r3, int r4, int r5) {
        if ((r1 instanceof ThunderAudioFilePlayer) == false) goto L6;
        ((ThunderAudioFilePlayer) r1).notifyAudioFileInfo(r2, r3, r4, r5);
        return;
    }

    public static long audioFileOpen(long r1, String r3) {
        return YLEProcess(new YLEAudioFileOpen(r1, r3));
    }

    public static void audioFilePause(long r2) {
        YLEProcess(new YLEAudioFileEventCommon(39, r2));
    }

    public static void audioFilePlay(long r2) {
        YLEProcess(new YLEAudioFileEventCommon(37, r2));
    }

    public static void audioFilePlayCallback(Object r1, int r2, int r3) {
        if ((r1 instanceof ThunderAudioFilePlayer) == false) goto L6;
        ((ThunderAudioFilePlayer) r1).onPlayEvent(r2, r3);
        return;
    }

    public static void audioFilePlayVolumeCallback(Object r8, int r9, int r10, int r11) {
        if ((r8 instanceof ThunderAudioFilePlayer) == false) goto L6;
        ((ThunderAudioFilePlayer) r8).onAudioFileVolume(r9, r10, r11);
        return;
    }

    public static void audioFileResume(long r2) {
        YLEProcess(new YLEAudioFileEventCommon(40, r2));
    }

    public static void audioFileSeek(long r1, long r3) {
        YLEProcess(new YLEAudioFileSeek(r1, r3));
    }

    public static long audioFileSelectAudioTrack(long r1, int r3) {
        return YLEProcess(new YLEAudioFileSelectAudioTrack(r1, r3));
    }

    public static long audioFileSetLooping(long r1, int r3) {
        return YLEProcess(new YLEAudioFileSetLooping(r1, r3));
    }

    public static void audioFileSetPlayVolume(long r1, int r3) {
        YLEProcess(new YLEAudioFileSetPlayVolume(r1, r3));
    }

    public static int audioFileSetPlayerLocalVolume(long r1, int r3) {
        return (int) YLEProcess(new YLEAudioFileSetPlayerLocalVolume(r1, r3));
    }

    public static int audioFileSetPlayerPublishVolume(long r1, int r3) {
        return (int) YLEProcess(new YLEAudioFileSetPlayerPublishVolume(r1, r3));
    }

    public static void audioFileSetPosition(long r7, int r9, int r10, float r11) {
        YLEProcess(new YLEAudioFileSetPosition(r7, r9, r10, r11));
    }

    public static void audioFileSetSemitone(long r1, float r3) {
        YLEProcess(new YLEAudioFileSetSemitone(r1, r3));
    }

    public static void audioFileSetTempo(long r1, float r3) {
        YLEProcess(new YLEAudioFileSetTempo(r1, r3));
    }

    public static void audioFileStop(long r2) {
        YLEProcess(new YLEAudioFileEventCommon(38, r2));
    }

    public static int audioPcmPlayPullDataCallback(Object r1, ByteBuffer r2) {
        if ((r1 instanceof ThunderAudioPcmPlayer) == true) goto L5;
        return 0;
    L5:
        return ((ThunderAudioPcmPlayer) r1).pullAudioPcmDataCallback(r2);
    }

    public static void audioPcmPlayVolumeCallback(Object r2, int r3, int r4) {
        if ((r2 instanceof ThunderAudioPcmPlayer) == false) goto L6;
        ((ThunderAudioPcmPlayer) r2).audioPcmVolumeInfoCallback(r3, r4);
        return;
    }

    public static long audioPcmPlayerOpen(long r7, String r9, int r10, int r11) {
        return YLEProcess(new YLEAudioPcmPlayerOpen(r7, r9, r10, r11));
    }

    public static void audioPcmSetTotalTime(long r1, long r3) {
        YLEProcess(new YLEAudioPcmSetTotalTime(r1, r3));
    }

    public static Bitmap captureLocalScreenShot() {
        Object r0 = ThunderCaptureLocalScreenShot();
        if ((r0 instanceof Bitmap) == true) goto L5;
        return null;
    L5:
        return (Bitmap) r0;
    }

    public static Bitmap captureRemoteScreenShot(String r1) {
        Object r2 = ThunderCaptureRemoteScreenShot(r1);
        if ((r2 instanceof Bitmap) == true) goto L5;
        return null;
    L5:
        return (Bitmap) r2;
    }

    public static int changeRemoteVideoStreamType(String r1, int r2) {
        return (int) YLEProcess(new YLEChangeRemoteVideoStreamType(r1, r2));
    }

    public static void changeScreenLiveMode(boolean r1, Object r2) {
        YLEProcess(new YLEChangeScreenLiveMode(r1, r2));
    }

    public static long createAudioFilePlayer(Object r2) {
        return YLEProcess(new YLECreateAudioFilePlayer(r2));
    }

    public static long createAudioPcmPlayer(Object r2) {
        return YLEProcess(new YLECreateAudioPcmPlayer(r2));
    }

    public static long destroyAudioFilePlayer(long r2) {
        return YLEProcess(new YLEAudioFileEventCommon(51, r2));
    }

    public static int enableAGC(boolean r2) {
        return (int) YLEProcess(new YLEEnableAudioAGC(r2));
    }

    public static int enableAIDenoise(boolean r2) {
        return (int) YLEProcess(new YLEEnableAIDenoise(r2));
    }

    public static void enableAudioDataIndication(boolean r1) {
        YLEProcess(new YLEEnableAudioDataIndication(r1));
    }

    public static void enableAudioFileVolumeCallback(long r1, boolean r3, int r4) {
        YLEProcess(new YLEEnableAudioFileVolumeCallback(r1, r3, r4));
    }

    public static int enableAudioPlaySpectrum(boolean r2) {
        return (int) YLEProcess(new YLEEnableAudioPlaySpectrum(r2));
    }

    public static int enableCapture3ADataCallBack(boolean r1, int r2, int r3, boolean r4) {
        return (int) YLEProcess(new YLEEnableCapture3ADataCallBack(r1, r2, r3, r4));
    }

    public static int enableCapturePcmDataCallBack(boolean r1, int r2, int r3) {
        return (int) YLEProcess(new YLEEnableCapturePcmDataCallBack(r1, r2, r3));
    }

    public static int enableCompressor(boolean r2) {
        return (int) YLEProcess(new YLEEnableCompressor(r2));
    }

    public static int enableEchoDetector(boolean r2) {
        return (int) YLEProcess(new YLEEnableEchoDetector(r2));
    }

    public static int enableEqualizer(boolean r2) {
        return (int) YLEProcess(new YLEEnableEqualizer(r2));
    }

    public static int enableHowlingDetector(boolean r2) {
        return (int) YLEProcess(new YLEEnableHowlingDetector(r2));
    }

    public static int enableInEarMonitor(boolean r2) {
        return (int) YLEProcess(new YLEenableInEarMonitor(r2));
    }

    public static int enableKaraokeAccompanyPublish(boolean r2) {
        return (int) YLEProcess(new YLEEnableKaraokeAccompanyPublish(r2));
    }

    public static int enableKaraokeMixFilePlay(boolean r2) {
        return (int) YLEProcess(new YLEEnableKaraokeMixFilePlay(r2));
    }

    public static int enableKaraokeScore(boolean r2) {
        return (int) YLEProcess(new YLEEnableKaraokeScore(r2));
    }

    public static int enableKaraokeVolumeNotify(boolean r1, int r2) {
        return (int) YLEProcess(new YLEEnableKaraokeVolumeNotify(r1, r2));
    }

    public static int enableLimiter(boolean r2) {
        return (int) YLEProcess(new YLEEnableLimiter(r2));
    }

    public static int enableLocalDualStreamMode(boolean r2) {
        return (int) YLEProcess(new YLEEnableLocalDualStreamMode(r2));
    }

    public static int enableLocalSpeakingDetector(boolean r2) {
        return (int) YLEProcess(new YLEEnableLocalSpeakingDetector(r2));
    }

    public static int enableLoudSpeaker(boolean r2) {
        return (int) YLEProcess(new YLEEnableLoudSpeaker(r2));
    }

    public static int enableMicDenoise(boolean r2) {
        return (int) YLEProcess(new YLEEnableMicDenoise(r2));
    }

    public static int enableMixVideoExtraInfo(boolean r2) {
        return (int) YLEProcess(new YLEEnableMixVideoExtraInfo(r2));
    }

    public static boolean enableRenderPcmDataCallBack(boolean r2, int r3, int r4) {
        if (0 != YLEProcess(new YLEEnableRenderPcmDataCallBack(r2, r3, r4))) goto L5;
        return true;
    L5:
        return false;
    }

    public static int enableReverb(boolean r2) {
        return (int) YLEProcess(new YLEEnableReverb(r2));
    }

    public static int enableVideoPublishBufferProcess(boolean r2) {
        return (int) YLEProcess(new YLEEnableVideoPublishBufferProcess(r2));
    }

    public static int enableVoicePosition(boolean r2) {
        return (int) YLEProcess(new YLEEnableVoicePosition(r2));
    }

    public static int enableWebSdkCompatibility(boolean r2) {
        return (int) YLEProcess(new YLEEnableWebSdkCompatibility(r2));
    }

    public static void enterBackground() {
        YLEProcess(new YLEEnterBackground());
    }

    public static void enterForeground() {
        YLEProcess(new YLEEnterForeground());
    }

    public static void fini() {
        isInit = Boolean.FALSE;
        s_notificationLock.lock();
        s_notificationDispatcher = null;     // Catch: Throwable -> L6
        s_notificationLock.unlock();
        YYLiveSdkFini();
        return;
    L6:
        th = move-exception;
        s_notificationLock.unlock();
        throw th;
    }

    public static int getAbroadNetWorkStrategy() {
        return (int) YLEProcess(new YLEGetAbroadNetWorkStrategy());
    }

    public static ArrayList<ThunderVideoEncodeParamConfiguration> getAllVideoEncoderParam() {
        return (ArrayList) ThunderGetAllVideoEncoderParam();
    }

    public static int getAppCpuSupportMode() {
        return (int) YLEProcess(new YLEGetAppCpuSupportMode());
    }

    public static int getBeautifyLevel() {
        return (int) YLEProcess(new YLEGetBeautifyLevel());
    }

    public static float getCameraMaxZoomFactor() {
        return (YLEProcess(new YLEGetCameraMaxZoomFactor()) * 1.0f) / 1000000.0f;
    }

    public static int getConnectionStatus() {
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("ycall-Java", "getConnectionStatus");
    L6:
        return (int) YLEProcess(new YLEGetConnectionStatus());
    }

    public static int getH264SupportMode() {
        return (int) YLEProcess(new YLEGetH264SupportMode());
    }

    public static int getH265SupportMode() {
        return (int) YLEProcess(new YLEGetH265SupportMode());
    }

    public static int getHardDecodeDirectRenderConfig() {
        return (int) YLEProcess(new YLEGetHardDecodeRenderMode());
    }

    public static boolean getLoudSpeakerEnabled() {
        if (((int) YLEProcess(new YLEGetLoudSpeakerEnabled())) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static int getOrientation() {
        return (int) YLEProcess(new YLEGetOrientation());
    }

    public static int getPlayingVideoTransId(String r2) {
        return (int) YLEProcess(new YLEGetPlayingVideoTransId(r2));
    }

    public static int getUserRole() {
        return (int) YLEProcess(new YLEGetUserRole());
    }

    public static String getVersion() {
        return YYLiveSdkGetVersion();
    }

    public static ThunderVideoEncodeParam getVideoEncoderParamByGear(int r0, int r1) {
        Object r2 = ThunderGetVideoEncoderParamByGear(r0, r1);
        if ((r2 instanceof ThunderVideoEncodeParam) == true) goto L5;
        return null;
    L5:
        return (ThunderVideoEncodeParam) r2;
    }

    public static long getkaraokeCurrentTime() {
        return YLEProcess(new YLEGetkaraokeCurrentTime());
    }

    public static long getkaraokeTotalTime() {
        return YLEProcess(new YLEGetkaraokeTotalTime());
    }

    public static int init(long r9, long r11, int r13, int r14, Context r15, com.thunder.livesdk.e r16, NotificationDispatcher r17) {
        if (s_notificationLock != null) goto L5;
        s_notificationLock = new ReentrantLock();
    L5:
        s_notificationLock.lock();
        s_notificationDispatcher = r17;     // Catch: Throwable -> L9
        s_notificationLock.unlock();
        YLESdkInit r0 = new YLESdkInit(r9, r11, r13, r14, r16);
        d r1 = new d(4096, e.a());
        byte[] r2 = r0.HPmarshall(r1);
        ByteBuffer r3 = r1.b();
        int r4 = YYLiveSdkInit(r15, r2, r3.position());
        r3.position(0);
        r1.c();
        isInit = Boolean.TRUE;
        return r4;
    L9:
        th = move-exception;
        s_notificationLock.unlock();
        throw th;
    }

    public static int initMultiPlayerViewLayout(ThunderMultiVideoViewParam r1, int r2, Object r3) {
        return (int) YLEProcess(new YLEInitMultiPlayerViewLayout(r1, r2, r3));
    }

    public static int initStartCapture() {
        return (int) YLEProcess(new YLEInitStartCapture());
    }

    public static int isAudioCaptureEnabled() {
        return (int) YLEProcess(new YLEIsAudioCaptureEnabled());
    }

    public static boolean isCameraAutoFocusFaceModeSupported() {
        if (((int) YLEProcess(new YLEIsCameraAutoFocusFaceModeSupported())) != 0) goto L5;
        return false;
    L5:
        return true;
    }

    public static boolean isCameraManualExposurePositionSupported() {
        if (((int) YLEProcess(new YLEIsCameraManualExposurePositionSupported())) != 0) goto L5;
        return false;
    L5:
        return true;
    }

    public static boolean isCameraManualFocusPositionSupported() {
        if (((int) YLEProcess(new YLEIsCameraManualFocusPositionSupported())) != 0) goto L5;
        return false;
    L5:
        return true;
    }

    public static boolean isCameraOpen() {
        if (((int) YLEProcess(new YLEIsCameraOpen())) != 0) goto L5;
        return false;
    L5:
        return true;
    }

    public static boolean isCameraTorchSupported() {
        if (((int) YLEProcess(new YLEIsCameraTorchSupported())) != 0) goto L5;
        return false;
    L5:
        return true;
    }

    public static boolean isCameraZoomSupported() {
        if (((int) YLEProcess(new YLEIsCameraZoomSupported())) != 0) goto L5;
        return false;
    L5:
        return true;
    }

    public static boolean isFrontCamera() {
        if (((int) YLEProcess(new YLEIsFrontCamera())) != 0) goto L5;
        return false;
    L5:
        return true;
    }

    public static int joinRoom(byte[] r1, String r2, String r3) {
        return (int) YLEProcess(new YLEJoinLiveEngineRoom(r1, r2, r3));
    }

    public static int karaokePause() {
        return (int) YLEProcess(new YLEKaraokePause());
    }

    public static int karaokeResume() {
        return (int) YLEProcess(new YLEKaraokeResume());
    }

    public static int karaokeSeek(long r1) {
        return (int) YLEProcess(new YLEKaraokeSeek(r1));
    }

    public static int karaokeStart() {
        return (int) YLEProcess(new YLEKaraokeStart());
    }

    public static int karaokeStop() {
        return (int) YLEProcess(new YLEKaraokeStop());
    }

    public static int leaveRoom() {
        return (int) YLEProcess(new YLELeaveRoom());
    }

    public static void logCallback(int r2, byte[] r3, byte[] r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L10;
        IThunderLogCallback r0 = s_logCallback;
        if (r0 == null) goto L11;
        r0.onThunderLogWithLevel(r2, new String(r3), new String(r4));
        return;
    L11:
        return;
    L10:
        return;
    }

    public static void logText(int r1, int r2, String r3, String r4) {
        YLEProcess(new YLELogText(r1, r2, r3, r4));
    }

    public static int makeBehaviorEvent(String r1, String r2, String r3, int r4) {
        return (int) YLEProcess(new YLEMakeBehaviorEvent(r1, r2, r3, r4));
    }

    public static boolean micDenoiseEnabled() {
        if (((int) YLEProcess(new YLEIsMicDenoiseEnable())) != 0) goto L5;
        return false;
    L5:
        return true;
    }

    public static void notificationCallback(int r6, byte[] r7) {
        s_notificationLock.lock();
    L97:
        th = move-exception;
        s_notificationLock.unlock();
        throw th;
    L4:
        if (s_notificationDispatcher != null) goto L7;
    L5:
        s_notificationLock.unlock();
        return;
    L7:
        int r1 = 0;
        AnonymousClass1 r2 = null;
        if (r6 != 1000) goto L10;
        YLNBase r3 = new YLNOnVideoConfig(r2);     // Catch: Throwable -> L97
    L87:
        r3.unmarshall(r7);     // Catch: Throwable -> L97
        if (r6 >= 1000) goto L94;
        Object[] r8 = s_notificationDispatcher.collectNotificationHandlers();     // Catch: Throwable -> L97
        if (r8 == null) goto L94;
        int r0 = r8.length;     // Catch: Throwable -> L97
    L92:
        if (r1 >= r0) goto L94;
        Object r4 = r8[r1];     // Catch: Throwable -> L97
        Message r5 = Message.obtain();     // Catch: Throwable -> L97
        r5.what = r6;     // Catch: Throwable -> L97
        r5.obj = r3.get();     // Catch: Throwable -> L97
        ((Handler) r4).sendMessage(r5);     // Catch: Throwable -> L97
        r1 = r1 + 1;     // Catch: Throwable -> L97
    L94:
        r3.release();     // Catch: Throwable -> L97
        s_notificationLock.unlock();
        return;
    L10:
        if (r6 == 1001) goto L83;
        switch(r6) {
            case 0: goto L81;
            case 1: goto L80;
            case 2: goto L79;
            case 3: goto L78;
            case 4: goto L77;
            case 5: goto L76;
            case 6: goto L75;
            case 7: goto L74;
            case 8: goto L73;
            case 9: goto L72;
            case 10: goto L71;
            case 11: goto L70;
            case 12: goto L69;
            case 13: goto L68;
            case 14: goto L67;
            case 15: goto L66;
            case 16: goto L65;
            case 17: goto L64;
            case 18: goto L63;
            case 19: goto L62;
            case 20: goto L61;
            case 21: goto L60;
            case 22: goto L59;
            case 23: goto L58;
            case 24: goto L57;
            case 25: goto L56;
            case 26: goto L55;
            case 27: goto L54;
            case 28: goto L53;
            case 29: goto L52;
            case 30: goto L51;
            case 31: goto L50;
            case 32: goto L49;
            case 33: goto L48;
            case 34: goto L47;
            case 35: goto L46;
            case 36: goto L45;
            case 37: goto L44;
            case 38: goto L43;
            case 39: goto L42;
            case 40: goto L41;
            case 41: goto L40;
            case 42: goto L39;
            case 43: goto L38;
            case 44: goto L37;
            case 45: goto L36;
            case 46: goto L35;
            case 47: goto L34;
            case 48: goto L33;
            case 49: goto L32;
            case 50: goto L31;
            case 51: goto L30;
            case 52: goto L29;
            case 53: goto L28;
            case 54: goto L27;
            case 55: goto L26;
            case 56: goto L25;
            case 57: goto L24;
            case 58: goto L23;
            case 59: goto L22;
            case 60: goto L21;
            case 61: goto L20;
            case 62: goto L19;
            case 63: goto L18;
            case 64: goto L17;
            case 65: goto L16;
            case 66: goto L15;
            case 67: goto L14;
            case 68: goto L13;
            default: goto L12;
        };
    L12:
        ThunderLog.warn("ycallback-Java", "unknown notification type %d", new Object[]{Integer.valueOf(r6)});     // Catch: Throwable -> L97
        goto L5
    L13:
        r3 = new YLNJoinRoomStatus(r2);     // Catch: Throwable -> L97
        goto L87
    L14:
        r3 = new YLNKaraokeRecordPitch(r2);     // Catch: Throwable -> L97
        goto L87
    L15:
        r3 = new YLNKaraokeScoreOfLastLine(r2);     // Catch: Throwable -> L97
        goto L87
    L16:
        r3 = new YLNKaraokePlayAndRecordVolume(r2);     // Catch: Throwable -> L97
        goto L87
    L17:
        r3 = new YLNKaraokePlayStatus(r2);     // Catch: Throwable -> L97
        goto L87
    L18:
        r3 = new YLNAudioCapture3AData(r2);     // Catch: Throwable -> L97
        goto L87
    L19:
        r3 = new YLNLocalVideoPublishStatus(r2);     // Catch: Throwable -> L97
        goto L87
    L20:
        r3 = new YLNLocalAudioPublishStatus(r2);     // Catch: Throwable -> L97
        goto L87
    L21:
        r3 = new YLNSwitchVideoTransIdResult(r2);     // Catch: Throwable -> L97
        goto L87
    L22:
        r3 = new YLNSetSubscribeVideoTransIdResult(r2);     // Catch: Throwable -> L97
        goto L87
    L23:
        r3 = new YLNRemoteVideoTransId(r2);     // Catch: Throwable -> L97
        goto L87
    L24:
        r3 = new YLNLocalSpeakingState(r2);     // Catch: Throwable -> L97
        goto L87
    L25:
        r3 = new YLNUserRoleChanged(r2);     // Catch: Throwable -> L97
        goto L87
    L26:
        r3 = new YLNAudioRecordState(r2);     // Catch: Throwable -> L97
        goto L87
    L27:
        r3 = new YLNPrivateCallBack(r2);     // Catch: Throwable -> L97
        goto L87
    L28:
        r3 = new YLNVideoCaptureExposureChanged(r2);     // Catch: Throwable -> L97
        goto L87
    L29:
        r3 = new YLNVideoCaptureFocusChanged(r2);     // Catch: Throwable -> L97
        goto L87
    L30:
        r3 = new YLNAudioOutputDeviceTestVolume(r2);     // Catch: Throwable -> L97
        goto L87
    L31:
        r3 = new YLNAudioInputDeviceTestVolume(r2);     // Catch: Throwable -> L97
        goto L87
    L32:
        r3 = new YLNEchoDetectResult(r2);     // Catch: Throwable -> L97
        goto L87
    L33:
        r3 = new YLNHowlingDetectResult(r2);     // Catch: Throwable -> L97
        goto L87
    L34:
        r3 = new YLNAudioRouteChanged(r2);     // Catch: Throwable -> L97
        goto L87
    L35:
        r3 = new YLNLocalVideoStatusChanged(r2);     // Catch: Throwable -> L97
        goto L87
    L36:
        r3 = new YLNDeviceStats(r2);     // Catch: Throwable -> L97
        goto L87
    L37:
        r3 = new YLNLocalAudioStatusChanged(r2);     // Catch: Throwable -> L97
        goto L87
    L38:
        r3 = new YLNRemoteVideoStateChanged(r2);     // Catch: Throwable -> L97
        goto L87
    L39:
        r3 = new YLNRemoteAudioPlay(r2);     // Catch: Throwable -> L97
        goto L87
    L40:
        r3 = new YLNRemoteAudioStateChanged(r2);     // Catch: Throwable -> L97
        goto L87
    L41:
        r3 = new YLNRemoteAudioStats(r2);     // Catch: Throwable -> L97
        goto L87
    L42:
        r3 = new YLNLocalAudioStats(r2);     // Catch: Throwable -> L97
        goto L87
    L43:
        r3 = new YLNRemoteVideoStats(r2);     // Catch: Throwable -> L97
        goto L87
    L44:
        r3 = new YLNLocalVideoStats(r2);     // Catch: Throwable -> L97
        goto L87
    L45:
        r3 = new YLNVideoCaptureStatus(r2);     // Catch: Throwable -> L97
        goto L87
    L46:
        r3 = new YLNAudioCaptureStatus(r2);     // Catch: Throwable -> L97
        goto L87
    L47:
        r3 = new YLNMixAudioExtraInfo(r2);     // Catch: Throwable -> L97
        goto L87
    L48:
        r3 = new YLNMixVideoExtraInfo(r2);     // Catch: Throwable -> L97
        goto L87
    L49:
        r3 = new YLNVideoExtraInfo(r2);     // Catch: Throwable -> L97
        goto L87
    L50:
        r3 = new YLNAudioExtraFailStatus(r2);     // Catch: Throwable -> L97
        goto L87
    L51:
        r3 = new YLNAudioExtraInfo(r2);     // Catch: Throwable -> L97
        goto L87
    L52:
        r3 = new YLNNetworkQuality(r2);     // Catch: Throwable -> L97
        goto L87
    L53:
        r3 = new YLNUserOffline(r2);     // Catch: Throwable -> L97
        goto L87
    L54:
        r3 = new YLNUserJoined(r2);     // Catch: Throwable -> L97
        goto L87
    L55:
        r3 = new YLNPublishStreamToCdnStatus(r2);     // Catch: Throwable -> L97
        goto L87
    L56:
        r3 = new YLNNetworkStateChange(r2);     // Catch: Throwable -> L97
        goto L87
    L57:
        r3 = new YLNRoomStats(r2);     // Catch: Throwable -> L97
        goto L87
    L58:
        r3 = new YLNConnectionLost(r2);     // Catch: Throwable -> L97
        goto L87
    L59:
        r3 = new YLNConnectionStatus(r2);     // Catch: Throwable -> L97
        goto L87
    L60:
        r3 = new YLNVideoSizeChange(r2);     // Catch: Throwable -> L97
        goto L87
    L61:
        r3 = new YLNRemoteAudioStopped(r2);     // Catch: Throwable -> L97
        goto L87
    L62:
        r3 = new YLNRemoteVideoStopped(r2);     // Catch: Throwable -> L97
        goto L87
    L63:
        r3 = new YLNHttpsRequest(r2);     // Catch: Throwable -> L97
        goto L87
    L64:
        r3 = new YLNAudioRenderPcmData(r2);     // Catch: Throwable -> L97
        goto L87
    L65:
        r3 = new YLNAppMsgDataFailStatus(r2);     // Catch: Throwable -> L97
        goto L87
    L66:
        r3 = new YLNUserAppMsgData(r2);     // Catch: Throwable -> L97
        goto L87
    L67:
        r3 = new YLNAudioCapturePcmData(r2);     // Catch: Throwable -> L97
        goto L87
    L68:
        r3 = new YLNAudioPlaySpectrumData(r2);     // Catch: Throwable -> L97
        goto L87
    L69:
        r3 = new YLNAudioPlayData(r2);     // Catch: Throwable -> L97
        goto L87
    L70:
        r3 = new YLNAudioPlayVolume(r2);     // Catch: Throwable -> L97
        goto L87
    L71:
        r3 = new YLNAudioCaptureVolume(r2);     // Catch: Throwable -> L97
        goto L87
    L72:
        r3 = new YLNTokenWillExpire(r2);     // Catch: Throwable -> L97
        goto L87
    L73:
        r3 = new YLNTokenRequest(r2);     // Catch: Throwable -> L97
        goto L87
    L74:
        r3 = new YLNUserBanned(r2);     // Catch: Throwable -> L97
        goto L87
    L75:
        r3 = new YLNSdkAuthRes(r2);     // Catch: Throwable -> L97
        goto L87
    L76:
        r3 = new YLNBizAuthRes(r2);     // Catch: Throwable -> L97
        goto L87
    L77:
        r3 = new YLNRemoteVideoPlay(r2);     // Catch: Throwable -> L97
        goto L87
    L78:
        r3 = new YLNLeaveRoom(r2);     // Catch: Throwable -> L97
        goto L87
    L79:
        r3 = new YLNJoinRoomSuccess(r2);     // Catch: Throwable -> L97
        goto L87
    L80:
        r3 = new YLNFirstAudioFrameSend(r2);     // Catch: Throwable -> L97
        goto L87
    L81:
        r3 = new YLNFirstVideoFrameSend(r2);     // Catch: Throwable -> L97
        goto L87
    L83:
        if (ThunderEngine.IsLoadVideo() == false) goto L85;
        r3 = new YLNOnBlackCodecConfig(r2);     // Catch: Throwable -> L97
        goto L87
    L85:
        ThunderLog.warn("ycallback-Java", "video unsupported type %d", new Object[]{Integer.valueOf(r6)});     // Catch: Throwable -> L97
        goto L5
    }

    public static void notifyNetState(int r1) {
        YLEProcess(new YLENotifyNetworkState(r1));
    }

    public static int onCrashEvent() {
        return (int) YLEProcess(new YLESetCrashEvent());
    }

    public static int openKaraokeAccompanyFiles(String r1, String r2) {
        return (int) YLEProcess(new YLEOpenKaraokeAccompanyFiles(r1, r2));
    }

    public static int prefetchStreams(String r1, LinkedList<String> r2) {
        return (int) YLEProcess(new YLEPrefetchStreams(r1, r2));
    }

    public static int pushCustomAudioFrame(byte[] r1, long r2) {
        return (int) YLEProcess(new YLEPushCustomAudioFrame(r1, r2));
    }

    public static int queryStreams(LinkedList<String> r2) {
        return (int) YLEProcess(new YLEQueryStreams(r2));
    }

    public static int registerAudioEncodedFrameObserver(IAudioEncodedFrameObserver r0) {
        return YYLiveRegisterAudioEncodedObserver(r0);
    }

    public static void registerAudioFrameObserver(IAudioFrameObserver r0) {
        YYLiveRegisterAudioObserver(r0);
    }

    public static void registerAudioFrameObserverExtra(IThunderAudioFrameObserver r0) {
        YYLiveRegisterAudioObserverExtra(r0);
    }

    public static int registerCustomServiceChannel(IThunderCustomServiceChannel r0) {
        return YYLiveRegisterCustomServiceChannel(r0);
    }

    public static int removeLiveTranscodingTask(String r2) {
        return (int) YLEProcess(new YLERemoveLiveTranscodingTask(r2));
    }

    public static long sendAudioFilePlayerInfo(int r1, int r2, int r3) {
        return YLEProcess(new YLESendAudioFilePlayerInfo(r1, r2, r3));
    }

    public static int sendAudioMediaExtraInfo(byte[] r2) {
        return (int) YLEProcess(new YLESendAudioMediaExtraInfo(r2));
    }

    public static int sendMediaExtraInfo(long r1, byte[] r3) {
        return (int) YLEProcess(new YLESendMediaExtraInfo(r1, r3));
    }

    public static int sendPrivateMediaExtraData(String r2) {
        return (int) YLEProcess(new YLESendPrivateMediaExtraData(r2));
    }

    public static int sendUserAppMsgData(byte[] r2) {
        return (int) YLEProcess(new YLESendUserAppMsgData(r2));
    }

    public static int setAIParameter(String r2) {
        return (int) YLEProcess(new YLESetAIParameter(r2));
    }

    public static int setAreaType(int r3) {
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("ycall-Java", "setAreaType %d", new Object[]{Integer.valueOf(r3)});
    L6:
        return (int) YLEProcess(new YLESetAreaType(r3));
    }

    public static int setAudioCapture3ADataCallbackIntervalMs(int r2) {
        return (int) YLEProcess(new YLESetAudioCapture3ADataCallbackIntervalMs(r2));
    }

    public static int setAudioConfig(int r1, int r2, int r3) {
        return (int) YLEProcess(new YLESetAudioConfig(r1, r2, r3));
    }

    public static int setAudioPlaySpectrumInfo(int r1, int r2) {
        return (int) YLEProcess(new YLESetAudioPlaySpectrumInfo(r1, r2));
    }

    public static int setAudioPublishMode(int r2) {
        return (int) YLEProcess(new YLESetAudioPublishMode(r2));
    }

    public static int setAudioPublishModeEx(int r2) {
        return (int) YLEProcess(new YLESetAudioPublishModeEx(r2));
    }

    public static int setAudioReceiveRange(float r2) {
        return (int) YLEProcess(new YLESetAudioReceiveRange(r2));
    }

    public static int setCameraAutoFocusFaceModeEnabled(boolean r2) {
        return (int) YLEProcess(new YLESetCameraAutoFocusFaceModeEnabled(r2));
    }

    public static int setCameraExposurePosition(float r1, float r2) {
        return (int) YLEProcess(new YLESetCameraExposurePosition(r1, r2));
    }

    public static int setCameraFocusPosition(float r1, float r2) {
        return (int) YLEProcess(new YLESetCameraFocusPosition(r1, r2));
    }

    public static int setCameraTorchOn(boolean r2) {
        return (int) YLEProcess(new YLESetCameraTorchOn(r2));
    }

    public static int setCameraZoomFactor(float r2) {
        return (int) YLEProcess(new YLESetCameraZoomFactor(r2));
    }

    public static int setCaptureReplaceImage(Bitmap r0) {
        return ThunderSetCaptureReplaceImage(r0);
    }

    public static int setCaptureVolumeInterval(int r1, int r2, int r3, int r4) {
        return (int) YLEProcess(new YLESetCaptureVolumeInterval(r1, r2, r3, r4));
    }

    public static int setCompressorParam(int r8, int r9, int r10, int r11, int r12, int r13) {
        return (int) YLEProcess(new YLESetCompressorParam(r8, r9, r10, r11, r12, r13));
    }

    public static int setCustomAudioSource(boolean r1, int r2, int r3) {
        return (int) YLEProcess(new YLESetCustomAudioSource(r1, r2, r3));
    }

    public static int setCustomPublishAppid(int r2) {
        return (int) YLEProcess(new YLESetCustomPublishAppid(r2));
    }

    public static int setCustomStreamName(int r1, String r2) {
        return (int) YLEProcess(new YLESetCustomStreamName(r1, r2));
    }

    public static int setCustomVideoPublishConfig(ThunderPublishVideoConfig r9) {
        return (int) YLEProcess(new YLESetCustomVideoPublishConfig(r9.playType, r9.mode, r9.encodeResolutionWidth, r9.encodeResolutionHeight, r9.encodeBitrate, r9.encodeFrameRate, r9.lowStreamCfgs));
    }

    public static int setDefaultRemoteVideoStreamType(int r2) {
        return (int) YLEProcess(new YLESetDefaultRemoteVideoStreamType(r2));
    }

    public static int setEarMonitoringVolume(int r2) {
        return (int) YLEProcess(new YLEsetEarMonitoringVolume(r2));
    }

    public static int setEqGainsParam(float[] r2) {
        return (int) YLEProcess(new YLESetEqGainsParam(r2));
    }

    public static void setExternalAudioProcessor(long r1) {
        YLEProcess(new YLEAudioSetExternalProcessor(r1));
    }

    public static int setGqGains(int[] r2) {
        return (int) YLEProcess(new YLESetEqGains(r2));
    }

    public static int setHardwareDecodeStatus(int r2) {
        return (int) YLEProcess(new YLESetHardwareDecodeStatus(r2));
    }

    public static void setHttpsBinaryResponse(String r7, byte[] r8, int r9, int r10, int r11) {
        if (isInit.booleanValue() == false) goto L6;
        YLEProcess(new YLESetHttpsBinaryResponse(r7, r8, r9, r10, r11));
        return;
    }

    public static void setHttpsTextResponse(String r7, String r8, int r9, int r10, int r11) {
        if (isInit.booleanValue() == false) goto L6;
        YLEProcess(new YLESetHttpsTextResponse(r7, r8, r9, r10, r11));
        return;
    }

    public static int setKaraokeFilePlayVolume(int r2) {
        return (int) YLEProcess(new YLESetKaraokeFilePlayVolume(r2));
    }

    public static int setKaraokeLineInfoFile(String r2) {
        return (int) YLEProcess(new YLESetKaraokeLineInfoFile(r2));
    }

    public static int setKaraokeScoreTimeRangeFile(String r2) {
        return (int) YLEProcess(new YLESetKaraokeScoreTimeRangeFile(r2));
    }

    public static int setLimiterParameter(float r11, float r12, float r13, float r14, float r15, float r16, float r17, float r18, float r19) {
        return (int) YLEProcess(new YLESetLimiterParameter(r11, r12, r13, r14, r15, r16, r17, r18, r19));
    }

    public static int setLiveTranscodingTask(String r1, LiveTranscoding r2) {
        return (int) YLEProcess(new YLESetLiveTranscodingTask(r1, r2));
    }

    public static int setLocalVideoCanvas(Object r1, int r2) {
        return (int) YLEProcess(new YLESetLocalVideoCanvas(r1, r2));
    }

    public static int setLocalVideoCanvasMode(int r2) {
        return (int) YLEProcess(new YLESetLocalVideoCanvasMode(r2));
    }

    public static int setLocalVideoMirrorMode(int r2) {
        return (int) YLEProcess(new YLESetLocalVideoMirrorMode(r2));
    }

    public static int setLogCallback(IThunderLogCallback r2) {
        s_logCallback = r2;
        if (r2 == null) goto L5;
        boolean r3 = true;
    L7:
        return (int) YLEProcess(new YLEEnableLogCallback(r3));
    L5:
        r3 = false;
        goto L7
    }

    public static int setLogFilePath(String r2) {
        return (int) YLEProcess(new YLESetLogFilePath(r2));
    }

    public static int setLogLevel(int r2) {
        return (int) YLEProcess(new YLESetLogLevel(r2));
    }

    public static int setMediaMode(int r2) {
        return (int) YLEProcess(new YLESetMediaMode(r2));
    }

    public static int setMicVolume(int r2) {
        return (int) YLEProcess(new YLESetMicVolume(r2));
    }

    public static int setMixedAudioFrameParameters(int r1, int r2, int r3) {
        return (int) YLEProcess(new YLESetMixedAudioFrameParameters(r1, r2, r3));
    }

    public static int setOrientation(int r2) {
        return (int) YLEProcess(new YLESetOrientation(r2));
    }

    public static int setParameters(String r2) {
        return (int) YLEProcess(new YLESetParameters(r2));
    }

    public static int setPlayVolumeInterval(int r1, int r2, int r3, int r4) {
        return (int) YLEProcess(new YLESetPlayVolumeInterval(r1, r2, r3, r4));
    }

    public static int setPlaybackAudioFrameParameters(int r1, int r2, int r3, int r4) {
        return (int) YLEProcess(new YLESetPlaybackAudioFrameParameters(r1, r2, r3, r4));
    }

    public static int setPubWatermark(ThunderBoltImage r2) {
        return (int) YLEProcess(new YLESetPubWatermark(r2));
    }

    public static int setRecordBackgroundSoundVolume(int r2) {
        return (int) YLEProcess(new YLESetRecordBackgroundSoundVolume(r2));
    }

    public static int setRecordingAudioFrameParameters(int r1, int r2, int r3, int r4) {
        return (int) YLEProcess(new YLESetRecordingAudioFrameParameters(r1, r2, r3, r4));
    }

    public static int setRemoteAudioStreamVolume(String r1, int r2) {
        return (int) YLEProcess(new YLESetRemoteAudioStreamVolume(r1, r2));
    }

    public static int setRemoteUidVoicePosition(String r1, int r2, int r3) {
        return (int) YLEProcess(new YLESetRemoteUidVoicePosition(r1, r2, r3));
    }

    public static int setRemoteUidVoicePositionExtra(String r1, int r2, int r3, float r4) {
        return (int) YLEProcess(new YLESetRemoteUidVoicePositionExtra(r1, r2, r3, r4));
    }

    public static int setRemoteVideoCanvas(Object r1, int r2, String r3, int r4) {
        return (int) YLEProcess(new YLESetRemoteVideoCanvas(r1, r2, r3, r4));
    }

    public static int setRemoteVideoCanvasMode(String r1, int r2, int r3) {
        return (int) YLEProcess(new YLESetRemoteVideoCanvasMode(r1, r2, r3));
    }

    public static int setReverbExParameter(float r11, float r12, float r13, float r14, float r15, float r16, float r17, float r18, float r19) {
        return (int) YLEProcess(new YLESetReverbExParameter(r11, r12, r13, r14, r15, r16, r17, r18, r19));
    }

    public static int setRoomMode(int r2) {
        return (int) YLEProcess(new YLESetRoomMode(r2));
    }

    public static int setRtcDefaultTransIdInAuto(int r2) {
        return (int) YLEProcess(new YLESetRtcDefaultTransIdInAuto(r2));
    }

    public static void setSceneId(long r1) {
        YLEProcess(new YLESetSceneId(r1));
    }

    public static int setSidAndSubsid(int r1, int r2) {
        return (int) YLEProcess(new YLESetSidAndSubsid(r1, r2));
    }

    public static boolean setSoundEffect(int r4) {
        if (0 != YLEProcess(new YLESetSoundEffect(r4))) goto L5;
        return true;
    L5:
        return false;
    }

    public static int setSpeakerVolume(int r2) {
        return (int) YLEProcess(new YLESetSpeakerVolume(r2));
    }

    public static int setSubscribeGroupInThunder(boolean r2) {
        return (int) YLEProcess(new YLESetSubscribeGroupInThunder(r2));
    }

    public static int setSubscribeVideoTransId(String r1, int r2) {
        return (int) YLEProcess(new YLESetSubscribeVideoTransId(r1, r2));
    }

    public static int setThunderboltPublishGroup(boolean r2) {
        return (int) YLEProcess(new YLESetThunderboltPublishGroup(r2));
    }

    public static int setThunderboltSubscribeGroup(boolean r2) {
        return (int) YLEProcess(new YLESetThunderboltSubscribeGroup(r2));
    }

    public static int setUse64bitUid(boolean r2) {
        return (int) YLEProcess(new YLESetUse64bitUid(r2));
    }

    public static int setUseTextureView(boolean r2) {
        return (int) YLEProcess(new YLESetUseTextureView(r2));
    }

    public static int setVideoCommonConfigMode(int r2) {
        return (int) YLEProcess(new YLESetVideoCommonConfigMode(r2));
    }

    public static int setVideoEncoderConfig(ThunderVideoEncoderConfiguration r2) {
        return (int) YLEProcess(new YLESetVideoEncoderConfig(r2.playType, r2.publishMode));
    }

    public static int setVideoEncoderParameters(ThunderVideoEncoderParam r1, List<ThunderRtcVideoTransParam> r2) {
        return (int) YLEProcess(new YLESetVideoEncoderParameters(r1, r2));
    }

    public static int setVideoFrameObserver(String r1, IVideoDecodeObserver r2) {
        return (int) YLEProcess(new YLEVideoFrameObserverStringUid(r1, r2));
    }

    public static int setVideoPlayType(int r1, boolean r2) {
        return (int) YLEProcess(new YLESetVideoPlayType(r1, r2));
    }

    public static int setVoiceChangeParam(boolean r20, float r21, float r22, float r23, boolean r24, float r25, float r26, boolean r27, float r28, boolean r29, float r30, float r31, boolean r32, float r33, boolean r34, float r35, float r36, int r37) {
        return (int) YLEProcess(new YLESetVoiceChangeParameter(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37));
    }

    public static boolean setVoiceChanger(int r4) {
        if (0 != YLEProcess(new YLESetVoiceChanger(r4))) goto L5;
        return true;
    L5:
        return false;
    }

    public static int setVoicePitch(float r2) {
        return (int) YLEProcess(new YLESetVoicePitch(r2));
    }

    public static int setkaraokePitchTolerate(float r1, float r2) {
        return (int) YLEProcess(new YLESetkaraokePitchTolerate(r1, r2));
    }

    public static int startAudioCapture(boolean r2) {
        return (int) YLEProcess(new YLEStartAudioCapture(r2));
    }

    public static int startAudioEncode(boolean r2) {
        return (int) YLEProcess(new YLEStartAudioEncode(r2));
    }

    public static int startAudioRecord(String r1, int r2, int r3, int r4) {
        return (int) YLEProcess(new YLEStartAudioRecord(r1, r2, r3, r4));
    }

    public static boolean startAudioSaver(String r2, int r3, int r4) {
        if (YLEProcess(new YLEStartAudioSaver(r2, r3, r4)) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static int startInputDeviceTest() {
        return (int) YLEProcess(new YLEStartInputDeviceTest());
    }

    public static int startLocalVideoPreview(boolean r2) {
        return (int) YLEProcess(new YLEStartLocalVideoPreview(r2));
    }

    public static int startOutputDeviceTest(String r2) {
        return (int) YLEProcess(new YLEStartOutputDeviceTest(r2));
    }

    public static int startPreview(boolean r2) {
        return (int) YLEProcess(new YLEStartPreview(r2));
    }

    public static int startPublishAudio(boolean r2) {
        return (int) YLEProcess(new YLEStartPublishAudio(r2));
    }

    public static int startPublishFileAudio(boolean r2) {
        return (int) YLEProcess(new YLEStartPublishFileAudio(r2));
    }

    public static int startPushAudioStream(boolean r2) {
        return (int) YLEProcess(new YLEStartPushAudioStream(r2));
    }

    public static int startPushVideoStream(boolean r2) {
        return (int) YLEProcess(new YLEStartPushVideoStream(r2));
    }

    public static int startRecordBackgroundSound(Object r2) {
        return (int) YLEProcess(new YLEStartRecordBackgroundSound(r2));
    }

    public static int startVideoCapture(boolean r2) {
        return (int) YLEProcess(new YLEStartVideoCapture(r2));
    }

    public static int startVideoEncode(boolean r2) {
        return (int) YLEProcess(new YLEStartVideoEncode(r2));
    }

    public static int stopAllRemoteStreams(boolean r1, boolean r2) {
        return (int) YLEProcess(new YLEStopAllRemoteStreams(r1, r2));
    }

    public static int stopAudioRecord() {
        return (int) YLEProcess(new YLEStopAudioRecord());
    }

    public static boolean stopAudioSaver() {
        if (YLEProcess(new YLEStopAudioSaver()) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static int stopInputDeviceTest() {
        return (int) YLEProcess(new YLEStopInputDeviceTest());
    }

    public static int stopOutputDeviceTest() {
        return (int) YLEProcess(new YLEStopOutputDeviceTest());
    }

    public static int stopRecordBackgroundSound() {
        return (int) YLEProcess(new YLEStopRecordBackgroundSound());
    }

    public static int stopRemoteAudioStream(String r1, boolean r2) {
        return (int) YLEProcess(new YLEStopRemoteAudioStream(r1, r2));
    }

    public static int stopRemoteVideoStream(String r1, boolean r2) {
        return (int) YLEProcess(new YLEStopRemoteVideoStream(r1, r2));
    }

    public static int subscribeRoom(boolean r1, String r2) {
        return (int) YLEProcess(new YLESubscribeRoom(r1, r2));
    }

    public static int subscribeUser(boolean r1, String r2, String r3) {
        return (int) YLEProcess(new YLESubscribeUser(r1, r2, r3));
    }

    public static int switchAudienceMode(int r2) {
        return (int) YLEProcess(new YLESwitchAudienceMode(r2));
    }

    public static int switchFrontCamera(boolean r2) {
        return (int) YLEProcess(new YLESwitchFrontCamera(r2));
    }

    public static int switchUserRole(int r2) {
        return (int) YLEProcess(new YLESwitchUserRole(r2));
    }

    public static int updateAudioUidPosition(String r1, float[] r2, float[] r3) {
        return (int) YLEProcess(new YLEUpdateAudioUidPosition(r1, r2, r3));
    }

    public static int updatePublishOriginStreamUrl(boolean r1, String r2) {
        return (int) YLEProcess(new YLEUpdatePublishOriginStreamUrl(r1, r2));
    }

    public static int updatePublishTranscodingStreamUrl(String r1, boolean r2, String r3) {
        return (int) YLEProcess(new YLEUpdatePublishTranscodingStreamUrl(r1, r2, r3));
    }

    public static int updateToken(byte[] r2) {
        return (int) YLEProcess(new YLEUpdateToken(r2));
    }
}
