package com.yy.hago.gamesdk.bean;

import android.content.Context;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class c {

    @NotNull
    private String a;
    private int b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @NotNull
    private e e;

    @NotNull
    private d f;

    @Nullable
    private com.yy.hago.gamesdk.remotedebug.a g;

    @NotNull
    private Context h;

    @Nullable
    private String i;

    @Nullable
    private String j;

    @Nullable
    private OkHttpClient k;

    @Nullable
    private String l;

    @Nullable
    private String m;

    @NotNull
    private List<String> n;

    @NotNull
    private List<String> o;

    @NotNull
    private Map<String, ? extends Object> p;

    public c(@NotNull String r12, int r13, @NotNull String r14, @NotNull String r15, @NotNull e r16, @NotNull d r17, @Nullable com.yy.hago.gamesdk.remotedebug.a r18, @NotNull Context r19, @Nullable String r20, @Nullable String r21, @Nullable OkHttpClient r22, @Nullable String r23, @Nullable String r24, @NotNull List<String> r25, @NotNull List<String> r26, @NotNull Map<String, ? extends Object> r27) {
        Intrinsics.g(r12, "gameId");
        Intrinsics.g(r14, "cachePath");
        Intrinsics.g(r15, "gameResourceHost");
        Intrinsics.g(r16, "user");
        Intrinsics.g(r17, "systemInfo");
        Intrinsics.g(r19, "context");
        Intrinsics.g(r25, "createObjectByPass");
        Intrinsics.g(r26, "functionByPass");
        Intrinsics.g(r27, "systemInfoExt");
        this.a = r12;
        this.b = r13;
        this.c = r14;
        this.d = r15;
        this.e = r16;
        this.f = r17;
        this.g = r18;
        this.h = r19;
        this.i = r20;
        this.j = r21;
        this.k = r22;
        this.l = r23;
        this.m = r24;
        this.n = r25;
        this.o = r26;
        this.p = r27;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final List<String> b() {
        return this.n;
    }

    @Nullable
    public final com.yy.hago.gamesdk.remotedebug.a c() {
        return this.g;
    }

    @NotNull
    public final List<String> d() {
        return this.o;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L43:
        return true;
    L5:
        if ((r5 instanceof c) == false) goto L42;
        c r6 = (c) r5;
        if (Intrinsics.c(this.a, r6.a) == false) goto L42;
        if (this.b != r6.b) goto L11;
        boolean r1 = true;
    L12:
        if (r1 == false) goto L42;
        if (Intrinsics.c(this.c, r6.c) == false) goto L42;
        if (Intrinsics.c(this.d, r6.d) == false) goto L42;
        if (Intrinsics.c(this.e, r6.e) == false) goto L42;
        if (Intrinsics.c(this.f, r6.f) == false) goto L42;
        if (Intrinsics.c(this.g, r6.g) == false) goto L42;
        if (Intrinsics.c(this.h, r6.h) == false) goto L42;
        if (Intrinsics.c(this.i, r6.i) == false) goto L42;
        if (Intrinsics.c(this.j, r6.j) == false) goto L42;
        if (Intrinsics.c(this.k, r6.k) == false) goto L42;
        if (Intrinsics.c(this.l, r6.l) == false) goto L42;
        if (Intrinsics.c(this.m, r6.m) == false) goto L42;
        if (Intrinsics.c(this.n, r6.n) == false) goto L42;
        if (Intrinsics.c(this.o, r6.o) == false) goto L42;
        if (Intrinsics.c(this.p, r6.p) == false) goto L42;
    L11:
        r1 = false;
    L42:
        return false;
    }

    @Nullable
    public final String f() {
        return this.m;
    }

    @NotNull
    public final String g() {
        return this.d;
    }

    @Nullable
    public final String h() {
        return this.j;
    }

    public int hashCode() {
        String r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = ((r2 * 31) + this.b) * 31;
        String r4 = this.c;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.d;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        e r10 = this.e;
        if (r10 == null) goto L17;
        int r11 = r10.hashCode();
    L18:
        int r12 = (r9 + r11) * 31;
        d r13 = this.f;
        if (r13 == null) goto L21;
        int r14 = r13.hashCode();
    L22:
        int r15 = (r12 + r14) * 31;
        com.yy.hago.gamesdk.remotedebug.a r16 = this.g;
        if (r16 == null) goto L25;
        int r17 = r16.hashCode();
    L26:
        int r18 = (r15 + r17) * 31;
        Context r19 = this.h;
        if (r19 == null) goto L29;
        int r20 = r19.hashCode();
    L30:
        int r21 = (r18 + r20) * 31;
        String r22 = this.i;
        if (r22 == null) goto L33;
        int r23 = r22.hashCode();
    L34:
        int r24 = (r21 + r23) * 31;
        String r25 = this.j;
        if (r25 == null) goto L37;
        int r26 = r25.hashCode();
    L38:
        int r27 = (r24 + r26) * 31;
        OkHttpClient r28 = this.k;
        if (r28 == null) goto L41;
        int r29 = r28.hashCode();
    L42:
        int r30 = (r27 + r29) * 31;
        String r31 = this.l;
        if (r31 == null) goto L45;
        int r32 = r31.hashCode();
    L46:
        int r33 = (r30 + r32) * 31;
        String r34 = this.m;
        if (r34 == null) goto L49;
        int r35 = r34.hashCode();
    L50:
        int r36 = (r33 + r35) * 31;
        List<String> r37 = this.n;
        if (r37 == null) goto L53;
        int r38 = r37.hashCode();
    L54:
        int r39 = (r36 + r38) * 31;
        List<String> r40 = this.o;
        if (r40 == null) goto L57;
        int r41 = r40.hashCode();
    L58:
        int r42 = (r39 + r41) * 31;
        Map<String, ? extends Object> r43 = this.p;
        if (r43 == null) goto L62;
        r1 = r43.hashCode();
    L62:
        return r42 + r1;
    L57:
        r41 = 0;
        goto L58
    L53:
        r38 = 0;
        goto L54
    L49:
        r35 = 0;
        goto L50
    L45:
        r32 = 0;
        goto L46
    L41:
        r29 = 0;
        goto L42
    L37:
        r26 = 0;
        goto L38
    L33:
        r23 = 0;
        goto L34
    L29:
        r20 = 0;
        goto L30
    L25:
        r17 = 0;
        goto L26
    L21:
        r14 = 0;
        goto L22
    L17:
        r11 = 0;
        goto L18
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

    @Nullable
    public final String i() {
        return this.l;
    }

    @Nullable
    public final String j() {
        return this.i;
    }

    @NotNull
    public final d k() {
        return this.f;
    }

    @NotNull
    public final Map<String, Object> l() {
        return this.p;
    }

    @NotNull
    public final e m() {
        return this.e;
    }

    @NotNull
    public String toString() {
        return "GameConfig(gameId=" + this.a + ", version=" + this.b + ", cachePath=" + this.c + ", gameResourceHost=" + this.d + ", user=" + this.e + ", systemInfo=" + this.f + ", fileLoadSequence=" + this.g + ", context=" + this.h + ", roomId=" + this.i + ", gameUrl=" + this.j + ", okHttpClient=" + this.k + ", imageResizeParam=" + this.l + ", gameInviteInfo=" + this.m + ", createObjectByPass=" + this.n + ", functionByPass=" + this.o + ", systemInfoExt=" + this.p + ")";
    }
}
