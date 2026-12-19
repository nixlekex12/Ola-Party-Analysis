package com.thunder.livesdk;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderNotification {

    public static class AudioPlayVolume {
        private long pts;
        private String uid;
        private int volume;

        public AudioPlayVolume(String r1, int r2, long r3) {
            this.uid = r1;
            this.volume = r2;
            this.pts = r3;
        }
    }

    public static class LocalAudioPublishStatus {
        private int mStaus;

        public LocalAudioPublishStatus(int r1) {
            this.mStaus = r1;
        }

        public int getLocalAudioPublishStatus() {
            return this.mStaus;
        }
    }

    public static class LocalAudioStatusChanged {
        private int mErrorReason;
        private int mStaus;

        public LocalAudioStatusChanged(int r1, int r2) {
            this.mStaus = r1;
            this.mErrorReason = r2;
        }

        public int getLocalAudioStreamErrorReason() {
            return this.mErrorReason;
        }

        public int getLocalAudioStreamStatus() {
            return this.mStaus;
        }
    }

    public static class LocalVideoPublishStatus {
        private int mStatus;

        public LocalVideoPublishStatus(int r1) {
            this.mStatus = r1;
        }

        public int getLocalVideoPublishStatus() {
            return this.mStatus;
        }
    }

    public static class LocalVideoStatusChanged {
        private int mError;
        private int mStatus;

        public LocalVideoStatusChanged(int r1, int r2) {
            this.mStatus = r1;
            this.mError = r2;
        }

        public int getLocalVideoStreamError() {
            return this.mError;
        }

        public int getLocalVideoStreamStatus() {
            return this.mStatus;
        }
    }

    public static class RemoteAudioStats {
        private int mFrameLossRate;
        private int mFrozenRate;
        private int mFrozenTime;
        private int mJitterBufferDelay;
        private int mNetworkTransportDelay;
        private int mNumChannels;
        private int mQuality;
        private int mReceivedBitrate;
        private int mReceivedSampleRate;
        private int mTotalDelay;
        private String mUid;

        public RemoteAudioStats(String r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
            this.mUid = r1;
            this.mQuality = r2;
            this.mNetworkTransportDelay = r3;
            this.mJitterBufferDelay = r4;
            this.mTotalDelay = r5;
            this.mFrameLossRate = r6;
            this.mNumChannels = r7;
            this.mReceivedSampleRate = r8;
            this.mReceivedBitrate = r9;
            this.mFrozenTime = r10;
            this.mFrozenRate = r11;
        }

        public int getFrameLossRate() {
            return this.mFrameLossRate;
        }

        public int getFrozenRate() {
            return this.mFrozenRate;
        }

        public int getFrozenTime() {
            return this.mFrozenTime;
        }

        public int getJitterBufferDelay() {
            return this.mJitterBufferDelay;
        }

        public int getNetworkTransportDelay() {
            return this.mNetworkTransportDelay;
        }

        public int getNumChannels() {
            return this.mNumChannels;
        }

        public int getQuality() {
            return this.mQuality;
        }

        public int getReceivedBitrate() {
            return this.mReceivedBitrate;
        }

        public int getReceivedSampleRate() {
            return this.mReceivedSampleRate;
        }

        public int getTotalDelay() {
            return this.mTotalDelay;
        }

        public String getUid() {
            return this.mUid;
        }
    }

    public static class RemoteVideoStats {
        private int mCodecType;
        private int mDecodedType;
        private int mDecoderFrameRate;
        private int mDelay;
        private int mDynamicRangType;
        private int mFrozenRate;
        private int mFrozenTime;
        private int mHeight;
        private int mPacketLossRate;
        private int mReceivedBitrate;
        private int mRenderFrameRate;
        private int mRxStreamType;
        private String mUid;
        private int mWidth;

        public RemoteVideoStats(String r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14) {
            this.mUid = r1;
            this.mDelay = r2;
            this.mWidth = r3;
            this.mHeight = r4;
            this.mReceivedBitrate = r5;
            this.mDecoderFrameRate = r6;
            this.mRenderFrameRate = r7;
            this.mPacketLossRate = r8;
            this.mRxStreamType = r9;
            this.mFrozenTime = r10;
            this.mFrozenRate = r11;
            this.mCodecType = r12;
            this.mDecodedType = r13;
            this.mDynamicRangType = r14;
        }

        public int getCodecType() {
            return this.mCodecType;
        }

        public int getDecodedType() {
            return this.mDecodedType;
        }

        public int getDecoderFrameRate() {
            return this.mDecoderFrameRate;
        }

        public int getDelay() {
            return this.mDelay;
        }

        public int getDynamicRangType() {
            return this.mDynamicRangType;
        }

        public int getFrozenRate() {
            return this.mFrozenRate;
        }

        public int getFrozenTime() {
            return this.mFrozenTime;
        }

        public int getHeight() {
            return this.mHeight;
        }

        public int getPacketLossRate() {
            return this.mPacketLossRate;
        }

        public int getReceivedBitrate() {
            return this.mReceivedBitrate;
        }

        public int getRenderFrameRate() {
            return this.mRenderFrameRate;
        }

        public int getRxStreamType() {
            return this.mRxStreamType;
        }

        public String getUid() {
            return this.mUid;
        }

        public int getWidth() {
            return this.mWidth;
        }
    }

    public static class RoomStats {
        public int lastmileDelay;
        public int localIpStack;
        public int rxAudioBitrate;
        public int rxAudioBytes;
        public int rxBitrate;
        public int rxBytes;
        public int rxPacketLossRate;
        public int rxVideoBitrate;
        public int rxVideoBytes;
        public int serverIpType;
        public int totalDuration;
        public int txAudioBitrate;
        public int txAudioBytes;
        public int txBitrate;
        public int txBytes;
        public int txPacketLossRate;
        public int txVideoBitrate;
        public int txVideoBytes;

        public RoomStats(int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20) {
            this.totalDuration = r3;
            this.txBitrate = r4;
            this.rxBitrate = r5;
            this.txBytes = r6;
            this.rxBytes = r7;
            this.txAudioBytes = r8;
            this.rxAudioBytes = r9;
            this.txVideoBytes = r10;
            this.rxVideoBytes = r11;
            this.txAudioBitrate = r12;
            this.rxAudioBitrate = r13;
            this.txVideoBitrate = r14;
            this.rxVideoBitrate = r15;
            this.lastmileDelay = r16;
            this.txPacketLossRate = r17;
            this.rxPacketLossRate = r18;
            this.serverIpType = r19;
            this.localIpStack = r20;
        }
    }

    public static class ThunderAppMsgDataFailStatus {
        private int status;

        public ThunderAppMsgDataFailStatus(int r1) {
            this.status = r1;
        }

        public int getStatus() {
            return this.status;
        }
    }

    public static class ThunderAudioCapture3AData {
        private int channel;
        private byte[] data;
        private int len;
        private int sampleRate;
        private boolean vad;

        public ThunderAudioCapture3AData(byte[] r1, int r2, int r3, int r4, boolean r5) {
            this.data = r1;
            this.len = r2;
            this.sampleRate = r3;
            this.channel = r4;
            this.vad = r5;
        }

        public int getChannel() {
            return this.channel;
        }

        public byte[] getData() {
            return this.data;
        }

        public int getLen() {
            return this.len;
        }

        public int getSampleRate() {
            return this.sampleRate;
        }

        public boolean getVad() {
            return this.vad;
        }
    }

    public static class ThunderAudioCapturePcmData {
        private int channel;
        private byte[] data;
        private int len;
        private int sampleRate;

        public ThunderAudioCapturePcmData(byte[] r1, int r2, int r3, int r4) {
            this.data = r1;
            this.len = r2;
            this.sampleRate = r3;
            this.channel = r4;
        }

        public int getChannel() {
            return this.channel;
        }

        public byte[] getData() {
            return this.data;
        }

        public int getLen() {
            return this.len;
        }

        public int getSampleRate() {
            return this.sampleRate;
        }
    }

    public static class ThunderAudioCaptureStatus {
        private int mStatus;

        public ThunderAudioCaptureStatus(int r1) {
            this.mStatus = r1;
        }

        public int getStatus() {
            return this.mStatus;
        }
    }

    public static class ThunderAudioCaptureVolume {
        private int mCpt;
        private int mMicVolume;
        private int mVolume;

        public ThunderAudioCaptureVolume(int r1, int r2, int r3) {
            this.mVolume = r1;
            this.mCpt = r2;
            this.mMicVolume = r3;
        }

        public int getmCpt() {
            return this.mCpt;
        }

        public int getmMicVolume() {
            return this.mMicVolume;
        }

        public int getmVolume() {
            return this.mVolume;
        }
    }

    public static class ThunderAudioExtraFailStatus {
        private int status;

        public ThunderAudioExtraFailStatus(int r1) {
            this.status = r1;
        }

        public int getStatus() {
            return this.status;
        }
    }

    public static class ThunderAudioExtraInfo {
        private byte[] extraInfo;
        private String uid;

        public ThunderAudioExtraInfo(String r1, byte[] r2) {
            this.uid = r1;
            this.extraInfo = r2;
        }

        public byte[] getExtraInfo() {
            return this.extraInfo;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public static class ThunderAudioInputDeviceTestVolume {
        private int volume;

        public ThunderAudioInputDeviceTestVolume(int r1) {
            this.volume = r1;
        }

        public int getVolume() {
            return this.volume;
        }
    }

    public static class ThunderAudioOutputDeviceTestVolume {
        private int volume;

        public ThunderAudioOutputDeviceTestVolume(int r1) {
            this.volume = r1;
        }

        public int getVolume() {
            return this.volume;
        }
    }

    public static class ThunderAudioPlayData {
        private int cpt;
        private byte[] data;
        private int duration;
        private int frameType;
        private int pts;
        private String uid;

        public ThunderAudioPlayData(String r1, int r2, int r3, int r4, int r5, byte[] r6) {
            this.uid = r1;
            this.duration = r2;
            this.cpt = r3;
            this.pts = r4;
            this.frameType = r5;
            this.data = r6;
        }

        public int getCpt() {
            return this.cpt;
        }

        public byte[] getData() {
            return this.data;
        }

        public int getDuration() {
            return this.duration;
        }

        public int getFrameType() {
            return this.frameType;
        }

        public int getPts() {
            return this.pts;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public static class ThunderAudioPlaySpectrumData {
        private byte[] data;

        public ThunderAudioPlaySpectrumData(byte[] r1) {
            this.data = r1;
        }

        public byte[] getData() {
            return this.data;
        }
    }

    public static class ThunderAudioPlayVolume {
        private int totalVolume;
        private HashSet<ThunderEventHandler.AudioVolumeInfo> volumes;

        public ThunderAudioPlayVolume(int r2, HashSet<ThunderEventHandler.AudioVolumeInfo> r3) {
            new HashSet();
            this.totalVolume = r2;
            this.volumes = r3;
        }

        public int getTotalVolume() {
            return this.totalVolume;
        }

        public HashSet<ThunderEventHandler.AudioVolumeInfo> getVolumes() {
            return this.volumes;
        }
    }

    public static class ThunderAudioRecordState {
        private int duration;
        private int errorCode;

        public ThunderAudioRecordState(int r1, int r2) {
            this.errorCode = r1;
            this.duration = r2;
        }

        public int getDuration() {
            return this.duration;
        }

        public int getErrorCode() {
            return this.errorCode;
        }
    }

    public static class ThunderAudioRenderPcmData {
        private int channel;
        private byte[] data;
        private int duration;
        private int len;
        private int sampleRate;

        public ThunderAudioRenderPcmData(int r1, byte[] r2, int r3, int r4, int r5) {
            this.len = r1;
            this.data = r2;
            this.duration = r3;
            this.sampleRate = r4;
            this.channel = r5;
        }

        public int getChannel() {
            return this.channel;
        }

        public byte[] getData() {
            return this.data;
        }

        public int getDuration() {
            return this.duration;
        }

        public int getLen() {
            return this.len;
        }

        public int getSampleRate() {
            return this.sampleRate;
        }
    }

    public static class ThunderAudioRouteChanged {
        private int routing;

        public ThunderAudioRouteChanged(int r1) {
            this.routing = r1;
        }

        public int getRouting() {
            return this.routing;
        }
    }

    public static class ThunderBizAuthRes {
        private boolean bPublish;
        private int mResult;

        public ThunderBizAuthRes(boolean r1, int r2) {
            this.bPublish = r1;
            this.mResult = r2;
        }

        public int getmResult() {
            return this.mResult;
        }

        public boolean isbPublish() {
            return this.bPublish;
        }
    }

    public static class ThunderBizAuthStreamRes {
        private boolean bPublish;
        private int mResult;
        private int mStreamType;

        public ThunderBizAuthStreamRes(boolean r1, int r2, int r3) {
            this.bPublish = r1;
            this.mResult = r2;
            this.mStreamType = r3;
        }

        public int getmResult() {
            return this.mResult;
        }

        public int getmStreamType() {
            return this.mStreamType;
        }

        public boolean isbPublish() {
            return this.bPublish;
        }
    }

    public static class ThunderConnectionLost {
        public ThunderConnectionLost() {
        }
    }

    public static class ThunderConnectionStatus {
        private int status;

        public ThunderConnectionStatus(int r1) {
            this.status = r1;
        }

        public int getStatus() {
            return this.status;
        }
    }

    public static class ThunderDeviceStats {
        private double cpuAppUsage;
        private double cpuTotalUsage;
        private double memoryAppUsage;
        private double memoryTotalUsage;

        public ThunderDeviceStats(double r1, double r3, double r5, double r7) {
            this.cpuTotalUsage = r1;
            this.cpuAppUsage = r3;
            this.memoryTotalUsage = r5;
            this.memoryAppUsage = r7;
        }

        public double getCpuAppUsage() {
            return this.cpuAppUsage;
        }

        public double getCpuTotalUsage() {
            return this.cpuTotalUsage;
        }

        public double getMemoryAppUsage() {
            return this.memoryAppUsage;
        }

        public double getMemoryTotalUsage() {
            return this.memoryTotalUsage;
        }
    }

    public static class ThunderEchoDetectResult {
        private boolean value;

        public ThunderEchoDetectResult(boolean r1) {
            this.value = r1;
        }

        public boolean getValue() {
            return this.value;
        }
    }

    public static class ThunderFirstAudioFrameSend {
        private int mElapsedTime;

        public ThunderFirstAudioFrameSend(int r1) {
            this.mElapsedTime = r1;
        }

        public int getElapsedTime() {
            return this.mElapsedTime;
        }
    }

    public static class ThunderFirstVideoFrameSend {
        private int mElapsedTime;

        public ThunderFirstVideoFrameSend(int r1) {
            this.mElapsedTime = r1;
        }

        public int getElapsedTime() {
            return this.mElapsedTime;
        }
    }

    public static class ThunderHowlingDetectResult {
        private boolean value;

        public ThunderHowlingDetectResult(boolean r1) {
            this.value = r1;
        }

        public boolean getValue() {
            return this.value;
        }
    }

    public static class ThunderHttpsRequest {
        private int target;
        private String url;

        public ThunderHttpsRequest(String r1, int r2) {
            this.url = r1;
            this.target = r2;
        }

        public int getTarget() {
            return this.target;
        }

        public String getUrl() {
            return this.url;
        }
    }

    public static class ThunderJoinRoomStatus {
        private int mElapsedTime;
        private String mRoomName;
        private int mStatus;
        private String mUid;

        public ThunderJoinRoomStatus(String r1, String r2, int r3, int r4) {
            this.mRoomName = r1;
            this.mUid = r2;
            this.mStatus = r3;
            this.mElapsedTime = r4;
        }

        public int getmElapsedTime() {
            return this.mElapsedTime;
        }

        public String getmRoomName() {
            return this.mRoomName;
        }

        public int getmStatus() {
            return this.mStatus;
        }

        public String getmUid() {
            return this.mUid;
        }
    }

    public static class ThunderJoinRoomSuccess {
        private int mElapsedTime;
        private String mRoomName;
        private String mUid;

        public ThunderJoinRoomSuccess(String r1, String r2, int r3) {
            this.mRoomName = r1;
            this.mUid = r2;
            this.mElapsedTime = r3;
        }

        public int getmElapsedTime() {
            return this.mElapsedTime;
        }

        public String getmRoomName() {
            return this.mRoomName;
        }

        public String getmUid() {
            return this.mUid;
        }
    }

    public static class ThunderKaraokePlayAndRecordVolume {
        private long mCurrentTimeMs;
        private int mPlayVolume;
        private int mRecordVolume;

        public ThunderKaraokePlayAndRecordVolume(int r1, int r2, long r3) {
            this.mPlayVolume = r1;
            this.mRecordVolume = r2;
            this.mCurrentTimeMs = r3;
        }

        public long getCurrentTimeMs() {
            return this.mCurrentTimeMs;
        }

        public int getPlayVolume() {
            return this.mPlayVolume;
        }

        public int getRecordVolume() {
            return this.mRecordVolume;
        }
    }

    public static class ThunderKaraokePlayStatus {
        private int mErrorCode;
        private int mStatus;

        public ThunderKaraokePlayStatus(int r1, int r2) {
            this.mStatus = r1;
            this.mErrorCode = r2;
        }

        public int getErrorCode() {
            return this.mErrorCode;
        }

        public int getStatus() {
            return this.mStatus;
        }
    }

    public static class ThunderKaraokeRecordPitch {
        private long mCurrentTimeMs;
        private int mVal;

        public ThunderKaraokeRecordPitch(int r1, long r2) {
            this.mVal = r1;
            this.mCurrentTimeMs = r2;
        }

        public long getCurrentTimeMs() {
            return this.mCurrentTimeMs;
        }

        public int getVal() {
            return this.mVal;
        }
    }

    public static class ThunderKaraokeScoreOfLastLine {
        private int mCurrentLineId;
        private int mMaxScore;
        private int mScore;
        private int mSumScore;

        public ThunderKaraokeScoreOfLastLine(int r1, int r2, int r3, int r4) {
            this.mScore = r1;
            this.mSumScore = r2;
            this.mMaxScore = r3;
            this.mCurrentLineId = r4;
        }

        public int getCurrentLineId() {
            return this.mCurrentLineId;
        }

        public int getMaxScore() {
            return this.mMaxScore;
        }

        public int getScore() {
            return this.mScore;
        }

        public int getSumScore() {
            return this.mSumScore;
        }
    }

    public static class ThunderLeaveRoom {
        public ThunderLeaveRoom() {
        }
    }

    public static class ThunderLocalAudioStats {
        private int mEnableVad;
        private int mEncodedBitrate;
        private int mNumChannels;
        private int mSendBitrate;
        private int mSendSampleRate;

        public ThunderLocalAudioStats(int r1, int r2, int r3, int r4, int r5) {
            this.mEncodedBitrate = r1;
            this.mNumChannels = r2;
            this.mSendSampleRate = r3;
            this.mSendBitrate = r4;
            this.mEnableVad = r5;
        }

        public int getEnableVad() {
            return this.mEnableVad;
        }

        public int getEncodedBitrate() {
            return this.mEncodedBitrate;
        }

        public int getNumChannels() {
            return this.mNumChannels;
        }

        public int getSampleRate() {
            return this.mSendSampleRate;
        }

        public int getSendBitRate() {
            return this.mSendBitrate;
        }
    }

    public static class ThunderLocalSpeakingState {
        private int state;

        public ThunderLocalSpeakingState(int r1) {
            this.state = r1;
        }

        public int getState() {
            return this.state;
        }
    }

    public static class ThunderLocalVideoStats {
        private int mCodecType;
        private int mConfigBitRate;
        private int mConfigFrameRate;
        private int mConfigHeight;
        private int mConfigWidth;
        private int mDynamicRangeType;
        private int mEncodedBitrate;
        private int mEncodedFrameCount;
        private int mEncodedFrameHeight;
        private int mEncodedFrameWidth;
        private int mEncodedType;
        private int mEncoderOutputFrameRate;
        private int mQualityAdaptIndication;
        private int mRenderOutputFrameRate;
        private int mSendBitRate;
        private int mSendFrameRate;
        private int mTargetBitRate;
        private int mTargetFrameRate;

        public ThunderLocalVideoStats(int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20) {
            this.mSendBitRate = r3;
            this.mSendFrameRate = r4;
            this.mRenderOutputFrameRate = r5;
            this.mTargetBitRate = r6;
            this.mTargetFrameRate = r7;
            this.mQualityAdaptIndication = r8;
            this.mEncoderOutputFrameRate = r9;
            this.mEncodedBitrate = r10;
            this.mEncodedFrameWidth = r11;
            this.mEncodedFrameHeight = r12;
            this.mEncodedFrameCount = r13;
            this.mEncodedType = r14;
            this.mCodecType = r15;
            this.mConfigBitRate = r16;
            this.mConfigFrameRate = r17;
            this.mConfigWidth = r18;
            this.mConfigHeight = r19;
            this.mDynamicRangeType = r20;
        }

        public int getBitrate() {
            return this.mEncodedBitrate;
        }

        public int getCodec() {
            return this.mCodecType;
        }

        public int getConfigBitRate() {
            return this.mConfigBitRate;
        }

        public int getConfigFrameRate() {
            return this.mConfigFrameRate;
        }

        public int getConfigHeight() {
            return this.mConfigHeight;
        }

        public int getConfigWidth() {
            return this.mConfigWidth;
        }

        public int getDynamicRangeType() {
            return this.mDynamicRangeType;
        }

        public int getEncodeFrameRate() {
            return this.mEncoderOutputFrameRate;
        }

        public int getEncodedFrameCount() {
            return this.mEncodedFrameCount;
        }

        public int getEncodedType() {
            return this.mEncodedType;
        }

        public int getHeight() {
            return this.mEncodedFrameHeight;
        }

        public int getQualityAdaptIndicat() {
            return this.mQualityAdaptIndication;
        }

        public int getRenderOutputFrameRate() {
            return this.mRenderOutputFrameRate;
        }

        public int getSendBitrate() {
            return this.mSendBitRate;
        }

        public int getSendFrameRate() {
            return this.mSendFrameRate;
        }

        public int getTargetBitrate() {
            return this.mTargetBitRate;
        }

        public int getTargetFrameRate() {
            return this.mTargetFrameRate;
        }

        public int getWidth() {
            return this.mEncodedFrameWidth;
        }
    }

    public static class ThunderMixAudioExtraInfo {
        private String mUid;
        private ArrayList<ThunderEventHandler.MixAudioInfo> mixAudioExtraInfos;

        public ThunderMixAudioExtraInfo(String r2, ArrayList<ThunderEventHandler.MixAudioInfo> r3) {
            new ArrayList();
            this.mUid = r2;
            this.mixAudioExtraInfos = r3;
        }

        public ArrayList<ThunderEventHandler.MixAudioInfo> getMixAudioExtraInfos() {
            return this.mixAudioExtraInfos;
        }

        public String getmUid() {
            return this.mUid;
        }
    }

    public static class ThunderMixVideoExtraInfo {
        private String mUid;
        private ArrayList<ThunderEventHandler.MixVideoInfo> mixVideoExtraInfos;

        public ThunderMixVideoExtraInfo(String r2, ArrayList<ThunderEventHandler.MixVideoInfo> r3) {
            new ArrayList();
            this.mUid = r2;
            this.mixVideoExtraInfos = r3;
        }

        public ArrayList<ThunderEventHandler.MixVideoInfo> getMixExtraInfos() {
            return this.mixVideoExtraInfos;
        }

        public String getmUid() {
            return this.mUid;
        }
    }

    public static class ThunderNetworkQuality {
        private int rxQuality;
        private int txQuality;
        private String uid;

        public ThunderNetworkQuality(String r1, int r2, int r3) {
            this.uid = r1;
            this.txQuality = r2;
            this.rxQuality = r3;
        }

        public int getRxQuality() {
            return this.rxQuality;
        }

        public int getTxQuality() {
            return this.txQuality;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public static class ThunderNetworkStateChange {
        private int status;

        public ThunderNetworkStateChange(int r1) {
            this.status = r1;
        }

        public int getStatus() {
            return this.status;
        }
    }

    public static class ThunderPrivateCallBack {
        private String mJsonStr;
        private int mKey;

        public ThunderPrivateCallBack(int r1, String r2) {
            this.mKey = r1;
            this.mJsonStr = r2;
        }

        public String getmJsonStr() {
            return this.mJsonStr;
        }

        public int getmKey() {
            return this.mKey;
        }
    }

    public static class ThunderPublishStreamToCdnStatus {
        private int errorCode;
        private String url;

        public ThunderPublishStreamToCdnStatus(String r1, int r2) {
            this.url = r1;
            this.errorCode = r2;
        }

        public int getErrorCode() {
            return this.errorCode;
        }

        public String getUrl() {
            return this.url;
        }
    }

    public static class ThunderRemoteAudioPlay {
        private int elapsedTime;
        private String uid;

        public ThunderRemoteAudioPlay(String r1, int r2) {
            this.uid = r1;
            this.elapsedTime = r2;
        }

        public int getElapsedTime() {
            return this.elapsedTime;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public static class ThunderRemoteAudioStateChanged {
        private int elapsedTime;
        private int reason;
        private int state;
        private String uid;

        public ThunderRemoteAudioStateChanged(String r1, int r2, int r3, int r4) {
            this.uid = r1;
            this.state = r2;
            this.reason = r3;
            this.elapsedTime = r4;
        }

        public int getElapsedTime() {
            return this.elapsedTime;
        }

        public int getReason() {
            return this.reason;
        }

        public int getState() {
            return this.state;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public static class ThunderRemoteAudioStopped {
        private boolean bStop;
        private String roomId;
        private String uid;

        public ThunderRemoteAudioStopped(String r1, String r2, boolean r3) {
            this.roomId = r1;
            this.uid = r2;
            this.bStop = r3;
        }

        public String getRoomId() {
            return this.roomId;
        }

        public String getUid() {
            return this.uid;
        }

        public boolean isbStop() {
            return this.bStop;
        }
    }

    public static class ThunderRemoteVideoPlay {
        private int mElapsedTime;
        private int mHeigh;
        private String mUid;
        private int mWith;

        public ThunderRemoteVideoPlay(String r1, int r2, int r3, int r4) {
            this.mUid = r1;
            this.mWith = r2;
            this.mHeigh = r3;
            this.mElapsedTime = r4;
        }

        public int getmElapsedTime() {
            return this.mElapsedTime;
        }

        public int getmHeigh() {
            return this.mHeigh;
        }

        public String getmUid() {
            return this.mUid;
        }

        public int getmWith() {
            return this.mWith;
        }
    }

    public static class ThunderRemoteVideoStateChanged {
        private int mElapsedTime;
        private int mReason;
        private int mState;
        private String mUid;

        public ThunderRemoteVideoStateChanged(String r1, int r2, int r3, int r4) {
            this.mUid = r1;
            this.mState = r2;
            this.mReason = r3;
            this.mElapsedTime = r4;
        }

        public int getElapsedTime() {
            return this.mElapsedTime;
        }

        public int getReason() {
            return this.mReason;
        }

        public int getState() {
            return this.mState;
        }

        public String getUid() {
            return this.mUid;
        }
    }

    public static class ThunderRemoteVideoStopped {
        private boolean bStop;
        private String roomId;
        private String uid;

        public ThunderRemoteVideoStopped(String r1, String r2, boolean r3) {
            this.roomId = r1;
            this.uid = r2;
            this.bStop = r3;
        }

        public String getRoomId() {
            return this.roomId;
        }

        public String getUid() {
            return this.uid;
        }

        public boolean isbStop() {
            return this.bStop;
        }
    }

    public static class ThunderRemoteVideoTransId {
        private ArrayList<ThunderRtcVideoTransParam> params;
        private String roomId;
        private String uid;

        public ThunderRemoteVideoTransId(String r1, String r2, ArrayList<ThunderRtcVideoTransParam> r3) {
            this.roomId = r1;
            this.uid = r2;
            this.params = r3;
        }

        public ArrayList<ThunderRtcVideoTransParam> getParams() {
            return this.params;
        }

        public String getRoomId() {
            return this.roomId;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public static class ThunderSdkAuthRes {
        private int mResult;

        public ThunderSdkAuthRes(int r1) {
            this.mResult = r1;
        }

        public int getmResult() {
            return this.mResult;
        }
    }

    public static class ThunderSetSubscribeVideoTransIdResult {
        private int bizTransId;
        private int realTransId;
        private String uid;

        public ThunderSetSubscribeVideoTransIdResult(String r1, int r2, int r3) {
            this.uid = r1;
            this.bizTransId = r2;
            this.realTransId = r3;
        }

        public int getBizTransId() {
            return this.bizTransId;
        }

        public int getRealTransId() {
            return this.realTransId;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public static class ThunderSwitchVideoTransIdResult {
        private int currTransId;
        private int dstTransId;
        private int status;
        private String uid;

        public ThunderSwitchVideoTransIdResult(String r1, int r2, int r3, int r4) {
            this.uid = r1;
            this.dstTransId = r2;
            this.currTransId = r3;
            this.status = r4;
        }

        public int getCurrTransId() {
            return this.currTransId;
        }

        public int getDstTransId() {
            return this.dstTransId;
        }

        public int getStatus() {
            return this.status;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public static class ThunderTokenRequest {
        public ThunderTokenRequest() {
        }
    }

    public static class ThunderTokenWillExpire {
        private String token;

        public ThunderTokenWillExpire(String r1) {
            this.token = r1;
        }

        public String getToken() {
            return this.token;
        }
    }

    public static class ThunderUserAppMsgData {
        private int len;
        String msgData;
        String uid;

        public ThunderUserAppMsgData(int r1, String r2, String r3) {
            this.len = r1;
            this.msgData = r2;
            this.uid = r3;
        }

        public int getLen() {
            return this.len;
        }

        public String getMsgData() {
            return this.msgData;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public static class ThunderUserBanned {
        private boolean bBanned;

        public ThunderUserBanned(boolean r1) {
            this.bBanned = r1;
        }

        public boolean isbBanned() {
            return this.bBanned;
        }
    }

    public static class ThunderUserJoined {
        private int elapsedTime;
        private String uid;

        public ThunderUserJoined(String r1, int r2) {
            this.uid = r1;
            this.elapsedTime = r2;
        }

        public int getElapsedTime() {
            return this.elapsedTime;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public static class ThunderUserOffline {
        private int reason;
        private String uid;

        public ThunderUserOffline(String r1, int r2) {
            this.uid = r1;
            this.reason = r2;
        }

        public int getReason() {
            return this.reason;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public static class ThunderUserRoleChanged {
        private int mNewRole;
        private int mOldRole;

        public ThunderUserRoleChanged(int r1, int r2) {
            this.mOldRole = r1;
            this.mNewRole = r2;
        }

        public int getNewRole() {
            return this.mNewRole;
        }

        public int getOldRole() {
            return this.mOldRole;
        }
    }

    public static class ThunderVideoCaptureExposureChanged {
        private int height;
        private int posX;
        private int posY;
        private int width;

        public ThunderVideoCaptureExposureChanged(int r1, int r2, int r3, int r4) {
            this.posX = r1;
            this.posY = r2;
            this.width = r3;
            this.height = r4;
        }

        public int getHeight() {
            return this.height;
        }

        public int getPosX() {
            return this.posX;
        }

        public int getPosY() {
            return this.posY;
        }

        public int getWidth() {
            return this.width;
        }
    }

    public static class ThunderVideoCaptureFocusChanged {
        private int height;
        private int posX;
        private int posY;
        private int width;

        public ThunderVideoCaptureFocusChanged(int r1, int r2, int r3, int r4) {
            this.posX = r1;
            this.posY = r2;
            this.width = r3;
            this.height = r4;
        }

        public int getHeight() {
            return this.height;
        }

        public int getPosX() {
            return this.posX;
        }

        public int getPosY() {
            return this.posY;
        }

        public int getWidth() {
            return this.width;
        }
    }

    public static class ThunderVideoCaptureStatus {
        private int mStatus;

        public ThunderVideoCaptureStatus(int r1) {
            this.mStatus = r1;
        }

        public int getStatus() {
            return this.mStatus;
        }
    }

    public static class ThunderVideoExtraInfo {
        private byte[] extraInfo;
        private String uid;

        public ThunderVideoExtraInfo(String r1, byte[] r2) {
            this.uid = r1;
            this.extraInfo = r2;
        }

        public byte[] getExtraInfo() {
            return this.extraInfo;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public static class ThunderVideoSizeChange {
        private int height;
        private String uid;
        private int width;

        public ThunderVideoSizeChange(String r1, int r2, int r3) {
            this.uid = r1;
            this.width = r2;
            this.height = r3;
        }

        public int getHeight() {
            return this.height;
        }

        public String getUid() {
            return this.uid;
        }

        public int getWidth() {
            return this.width;
        }
    }

    public ThunderNotification() {
    }
}
