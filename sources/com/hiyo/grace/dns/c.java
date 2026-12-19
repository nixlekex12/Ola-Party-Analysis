package com.hiyo.grace.dns;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public abstract class c {

    @Nullable
    private String a;

    @Nullable
    private String b;

    @Nullable
    private String c;

    @Nullable
    private String d;
    private boolean e;

    public c() {
    }

    @Nullable
    public final String a() {
        return this.a;
    }

    @Nullable
    public final String b() {
        return this.b;
    }

    @Nullable
    public final String c() {
        return this.d;
    }

    public final boolean d() {
        return this.e;
    }

    @Nullable
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L26:
        return false;
    L8:
        if (Intrinsics.c(z.b(getClass()), z.b(r5.getClass())) == false) goto L26;
        c r6 = (c) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L14;
        return false;
    L14:
        if (Intrinsics.c(this.b, r6.b) == true) goto L17;
        return false;
    L17:
        if (Intrinsics.c(this.c, r6.c) == true) goto L20;
        return false;
    L20:
        if (Intrinsics.c(this.d, r6.d) == true) goto L23;
        return false;
    L23:
        if (this.e == r6.e) goto L25;
        return false;
    L25:
        return true;
    }

    public boolean f() {
        String r0 = this.a;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L20;
        String r2 = this.d;
        if (r2 != null) goto L13;
    L16:
        boolean r3 = true;
    L17:
        if (r3 == true) goto L21;
        return true;
    L21:
        return false;
    L13:
        if (r2.length() == 0) goto L16;
        r3 = false;
        goto L17
    L20:
        return false;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    public final void g(@Nullable String r1) {
        this.a = r1;
    }

    public final void h(@Nullable String r1) {
        this.b = r1;
    }

    public int hashCode() {
        String r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        String r4 = this.b;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.c;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        String r10 = this.d;
        if (r10 == null) goto L18;
        r1 = r10.hashCode();
    L18:
        return ((r9 + r1) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.e);
    L13:
        r8 = 0;
        goto L14
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public final void i(@Nullable String r1) {
        this.d = r1;
    }

    public final void j(boolean r1) {
        this.e = r1;
    }

    public final void k(@Nullable String r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "SetupData(accountId=" + this.a + ", country=" + this.b + ", region=" + this.c + ", deviceId=" + this.d + ", logEnable=" + this.e + ')';
    }
}
