package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public interface BitrateAdjuster {
    int getAdjustedBitrateBps();

    double getAdjustedFramerateFps();

    void reportEncodedFrame(int r1);

    void setTargets(int r1, double r2);
}
