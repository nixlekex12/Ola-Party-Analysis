package com.duowan.sword.plugin.file.storage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class e {

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private int c;
    private long d;
    private long e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;

    public e(@NotNull String r2, @NotNull String r3, int r4, long r5, long r7, int r9, int r10, int r11, int r12, int r13) {
        Intrinsics.checkNotNullParameter(r2, "fileName");
        Intrinsics.checkNotNullParameter(r3, "filePath");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
        this.f = r9;
        this.g = r10;
        this.h = r11;
        this.i = r12;
        this.j = r13;
    }

    public /* synthetic */ e(String r17, String r18, int r19, long r20, long r22, int r24, int r25, int r26, int r27, int r28, int r29, DefaultConstructorMarker r30) {
        if ((r29 & 4) == 0) goto L5;
        int r6 = 0;
    L7:
        if ((r29 & 8) == 0) goto L9;
        long r7 = 0;
    L11:
        if ((r29 & 16) == 0) goto L13;
        long r9 = 0;
    L15:
        if ((r29 & 32) == 0) goto L17;
        int r11 = 0;
    L19:
        if ((r29 & 64) == 0) goto L21;
        int r12 = 0;
    L23:
        if ((r29 & TJ.FLAG_FORCESSE3) == 0) goto L25;
        int r13 = 0;
    L27:
        if ((r29 & 256) == 0) goto L29;
        int r14 = 0;
    L31:
        if ((r29 & 512) == 0) goto L33;
        int r15 = 0;
    L34:
        this(r17, r18, r6, r7, r9, r11, r12, r13, r14, r15);
        return;
    L33:
        r15 = r28;
        goto L34
    L29:
        r14 = r27;
        goto L31
    L25:
        r13 = r26;
        goto L27
    L21:
        r12 = r25;
        goto L23
    L17:
        r11 = r24;
        goto L19
    L13:
        r9 = r22;
        goto L15
    L9:
        r7 = r20;
        goto L11
    L5:
        r6 = r19;
        goto L7
    }

    public final int a() {
        return this.h;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final long d() {
        return this.d;
    }

    public final int e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e) == true) goto L8;
        return false;
    L8:
        e r9 = (e) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (this.i == r9.i) goto L36;
        return false;
    L36:
        if (this.j == r9.j) goto L38;
        return false;
    L38:
        return true;
    }

    public final long f() {
        return this.e;
    }

    public final int g() {
        return this.g;
    }

    public final int h() {
        return this.j;
    }

    public int hashCode() {
        return (((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j;
    }

    public final int i() {
        return this.i;
    }

    public final int j() {
        return this.f;
    }

    public final void k(int r1) {
        this.h = r1;
    }

    public final void l(long r1) {
        this.d = r1;
    }

    public final void m(int r1) {
        this.c = r1;
    }

    public final void n(long r1) {
        this.e = r1;
    }

    public final void o(int r1) {
        this.g = r1;
    }

    public final void p(int r1) {
        this.j = r1;
    }

    public final void q(int r1) {
        this.i = r1;
    }

    public final void r(int r1) {
        this.f = r1;
    }

    @NotNull
    public final JSONObject s(long r3) throws JSONException {
        JSONObject r4 = new JSONObject().put("tid", r3).put("fn", this.a).put("rd", this.j).put("fp", this.b).put("ft", this.c).put("fs", this.d).put("lm", this.e).put("fw", this.f).put("fr", this.g).put("fe", this.h).put("sfn", this.i);
        Intrinsics.checkNotNullExpressionValue(r4, "JSONObject().put(Constan…SUB_FILE_NUM, subFileNum)");
        return r4;
    }

    @NotNull
    public String toString() {
        return "FileInfo(fileName=" + this.a + ", filePath=" + this.b + ", fileType=" + this.c + ", fileSize=" + this.d + ", lastModified=" + this.e + ", writable=" + this.f + ", readable=" + this.g + ", executable=" + this.h + ", subFileNum=" + this.i + ", rootDir=" + this.j + ")";
    }
}
