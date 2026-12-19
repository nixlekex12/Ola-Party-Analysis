package com.huawei.hms.common.size;

import com.huawei.hms.common.internal.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class Size {
    private final int height;
    private final int width;

    public Size(int r1, int r2) {
        this.width = r1;
        this.height = r2;
    }

    public static Size parseSize(String r3) {
        int r0 = r3.indexOf("x");     // Catch: Exception -> L7
        if (r0 >= 0) goto L5;
        r0 = r3.indexOf("*");     // Catch: Exception -> L7
    L5:
        return new Size(Integer.parseInt(r3.substring(0, r0)), Integer.parseInt(r3.substring(r0 + 1)));
    L8:
        throw new IllegalArgumentException("Size parses failed");
    }

    public final boolean equals(Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this != r5) goto L9;
        return true;
    L9:
        if ((r5 instanceof Size) == false) goto L16;
        Size r6 = (Size) r5;
        if (this.width == r6.width) goto L13;
        return false;
    L13:
        if (this.height != r6.height) goto L18;
        return true;
    L18:
        return false;
    L16:
        return false;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(getWidth()), Integer.valueOf(getHeight())});
    }

    public final String toString() {
        return "Width is " + this.width + " Height is " + this.height;
    }
}
