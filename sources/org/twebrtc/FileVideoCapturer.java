package org.twebrtc;

import android.content.Context;
import android.os.SystemClock;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public class FileVideoCapturer implements VideoCapturer {
    public CapturerObserver capturerObserver;
    public final TimerTask tickTask;
    public final Timer timer;
    public final VideoReader videoReader;

    public interface VideoReader {
        void close();

        VideoFrame getNextFrame();
    }

    public static class VideoReaderY4M implements VideoReader {
        public final int frameHeight;
        public final int frameWidth;
        public final RandomAccessFile mediaFile;
        public final FileChannel mediaFileChannel;
        public final long videoStart;

        static {
        }

        public VideoReaderY4M(String r11) throws IOException {
            RandomAccessFile r0 = new RandomAccessFile(r11, "r");
            this.mediaFile = r0;
            this.mediaFileChannel = r0.getChannel();
            StringBuilder r1 = new StringBuilder();
        L3:
            int r2 = this.mediaFile.read();
            if (r2 == (-1)) goto L38;
            if (r2 == 10) goto L7;
            r1.append((char) r2);
            goto L3
        L7:
            this.videoStart = this.mediaFileChannel.position();
            String[] r12 = r1.toString().split("[ ]");
            int r3 = r12.length;
            String r4 = "";
            int r5 = 0;
            int r6 = 0;
            int r7 = 0;
        L9:
            if (r5 >= r3) goto L21;
            String r8 = r12[r5];
            char r9 = r8.charAt(0);
            if (r9 != 'C') goto L13;
            r4 = r8.substring(1);
        L20:
            r5 = r5 + 1;
            goto L9
        L13:
            if (r9 != 'H') goto L15;
            r7 = Integer.parseInt(r8.substring(1));
            goto L20
        L15:
            if (r9 != 'W') goto L20;
            r6 = Integer.parseInt(r8.substring(1));
            goto L20
        L21:
            Logging.d("VideoReaderY4M", "Color space: " + r4);
            if (r4.equals("420") == true) goto L29;
            if (r4.equals("420mpeg2") == true) goto L29;
            throw new IllegalArgumentException("Does not support any other color space than I420 or I420mpeg2");
        L29:
            if ((r6 % 2) == 1) goto L35;
            if ((r7 % 2) == 1) goto L35;
            this.frameWidth = r6;
            this.frameHeight = r7;
            Logging.d("VideoReaderY4M", "frame dim: (" + r6 + ", " + r7 + ")");
            return;
        L35:
            throw new IllegalArgumentException("Does not support odd width or height");
        L38:
            throw new RuntimeException("Found end of file before end of header for file: " + r11);
        }

        @Override // org.twebrtc.FileVideoCapturer.VideoReader
        public void close() {
            this.mediaFile.close();     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            Logging.e("VideoReaderY4M", "Problem closing file", e);
        }

        @Override // org.twebrtc.FileVideoCapturer.VideoReader
        public VideoFrame getNextFrame() {
            long r0 = TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime());
            JavaI420Buffer r2 = JavaI420Buffer.allocate(this.frameWidth, this.frameHeight);
            ByteBuffer r3 = r2.getDataY();
            ByteBuffer r4 = r2.getDataU();
            ByteBuffer r5 = r2.getDataV();
            int r6 = (this.frameHeight + 1) / 2;
            r2.getStrideY();
            r2.getStrideU();
            r2.getStrideV();
            ByteBuffer r7 = ByteBuffer.allocate(6);     // Catch: IOException -> L17
            if (this.mediaFileChannel.read(r7) >= 6) goto L10;
            this.mediaFileChannel.position(this.videoStart);     // Catch: IOException -> L17
            if (this.mediaFileChannel.read(r7) >= 6) goto L10;
            throw new RuntimeException("Error looping video");     // Catch: IOException -> L17
        L10:
            String r8 = new String(r7.array(), Charset.forName("US-ASCII"));     // Catch: IOException -> L17
            if (r8.equals("FRAME\n") == false) goto L16;
            this.mediaFileChannel.read(r3);     // Catch: IOException -> L17
            this.mediaFileChannel.read(r4);     // Catch: IOException -> L17
            this.mediaFileChannel.read(r5);     // Catch: IOException -> L17
            return new VideoFrame(r2, 0, r0);
        L16:
            throw new RuntimeException("Frames should be delimited by FRAME plus newline, found delimter was: '" + r8 + "'");     // Catch: IOException -> L17
        L17:
            e = move-exception;
            throw new RuntimeException(e);
        }
    }

    public FileVideoCapturer(String r4) throws IOException {
        this.timer = new com.yy.base.taskexecutor.hook.h("\u200borg.twebrtc.FileVideoCapturer", "org.twebrtc.FileVideoCapturer#<init>");
        this.tickTask = new AnonymousClass1(this);
        this.videoReader = new VideoReaderY4M(r4);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        Logging.d("FileVideoCapturer", "Could not open video file: " + r4);
        throw e;
    }

    @Override // org.twebrtc.VideoCapturer
    public void changeCaptureFormat(int r1, int r2, int r3) {
    }

    @Override // org.twebrtc.VideoCapturer
    public void dispose() {
        this.videoReader.close();
    }

    @Override // org.twebrtc.VideoCapturer
    public void initialize(SurfaceTextureHelper r1, Context r2, CapturerObserver r3) {
        this.capturerObserver = r3;
    }

    @Override // org.twebrtc.VideoCapturer
    public boolean isScreencast() {
        return false;
    }

    @Override // org.twebrtc.VideoCapturer
    public void startCapture(int r7, int r8, int r9) {
        this.timer.schedule(this.tickTask, 0, 1000 / r9);
    }

    @Override // org.twebrtc.VideoCapturer
    public void stopCapture() throws InterruptedException {
        this.timer.cancel();
    }

    public void tick() {
        VideoFrame r0 = this.videoReader.getNextFrame();
        this.capturerObserver.onFrameCaptured(r0);
        r0.release();
    }
}
