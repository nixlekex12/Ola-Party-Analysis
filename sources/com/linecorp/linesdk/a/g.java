package com.linecorp.linesdk.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    @NonNull
    public final String a;
    public final long b;

    @Nullable
    public final String c;

    public g(@NonNull String r1, long r2, @Nullable String r4) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L22:
        return false;
    L8:
        if (g.class != r8.getClass()) goto L22;
        g r9 = (g) r8;
        if (this.b == r9.b) goto L14;
        return false;
    L14:
        if (this.a.equals(r9.a) == true) goto L16;
        return false;
    L16:
        String r2 = this.c;
        String r10 = r9.c;
        if (r2 != null) goto L19;
        if (r10 != null) goto L22;
        return true;
    L19:
        return r2.equals(r10);
    }

    public final int hashCode() {
        int r0 = this.a.hashCode() * 31;
        long r1 = this.b;
        int r2 = (r0 + ((int) (r1 ^ (r1 >>> 32)))) * 31;
        String r3 = this.c;
        if (r3 == null) goto L5;
        int r4 = r3.hashCode();
    L7:
        return r2 + r4;
    L5:
        r4 = 0;
        goto L7
    }

    public final String toString() {
        return "RefreshTokenResult{accessToken='#####', expiresInMillis=" + this.b + ", refreshToken='#####'}";
    }
}
