package com.yy.mediaframework.filters;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaFormat;
import androidx.annotation.RequiresApi;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.model.ByteVector;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.model.YYMediaSampleAlloc;
import com.yy.mediaframework.stat.YMFLiveUsrBehaviorStat;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class H265HardwareEncoderFilter extends H264HardwareEncoderFilter {
    private final int SyncFrameDurationMs;
    private ByteVector mBytesVector;
    private byte[] mFilteData;
    private boolean mFirstFrameEncode;
    public YYMediaSample mSpsSample;
    private int m_DepSliceSegEn;
    private long m_lastSyncFrameTime;
    private int m_numExtraSliceHeader;
    private int m_outReadNum;
    private int m_outputFlagPresentFlag;

    public class NaluOffset {
        int position;
        final /* synthetic */ H265HardwareEncoderFilter this$0;
        int typeOffset;

        public NaluOffset(H265HardwareEncoderFilter r1) {
            this.this$0 = r1;
        }
    }

    public H265HardwareEncoderFilter(VideoLiveFilterContext r2) {
        super(r2);
        this.SyncFrameDurationMs = 3100;
        this.mBytesVector = new ByteVector(16384);
        this.mSpsSample = new YYMediaSample();
    }

    @RequiresApi
    private int filteSpsPpsFormIDRFrame(ByteBuffer r5, MediaCodec.BufferInfo r6, YYMediaSample r7) {
        int r2 = 0;
        if (r5.remaining() >= r6.size) goto L5;
        return 0;
    L5:
        r5.position(r6.offset);
    L6:
        int r0 = findNALUnit(r5).position;
        if (r0 == (-1)) goto L22;
        byte r1 = r5.get();
        if (r1 == 64) goto L6;
        if (r1 == 66) goto L6;
        if (r1 == 68) goto L6;
        if (r1 == 38) goto L21;
        if (r1 != 40) goto L6;
    L21:
        YMFLog.info(this, "[Encoder ]", "filteSpsPpsFormIDRFrame naluTypeValue = " + r1);
        r7.mBufferOffset = r6.offset + r0;
        r7.mBufferSize = r6.size - r0;
        r2 = r0;
    L22:
        r5.rewind();
        return r2;
    }

    private NaluOffset findNALUnit(ByteBuffer r9) {
        int r0 = r9.position();
        NaluOffset r1 = new NaluOffset(this);
    L4:
        if (r9.remaining() <= 4) goto L19;
        byte r2 = r9.get();
        byte r4 = r9.get();
        byte r5 = r9.get();
        if (r2 != 0) goto L11;
        if (r4 != 0) goto L11;
        if (r5 != 1) goto L11;
        r1.position = r0;
        r1.typeOffset = 3;
        return r1;
    L11:
        byte r7 = r9.get();
        if (r2 != 0) goto L18;
        if (r4 != 0) goto L18;
        if (r5 != 0) goto L18;
        if (r7 != 1) goto L18;
        r1.position = r0;
        r1.typeOffset = 4;
        return r1;
    L18:
        r0 = r0 + 1;
        r9.position(r0);
        goto L4
    L19:
        return r1;
    }

    private NaluOffset findNALUnit(byte[] r6, int r7, int r8) {
        NaluOffset r0 = new NaluOffset(this);
    L4:
        if (r7 >= (r8 - 4)) goto L23;
        byte r2 = r6[r7];
        if (r2 == 0) goto L8;
    L15:
        if (r2 != 0) goto L22;
        if (r6[r7 + 1] != 0) goto L22;
        if (r6[r7 + 2] != 1) goto L22;
        r0.position = r7;
        r0.typeOffset = 3;
        return r0;
    L22:
        r7 = r7 + 1;
        goto L4
    L8:
        if (r6[r7 + 1] != 0) goto L15;
        if (r6[r7 + 2] != 0) goto L15;
        if (r6[r7 + 3] != 1) goto L15;
        r0.position = r7;
        r0.typeOffset = 4;
        return r0;
    L23:
        r0.position = -1;
        r0.typeOffset = 0;
        return r0;
    }

    private int findStartCode(byte[] r5, int r6) {
        byte r7 = r5[0];
        if (r7 == 0) goto L5;
    L11:
        if (r7 == 0) goto L13;
    L17:
        return -1;
    L13:
        if (r5[1] != 0) goto L17;
        if (r5[2] != 1) goto L17;
        return 3;
    L5:
        if (r5[1] != 0) goto L11;
        if (r5[2] != 0) goto L11;
        if (r5[3] != 1) goto L11;
        return 4;
    }

    @RequiresApi
    private void freshParamSequence(int r3, ByteBuffer r4, MediaCodec.BufferInfo r5, MediaFormat r6) {
        byte[] r7 = new byte[r3];
        r4.get(r7);
        parsePPS(r7, r3);
        r4.rewind();
        YYMediaSample r8 = YYMediaSampleAlloc.instance().alloc();
        r8.mYYPtsMillions = 0;
        r8.mDtsMillions = 0;
        YYMediaSample r0 = this.mSpsSample;
        r8.mMediaFormat = r0.mMediaFormat;
        r8.mFrameFlag = r0.mFrameFlag;
        r8.mWidth = r6.getInteger("width");
        r8.mHeight = r6.getInteger("height");
        r8.mDataByteBuffer = ByteBuffer.wrap(r7);
        r8.mBufferOffset = 0;
        r8.mBufferSize = r3;
        r8.mEncoderType = VideoEncoderType.HARD_ENCODER_H265;
        r8.mFrameType = 9;
        this.mSpsSample.assigne(r8);
    }

    public static int naltype(byte[] r4, int r5) {
        byte r6 = r4[0];
        if (r6 == 0) goto L5;
    L11:
        if (r6 == 0) goto L13;
    L18:
        return -1;
    L13:
        if (r4[1] != 0) goto L18;
        if (r4[2] != 1) goto L18;
        byte r7 = r4[3];
    L20:
        return (r7 & 126) >> 1;
    L5:
        if (r4[1] != 0) goto L11;
        if (r4[2] != 0) goto L11;
        if (r4[3] != 1) goto L11;
        r7 = r4[4];
        goto L20
    }

    private static int read_bits(byte[] r3, int r4, int r5) {
        int r0 = 0;
    L3:
        int r1 = r5 - 1;
        if (r5 <= 0) goto L6;
        int r6 = r0 << 1;
        int r2 = r4 + 1;
        int r7 = test_bit(r3, r4) + r6;
        r5 = r1;
        r0 = r7;
        r4 = r2;
        goto L3
    L6:
        return r0;
    }

    private int read_ue(byte[] r4, int r5) {
        int r0 = -1;
        int r1 = 0;
    L4:
        if (r1 != 0) goto L6;
        r1 = test_bit(r4, (r5 + r0) + 1);
        r0 = r0 + 1;
        goto L4
    L6:
        int r2 = ((1 << r0) - 1) + read_bits(r4, (r5 + r0) + 1, r0);
        this.m_outReadNum = (r0 * 2) + 1;
        return r2;
    }

    private static int test_bit(byte[] r1, int r2) {
        int r0 = r2 % 8;
        return (r1[r2 >> 3] >> (7 - r0)) & 1;
    }

    @Override // com.yy.mediaframework.filters.H264HardwareEncoderFilter, com.yy.mediaframework.filters.IEncodeFilter
    public VideoEncoderType getEncoderFilterType() {
        return VideoEncoderType.HARD_ENCODER_H265;
    }

    @Override // com.yy.mediaframework.filters.H264HardwareEncoderFilter, com.yy.mediaframework.encoder.HardEncodeListner
    @TargetApi(16)
    public void onEncodedDataAvailableSample(ByteBuffer r3, MediaCodec.BufferInfo r4, long r5, long r7, MediaFormat r9) {
        YMFLog.debug(this, "[Encoder ]", "OnEncodeDataAvailableSample get in");
        YYMediaSample r0 = YYMediaSampleAlloc.instance().alloc();
        r0.mDtsMillions = r5;
        r0.mYYPtsMillions = r7;
        r0.mMediaFormat = r9;
        r0.mFrameFlag = r4.flags;
        r0.mWidth = r9.getInteger("width");
        r0.mHeight = r9.getInteger("height");
        r0.mDataByteBuffer = r3;
        r0.mBufferOffset = r4.offset;
        r0.mBufferSize = r4.size;
        r0.mEncoderType = VideoEncoderType.HARD_ENCODER_H265;
        if (this.mFirstFrameEncode == true) goto L5;
        YMFLiveUsrBehaviorStat.getInstance().notifyFirstFrameEncode(r0.mYYPtsMillions);
        this.mFirstFrameEncode = true;
    L5:
        int r6 = 0;
    L7:
        if (r3.get(((r4.offset + r4.size) - 1) - r6) != 0) goto L9;
        r6 = r6 + 1;
        goto L7
    L9:
        int r8 = r0.mBufferSize;
        if (r6 >= r8) goto L12;
        r0.mBufferSize = r8 - r6;
    L12:
        r3.position(r4.offset);
        this.mBytesVector.put(r3, r4.size);
        r3.position(r4.offset);
        int r10 = parseSliceType(this.mBytesVector.getBytes(), this.mBytesVector.size());
        if (r10 != 1) goto L15;
    L24:
        r0.mFrameType = 4;
        if (r10 != 1) goto L28;
        this.m_lastSyncFrameTime = System.currentTimeMillis();
    L28:
        if ((System.currentTimeMillis() - this.m_lastSyncFrameTime) <= 3100) goto L30;
        requestSyncFrame();
        this.m_lastSyncFrameTime = System.currentTimeMillis();
    L30:
        this.mBytesVector.clear();
        if (r0.mFrameType != 4) goto L35;
        YYMediaSample r11 = this.mSpsSample;
        if (r11 == null) goto L35;
        deliverToDownStream(r11);
    L35:
        deliverToDownStream(r0);
        handleEncodedFrameStats(r0.mBufferSize, getInputFrameByteSize(), r0.mFrameType);
        r0.decRef();
        return;
    L15:
        if (r10 == 2) goto L24;
        if (r10 == 3) goto L20;
        r0.mFrameType = 1;
        goto L28
    L20:
        if ((r4.flags & 1) == 0) goto L22;
        r0.mFrameType = 4;
        this.m_lastSyncFrameTime = System.currentTimeMillis();
        freshParamSequence(filteSpsPpsFormIDRFrame(r3, r4, r0), r3, r4, r9);
        goto L28
    L22:
        r0.mFrameType = 9;
        goto L28
    }

    @Override // com.yy.mediaframework.filters.H264HardwareEncoderFilter, com.yy.mediaframework.encoder.HardEncodeListner
    @TargetApi(16)
    public void onEncodedHeaderAvailableSample(ByteBuffer r3, MediaCodec.BufferInfo r4, long r5, long r7, MediaFormat r9) {
        byte[] r8 = new byte[r4.size];
        if (this.mFirstEncoderDataOut.get() == true) goto L5;
        onFirstEncodedDataOut();
    L5:
        r3.get(r8);
        parsePPS(r8, r4.size);
        YYMediaSample r6 = YYMediaSampleAlloc.instance().alloc();
        r6.mYYPtsMillions = 0;
        r6.mDtsMillions = 0;
        r6.mMediaFormat = r9;
        r6.mFrameFlag = r4.flags;
        r6.mWidth = r9.getInteger("width");
        r6.mHeight = r9.getInteger("height");
        r6.mDataByteBuffer = ByteBuffer.wrap(r8);
        r6.mBufferOffset = 0;
        r6.mBufferSize = r4.size;
        r6.mEncoderType = VideoEncoderType.HARD_ENCODER_H265;
        r6.mFrameType = 9;
        this.mSpsSample.assigne(r6);
        deliverToDownStream(r6);
        this.m_lastSyncFrameTime = System.currentTimeMillis();
        handleEncodedFrameStats(r6.mBufferSize, getInputFrameByteSize(), r6.mFrameType);
        r6.decRef();
        this.mEncoder.recoverCachedPtsList(r5);
    }

    @Override // com.yy.mediaframework.filters.H264HardwareEncoderFilter, com.yy.mediaframework.encoder.HardEncodeListner
    public void onEncoderFomratChanged(MediaFormat r1) {
        super.onEncoderFomratChanged(r1);
    }

    @Override // com.yy.mediaframework.filters.H264HardwareEncoderFilter, com.yy.mediaframework.encoder.HardEncodeListner
    public void onError(long r1, String r3, String r4) {
        _OnError(r1, r3, r4);
    }

    @Override // com.yy.mediaframework.filters.H264HardwareEncoderFilter, com.yy.mediaframework.encoder.HardEncodeListner
    public void onPreviewTextureAvailable(SurfaceTexture r1) {
    }

    public void parsePPS(byte[] r5, int r6) {
        if (r5 == null) goto L42;
        if (r6 <= 0) goto L43;
        int r0 = 0;
    L7:
        if ((r0 + 5) > r6) goto L31;
        byte r1 = r5[r0];
        if (r1 == 0) goto L11;
    L17:
        if (r1 == 0) goto L19;
    L23:
        int r2 = r0;
    L24:
        if (r0 == r2) goto L25;
        if (((r5[r2] & 126) >> 1) == 34) goto L28;
        r0 = r2;
        goto L7
    L28:
        r0 = r2;
        goto L31
    L25:
        r0 = r2 + 1;
        goto L7
    L19:
        if (r5[r0 + 1] != 0) goto L23;
        r2 = r0 + 3;
        if (r5[r2] != 1) goto L23;
    L11:
        if (r5[r0 + 1] != 0) goto L17;
        if (r5[r0 + 2] != 0) goto L17;
        if (r5[r0 + 3] != 1) goto L17;
        r2 = r0 + 4;
    L31:
        if ((r0 + 5) < r6) goto L33;
        return;
    L33:
        int r3 = (r0 + 2) * 8;
        int r7 = read_ue(r5, r3);
        int r4 = r3 + this.m_outReadNum;
        int r8 = read_ue(r5, r4);
        int r9 = r4 + this.m_outReadNum;
        int r10 = r9 + 1;
        this.m_DepSliceSegEn = read_bits(r5, r9, 1);
        this.m_outputFlagPresentFlag = read_bits(r5, r10, 1);
        this.m_numExtraSliceHeader = read_bits(r5, r10 + 1, 3);
        YMFLog.info(this, "[Encoder ]", "H265SurfaceEncoder parsePPS Type, picId:" + r7 + ", seqId:" + r8 + ", m_DepSliceSegEn:" + this.m_DepSliceSegEn + ", m_outputFlagPresentFlag:" + this.m_outputFlagPresentFlag + ", m_numExtraSliceHeader:" + this.m_numExtraSliceHeader);
        return;
    L43:
        return;
    }

    public int parseSliceType(byte[] r11, int r12) {
        int r13 = naltype(r11, r12);
        if (r13 >= 0) goto L8;
        String r14 = "H265SurfaceEncoder parseSliceType, unknown, ntype:" + r13;
    L5:
        YMFLog.info(this, "[Encoder ]", r14);
        return 255;
    L8:
        if (r13 >= 16) goto L10;
    L13:
        int r5 = 32;
        if (r13 >= 32) goto L16;
    L19:
        if (r13 != 1) goto L22;
        String r15 = "H265SurfaceEncoder parseSliceType, P Frame";
    L21:
        YMFLog.debug(this, "[Encoder ]", r15);
    L24:
        int r16 = 0;
        byte r6 = r11[0];
        if (r6 == 0) goto L27;
    L33:
        if (r6 == 0) goto L35;
    L56:
        r14 = "H265SurfaceEncoder parseSliceType, unknown slice type";
        goto L5
    L35:
        if (r11[1] != 0) goto L56;
        if (r11[2] != 1) goto L56;
        r5 = 24;
    L39:
        int r7 = r5 + 16;
        int r1 = r7 + 1;
        int r2 = read_bits(r11, r7, 1);
        read_ue(r11, r1);
        int r3 = r1 + this.m_outReadNum;
        if (r2 == 0) goto L42;
        int r4 = 0;
    L47:
        if (r4 == 0) goto L50;
        return 255;
    L50:
        if (r16 >= this.m_numExtraSliceHeader) goto L53;
        read_bits(r11, r3, 1);
        r16 = r16 + 1;
        r3 = r3 + 1;
        goto L50
    L53:
        if (read_ue(r11, r3) != 2) goto L58;
        return 2;
    L58:
        return 255;
    L42:
        if (this.m_DepSliceSegEn == 0) goto L44;
        r4 = read_bits(r11, r3, 1);
        r3 = r3 + 1;
    L45:
        read_ue(r11, r3);
        r3 = r3 + this.m_outReadNum;
        goto L47
    L44:
        r4 = 0;
        goto L45
    L27:
        if (r11[1] != 0) goto L33;
        if (r11[2] != 0) goto L33;
        if (r11[3] != 1) goto L33;
    L22:
        if (r13 != 0) goto L24;
        r15 = "H265SurfaceEncoder parseSliceType, B Frame";
        goto L21
    L16:
        if (r13 > 34) goto L19;
        YMFLog.info(this, "[Encoder ]", "H265SurfaceEncoder parseSliceType, PPS/VPS/SPS, ntype:" + r13);
        return 3;
    L10:
        if (r13 > 23) goto L13;
        YMFLog.info(this, "[Encoder ]", "H265SurfaceEncoder parseSliceType, IDR, ntype:" + r13);
        return 1;
    }

    @Override // com.yy.mediaframework.filters.H264HardwareEncoderFilter, com.yy.mediaframework.filters.IEncodeFilter
    public void stopEncode() {
        super.stopEncode();
    }

    @Override // com.yy.mediaframework.filters.H264HardwareEncoderFilter, com.yy.mediaframework.filters.IEncodeFilter
    public boolean stopEncoderAsync() {
        return super.stopEncoderAsync();
    }
}
