package com.yy.hiyo.camera.base.ablum.models;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Entity
public final class a {

    @PrimaryKey
    @Nullable
    private Long a;

    @ColumnInfo
    @NotNull
    private String b;

    @ColumnInfo
    @NotNull
    private String c;

    @ColumnInfo
    @NotNull
    private String d;

    @ColumnInfo
    private int e;

    @ColumnInfo
    private long f;

    @ColumnInfo
    private long g;

    @ColumnInfo
    private long h;

    @ColumnInfo
    private int i;

    @ColumnInfo
    private int j;

    @Ignore
    private int k;

    @Ignore
    private int l;

    @Ignore
    private boolean m;

    public a() {
        this(null, "", "", "", 0, 0, 0, 0, 0, 0, 0, 0, false, 4096, null);
    }

    public a(@Nullable Long r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, int r10, long r11, long r13, long r15, int r17, int r18, int r19, int r20, boolean r21) {
        Intrinsics.checkNotNullParameter(r7, "path");
        Intrinsics.checkNotNullParameter(r8, "tmb");
        Intrinsics.checkNotNullParameter(r9, "name");
        this.a = r6;
        this.b = r7;
        this.c = r8;
        this.d = r9;
        this.e = r10;
        this.f = r11;
        this.g = r13;
        this.h = r15;
        this.i = r17;
        this.j = r18;
        this.k = r19;
        this.l = r20;
        this.m = r21;
    }

    public /* synthetic */ a(Long r21, String r22, String r23, String r24, int r25, long r26, long r28, long r30, int r32, int r33, int r34, int r35, boolean r36, int r37, DefaultConstructorMarker r38) {
        if ((r37 & Segment.SHARE_MINIMUM) == 0) goto L5;
        int r17 = 0;
    L7:
        if ((r37 & 2048) == 0) goto L9;
        int r18 = 0;
    L11:
        if ((r37 & 4096) == 0) goto L13;
        boolean r19 = true;
    L14:
        this(r21, r22, r23, r24, r25, r26, r28, r30, r32, r33, r17, r18, r19);
        return;
    L13:
        r19 = r36;
        goto L14
    L9:
        r18 = r35;
        goto L11
    L5:
        r17 = r34;
        goto L7
    }

    public final boolean a() {
        return Intrinsics.c(this.b, "favorites");
    }

    @Nullable
    public final Long b() {
        return this.a;
    }

    public final int c() {
        return this.i;
    }

    public final int d() {
        return this.e;
    }

    public final long e() {
        return this.f;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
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
        if (this.j == r9.j) goto L39;
        return false;
    L39:
        if (this.k == r9.k) goto L42;
        return false;
    L42:
        if (this.l == r9.l) goto L45;
        return false;
    L45:
        if (this.m == r9.m) goto L47;
        return false;
    L47:
        return true;
    }

    @NotNull
    public final String f() {
        return this.d;
    }

    @NotNull
    public final String g() {
        return this.b;
    }

    public final long h() {
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    public int hashCode() {
        Long r0 = this.a;
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        int r2 = ((((((((((((((((((((((r1 * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.g)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.h)) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31;
        boolean r3 = this.m;
        ?? r4 = r3;
        if (r3 == false) goto L10;
        r4 = 1;
    L10:
        return r2 + r4;
    L5:
        r1 = r0.hashCode();
        goto L6
    }

    public final long i() {
        return this.g;
    }

    @NotNull
    public final String j() {
        return this.c;
    }

    public final int k() {
        return this.j;
    }

    public final boolean l() {
        return Intrinsics.c(this.b, "recycle_bin");
    }

    public final void m(int r1) {
        this.i = r1;
    }

    public final void n(int r1) {
        this.e = r1;
    }

    public final void o(long r1) {
        this.f = r1;
    }

    public final void p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void r(long r1) {
        this.h = r1;
    }

    public final void s(long r1) {
        this.g = r1;
    }

    public final void t(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    @NotNull
    public String toString() {
        return "Directory(id=" + this.a + ", path=" + this.b + ", tmb=" + this.c + ", name=" + this.d + ", mediaCnt=" + this.e + ", modified=" + this.f + ", taken=" + this.g + ", size=" + this.h + ", location=" + this.i + ", types=" + this.j + ", subfoldersCount=" + this.k + ", subfoldersMediaCount=" + this.l + ", containsMediaFilesDirectly=" + this.m + ')';
    }

    public final void u(int r1) {
        this.j = r1;
    }
}
