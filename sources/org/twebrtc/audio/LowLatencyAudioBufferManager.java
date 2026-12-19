package org.twebrtc.audio;

import android.media.AudioTrack;
import android.os.Build;
import org.twebrtc.Logging;

/* JADX INFO: loaded from: classes12.dex */
public class LowLatencyAudioBufferManager {
    public int bufferIncreaseCounter;
    public boolean keepLoweringBufferSize;
    public int prevUnderrunCount;
    public int ticksUntilNextDecrease;

    public LowLatencyAudioBufferManager() {
        this.prevUnderrunCount = 0;
        this.ticksUntilNextDecrease = 10;
        this.keepLoweringBufferSize = true;
        this.bufferIncreaseCounter = 0;
    }

    public void maybeAdjustBufferSize(AudioTrack r9) {
        if (Build.VERSION.SDK_INT < 26) goto L18;
        int r0 = a.a(r9);
        if (r0 <= this.prevUnderrunCount) goto L12;
        if (this.bufferIncreaseCounter >= 5) goto L9;
        int r1 = b.a(r9);
        int r5 = (r9.getPlaybackRate() / 100) + r1;
        Logging.d("LowLatencyAudioBufferManager", "Underrun detected! Increasing AudioTrack buffer size from " + r1 + " to " + r5);
        c.a(r9, r5);
        this.bufferIncreaseCounter = this.bufferIncreaseCounter + 1;
    L9:
        this.keepLoweringBufferSize = false;
        this.prevUnderrunCount = r0;
    L10:
        this.ticksUntilNextDecrease = 10;
        return;
    L12:
        if (this.keepLoweringBufferSize == false) goto L20;
        int r2 = this.ticksUntilNextDecrease - 1;
        this.ticksUntilNextDecrease = r2;
        if (r2 > 0) goto L21;
        int r3 = r9.getPlaybackRate() / 100;
        int r4 = b.a(r9);
        int r6 = Math.max(r3, r4 - r3);
        if (r6 == r4) goto L10;
        Logging.d("LowLatencyAudioBufferManager", "Lowering AudioTrack buffer size from " + r4 + " to " + r6);
        c.a(r9, r6);
        goto L10
    L21:
        return;
    L20:
        return;
    }
}
