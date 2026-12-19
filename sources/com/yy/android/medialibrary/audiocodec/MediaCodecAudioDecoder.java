package com.yy.android.medialibrary.audiocodec;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class MediaCodecAudioDecoder {
    private static int HTTP_REQUEST_TIMEOUT = 3000;
    private static int MAX_DECODER_RETRY_COUNT = 300;
    private boolean eoInputStream;
    private boolean eoOutputStream;
    private MediaCodec mAACDecoder;
    private ByteBuffer mAACOutputBuffer;
    private int mAudioBitRate;
    private int mAudioTrackCount;
    private int mChannels;
    private final Context mContext;
    private int mCurrentAudioTrack;
    private boolean mDecodedDataReady;
    private ByteBuffer mDecodedRAWBuffer;
    private MediaExtractor mExtractor;
    private long mFileLength;
    private long mFileSize;
    private boolean mHasVideoTrack;
    private ByteBuffer[] mInputBuffers;
    private MediaCodec mMediaCodec;
    private final long mNativeAudioDecoder;
    private ByteBuffer[] mOutputBuffers;
    private int mRetryCount;
    private int mSampleRate;
    private String mTag;
    private MediaFormat mTrackFormat;

    static {
    }

    MediaCodecAudioDecoder(Context r3, long r4) {
        this.mSampleRate = 44100;
        this.mChannels = 2;
        this.mAACOutputBuffer = ByteBuffer.allocateDirect(4096);
        this.mTag = "[MediaCodecAudioDecoderJava]";
        this.mHasVideoTrack = false;
        doLog("new MediaCodecAudioDecoder, context: " + r3 + " ,nativeAudioDecoder: " + r4);
        this.mContext = r3;
        this.mNativeAudioDecoder = r4;
    }

    private boolean checkInfoChange() {
        MediaFormat r1 = this.mMediaCodec.getOutputFormat();     // Catch: Exception -> L12
        int r2 = r1.getInteger("sample-rate");     // Catch: Exception -> L12
        int r3 = r1.getInteger("channel-count");     // Catch: Exception -> L12
        if (this.mSampleRate == r2) goto L6;
    L9:
        boolean r4 = true;
    L10:
        this.mSampleRate = r2;     // Catch: Exception -> L12
        this.mChannels = r3;     // Catch: Exception -> L12
        return r4;
    L6:
        if (this.mChannels != r3) goto L9;
        r4 = false;
    L12:
        e = move-exception;
        doLogErr("Error when checking file's new format, exception: " + e.toString());
        return false;
    }

    private void cloneByteBuffer(ByteBuffer r4) {
        ByteBuffer r0 = this.mDecodedRAWBuffer;     // Catch: Exception -> L12
        if (r0 != null) goto L5;
    L6:
        ByteBuffer r1 = this.mDecodedRAWBuffer;     // Catch: Exception -> L12
        if (r1 == null) goto L9;
        r1.clear();     // Catch: Exception -> L12
        this.mDecodedRAWBuffer = null;     // Catch: Exception -> L12
    L9:
        ByteBuffer r2 = ByteBuffer.allocateDirect(r4.limit());     // Catch: Exception -> L12
        this.mDecodedRAWBuffer = r2;     // Catch: Exception -> L12
        nativeCacheDirectBufferAddress(r2, this.mNativeAudioDecoder);     // Catch: Exception -> L12
    L10:
        this.mDecodedRAWBuffer.position(0);     // Catch: Exception -> L12
        this.mDecodedRAWBuffer.put(r4);     // Catch: Exception -> L12
        nativeDataIsReady(this.mNativeAudioDecoder, r4.limit());     // Catch: Exception -> L12
        return;
    L5:
        if (r0.limit() == r4.limit()) goto L10;
    L12:
        e = move-exception;
        doLogErr("Error when cloneByteBuffer, exception: " + e.toString());
    }

    private void cloneByteBufferByLength(ByteBuffer r4, int r5) {
        ByteBuffer r0 = this.mDecodedRAWBuffer;     // Catch: Exception -> L12
        if (r0 != null) goto L5;
    L6:
        ByteBuffer r1 = this.mDecodedRAWBuffer;     // Catch: Exception -> L12
        if (r1 == null) goto L9;
        r1.clear();     // Catch: Exception -> L12
        this.mDecodedRAWBuffer = null;     // Catch: Exception -> L12
    L9:
        ByteBuffer r2 = ByteBuffer.allocateDirect(r5);     // Catch: Exception -> L12
        this.mDecodedRAWBuffer = r2;     // Catch: Exception -> L12
        nativeCacheDirectBufferAddress(r2, this.mNativeAudioDecoder);     // Catch: Exception -> L12
    L10:
        this.mDecodedRAWBuffer.position(0);     // Catch: Exception -> L12
        r4.limit(r5);     // Catch: Exception -> L12
        this.mDecodedRAWBuffer.put(r4);     // Catch: Exception -> L12
        nativeDataIsReady(this.mNativeAudioDecoder, r5);     // Catch: Exception -> L12
        return;
    L5:
        if (r0.capacity() >= r5) goto L10;
    L12:
        e = move-exception;
        doLogErr("Error when cloneByteBufferByLength, exception: " + e.toString());
    }

    private void doLog(String r3) {
        Log.i(this.mTag, r3);
        nativeLogDebugInfo(this.mTag + r3);
    }

    private void doLogErr(String r3) {
        nativeLogDebugInfo(this.mTag + "[Error]" + r3);
    }

    private static native void nativeCacheDirectBufferAddress(ByteBuffer r0, long r1);

    private static native void nativeDataIsReady(long r0, int r2);

    private static native void nativeLogDebugInfo(String r0);

    public boolean checkAACSupported() {
        MediaCodecInfo[] r1 = new MediaCodecList(1).getCodecInfos();     // Catch: Exception -> L14
        int r3 = r1.length;     // Catch: Exception -> L14
        int r4 = 0;
    L4:
        if (r4 >= r3) goto L12;
        MediaCodecInfo r5 = r1[r4];     // Catch: Exception -> L14
        if (r5.isEncoder() == true) goto L11;
        if (r5.getName().toLowerCase().contains("nvidia") == false) goto L11;
        return false;
    L11:
        r4 = r4 + 1;
        goto L4
    L12:
        return true;
    L14:
        e = move-exception;
        doLogErr("Error when checking aac codec availability, exception: " + e.toString());
        return false;
    }

    public boolean createAACStreaming(int r5) {
        this.mAACDecoder = MediaCodec.createDecoderByType("audio/mp4a-latm");     // Catch: Exception -> L7
        MediaFormat r0 = MediaFormat.createAudioFormat("audio/mp4a-latm", r5, 1);     // Catch: Exception -> L7
        r0.setInteger("sample-rate", r5);     // Catch: Exception -> L7
        r0.setInteger("channel-count", 1);     // Catch: Exception -> L7
        r0.setByteBuffer("csd-0", ByteBuffer.wrap(new byte[]{18, -120}));     // Catch: Exception -> L7
        this.mAACDecoder.configure(r0, null, null, 0);     // Catch: Exception -> L7
        MediaCodec r6 = this.mAACDecoder;     // Catch: Exception -> L7
        if (r6 == null) goto L6;
        r6.start();     // Catch: Exception -> L7
    L6:
        return true;
    L7:
        e = move-exception;
        doLogErr("Error when creating aac decode stream, exception: " + e.toString());
        return false;
    }

    public boolean createStreaming(String r10) {
        doLog("Try to decode audio file : " + r10);     // Catch: Exception -> L71
        this.mRetryCount = 0;     // Catch: Exception -> L71
        boolean r3 = r10.startsWith("/assets/");     // Catch: Exception -> L71
        boolean r4 = r10.toLowerCase().startsWith("http");     // Catch: Exception -> L71
        this.mExtractor = new MediaExtractor();     // Catch: Exception -> L71
        if (r3 == false) goto L10;
        Context r0 = this.mContext;     // Catch: Exception -> L71
        if (r0 != null) goto L8;
        return false;
    L8:
        AssetFileDescriptor r1 = r0.getAssets().openFd(r10.substring(8));     // Catch: Exception -> L71
        this.mExtractor.setDataSource(r1.getFileDescriptor(), r1.getStartOffset(), r1.getLength());     // Catch: Exception -> L71
        this.mFileSize = r1.getLength();     // Catch: Exception -> L71
    L28:
        doLog("connect  stream successfully");     // Catch: Exception -> L71
        int r2 = this.mExtractor.getTrackCount();     // Catch: Exception -> L71
        int r5 = 0;
    L29:
        if (r5 >= r2) goto L31;
        this.mExtractor.unselectTrack(r5);     // Catch: Exception -> L71
        r5 = r5 + 1;     // Catch: Exception -> L71
        goto L29
    L31:
        int r6 = 0;
    L33:
        if (r6 >= r2) goto L42;
        MediaFormat r7 = this.mExtractor.getTrackFormat(r6);     // Catch: Exception -> L71
        this.mTrackFormat = r7;     // Catch: Exception -> L71
        String r8 = r7.getString("mime");     // Catch: Exception -> L71
        if (r8.contains("video/") == false) goto L38;
        this.mHasVideoTrack = true;     // Catch: Exception -> L71
    L38:
        if (r8.contains("audio/") == true) goto L39;
        r6 = r6 + 1;     // Catch: Exception -> L71
        goto L33
    L39:
        this.mExtractor.selectTrack(r6);     // Catch: Exception -> L71
        MediaCodec r9 = MediaCodec.createDecoderByType(r8);     // Catch: Exception -> L71
        this.mMediaCodec = r9;     // Catch: Exception -> L71
        r9.configure(this.mTrackFormat, null, null, 0);     // Catch: Exception -> L71
        this.mCurrentAudioTrack = r6;     // Catch: Exception -> L71
    L42:
        if (this.mHasVideoTrack == false) goto L44;
        this.mAudioTrackCount = r2 - 1;     // Catch: Exception -> L71
    L45:
        MediaCodec r11 = this.mMediaCodec;     // Catch: Exception -> L71
        if (r11 == null) goto L48;
        r11.start();     // Catch: Exception -> L71
    L48:
        this.mChannels = this.mTrackFormat.getInteger("channel-count");     // Catch: Exception -> L71
        this.mSampleRate = this.mTrackFormat.getInteger("sample-rate");     // Catch: Exception -> L71
        this.mFileLength = this.mTrackFormat.getLong("durationUs");     // Catch: Exception -> L71
        boolean r12 = r10.toLowerCase().endsWith("aac");
        this.mAudioBitRate = this.mTrackFormat.getInteger("bitrate") / 1000;     // Catch: Exception -> L52
    L54:
        if (r12 == false) goto L56;
    L57:
        long r13 = this.mFileSize;
        if (r13 <= 0) goto L69;
        long r14 = this.mFileLength;
        if (r14 <= 0) goto L69;
        if (this.mHasVideoTrack == false) goto L65;
        int r15 = -1;
    L64:
        this.mAudioBitRate = r15;
        goto L69
    L65:
        long r16 = (r13 * 8) / (r14 / 1000);
        if (r16 <= 0) goto L68;
        r15 = (int) r16;
        goto L64
    L68:
        r15 = this.mAudioBitRate;
    L69:
        doLog("mHasVideoTrack: " + this.mHasVideoTrack + " ,mAudioTrackCount: " + this.mAudioTrackCount + " mAudioBitRate:" + this.mAudioBitRate);
        return true;
    L56:
        if (this.mAudioBitRate != 0) goto L69;
    L52:
        e = move-exception;
        doLogErr("Error when createStreaming audio file decoder, exception: " + e.toString());
        goto L54
    L44:
        this.mAudioTrackCount = r2;     // Catch: Exception -> L71
        goto L45
    L10:
        if (r4 == true) goto L77;
        this.mFileSize = getFileSize(r10);     // Catch: Exception -> L71
        this.mExtractor.setDataSource(r10);     // Catch: Exception -> L71
        goto L28
    L77:
        String r17 = Build.MODEL;     // Catch: IOException -> L21 SocketTimeoutException -> L24 Exception -> L71
        if (r17.equalsIgnoreCase("NX569H") == false) goto L14;
    L20:
        return false;
    L14:
        if (r17.equalsIgnoreCase("OPPO R7") == true) goto L20;
        HttpURLConnection r18 = (HttpURLConnection) new URL(r10).openConnection();     // Catch: IOException -> L21 SocketTimeoutException -> L24 Exception -> L71
        r18.setConnectTimeout(HTTP_REQUEST_TIMEOUT);     // Catch: IOException -> L21 SocketTimeoutException -> L24 Exception -> L71
        r18.setReadTimeout(HTTP_REQUEST_TIMEOUT);     // Catch: IOException -> L21 SocketTimeoutException -> L24 Exception -> L71
        r18.connect();     // Catch: IOException -> L21 SocketTimeoutException -> L24 Exception -> L71
        int r19 = r18.getResponseCode();     // Catch: IOException -> L21 SocketTimeoutException -> L24 Exception -> L71
        doLog("connect http stream resultCode: " + r19);     // Catch: IOException -> L21 SocketTimeoutException -> L24 Exception -> L71
        if (r19 != 200) goto L20;
        this.mExtractor.setDataSource(r10);     // Catch: IOException -> L21 SocketTimeoutException -> L24 Exception -> L71
        this.mFileSize = r18.getContentLength();     // Catch: IOException -> L21 SocketTimeoutException -> L24 Exception -> L71
    L24:
        e = move-exception;
        doLogErr("Connect timeout on URL : " + r10 + " ,exception: " + e.toString());     // Catch: Exception -> L71
        return false;
    L21:
        e = move-exception;
        doLogErr("Connect IOException on URL : " + r10 + " ,exception: " + e.toString());     // Catch: Exception -> L71
        return false;
    L71:
        e = move-exception;
        doLogErr("Error when createStreaming audio file decoder, exception: " + e.toString());
        return false;
    }

    public int decodeAACFrame(byte[] r13) {
        int r0 = 0;
        int r5 = this.mAACDecoder.dequeueInputBuffer(200);     // Catch: Exception -> L18
        if (r5 < 0) goto L6;
        ByteBuffer r1 = this.mAACDecoder.getInputBuffer(r5);     // Catch: Exception -> L18
        r1.clear();     // Catch: Exception -> L18
        r1.put(r13);     // Catch: Exception -> L18
        this.mAACDecoder.queueInputBuffer(r5, 0, r13.length, 0, 0);     // Catch: Exception -> L18
    L6:
        MediaCodec.BufferInfo r14 = new MediaCodec.BufferInfo();     // Catch: Exception -> L18
        int r2 = this.mAACDecoder.dequeueOutputBuffer(r14, 0);     // Catch: Exception -> L18
        if (r2 != (-3)) goto L9;
        return 0;
    L9:
        if (r2 != (-2)) goto L11;
        return 0;
    L11:
        if (r2 == (-1)) goto L27;
        if (r2 < 0) goto L28;
        ByteBuffer r3 = this.mAACDecoder.getOutputBuffer(r2);     // Catch: Exception -> L18
        int r15 = r14.size;     // Catch: Exception -> L18
        this.mAACOutputBuffer.position(0);     // Catch: Exception -> L16
        r3.limit(r15);     // Catch: Exception -> L16
        this.mAACOutputBuffer.put(r3);     // Catch: Exception -> L16
        this.mAACDecoder.releaseOutputBuffer(r2, false);     // Catch: Exception -> L16
        return r15;
    L16:
        e = move-exception;
        r0 = r15;
        e = e;
    L19:
        doLogErr("Error when decoding aac stream, exception: " + e.toString());
        return r0;
    L28:
        return 0;
    L27:
        return 0;
    L18:
        e = e;
        goto L19
    }

    public boolean decodeFrame() {
    L41:
        e = move-exception;
        doLogErr("Error when decoding audio file stream, exception: " + e.toString());
    L44:
        return this.eoOutputStream;
    L4:
        if (this.eoInputStream == true) goto L16;
        int r8 = this.mMediaCodec.dequeueInputBuffer(0);     // Catch: Exception -> L41
        if (r8 < 0) goto L16;
        int r2 = this.mExtractor.readSampleData(this.mMediaCodec.getInputBuffer(r8), 0);     // Catch: Exception -> L41
        if (r2 > 0) goto L10;
        this.eoInputStream = true;     // Catch: Exception -> L41
        int r10 = 0;
    L11:
        long r11 = this.mExtractor.getSampleTime();     // Catch: Exception -> L41
        int r3 = this.mExtractor.getSampleFlags();     // Catch: Exception -> L41
        if (this.eoInputStream == false) goto L14;
        r3 = r3 | 4;     // Catch: Exception -> L41
    L14:
        this.mMediaCodec.queueInputBuffer(r8, 0, r10, r11, r3);     // Catch: Exception -> L41
        this.mExtractor.advance();     // Catch: Exception -> L41
        goto L16
    L10:
        r10 = r2;
    L16:
        if (this.eoOutputStream == true) goto L44;
        MediaCodec.BufferInfo r4 = new MediaCodec.BufferInfo();     // Catch: Exception -> L41
        int r5 = this.mMediaCodec.dequeueOutputBuffer(r4, 0);     // Catch: Exception -> L41
        this.mDecodedDataReady = false;     // Catch: Exception -> L41
        if (r5 == (-3)) goto L44;
        if (r5 == (-2)) goto L44;
        if (r5 == (-1)) goto L29;
        this.mRetryCount = 0;     // Catch: Exception -> L41
        if (r5 < 0) goto L44;
        if ((r4.flags & 4) != 4) goto L28;
        this.eoOutputStream = true;     // Catch: Exception -> L41
    L28:
        cloneByteBuffer(this.mMediaCodec.getOutputBuffer(r5));     // Catch: Exception -> L41
        this.mMediaCodec.releaseOutputBuffer(r5, false);     // Catch: Exception -> L41
        this.mDecodedDataReady = true;     // Catch: Exception -> L41
        goto L44
    L29:
        int r6 = this.mRetryCount + 1;     // Catch: Exception -> L41
        this.mRetryCount = r6;     // Catch: Exception -> L41
        if (r6 < MAX_DECODER_RETRY_COUNT) goto L44;
        String r7 = Build.BRAND;     // Catch: Exception -> L41
        if (r7.toLowerCase().contains("meizu") == true) goto L39;
        String r9 = Build.MANUFACTURER;     // Catch: Exception -> L41
        if (r9.toLowerCase().contains("meizu") == true) goto L39;
        if (r7.toLowerCase().contains("vivo") == true) goto L39;
        if (r9.toLowerCase().contains("vivo") == false) goto L44;
    L39:
        doLogErr("EAGAIN count=" + this.mRetryCount + " presentationTimeUs=" + r4.presentationTimeUs + " totalUs=" + this.mFileLength + " Force EOS");     // Catch: Exception -> L41
        this.eoOutputStream = true;     // Catch: Exception -> L41
        goto L44
    }

    public int getAudioTrackCount() {
        return this.mAudioTrackCount;
    }

    public int getBitRate() {
        return this.mAudioBitRate;
    }

    public int getChannelCount() {
        return this.mChannels;
    }

    public long getCurrentFilePosition() {
        return this.mExtractor.getSampleTime();
    }

    public boolean getDecodeDataReadyFlag() {
        return this.mDecodedDataReady;
    }

    public long getFileLength() {
        return this.mFileLength;
    }

    public long getFileSize(String r5) {
        long r0 = 0;
        File r2 = new File(r5);     // Catch: Exception -> L8
        if (r2.exists() == false) goto L6;
        r0 = new FileInputStream(r2).available();     // Catch: Exception -> L8
    L11:
    L10:
        return r0;
    L6:
        doLog("getFileSize:file not exit,getsize fail!");     // Catch: Exception -> L8
    L8:
        e = move-exception;
        doLog("getFileSize error: " + e);
        goto L10
    }

    public int getSampleRate() {
        return this.mSampleRate;
    }

    public void releaseAACStreaming() {
        MediaCodec r0 = this.mAACDecoder;     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        r0.stop();     // Catch: Exception -> L6
        this.mAACDecoder.release();     // Catch: Exception -> L6
        this.mAACDecoder = null;     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        doLogErr("Error when releasing aac decode stream, exception: " + e.toString());
    }

    public void releaseStreaming() {
        MediaCodec r0 = this.mMediaCodec;     // Catch: Exception -> L9
        if (r0 == null) goto L5;
        r0.stop();     // Catch: Exception -> L9
        this.mMediaCodec.release();     // Catch: Exception -> L9
        this.mMediaCodec = null;     // Catch: Exception -> L9
    L5:
        MediaExtractor r1 = this.mExtractor;     // Catch: Exception -> L9
        if (r1 == null) goto L11;
        r1.release();     // Catch: Exception -> L9
        this.mExtractor = null;     // Catch: Exception -> L9
    L11:
        this.eoOutputStream = false;
        this.eoInputStream = false;
        return;
    L9:
        e = move-exception;
        doLogErr("Error when releasing audio file stream, exception: " + e.toString());
        e.printStackTrace();
        goto L11
    }

    public void rewindStreaming() {
        this.mExtractor.seekTo(0, 1);     // Catch: Exception -> L4
        this.mMediaCodec.flush();     // Catch: Exception -> L4
    L6:
        this.eoInputStream = false;
        this.eoOutputStream = false;
        this.mDecodedDataReady = false;
        return;
    L4:
        e = move-exception;
        doLogErr("Error when rewinding audio file stream, exception: " + e.toString());
        goto L6
    }

    public boolean selectAudioTrack(int r6) {
        if (r6 >= this.mAudioTrackCount) goto L15;
        if (r6 < 0) goto L15;
        if (this.mHasVideoTrack == false) goto L10;
        r6 = r6 + 1;
    L10:
        if (this.mCurrentAudioTrack != r6) goto L13;
        doLog("selectAudioTrack fail, already select");
        return true;
    L13:
        long r2 = this.mExtractor.getSampleTime();
        this.mExtractor.unselectTrack(this.mCurrentAudioTrack);
        this.mExtractor.selectTrack(r6);
        this.mExtractor.seekTo(r2, 2);
        this.mCurrentAudioTrack = r6;
        return true;
    L15:
        doLog("selectAudioTrack parameter fail..");
        return false;
    }

    public void setCurrentFilePosition(long r3) {
        this.mExtractor.seekTo(r3, 2);
    }
}
