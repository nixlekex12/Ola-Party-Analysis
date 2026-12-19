package com.hiyo.grace.bridge;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b {

    @NotNull
    private static final a a = null;

    @NotNull
    private static final a b = null;

    @NotNull
    private static final a c = null;

    @NotNull
    private static final a d = null;

    @NotNull
    private static final a e = null;

    static {
        a.C0483a r0 = a.b;
        a = r0.a("UTF_8");
        b = r0.a("UTF-16BE");
        c = r0.a("UTF-16LE");
        d = r0.a("UTF-32BE");
        e = r0.a("UTF-32LE");
    }

    @NotNull
    public static final a a() {
        return b;
    }

    @NotNull
    public static final a b() {
        return c;
    }

    @NotNull
    public static final a c() {
        return d;
    }

    @NotNull
    public static final a d() {
        return e;
    }

    @NotNull
    public static final a e() {
        return a;
    }
}
