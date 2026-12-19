package com.tradplus.ads.common.event;

import com.tradplus.ads.common.Preconditions;
import java.util.LinkedHashMap;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class EventSampler {
    private Random mRandom;
    private LinkedHashMap<String, Boolean> mSampleDecisionsCache;

    public EventSampler() {
        this(new Random());
    }

    public EventSampler(Random r4) {
        this.mRandom = r4;
        final int r0 = 135;
        final float r1 = 0.75f;
        final boolean r2 = true;
        this.mSampleDecisionsCache = new AnonymousClass1(this, r0, r1, r2);
    }

    int getCacheSize() {
        return this.mSampleDecisionsCache.size();
    }

    boolean sample(BaseEvent r8) {
        Preconditions.checkNotNull(r8);
        String r0 = r8.getRequestId();
        boolean r1 = true;
        if (r0 == null) goto L5;
        Boolean r3 = this.mSampleDecisionsCache.get(r0);
        if (r3 == null) goto L14;
        return r3.booleanValue();
    L14:
        if (this.mRandom.nextDouble() < r8.getSamplingRate()) goto L17;
        r1 = false;
    L17:
        this.mSampleDecisionsCache.put(r0, Boolean.valueOf(r1));
        return r1;
    L5:
        if (this.mRandom.nextDouble() < r8.getSamplingRate()) goto L19;
        return false;
    L19:
        return true;
    }
}
