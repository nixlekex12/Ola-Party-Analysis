package com.yy.hiyo.login.account;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    @Nullable
    private String a;

    @Nullable
    private String b;

    @Nullable
    private String c;

    @Nullable
    private String d;
    private boolean e;

    public p() {
    }

    @NotNull
    public final p a() {
        p r0 = new p();
        r0.a = this.a;
        r0.b = this.b;
        r0.c = this.c;
        r0.d = this.d;
        r0.e = this.e;
        return r0;
    }

    @Nullable
    public final String b() {
        return this.a;
    }

    @Nullable
    public final String c() {
        return this.b;
    }

    public final boolean d() {
        return this.e;
    }

    @Nullable
    public final String e() {
        return this.d;
    }

    @Nullable
    public final String f() {
        return this.c;
    }

    public final void g(@Nullable String r1) {
        this.a = r1;
    }

    public final void h(@Nullable String r1) {
        this.b = r1;
    }

    public final void i(boolean r1) {
        this.e = r1;
    }

    public final void j(@Nullable String r1) {
        this.d = r1;
    }

    public final void k(@Nullable String r1) {
        this.c = r1;
    }
}
