package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class FramerateBitrateAdjuster extends BaseBitrateAdjuster {
    public FramerateBitrateAdjuster() {
    }

    @Override // org.twebrtc.BaseBitrateAdjuster, org.twebrtc.BitrateAdjuster
    public void setTargets(int r3, double r4) {
        this.targetFramerateFps = 30.0d;
        this.targetBitrateBps = (int) (((double) (r3 * 30)) / r4);
    }
}
