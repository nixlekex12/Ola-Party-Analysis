package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class Size {
    public int height;
    public int width;

    public Size(int r1, int r2) {
        this.width = r1;
        this.height = r2;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof Size) == true) goto L5;
        return false;
    L5:
        Size r5 = (Size) r4;
        if (this.width == r5.width) goto L8;
        return false;
    L8:
        if (this.height != r5.height) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        return ((this.width * 65537) + 1) + this.height;
    }

    public String toString() {
        return this.width + "x" + this.height;
    }
}
