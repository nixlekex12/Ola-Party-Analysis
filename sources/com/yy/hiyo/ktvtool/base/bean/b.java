package com.yy.hiyo.ktvtool.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    private boolean a;
    private boolean b;
    private boolean c;
    private boolean d;

    @NotNull
    private l e;

    public b() {
        this(false, false, false, false, null, 31, null);
    }

    public b(boolean r2, boolean r3, boolean r4, boolean r5, @NotNull l r6) {
        Intrinsics.checkNotNullParameter(r6, "videoBtnState");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public /* synthetic */ b(boolean r12, boolean r13, boolean r14, boolean r15, l r16, int r17, DefaultConstructorMarker r18) {
        boolean r1 = false;
        if ((r17 & 1) == 0) goto L5;
        boolean r0 = false;
    L7:
        if ((r17 & 2) == 0) goto L9;
        boolean r2 = false;
    L11:
        if ((r17 & 4) == 0) goto L13;
        boolean r3 = false;
    L15:
        if ((r17 & 8) != 0) goto L19;
        r1 = r15;
    L19:
        if ((r17 & 16) == 0) goto L21;
        l r4 = new l(false, false, false, false, 15, null);
    L22:
        this(r0, r2, r3, r1, r4);
        return;
    L21:
        r4 = r16;
        goto L22
    L13:
        r3 = r14;
        goto L15
    L9:
        r2 = r13;
        goto L11
    L5:
        r0 = r12;
        goto L7
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean d() {
        return this.d;
    }

    @NotNull
    public final l e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final void f(boolean r1) {
        this.a = r1;
    }

    public final void g(boolean r1) {
        this.b = r1;
    }

    public final void h(boolean r1) {
        this.c = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        boolean r4 = this.b;
        ?? r5 = r4;
        if (r4 == false) goto L8;
        r5 = 1;
    L8:
        int r6 = (r3 + r5) * 31;
        boolean r7 = this.c;
        ?? r8 = r7;
        if (r7 == false) goto L11;
        r8 = 1;
    L11:
        int r9 = (r6 + r8) * 31;
        boolean r10 = this.d;
        if (r10 == true) goto L16;
        r1 = r10;
    L16:
        return ((r9 + r1) * 31) + this.e.hashCode();
    }

    public final void i(boolean r1) {
        this.d = r1;
    }

    @NotNull
    public String toString() {
        return "KTVControlInfo(showAdd=" + this.a + ", showList=" + this.b + ", showSkip=" + this.c + ", showSoundEffect=" + this.d + ", videoBtnState=" + this.e + ')';
    }
}
