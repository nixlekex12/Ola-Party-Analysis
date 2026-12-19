package com.ycloud.audio;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class i extends FingerMagicAudioPlayer {
    private boolean v;

    public i(int r1) {
        super(r1);
    }

    @Override // com.ycloud.audio.f
    public boolean d(long r1) {
        if (this.s == FingerMagicAudioPlayer.PLAY_STATE.PLAY_STATE_PLAYING) goto L5;
    L7:
        return false;
    L5:
        if (Float.compare(this.a, 0.0f) == 0) goto L7;
        return true;
    }

    @Override // com.ycloud.audio.FingerMagicAudioPlayer, com.ycloud.audio.f
    public int f(byte[] r1, int r2, long r3) {
        int r4 = super.f(r1, r2, r3);
        if (this.v == false) goto L6;
        if (r4 <= 0) goto L6;
        Arrays.fill(r1, (byte) 0);
    L6:
        return r4;
    }

    @Override // com.ycloud.audio.f
    public void i(boolean r1) {
        this.v = r1;
    }
}
