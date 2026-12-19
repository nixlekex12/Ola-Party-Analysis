package com.yy.hiyo.bbs.base.bean;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 {

    @NotNull
    private final FromType a;

    @Nullable
    private final String b;
    private final boolean c;

    @Nullable
    private final String d;

    @Nullable
    private final String e;

    @Nullable
    private final Function1<TagBean, Unit> f;

    @Nullable
    private Function0<Unit> g;

    /* JADX WARN: Multi-variable type inference failed */
    public b1(@NotNull FromType r2, @Nullable String r3, boolean r4, @Nullable String r5, @Nullable String r6, @Nullable Function1<? super TagBean, Unit> r7) {
        Intrinsics.checkNotNullParameter(r2, "fromType");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    public /* synthetic */ b1(FromType r7, String r8, boolean r9, String r10, String r11, Function1 r12, int r13, DefaultConstructorMarker r14) {
        Function1 r1 = null;
        if ((r13 & 2) == 0) goto L5;
        String r0 = null;
    L7:
        if ((r13 & 4) == 0) goto L9;
        boolean r2 = false;
    L11:
        if ((r13 & 8) == 0) goto L13;
        String r3 = null;
    L15:
        if ((r13 & 16) == 0) goto L17;
        String r4 = "";
    L19:
        if ((r13 & 32) != 0) goto L22;
        r1 = r12;
    L22:
        this(r7, r0, r2, r3, r4, r1);
        return;
    L17:
        r4 = r11;
        goto L19
    L13:
        r3 = r10;
        goto L15
    L9:
        r2 = r9;
        goto L11
    L5:
        r0 = r8;
        goto L7
    }

    @Nullable
    public final String a() {
        return this.e;
    }

    @Nullable
    public final String b() {
        return this.d;
    }

    @NotNull
    public final FromType c() {
        return this.a;
    }

    @Nullable
    public final Function0<Unit> d() {
        return this.g;
    }

    @Nullable
    public final Function1<TagBean, Unit> e() {
        return this.f;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b1) == true) goto L8;
        return false;
    L8:
        b1 r6 = (b1) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @Nullable
    public final String f() {
        return this.b;
    }

    public final boolean g() {
        return this.c;
    }

    public final void h(@Nullable Function0<Unit> r1) {
        this.g = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        String r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.c;
        ?? r6 = r5;
        if (r5 == false) goto L9;
        r6 = 1;
    L9:
        int r7 = (r4 + r6) * 31;
        String r8 = this.d;
        if (r8 != null) goto L12;
        int r9 = 0;
    L13:
        int r10 = (r7 + r9) * 31;
        String r11 = this.e;
        if (r11 != null) goto L16;
        int r12 = 0;
    L17:
        int r13 = (r10 + r12) * 31;
        Function1<TagBean, Unit> r14 = this.f;
        if (r14 == null) goto L22;
        r2 = r14.hashCode();
    L22:
        return r13 + r2;
    L16:
        r12 = r11.hashCode();
        goto L17
    L12:
        r9 = r8.hashCode();
        goto L13
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "TopicSquareParam(fromType=" + this.a + ", topicId=" + this.b + ", isEditMode=" + this.c + ", currentTag=" + this.d + ", channelId=" + this.e + ", onResult=" + this.f + ')';
    }
}
