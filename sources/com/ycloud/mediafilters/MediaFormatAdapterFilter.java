package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import com.ycloud.api.common.SampleType;
import com.ycloud.mediacodec.VideoEncoderType;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class MediaFormatAdapterFilter extends AbstractYYMediaFilter {
    private byte[] m00Byte;
    private MediaFilterContext mFilterContext;
    private int mFrameCnt;
    private boolean mIFrameMode;
    private long mLastVideoFrameReceiveStamp;
    private long mLastVideoFrameSetPts;
    private byte[] mNAL3StartCode;
    private boolean mNal3ToNal4;
    private byte[] mStartCodeTest;
    private MediaFormat mVideoMediaFormat;

    public MediaFormatAdapterFilter(MediaFilterContext r3) {
        this.mStartCodeTest = new byte[3];
        this.mNAL3StartCode = new byte[]{0, 0, 1};
        this.m00Byte = new byte[]{0};
        this.mFilterContext = r3;
    }

    private void deliverToDownStream2(YYMediaSample r9) {
        if (r9.mMediaFormat == null) goto L8;
        if (r9.mDataByteBuffer != null) goto L8;
    L19:
        deliverToDownStream(r9);
        return;
    L8:
        if ((r9.mBufferFlag & 2) != 0) goto L19;
        if (r9.mDataByteBuffer == null) goto L19;
        if (r9.mBufferSize < 0) goto L19;
        float r0 = this.mFilterContext.getRecordConfig().getRecordSpeed();
        long r1 = r9.mAndoridPtsNanos;
        double r3 = Math.abs(r0 - 1.0f);
        long r4 = r1 - this.mLastVideoFrameReceiveStamp;
        if (r3 < 1.0E-6d) goto L18;
        r4 = (long) (r4 / r0);
    L18:
        r9.mAndoridPtsNanos = r4 + this.mLastVideoFrameSetPts;
        this.mLastVideoFrameSetPts = r9.mAndoridPtsNanos;
        this.mLastVideoFrameReceiveStamp = r1;
        goto L19
    }

    private MediaFormat getVideoMediaFormat(YYMediaSample r3) {
        if (this.mVideoMediaFormat != null) goto L6;
        c.j(this, "[mediaformat]createVideoFormat, codec=264 width=" + r3.mWidth + " height" + r3.mHeight);
        this.mVideoMediaFormat = MediaFormat.createVideoFormat("video/avc", r3.mWidth, r3.mHeight);
    L6:
        return this.mVideoMediaFormat;
    }

    private boolean isStartWithNAL3Length(YYMediaSample r6) {
        int r0 = r6.mBufferSize;
        if (r0 < 3) goto L7;
        r0 = 3;
    L7:
        if (r0 < 3) goto L13;
        ByteBuffer r1 = r6.mDataByteBuffer;
        if (r1 == null) goto L13;
        int r2 = r1.position();
        r6.mDataByteBuffer.get(this.mStartCodeTest, 0, r0);
        boolean r3 = Arrays.equals(this.mStartCodeTest, this.mNAL3StartCode);
        r6.mDataByteBuffer.position(r2);
        return r3;
    L13:
        return false;
    }

    private boolean processH264MediaSample(YYMediaSample r8) {
        if (r8.mEndOfStream == false) goto L6;
        r8.mBufferFlag |= 4;
    L6:
        if (isStartWithNAL3Length(r8) == true) goto L8;
    L12:
        int r0 = r8.mFrameType;
        if (r0 != 6) goto L20;
        MediaFormat r1 = getVideoMediaFormat(r8);
        ByteBuffer r2 = ByteBuffer.allocateDirect(r8.mBufferSize);
        r2.order(ByteOrder.nativeOrder());
        ByteBuffer r3 = r8.mDataByteBuffer;
        if (r3 == null) goto L17;
        int r4 = r3.position();
        r8.mDataByteBuffer.position(r8.mBufferOffset);
        r2.put(r8.mDataByteBuffer);
        r2.flip();
        r8.mDataByteBuffer.position(r4);
    L17:
        r1.setByteBuffer("csd-1", r2);
        StringBuilder r9 = new StringBuilder();
        r9.append("[mediaformat]processH264MediaSample set pps to MediaFormat pps.size=");
        r9.append(r2.remaining());
        String r5 = "pps.limit=";
    L18:
        r9.append(r5);
        r9.append(r2.limit());
        c.j(this, r9.toString());
    L43:
        return false;
    L20:
        if (r0 != 5) goto L26;
        MediaFormat r6 = getVideoMediaFormat(r8);
        r2 = ByteBuffer.allocateDirect(r8.mBufferSize);
        r2.order(ByteOrder.nativeOrder());
        ByteBuffer r7 = r8.mDataByteBuffer;
        if (r7 == null) goto L24;
        int r10 = r7.position();
        r8.mDataByteBuffer.position(r8.mBufferOffset);
        r2.put(r8.mDataByteBuffer);
        r2.flip();
        r8.mDataByteBuffer.position(r10);
    L24:
        r6.setByteBuffer("csd-0", r2);
        r9 = new StringBuilder();
        r9.append("[mediaformat]processH264MediaSample set sps to MediaFormat, sps.size=");
        r9.append(r2.remaining());
        r5 = "sps.limit=";
        goto L18
    L26:
        if (this.mVideoMediaFormat == null) goto L28;
        YYMediaSample r11 = this.mFilterContext.getSampleAllocator().alloc();
        r11.mSampleType = SampleType.VIDEO;
        r11.mMediaFormat = this.mVideoMediaFormat;
        c.j(this, "[mediaformat]processH264MediaSample deliver MediaFormat to muxer begin");
        deliverToDownStream2(r11);
        c.j(this, "[mediaformat]processH264MediaSample deliver MediaFormat to muxer end");
        r11.decRef();
        this.mVideoMediaFormat = null;
    L28:
        r8.mAndoridPtsNanos = (r8.mYYPtsMillions * 1000) * 1000;
        int r12 = r8.mFrameType;
        if (r12 == 4) goto L35;
        if (r12 == 0) goto L35;
        if (this.mIFrameMode == false) goto L36;
        c.j(this, "[mediaformat]processH264MediaSample got no IFrame----");
    L36:
        int r13 = this.mFrameCnt + 1;
        this.mFrameCnt = r13;
        if ((r13 % 30) != 0) goto L40;
        c.j(this, "[mediaformat]processH264MediaSample deliver to muxer, frame cnt:" + this.mFrameCnt);
    L40:
        if (r8.mEndOfStream == true) goto L42;
        this.mFilterContext.mStateMonitor.y(0, r8.mYYPtsMillions);
    L42:
        deliverToDownStream2(r8);
    L35:
        r8.mBufferFlag |= 1;
        goto L36
    L8:
        if (this.mNal3ToNal4 == false) goto L12;
        if (r8.mSampleType != SampleType.VIDEO) goto L12;
        int r14 = r8.mBufferSize + 1;
        r8.mBufferSize = r14;
        ByteBuffer r15 = ByteBuffer.allocateDirect(r14);
        r15.order(ByteOrder.nativeOrder());
        r15.put(this.m00Byte);
        r15.put(r8.mDataByteBuffer);
        r15.flip();
        r8.mDataByteBuffer = r15;
        r8.mBufferOffset = 0;
        c.j(this, "[mediaformat]replace the nal 3 with nal 4 =================");
        goto L12
    }

    public void init() {
        this.mLastVideoFrameReceiveStamp = 0;
        this.mLastVideoFrameSetPts = 0;
        this.mFilterContext.mStateMonitor.z(0);
        this.mFilterContext.mStateMonitor.z(1);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r2, Object r3) {
        if (r2.mEncoderType == VideoEncoderType.SOFT_ENCODER_X264) goto L5;
    L8:
        deliverToDownStream2(r2);
        return false;
    L5:
        if (r2.mSampleType != SampleType.VIDEO) goto L8;
        return processH264MediaSample(r2);
    }

    public void setNAL3ValidNAL4(boolean r1) {
        this.mNal3ToNal4 = r1;
    }

    public void setmIFrameMode(boolean r1) {
        this.mIFrameMode = r1;
    }
}
