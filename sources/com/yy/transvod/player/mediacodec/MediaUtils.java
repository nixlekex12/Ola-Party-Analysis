package com.yy.transvod.player.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.yy.transvod.player.common.AVStream;
import com.yy.transvod.player.common.AVframe;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
@TargetApi(16)
public final class MediaUtils {
    private static final int[] MPEG4_SAMPLING_FREQUENCE_INDEX = null;
    public static final byte[] NALU_START_CODE = null;
    private static final String TAG = null;

    static {
        NALU_START_CODE = new byte[]{0, 0, 0, 1};
        TAG = MediaUtils.class.getSimpleName();
        MPEG4_SAMPLING_FREQUENCE_INDEX = new int[]{96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, JosStatusCodes.RTN_CODE_COMMON_ERROR, 7350};
    }

    public MediaUtils() {
    }

    public static int avccToAnnexbCopy(ByteBuffer r3, ByteBuffer r4) {
        int r0 = r3.mark().limit();
    L4:
        if (r3.remaining() <= 4) goto L10;
        int r1 = r3.getInt();
        r3.limit(r3.position() + r1);     // Catch: Exception -> L8
        r4.put(NALU_START_CODE);
        r4.put(r3);
        r3.limit(r0);
    L8:
        r3.reset().limit(r0);
        return 0;
    L10:
        r3.reset().limit(r0);
        return r0;
    }

