package com.yy.game.gamemodule.pkgame.gameresult.pkevent;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.ymicro.api.pkgameactivity.CardInfo;
import net.ihago.ymicro.api.pkgameactivity.DanInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    @NotNull
    private final CardInfo a;
    private final boolean b;

    @NotNull
    private final b c;

    @NotNull
    private final DanInfo d;
    private final boolean e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;

    public f(@NotNull CardInfo r2, boolean r3, @NotNull b r4, @NotNull DanInfo r5, boolean r6, int r7, int r8, int r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r2, "useCard");
        Intrinsics.checkNotNullParameter(r4, "gradeType");
        Intrinsics.checkNotNullParameter(r5, "levelInfo");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
    }

    public final int a() {
        return this.g;
    }

    @NotNull
    public final b b() {
        return this.c;
    }

    @NotNull
    public final DanInfo c() {
        return this.d;
    }

    public final int d() {
        return this.i;
    }

    public final int e() {
        return this.j;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f) == true) goto L8;
        return false;
    L8:
        f r6 = (f) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r6.e) goto L24;
        return false;
    L24:
        if (this.f == r6.f) goto L27;
        return false;
    L27:
        if (this.g == r6.g) goto L30;
        return false;
    L30:
        if (this.h == r6.h) goto L33;
        return false;
    L33:
        if (this.i == r6.i) goto L36;
        return false;
    L36:
        if (this.j == r6.j) goto L38;
        return false;
    L38:
        return true;
    }

    public final int f() {
        return this.f;
    }

    public final int g() {
        return this.h;
    }

    @NotNull
    public final CardInfo h() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        boolean r1 = this.b;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (((((r0 + r3) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        boolean r5 = this.e;
        if (r5 == true) goto L10;
        r2 = r5;
    L10:
        return ((((((((((r4 + r2) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j;
    }

    public final boolean i() {
        return this.e;
    }

    public final boolean j() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "PkEventResult(useCard=" + this.a + ", isWin=" + this.b + ", gradeType=" + this.c + ", levelInfo=" + this.d + ", isStreak=" + this.e + ", streakCount=" + this.f + ", fromScore=" + this.g + ", toScore=" + this.h + ", nextLevelScore=" + this.i + ", percent=" + this.j + ')';
    }
}
