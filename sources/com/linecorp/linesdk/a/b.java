package com.linecorp.linesdk.a;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    @NonNull
    private final String a;
    public final long b;

    @NonNull
    public final List<String> c;

    public b(@NonNull String r1, long r2, @NonNull List<String> r4) {
        this.a = r1;
        this.b = r2;
        this.c = Collections.unmodifiableList(r4);
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L18:
        return false;
    L8:
        if (b.class != r7.getClass()) goto L18;
        b r8 = (b) r7;
        if (this.a.equals(r8.a) == true) goto L14;
        return false;
    L14:
        if (this.b == r8.b) goto L17;
        return false;
    L17:
        return this.c.equals(r8.c);
    }

    public final int hashCode() {
        int r0 = Integer.valueOf(this.a).intValue() * 31;
        long r1 = this.b;
        return ((r0 + ((int) (r1 ^ (r1 >>> 32)))) * 31) + this.c.hashCode();
    }

    public final String toString() {
        return "AccessTokenVerificationResult{expiresInMillis=" + this.b + ", channelId=" + this.a + ", permissions=" + this.c + '}';
    }
}
