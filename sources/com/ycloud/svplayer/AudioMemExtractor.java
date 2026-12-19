package com.ycloud.svplayer;

import android.media.MediaFormat;
import com.ycloud.datamanager.a;
import com.ycloud.datamanager.c;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class AudioMemExtractor implements MemExtractor {
    private a mDataManager;
    private int mUseType;

    public AudioMemExtractor() {
        this.mUseType = 1;
        this.mDataManager = a.n();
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
        return this.mDataManager.k();
    L7:
        return this.mDataManager.j();
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public long getSampleTime() {
        if (this.mUseType != 0) goto L7;
        return this.mDataManager.m();
    L7:
        return this.mDataManager.l();
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public int getSampleTrackIndex() {
        return 0;
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public MediaFormat getTrackFormat(int r1) {
        return this.mDataManager.g();
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public int readSampleData(ByteBuffer r2, int r3) {
        if (this.mUseType != 0) goto L5;
        c r0 = this.mDataManager.r();
    L6:
        if (r0 != null) goto L9;
        return -1;
    L9:
        r2.clear();
        r2.position(r3);
        r2.put(r0.a.array());
        return r0.c;
    L5:
        r0 = this.mDataManager.q();
        goto L6
    }

    @Override // com.ycloud.svplayer.MemExtractor
    public void seekTo(long r2, int r4) {
        if (this.mUseType != 0) goto L5;
        this.mDataManager.u(r2, r4);
        return;
    L5:
        this.mDataManager.t(r2, r4);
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
