package com.ycloud.svplayer;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public class MediaCodecWrapper implements ICodec {
    private final MediaCodec mCodec;

    public MediaCodecWrapper(String r1) throws IOException {
        this.mCodec = MediaCodec.createDecoderByType(r1);
    }

    @Override // com.ycloud.svplayer.ICodec
    public void configure(MediaFormat r2, Surface r3, MediaCrypto r4, int r5) {
        this.mCodec.configure(r2, r3, r4, r5);
    }

    @Override // com.ycloud.svplayer.ICodec
    public int dequeueInputBuffer(long r2) {
        return this.mCodec.dequeueInputBuffer(r2);
    }

    @Override // com.ycloud.svplayer.ICodec
    public int dequeueOutputBuffer(MediaCodec.BufferInfo r2, long r3) {
        return this.mCodec.dequeueOutputBuffer(r2, r3);
    }

    @Override // com.ycloud.svplayer.ICodec
    public void flush() {
        this.mCodec.flush();
    }

    @Override // com.ycloud.svplayer.ICodec
    @TargetApi(21)
    public MediaCodecInfo getCodecInfo() {
        return this.mCodec.getCodecInfo();
    }

    @Override // com.ycloud.svplayer.ICodec
    @TargetApi(21)
    public ByteBuffer getInputBuffer(int r2) {
        return this.mCodec.getInputBuffer(r2);
    }

    @Override // com.ycloud.svplayer.ICodec
    public ByteBuffer[] getInputBuffers() {
        return this.mCodec.getInputBuffers();
    }

    @Override // com.ycloud.svplayer.ICodec
    @TargetApi(18)
    public String getName() {
        return this.mCodec.getName();
    }

    @Override // com.ycloud.svplayer.ICodec
    @TargetApi(21)
    public ByteBuffer getOutputBuffer(int r2) {
        return this.mCodec.getOutputBuffer(r2);
    }

    @Override // com.ycloud.svplayer.ICodec
    public ByteBuffer[] getOutputBuffers() {
        return this.mCodec.getOutputBuffers();
    }

    @Override // com.ycloud.svplayer.ICodec
    public MediaFormat getOutputFormat() {
        return this.mCodec.getOutputFormat();
    }

    @Override // com.ycloud.svplayer.ICodec
    public void queueInputBuffer(int r8, int r9, int r10, long r11, int r13) {
        this.mCodec.queueInputBuffer(r8, r9, r10, r11, r13);
    }

    @Override // com.ycloud.svplayer.ICodec
    public void release() {
        this.mCodec.release();
    }

    @Override // com.ycloud.svplayer.ICodec
    public void releaseOutputBuffer(int r2, boolean r3) {
        this.mCodec.releaseOutputBuffer(r2, r3);
    }

    @Override // com.ycloud.svplayer.ICodec
    @TargetApi(21)
    public void reset() {
        this.mCodec.reset();
    }

    @Override // com.ycloud.svplayer.ICodec
    public void start() {
        this.mCodec.start();
    }

    @Override // com.ycloud.svplayer.ICodec
    public void stop() {
        this.mCodec.stop();
    }
}
