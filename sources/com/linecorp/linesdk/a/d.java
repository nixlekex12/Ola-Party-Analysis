package com.linecorp.linesdk.a;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    @NonNull
    public final String a;
    public final long b;
    public final long c;

    @NonNull
    public final String d;

    public d(@NonNull String r1, long r2, long r4, @NonNull String r6) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.d = r6;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L21:
        return false;
    L8:
        if (d.class != r7.getClass()) goto L21;
        d r8 = (d) r7;
        if (this.b == r8.b) goto L14;
        return false;
    L14:
        if (this.c == r8.c) goto L17;
        return false;
    L17:
        if (this.a.equals(r8.a) == true) goto L20;
        return false;
    L20:
        return this.d.equals(r8.d);
    }

    public final int hashCode() {
        int r0 = this.a.hashCode() * 31;
        long r1 = this.b;
        int r2 = (r0 + ((int) (r1 ^ (r1 >>> 32)))) * 31;
        long r3 = this.c;
        return ((r2 + ((int) (r3 ^ (r3 >>> 32)))) * 31) + this.d.hashCode();
    }

    public final String toString() {
        return "InternalAccessToken{accessToken='#####', expiresInMillis=" + this.b + ", issuedClientTimeMillis=" + this.c + ", refreshToken='" + this.d + "'}";
    }
}
