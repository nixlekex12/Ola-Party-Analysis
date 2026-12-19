package org.chromium.net.impl;

/* JADX INFO: loaded from: classes10.dex */
public final class u implements org.chromium.net.g.b {
    private final org.chromium.net.g.b a;

    public u(org.chromium.net.g.b r1) {
        this.a = r1;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (u.class == r3.getClass()) goto L10;
        return false;
    L10:
        return this.a.equals(((u) r3).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // org.chromium.net.g.b
    public void onFinish() {
        this.a.onFinish();
    }
}
