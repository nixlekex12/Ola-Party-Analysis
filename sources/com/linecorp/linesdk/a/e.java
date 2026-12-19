package com.linecorp.linesdk.a;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    @NonNull
    public final d a;

    @NonNull
    public final List<String> b;

    public e(@NonNull d r1, @NonNull List<String> r2) {
        this.a = r1;
        this.b = Collections.unmodifiableList(r2);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L15:
        return false;
    L8:
        if (e.class != r4.getClass()) goto L15;
        e r5 = (e) r4;
        if (this.a.equals(r5.a) == true) goto L14;
        return false;
    L14:
        return this.b.equals(r5.b);
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "IssueAccessTokenResult{accessToken=#####, permissions=" + this.b + '}';
    }
}
