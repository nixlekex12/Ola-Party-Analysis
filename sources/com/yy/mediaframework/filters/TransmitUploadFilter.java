package com.yy.mediaframework.filters;

import com.yy.mediaframework.CameraInterface;
import com.yy.mediaframework.IEncoderListener;
import com.yy.mediaframework.IMediaFilter;
import com.yy.mediaframework.YYVideoSDK;
import com.yy.mediaframework.api.YMFVideoEncodeFrame;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.extra.YYSeiData;
import com.yy.mediaframework.model.ByteVector;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.utils.YMFLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
public class TransmitUploadFilter implements IMediaFilter {
    byte[] externNaluData;
    private ByteVector mBytesVector;
    private long mDeltaPtsDts;
    private VideoLiveFilterContext mFilterContext;
    private IEncoderListener mLiveSession;
    private HashMap<Integer, TransmitUploadInfo> mTransmitUploadInfoMap;
    private YMFVideoEncodeFrame mVideoEncodeFrame;
    private int svcSid;
    private int svcTid;

    /* JADX INFO: renamed from: com.yy.mediaframework.filters.TransmitUploadFilter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class TransmitUploadInfo {
        public int bitRate;
        public int count;
        public int fps;
        private boolean isSvdData;
        public int keyFrames;
        public long lastEncodeRecordTime;
        public long lastFrameTime;
        private List<Long> mDeltaPtsList;
        public long mLastPrintTime;
        public long mLastPts;
        private long mMaxDeltaEncodeTime;
        private long mMaxDeltaPts;
        private final StringBuilder strBuilder;
        final /* synthetic */ TransmitUploadFilter this$0;

        private TransmitUploadInfo(TransmitUploadFilter r3) {
            this.this$0 = r3;
            this.mLastPts = -1;
            this.mDeltaPtsList = new ArrayList();
            this.mMaxDeltaPts = 0;
            this.isSvdData = false;
            this.strBuilder = new StringBuilder(Segment.SHARE_MINIMUM);
        }

        /* synthetic */ TransmitUploadInfo(TransmitUploadFilter r1, AnonymousClass1 r2) {
            this(r1);
        }

        static /* synthetic */ boolean access$102(TransmitUploadInfo r0, boolean r1) {
            r0.isSvdData = r1;
            return r1;
        }

        static /* synthetic */ void access$200(TransmitUploadInfo r0, long r1) {
            r0.printfDeltaPts(r1);
        }

        private void printfDeltaPts(long r12) {
            long r0 = System.currentTimeMillis();
            long r2 = this.mLastPts;
            if (r2 != (-1)) goto L7;
            this.mLastPrintTime = r0;
        L5:
            this.mLastPts = r12;
        L13:
            if ((r0 - this.mLastPrintTime) < 3000) goto L15;
        L16:
            StringBuilder r3 = this.strBuilder;
            r3.append(" ");
            r3.append(r12);
            r3.append(" ");
            int r13 = 0;
        L18:
            if (r13 >= this.mDeltaPtsList.size()) goto L20;
            StringBuilder r4 = this.strBuilder;
            r4.append(this.mDeltaPtsList.get(r13));
            r4.append(",");
            r13 = r13 + 1;
            goto L18
        L20:
            YMFLog.info(this, "[Encoder ]", "TransmitUploadFilter printfDeltaPts [" + this.strBuilder.toString() + "]MAX:" + this.mMaxDeltaPts + " in " + this.mDeltaPtsList.size());
            this.mDeltaPtsList.clear();
            this.mLastPrintTime = r0;
            this.mMaxDeltaPts = 0;
            StringBuilder r14 = this.strBuilder;
            r14.delete(0, r14.length());
            return;
        L15:
            if (this.mDeltaPtsList.size() > (this.fps * 3)) goto L16;
            return;
        L7:
            if (r12 == 0) goto L13;
            this.mDeltaPtsList.add(Long.valueOf(r12 - r2));
            long r5 = this.mMaxDeltaPts;
            long r6 = this.mLastPts;
            if (r5 >= (r12 - r6)) goto L11;
            r5 = r12 - r6;
        L11:
            this.mMaxDeltaPts = r5;
            goto L5
        }

        public void calcDeltaMaxPtsDts(int r1, long r2, long r4) {
            long r3 = Math.abs(r2 - r4);
            YMFLiveStatisticManager.getInstance().setVideoPtsDtsMaxDiff(r1, (int) r3);
        }

