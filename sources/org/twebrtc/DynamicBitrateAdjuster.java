package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class DynamicBitrateAdjuster extends BaseBitrateAdjuster {
    public int bitrateAdjustmentScaleExp;
    public double deviationBytes;
    public double timeSinceLastAdjustmentMs;

    public DynamicBitrateAdjuster() {
    }

    private double getBitrateAdjustmentScale() {
        return Math.pow(4.0d, ((double) this.bitrateAdjustmentScaleExp) / 20.0d);
    }

    @Override // org.twebrtc.BaseBitrateAdjuster, org.twebrtc.BitrateAdjuster
    public int getAdjustedBitrateBps() {
        return (int) (((double) this.targetBitrateBps) * getBitrateAdjustmentScale());
    }

    @Override // org.twebrtc.BaseBitrateAdjuster, org.twebrtc.BitrateAdjuster
    public void reportEncodedFrame(int r13) {
        double r0 = this.targetFramerateFps;
        if (r0 != 0.0d) goto L5;
        return;
    L5:
        double r4 = ((double) this.targetBitrateBps) / 8.0d;
        double r10 = (r13 - (r4 / r0)) + this.deviationBytes;
        this.deviationBytes = r10;
        this.timeSinceLastAdjustmentMs = (1000.0d / r0) + this.timeSinceLastAdjustmentMs;
        double r1 = 3.0d * r4;
        double r6 = Math.min(r10, r1);
        this.deviationBytes = r6;
        double r2 = Math.max(r6, -r1);
        this.deviationBytes = r2;
        if (this.timeSinceLastAdjustmentMs > 3000.0d) goto L9;
        return;
    L9:
        if (r2 <= r4) goto L11;
        int r3 = this.bitrateAdjustmentScaleExp - ((int) ((r2 / r4) + 0.5d));
        this.bitrateAdjustmentScaleExp = r3;
        this.bitrateAdjustmentScaleExp = Math.max(r3, -20);
        this.deviationBytes = r4;
    L14:
        this.timeSinceLastAdjustmentMs = 0.0d;
        return;
    L11:
        double r8 = -r4;
        if (r2 >= r8) goto L14;
        int r5 = this.bitrateAdjustmentScaleExp + ((int) (((-r2) / r4) + 0.5d));
        this.bitrateAdjustmentScaleExp = r5;
        this.bitrateAdjustmentScaleExp = Math.min(r5, 20);
        this.deviationBytes = r8;
        goto L14
    }

    @Override // org.twebrtc.BaseBitrateAdjuster, org.twebrtc.BitrateAdjuster
    public void setTargets(int r6, double r7) {
        int r0 = this.targetBitrateBps;
        if (r0 <= 0) goto L6;
        if (r6 >= r0) goto L6;
        this.deviationBytes = (this.deviationBytes * ((double) r6)) / ((double) r0);
    L6:
        super.setTargets(r6, r7);
    }
}
