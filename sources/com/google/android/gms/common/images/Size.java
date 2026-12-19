package com.google.android.gms.common.images;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class Size {
    private final int zaa;
    private final int zab;

    public Size(int r1, int r2) {
        this.zaa = r1;
        this.zab = r2;
    }

    @NonNull
    public static Size parseSize(@NonNull String r3) throws NumberFormatException {
        if (r3 == null) goto L14;
        int r0 = r3.indexOf(42);
        if (r0 >= 0) goto L6;
        r0 = r3.indexOf(120);
    L6:
        if (r0 < 0) goto L12;
        return new Size(Integer.parseInt(r3.substring(0, r0)), Integer.parseInt(r3.substring(r0 + 1)));
    L10:
        throw zaa(r3);
    L12:
        throw zaa(r3);
    L14:
        throw new IllegalArgumentException("string must not be null");
    }

    private static NumberFormatException zaa(String r3) {
        throw new NumberFormatException("Invalid Size: \"" + r3 + "\"");
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this != r5) goto L9;
        return true;
    L9:
        if ((r5 instanceof Size) == false) goto L15;
        Size r6 = (Size) r5;
        if (this.zaa != r6.zaa) goto L15;
        if (this.zab != r6.zab) goto L15;
        return true;
    L15:
        return false;
    }

    public int getHeight() {
        return this.zab;
    }

    public int getWidth() {
        return this.zaa;
    }

    public int hashCode() {
        int r0 = this.zab;
        int r1 = this.zaa;
        int r2 = r1 << 16;
        return r0 ^ ((r1 >>> 16) | r2);
    }

    @NonNull
    public String toString() {
        return this.zaa + "x" + this.zab;
    }
}
