package org.twebrtc;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes12.dex */
public class VideoFileRenderer implements VideoSink {
    public EglBase eglBase;
    public final HandlerThread fileThread;
    public final Handler fileThreadHandler;
    public int frameCount;
    public final int outputFileHeight;
    public final String outputFileName;
    public final int outputFileWidth;
    public final ByteBuffer outputFrameBuffer;
    public final int outputFrameSize;
    public final HandlerThread renderThread;
    public final Handler renderThreadHandler;
    public final FileOutputStream videoOutFile;
    public YuvConverter yuvConverter;

    public VideoFileRenderer(String r3, int r4, int r5, final EglBase.Context r6) throws IOException {
        if ((r4 % 2) == 1) goto L9;
        if ((r5 % 2) == 1) goto L9;
        this.outputFileName = r3;
        this.outputFileWidth = r4;
        this.outputFileHeight = r5;
        int r0 = ((r4 * r5) * 3) / 2;
        this.outputFrameSize = r0;
        this.outputFrameBuffer = ByteBuffer.allocateDirect(r0);
        FileOutputStream r1 = new FileOutputStream(r3);
        this.videoOutFile = r1;
        r1.write(("YUV4MPEG2 C420 W" + r4 + " H" + r5 + " Ip F30:1 A1:1\n").getBytes(Charset.forName("US-ASCII")));
        com.yy.base.taskexecutor.hook.b r7 = new com.yy.base.taskexecutor.hook.b("VideoFileRendererRenderThread", "\u200borg.twebrtc.VideoFileRenderer", "org.twebrtc.VideoFileRenderer#<init>");
        this.renderThread = r7;
        com.yy.base.taskexecutor.hook.f.h(r7, "\u200borg.twebrtc.VideoFileRenderer").start();
        Handler r8 = new Handler(r7.getLooper());
        this.renderThreadHandler = r8;
        com.yy.base.taskexecutor.hook.b r9 = new com.yy.base.taskexecutor.hook.b("VideoFileRendererFileThread", "\u200borg.twebrtc.VideoFileRenderer", "org.twebrtc.VideoFileRenderer#<init>");
        this.fileThread = r9;
        com.yy.base.taskexecutor.hook.f.h(r9, "\u200borg.twebrtc.VideoFileRenderer").start();
        this.fileThreadHandler = new Handler(r9.getLooper());
        ThreadUtils.invokeAtFrontUninterruptibly(r8, new AnonymousClass1(this, r6));
        return;
    L9:
        throw new IllegalArgumentException("Does not support uneven width or height");
    }

    private /* synthetic */ void a() {
        this.videoOutFile.close();     // Catch: IOException -> L7
        Logging.d("VideoFileRenderer", "Video written to disk as " + this.outputFileName + ". The number of frames is " + this.frameCount + " and the dimensions of the frames are " + this.outputFileWidth + "x" + this.outputFileHeight + ".");     // Catch: IOException -> L7
        this.fileThread.quit();
        return;
    L7:
        e = move-exception;
        throw new RuntimeException("Error closing output file", e);
    }

    private /* synthetic */ void a(CountDownLatch r2) {
        this.yuvConverter.release();
        this.eglBase.release();
        this.renderThread.quit();
        r2.countDown();
    }

    public static /* synthetic */ void a(VideoFileRenderer r0, CountDownLatch r1) {
        r0.a(r1);
    }

    private /* synthetic */ void a(VideoFrame.I420Buffer r11, VideoFrame r12) {
        YuvHelper.I420Rotate(r11.getDataY(), r11.getStrideY(), r11.getDataU(), r11.getStrideU(), r11.getDataV(), r11.getStrideV(), this.outputFrameBuffer, r11.getWidth(), r11.getHeight(), r12.getRotation());
        r11.release();
    L8:
        e = move-exception;
        throw new RuntimeException("Error writing video to disk", e);
    L5:
        this.videoOutFile.write("FRAME\n".getBytes(Charset.forName("US-ASCII")));     // Catch: IOException -> L8
        this.videoOutFile.write(this.outputFrameBuffer.array(), this.outputFrameBuffer.arrayOffset(), this.outputFrameSize);     // Catch: IOException -> L8
        this.frameCount++;
    }

    private /* synthetic */ void a(VideoFrame r1) {
        renderFrameOnRenderThread(r1);
    }

    public static /* synthetic */ EglBase access$000(VideoFileRenderer r0) {
        return r0.eglBase;
    }

    public static /* synthetic */ EglBase access$002(VideoFileRenderer r0, EglBase r1) {
        r0.eglBase = r1;
        return r1;
    }

    public static /* synthetic */ YuvConverter access$102(VideoFileRenderer r0, YuvConverter r1) {
        r0.yuvConverter = r1;
        return r1;
    }

    public static /* synthetic */ void b(VideoFileRenderer r0) {
        r0.a();
    }

    public static /* synthetic */ void c(VideoFileRenderer r0, VideoFrame r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void d(VideoFileRenderer r0, VideoFrame.I420Buffer r1, VideoFrame r2) {
        r0.a(r1, r2);
    }

    private void renderFrameOnRenderThread(final VideoFrame r9) {
        VideoFrame.Buffer r0 = r9.getBuffer();
        if ((r9.getRotation() % 180) != 0) goto L5;
        int r1 = this.outputFileWidth;
    L6:
        int r5 = r1;
        if ((r9.getRotation() % 180) != 0) goto L9;
        int r2 = this.outputFileHeight;
    L10:
        int r6 = r2;
        float r3 = r0.getWidth() / r0.getHeight();
        float r4 = r5 / r6;
        int r7 = r0.getWidth();
        int r8 = r0.getHeight();
        if (r4 <= r3) goto L13;
        r8 = (int) ((r3 / r4) * r8);
    L14:
        VideoFrame.Buffer r10 = r0.cropAndScale((r0.getWidth() - r7) / 2, (r0.getHeight() - r8) / 2, r7, r8, r5, r6);
        r9.release();
        final VideoFrame.I420Buffer r11 = r10.toI420();
        r10.release();
        this.fileThreadHandler.post(new c0(this, r11, r9));
        return;
    L13:
        r7 = (int) ((r4 / r3) * r7);
        goto L14
    L9:
        r2 = this.outputFileWidth;
        goto L10
    L5:
        r1 = this.outputFileHeight;
        goto L6
    }

    @Override // org.twebrtc.VideoSink
    public void onFrame(final VideoFrame r3) {
        r3.retain();
        this.renderThreadHandler.post(new d0(this, r3));
    }

    public void release() {
        final CountDownLatch r0 = new CountDownLatch(1);
        this.renderThreadHandler.post(new e0(this, r0));
        ThreadUtils.awaitUninterruptibly(r0);
        this.fileThreadHandler.post(new f0(this));
        this.fileThread.join();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        Thread.currentThread().interrupt();
        Logging.e("VideoFileRenderer", "Interrupted while waiting for the write to disk to complete.", e);
    }
}
