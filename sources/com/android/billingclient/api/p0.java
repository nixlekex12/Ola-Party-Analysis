package com.android.billingclient.api;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {
    private boolean a;

    /* synthetic */ p0(o0 r1) {
    }

    public final p0 a() {
        this.a = true;
        return this;
    }

    public final r0 b() {
        if (this.a == false) goto L7;
        return new r0(true, false, null);
    L7:
        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
    }
}