    public static MediaFormat createAACFormat(int r4, int r5) {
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

    public static MediaFormat createAACMediaFormat(AVStream r3) {
        MediaFormat r0 = MediaFormat.createAudioFormat("audio/mp4a-latm", r3.sampleRate, r3.channels);
        r0.setInteger("aac-profile", r3.profile);
        r0.setInteger("bitrate", (int) r3.bitRate);
        r0.setInteger("channel-layout", (int) r3.channelLayout);
        r0.setInteger("sample-fmt", r3.format);
        r0.setInteger("samples", r3.frameSize);
        r0.setInteger("channel-count", r3.channels);
        ByteBuffer r1 = ByteBuffer.allocateDirect(r3.codecSpecDescription.remaining());
        r1.put(r3.codecSpecDescription);
        r1.flip();
        r0.setByteBuffer("csd-0", r1);
        return r0;
    }

    public static MediaFormat createAACMediaFormat(AVframe r3) {
        MediaFormat r0 = MediaFormat.createAudioFormat("audio/mp4a-latm", r3.sampleRate, r3.audioChannles);
        r0.setInteger("channel-layout", (int) r3.audioChannelLayout);
        r0.setInteger("channel-count", r3.audioChannles);
        ByteBuffer r1 = ByteBuffer.allocateDirect(r3.extraData.length);
        r1.put(r3.extraData);
        r1.flip();
        r0.setByteBuffer("csd-0", r1);
        return r0;
    }

    public static MediaFormat createAVCFormat(int r1, int r2, ByteBuffer r3) {
        MediaFormat r4 = MediaFormat.createVideoFormat("video/avc", r1, r2);
        r4.setByteBuffer("csd-0", yyH264GetSps(r3));
        r4.setByteBuffer("csd-1", yyH264GetPps(r3));
        return r4;
    }

    public static MediaFormat createAVCFormat(AVframe r4) {
        MediaFormat r0 = MediaFormat.createVideoFormat("video/avc", (int) r4.width, (int) r4.height);
        r0.setByteBuffer("csd-0", h264GetSps(ByteBuffer.wrap(r4.extraData)));
        r0.setByteBuffer("csd-1", h264GetPps(ByteBuffer.wrap(r4.extraData)));
        return r0;
    }

    public static MediaFormat createHevcFormat(int r1, int r2, ByteBuffer r3) {
        MediaFormat r4 = MediaFormat.createVideoFormat("video/hevc", r1, r2);
        r4.setByteBuffer("csd-0", yyH265GetExtraData(r3));
        return r4;
    }

    public static MediaFormat createHevcFormat(AVframe r4) {
        MediaFormat r0 = MediaFormat.createVideoFormat("video/hevc", (int) r4.width, (int) r4.height);
        r0.setByteBuffer("csd-0", ByteBuffer.wrap(r4.spsPps));
        return r0;
    }

    public static ByteBuffer h264GetPps(ByteBuffer r4) {
        int r0 = r4.mark().limit();
        r4.position(r4.position() + 6);
        short r1 = r4.getShort();
        r4.position((r4.position() + r1) + 1);
        short r2 = r4.getShort();
        r4.limit(r4.position() + r2);
        byte[] r3 = NALU_START_CODE;
        ByteBuffer r5 = ByteBuffer.allocateDirect(r2 + r3.length);
        r5.put(r3);
        r5.put(r4);
        r4.reset().limit(r0);
        return (ByteBuffer) r5.flip();
    }

    public static ByteBuffer h264GetSps(ByteBuffer r4) {
        int r0 = r4.mark().limit();
        r4.position(r4.position() + 6);
        short r1 = r4.getShort();
        r4.limit(r4.position() + r1);
        byte[] r2 = NALU_START_CODE;
        ByteBuffer r3 = ByteBuffer.allocateDirect(r1 + r2.length);
        r3.put(r2);
        r3.put(r4);
        r4.reset().limit(r0);
        return (ByteBuffer) r3.flip();
    }

    public static boolean isAACFormat(int r1) {
        if (r1 != 22) goto L5;
        return true;
    L5:
        if (r1 == 53) goto L11;
        switch(r1) {
            case 35: goto L12;
            case 36: goto L12;
            case 37: goto L12;
            case 38: goto L12;
            case 39: goto L12;
            case 40: goto L12;
            case 41: goto L12;
            case 42: goto L12;
            case 43: goto L12;
            case 44: goto L12;
            case 45: goto L12;
            case 46: goto L12;
            default: goto L7;
        };
    L7:
        return false;
    L12:
        return true;
    L11:
        return true;
    }

    public static long roundown(long r2, long r4) {
        return r2 & (~(r4 - 1));
    }

    public static long roundup(long r2, long r4) {
        long r5 = r4 - 1;
        return (r2 + r5) & (~r5);
    }

    public static ByteBuffer yyAACGenerateHeader(int r4, int r5, int r6) {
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
        if (r4.position() >= r0) goto L13;
        int r9 = r4.getInt();
        r4.limit(r4.position() + r9);     // Catch: IllegalArgumentException -> L10
    L12:
        byte[] r10 = NALU_START_CODE;
        r5.put(r10).put(r4);
        r4.limit(r0);
        r1 = r1 + (r9 + r10.length);
    L10:
        e = move-exception;
        e.printStackTrace();
        goto L12
    L13:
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
        return (ByteBuffer) r2.flip();
    }

    public static ByteBuffer yyH264GetPps(ByteBuffer r4) {
        int r0 = r4.mark().limit();
        r4.position(r4.position() + 10);
        short r1 = r4.getShort();
        r4.position((r4.position() + r1) + 1);
        short r2 = r4.getShort();
        r4.limit(r4.position() + r2);
        byte[] r3 = NALU_START_CODE;
        ByteBuffer r5 = ByteBuffer.allocateDirect(r2 + r3.length);
        r5.put(r3);
        r5.put(r4);
        r4.reset().limit(r0);
        return (ByteBuffer) r5.flip();
    }

    public static ByteBuffer yyH264GetSps(ByteBuffer r4) {
        int r0 = r4.mark().limit();
        r4.position(r4.position() + 10);
        short r1 = r4.getShort();
        r4.limit(r4.position() + r1);
        byte[] r2 = NALU_START_CODE;
        ByteBuffer r3 = ByteBuffer.allocateDirect(r1 + r2.length);
        r3.put(r2);
        r3.put(r4);
        r4.reset().limit(r0);
        return (ByteBuffer) r3.flip();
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
