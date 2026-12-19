package com.ycloud.svplayer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class FrameInfo {
    int bufferIndex;
    ByteBuffer data;
    public boolean drawWithTwoSurface;
    boolean endOfStream;
    public boolean needDrawImage;
    public long presentationTimeUs;
    boolean representationChanged;
    public long unityPtsUs;

    public FrameInfo() {
        clear();
    }

    public void assign(FrameInfo r3) {
        this.data = r3.data;
        this.presentationTimeUs = r3.presentationTimeUs;
        this.unityPtsUs = r3.unityPtsUs;
        this.needDrawImage = r3.needDrawImage;
        this.drawWithTwoSurface = r3.drawWithTwoSurface;
        this.representationChanged = r3.representationChanged;
        this.endOfStream = r3.endOfStream;
    }

    public void clear() {
        this.bufferIndex = -1;
        this.data = null;
        this.presentationTimeUs = -1;
        this.endOfStream = false;
        this.representationChanged = false;
    }

    public String toString() {
        return "FrameInfo{bufferIndex=" + this.bufferIndex + ", data=" + this.data + ", presentationTimeUs=" + this.presentationTimeUs + ", endOfStream=" + this.endOfStream + ", representationChanged=" + this.representationChanged + '}';
    }
}
