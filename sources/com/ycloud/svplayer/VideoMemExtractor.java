package com.ycloud.svplayer;

import android.media.MediaFormat;
import com.ycloud.datamanager.b;
import com.ycloud.datamanager.d;
import com.ycloud.toolbox.log.c;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class VideoMemExtractor implements MemExtractor {
    private b mDataManager;
    private int mUseType;

    public VideoMemExtractor() {
        this.mUseType = 1;
        this.mDataManager = b.q();
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public boolean advance() {
        if (this.mUseType != 0) goto L7;
        return this.mDataManager.b();
    L7:
        return this.mDataManager.a();
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public long getCachedDuration() {
        return this.mDataManager.h();
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public int getSampleFlags() {
        if (this.mUseType != 0) goto L7;
        return this.mDataManager.m();
    L7:
        return this.mDataManager.l();
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public long getSampleTime() {
        if (this.mUseType != 0) goto L7;
        return this.mDataManager.o();
    L7:
        return this.mDataManager.n();
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public int getSampleTrackIndex() {
        return 0;
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public MediaFormat getTrackFormat(int r1) {
        return this.mDataManager.p();
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public int readSampleData(ByteBuffer r4, int r5) {
        if (this.mUseType != 0) goto L5;
        d r0 = this.mDataManager.u();
    L7:
        if (r0 != null) goto L9;
        return -1;
    L9:
        r4.clear();
        r4.position(r5);
        r4.put(r0.a.array());     // Catch: Exception -> L13
        return r0.c;
    L13:
        e = move-exception;
        c.e(this, "readSampleData offset:" + r5 + ", ex:" + e.getMessage());
        return -1;
    L5:
        r0 = this.mDataManager.t();
        goto L7
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public void seekTo(long r2, int r4) {
        if (this.mUseType != 0) goto L5;
        this.mDataManager.x(r2, r4);
        return;
    L5:
        this.mDataManager.w(r2, r4);
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public void selectTrack(int r1) {
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public void setUseType(int r1) {
        this.mUseType = r1;
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public void unselectTrack(int r1) {
    }
}
