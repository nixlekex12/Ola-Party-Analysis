package com.yy.android.medialibrary.audiocodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class MediaCodecAudioEncoder {
    private ByteBuffer mAACEncodedBuffer;
    private MediaCodec mAACEncoder;
    private MediaFormat mAACFormat;
    private ByteBuffer[] mAACInputBuffers;
    private ByteBuffer[] mAACOutputBuffers;
    private String mCodecString;
    private ByteBuffer[] mInputBuffers;
    private MediaCodec mMediaCodec;
    private ByteBuffer[] mOutputBuffers;
    private String mTag;
    private MediaFormat mTrackFormat;
    private File outputFile;
    private BufferedOutputStream outputStream;

    public MediaCodecAudioEncoder() {
        this.mAACEncodedBuffer = ByteBuffer.allocateDirect(Segment.SHARE_MINIMUM);
        this.mTag = "MediaCodec Audio Encoder";
    }

    private void addADTStoPacket(byte[] r3, int r4) {
        r3[0] = -1;
        r3[1] = -7;
        r3[2] = (byte) 84;
        r3[3] = (byte) (64 + (r4 >> 11));
        r3[4] = (byte) ((r4 & 2047) >> 3);
        r3[5] = (byte) (((r4 & 7) << 5) + 31);
        r3[6] = -4;
    }

    private void doLog(String r2) {
        Log.i(this.mTag, r2);
    }

    private void doLogErr(String r4) {
        Log.e(this.mTag, "[Error]" + r4);
    }

    private void touch(File r2) {
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (r2.exists() == true) goto L11;
        r2.createNewFile();     // Catch: Exception -> L6
        return;
    }

    public boolean createAACStreaming(int r4, int r5, int r6) {
        doLog("Encoding aac with fs = " + r4 + ", bitrate = " + r6);     // Catch: Exception -> L7
        this.mAACEncoder = MediaCodec.createEncoderByType("audio/mp4a-latm");     // Catch: Exception -> L7
        MediaFormat r0 = MediaFormat.createAudioFormat("audio/mp4a-latm", r4, r5);     // Catch: Exception -> L7
        this.mAACFormat = r0;     // Catch: Exception -> L7
        r0.setInteger("aac-profile", 2);     // Catch: Exception -> L7
        this.mAACFormat.setInteger("sample-rate", r4);     // Catch: Exception -> L7
        this.mAACFormat.setInteger("channel-count", r5);     // Catch: Exception -> L7
        this.mAACFormat.setInteger("bitrate", r6);     // Catch: Exception -> L7
        this.mAACEncoder.configure(this.mAACFormat, null, null, 1);     // Catch: Exception -> L7
        MediaCodec r7 = this.mAACEncoder;     // Catch: Exception -> L7
        if (r7 == null) goto L6;
        r7.start();     // Catch: Exception -> L7
    L6:
        return true;
    L7:
        e = move-exception;
        doLogErr("Error when creating aac encode stream");
        e.printStackTrace();
        return false;
    }

    public boolean createStreaming(String r17, int r18, int r19, int r20) {
        doLog("Recording aac with fs = " + r18 + ", ch = " + r19 + ", quality = " + r20);     // Catch: Exception -> L36
        String r7 = r17.substring(r17.length() - 3);     // Catch: Exception -> L36
        int r10 = 16000;
        if (r7.equalsIgnoreCase("3gp") == true) goto L18;
        if (r7.equalsIgnoreCase("amr") == true) goto L18;
        if (r7.equalsIgnoreCase("aac") == false) goto L16;
        if (r20 == 0) goto L15;
        if (r20 == 1) goto L14;
        r10 = 50000;
        goto L15
    L14:
        r10 = 25000;
    L15:
        this.mMediaCodec = MediaCodec.createEncoderByType("audio/mp4a-latm");     // Catch: Exception -> L36
        MediaFormat r4 = MediaFormat.createAudioFormat("audio/mp4a-latm", r18, r19);     // Catch: Exception -> L36
        this.mTrackFormat = r4;     // Catch: Exception -> L36
        r4.setInteger("aac-profile", 2);     // Catch: Exception -> L36
        this.mTrackFormat.setInteger("sample-rate", r18);     // Catch: Exception -> L36
        this.mTrackFormat.setInteger("channel-count", r19);     // Catch: Exception -> L36
        this.mTrackFormat.setInteger("bitrate", r10);     // Catch: Exception -> L36
        this.mCodecString = "audio/mp4a-latm";     // Catch: Exception -> L36
    L22:
        this.mMediaCodec.configure(this.mTrackFormat, null, null, 1);     // Catch: Exception -> L36
        MediaCodec r2 = this.mMediaCodec;     // Catch: Exception -> L36
        if (r2 == null) goto L25;
        r2.start();     // Catch: Exception -> L36
    L25:
        File r3 = new File(r17);     // Catch: Exception -> L36
        this.outputFile = r3;     // Catch: Exception -> L36
        touch(r3);     // Catch: Exception -> L36
        this.outputStream = new BufferedOutputStream(new FileOutputStream(this.outputFile));     // Catch: Exception -> L28
        doLog("outputStream initialized");     // Catch: Exception -> L28
    L30:
        String r0 = this.mCodecString;     // Catch: Exception -> L36
        if (r0 != "audio/3gpp") goto L33;
        this.outputStream.write(new byte[]{35, 33, 65, 77, 82, 10});     // Catch: Exception -> L36
    L35:
        return true;
    L33:
        if (r0 != "audio/amr-wb") goto L35;
        this.outputStream.write(new byte[]{35, 33, 65, 77, 82, 45, 87, 66, 10});     // Catch: Exception -> L36
        goto L35
    L28:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L36
        goto L30
    L16:
        return false;
    L18:
        if (r18 != 8000) goto L20;
        this.mMediaCodec = MediaCodec.createEncoderByType("audio/3gpp");     // Catch: Exception -> L36
        MediaFormat r5 = MediaFormat.createAudioFormat("audio/3gpp", r18, r19);     // Catch: Exception -> L36
        this.mTrackFormat = r5;     // Catch: Exception -> L36
        r5.setInteger("bitrate", 12200);     // Catch: Exception -> L36
        this.mCodecString = "audio/3gpp";     // Catch: Exception -> L36
        goto L22
    L20:
        if (r18 != 16000) goto L22;
        this.mMediaCodec = MediaCodec.createEncoderByType("audio/amr-wb");     // Catch: Exception -> L36
        MediaFormat r6 = MediaFormat.createAudioFormat("audio/amr-wb", r18, r19);     // Catch: Exception -> L36
        this.mTrackFormat = r6;     // Catch: Exception -> L36
        r6.setInteger("bitrate", 23850);     // Catch: Exception -> L36
        this.mCodecString = "audio/amr-wb";     // Catch: Exception -> L36
    L36:
        e = move-exception;
        doLogErr("Error when creating aac file encoder");
        e.printStackTrace();
        return false;
    }

    public int encodeAACFrame(byte[] r12) {
        int r0 = 0;
        int r5 = this.mAACEncoder.dequeueInputBuffer(2000);     // Catch: Exception -> L16
        if (r5 == (-1)) goto L6;
        ByteBuffer r1 = this.mAACEncoder.getInputBuffer(r5);     // Catch: Exception -> L16
        r1.clear();     // Catch: Exception -> L16
        r1.put(r12);     // Catch: Exception -> L16
        this.mAACEncoder.queueInputBuffer(r5, 0, r12.length, 0, 0);     // Catch: Exception -> L16
    L6:
        MediaCodec.BufferInfo r13 = new MediaCodec.BufferInfo();     // Catch: Exception -> L16
        int r2 = this.mAACEncoder.dequeueOutputBuffer(r13, 0);     // Catch: Exception -> L16
        if (r2 < 0) goto L23;
        int r3 = r13.size;     // Catch: Exception -> L16
        ByteBuffer r4 = this.mAACEncoder.getOutputBuffer(r2);     // Catch: Exception -> L16
        if ((r13.flags & 2) != 2) goto L11;
        int r6 = 0;
    L19:
        r4.position(r13.offset);     // Catch: Exception -> L14
        r4.limit(r13.offset + r3);     // Catch: Exception -> L14
        this.mAACEncodedBuffer.position(0);     // Catch: Exception -> L14
        this.mAACEncodedBuffer.put(r4);     // Catch: Exception -> L14
        this.mAACEncoder.releaseOutputBuffer(r2, false);     // Catch: Exception -> L14
        return r6;
    L14:
        e = e;
        r0 = r6;
    L17:
        doLogErr("Error when encoding aac stream");
        e.printStackTrace();
        return r0;
    L11:
        r6 = r13.size;     // Catch: Exception -> L16
        goto L19
    L23:
        return 0;
    L16:
        e = e;
        goto L17
    }

    public void encodeFrame(byte[] r11) {
        int r4 = this.mMediaCodec.dequeueInputBuffer(2000);     // Catch: Exception -> L17
        if (r4 == (-1)) goto L5;
        ByteBuffer r0 = this.mMediaCodec.getInputBuffer(r4);     // Catch: Exception -> L17
        r0.clear();     // Catch: Exception -> L17
        r0.put(r11);     // Catch: Exception -> L17
        this.mMediaCodec.queueInputBuffer(r4, 0, r11.length, 0, 0);     // Catch: Exception -> L17
    L5:
        MediaCodec.BufferInfo r12 = new MediaCodec.BufferInfo();     // Catch: Exception -> L17
        int r1 = this.mMediaCodec.dequeueOutputBuffer(r12, 0);     // Catch: Exception -> L17
    L6:
        if (r1 < 0) goto L26;
        int r3 = r12.size;     // Catch: Exception -> L17
        ByteBuffer r5 = this.mMediaCodec.getOutputBuffer(r1);     // Catch: Exception -> L17
        r5.position(r12.offset);     // Catch: Exception -> L17
        r5.limit(r12.offset + r3);     // Catch: Exception -> L17
        String r6 = this.mCodecString;     // Catch: Exception -> L17
        if (r6 != "audio/mp4a-latm") goto L11;
        int r7 = r3 + 7;     // Catch: Exception -> L17
        byte[] r8 = new byte[r7];     // Catch: Exception -> L17
        addADTStoPacket(r8, r7);     // Catch: Exception -> L17
        r5.get(r8, 7, r3);     // Catch: Exception -> L17
        r5.position(r12.offset);     // Catch: Exception -> L17
        this.outputStream.write(r8, 0, r7);     // Catch: Exception -> L17
    L15:
        this.mMediaCodec.releaseOutputBuffer(r1, false);     // Catch: Exception -> L17
        r1 = this.mMediaCodec.dequeueOutputBuffer(r12, 0);     // Catch: Exception -> L17
        goto L6
    L11:
        if (r6 != "audio/3gpp") goto L13;
    L14:
        byte[] r9 = new byte[r3];     // Catch: Exception -> L17
        r5.get(r9, 0, r3);     // Catch: Exception -> L17
        r5.position(r12.offset);     // Catch: Exception -> L17
        this.outputStream.write(r9, 0, r3);     // Catch: Exception -> L17
        goto L15
    L13:
        if (r6 != "audio/amr-wb") goto L15;
    L26:
        return;
    L17:
        e = move-exception;
        doLogErr("Error when encoding aac file");
        e.printStackTrace();
    }

    public void releaseAACStreaming() {
        MediaCodec r0 = this.mAACEncoder;     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        r0.stop();     // Catch: Exception -> L6
        this.mAACEncoder.release();     // Catch: Exception -> L6
        this.mAACEncoder = null;     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        doLogErr("Error when releasing aac encode stream");
        e.printStackTrace();
    }

    public void releaseStreaming() {
        MediaCodec r0 = this.mMediaCodec;     // Catch: Exception -> L9
        if (r0 == null) goto L5;
        r0.stop();     // Catch: Exception -> L9
        this.mMediaCodec.release();     // Catch: Exception -> L9
        this.mMediaCodec = null;     // Catch: Exception -> L9
    L5:
        BufferedOutputStream r1 = this.outputStream;     // Catch: Exception -> L9
        if (r1 == null) goto L14;
        r1.flush();     // Catch: Exception -> L9
        this.outputStream.close();     // Catch: Exception -> L9
        this.outputStream = null;     // Catch: Exception -> L9
        return;
    L14:
        return;
    L9:
        e = move-exception;
        doLogErr("Error when releasing aac file encoder");
        e.printStackTrace();
    }

    public boolean setAACEncodeBitrate(int r4) {
        doLog("Set hw aac bitrate = " + r4);
        MediaCodec r0 = this.mAACEncoder;     // Catch: Exception -> L7
        if (r0 == null) goto L6;
        r0.stop();     // Catch: Exception -> L7
        this.mAACFormat.setInteger("bitrate", r4);     // Catch: Exception -> L7
        this.mAACEncoder.configure(this.mAACFormat, null, null, 1);     // Catch: Exception -> L7
        this.mAACEncoder.start();     // Catch: Exception -> L7
    L6:
        return true;
    L7:
        e = move-exception;
        doLogErr("Error when setting aac encode bitrate");
        e.printStackTrace();
        return false;
    }

    public void setChannelCount(int r3) {
        this.mTrackFormat.setInteger("channel-count", r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        doLogErr("Error when setting aac file encoder channel count");
        e.printStackTrace();
    }

    public void setSampleRate(int r3) {
        this.mTrackFormat.setInteger("sample-rate", r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        doLogErr("Error when setting aac file encoder sample rate");
        e.printStackTrace();
    }
}
