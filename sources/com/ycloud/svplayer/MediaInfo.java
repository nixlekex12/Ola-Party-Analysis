package com.ycloud.svplayer;

import java.nio.ByteBuffer;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaInfo {
    public int channels;
    public ByteBuffer data;
    public int dataLen;
    public int height;
    public int planeHeight;
    public int planeSize;
    public int planeWidth;
    public int sampleRate;
    public int samples;
    public int type;
    public int width;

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

    public static boolean isVideo(MediaInfo r1) {
        switch(r1.type) {
            case 1: goto L8;
            case 2: goto L6;
            case 3: goto L6;
            case 4: goto L6;
            case 5: goto L8;
            case 6: goto L6;
            case 7: goto L6;
            case 8: goto L5;
            case 9: goto L6;
            case 10: goto L6;
            default: goto L5;
        };
    L6:
        return true;
    L8:
        return false;
    L5:
        throw new RuntimeException("unknown media type.");
    }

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

    public String toString() {
        if (isVideo(this) == false) goto L7;
        return String.format("type:%s, frameSize:%dx%d, planeSize:%dx%d", new Object[]{MediaConst.FRAME_TYPE_TEXT[this.type], Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.planeWidth), Integer.valueOf(this.planeHeight)});
    L7:
        return String.format("type:%s, sampleRate:%d, samples:%d, channels:%d", new Object[]{MediaConst.FRAME_TYPE_TEXT[this.type], Integer.valueOf(this.sampleRate), Integer.valueOf(this.samples), Integer.valueOf(this.channels)});
    }
}
