package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Triple<A, B, C> implements Serializable {
    private final A first;
    private final B second;
    private final C third;

    public Triple(A r1, B r2, C r3) {
        this.first = r1;
        this.second = r2;
        this.third = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Triple copy$default(Triple r0, Object r1, Object r2, Object r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.first;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.second;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.third;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final A component1() {
        return this.first;
    }

    public final B component2() {
        return this.second;
    }

    public final C component3() {
        return this.third;
    }

    @NotNull
    public final Triple<A, B, C> copy(A r2, B r3, C r4) {
        return new Triple(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Triple) == true) goto L8;
        return false;
    L8:
        Triple r6 = (Triple) r5;
        if (Intrinsics.c(this.first, r6.first) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.second, r6.second) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.third, r6.third) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final A getFirst() {
        return this.first;
    }

    public final B getSecond() {
        return this.second;
    }

    public final C getThird() {
        return this.third;
    }

    public int hashCode() {
        A r0 = this.first;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        B r4 = this.second;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        C r7 = this.third;
        if (r7 == null) goto L15;
        r1 = r7.hashCode();
    L15:
        return r6 + r1;
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return '(' + this.first + ", " + this.second + ", " + this.third + ')';
    }
}
