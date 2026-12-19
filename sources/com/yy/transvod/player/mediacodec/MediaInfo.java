package com.yy.transvod.player.mediacodec;

import com.yy.transvod.player.log.TLog;
import java.nio.ByteBuffer;
import java.util.Locale;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
public final class MediaInfo {
    private static final String TAG = "MediaInfo";
    public int channels;
    public ByteBuffer data;
    public int dataLen;
    public int directRenderColorFormat;
    public int height;
    public int planeHeight;
    public int planeSize;
    public int planeWidth;
    public int sampleRate;
    public int samples;
    public int type;
    public int width;

    static {
    }

    private MediaInfo() {
    }

    public static MediaInfo alloc() {
        MediaInfo r0 = new MediaInfo();
        r0.reset();
        return r0;
    }

    public static MediaInfo alloc(int r1, int r2, int r3) {
        MediaInfo r0 = alloc();
        r0.type = r1;
        if (isVideo(r0) == false) goto L5;
        r0.width = r2;
        r0.height = r3;
    L6:
        return r0;
    L5:
        r0.sampleRate = r2;
        r0.channels = r3;
        r0.samples = Segment.SHARE_MINIMUM;
        goto L6
    }

    public static void copyframe(MediaInfo r0, MediaInfo r1, ByteBuffer[] r2) {
        native_copy_frame(r0, r1, r2);
    }

    public static boolean isValid(MediaInfo r1) {
        int r2 = r1.type;
        if (r2 > 0) goto L5;
    L7:
        return false;
    L5:
        if (r2 > 12) goto L7;
        return true;
    }

    public static boolean isVideo(MediaInfo r3) {
        switch(r3.type) {
            case 1: goto L8;
            case 2: goto L6;
            case 3: goto L6;
            case 4: goto L6;
            case 5: goto L8;
            case 6: goto L6;
            case 7: goto L6;
            case 8: goto L6;
            case 9: goto L4;
            case 10: goto L6;
            case 11: goto L6;
            case 12: goto L6;
            default: goto L4;
        };
    L4:
        TLog.error(TAG, "mediainfo type = " + r3.type);
        throw new RuntimeException("unknown media type.");
    L6:
        return true;
    L8:
        return false;
    }

    private static void java_copy_frame(MediaInfo r11, MediaInfo r12, ByteBuffer[] r13) {
        int r0 = r11.data.mark().limit();
        int r1 = r11.data.position();
        int r2 = r11.type;
        int r4 = 0;
        if (r2 != 2) goto L21;
        int r3 = r11.planeWidth;
        int r14 = r12.planeWidth;
        if (r3 >= r14) goto L16;
        int r6 = r11.height;
        r13[0].clear();
        int r7 = 0;
    L7:
        if (r7 >= r6) goto L9;
        r1 = r1 + r3;
        r11.data.limit(r1);
        int r8 = r13[0].position();
        r13[0].put(r11.data);
        r13[0].position(r8 + r14);
        r7 = r7 + 1;
        goto L7
    L9:
        r13[0].flip();
        int r9 = r6 >> 1;
        int r5 = r3 >> 1;
        int r15 = r14 >> 1;
        r13[1].clear();
        int r10 = 0;
    L10:
        if (r10 >= r9) goto L12;
        r1 = r1 + r5;
        r11.data.limit(r1);
        int r16 = r13[1].position();
        r13[1].put(r11.data);
        r13[1].position(r16 + r15);
        r10 = r10 + 1;
        goto L10
    L12:
        r13[1].flip();
        r13[2].clear();
    L13:
        if (r4 >= r9) goto L15;
        r1 = r1 + r5;
        r11.data.limit(r1);
        int r17 = r13[2].position();
        r13[2].put(r11.data);
        r13[2].position(r17 + r15);
        r4 = r4 + 1;
        goto L13
    L15:
        ByteBuffer r18 = r13[2];
    L19:
        r18.flip();
    L33:
        r11.data.reset().limit(r0);
        return;
    L16:
        if (r3 != r14) goto L33;
        r11.data.limit(r11.planeSize + r1);
        r13[0].clear();
        r13[0].put(r11.data).flip();
        int r19 = r11.planeSize;
        int r20 = r1 + r19;
        r11.data.limit((r19 >> 2) + r20);
        r13[1].clear();
        r13[1].put(r11.data).flip();
        int r110 = r11.planeSize;
        int r21 = r20 + (r110 >> 2);
        r11.data.limit(r21 + (r110 >> 2));
        r13[2].clear();
        ByteBuffer r111 = r13[2];
    L18:
        r18 = r111.put(r11.data);
        goto L19
    L21:
        if (r2 != 3) goto L33;
        int r22 = r11.planeWidth;
        int r112 = r12.planeWidth;
        if (r22 >= r112) goto L31;
        int r23 = r11.height;
        r13[0].clear();
        int r24 = 0;
    L25:
        if (r24 >= r23) goto L27;
        r1 = r1 + r22;
        r11.data.limit(r1);
        int r25 = r13[0].position();
        r13[0].put(r11.data);
        r13[0].position(r25 + r112);
        r24 = r24 + 1;
        goto L25
    L27:
        r13[0].flip();
        int r26 = r23 >> 1;
        r13[1].clear();
    L28:
        if (r4 >= r26) goto L30;
        r1 = r1 + r22;
        r11.data.limit(r1);
        int r27 = r13[1].position();
        r13[1].put(r11.data);
        r13[1].position(r27 + r112);
        r4 = r4 + 1;
        goto L28
    L30:
        r18 = r13[1];
        goto L19
    L31:
        if (r22 != r112) goto L33;
        r11.data.limit(r11.planeSize + r1);
        r13[0].clear();
        r13[0].put(r11.data).flip();
        int r113 = r11.planeSize;
        r11.data.limit((r1 + r113) + (r113 >> 1));
        r13[1].clear();
        r111 = r13[1];
        goto L18
    }

