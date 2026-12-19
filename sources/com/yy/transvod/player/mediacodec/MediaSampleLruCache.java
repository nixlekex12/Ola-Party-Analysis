package com.yy.transvod.player.mediacodec;

import androidx.collection.f;
import com.yy.transvod.player.common.MediaAllocator;

/* JADX INFO: loaded from: classes10.dex */
public class MediaSampleLruCache extends f<Long, MediaSample> {
    public MediaSampleLruCache(int r1) {
        super(r1);
    }

    /* JADX INFO: renamed from: entryRemoved, reason: avoid collision after fix types in other method */
    protected void entryRemoved2(boolean r1, Long r2, MediaSample r3, MediaSample r4) {
        super.entryRemoved(r1, r2, r3, r4);
        if (r3 == null) goto L7;
        if (r1 == false) goto L8;
        MediaAllocator.getInstance().free(r3);
        return;
    L8:
        return;
    }

    @Override // androidx.collection.f
    protected /* bridge */ /* synthetic */ void entryRemoved(boolean r1, Long r2, MediaSample r3, MediaSample r4) {
        entryRemoved2(r1, r2, r3, r4);
    }
}
