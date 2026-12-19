package org.twebrtc;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public class HardwareVideoEncoder implements VideoEncoder {
    public int adjustedBitrate;
    public boolean automaticResizeOn;
    public final BitrateAdjuster bitrateAdjuster;
    public VideoEncoder.Callback callback;

    @Nullable
    public MediaCodecWrapper codec;
    public final String codecName;
    public final VideoCodecMimeType codecType;

    @Nullable
    public ByteBuffer configBuffer;
    public final ThreadUtils.ThreadChecker encodeThreadChecker;
    public VideoEncoder.EncoderObserver encoderObserver;
    public final long forcedKeyFrameNs;
    public int height;
    public final int keyFrameIntervalSec;
    public long lastKeyFrameNs;
    public final MediaCodecWrapperFactory mediaCodecWrapperFactory;
    public long nextPresentationTimestampUs;
    public final BusyCount outputBuffersBusyCount;
    public final BlockingDeque<EncodedImage.Builder> outputBuilders;

    @Nullable
    public Thread outputThread;
    public final ThreadUtils.ThreadChecker outputThreadChecker;
    public final Map<String, String> params;
    public volatile boolean running;
    public final EglBase14.Context sharedContext;

    @Nullable
    public volatile Exception shutdownException;
    public int sliceHeight;
    public int stride;
    public final Integer surfaceColorFormat;
    public final GlRectDrawer textureDrawer;

    @Nullable
    public EglBase14 textureEglBase;

    @Nullable
    public Surface textureInputSurface;
    public boolean useSurfaceMode;
    public final VideoFrameDrawer videoFrameDrawer;
    public int width;
    public final Integer yuvColorFormat;
    public final YuvFormat yuvFormat;

    public static class BusyCount {
        public int count;
        public final Object countLock;

        public BusyCount() {
            this.countLock = new Object();
        }

        public /* synthetic */ BusyCount(AnonymousClass1 r1) {
            this();
        }

        public void decrement() {
            Object r0 = this.countLock;
            monitor-enter(r0);
            int r1 = this.count - 1;     // Catch: Throwable -> L9
            this.count = r1;     // Catch: Throwable -> L9
            if (r1 != 0) goto L7;
            this.countLock.notifyAll();     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        public void increment() {
            Object r0 = this.countLock;
            monitor-enter(r0);
            this.count++;     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public void waitForZero() {
            Object r0 = this.countLock;
            monitor-enter(r0);
            boolean r1 = false;
        L18:
        L15:
            th = move-exception;
            throw th;
        L6:
            if (this.count <= 0) goto L11;
            this.countLock.wait();     // Catch: InterruptedException -> L9 Throwable -> L15
        L9:
            e = move-exception;
            Logging.e("HardwareVideoEncoder", "Interrupted while waiting on busy count", e);     // Catch: Throwable -> L15
            r1 = true;
            goto L18
        L11:
            monitor-exit(r0);     // Catch: Throwable -> L15
            if (r1 == false) goto L26;
            Thread.currentThread().interrupt();
            return;
        }
    }

    public static abstract enum YuvFormat extends Enum<YuvFormat> {
        public static final /* synthetic */ YuvFormat[] $VALUES = null;
        public static final YuvFormat I420 = null;
        public static final YuvFormat NV12 = null;

        static {
            final String r1 = "I420";
            final int r2 = 0;
            YuvFormat r0 = new AnonymousClass1(r1, r2);
            I420 = r0;
            final String r3 = "NV12";
            final int r4 = 1;
            YuvFormat r5 = new AnonymousClass2(r3, r4);
            NV12 = r5;
            $VALUES = new YuvFormat[]{r0, r5};
        }

        public YuvFormat(String r1, int r2) {
            super(r1, r2);
        }

        public /* synthetic */ YuvFormat(String r1, int r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        public static YuvFormat valueOf(int r3) {
            if (r3 == 19) goto L16;
            if (r3 == 21) goto L14;
            if (r3 == 2141391872) goto L14;
            if (r3 == 2141391876) goto L14;
            throw new IllegalArgumentException("Unsupported colorFormat: " + r3);
        L14:
            return NV12;
        L16:
            return I420;
        }

        public static YuvFormat valueOf(String r1) {
            return (YuvFormat) Enum.valueOf(YuvFormat.class, r1);
        }

        public static YuvFormat[] values() {
            return (YuvFormat[]) $VALUES.clone();
        }

        public abstract void fillBuffer(ByteBuffer r1, VideoFrame.Buffer r2, int r3, int r4);
    }

    public HardwareVideoEncoder(MediaCodecWrapperFactory r4, String r5, VideoCodecMimeType r6, Integer r7, Integer r8, Map<String, String> r9, int r10, int r11, BitrateAdjuster r12, EglBase14.Context r13) {
        this.textureDrawer = new GlRectDrawer();
        this.videoFrameDrawer = new VideoFrameDrawer();
        this.outputBuilders = new LinkedBlockingDeque();
        ThreadUtils.ThreadChecker r0 = new ThreadUtils.ThreadChecker();
        this.encodeThreadChecker = r0;
        this.outputThreadChecker = new ThreadUtils.ThreadChecker();
        this.outputBuffersBusyCount = new BusyCount(null);
        this.mediaCodecWrapperFactory = r4;
        this.codecName = r5;
        this.codecType = r6;
        this.surfaceColorFormat = r7;
        this.yuvColorFormat = r8;
        this.yuvFormat = YuvFormat.valueOf(r8.intValue());
        this.params = r9;
        this.keyFrameIntervalSec = r10;
        this.forcedKeyFrameNs = TimeUnit.MILLISECONDS.toNanos(r11);
        this.bitrateAdjuster = r12;
        this.sharedContext = r13;
        r0.detachThread();
        Logging.d("HardwareVideoEncoder", "codec " + r5 + ", type " + r6 + ", gop " + r10);
    }

    public static /* synthetic */ boolean access$100(HardwareVideoEncoder r0) {
        return r0.running;
    }

    public static /* synthetic */ void access$200(HardwareVideoEncoder r0) {
        r0.releaseCodecOnOutputThread();
    }

    public static /* synthetic */ MediaCodecWrapper access$300(HardwareVideoEncoder r0) {
        return r0.codec;
    }

    public static /* synthetic */ BusyCount access$400(HardwareVideoEncoder r0) {
        return r0.outputBuffersBusyCount;
    }

    private boolean canUseSurface() {
        if (this.sharedContext != null) goto L5;
    L7:
        return false;
    L5:
        if (this.surfaceColorFormat == null) goto L7;
        return true;
    }

    private Thread createOutputThread() {
        return new AnonymousClass1(this);
    }

    private VideoCodecStatus encodeByteBuffer(VideoFrame r11, long r12, VideoFrame.Buffer r14, int r15) {
        this.encodeThreadChecker.checkIsOnValidThread();
        int r4 = this.codec.dequeueInputBuffer(0);     // Catch: IllegalStateException -> L19
        if (r4 != (-1)) goto L26;
        Logging.d("HardwareVideoEncoder", "Dropped frame, no input buffers available");
        return VideoCodecStatus.NO_OUTPUT;
    L26:
        fillInputBuffer(this.codec.getInputBuffer(r4), r14);
        this.codec.queueInputBuffer(r4, 0, r15, r12, 0);     // Catch: IllegalStateException -> L13
        return VideoCodecStatus.OK;
    L13:
        e = move-exception;
        Logging.e("HardwareVideoEncoder", "queueInputBuffer failed", e);
        return VideoCodecStatus.ERROR;
    L16:
        e = move-exception;
        Logging.e("HardwareVideoEncoder", "getInputBuffer with index=" + r4 + " failed", e);
        return VideoCodecStatus.ERROR;
    L19:
        e = move-exception;
        Logging.e("HardwareVideoEncoder", "dequeueInputBuffer failed", e);
        return VideoCodecStatus.ERROR;
    }

    private VideoCodecStatus encodeTextureBuffer(VideoFrame r6, long r7) {
        this.encodeThreadChecker.checkIsOnValidThread();
        GLES20.glClear(16384);     // Catch: RuntimeException -> L6
        VideoFrame r0 = new VideoFrame(r6.getBuffer(), 0, r6.getTimestampNs());     // Catch: RuntimeException -> L6
        this.videoFrameDrawer.drawFrame(r0, this.textureDrawer, null);     // Catch: RuntimeException -> L6
        this.textureEglBase.swapBuffers(TimeUnit.MICROSECONDS.toNanos(r7));     // Catch: RuntimeException -> L6
        return VideoCodecStatus.OK;
    L6:
        e = move-exception;
        Logging.e("HardwareVideoEncoder", "encodeTexture failed", e);
        return VideoCodecStatus.ERROR;
    }

    public static int getSliceHeight(MediaFormat r2, int r3) {
        if (Build.VERSION.SDK_INT < 23) goto L9;
        if (r2 == null) goto L9;
        if (r2.containsKey("slice-height") == false) goto L9;
        return r2.getInteger("slice-height");
    L9:
        return r3;
    }

    public static int getStride(MediaFormat r2, int r3) {
        if (Build.VERSION.SDK_INT < 23) goto L9;
        if (r2 == null) goto L9;
        if (r2.containsKey("stride") == false) goto L9;
        return r2.getInteger("stride");
    L9:
        return r3;
    }

    private VideoCodecStatus initEncodeInternal() {
        this.encodeThreadChecker.checkIsOnValidThread();
        this.nextPresentationTimestampUs = 0;
        this.lastKeyFrameNs = -1;
        this.codec = this.mediaCodecWrapperFactory.createByCodecName(this.codecName);     // Catch: Throwable -> L46
        if (this.useSurfaceMode == false) goto L7;
        Integer r1 = this.surfaceColorFormat;
    L8:
        int r2 = r1.intValue();
        MediaFormat r3 = MediaFormat.createVideoFormat(this.codecType.mimeType(), this.width, this.height);     // Catch: IllegalStateException -> L43
        r3.setInteger("bitrate", this.adjustedBitrate);     // Catch: IllegalStateException -> L43
        r3.setInteger("bitrate-mode", 2);     // Catch: IllegalStateException -> L43
        r3.setInteger("color-format", r2);     // Catch: IllegalStateException -> L43
        r3.setFloat("frame-rate", (float) this.bitrateAdjuster.getAdjustedFramerateFps());     // Catch: IllegalStateException -> L43
        r3.setInteger("i-frame-interval", this.keyFrameIntervalSec);     // Catch: IllegalStateException -> L43
        if (this.codecType != VideoCodecMimeType.H264) goto L37;
        String r4 = this.params.get("profile-level-id");     // Catch: IllegalStateException -> L43
        if (r4 != null) goto L21;
        r4 = "42e01f";
    L21:
        byte r5 = -1;
        int r6 = r4.hashCode();     // Catch: IllegalStateException -> L43
        if (r6 == 1537948542) goto L31;
        if (r6 == 1595523974) goto L28;
    L33:
        if (r5 == 0) goto L36;
        if (r5 == 1) goto L37;
        Logging.w("HardwareVideoEncoder", "Unknown profile level id: " + r4);     // Catch: IllegalStateException -> L43
        goto L37
    L36:
        r3.setInteger("profile", 8);     // Catch: IllegalStateException -> L43
        r3.setInteger("level", 256);     // Catch: IllegalStateException -> L43
        goto L37
    L28:
        if (r4.equals("640c1f") == false) goto L33;
        r5 = 0;
        goto L33
    L31:
        if (r4.equals("42e01f") == false) goto L33;
        r5 = 1;
    L37:
        Logging.d("HardwareVideoEncoder", "Format: " + r3);     // Catch: IllegalStateException -> L43
        this.codec.configure(r3, null, null, 1);     // Catch: IllegalStateException -> L43
        if (this.useSurfaceMode == false) goto L40;
        this.textureEglBase = g.i(this.sharedContext, EglBase.CONFIG_RECORDABLE);     // Catch: IllegalStateException -> L43
        Surface r7 = this.codec.createInputSurface();     // Catch: IllegalStateException -> L43
        this.textureInputSurface = r7;     // Catch: IllegalStateException -> L43
        this.textureEglBase.createSurface(r7);     // Catch: IllegalStateException -> L43
        this.textureEglBase.makeCurrent();     // Catch: IllegalStateException -> L43
    L40:
        MediaFormat r8 = this.codec.getInputFormat();     // Catch: IllegalStateException -> L43
        this.stride = getStride(r8, this.width);     // Catch: IllegalStateException -> L43
        this.sliceHeight = getSliceHeight(r8, this.height);     // Catch: IllegalStateException -> L43
        this.codec.start();     // Catch: IllegalStateException -> L43
        this.running = true;
        this.outputThreadChecker.detachThread();
        Thread r0 = createOutputThread();
        this.outputThread = r0;
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200borg.twebrtc.HardwareVideoEncoder").start();
        return VideoCodecStatus.OK;
    L43:
        e = move-exception;
        Logging.e("HardwareVideoEncoder", "initEncodeInternal failed", e);
        release();
        return VideoCodecStatus.FALLBACK_SOFTWARE;
    L7:
        r1 = this.yuvColorFormat;
    L46:
        StringBuilder r9 = com.android.tools.r8.a.a("Cannot create media encoder ");
        r9.append(this.codecName);
        Logging.e("HardwareVideoEncoder", r9.toString());
        return VideoCodecStatus.FALLBACK_SOFTWARE;
    }

    private void releaseCodecOnOutputThread() {
        this.outputThreadChecker.checkIsOnValidThread();
        Logging.d("HardwareVideoEncoder", "Releasing MediaCodec on output thread");
        this.outputBuffersBusyCount.waitForZero();
        this.codec.stop();     // Catch: Exception -> L5
    L15:
        this.codec.release();     // Catch: Exception -> L9
    L11:
        this.configBuffer = null;
        Logging.d("HardwareVideoEncoder", "Release on output thread done");
        return;
    L9:
        e = move-exception;
        Logging.e("HardwareVideoEncoder", "Media encoder release failed", e);
        this.shutdownException = e;
    L5:
        e = move-exception;
        Logging.e("HardwareVideoEncoder", "Media encoder stop failed", e);
        goto L15
    }

    private void requestKeyFrame(long r4) {
        this.encodeThreadChecker.checkIsOnValidThread();
        Bundle r0 = new Bundle();     // Catch: IllegalStateException -> L6
        r0.putInt("request-sync", 0);     // Catch: IllegalStateException -> L6
        this.codec.setParameters(r0);     // Catch: IllegalStateException -> L6
        this.lastKeyFrameNs = r4;
        return;
    L6:
        e = move-exception;
        Logging.e("HardwareVideoEncoder", "requestKeyFrame failed", e);
    }

    private VideoCodecStatus resetCodec(int r3, int r4, boolean r5) {
        this.encodeThreadChecker.checkIsOnValidThread();
        VideoCodecStatus r0 = release();
        if (r0 == VideoCodecStatus.OK) goto L6;
        return r0;
    L6:
        if ((r3 % 16) == 0) goto L8;
    L12:
        Logging.e("HardwareVideoEncoder", "MediaCodec is only tested with resolutions that are 16x16 aligned.");
        return VideoCodecStatus.ERR_SIZE;
    L8:
        if ((r4 % 16) != 0) goto L12;
        this.width = r3;
        this.height = r4;
        this.useSurfaceMode = r5;
        return initEncodeInternal();
    }

    private boolean shouldForceKeyFrame(long r6) {
        this.encodeThreadChecker.checkIsOnValidThread();
        long r0 = this.forcedKeyFrameNs;
        if (r0 > 0) goto L5;
    L7:
        return false;
    L5:
        if (r6 <= (this.lastKeyFrameNs + r0)) goto L7;
        return true;
    }

    private VideoCodecStatus updateBitrate() {
        this.outputThreadChecker.checkIsOnValidThread();
        this.adjustedBitrate = this.bitrateAdjuster.getAdjustedBitrateBps();
        Bundle r0 = new Bundle();     // Catch: IllegalStateException -> L7
        r0.putInt("video-bitrate", this.adjustedBitrate);     // Catch: IllegalStateException -> L7
        this.codec.setParameters(r0);     // Catch: IllegalStateException -> L7
        return VideoCodecStatus.OK;
    L7:
        e = move-exception;
        Logging.e("HardwareVideoEncoder", "updateBitrate failed", e);
        return VideoCodecStatus.ERROR;
    }

    @Override // org.twebrtc.VideoEncoder
    public /* synthetic */ long createNativeVideoEncoder() {
        return y.a(this);
    }

    public void deliverEncodedImage() {
        this.outputThreadChecker.checkIsOnValidThread();
        MediaCodec.BufferInfo r1 = new MediaCodec.BufferInfo();     // Catch: IllegalStateException -> L31
        final int r2 = this.codec.dequeueOutputBuffer(r1, 100000);     // Catch: IllegalStateException -> L31
        if (r2 < 0) goto L6;
        ByteBuffer r3 = this.codec.getOutputBuffer(r2);     // Catch: IllegalStateException -> L31
        r3.position(r1.offset);     // Catch: IllegalStateException -> L31
        r3.limit(r1.offset + r1.size);     // Catch: IllegalStateException -> L31
        if ((r1.flags & 2) == 0) goto L12;
        Logging.d("HardwareVideoEncoder", "Config frame generated. Offset: " + r1.offset + ". Size: " + r1.size);     // Catch: IllegalStateException -> L31
        ByteBuffer r4 = ByteBuffer.allocateDirect(r1.size);     // Catch: IllegalStateException -> L31
        this.configBuffer = r4;     // Catch: IllegalStateException -> L31
        r4.put(r3);     // Catch: IllegalStateException -> L31
        return;
    L12:
        this.bitrateAdjuster.reportEncodedFrame(r1.size);     // Catch: IllegalStateException -> L31
        if (this.adjustedBitrate == this.bitrateAdjuster.getAdjustedBitrateBps()) goto L15;
        updateBitrate();     // Catch: IllegalStateException -> L31
    L15:
        boolean r5 = true;
        if ((r1.flags & 1) != 0) goto L19;
        r5 = false;
    L19:
        if (r5 == false) goto L21;
        Logging.d("HardwareVideoEncoder", "Sync frame generated");     // Catch: IllegalStateException -> L31
    L21:
        if (r5 == true) goto L23;
    L25:
        ByteBuffer r6 = r3.slice();     // Catch: IllegalStateException -> L31
    L26:
        if (r5 == false) goto L28;
        EncodedImage.FrameType r7 = EncodedImage.FrameType.VideoFrameKey;     // Catch: IllegalStateException -> L31
    L29:
        this.outputBuffersBusyCount.increment();     // Catch: IllegalStateException -> L31
        EncodedImage r8 = this.outputBuilders.poll().setBuffer(r6, new AnonymousClass2(this, r2)).setFrameType(r7).createEncodedImage();     // Catch: IllegalStateException -> L31
        this.callback.onEncodedFrame(r8, new VideoEncoder.CodecSpecificInfo());     // Catch: IllegalStateException -> L31
        r8.release();     // Catch: IllegalStateException -> L31
        return;
    L28:
        r7 = EncodedImage.FrameType.VideoFrameDelta;     // Catch: IllegalStateException -> L31
        goto L29
    L23:
        if (this.codecType != VideoCodecMimeType.H264) goto L25;
        Logging.d("HardwareVideoEncoder", "Prepending config frame of size " + this.configBuffer.capacity() + " to output buffer with offset " + r1.offset + ", size " + r1.size);     // Catch: IllegalStateException -> L31
        r6 = ByteBuffer.allocateDirect(r1.size + this.configBuffer.capacity());     // Catch: IllegalStateException -> L31
        this.configBuffer.rewind();     // Catch: IllegalStateException -> L31
        r6.put(this.configBuffer);     // Catch: IllegalStateException -> L31
        r6.put(r3);     // Catch: IllegalStateException -> L31
        r6.rewind();     // Catch: IllegalStateException -> L31
        goto L26
    L6:
        if (r2 != (-3)) goto L35;
        this.outputBuffersBusyCount.waitForZero();     // Catch: IllegalStateException -> L31
        return;
    L35:
        return;
    L31:
        e = move-exception;
        Logging.e("HardwareVideoEncoder", "deliverOutput failed", e);
    }

    @Override // org.twebrtc.VideoEncoder
    public VideoCodecStatus encode(VideoFrame r9, VideoEncoder.EncodeInfo r10) {
        this.encodeThreadChecker.checkIsOnValidThread();
        if (this.codec == null) goto L5;
        VideoFrame.Buffer r4 = r9.getBuffer();
        boolean r0 = r4 instanceof VideoFrame.TextureBuffer;
        int r1 = r9.getBuffer().getWidth();
        int r2 = r9.getBuffer().getHeight();
        int r6 = 0;
        if (canUseSurface() == false) goto L10;
        if (r0 == false) goto L10;
        boolean r3 = true;
    L12:
        if (r1 == this.width) goto L14;
    L17:
        VideoCodecStatus r5 = resetCodec(r1, r2, r3);
        if (r5 == VideoCodecStatus.OK) goto L21;
        return r5;
    L21:
        if (this.outputBuilders.size() <= 2) goto L24;
        Logging.e("HardwareVideoEncoder", "Dropped frame, encoder queue full");
        return VideoCodecStatus.NO_OUTPUT;
    L24:
        EncodedImage.FrameType[] r11 = r10.frameTypes;
        int r7 = r11.length;
        boolean r8 = false;
    L25:
        if (r6 >= r7) goto L30;
        if (r11[r6] != EncodedImage.FrameType.VideoFrameKey) goto L29;
        r8 = true;
    L29:
        r6 = r6 + 1;
        goto L25
    L30:
        if (r8 == false) goto L32;
    L33:
        requestKeyFrame(r9.getTimestampNs());
    L34:
        int r12 = ((r4.getWidth() * r4.getHeight()) * 3) / 2;
        this.outputBuilders.offer(EncodedImage.builder().setCaptureTimeNs(r9.getTimestampNs()).setEncodedWidth(r9.getBuffer().getWidth()).setEncodedHeight(r9.getBuffer().getHeight()).setRotation(r9.getRotation()));
        long r13 = this.nextPresentationTimestampUs;
        this.nextPresentationTimestampUs += (long) (TimeUnit.SECONDS.toMicros(1) / this.bitrateAdjuster.getAdjustedFramerateFps());
        if (this.useSurfaceMode == false) goto L37;
        VideoCodecStatus r14 = encodeTextureBuffer(r9, r13);
    L39:
        if (r14 == VideoCodecStatus.OK) goto L41;
        this.outputBuilders.pollLast();
    L41:
        return r14;
    L37:
        r14 = encodeByteBuffer(r9, r13, r4, r12);
        goto L39
    L32:
        if (shouldForceKeyFrame(r9.getTimestampNs()) == false) goto L34;
    L14:
        if (r2 != this.height) goto L17;
        if (r3 == this.useSurfaceMode) goto L21;
    L10:
        r3 = false;
        goto L12
    L5:
        return VideoCodecStatus.UNINITIALIZED;
    }

    public void fillInputBuffer(ByteBuffer r4, VideoFrame.Buffer r5) {
        this.yuvFormat.fillBuffer(r4, r5, this.stride, this.sliceHeight);
    }

    @Override // org.twebrtc.VideoEncoder
    public VideoEncoder.EncoderInfo getEncoderInfo() {
        return new VideoEncoder.EncoderInfo(16, false);
    }

    @Override // org.twebrtc.VideoEncoder
    public String getImplementationName() {
        return this.codecName;
    }

    @Override // org.twebrtc.VideoEncoder
    public /* synthetic */ VideoEncoder.ResolutionBitrateLimits[] getResolutionBitrateLimits() {
        return y.c(this);
    }

    @Override // org.twebrtc.VideoEncoder
    public VideoEncoder.ScalingSettings getScalingSettings() {
        this.encodeThreadChecker.checkIsOnValidThread();
        if (this.automaticResizeOn == false) goto L13;
        VideoCodecMimeType r0 = this.codecType;
        if (r0 != VideoCodecMimeType.VP8) goto L9;
        return new VideoEncoder.ScalingSettings(29, 95);
    L9:
        if (r0 != VideoCodecMimeType.H264) goto L13;
        return new VideoEncoder.ScalingSettings(24, 37);
    L13:
        return VideoEncoder.ScalingSettings.OFF;
    }

    @Override // org.twebrtc.VideoEncoder
    public VideoCodecStatus initEncode(VideoEncoder.Settings r6, VideoEncoder.Callback r7) {
        this.encodeThreadChecker.checkIsOnValidThread();
        this.callback = r7;
        this.automaticResizeOn = r6.automaticResizeOn;
        int r8 = r6.width;
        if ((r8 % 16) != 0) goto L16;
        int r0 = r6.height;
        if ((r0 % 16) != 0) goto L16;
        this.width = r8;
        this.height = r0;
        this.useSurfaceMode = canUseSurface();
        int r9 = r6.startBitrate;
        if (r9 == 0) goto L12;
        int r1 = r6.maxFramerate;
        if (r1 == 0) goto L12;
        this.bitrateAdjuster.setTargets(r9 * 1000, r1);
    L12:
        this.adjustedBitrate = this.bitrateAdjuster.getAdjustedBitrateBps();
        StringBuilder r10 = com.android.tools.r8.a.a("initEncode: ");
        r10.append(this.width);
        r10.append(" x ");
        r10.append(this.height);
        r10.append(". @ ");
        r10.append(r6.startBitrate);
        r10.append("kbps. Fps: ");
        r10.append(r6.maxFramerate);
        r10.append(" Use surface mode: ");
        r10.append(this.useSurfaceMode);
        Logging.d("HardwareVideoEncoder", r10.toString());
        VideoCodecStatus r11 = initEncodeInternal();
        VideoEncoder.EncoderObserver r12 = this.encoderObserver;
        if (r12 == null) goto L15;
        r12.onInitResult(true, r11);
    L15:
        return r11;
    L16:
        Logging.e("HardwareVideoEncoder", "MediaCodec is only tested with resolutions that are 16x16 aligned.");
        return VideoCodecStatus.ERR_SIZE;
    }

    @Override // org.twebrtc.VideoEncoder
    public /* synthetic */ boolean isHardwareEncoder() {
        return y.d(this);
    }

    @Override // org.twebrtc.VideoEncoder
    public VideoCodecStatus release() {
        this.encodeThreadChecker.checkIsOnValidThread();
        Thread r0 = this.outputThread;
        if (r0 == null) goto L11;
        this.running = false;
        if (ThreadUtils.joinUninterruptibly(r0, 5000) == true) goto L9;
        Logging.e("HardwareVideoEncoder", "Media encoder release timeout");
        VideoCodecStatus r1 = VideoCodecStatus.TIMEOUT;
    L12:
        this.textureDrawer.release();
        this.videoFrameDrawer.release();
        EglBase14 r2 = this.textureEglBase;
        if (r2 == null) goto L15;
        r2.release();
        this.textureEglBase = null;
    L15:
        Surface r3 = this.textureInputSurface;
        if (r3 == null) goto L18;
        r3.release();
        this.textureInputSurface = null;
    L18:
        this.outputBuilders.clear();
        this.codec = null;
        this.outputThread = null;
        this.encodeThreadChecker.detachThread();
        return r1;
    L9:
        if (this.shutdownException == null) goto L11;
        Logging.e("HardwareVideoEncoder", "Media encoder release exception", this.shutdownException);
        r1 = VideoCodecStatus.ERROR;
    L11:
        r1 = VideoCodecStatus.OK;
        goto L12
    }

    @Override // org.twebrtc.VideoEncoder
    public void setEncoderObserver(VideoEncoder.EncoderObserver r1) {
        this.encoderObserver = r1;
    }

    @Override // org.twebrtc.VideoEncoder
    public VideoCodecStatus setRateAllocation(VideoEncoder.BitrateAllocation r4, int r5) {
        this.encodeThreadChecker.checkIsOnValidThread();
        if (r5 <= 30) goto L5;
        r5 = 30;
    L5:
        this.bitrateAdjuster.setTargets(r4.getSum(), r5);
        return VideoCodecStatus.OK;
    }

    @Override // org.twebrtc.VideoEncoder
    public VideoCodecStatus setRates(VideoEncoder.RateControlParameters r5) {
        this.encodeThreadChecker.checkIsOnValidThread();
        this.bitrateAdjuster.setTargets(r5.bitrate.getSum(), r5.framerateFps);
        return VideoCodecStatus.OK;
    }
}
