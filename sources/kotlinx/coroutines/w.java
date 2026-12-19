package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class w {

    @JvmField
    @Nullable
    public final Object a;

    @JvmField
    @Nullable
    public final j b;

    @JvmField
    @Nullable
    public final Function1<Throwable, Unit> c;

    @JvmField
    @Nullable
    public final Object d;

    @JvmField
    @Nullable
    public final Throwable e;

    /* JADX WARN: Multi-variable type inference failed */
    public w(@Nullable Object r1, @Nullable j r2, @Nullable Function1<? super Throwable, Unit> r3, @Nullable Object r4, @Nullable Throwable r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    public /* synthetic */ w(Object r8, j r9, Function1 r10, Object r11, Throwable r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 2) == 0) goto L5;
        j r3 = null;
    L7:
        if ((r13 & 4) == 0) goto L9;
        Function1 r4 = null;
    L11:
        if ((r13 & 8) == 0) goto L13;
        Object r5 = null;
    L15:
        if ((r13 & 16) == 0) goto L17;
        Throwable r6 = null;
    L18:
        this(r8, r3, r4, r5, r6);
        return;
    L17:
        r6 = r12;
        goto L18
    L13:
        r5 = r11;
        goto L15
    L9:
        r4 = r10;
        goto L11
    L5:
        r3 = r9;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ w b(w r3, Object r4, j r5, Function1 r6, Object r7, Throwable r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.a;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = r3.b;
    L8:
        j r11 = r5;
        if ((r9 & 4) == 0) goto L11;
        r6 = r3.c;
    L11:
        Function1 r0 = r6;
        if ((r9 & 8) == 0) goto L14;
        r7 = r3.d;
    L14:
        Object r1 = r7;
        if ((r9 & 16) == 0) goto L17;
        r8 = r3.e;
    L17:
        Object r12 = r4;
        return r3.a(r12, r11, r0, r1, r8);
    }

    @NotNull
    public final w a(@Nullable Object r8, @Nullable j r9, @Nullable Function1<? super Throwable, Unit> r10, @Nullable Object r11, @Nullable Throwable r12) {
        return new w(r8, r9, r10, r11, r12);
    }

    public final boolean c() {
        if (this.e == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final void d(@NotNull m<?> r2, @NotNull Throwable r3) {
        j r0 = this.b;
        if (r0 == null) goto L5;
        r2.k(r0, r3);
    L5:
        Function1<Throwable, Unit> r1 = this.c;
        if (r1 == null) goto L9;
        r2.l(r1, r3);
        return;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof w) == true) goto L8;
        return false;
    L8:
        w r6 = (w) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        Object r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        j r4 = this.b;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        Function1<Throwable, Unit> r7 = this.c;
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        int r9 = (r6 + r8) * 31;
        Object r10 = this.d;
        if (r10 != null) goto L17;
        int r11 = 0;
    L18:
        int r12 = (r9 + r11) * 31;
        Throwable r13 = this.e;
        if (r13 == null) goto L23;
        r1 = r13.hashCode();
    L23:
        return r12 + r1;
    L17:
        r11 = r10.hashCode();
        goto L18
    L13:
        r8 = r7.hashCode();
        goto L14
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }
}
