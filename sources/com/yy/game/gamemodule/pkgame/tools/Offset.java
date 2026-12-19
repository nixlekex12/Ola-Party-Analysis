package com.yy.game.gamemodule.pkgame.tools;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class Offset {

    @SerializedName("x")
    private int x;

    @SerializedName("y")
    private int y;

    public Offset() {
        int r0 = 0;
        this(r0, r0, 3, null);
    }

    public Offset(int r1, int r2) {
        this.x = r1;
        this.y = r2;
    }

    public /* synthetic */ Offset(int r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = 0;
    L8:
        this(r2, r3);
    }

    public static /* synthetic */ Offset copy$default(Offset r0, int r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.x;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.y;
    L9:
        return r0.copy(r1, r2);
    }

    public final int component1() {
        return this.x;
    }

    public final int component2() {
        return this.y;
    }

    @NotNull
    public final Offset copy(int r2, int r3) {
        return new Offset(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Offset) == true) goto L8;
        return false;
    L8:
        Offset r6 = (Offset) r5;
        if (this.x == r6.x) goto L12;
        return false;
    L12:
        if (this.y == r6.y) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public int hashCode() {
        return (this.x * 31) + this.y;
    }

    public final void setX(int r1) {
        this.x = r1;
    }

    public final void setY(int r1) {
        this.y = r1;
    }

    @NotNull
    public String toString() {
        return "Offset(x=" + this.x + ", y=" + this.y + ')';
    }
}
