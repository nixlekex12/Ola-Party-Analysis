package com.ycloud.mediarecord.utils;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.ycloud.api.process.d;
import com.ycloud.api.process.e;
import com.ycloud.svplayer.AVStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class MediaUtils {
    private static final int[] MPEG4_SAMPLING_FREQUENCE_INDEX = null;
    public static final byte[] NALU_START_CODE = null;
    private static final String[] SUPPORT_AUDIO_ENCODE_FORMAT = null;

    static {
        NALU_START_CODE = new byte[]{0, 0, 0, 1};
        MPEG4_SAMPLING_FREQUENCE_INDEX = new int[]{96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, JosStatusCodes.RTN_CODE_COMMON_ERROR, 7350};
        SUPPORT_AUDIO_ENCODE_FORMAT = new String[]{"mp3", "wav", "aac", "pcm"};
    }

    public MediaUtils() {
    }

    @TargetApi(16)
    public static MediaFormat createAAcMediaFormat(AVStream r3) {
        MediaFormat r0 = MediaFormat.createAudioFormat("audio/mp4a-latm", r3.mSampleRate, r3.mChannels);
        r0.setInteger("aac-profile", r3.mProfile);
        r0.setInteger("bitrate", (int) r3.mBitrate);
        r0.setInteger("channel-layout", (int) r3.mChannelLayout);
        r0.setInteger("sample-fmt", r3.mFormat);
        r0.setInteger("samples", r3.mFrameSize);
        r0.setInteger("channel-count", r3.mChannels);
        ByteBuffer r1 = ByteBuffer.allocateDirect(r3.mCodecSpecDescription.remaining());
        r1.put(r3.mCodecSpecDescription);
        r1.flip();
        r0.setByteBuffer("csd-0", r1);
        return r0;
    }

    @TargetApi(16)
    public static MediaFormat createAacFormat(int r4, int r5) {
        int r1 = 0;
    L3:
        int[] r2 = MPEG4_SAMPLING_FREQUENCE_INDEX;
        if (r1 >= r2.length) goto L10;
        if (r4 == r2[r1]) goto L10;
        r1 = r1 + 1;
    L10:
        if (r1 < r2.length) goto L13;
        return null;
    L13:
        MediaFormat r6 = MediaFormat.createAudioFormat("audio/mp4a-latm", r4, r5);
        r6.setByteBuffer("csd-0", ByteBuffer.wrap(new byte[]{(byte) (((r1 >> 1) & 15) | 16), (byte) (((r1 & 1) << 7) | (r5 << 3))}));
        return r6;
    }

    @TargetApi(16)
    public static MediaFormat createAvcFormat(int r1, int r2, ByteBuffer r3) {
        MediaFormat r4 = MediaFormat.createVideoFormat("video/avc", r1, r2);
        r4.setByteBuffer("csd-0", yyH264GetSps(r3));
        r4.setByteBuffer("csd-1", yyH264GetPps(r3));
        r4.setByteBuffer("extra-data", yyH264GetExtraData(r3));
        return r4;
    }

    @TargetApi(16)
    public static MediaFormat createHevcFormat(int r1, int r2, ByteBuffer r3) {
        MediaFormat r4 = MediaFormat.createVideoFormat("video/hevc", r1, r2);
        ByteBuffer r5 = yyH265GetExtraData(r3);
        r4.setByteBuffer("csd-0", r5);
        r4.setByteBuffer("extra-data", r5);
        return r4;
    }

    public static d getMediaInfo(String r1) {
        return e.a(r1, false);
    }

    public static boolean isSupportAudioFormat(String r7) {
        d r8 = e.a(r7, true);
        if (r8 == null) goto L12;
        String[] r2 = SUPPORT_AUDIO_ENCODE_FORMAT;
        int r3 = r2.length;
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L12;
        String r5 = r2[r4];
        String r6 = r8.p;
        if (r6 == null) goto L11;
        if (r6.contains(r5) == false) goto L11;
        return true;
    L11:
        r4 = r4 + 1;
    L12:
        return false;
    }

    public static long roundown(long r2, long r4) {
        return r2 & (~(r4 - 1));
    }

    public static long roundup(long r2, long r4) {
        long r5 = r4 - 1;
        return (r2 + r5) & (~r5);
    }

    public static ByteBuffer yyAacGenerateHeader(int r4, int r5, int r6) {
        int r1 = 0;
    L3:
        int[] r2 = MPEG4_SAMPLING_FREQUENCE_INDEX;
        if (r1 >= r2.length) goto L10;
        if (r4 == r2[r1]) goto L10;
        r1 = r1 + 1;
    L10:
        if (r1 < r2.length) goto L13;
        return null;
    L13:
        ByteBuffer r7 = ByteBuffer.allocateDirect(7);
        int r8 = r6 + r7.capacity();
        r7.put((byte) -1);
        r7.put((byte) -15);
        r7.put((byte) (((byte) (((byte) ((r1 << 2) & 60)) | 64)) | ((byte) ((r5 >> 2) & 1))));
        r7.put((byte) (((byte) ((r5 << 6) & 192)) | ((byte) ((r8 >> 11) & 3))));
        r7.put((byte) ((r8 >> 3) & 255));
        r7.put((byte) ((r8 << 5) & 112));
        r7.put((byte) 0);
        r7.rewind();
        return r7;
    }

    public static int yyH264ConvertFrame(ByteBuffer r4, ByteBuffer r5, boolean r6) {
        int r0 = r4.mark().limit();
        int r1 = 0;
        if (r6 == false) goto L6;
        r4.getInt();
        r4.position(r4.position() + 6);
        short r7 = r4.getShort();
        r4.limit(r4.position() + r7);
        byte[] r2 = NALU_START_CODE;
        r5.put(r2).put(r4);
        r4.limit(r0);
        int r8 = (r7 + r2.length) + 0;
        r4.get();
        short r3 = r4.getShort();
        r4.limit(r4.position() + r3);
        r5.put(r2).put(r4);
        r4.limit(r0);
        r1 = (r3 + r2.length) + r8;
    L6:
        if (r4.position() >= r0) goto L8;
        int r9 = r4.getInt();
        r4.limit(r4.position() + r9);
        byte[] r10 = NALU_START_CODE;
        r5.put(r10).put(r4);
        r4.limit(r0);
        r1 = r1 + (r9 + r10.length);
        goto L6
    L8:
        r4.reset().limit(r0);
        return r1;
    }

    public static ByteBuffer yyH264GetExtraData(ByteBuffer r3) {
        int r0 = r3.mark().limit();
        int r1 = r3.getInt();
        r3.limit(r3.position() + r1);
        ByteBuffer r2 = ByteBuffer.allocateDirect(r1);
        r2.put(r3);
        r3.reset().limit(r0);
        return r2;
    }

    public static ByteBuffer yyH264GetPps(ByteBuffer r5) {
        r5.mark();
        r5.getInt();
        r5.position(r5.position() + 6);
        short r0 = r5.getShort();
        r5.position((r5.position() + r0) + 1);
        short r1 = r5.getShort();
        byte[] r2 = NALU_START_CODE;
        byte[] r3 = new byte[r2.length + r1];
        System.arraycopy(r2, 0, r3, 0, r2.length);
        r5.get(r3, r2.length, r1);
        r5.reset();
        return ByteBuffer.wrap(r3);
    }

    public static ByteBuffer yyH264GetSps(ByteBuffer r5) {
        r5.mark();
        r5.getInt();
        r5.position(r5.position() + 6);
        short r0 = r5.getShort();
        byte[] r1 = NALU_START_CODE;
        byte[] r2 = new byte[r1.length + r0];
        System.arraycopy(r1, 0, r2, 0, r1.length);
        r5.get(r2, r1.length, r0);
        r5.reset();
        return ByteBuffer.wrap(r2);
    }

    public static ByteBuffer yyH265GetExtraData(ByteBuffer r3) {
        int r0 = r3.mark().limit();
        int r1 = r3.getInt();
        r3.limit(r3.position() + r1);
        ByteBuffer r2 = ByteBuffer.allocateDirect(r1);
        r2.put(r3);
        r3.reset().limit(r0);
        return r2;
    }
}
