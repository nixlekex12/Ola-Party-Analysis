package com.yy.mediaframework.decoder;

import android.annotation.TargetApi;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaFormat;
import androidx.annotation.NonNull;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.mediaframework.model.DecodeVideoConfig;
import com.yy.mediaframework.model.DecodeVideoSample;
import com.yy.mediaframework.model.YYPeripheralsVideoSampleAllocator;
import com.yy.mediaframework.utils.YMFLog;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
@TargetApi(16)
public class BaseHardwareDecoder extends BaseDecoder {
    private static final byte[] SYNC_FLAG = null;
    protected boolean isInited;
    protected MediaCodec.BufferInfo mBufferInfo;
    protected MediaCodec mDecoder;
    protected MediaFormat mDecoderFormat;
    private byte[] mHeader;
    protected ByteBuffer[] mInputBuffers;
    private int mNoFrameCnt;
    private OnDecoderSizeChangeListener mOnDecoderSizeChangeListener;
    private OnDecoderYUVListener mOnDecoderYUVListener;
    protected ByteBuffer[] mOutputBuffers;
    private Boolean mSupportFlexible;

    public interface OnDecoderSizeChangeListener {
        void onDecoderSizeChanged(int r1, int r2);
    }

    public interface OnDecoderYUVListener {
        void OnDecoderError();

        void OnDecoderYUVListener(int r1, int r2, ByteBuffer r3, Image r4, int r5, long r6, int r8);

        boolean onVerifyPts(long r1);
    }

    static {
        SYNC_FLAG = new byte[1];
    }

    public BaseHardwareDecoder(@NonNull int r1, @NonNull int r2, @NonNull String r3, @NonNull String r4) {
        super(r1, r2, r3, r4);
        this.mSupportFlexible = Boolean.FALSE;
        this.mHeader = null;
    }

