package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class ni {
    public static final ni b = null;
    public final boolean a;

    static {
        b = new ni(false);
    }

    public ni(boolean r1) {
        this.a = r1;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (ni.class != r5.getClass()) goto L15;
        if (this.a == ((ni) r5).a) goto L16;
        return false;
    L16:
        return true;
    }

    public int hashCode() {
        return !this.a ? 1 : 0;
    }
}
