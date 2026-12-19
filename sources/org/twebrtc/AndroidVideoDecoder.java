package org.twebrtc;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.SystemClock;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public class AndroidVideoDecoder implements VideoDecoder, VideoSink {

    @Nullable
    public VideoDecoder.Callback callback;

    @Nullable
    public MediaCodecWrapper codec;
    public final String codecName;
    public final VideoCodecMimeType codecType;
    public int colorFormat;
    public VideoDecoder.DecoderObserver decoderObserver;
    public ThreadUtils.ThreadChecker decoderThreadChecker;
    public final Object dimensionLock;
    public final BlockingDeque<FrameInfo> frameInfos;
    public boolean hasDecodedFirstFrame;
    public int height;
    public boolean keyFrameRequired;
    public final MediaCodecWrapperFactory mediaCodecWrapperFactory;
    public VideoObserver observer;
    public VideoCodecStatus outputStatus;

    @Nullable
    public Thread outputThread;
    public ThreadUtils.ThreadChecker outputThreadChecker;

    @Nullable
    public DecodedTextureMetadata renderedTextureMetadata;
    public final Object renderedTextureMetadataLock;
    public volatile boolean running;

    @Nullable
    public final EglBase.Context sharedContext;

    @Nullable
    public volatile Exception shutdownException;
    public int sliceHeight;
    public int stride;

    @Nullable
    public Surface surface;

    @Nullable
    public SurfaceTextureHelper surfaceTextureHelper;
    public int width;

    public static class DecodedTextureMetadata {
        public final Integer decodeTimeMs;
        public final long presentationTimestampUs;

        public DecodedTextureMetadata(long r1, Integer r3) {
            this.presentationTimestampUs = r1;
            this.decodeTimeMs = r3;
        }
    }

    public static class FrameInfo {
        public final long decodeStartTimeMs;
        public final int rotation;

        public FrameInfo(long r1, int r3) {
            this.decodeStartTimeMs = r1;
            this.rotation = r3;
        }
    }

    public AndroidVideoDecoder(MediaCodecWrapperFactory r3, String r4, VideoCodecMimeType r5, int r6, @Nullable EglBase.Context r7) {
        this.dimensionLock = new Object();
        this.outputStatus = VideoCodecStatus.OK;
        this.renderedTextureMetadataLock = new Object();
        if (r7 == null) goto L5;
    L9:
        Logging.d("AndroidVideoDecoder", "ctor name: " + r4 + " type: " + r5 + " color format: " + r6 + " context: " + r7);
        this.mediaCodecWrapperFactory = r3;
        this.codecName = r4;
        this.codecType = r5;
        this.colorFormat = r6;
        this.sharedContext = r7;
        this.frameInfos = new LinkedBlockingDeque();
        return;
    L5:
        if (isSupportedColorFormat(r6) == true) goto L9;
        throw new IllegalArgumentException("Unsupported color format: " + r6);
    }

    public static /* synthetic */ ThreadUtils.ThreadChecker access$002(AndroidVideoDecoder r0, ThreadUtils.ThreadChecker r1) {
        r0.outputThreadChecker = r1;
        return r1;
    }

    public static /* synthetic */ boolean access$100(AndroidVideoDecoder r0) {
        return r0.running;
    }

    public static /* synthetic */ void access$200(AndroidVideoDecoder r0) {
        r0.releaseCodecOnOutputThread();
    }

    private VideoFrame.Buffer copyI420Buffer(ByteBuffer r19, int r20, int r21, int r22, int r23) {
        if ((r20 % 2) != 0) goto L16;
        int r9 = (r22 + 1) / 2;
        int r10 = r21 % 2;
        if (r10 != 0) goto L7;
        int r1 = (r23 + 1) / 2;
    L8:
        int r11 = r1;
        int r12 = r20 / 2;
        int r13 = (r20 * r21) + 0;
        int r4 = r12 * r11;
        int r14 = ((r12 * r21) / 2) + r13;
        int r15 = r14 + r4;
        VideoFrame.I420Buffer r16 = allocateI420Buffer(r22, r23);
        r19.limit((r20 * r23) + 0);
        r19.position(0);
        copyPlane(r19.slice(), r20, r16.getDataY(), r16.getStrideY(), r22, r23);
        r19.limit(r13 + r4);
        r19.position(r13);
        copyPlane(r19.slice(), r12, r16.getDataU(), r16.getStrideU(), r9, r11);
        if (r10 != 1) goto L11;
        r19.position(((r11 - 1) * r12) + r13);
        ByteBuffer r2 = r16.getDataU();
        r2.position(r16.getStrideU() * r11);
        r2.put(r19);
    L11:
        r19.limit(r15);
        r19.position(r14);
        copyPlane(r19.slice(), r12, r16.getDataV(), r16.getStrideV(), r9, r11);
        if (r10 != 1) goto L14;
        r19.position(((r11 - 1) * r12) + r14);
        ByteBuffer r3 = r16.getDataV();
        r3.position(r16.getStrideV() * r11);
        r3.put(r19);
    L14:
        return r16;
    L7:
        r1 = r23 / 2;
        goto L8
    L16:
        throw new AssertionError("Stride is not divisible by two: " + r20);
    }

    private VideoFrame.Buffer copyNV12ToI420Buffer(ByteBuffer r9, int r10, int r11, int r12, int r13) {
        return new NV12Buffer(r12, r13, r10, r11, r9, null).toI420();
    }

    private Thread createOutputThread() {
        final String r1 = "AndroidVideoDecoder.outputThread";
        return new AnonymousClass1(this, r1);
    }

    private void deliverByteFrame(int r8, MediaCodec.BufferInfo r9, int r10, Integer r11) {
        Object r0 = this.dimensionLock;
        monitor-enter(r0);
        int r5 = this.width;     // Catch: Throwable -> L22
        int r6 = this.height;     // Catch: Throwable -> L22
        int r1 = this.stride;     // Catch: Throwable -> L22
        int r4 = this.sliceHeight;     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        int r2 = r9.size;
        if (r2 >= (((r5 * r6) * 3) / 2)) goto L11;
        StringBuilder r12 = com.android.tools.r8.a.a("Insufficient output buffer size: ");
        r12.append(r9.size);
        Logging.e("AndroidVideoDecoder", r12.toString());
        return;
    L11:
        if (r2 >= (((r1 * r6) * 3) / 2)) goto L15;
        if (r4 != r6) goto L15;
        if (r1 <= r5) goto L15;
        int r3 = (r2 * 2) / (r6 * 3);
    L16:
        ByteBuffer r7 = this.codec.getOutputBuffer(r8);
        r7.position(r9.offset);
        r7.limit(r9.offset + r9.size);
        ByteBuffer r13 = r7.slice();
        if (this.colorFormat != 19) goto L19;
        VideoFrame.Buffer r14 = copyI420Buffer(r13, r3, r4, r5, r6);
    L20:
        this.codec.releaseOutputBuffer(r8, false);
        VideoFrame r15 = new VideoFrame(r14, r10, r9.presentationTimeUs * 1000);
        this.callback.onDecodedFrame(r15, r11, null);
        r15.release();
        return;
    L19:
        r14 = copyNV12ToI420Buffer(r13, r3, r4, r5, r6);
    L15:
        r3 = r1;
    L22:
        th = move-exception;
        throw th;
    }

    private void deliverTextureFrame(int r8, MediaCodec.BufferInfo r9, int r10, Integer r11) {
        Object r0 = this.dimensionLock;
        monitor-enter(r0);
        int r1 = this.width;     // Catch: Throwable -> L26
        int r2 = this.height;     // Catch: Throwable -> L26
        monitor-exit(r0);     // Catch: Throwable -> L26
        Object r3 = this.renderedTextureMetadataLock;
        monitor-enter(r3);
    L23:
        th = move-exception;
        throw th;
    L9:
        if (this.renderedTextureMetadata != null) goto L29;
    L20:
        this.surfaceTextureHelper.setTextureSize(r1, r2);     // Catch: Throwable -> L23
        this.surfaceTextureHelper.setFrameRotation(r10);     // Catch: Throwable -> L23
        this.renderedTextureMetadata = new DecodedTextureMetadata(r9.presentationTimeUs, r11);     // Catch: Throwable -> L23
        this.codec.releaseOutputBuffer(r8, true);     // Catch: Throwable -> L23
        monitor-exit(r3);     // Catch: Throwable -> L23
        return;
    L29:
        this.renderedTextureMetadataLock.wait(8);     // Catch: Exception -> L17 Throwable -> L23
    L13:
        if (this.renderedTextureMetadata == null) goto L20;
        Logging.v("AndroidVideoDecoder", "renderedTextureMetadataLock wait fail");     // Catch: Throwable -> L23
        this.codec.releaseOutputBuffer(r8, false);     // Catch: Throwable -> L23
        monitor-exit(r3);     // Catch: Throwable -> L23
        return;
    L17:
        this.codec.releaseOutputBuffer(r8, false);     // Catch: Throwable -> L23
        return;
    L26:
        th = move-exception;
        throw th;
    }

    private VideoCodecStatus initDecodeInternal(int r6, int r7) {
        this.decoderThreadChecker.checkIsOnValidThread();
        Logging.d("AndroidVideoDecoder", "initDecodeInternal name: " + this.codecName + " type: " + this.codecType + " width: " + r6 + " height: " + r7);
        if (this.outputThread == null) goto L6;
        Logging.e("AndroidVideoDecoder", "initDecodeInternal called while the codec is already running");
        return VideoCodecStatus.FALLBACK_SOFTWARE;
    L6:
        this.width = r6;
        this.height = r7;
        this.stride = r6;
        this.sliceHeight = r7;
        this.hasDecodedFirstFrame = false;
        this.keyFrameRequired = true;
        this.codec = this.mediaCodecWrapperFactory.createByCodecName(this.codecName);     // Catch: Exception -> L18
        MediaFormat r8 = MediaFormat.createVideoFormat(this.codecType.mimeType(), r6, r7);     // Catch: Exception -> L15
        if (this.sharedContext == null) goto L11;
    L12:
        this.codec.configure(r8, this.surface, null, vendorDependentConfig(r8, 0));     // Catch: Exception -> L15
        this.codec.start();     // Catch: Exception -> L15
        this.running = true;
        Thread r9 = createOutputThread();
        this.outputThread = r9;
        com.yy.base.taskexecutor.hook.f.h(r9, "\u200borg.twebrtc.AndroidVideoDecoder").start();
        Logging.d("AndroidVideoDecoder", "initDecodeInternal done");
        return VideoCodecStatus.OK;
    L11:
        r8.setInteger("color-format", this.colorFormat);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        Logging.e("AndroidVideoDecoder", "initDecode failed", e);
        release();
        return VideoCodecStatus.FALLBACK_SOFTWARE;
    L18:
        StringBuilder r10 = com.android.tools.r8.a.a("Cannot create media decoder ");
        r10.append(this.codecName);
        Logging.e("AndroidVideoDecoder", r10.toString());
        return VideoCodecStatus.FALLBACK_SOFTWARE;
    }

    private boolean isSupportedColorFormat(int r6) {
        int[] r0 = MediaCodecUtils.DECODER_COLOR_FORMATS;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0[r3] == r6) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private void reformat(MediaFormat r6) {
        this.outputThreadChecker.checkIsOnValidThread();
        Logging.d("AndroidVideoDecoder", "Decoder format changed: " + r6.toString());
        if (r6.containsKey("crop-left") == true) goto L5;
    L11:
        int r0 = r6.getInteger("width");
        int r1 = r6.getInteger("height");
    L12:
        Object r2 = this.dimensionLock;
        monitor-enter(r2);
    L48:
        th = move-exception;
        throw th;
    L15:
        if (this.hasDecodedFirstFrame == true) goto L17;
    L23:
        this.width = r0;     // Catch: Throwable -> L48
        this.height = r1;     // Catch: Throwable -> L48
        monitor-exit(r2);     // Catch: Throwable -> L48
        if (this.surfaceTextureHelper == null) goto L28;
    L33:
        Object r3 = this.dimensionLock;
        monitor-enter(r3);
    L45:
        th = move-exception;
        throw th;
    L36:
        if (r6.containsKey("stride") == false) goto L39;
        this.stride = r6.getInteger("stride");     // Catch: Throwable -> L45
    L39:
        if (r6.containsKey("slice-height") == false) goto L42;
        this.sliceHeight = r6.getInteger("slice-height");     // Catch: Throwable -> L45
    L42:
        Logging.d("AndroidVideoDecoder", "Frame stride and slice height: " + this.stride + " x " + this.sliceHeight);     // Catch: Throwable -> L45
        this.stride = Math.max(this.width, this.stride);     // Catch: Throwable -> L45
        this.sliceHeight = Math.max(this.height, this.sliceHeight);     // Catch: Throwable -> L45
        monitor-exit(r3);     // Catch: Throwable -> L45
        return;
    L28:
        if (r6.containsKey("color-format") == false) goto L33;
        this.colorFormat = r6.getInteger("color-format");
        StringBuilder r4 = com.android.tools.r8.a.a("Color: 0x");
        r4.append(Integer.toHexString(this.colorFormat));
        Logging.d("AndroidVideoDecoder", r4.toString());
        if (isSupportedColorFormat(this.colorFormat) == true) goto L33;
        StringBuilder r5 = com.android.tools.r8.a.a("Unsupported color format: ");
        r5.append(this.colorFormat);
        stopOnOutputThread(new IllegalStateException(r5.toString()));
        return;
    L17:
        if (this.width == r0) goto L19;
    L20:
        stopOnOutputThread(new RuntimeException("Unexpected size change. Configured " + this.width + "*" + this.height + ". New " + r0 + "*" + r1));     // Catch: Throwable -> L48
        monitor-exit(r2);     // Catch: Throwable -> L48
        return;
    L19:
        if (this.height == r1) goto L23;
    L5:
        if (r6.containsKey("crop-right") == false) goto L11;
        if (r6.containsKey("crop-bottom") == false) goto L11;
        if (r6.containsKey("crop-top") == false) goto L11;
        r0 = (r6.getInteger("crop-right") + 1) - r6.getInteger("crop-left");
        r1 = (r6.getInteger("crop-bottom") + 1) - r6.getInteger("crop-top");
        goto L12
    }

    private VideoCodecStatus reinitDecode(int r3, int r4) {
        this.decoderThreadChecker.checkIsOnValidThread();
        VideoCodecStatus r0 = releaseInternal();
        if (r0 == VideoCodecStatus.OK) goto L6;
        return r0;
    L6:
        return initDecodeInternal(r3, r4);
    }

    private void releaseCodecOnOutputThread() {
        this.outputThreadChecker.checkIsOnValidThread();
        Logging.d("AndroidVideoDecoder", "Releasing MediaCodec on output thread");
        this.codec.stop();     // Catch: Exception -> L5
    L13:
        this.codec.release();     // Catch: Exception -> L9
    L11:
        Logging.d("AndroidVideoDecoder", "Release on output thread done");
        return;
    L9:
        e = move-exception;
        Logging.e("AndroidVideoDecoder", "Media decoder release failed", e);
        this.shutdownException = e;
    L5:
        e = move-exception;
        Logging.e("AndroidVideoDecoder", "Media decoder stop failed", e);
        goto L13
    }

    private VideoCodecStatus releaseInternal() {
        if (this.running == true) goto L24;
        Logging.d("AndroidVideoDecoder", "release: Decoder is not running.");
        return VideoCodecStatus.OK;
    L24:
        this.running = false;     // Catch: Throwable -> L21
        if (ThreadUtils.joinUninterruptibly(this.outputThread, 5000) == true) goto L14;
        Logging.e("AndroidVideoDecoder", "Media decoder release timeout", new RuntimeException());     // Catch: Throwable -> L21
        VideoCodecStatus r0 = VideoCodecStatus.TIMEOUT;     // Catch: Throwable -> L21
        this.codec = null;
        this.outputThread = null;
        return r0;
    L14:
        if (this.shutdownException != null) goto L16;
        this.codec = null;
        this.outputThread = null;
        return VideoCodecStatus.OK;
    L16:
        Logging.e("AndroidVideoDecoder", "Media decoder release error", new RuntimeException(this.shutdownException));     // Catch: Throwable -> L21
        this.shutdownException = null;     // Catch: Throwable -> L21
        VideoCodecStatus r1 = VideoCodecStatus.ERROR;     // Catch: Throwable -> L21
        this.codec = null;
        this.outputThread = null;
        return r1;
    L21:
        th = move-exception;
        this.codec = null;
        this.outputThread = null;
        throw th;
    }

    private void stopOnOutputThread(Exception r2) {
        this.outputThreadChecker.checkIsOnValidThread();
        this.running = false;
        this.shutdownException = r2;
    }

    private int vendorDependentConfig(MediaFormat r6, int r7) {
        boolean r0 = !H264Utils.isBFrameEnabled();
        if (this.codecName.startsWith("OMX.hisi") == false) goto L5;
    L15:
        Logging.d("AndroidVideoDecoder", this.codecName + " set flags: " + r7);
        r7 = r7 | 2;
        if (r0 == true) goto L18;
    L20:
        return r7;
    L18:
        if (Build.VERSION.SDK_INT < 29) goto L20;
        r6.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-req", 1);
        r6.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-rdy", -1);
        goto L20
    L5:
        if (this.codecName.startsWith("OMX.hs") == true) goto L15;
        if (this.codecName.startsWith("OMX.qcom") == false) goto L10;
    L13:
        if (r0 == false) goto L20;
        StringBuilder r1 = com.android.tools.r8.a.a("enable low latency for ");
        r1.append(this.codecName);
        Logging.d("AndroidVideoDecoder", r1.toString());
        r6.setInteger("vendor.qti-ext-dec-picture-order.enable", 1);
        r6.setInteger("vendor.qti-ext-dec-low-latency.enable", 1);
        goto L20
    L10:
        if (this.codecName.startsWith("c2.qti") == true) goto L13;
        if (this.codecName.startsWith("OMX.qti") == false) goto L20;
        goto L13
    }

    public VideoFrame.I420Buffer allocateI420Buffer(int r1, int r2) {
        return JavaI420Buffer.allocate(r1, r2);
    }

    public void copyPlane(ByteBuffer r1, int r2, ByteBuffer r3, int r4, int r5, int r6) {
        YuvHelper.copyPlane(r1, r2, r3, r4, r5, r6);
    }

    @Override // org.twebrtc.VideoDecoder
    public /* synthetic */ long createNativeVideoDecoder() {
        return v.a(this);
    }

    public SurfaceTextureHelper createSurfaceTextureHelper() {
        return SurfaceTextureHelper.create("decoder-texture-thread", this.sharedContext);
    }

    @Override // org.twebrtc.VideoDecoder
    public VideoCodecStatus decode(EncodedImage r9, VideoDecoder.DecodeInfo r10) {
        this.decoderThreadChecker.checkIsOnValidThread();
        boolean r0 = false;
        if (this.codec != null) goto L5;
    L60:
        StringBuilder r11 = com.android.tools.r8.a.a("decode uninitalized, codec: ");
        if (this.codec == null) goto L63;
        r0 = true;
    L63:
        r11.append(r0);
        r11.append(", callback: ");
        r11.append(this.callback);
        Logging.d("AndroidVideoDecoder", r11.toString());
        return VideoCodecStatus.UNINITIALIZED;
    L5:
        if (this.callback == null) goto L60;
        ByteBuffer r12 = r9.buffer;
        if (r12 != null) goto L11;
        Logging.e("AndroidVideoDecoder", "decode() - no input data");
        return VideoCodecStatus.ERR_PARAMETER;
    L11:
        int r4 = r12.remaining();
        if (r4 != 0) goto L15;
        Logging.e("AndroidVideoDecoder", "decode() - input buffer empty");
        return VideoCodecStatus.ERR_PARAMETER;
    L15:
        Object r13 = this.dimensionLock;
        monitor-enter(r13);
        int r1 = this.width;     // Catch: Throwable -> L57
        int r2 = this.height;     // Catch: Throwable -> L57
        monitor-exit(r13);     // Catch: Throwable -> L57
        int r14 = r9.encodedWidth;
        int r3 = r9.encodedHeight;
        if ((r14 * r3) <= 0) goto L27;
        if (r14 != r1) goto L23;
        if (r3 == r2) goto L27;
    L23:
        VideoCodecStatus r15 = reinitDecode(r14, r3);
        if (r15 == VideoCodecStatus.OK) goto L27;
        return r15;
    L27:
        if (this.keyFrameRequired == true) goto L29;
    L67:
        int r5 = this.codec.dequeueInputBuffer(500000);     // Catch: IllegalStateException -> L54
        if (r5 >= 0) goto L71;
        Logging.e("AndroidVideoDecoder", "decode() - no HW buffers available; decoder falling behind");
        return VideoCodecStatus.ERROR;
    L71:
        ByteBuffer r16 = this.codec.getInputBuffer(r5);     // Catch: IllegalStateException -> L51
        if (r16.capacity() >= r4) goto L41;
        Logging.e("AndroidVideoDecoder", "decode() - HW buffer too small");
        return VideoCodecStatus.ERROR;
    L41:
        r16.put(r9.buffer);
        this.frameInfos.offer(new FrameInfo(SystemClock.elapsedRealtime(), r9.rotation));
        this.codec.queueInputBuffer(r5, 0, r4, TimeUnit.NANOSECONDS.toMicros(r9.captureTimeNs), 0);     // Catch: IllegalStateException -> L48
        if (this.keyFrameRequired == false) goto L47;
        this.keyFrameRequired = false;
    L47:
        return this.outputStatus;
    L48:
        e = move-exception;
        Logging.e("AndroidVideoDecoder", "queueInputBuffer failed", e);
        this.frameInfos.pollLast();
        return VideoCodecStatus.ERROR;
    L51:
        e = move-exception;
        Logging.e("AndroidVideoDecoder", "getInputBuffer with index=" + r5 + " failed", e);
        return VideoCodecStatus.ERROR;
    L54:
        e = move-exception;
        Logging.e("AndroidVideoDecoder", "dequeueInputBuffer failed", e);
        return VideoCodecStatus.ERROR;
    L29:
        if (r9.frameType == EncodedImage.FrameType.VideoFrameKey) goto L67;
        Logging.e("AndroidVideoDecoder", "decode() - key frame required first");
        return VideoCodecStatus.NO_OUTPUT;
    L57:
        th = move-exception;
        throw th;
    }

    public void deliverDecodedFrame() {
        this.outputThreadChecker.checkIsOnValidThread();
        MediaCodec.BufferInfo r1 = new MediaCodec.BufferInfo();     // Catch: IllegalStateException -> L18
        int r2 = this.codec.dequeueOutputBuffer(r1, 100000);     // Catch: IllegalStateException -> L18
        if (r2 != (-2)) goto L7;
        reformat(this.codec.getOutputFormat());     // Catch: IllegalStateException -> L18
        return;
    L7:
        if (r2 >= 0) goto L10;
        Logging.v("AndroidVideoDecoder", "dequeueOutputBuffer returned " + r2);     // Catch: IllegalStateException -> L18
        return;
    L10:
        FrameInfo r3 = this.frameInfos.poll();     // Catch: IllegalStateException -> L18
        Integer r4 = null;
        int r5 = 0;
        if (r3 == null) goto L13;
        r4 = Integer.valueOf((int) (SystemClock.elapsedRealtime() - r3.decodeStartTimeMs));     // Catch: IllegalStateException -> L18
        r5 = r3.rotation;     // Catch: IllegalStateException -> L18
    L13:
        this.hasDecodedFirstFrame = true;     // Catch: IllegalStateException -> L18
        if (this.surfaceTextureHelper == null) goto L16;
        deliverTextureFrame(r2, r1, r5, r4);     // Catch: IllegalStateException -> L18
        return;
    L16:
        deliverByteFrame(r2, r1, r5, r4);     // Catch: IllegalStateException -> L18
        return;
    L18:
        e = move-exception;
        Logging.e("AndroidVideoDecoder", "deliverDecodedFrame failed", e);
        if (this.keyFrameRequired == true) goto L25;
        this.outputStatus = VideoCodecStatus.ERROR;
        return;
    }

    @Override // org.twebrtc.VideoDecoder
    public String getImplementationName() {
        return this.codecName;
    }

    @Override // org.twebrtc.VideoDecoder
    public VideoCodecStatus initDecode(VideoDecoder.Settings r2, VideoDecoder.Callback r3) {
        this.decoderThreadChecker = new ThreadUtils.ThreadChecker();
        this.callback = r3;
        if (this.sharedContext == null) goto L5;
        this.surfaceTextureHelper = createSurfaceTextureHelper();
        this.surface = new Surface(this.surfaceTextureHelper.getSurfaceTexture());
        this.surfaceTextureHelper.startListening(this);
    L5:
        VideoCodecStatus r4 = initDecodeInternal(r2.width, r2.height);
        VideoDecoder.DecoderObserver r5 = this.decoderObserver;
        if (r5 == null) goto L8;
        r5.onInitResult(true, r4);
    L8:
        return r4;
    }

    @Override // org.twebrtc.VideoDecoder
    public void onDecodeError(VideoCodecStatus r3) {
        VideoDecoder.DecoderObserver r0 = this.decoderObserver;
        if (r0 == null) goto L6;
        r0.onDecodeError(true, r3);
        return;
    }

    @Override // org.twebrtc.VideoSink
    public void onFrame(VideoFrame r7) {
        Object r0 = this.renderedTextureMetadataLock;
        monitor-enter(r0);
        DecodedTextureMetadata r1 = this.renderedTextureMetadata;     // Catch: Throwable -> L12
        if (r1 == null) goto L11;
        long r2 = r1.presentationTimestampUs * 1000;     // Catch: Throwable -> L12
        Integer r3 = r1.decodeTimeMs;     // Catch: Throwable -> L12
        this.renderedTextureMetadata = null;     // Catch: Throwable -> L12
        this.renderedTextureMetadataLock.notify();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        VideoFrame r4 = new VideoFrame(r7.getBuffer(), r7.getRotation(), r2);
        this.callback.onDecodedFrame(r4, r3, null);
        return;
    L11:
        throw new IllegalStateException("Rendered texture metadata was null in onTextureFrameAvailable.");     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // org.twebrtc.VideoDecoder
    public VideoCodecStatus release() {
        Logging.d("AndroidVideoDecoder", "release");
        VideoCodecStatus r0 = releaseInternal();
        if (this.surface == null) goto L5;
        releaseSurface();
        this.surface = null;
        this.surfaceTextureHelper.stopListening();
        this.surfaceTextureHelper.dispose();
        this.surfaceTextureHelper = null;
    L5:
        Object r1 = this.renderedTextureMetadataLock;
        monitor-enter(r1);
        this.renderedTextureMetadata = null;     // Catch: Throwable -> L11
        this.renderedTextureMetadataLock.notify();     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        this.callback = null;
        this.frameInfos.clear();
        return r0;
    L11:
        th = move-exception;
        throw th;
    }

    public void releaseSurface() {
        this.surface.release();
    }

    @Override // org.twebrtc.VideoDecoder
    public void setDecoderObserver(VideoDecoder.DecoderObserver r1) {
        this.decoderObserver = r1;
    }

    public void setObserver(VideoObserver r1) {
        this.observer = r1;
    }
}
