package com.yy.hago.gamesdk.statics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class b {

    @NotNull
    private final String a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private ConcurrentHashMap<String, Long> f;
    private int g;
    private int h;
    private int i;
    private long j;
    private int k;
    private int l;
    private int m;
    private List<String> n;
    private List<String> o;

    public b() {
        this.a = "GameLoadStatistics";
        this.b = 1;
        this.c = 2;
        this.d = 3;
        this.e = 4;
        this.f = new ConcurrentHashMap();
        this.n = Collections.synchronizedList(new ArrayList());
        this.o = Collections.synchronizedList(new ArrayList());
    }

    @NotNull
    public final List<String> a() {
        List<String> r0 = this.n;
        Intrinsics.d(r0, "allFilesName");
        return r0;
    }

    public final int b() {
        return this.e;
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.b;
    }

    public final int e() {
        return this.c;
    }

    @NotNull
    public final a f() {
        return new a(this.h, this.g, this.i, this.k, this.j, this.l, this.m);
    }

    @NotNull
    public final List<String> g() {
        List<String> r0 = this.o;
        Intrinsics.d(r0, "noPkgFiles");
        return r0;
    }

    public final void h(@NotNull String r2, long r3) {
        Intrinsics.g(r2, "fileName");
        this.f.put(r2, Long.valueOf(r3));
    }

    public final void i(@NotNull String r7, int r8) {
        Intrinsics.g(r7, "fileName");
        this.n.add(r7);
        if (r8 == this.c) goto L5;
        this.o.add(r7);
    L5:
        this.h++;
        if (r8 != this.c) goto L9;
        this.g++;
    L9:
        if (r8 != this.b) goto L15;
        this.m++;
        this.i++;
        Long r0 = this.f.get(r7);
        if (r0 == null) goto L13;
        this.j += r0.longValue();
    L13:
        this.k++;
    L15:
        if (r8 != this.d) goto L20;
        this.m++;
        this.i++;
        Long r9 = this.f.get(r7);
        if (r9 == null) goto L20;
        this.j += r9.longValue();
    L20:
        if (r8 != this.e) goto L23;
        this.m++;
        this.l = 1;
        return;
    }
}
