package com.yy.videoplayer;

import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class VideoPlayer {
    private static VideoPlayer b;
    private HashMap<Long, d> a;

    public static final enum VideoPlayerInfoEnum extends Enum<VideoPlayerInfoEnum> {
        private static final /* synthetic */ VideoPlayerInfoEnum[] $VALUES = null;
        public static final VideoPlayerInfoEnum BITRATE = null;
        public static final VideoPlayerInfoEnum BIT_DEPTH = null;
        public static final VideoPlayerInfoEnum DECODERTYPE = null;
        public static final VideoPlayerInfoEnum DECODE_FRAME = null;
        public static final VideoPlayerInfoEnum FRAME = null;
        public static final VideoPlayerInfoEnum RENDER_RENDTYPE = null;
        public static final VideoPlayerInfoEnum RESOLUTION = null;

        static {
            VideoPlayerInfoEnum r0 = new VideoPlayerInfoEnum("RESOLUTION", 0);
            RESOLUTION = r0;
            VideoPlayerInfoEnum r1 = new VideoPlayerInfoEnum("FRAME", 1);
            FRAME = r1;
            VideoPlayerInfoEnum r3 = new VideoPlayerInfoEnum("BITRATE", 2);
            BITRATE = r3;
            VideoPlayerInfoEnum r5 = new VideoPlayerInfoEnum("DECODERTYPE", 3);
            DECODERTYPE = r5;
            VideoPlayerInfoEnum r7 = new VideoPlayerInfoEnum("DECODE_FRAME", 4);
            DECODE_FRAME = r7;
            VideoPlayerInfoEnum r9 = new VideoPlayerInfoEnum("BIT_DEPTH", 5);
            BIT_DEPTH = r9;
            VideoPlayerInfoEnum r11 = new VideoPlayerInfoEnum("RENDER_RENDTYPE", 6);
            RENDER_RENDTYPE = r11;
            $VALUES = new VideoPlayerInfoEnum[]{r0, r1, r3, r5, r7, r9, r11};
        }

        private VideoPlayerInfoEnum(String r1, int r2) {
            super(r1, r2);
        }

        public static VideoPlayerInfoEnum valueOf(String r1) {
            return (VideoPlayerInfoEnum) Enum.valueOf(VideoPlayerInfoEnum.class, r1);
        }

        public static VideoPlayerInfoEnum[] values() {
            return (VideoPlayerInfoEnum[]) $VALUES.clone();
        }
    }

    private VideoPlayer() {
        this.a = new HashMap();
    }

    public static VideoPlayer c() {
        if (b != null) goto L6;
        b = new VideoPlayer();
    L6:
        return b;
    }

    public void a(long r2) {
        this.a.remove(Long.valueOf(r2));
    }

    @Nullable
    public String b(long r2) {
        d r3 = this.a.get(Long.valueOf(r2));
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.i;
    }

    public long d(long r4, VideoPlayerInfoEnum r6) {
        d r5 = this.a.get(Long.valueOf(r4));
        if (r5 != null) goto L6;
        return -1;
    L6:
        if (VideoPlayerInfoEnum.FRAME.ordinal() != r6.ordinal()) goto L10;
        int r7 = r5.a;
    L27:
        return r7;
    L10:
        if (VideoPlayerInfoEnum.RESOLUTION.ordinal() != r6.ordinal()) goto L13;
        return r5.d | (r5.c << 16);
    L13:
        if (VideoPlayerInfoEnum.BITRATE.ordinal() != r6.ordinal()) goto L16;
        return r5.e;
    L16:
        if (VideoPlayerInfoEnum.DECODERTYPE.ordinal() != r6.ordinal()) goto L19;
        return r5.f;
    L19:
        if (VideoPlayerInfoEnum.DECODE_FRAME.ordinal() != r6.ordinal()) goto L22;
        r7 = r5.b;
        goto L27
    L22:
        if (VideoPlayerInfoEnum.BIT_DEPTH.ordinal() != r6.ordinal()) goto L25;
        r7 = r5.g;
        goto L27
    L25:
        if (VideoPlayerInfoEnum.RENDER_RENDTYPE.ordinal() != r6.ordinal()) goto L31;
        r7 = r5.h;
        goto L27
    L31:
        return -1;
    }

    public void e(long r18, int r20, int r21, int r22, int r23, int r24, int r25, int r26, int r27) {
        d r1 = this.a.get(Long.valueOf(r18));
        if (r1 != null) goto L6;
        r1 = new d(r20, r21, r22, r23, r24, r25);
    L6:
        if (r21 == (-1)) goto L8;
        r1.d = r21;
    L8:
        if (r20 == (-1)) goto L10;
        r1.c = r20;
    L10:
        if (r22 == (-1)) goto L12;
        r1.a = r22;
    L12:
        if (r23 == (-1)) goto L14;
        r1.b = r23;
    L14:
        if (r24 == (-1)) goto L16;
        r1.e = r24;
    L16:
        if (r25 == (-1)) goto L18;
        r1.f = r25;
    L18:
        if (r26 == (-1)) goto L20;
        r1.g = r26;
    L20:
        if (r27 == (-1)) goto L22;
        r1.h = r27;
    L22:
        this.a.put(Long.valueOf(r18), r1);
    }

    public void f(long r2, String r4) {
        d r3 = this.a.get(Long.valueOf(r2));
        if (r3 != null) goto L5;
        return;
    L5:
        r3.i = r4;
    }
}
