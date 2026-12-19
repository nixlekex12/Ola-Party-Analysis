package com.android.volley.toolbox;

import androidx.annotation.Nullable;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    private final int a;
    private final List<com.android.volley.e> b;
    private final int c;

    @Nullable
    private final InputStream d;

    @Nullable
    private final byte[] e;

    public f(int r3, List<com.android.volley.e> r4) {
        this(r3, r4, -1, null);
    }

    public f(int r1, List<com.android.volley.e> r2, int r3, InputStream r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @Nullable
    public final InputStream a() {
        InputStream r0 = this.d;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (this.e != null) goto L8;
        return null;
    L8:
        return new ByteArrayInputStream(this.e);
    }

    public final int b() {
        return this.c;
    }

    public final List<com.android.volley.e> c() {
        return Collections.unmodifiableList(this.b);
    }

    public final int d() {
        return this.a;
    }
}
