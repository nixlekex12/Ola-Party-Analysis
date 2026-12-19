package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class BaseBitrateAdjuster implements BitrateAdjuster {
    public int targetBitrateBps;
    public double targetFramerateFps;

    public BaseBitrateAdjuster() {
    }

    @Override // org.twebrtc.BitrateAdjuster
    public int getAdjustedBitrateBps() {
        return this.targetBitrateBps;
    }

    @Override // org.twebrtc.BitrateAdjuster
    public double getAdjustedFramerateFps() {
        return this.targetFramerateFps;
    }

    @Override // org.twebrtc.BitrateAdjuster
    public void reportEncodedFrame(int r1) {
    }

    @Override // org.twebrtc.BitrateAdjuster
    public void setTargets(int r1, double r2) {
        this.targetBitrateBps = r1;
        this.targetFramerateFps = r2;
    }
}
