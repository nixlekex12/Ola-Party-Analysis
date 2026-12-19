package com.ycloud.svplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.net.Uri;
import com.ycloud.common.d;
import com.ycloud.toolbox.log.c;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public class MediaExtractor {
    private boolean bStoreDataInMemory;
    protected android.media.MediaExtractor mApiExtractor;
    private int mMediaType;
    private MemExtractor mMemExtractor;
    private int mUseType;

    public MediaExtractor(int r2) {
        this.bStoreDataInMemory = d.d().w();
        this.mMediaType = 0;
        this.mUseType = 1;
        this.mMemExtractor = null;
        renewExtractor(r2);
    }

    public boolean advance() {
        if (this.bStoreDataInMemory == true) goto L11;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L9;
        return false;
    L9:
        return r0.advance();
    L11:
        return this.mMemExtractor.advance();
    }

    public long getCachedDuration() {
        if (this.bStoreDataInMemory == true) goto L11;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L9;
        return -1;
    L9:
        return r0.getCachedDuration();
    L11:
        return this.mMemExtractor.getCachedDuration();
    }

    @TargetApi(18)
    public Map<UUID, byte[]> getPsshInfo() {
        if (this.bStoreDataInMemory == true) goto L9;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L8;
        return null;
    L8:
        return r0.getPsshInfo();
    L9:
        return null;
    }

    public boolean getSampleCryptoInfo(MediaCodec.CryptoInfo r3) {
        if (this.bStoreDataInMemory == true) goto L9;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L8;
        return false;
    L8:
        return r0.getSampleCryptoInfo(r3);
    L9:
        return false;
    }

    public int getSampleFlags() {
        if (this.bStoreDataInMemory == true) goto L11;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L9;
        return -1;
    L9:
        return r0.getSampleFlags();
    L11:
        return this.mMemExtractor.getSampleFlags();
    }

    public long getSampleTime() {
        if (this.bStoreDataInMemory == true) goto L11;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L9;
        return -1;
    L9:
        return r0.getSampleTime();
    L11:
        return this.mMemExtractor.getSampleTime();
    }

    public int getSampleTrackIndex() {
        if (this.bStoreDataInMemory == true) goto L11;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L9;
        return -1;
    L9:
        return r0.getSampleTrackIndex();
    L11:
        return this.mMemExtractor.getSampleTrackIndex();
    }

    public int getTrackCount() {
        if (this.bStoreDataInMemory == true) goto L10;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L9;
        return -1;
    L9:
        return r0.getTrackCount();
    L10:
        return 1;
    }

    public MediaFormat getTrackFormat(int r4) {
        MediaFormat r0 = null;
    L11:
        e = move-exception;
        c.l("MediaExtractor", "getTrackFormat IllegalArgumentException:" + e.getMessage());
    L13:
        if (r0 != null) goto L15;
    L21:
        return r0;
    L15:
        if (r0.getString("mime").startsWith("video/") == false) goto L21;
        if (r0.containsKey("width") == false) goto L21;
        if (r0.containsKey("height") == false) goto L21;
        r0.setFloat("mpx-dar", r0.getInteger("width") / r0.getInteger("height"));
        goto L21
    L4:
        if (this.bStoreDataInMemory == true) goto L9;
        android.media.MediaExtractor r1 = this.mApiExtractor;     // Catch: IllegalArgumentException -> L11
        if (r1 != null) goto L8;
        return null;
    L8:
        MediaFormat r5 = r1.getTrackFormat(r4);     // Catch: IllegalArgumentException -> L11
    L10:
        r0 = r5;
        goto L13
    L9:
        r5 = this.mMemExtractor.getTrackFormat(r4);     // Catch: IllegalArgumentException -> L11
        goto L10
    }

    @TargetApi(16)
    public int getTrackIndex(String r4) {
        int r0 = 0;
    L4:
        if (r0 >= getTrackCount()) goto L9;
        MediaFormat r1 = getTrackFormat(r0);
        c.j(this, r1.toString());
        if (r1.getString("mime").startsWith(r4) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    public int getType() {
        return this.mMediaType;
    }

    public boolean hasCacheReachedEndOfStream() {
        if (this.bStoreDataInMemory == true) goto L9;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L8;
        return false;
    L8:
        return r0.hasCacheReachedEndOfStream();
    L9:
        return false;
    }

    public boolean hasTrackFormatChanged() {
        return false;
    }

    public int readSampleData(ByteBuffer r2, int r3) {
        if (this.bStoreDataInMemory == true) goto L11;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L9;
        return -1;
    L9:
        return r0.readSampleData(r2, r3);
    L11:
        return this.mMemExtractor.readSampleData(r2, r3);
    }

    public void release() {
        if (this.bStoreDataInMemory == true) goto L8;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L7;
        return;
    L7:
        r0.release();
        return;
    L8:
        this.mMemExtractor.seekTo(0, 0);
        this.mMemExtractor = null;
    }

    protected void renewExtractor(int r3) {
        this.mMediaType = r3;
        if (r3 != 3) goto L5;
        this.bStoreDataInMemory = false;
    L5:
        c.l("MediaExtractor", "renewExtractor mediatype:" + r3 + ",bStoreDataInMemory:" + this.bStoreDataInMemory);
        if (this.bStoreDataInMemory == true) goto L8;
        android.media.MediaExtractor r4 = this.mApiExtractor;
        if (r4 == null) goto L15;
        r4.release();
    L15:
        this.mApiExtractor = new android.media.MediaExtractor();
        return;
    L8:
        if (this.mMediaType != 0) goto L10;
        MemExtractor r5 = new VideoMemExtractor();
    L11:
        this.mMemExtractor = r5;
        return;
    L10:
        r5 = new AudioMemExtractor();
        goto L11
    }

    public void seekTo(long r2, int r4) {
        if (this.bStoreDataInMemory == true) goto L8;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L7;
        return;
    L7:
        r0.seekTo(r2, r4);
        return;
    L8:
        this.mMemExtractor.seekTo(r2, r4);
    }

    public void selectTrack(int r2) {
        if (this.bStoreDataInMemory == true) goto L9;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L7;
        return;
    L7:
        r0.selectTrack(r2);
        return;
    }

    public final void setDataSource(Context r2, Uri r3, Map<String, String> r4) throws IOException {
        if (this.bStoreDataInMemory == true) goto L9;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L7;
        return;
    L7:
        r0.setDataSource(r2, r3, r4);
        return;
    }

    public final void setDataSource(FileDescriptor r2) throws IOException {
        if (this.bStoreDataInMemory == true) goto L9;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L7;
        return;
    L7:
        r0.setDataSource(r2);
        return;
    }

    public final void setDataSource(FileDescriptor r8, long r9, long r11) throws IOException {
        if (this.bStoreDataInMemory == true) goto L9;
        android.media.MediaExtractor r1 = this.mApiExtractor;
        if (r1 != null) goto L7;
        return;
    L7:
        r1.setDataSource(r8, r9, r11);
        return;
    }

    public final void setDataSource(String r2) throws IOException {
        if (this.bStoreDataInMemory == true) goto L9;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L7;
        return;
    L7:
        r0.setDataSource(r2);
        return;
    }

    public final void setDataSource(String r2, Map<String, String> r3) throws IOException {
        if (this.bStoreDataInMemory == true) goto L9;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L7;
        return;
    L7:
        r0.setDataSource(r2, r3);
        return;
    }

    public void setUseType(int r2) {
        MemExtractor r0 = this.mMemExtractor;
        if (r0 == null) goto L6;
        r0.setUseType(r2);
        return;
    }

    public void unselectTrack(int r2) {
        if (this.bStoreDataInMemory == true) goto L9;
        android.media.MediaExtractor r0 = this.mApiExtractor;
        if (r0 != null) goto L7;
        return;
    L7:
        r0.unselectTrack(r2);
        return;
    }

    public int videoChangedType() {
        return -1;
    }
}