    private static native void native_copy_frame(MediaInfo r0, MediaInfo r1, ByteBuffer[] r2);

    public MediaInfo copy(MediaInfo r4) {
        if (isVideo(r4) == false) goto L17;
        this.type = r4.type;
        this.width = r4.width;
        this.height = r4.height;
        int r0 = r4.planeWidth;
        int r1 = r4.width;
        if (r0 > r1) goto L8;
        r0 = r1;
    L8:
        this.planeWidth = r0;
        int r2 = r4.planeHeight;
        int r3 = r4.height;
        if (r2 > r3) goto L12;
        r2 = r3;
    L12:
        this.planeHeight = r2;
        int r5 = r4.planeSize;
        if (r5 > 0) goto L16;
        r5 = r0 * r2;
    L16:
        this.planeSize = r5;
    L18:
        this.dataLen = r4.dataLen;
        return this;
    L17:
        this.type = r4.type;
        this.sampleRate = r4.sampleRate;
        this.samples = r4.samples;
        this.channels = r4.channels;
        goto L18
    }

    public boolean isChanged(MediaInfo r5) {
        int r0 = this.type;
        if (r0 == 0) goto L8;
        if (r5.type == r0) goto L8;
        return true;
    L8:
        if (isVideo(r5) == false) goto L21;
        if (this.width == r5.width) goto L12;
        return true;
    L12:
        if (this.height == r5.height) goto L14;
        return true;
    L14:
        if (this.planeWidth == r5.planeWidth) goto L16;
        return true;
    L16:
        if (this.planeHeight != r5.planeHeight) goto L30;
        return false;
    L30:
        return true;
    L21:
        if (this.sampleRate == r5.sampleRate) goto L23;
        return true;
    L23:
        if (r5.channels != this.channels) goto L32;
        return false;
    L32:
        return true;
    }

    public boolean isValid() {
        return isValid(this);
    }

    public boolean isVideo() {
        return isVideo(this);
    }

    public MediaInfo reset() {
        this.type = 0;
        this.height = 0;
        this.width = 0;
        this.planeHeight = 0;
        this.planeWidth = 0;
        this.sampleRate = 0;
        this.channels = 0;
        this.samples = 0;
        this.dataLen = 0;
        this.planeSize = 0;
        this.data = null;
        return this;
    }

    public final String toString() {
        if (isVideo(this) == false) goto L7;
        return String.format(Locale.CHINA, "type:%s, frameSize:%dx%d, planeSize:%dx%d", new Object[]{MediaConst.FRAME_TYPE_TEXT[this.type], Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.planeWidth), Integer.valueOf(this.planeHeight)});
    L7:
        return String.format(Locale.CHINA, "type:%s, sampleRate:%d, samples:%d, channels:%d", new Object[]{MediaConst.FRAME_TYPE_TEXT[this.type], Integer.valueOf(this.sampleRate), Integer.valueOf(this.samples), Integer.valueOf(this.channels)});
    }
}
