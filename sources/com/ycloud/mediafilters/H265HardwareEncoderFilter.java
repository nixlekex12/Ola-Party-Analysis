package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.ycloud.mediacodec.VideoEncoderType;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.ByteVector;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class H265HardwareEncoderFilter extends H264HardwareEncoderFilter {
    private ByteVector mBytesVector;
    private int mDepSliceSegEn;
    private int mNumExtraSliceHeader;
    private int mOutReadNum;
    private int mOutputFlagPresentFlag;

    public H265HardwareEncoderFilter(MediaFilterContext r2) {
        super(r2);
        this.mBytesVector = new ByteVector(16384);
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
        this.mOutReadNum = (r0 * 2) + 1;
        return r2;
    }

    private static int test_bit(byte[] r1, int r2) {
        int r0 = r2 % 8;
        return (r1[r2 >> 3] >> (7 - r0)) & 1;
    }

    @Override // com.ycloud.mediafilters.H264HardwareEncoderFilter, com.ycloud.mediafilters.IEncodeFilter
    public VideoEncoderType getEncoderFilterType() {
        return VideoEncoderType.HARD_ENCODER_H265;
    }

    @Override // com.ycloud.mediafilters.H264HardwareEncoderFilter
    @TargetApi(16)
    public void onEncodedDataAvailableSample(ByteBuffer r2, MediaCodec.BufferInfo r3, long r4, long r6, MediaFormat r8) {
        c.b(this, "[Encoder]H265SurfaceEndoerFilter.OnEncodeDataAvailableSample");
        YYMediaSample r0 = this.mFilterContrext.getSampleAllocator().alloc();
        r0.mDtsMillions = r4;
        r0.mYYPtsMillions = r6;
        r0.mMediaFormat = r8;
        r0.mFrameFlag = r3.flags;
        r0.mWidth = r8.getInteger("width");
        r0.mHeight = r8.getInteger("height");
        r0.mDataByteBuffer = r2;
        int r5 = r3.offset;
        r0.mBufferOffset = r5;
        r0.mBufferSize = r3.size;
        r0.mEncoderType = VideoEncoderType.HARD_ENCODER_H265;
        r2.position(r5);
        this.mBytesVector.put(r2, r3.size);
        r2.position(r3.offset);
        int r7 = parseSliceType(this.mBytesVector.getBytes(), this.mBytesVector.size());
        if (r7 != 1) goto L5;
    L8:
        r0.mFrameType = 4;
    L9:
        this.mBytesVector.clear();
        deliverToDownStream(r0);
        handleEncodedFrameStats(r0.mBufferSize, getInputFrameByteSize(), r0.mFrameType);
        r0.decRef();
        return;
    L5:
        if (r7 == 2) goto L8;
        r0.mFrameType = 1;
        goto L9
    }

    @Override // com.ycloud.mediafilters.H264HardwareEncoderFilter
    @TargetApi(16)
    public void onEncodedHeaderAvailableSample(ByteBuffer r1, MediaCodec.BufferInfo r2, long r3, long r5, MediaFormat r7) {
        byte[] r4 = new byte[r2.size];
        r1.get(r4);
        parsePPS(r4, r2.size);
        YYMediaSample r6 = this.mFilterContrext.getSampleAllocator().alloc();
        r6.mYYPtsMillions = 0;
        r6.mDtsMillions = 0;
        r6.mMediaFormat = r7;
        r6.mFrameFlag = r2.flags;
        r6.mWidth = r7.getInteger("width");
        r6.mHeight = r7.getInteger("height");
        r6.mDataByteBuffer = ByteBuffer.wrap(r4);
        r6.mBufferOffset = 0;
        r6.mBufferSize = r2.size;
        r6.mEncoderType = VideoEncoderType.HARD_ENCODER_H265;
        r6.mFrameType = 9;
        deliverToDownStream(r6);
        handleEncodedFrameStats(r6.mBufferSize, getInputFrameByteSize(), r6.mFrameType);
        r6.decRef();
    }

    @Override // com.ycloud.mediafilters.H264HardwareEncoderFilter, com.ycloud.mediacodec.videocodec.HardEncodeListner
    public void onEncoderFormatChanged(MediaFormat r1) {
        super.onEncoderFormatChanged(r1);
    }

    @Override // com.ycloud.mediafilters.H264HardwareEncoderFilter, com.ycloud.mediacodec.videocodec.HardEncodeListner
    public void onError(long r1, String r3) {
        _OnError(r1, r3);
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
        int r4 = r3 + this.mOutReadNum;
        int r8 = read_ue(r5, r4);
        int r9 = r4 + this.mOutReadNum;
        int r10 = r9 + 1;
        this.mDepSliceSegEn = read_bits(r5, r9, 1);
        this.mOutputFlagPresentFlag = read_bits(r5, r10, 1);
        this.mNumExtraSliceHeader = read_bits(r5, r10 + 1, 3);
        c.j(this, "[Encoder]H265SurfaceEncoder::parsePPS Type, picId:" + r7 + ", seqId:" + r8 + ", mDepSliceSegEn:" + this.mDepSliceSegEn + ", mOutputFlagPresentFlag:" + this.mOutputFlagPresentFlag + ", mNumExtraSliceHeader:" + this.mNumExtraSliceHeader);
        return;
    L43:
        return;
    }

    public int parseSliceType(byte[] r9, int r10) {
        int r11 = naltype(r9, r10);
        if (r11 >= 0) goto L9;
        StringBuilder r12 = new StringBuilder();
        String r1 = "[Encoder]H265SurfaceEncoder::parseSliceType, unknown, ntype:";
    L5:
        r12.append(r1);
        r12.append(r11);
        String r13 = r12.toString();
    L6:
        c.j(this, r13);
        return 255;
    L9:
        if (r11 >= 16) goto L11;
    L14:
        int r3 = 32;
        if (r11 >= 32) goto L17;
    L19:
        int r14 = 0;
        byte r4 = r9[0];
        if (r4 == 0) goto L22;
    L28:
        if (r4 == 0) goto L30;
    L51:
        r13 = "[Encoder]H265SurfaceEncoder::parseSliceType, unknown slice type";
        goto L6
    L30:
        if (r9[1] != 0) goto L51;
        if (r9[2] != 1) goto L51;
        r3 = 24;
    L34:
        int r5 = r3 + 16;
        int r2 = r5 + 1;
        int r6 = read_bits(r9, r5, 1);
        int r7 = r2 + this.mOutReadNum;
        if (r6 == 0) goto L37;
        int r8 = 0;
    L42:
        if (r8 == 0) goto L45;
        return 255;
    L45:
        if (r14 >= this.mNumExtraSliceHeader) goto L48;
        read_bits(r9, r7, 1);
        r14 = r14 + 1;
        r7 = r7 + 1;
        goto L45
    L48:
        if (read_ue(r9, r7) != 2) goto L53;
        return 2;
    L53:
        return 255;
    L37:
        if (this.mDepSliceSegEn == 0) goto L39;
        r8 = read_bits(r9, r7, 1);
        r7 = r7 + 1;
    L40:
        read_ue(r9, r7);
        r7 = r7 + this.mOutReadNum;
        goto L42
    L39:
        r8 = 0;
        goto L40
    L22:
        if (r9[1] != 0) goto L28;
        if (r9[2] != 0) goto L28;
        if (r9[3] != 1) goto L28;
    L17:
        if (r11 > 34) goto L19;
        r12 = new StringBuilder();
        r1 = "[Encoder]H265SurfaceEncoder::parseSliceType, PPS/VPS/SPS, ntype:";
        goto L5
    L11:
        if (r11 > 23) goto L14;
        c.j(this, "[Encoder]H265SurfaceEncoder::parseSliceType, IDR, ntype:" + r11);
        return 1;
    }
}
