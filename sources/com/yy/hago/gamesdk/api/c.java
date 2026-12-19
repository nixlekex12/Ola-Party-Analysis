package com.yy.hago.gamesdk.api;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class c {

    @NotNull
    private String a;

    @NotNull
    private String b;

    @NotNull
    private HashMap<Integer, String> c;

    @NotNull
    private ArrayList<Integer> d;

    public c() {
        this(null, null, null, null, 15, null);
    }

    public c(@NotNull String r2, @NotNull String r3, @NotNull HashMap<Integer, String> r4, @NotNull ArrayList<Integer> r5) {
        Intrinsics.g(r2, "code");
        Intrinsics.g(r3, "openid");
        Intrinsics.g(r4, "moduleMap");
        Intrinsics.g(r5, "adUnitIds");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ c(String r1, String r2, HashMap r3, ArrayList r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = "no_code";
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = "no_openid";
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = new HashMap();
    L12:
        if ((r5 & 8) == 0) goto L14;
        r4 = new ArrayList();
    L14:
        this(r1, r2, r3, r4);
    }

    @NotNull
    public final ArrayList<Integer> a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final HashMap<Integer, String> c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L4;
        return true;
    L4:
        if ((r3 instanceof c) == false) goto L14;
        c r4 = (c) r3;
        if (Intrinsics.c(this.a, r4.a) == true) goto L8;
        return false;
    L8:
        if (Intrinsics.c(this.b, r4.b) == true) goto L10;
        return false;
    L10:
        if (Intrinsics.c(this.c, r4.c) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.d, r4.d) == true) goto L22;
        return false;
    L22:
        return true;
    L14:
        return false;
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
        HashMap<Integer, String> r7 = this.c;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        ArrayList<Integer> r10 = this.d;
        if (r10 == null) goto L18;
        r1 = r10.hashCode();
    L18:
        return r9 + r1;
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

    @NotNull
    public String toString() {
        return "TokenData(code=" + this.a + ", openid=" + this.b + ", moduleMap=" + this.c + ", adUnitIds=" + this.d + ")";
    }
}
