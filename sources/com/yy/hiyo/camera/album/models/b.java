package com.yy.hiyo.camera.album.models;

import android.content.Context;
import android.graphics.Point;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.c0;
import com.yy.hiyo.camera.album.extensions.y;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class b implements Comparable<b> {

    @NotNull
    public static final a h = null;
    private static int i;

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private boolean c;
    private int d;
    private long f;
    private long g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public b(@NotNull String r2, @NotNull String r3, boolean r4, int r5, long r6, long r8) {
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "name");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
        this.g = r8;
    }

    public /* synthetic */ b(String r9, String r10, boolean r11, int r12, long r13, long r15, int r17, DefaultConstructorMarker r18) {
        if ((r17 & 2) == 0) goto L5;
        String r0 = "";
    L6:
        int r2 = 0;
        if ((r17 & 4) == 0) goto L9;
        boolean r1 = false;
    L11:
        if ((r17 & 8) != 0) goto L14;
        r2 = r12;
    L14:
        long r4 = 0;
        if ((r17 & 16) == 0) goto L17;
        long r6 = 0;
    L19:
        if ((r17 & 32) != 0) goto L22;
        r4 = r15;
    L22:
        this(r9, r0, r1, r2, r6, r4);
        return;
    L17:
        r6 = r13;
        goto L19
    L9:
        r1 = r11;
        goto L11
    L5:
        r0 = r10;
        goto L6
    }

    public int a(@NotNull b r9) {
        Intrinsics.checkNotNullParameter(r9, "other");
        boolean r0 = this.c;
        int r1 = -1;
        if (r0 == true) goto L5;
    L7:
        if (r0 == false) goto L9;
    L11:
        int r2 = i;
        if ((r2 & 1) == 0) goto L16;
        String r3 = this.b.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).toLowerCase()");
        String r10 = r9.b;
    L14:
        String r11 = r10.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String).toLowerCase()");
        int r12 = r3.compareTo(r11);
    L34:
        if ((i & Segment.SHARE_MINIMUM) == 0) goto L37;
        r12 = r12 * (-1);
    L37:
        return r12;
    L16:
        if ((r2 & 4) == 0) goto L25;
        long r4 = this.f;
        long r6 = r9.f;
        if (r4 != r6) goto L21;
    L19:
        r1 = 0;
    L23:
        r12 = r1;
        goto L34
    L21:
        if (r4 <= r6) goto L23;
    L22:
        r1 = 1;
        goto L23
    L25:
        if ((r2 & 2) == 0) goto L32;
        long r5 = this.g;
        long r7 = r9.g;
        if (r5 == r7) goto L19;
        if (r5 <= r7) goto L23;
    L32:
        r3 = h().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).toLowerCase()");
        r10 = r9.h();
        goto L14
    L9:
        if (r9.c == false) goto L11;
        return 1;
    L5:
        if (r9.c == true) goto L7;
        return -1;
    }

    @Nullable
    public final String b() {
        return c0.h(this.a);
    }

    @Nullable
    public final String c() {
        return c0.i(this.a);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(b r1) {
        return a(r1);
    }

    @NotNull
    public final String d(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        int r0 = i;
        if ((r0 & 4) == 0) goto L6;
        return com.yy.hiyo.camera.base.ablum.extensions.a.b(this.f);
    L6:
        if ((r0 & 2) == 0) goto L9;
        return com.yy.hiyo.camera.base.ablum.extensions.a.a(this.g, r3);
    L9:
        if ((r0 & 16) == 0) goto L12;
        String r4 = h().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toLowerCase()");
        return r4;
    L12:
        return this.b;
    }

    public final int e() {
        return this.d;
    }

    public final int f(boolean r3) {
        return y.c(new File(this.a), r3);
    }

    @Nullable
    public final String g() {
        return c0.g(this.a);
    }

    @NotNull
    public final String h() {
        if (this.c == false) goto L6;
        return this.b;
    L6:
        return h.V0(this.a, '.', "");
    }

    public final long i() {
        return this.g;
    }

    @NotNull
    public final String o() {
        return this.b;
    }

    @NotNull
    public final String p() {
        return c0.s(this.a);
    }

    @NotNull
    public final String q() {
        return this.a;
    }

    public final int r(boolean r3) {
        return y.f(new File(this.a), r3);
    }

    public final long s(boolean r3) {
        return y.g(new File(this.a), r3);
    }

    @Nullable
    public final Point t(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return ContextKt.M(r2, this.a);
    }

    @NotNull
    public String toString() {
        return "FileDirItem(path=" + this.a + ", name=" + this.b + ", isDirectory=" + this.c + ", children=" + this.d + ", size=" + this.f + ", modified=" + this.g + ')';
    }

    public final long u() {
        return this.f;
    }

    @Nullable
    public final String v() {
        return c0.m(this.a);
    }

    public final boolean w() {
        return this.c;
    }

    public final void x(boolean r1) {
        this.c = r1;
    }

    public final void y(long r1) {
        this.f = r1;
    }
}