    private String byte2hex(byte[] r6) {
        String r0 = "";
        if (r6 != null) goto L5;
    L15:
        YMFLog.info(this, "[Decoder ]", "invalid buffer");
        return "";
    L5:
        if (r6.length <= 0) goto L15;
        int r1 = 0;
    L9:
        if (r1 >= r6.length) goto L14;
        String r2 = Integer.toHexString(r6[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r2.length() != 1) goto L13;
        r2 = "0" + r2;
    L13:
        r0 = r0 + " " + r2;
        r1 = r1 + 1;
        goto L9
    L14:
        return r0;
    }

    private void resetDecoder() {
        release();
        initDecoder(this.mDecodeVideoConfig);
    }

    public boolean decoderHeaderChange(byte[] r6, int r7) {
        byte[] r0 = this.mHeader;
        if (r0 != null) goto L6;
        return true;
    L6:
        if (r0.length == r7) goto L8;
        return true;
    L8:
        int r2 = 0;
    L9:
        if (r2 >= r7) goto L14;
        if (this.mHeader[r2] != r6[r2]) goto L12;
        r2 = r2 + 1;
        goto L9
    L12:
        return true;
    L14:
        return false;
    }

    @Override // com.yy.mediaframework.decoder.BaseDecoder
    public long drainDecoder(DecodeVideoSample r17) {
        byte[] r3 = SYNC_FLAG;
        monitor-enter(r3);
    L101:
        th = move-exception;
        throw th;
    L5:
        if (this.isInited == false) goto L98;
        if (r17 == null) goto L98;
        MediaCodec r0 = this.mDecoder;     // Catch: Throwable -> L101
        if (r0 != null) goto L108;
        YMFLog.info(this, "[Decoder ]", "decoder not init yet.");     // Catch: Throwable -> L101
        monitor-exit(r3);     // Catch: Throwable -> L101
        return -1;
    L108:
        int r10 = r0.dequeueInputBuffer(200000);     // Catch: IllegalStateException -> L29 Throwable -> L101
        if (r10 < 0) goto L31;
        ByteBuffer r1 = this.mDecoder.getInputBuffer(r10);     // Catch: IllegalStateException -> L29 Throwable -> L101
        if (r1 == null) goto L19;
        r1.rewind();     // Catch: IllegalStateException -> L29 Throwable -> L101
        r1.put(r17.data, 0, r17.dataLenght);     // Catch: IllegalStateException -> L29 Throwable -> L101
    L19:
        int r2 = r17.frameType;     // Catch: IllegalStateException -> L29 Throwable -> L101
        if (r2 != 4) goto L22;
        this.mDecoder.queueInputBuffer(r10, 0, r17.dataLenght, r17.pts * 1000, 1);     // Catch: IllegalStateException -> L29 Throwable -> L101
        goto L31
    L22:
        if (r2 != 5) goto L24;
    L26:
        this.mDecoder.queueInputBuffer(r10, 0, r17.dataLenght, r17.pts * 1000, 2);     // Catch: IllegalStateException -> L29 Throwable -> L101
        goto L31
    L24:
        if (r2 == 6) goto L26;
        this.mDecoder.queueInputBuffer(r10, 0, r17.dataLenght, r17.pts * 1000, 0);     // Catch: IllegalStateException -> L29 Throwable -> L101
    L31:
        int r5 = -1;
    L106:
        r5 = this.mDecoder.dequeueOutputBuffer(this.mBufferInfo, 0);     // Catch: Throwable -> L55 IllegalStateException -> L57
        if (r5 >= 0) goto L35;
        if (r5 == (-3)) goto L45;
        if (r5 != (-2)) goto L48;
        MediaFormat r4 = this.mDecoder.getOutputFormat();     // Catch: Throwable -> L101
        this.mDecoderFormat = r4;     // Catch: Throwable -> L101
        this.mDecodeWidth = r4.getInteger("width");     // Catch: Throwable -> L101
        this.mDecodeHeight = this.mDecoderFormat.getInteger("height");     // Catch: Throwable -> L101
        YMFLog.debug(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_FORMAT_CHANGED format:" + this.mDecoder.getOutputFormat() + " width:" + this.mDecodeWidth + " height:" + this.mDecodeHeight);     // Catch: Throwable -> L101
        goto L106
    L48:
        if (r5 != (-1)) goto L91;
        int r6 = this.mNoFrameCnt + 1;     // Catch: Throwable -> L101
        this.mNoFrameCnt = r6;     // Catch: Throwable -> L101
        if ((r6 % 150) != 0) goto L52;
        resetDecoder();     // Catch: Throwable -> L101
        YMFLog.error(this, "[Decoder ]", "HardDecRender PushFrame noFrameCnt:" + this.mNoFrameCnt);     // Catch: Throwable -> L101
    L52:
        String r7 = "[Decoder ]";
        String r8 = "HardDecRender PushFrame INFO_TRY_AGAIN_LATER, no frame count:" + this.mNoFrameCnt;     // Catch: Throwable -> L101
    L53:
        YMFLog.debug(this, r7, r8);     // Catch: Throwable -> L101
    L91:
        long r9 = 0;
    L92:
        YYPeripheralsVideoSampleAllocator.instance().free(r17);     // Catch: Throwable -> L101
        monitor-exit(r3);     // Catch: Throwable -> L101
        return r9;
    L45:
        YMFLog.info(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_BUFFERS_CHANGED");     // Catch: Throwable -> L101
        goto L106
    L35:
        this.mDecoder.releaseOutputBuffer(r5, true);     // Catch: Throwable -> L101
        r9 = this.mBufferInfo.presentationTimeUs / 1000;     // Catch: Throwable -> L101
        MediaFormat r11 = this.mDecoder.getOutputFormat();     // Catch: IllegalStateException -> L41 Throwable -> L101
        this.mDecoderFormat = r11;     // Catch: IllegalStateException -> L41 Throwable -> L101
        int r12 = r11.getInteger("width");     // Catch: Throwable -> L101
        int r13 = this.mDecoderFormat.getInteger("height");     // Catch: Throwable -> L101
        OnDecoderSizeChangeListener r14 = this.mOnDecoderSizeChangeListener;     // Catch: Throwable -> L101
        if (r14 == null) goto L40;
        r14.onDecoderSizeChanged(r12, r13);     // Catch: Throwable -> L101
    L40:
        this.mNoFrameCnt = 0;     // Catch: Throwable -> L101
        goto L92
    L41:
        e = move-exception;
        String r15 = "[Decoder ]";
        String r16 = "getOutputFormat exception:" + e.toString();     // Catch: Throwable -> L101
    L43:
        YMFLog.error(this, r15, r16);     // Catch: Throwable -> L101
        goto L92
    L57:
        e = move-exception;
        YMFLog.error(this, "[Decoder ]", "dequeueOutputBuffer exception:" + e.toString());     // Catch: Throwable -> L55
        if (r5 < 0) goto L67;
        this.mDecoder.releaseOutputBuffer(r5, true);     // Catch: Throwable -> L101
        r9 = this.mBufferInfo.presentationTimeUs / 1000;     // Catch: Throwable -> L101
        MediaFormat r18 = this.mDecoder.getOutputFormat();     // Catch: IllegalStateException -> L65 Throwable -> L101
        this.mDecoderFormat = r18;     // Catch: IllegalStateException -> L65 Throwable -> L101
        int r19 = r18.getInteger("width");     // Catch: Throwable -> L101
        int r20 = this.mDecoderFormat.getInteger("height");     // Catch: Throwable -> L101
        OnDecoderSizeChangeListener r21 = this.mOnDecoderSizeChangeListener;     // Catch: Throwable -> L101
        if (r21 == null) goto L40;
        r21.onDecoderSizeChanged(r19, r20);     // Catch: Throwable -> L101
        goto L40
    L65:
        e = move-exception;
        r15 = "[Decoder ]";
        r16 = "getOutputFormat exception:" + e.toString();     // Catch: Throwable -> L101
        goto L43
    L67:
        if (r5 != (-3)) goto L69;
        YMFLog.info(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_BUFFERS_CHANGED");     // Catch: Throwable -> L101
        goto L91
    L69:
        if (r5 != (-2)) goto L71;
        MediaFormat r22 = this.mDecoder.getOutputFormat();     // Catch: Throwable -> L101
        this.mDecoderFormat = r22;     // Catch: Throwable -> L101
        this.mDecodeWidth = r22.getInteger("width");     // Catch: Throwable -> L101
        this.mDecodeHeight = this.mDecoderFormat.getInteger("height");     // Catch: Throwable -> L101
        r7 = "[Decoder ]";
        r8 = "HardDecRender PushFrame INFO_OUTPUT_FORMAT_CHANGED format:" + this.mDecoder.getOutputFormat() + " width:" + this.mDecodeWidth + " height:" + this.mDecodeHeight;     // Catch: Throwable -> L101
        goto L53
    L71:
        if (r5 != (-1)) goto L91;
        int r23 = this.mNoFrameCnt + 1;     // Catch: Throwable -> L101
        this.mNoFrameCnt = r23;     // Catch: Throwable -> L101
        if ((r23 % 150) != 0) goto L75;
        resetDecoder();     // Catch: Throwable -> L101
        YMFLog.error(this, "[Decoder ]", "HardDecRender PushFrame noFrameCnt:" + this.mNoFrameCnt);     // Catch: Throwable -> L101
    L75:
        r7 = "[Decoder ]";
        r8 = "HardDecRender PushFrame INFO_TRY_AGAIN_LATER, no frame count:" + this.mNoFrameCnt;     // Catch: Throwable -> L101
        goto L53
    L55:
        th = move-exception;
        if (r5 < 0) goto L84;
        this.mDecoder.releaseOutputBuffer(r5, true);     // Catch: Throwable -> L101
        r9 = this.mBufferInfo.presentationTimeUs / 1000;     // Catch: Throwable -> L101
        MediaFormat r24 = this.mDecoder.getOutputFormat();     // Catch: IllegalStateException -> L82 Throwable -> L101
        this.mDecoderFormat = r24;     // Catch: IllegalStateException -> L82 Throwable -> L101
        int r25 = r24.getInteger("width");     // Catch: Throwable -> L101
        int r26 = this.mDecoderFormat.getInteger("height");     // Catch: Throwable -> L101
        OnDecoderSizeChangeListener r27 = this.mOnDecoderSizeChangeListener;     // Catch: Throwable -> L101
        if (r27 == null) goto L40;
        r27.onDecoderSizeChanged(r25, r26);     // Catch: Throwable -> L101
        goto L40
    L82:
        e = move-exception;
        r15 = "[Decoder ]";
        r16 = "getOutputFormat exception:" + e.toString();     // Catch: Throwable -> L101
        goto L43
    L84:
        if (r5 == (-3)) goto L96;
        if (r5 == (-2)) goto L95;
        if (r5 != (-1)) goto L91;
        int r28 = this.mNoFrameCnt + 1;     // Catch: Throwable -> L101
        this.mNoFrameCnt = r28;     // Catch: Throwable -> L101
        if ((r28 % 150) != 0) goto L90;
        resetDecoder();     // Catch: Throwable -> L101
        YMFLog.error(this, "[Decoder ]", "HardDecRender PushFrame noFrameCnt:" + this.mNoFrameCnt);     // Catch: Throwable -> L101
    L90:
        r7 = "[Decoder ]";
        r8 = "HardDecRender PushFrame INFO_TRY_AGAIN_LATER, no frame count:" + this.mNoFrameCnt;     // Catch: Throwable -> L101
        goto L53
    L95:
        MediaFormat r29 = this.mDecoder.getOutputFormat();     // Catch: Throwable -> L101
        this.mDecoderFormat = r29;     // Catch: Throwable -> L101
        this.mDecodeWidth = r29.getInteger("width");     // Catch: Throwable -> L101
        this.mDecodeHeight = this.mDecoderFormat.getInteger("height");     // Catch: Throwable -> L101
        YMFLog.debug(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_FORMAT_CHANGED format:" + this.mDecoder.getOutputFormat() + " width:" + this.mDecodeWidth + " height:" + this.mDecodeHeight);     // Catch: Throwable -> L101
    L97:
        throw th;     // Catch: Throwable -> L101
    L96:
        YMFLog.info(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_BUFFERS_CHANGED");     // Catch: Throwable -> L101
    L29:
        e = move-exception;
        YMFLog.error(this, "[Decoder ]", "drain decoder exception:" + e.toString());     // Catch: Throwable -> L101
    L98:
        YMFLog.info(this, "[Decoder ]", "decoder not inited or invalid sample data.");     // Catch: Throwable -> L101
        monitor-exit(r3);     // Catch: Throwable -> L101
        return -1;
    }

    @Override // com.yy.mediaframework.decoder.BaseDecoder
    public long drainDecoder(@NonNull byte[] r26, int r27, boolean r28, long r29) {
        byte[] r10 = SYNC_FLAG;
        monitor-enter(r10);
    L138:
        th = move-exception;
        throw th;
    L5:
        if (this.isInited == false) goto L135;
        if (r26 == null) goto L135;
        MediaCodec r2 = this.mDecoder;     // Catch: Throwable -> L138
        if (r2 != null) goto L151;
        YMFLog.info(this, "[Decoder ]", "decoder not init yet.");     // Catch: Throwable -> L138
        monitor-exit(r10);     // Catch: Throwable -> L138
        return -1;
    L151:
        int r15 = r2.dequeueInputBuffer(200000);     // Catch: IllegalStateException -> L26 Throwable -> L138
        if (r15 >= 0) goto L145;
    L25:
        int r3 = -1;
    L30:
        long r4 = 0;
        r3 = this.mDecoder.dequeueOutputBuffer(this.mBufferInfo, 0);     // Catch: Throwable -> L66 IllegalStateException -> L68
        if (r3 >= 0) goto L33;
        if (r3 == (-3)) goto L54;
        if (r3 != (-2)) goto L57;
        MediaFormat r0 = this.mDecoder.getOutputFormat();     // Catch: Throwable -> L138
        this.mDecoderFormat = r0;     // Catch: Throwable -> L138
        this.mDecodeWidth = r0.getInteger("width");     // Catch: Throwable -> L138
        this.mDecodeHeight = this.mDecoderFormat.getInteger("height");     // Catch: Throwable -> L138
        YMFLog.debug(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_FORMAT_CHANGED format:" + this.mDecoder.getOutputFormat() + " width:" + this.mDecodeWidth + " height:" + this.mDecodeHeight);     // Catch: Throwable -> L138
        goto L30
    L57:
        if (r3 != (-1)) goto L128;
        int r1 = this.mNoFrameCnt + 1;     // Catch: Throwable -> L138
        this.mNoFrameCnt = r1;     // Catch: Throwable -> L138
        if ((r1 % 150) != 0) goto L128;
        OnDecoderYUVListener r5 = this.mOnDecoderYUVListener;     // Catch: Throwable -> L138
        if (r5 == null) goto L63;
        r5.OnDecoderError();     // Catch: Throwable -> L138
    L63:
        resetDecoder();     // Catch: Throwable -> L138
        String r6 = "[Decoder ]";
        String r7 = "HardDecRender PushFrame noFrameCnt:" + this.mNoFrameCnt;     // Catch: Throwable -> L138
    L64:
        YMFLog.error(this, r6, r7);     // Catch: Throwable -> L138
    L128:
        if (r15 >= 0) goto L130;
        YMFLog.error(this, "[Decoder ]", "HardDecRender drainDecoder data err input block");     // Catch: Throwable -> L138
    L130:
        monitor-exit(r10);     // Catch: Throwable -> L138
        return r4;
    L54:
        YMFLog.info(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_BUFFERS_CHANGED");     // Catch: Throwable -> L138
        goto L30
    L33:
        r4 = this.mBufferInfo.presentationTimeUs / 1000;     // Catch: Throwable -> L138
        MediaFormat r8 = this.mDecoder.getOutputFormat();     // Catch: IllegalStateException -> L50 Throwable -> L138
        this.mDecoderFormat = r8;     // Catch: IllegalStateException -> L50 Throwable -> L138
        int r9 = r8.getInteger("width");     // Catch: Throwable -> L138
        int r11 = this.mDecoderFormat.getInteger("height");     // Catch: Throwable -> L138
        OnDecoderSizeChangeListener r12 = this.mOnDecoderSizeChangeListener;     // Catch: Throwable -> L138
        if (r12 == null) goto L38;
        r12.onDecoderSizeChanged(r9, r11);     // Catch: Throwable -> L138
    L38:
        OnDecoderYUVListener r13 = this.mOnDecoderYUVListener;     // Catch: Throwable -> L138
        if (r13 != null) goto L41;
    L48:
        this.mDecoder.releaseOutputBuffer(r3, false);     // Catch: Throwable -> L138
    L49:
        this.mNoFrameCnt = 0;     // Catch: Throwable -> L138
        goto L128
    L41:
        if (this.mBufferInfo.size <= 0) goto L48;
        if (r13.onVerifyPts(r4) == false) goto L48;
        if (this.mSupportFlexible.booleanValue() == false) goto L47;
        Image r14 = this.mDecoder.getOutputImage(r3);     // Catch: Throwable -> L138
        Rect r16 = r14.getCropRect();     // Catch: Throwable -> L138
        int r17 = r16.width();     // Catch: Throwable -> L138
        int r18 = r16.height();     // Catch: Throwable -> L138
        int r19 = r14.getFormat();     // Catch: Throwable -> L138
        int r21 = ((r17 * r18) * ImageFormat.getBitsPerPixel(r19)) / 8;     // Catch: Throwable -> L138
        YMFLog.info(this, "[Decoder ]", "color format:" + r19);     // Catch: Throwable -> L138
        this.mOnDecoderYUVListener.OnDecoderYUVListener(r17, r18, null, r14, r21, r4, this.mBufferInfo.flags);     // Catch: Throwable -> L138
        r14.close();     // Catch: Throwable -> L138
        goto L48
    L47:
        ByteBuffer r110 = this.mDecoder.getOutputBuffer(r3);     // Catch: Throwable -> L138
        OnDecoderYUVListener r20 = this.mOnDecoderYUVListener;     // Catch: Throwable -> L138
        MediaCodec.BufferInfo r22 = this.mBufferInfo;     // Catch: Throwable -> L138
        r20.OnDecoderYUVListener(r9, r11, r110, null, r22.size, r4, r22.flags);     // Catch: Throwable -> L138
        goto L48
    L50:
        e = move-exception;
        String r23 = "[Decoder ]";
        String r24 = "getOutputFormat exception:" + e.toString();     // Catch: Throwable -> L138
    L52:
        YMFLog.error(this, r23, r24);     // Catch: Throwable -> L138
        goto L128
    L66:
        th = move-exception;
        if (r3 < 0) goto L119;
        r4 = this.mBufferInfo.presentationTimeUs / 1000;     // Catch: Throwable -> L138
        MediaFormat r25 = this.mDecoder.getOutputFormat();     // Catch: IllegalStateException -> L117 Throwable -> L138
        this.mDecoderFormat = r25;     // Catch: IllegalStateException -> L117 Throwable -> L138
        int r30 = r25.getInteger("width");     // Catch: Throwable -> L138
        int r31 = this.mDecoderFormat.getInteger("height");     // Catch: Throwable -> L138
        OnDecoderSizeChangeListener r32 = this.mOnDecoderSizeChangeListener;     // Catch: Throwable -> L138
        if (r32 == null) goto L106;
        r32.onDecoderSizeChanged(r30, r31);     // Catch: Throwable -> L138
    L106:
        OnDecoderYUVListener r33 = this.mOnDecoderYUVListener;     // Catch: Throwable -> L138
        if (r33 != null) goto L109;
    L116:
        this.mDecoder.releaseOutputBuffer(r3, false);     // Catch: Throwable -> L138
        goto L49
    L109:
        if (this.mBufferInfo.size <= 0) goto L116;
        if (r33.onVerifyPts(r4) == false) goto L116;
        if (this.mSupportFlexible.booleanValue() == false) goto L115;
        Image r34 = this.mDecoder.getOutputImage(r3);     // Catch: Throwable -> L138
        Rect r35 = r34.getCropRect();     // Catch: Throwable -> L138
        int r111 = r35.width();     // Catch: Throwable -> L138
        int r112 = r35.height();     // Catch: Throwable -> L138
        int r36 = r34.getFormat();     // Catch: Throwable -> L138
        int r210 = ((r111 * r112) * ImageFormat.getBitsPerPixel(r36)) / 8;     // Catch: Throwable -> L138
        YMFLog.info(this, "[Decoder ]", "color format:" + r36);     // Catch: Throwable -> L138
        this.mOnDecoderYUVListener.OnDecoderYUVListener(r111, r112, null, r34, r210, r4, this.mBufferInfo.flags);     // Catch: Throwable -> L138
        r34.close();     // Catch: Throwable -> L138
        goto L116
    L115:
        ByteBuffer r113 = this.mDecoder.getOutputBuffer(r3);     // Catch: Throwable -> L138
        OnDecoderYUVListener r37 = this.mOnDecoderYUVListener;     // Catch: Throwable -> L138
        MediaCodec.BufferInfo r38 = this.mBufferInfo;     // Catch: Throwable -> L138
        r37.OnDecoderYUVListener(r30, r31, r113, null, r38.size, r4, r38.flags);     // Catch: Throwable -> L138
        goto L116
    L117:
        e = move-exception;
        r23 = "[Decoder ]";
        r24 = "getOutputFormat exception:" + e.toString();     // Catch: Throwable -> L138
        goto L52
    L119:
        if (r3 == (-3)) goto L133;
        if (r3 == (-2)) goto L132;
        if (r3 != (-1)) goto L128;
        int r39 = this.mNoFrameCnt + 1;     // Catch: Throwable -> L138
        this.mNoFrameCnt = r39;     // Catch: Throwable -> L138
        if ((r39 % 150) != 0) goto L128;
        OnDecoderYUVListener r40 = this.mOnDecoderYUVListener;     // Catch: Throwable -> L138
        if (r40 == null) goto L127;
        r40.OnDecoderError();     // Catch: Throwable -> L138
    L127:
        resetDecoder();     // Catch: Throwable -> L138
        r6 = "[Decoder ]";
        r7 = "HardDecRender PushFrame noFrameCnt:" + this.mNoFrameCnt;     // Catch: Throwable -> L138
        goto L64
    L132:
        MediaFormat r41 = this.mDecoder.getOutputFormat();     // Catch: Throwable -> L138
        this.mDecoderFormat = r41;     // Catch: Throwable -> L138
        this.mDecodeWidth = r41.getInteger("width");     // Catch: Throwable -> L138
        this.mDecodeHeight = this.mDecoderFormat.getInteger("height");     // Catch: Throwable -> L138
        YMFLog.debug(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_FORMAT_CHANGED format:" + this.mDecoder.getOutputFormat() + " width:" + this.mDecodeWidth + " height:" + this.mDecodeHeight);     // Catch: Throwable -> L138
    L134:
        throw th;     // Catch: Throwable -> L138
    L133:
        YMFLog.info(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_BUFFERS_CHANGED");     // Catch: Throwable -> L138
    L68:
        e = move-exception;
        YMFLog.error(this, "[Decoder ]", "dequeueOutputBuffer exception:" + e.toString());     // Catch: Throwable -> L66
        if (r3 < 0) goto L89;
        r4 = this.mBufferInfo.presentationTimeUs / 1000;     // Catch: Throwable -> L138
        MediaFormat r42 = this.mDecoder.getOutputFormat();     // Catch: IllegalStateException -> L87 Throwable -> L138
        this.mDecoderFormat = r42;     // Catch: IllegalStateException -> L87 Throwable -> L138
        int r43 = r42.getInteger("width");     // Catch: Throwable -> L138
        int r44 = this.mDecoderFormat.getInteger("height");     // Catch: Throwable -> L138
        OnDecoderSizeChangeListener r45 = this.mOnDecoderSizeChangeListener;     // Catch: Throwable -> L138
        if (r45 == null) goto L76;
        r45.onDecoderSizeChanged(r43, r44);     // Catch: Throwable -> L138
    L76:
        OnDecoderYUVListener r46 = this.mOnDecoderYUVListener;     // Catch: Throwable -> L138
        if (r46 != null) goto L79;
    L86:
        this.mDecoder.releaseOutputBuffer(r3, false);     // Catch: Throwable -> L138
        goto L49
    L79:
        if (this.mBufferInfo.size <= 0) goto L86;
        if (r46.onVerifyPts(r4) == false) goto L86;
        if (this.mSupportFlexible.booleanValue() == false) goto L85;
        Image r47 = this.mDecoder.getOutputImage(r3);     // Catch: Throwable -> L138
        Rect r48 = r47.getCropRect();     // Catch: Throwable -> L138
        int r114 = r48.width();     // Catch: Throwable -> L138
        int r115 = r48.height();     // Catch: Throwable -> L138
        int r49 = r47.getFormat();     // Catch: Throwable -> L138
        int r211 = ((r114 * r115) * ImageFormat.getBitsPerPixel(r49)) / 8;     // Catch: Throwable -> L138
        YMFLog.info(this, "[Decoder ]", "color format:" + r49);     // Catch: Throwable -> L138
        this.mOnDecoderYUVListener.OnDecoderYUVListener(r114, r115, null, r47, r211, r4, this.mBufferInfo.flags);     // Catch: Throwable -> L138
        r47.close();     // Catch: Throwable -> L138
        goto L86
    L85:
        ByteBuffer r116 = this.mDecoder.getOutputBuffer(r3);     // Catch: Throwable -> L138
        OnDecoderYUVListener r50 = this.mOnDecoderYUVListener;     // Catch: Throwable -> L138
        MediaCodec.BufferInfo r51 = this.mBufferInfo;     // Catch: Throwable -> L138
        r50.OnDecoderYUVListener(r43, r44, r116, null, r51.size, r4, r51.flags);     // Catch: Throwable -> L138
        goto L86
    L87:
        e = move-exception;
        r23 = "[Decoder ]";
        r24 = "getOutputFormat exception:" + e.toString();     // Catch: Throwable -> L138
        goto L52
    L89:
        if (r3 != (-3)) goto L91;
        YMFLog.info(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_BUFFERS_CHANGED");     // Catch: Throwable -> L138
        goto L128
    L91:
        if (r3 != (-2)) goto L93;
        MediaFormat r52 = this.mDecoder.getOutputFormat();     // Catch: Throwable -> L138
        this.mDecoderFormat = r52;     // Catch: Throwable -> L138
        this.mDecodeWidth = r52.getInteger("width");     // Catch: Throwable -> L138
        this.mDecodeHeight = this.mDecoderFormat.getInteger("height");     // Catch: Throwable -> L138
        YMFLog.debug(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_FORMAT_CHANGED format:" + this.mDecoder.getOutputFormat() + " width:" + this.mDecodeWidth + " height:" + this.mDecodeHeight);     // Catch: Throwable -> L138
        goto L128
    L93:
        if (r3 != (-1)) goto L128;
        int r53 = this.mNoFrameCnt + 1;     // Catch: Throwable -> L138
        this.mNoFrameCnt = r53;     // Catch: Throwable -> L138
        if ((r53 % 150) != 0) goto L128;
        OnDecoderYUVListener r54 = this.mOnDecoderYUVListener;     // Catch: Throwable -> L138
        if (r54 == null) goto L99;
        r54.OnDecoderError();     // Catch: Throwable -> L138
    L99:
        resetDecoder();     // Catch: Throwable -> L138
        r6 = "[Decoder ]";
        r7 = "HardDecRender PushFrame noFrameCnt:" + this.mNoFrameCnt;     // Catch: Throwable -> L138
        goto L64
    L145:
        ByteBuffer r55 = this.mDecoder.getInputBuffer(r15);     // Catch: IllegalStateException -> L23 Throwable -> L138
        if (r55 == null) goto L19;
        r55.rewind();     // Catch: IllegalStateException -> L23 Throwable -> L138
        r55.put(r26, 0, r27);     // Catch: IllegalStateException -> L23 Throwable -> L138
    L19:
        if (r28 == false) goto L21;
        this.mDecoder.queueInputBuffer(r15, 0, r27, r29 * 1000, 2);     // Catch: IllegalStateException -> L23 Throwable -> L138
        byte[] r56 = new byte[r27];     // Catch: IllegalStateException -> L23 Throwable -> L138
        this.mHeader = r56;     // Catch: IllegalStateException -> L23 Throwable -> L138
        System.arraycopy(r26, 0, r56, 0, r27);     // Catch: IllegalStateException -> L23 Throwable -> L138
        YMFLog.info(this, "[Decoder ]", "BUFFER_FLAG_CODEC_CONFIG");     // Catch: IllegalStateException -> L23 Throwable -> L138
        goto L25
    L21:
        this.mDecoder.queueInputBuffer(r15, 0, r27, r29 * 1000, 0);     // Catch: IllegalStateException -> L23 Throwable -> L138
    L23:
        e = e;
    L28:
        YMFLog.error(this, "[Decoder ]", "drain decoder exception:" + e.toString());     // Catch: Throwable -> L138
    L26:
        e = e;
        r15 = -1;
    L135:
        YMFLog.info(this, "[Decoder ]", "decoder not inited or invalid data.");     // Catch: Throwable -> L138
        monitor-exit(r10);     // Catch: Throwable -> L138
        return -1;
    }

    @Override // com.yy.mediaframework.decoder.BaseDecoder
    @TargetApi(18)
    public int initDecoder(DecodeVideoConfig r10) {
        YMFLog.info(this, "[Decoder ]", "init decoder.");
        byte[] r0 = SYNC_FLAG;
        monitor-enter(r0);
        this.mDecodeVideoConfig = r10;     // Catch: Throwable -> L70
        this.mDecoderFormat = MediaFormat.createVideoFormat(this.mCodecType, this.mDecodeWidth, this.mDecodeHeight);     // Catch: Throwable -> L70
        byte[] r1 = r10.spspps;     // Catch: Throwable -> L70
        String r2 = this.mDecodeVideoConfig.mCodecType;     // Catch: Throwable -> L70
        if (r2 != null) goto L7;
    L8:
        this.mDecodeVideoConfig.mCodecType = "video/avc";     // Catch: Throwable -> L70
    L9:
        this.mDecoderFormat.setString("mime", r10.mCodecType);     // Catch: Throwable -> L70
        DecodeVideoConfig r3 = this.mDecodeVideoConfig;     // Catch: Throwable -> L70
        byte[] r4 = r3.sps;     // Catch: Throwable -> L70
        if (r4 != null) goto L12;
    L14:
        boolean r5 = true;
        String r6 = this.mCodecName;     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
        if (r6 != null) goto L18;
    L22:
        YMFLog.info(this, "[Decoder ]", "mCodecName:null mCodeType:" + r10.mCodecType);     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
        MediaCodec r11 = MediaCodec.createDecoderByType(r10.mCodecType);     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
    L21:
        this.mDecoder = r11;     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
        if (this.mDecodeVideoConfig.mRenderSurface != null) goto L33;
        int r7 = 21;
        int[] r12 = this.mDecoder.getCodecInfo().getCapabilitiesForType(this.mCodecType).colorFormats;     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
        int r8 = r12.length;     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
        int r9 = 0;
    L27:
        if (r9 >= r8) goto L32;
        if (r12[r9] == 2135033992) goto L30;
        r9 = r9 + 1;     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
        goto L27
    L30:
        this.mSupportFlexible = Boolean.TRUE;     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
        r7 = 2135033992;
    L32:
        this.mDecoderFormat.setInteger("color-format", r7);     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
        YMFLog.info(this, "[Decoder ]", "color-format:" + r7);     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
    L33:
        YMFLog.info(this, "[Decoder ]", "init decoder, name:" + this.mDecoder.getName() + " type:" + this.mDecodeVideoConfig.mCodecType);     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
        this.mDecoder.configure(this.mDecoderFormat, this.mDecodeVideoConfig.mRenderSurface, null, 0);     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
        this.mDecoder.start();     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
        this.mInputBuffers = this.mDecoder.getInputBuffers();     // Catch: Throwable -> L70
        this.mBufferInfo = new MediaCodec.BufferInfo();     // Catch: Throwable -> L70
        this.mNoFrameCnt = 0;     // Catch: Throwable -> L70
        this.isInited = true;     // Catch: Throwable -> L70
    L57:
        monitor-exit(r0);     // Catch: Throwable -> L70
        if (r5 == true) goto L80;
        return -1;
    L80:
        return 0;
    L18:
        if (r6.isEmpty() == true) goto L22;
        r11 = MediaCodec.createByCodecName(this.mCodecName);     // Catch: Throwable -> L36 IllegalArgumentException -> L38 IllegalStateException -> L44 IOException -> L50
    L36:
        th = th;
        boolean r13 = true;
    L64:
        if (r13 == true) goto L68;
        MediaCodec r14 = this.mDecoder;     // Catch: Throwable -> L70
        if (r14 == null) goto L69;
        r14.stop();     // Catch: Throwable -> L70
        this.mDecoder.release();     // Catch: Throwable -> L70
        this.mDecoder = null;     // Catch: Throwable -> L70
    L69:
        throw th;     // Catch: Throwable -> L70
    L68:
        this.mInputBuffers = this.mDecoder.getInputBuffers();     // Catch: Throwable -> L70
        this.mBufferInfo = new MediaCodec.BufferInfo();     // Catch: Throwable -> L70
        this.mNoFrameCnt = 0;     // Catch: Throwable -> L70
        this.isInited = true;     // Catch: Throwable -> L70
    L38:
        e = move-exception;
        YMFLog.info(this, "[Decoder ]", "init decoder IllegalArgumentException:" + e.toString());     // Catch: Throwable -> L36
        MediaCodec r15 = this.mDecoder;     // Catch: Throwable -> L70
        if (r15 == null) goto L56;
        r15.stop();     // Catch: Throwable -> L70
        this.mDecoder.release();     // Catch: Throwable -> L70
    L55:
        this.mDecoder = null;     // Catch: Throwable -> L70
    L56:
        r5 = false;
    L50:
        e = move-exception;
        YMFLog.info(this, "[Decoder ]", "init decoder IOException:" + e.toString());     // Catch: Throwable -> L62
        MediaCodec r16 = this.mDecoder;     // Catch: Throwable -> L70
        if (r16 == null) goto L56;
        r16.stop();     // Catch: Throwable -> L70
        this.mDecoder.release();     // Catch: Throwable -> L70
    L62:
        th = th;
        r13 = false;
    L44:
        e = move-exception;
        YMFLog.info(this, "[Decoder ]", "init decoder IllegalStateException:" + e.toString());     // Catch: Throwable -> L36
        MediaCodec r17 = this.mDecoder;     // Catch: Throwable -> L70
        if (r17 == null) goto L56;
        r17.stop();     // Catch: Throwable -> L70
        this.mDecoder.release();     // Catch: Throwable -> L70
        goto L55
    L12:
        if (r3.pps == null) goto L14;
        this.mDecoderFormat.setByteBuffer("csd-0", ByteBuffer.wrap(r4));     // Catch: Throwable -> L70
        this.mDecoderFormat.setByteBuffer("csd-1", ByteBuffer.wrap(this.mDecodeVideoConfig.pps));     // Catch: Throwable -> L70
        goto L14
    L7:
        if (r2.isEmpty() == false) goto L9;
    L70:
        th = move-exception;
        throw th;
    }

    public boolean isInited() {
        return this.isInited;
    }

    @Override // com.yy.mediaframework.decoder.BaseDecoder
    public void release() {
        YMFLog.info(this, "[Decoder ]", "release decoder.");
        byte[] r0 = SYNC_FLAG;
        monitor-enter(r0);
        MediaCodec r1 = this.mDecoder;     // Catch: Throwable -> L25
        if (r1 != null) goto L29;
        YMFLog.info(this, "[Decoder ]", "decoder has already released.");     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L29:
    L22:
        th = move-exception;
        this.mDecoder.release();     // Catch: Throwable -> L25
        this.mDecoder = null;     // Catch: Throwable -> L25
        this.isInited = false;     // Catch: Throwable -> L25
        this.mSupportFlexible = Boolean.FALSE;     // Catch: Throwable -> L25
        throw th;     // Catch: Throwable -> L25
    L17:
        e = move-exception;
        YMFLog.info(this, "[Decoder ]", "release decoder exception:" + e.getMessage());     // Catch: Throwable -> L22
        this.mDecoder.release();     // Catch: Throwable -> L25
        this.mDecoder = null;     // Catch: Throwable -> L25
        this.isInited = false;     // Catch: Throwable -> L25
        Boolean r2 = Boolean.FALSE;     // Catch: Throwable -> L25
    L15:
        this.mSupportFlexible = r2;     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L11:
        if (this.mDecodeVideoConfig.mRenderSurface == null) goto L13;
        r1.signalEndOfInputStream();     // Catch: IllegalStateException -> L17 Throwable -> L22
    L13:
        this.mDecoder.flush();     // Catch: IllegalStateException -> L17 Throwable -> L22
        this.mDecoder.stop();     // Catch: IllegalStateException -> L17 Throwable -> L22
        this.mDecoder.release();     // Catch: Throwable -> L25
        this.mDecoder = null;     // Catch: Throwable -> L25
        this.isInited = false;     // Catch: Throwable -> L25
        r2 = Boolean.FALSE;     // Catch: Throwable -> L25
        goto L15
    L25:
        th = move-exception;
        throw th;
    }

    public void resetDecoder(DecodeVideoConfig r3) {
        YMFLog.info(this, "[Decoder ]", "resetDecoder, config:" + r3.toString());
        release();
        initDecoder(r3);
    }

    public void setOnDecoderSizeChangeListener(OnDecoderSizeChangeListener r1) {
        this.mOnDecoderSizeChangeListener = r1;
    }

    public void setOnDecoderYUVListener(OnDecoderYUVListener r1) {
        this.mOnDecoderYUVListener = r1;
    }
}
