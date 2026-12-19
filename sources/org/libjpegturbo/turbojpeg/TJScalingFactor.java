package org.libjpegturbo.turbojpeg;

/* JADX INFO: loaded from: classes12.dex */
public class TJScalingFactor {
    private int denom;
    private int num;

    public TJScalingFactor(int r2, int r3) {
        this.num = 1;
        this.denom = 1;
        if (r2 < 1) goto L8;
        if (r3 < 1) goto L8;
        this.num = r2;
        this.denom = r3;
        return;
    L8:
        throw new IllegalArgumentException("Numerator and denominator must be >= 1");
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        if (this != r3) goto L9;
        return true;
    L9:
        if ((r3 instanceof TJScalingFactor) == true) goto L11;
        return false;
    L11:
        return equals((TJScalingFactor) r3);
    }

    public boolean equals(TJScalingFactor r3) {
        if (this.num == r3.num) goto L5;
    L7:
        return false;
    L5:
        if (this.denom != r3.denom) goto L7;
        return true;
    }

    public int getDenom() {
        return this.denom;
    }

    public int getNum() {
        return this.num;
    }

    public int getScaled(int r2) {
        int r3 = r2 * this.num;
        int r0 = this.denom;
        return ((r3 + r0) - 1) / r0;
    }

    public boolean isOne() {
        if (this.num == 1) goto L5;
    L7:
        return false;
    L5:
        if (this.denom != 1) goto L7;
        return true;
    }
}
