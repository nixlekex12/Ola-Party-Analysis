package com.yy.hago.cronet;

import androidx.annotation.Nullable;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import okio.Okio;

/* JADX INFO: loaded from: classes5.dex */
public class r {
    int a;

    @Nullable
    String b;

    @Nullable
    Map<String, List<String>> c;
    long d;

    @Nullable
    InputStream e;

    @Nullable
    s f;

    @Nullable
    String g;
    boolean h;
    boolean i;

    public r(int r1, @Nullable String r2, long r3, @Nullable InputStream r5, @Nullable Map<String, List<String>> r6, @Nullable k r7, @Nullable String r8, boolean r9, boolean r10) {
        this.a = r1;
        this.b = r2;
        this.d = r3;
        this.e = r5;
        this.c = r6;
        if (r5 == null) goto L5;
        s r4 = s.c(r7, r3, Okio.buffer(Okio.source(r5)));
    L6:
        this.f = r4;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Nullable
    public s a() {
        return this.f;
    }

    public int b() {
        return this.a;
    }

    @Nullable
    public Map<String, List<String>> c() {
        return this.c;
    }

    @Nullable
    public String d(String r3) {
        Map<String, List<String>> r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.containsKey(r3) == false) goto L15;
        List<String> r4 = r0.get(r3);
        if (r4 != null) goto L14;
        return "";
    L14:
        return r4.get(r4.size() - 1);
    L15:
        return null;
    }

    public boolean e() {
        int r0 = this.a;
        if (r0 >= 200) goto L5;
    L7:
        return false;
    L5:
        if (r0 >= 300) goto L7;
        return true;
    }

    public String f() {
        String r0 = this.b;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Nullable
    public String g() {
        return this.g;
    }
}