        public void calcEncodeInfo(YYMediaSample r8) {
            int r0 = r8.mStreamId;
            long r1 = System.currentTimeMillis();
            if (this.lastEncodeRecordTime == 0) goto L19;
            long r2 = this.lastFrameTime;
            if (r2 == 0) goto L19;
            long r3 = Math.abs(r1 - r2);
            this.lastFrameTime = r1;
            YMFLiveStatisticManager.getInstance().setVideoEncodeTimeDiff(r8.mStreamId, (int) r3);
            long r4 = this.mMaxDeltaEncodeTime;
            if (r3 >= r4) goto L11;
            r3 = r4;
        L11:
            this.mMaxDeltaEncodeTime = r3;
            if ((r1 - this.lastEncodeRecordTime) >= 1000) goto L14;
        L17:
            this.fps++;
            this.bitRate += r8.mBufferSize;
            return;
        L14:
            if (this.count != 10) goto L16;
            YMFLog.info(this, "[Encoder ]", "mStreamId：" + r8.mStreamId + ",publishVideoFrameBuffer bitRate:" + (this.bitRate * 8) + "bps, fps:" + this.fps + ", 6s keyFrames:" + this.keyFrames + ",isSvc " + this.isSvdData);
            this.count = 0;
        L16:
            this.count++;
            YMFLiveStatisticManager.getInstance().setVideoRealBitrate(r8.mStreamId, (this.bitRate * 8) / 1000);
            YMFLiveStatisticManager.getInstance().setVideoRealEncodeFps(r8.mStreamId, this.fps);
            this.fps = 0;
            this.keyFrames = 0;
            this.bitRate = 0;
            this.lastEncodeRecordTime = System.currentTimeMillis();
        L19:
            this.lastEncodeRecordTime = r1;
            this.lastFrameTime = r1;
        }
    }

    public TransmitUploadFilter(VideoLiveFilterContext r3, IEncoderListener r4) {
        this.externNaluData = new byte[2];
        this.mVideoEncodeFrame = new YMFVideoEncodeFrame();
        this.mTransmitUploadInfoMap = new HashMap();
        this.mFilterContext = r3;
        this.mLiveSession = r4;
        this.mBytesVector = new ByteVector(4096);
        this.mDeltaPtsDts = YYVideoSDK.getInstance().getDeltaYYPtsMillions();
        YMFLog.info(this, "[Encoder ]", "TransmitUploadFilter mDeltaPtsDts:" + this.mDeltaPtsDts);
    }

    @Override // com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r13, Object r14) {
        AnonymousClass1 r0 = null;
        if (this.mTransmitUploadInfoMap.containsKey(Integer.valueOf(r13.mStreamId)) == true) goto L5;
        TransmitUploadInfo r15 = new TransmitUploadInfo(this, r0);
        this.mTransmitUploadInfoMap.put(Integer.valueOf(r13.mStreamId), r15);
    L5:
        this.mBytesVector.reserve(r13.mBufferSize);
        byte[] r16 = this.mBytesVector.getBytes();
        VideoEncoderType r1 = r13.mEncoderType;
        if (r1 != VideoEncoderType.HARD_ENCODER_H264) goto L14;
        int r2 = r13.mFrameType;
        if (r2 == 6) goto L12;
        if (r2 == 5) goto L12;
        int r3 = r13.mBufferSize - 4;
        r16[0] = (byte) ((r3 >>> 24) & 255);
        r16[1] = (byte) ((r3 >>> 16) & 255);
        r16[2] = (byte) ((r3 >>> 8) & 255);
        r16[3] = (byte) (r3 & 255);
        r13.mDataByteBuffer.position(r13.mBufferOffset + 4);
        r13.mDataByteBuffer.limit(r13.mBufferOffset + r13.mBufferSize);
        r13.mDataByteBuffer.get(r16, 4, r13.mBufferSize - 4);
    L19:
        this.svcTid = 255;
        this.svcSid = 255;
        TransmitUploadInfo.access$102(this.mTransmitUploadInfoMap.get(Integer.valueOf(r13.mStreamId)), false);
        if (r13.mEncoderType != VideoEncoderType.SOFT_ENCODER_X264) goto L30;
        if (r13.mBufferSize < 6) goto L30;
        r13.mDataByteBuffer.rewind();
        r13.mDataByteBuffer.position(4);
        r13.mDataByteBuffer.get(this.externNaluData, 0, 2);
        byte[] r4 = this.externNaluData;
        if ((r4[0] & 31) != 14) goto L30;
        byte r5 = r4[1];
        int r6 = (r5 >>> 3) & 7;
        this.svcSid = r6;
        int r7 = r5 & 7;
        this.svcTid = r7;
        if (r6 != 255) goto L28;
        if (r7 == 255) goto L30;
    L28:
        TransmitUploadInfo.access$102(this.mTransmitUploadInfoMap.get(Integer.valueOf(r13.mStreamId)), true);
    L30:
        if (r13.isUsePbo == true) goto L32;
        YMFVideoEncodeFrame r8 = this.mVideoEncodeFrame;
        long r9 = r13.mYYPtsMillions;
        long r10 = this.mDeltaPtsDts;
        r8.pts = r9 + r10;
        long r11 = r13.mDtsMillions + r10;
    L33:
        r8.dts = r11;
        YMFVideoEncodeFrame r12 = this.mVideoEncodeFrame;
        r12.svcSid = this.svcSid;
        r12.svcTid = this.svcTid;
        r12.data = r16;
        r12.len = r13.mBufferSize;
        r12.width = r13.mWidth;
        r12.height = r13.mHeight;
        r12.streamId = r13.mStreamId;
        r12.frameType = r13.mFrameType;
        r12.encodeType = r13.mEncoderType;
        r12.yySeiData = null;
        long r17 = r12.pts - this.mDeltaPtsDts;
        if (CameraInterface.getInstance().getPtsSeiMap().containsKey(Long.valueOf(r17)) == false) goto L46;
        Iterator<Map.Entry<Long, YYSeiData>> r18 = CameraInterface.getInstance().getPtsSeiMap().entrySet().iterator();
    L37:
        if (r18.hasNext() == false) goto L41;
        long r19 = r18.next().getKey().longValue();
        if (r19 >= (r17 - 1000)) goto L37;
        CameraInterface.getInstance().getPtsSeiMap().remove(Long.valueOf(r19));
        goto L37
    L41:
        YYSeiData r110 = CameraInterface.getInstance().getPtsSeiMap().remove(Long.valueOf(r17));
        if (r110 == null) goto L46;
        byte[] r111 = r110.data;
        if (r111 == null) goto L46;
        this.mVideoEncodeFrame.yySeiData = r111;
    L46:
        this.mLiveSession.onEncodeFrameData(this.mVideoEncodeFrame);
        this.mBytesVector.clear();
        int r112 = r13.mFrameType;
        if (r112 == 6) goto L50;
        if (r112 == 5) goto L50;
        TransmitUploadInfo.access$200(this.mTransmitUploadInfoMap.get(Integer.valueOf(r13.mStreamId)), r13.mYYPtsMillions);
        this.mTransmitUploadInfoMap.get(Integer.valueOf(r13.mStreamId)).calcDeltaMaxPtsDts(r13.mStreamId, r13.mYYPtsMillions, r13.mDtsMillions);
    L50:
        this.mTransmitUploadInfoMap.get(Integer.valueOf(r13.mStreamId)).calcEncodeInfo(r13);
        return false;
    L32:
        r8 = this.mVideoEncodeFrame;
        long r20 = r13.mYYPtsMillions;
        long r21 = this.mDeltaPtsDts;
        long r113 = r13.mFrameDeltaDts;
        r8.pts = (r20 + r21) - r113;
        r11 = (r13.mDtsMillions + r21) - r113;
    L12:
        this.mFilterContext.getLiveMode();
        LiveSessionType r22 = LiveSessionType.LIVE_MODE_SCREEN_RECORD;
    L18:
        r13.mDataByteBuffer.rewind();
    L16:
        r13.mDataByteBuffer.get(r16, 0, r13.mBufferSize);
        goto L19
    L14:
        if (r1 != VideoEncoderType.HARD_ENCODER_H265) goto L17;
        r13.mDataByteBuffer.position(r13.mBufferOffset);
        r13.mDataByteBuffer.limit(r13.mBufferOffset + r13.mBufferSize);
        goto L16
    L17:
        VideoEncoderType r23 = VideoEncoderType.SOFT_ENCODER_X264;
        goto L18
    }
}
