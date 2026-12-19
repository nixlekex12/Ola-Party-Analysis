package kotlin.text;

import kotlin.KotlinNothingValueException;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@JvmName
public final class x {
    @SinceKotlin
    @WasExperimental
    public static final byte a(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        kotlin.p r0 = b(r1);
        if (r0 != null) goto L5;
        o.m(r1);
        throw new KotlinNothingValueException();
    L5:
        return r0.f();
    }

    @SinceKotlin
    @WasExperimental
    @Nullable
    public static final kotlin.p b(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return c(r1, 10);
    }

    @SinceKotlin
    @WasExperimental
    @Nullable
    public static final kotlin.p c(@NotNull String r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        kotlin.r r3 = f(r1, r2);
        if (r3 == null) goto L9;
        int r4 = r3.f();
        if (t.a(r4, kotlin.r.b(255)) <= 0) goto L8;
        return null;
    L8:
        return kotlin.p.a(kotlin.p.b((byte) r4));
    L9:
        return null;
    }

    @SinceKotlin
    @WasExperimental
    public static final int d(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        kotlin.r r0 = e(r1);
        if (r0 != null) goto L5;
        o.m(r1);
        throw new KotlinNothingValueException();
    L5:
        return r0.f();
    }

    @SinceKotlin
    @WasExperimental
    @Nullable
    public static final kotlin.r e(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return f(r1, 10);
    }

    @SinceKotlin
    @WasExperimental
    @Nullable
    public static final kotlin.r f(@NotNull String r10, int r11) {
        Intrinsics.checkNotNullParameter(r10, "<this>");
        CharsKt.checkRadix(r11);
        int r0 = r10.length();
        if (r0 != 0) goto L5;
        return null;
    L5:
        int r3 = 0;
        char r4 = r10.charAt(0);
        int r6 = 1;
        if (Intrinsics.h(r4, 48) >= 0) goto L11;
        if (r0 != 1) goto L9;
    L10:
        return null;
    L9:
        if (r4 != '+') goto L10;
    L12:
        int r5 = kotlin.r.b(r11);
        int r7 = 119304647;
    L13:
        if (r6 >= r0) goto L28;
        int r8 = CharsKt__CharJVMKt.a(r10.charAt(r6), r11);
        if (r8 < 0) goto L16;
        if (t.a(r3, r7) <= 0) goto L23;
        if (r7 != 119304647) goto L22;
        r7 = w.a(-1, r5);
        if (t.a(r3, r7) <= 0) goto L23;
    L22:
        return null;
    L23:
        int r9 = kotlin.r.b(r3 * r5);
        int r12 = kotlin.r.b(kotlin.r.b(r8) + r9);
        if (t.a(r12, r9) < 0) goto L25;
        r6 = r6 + 1;
        r3 = r12;
        goto L13
    L25:
        return null;
    L16:
        return null;
    L28:
        return kotlin.r.a(r3);
    L11:
        r6 = 0;
        goto L12
    }

    @SinceKotlin
    @WasExperimental
    public static final long g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        kotlin.t r0 = h(r2);
        if (r0 != null) goto L5;
        o.m(r2);
        throw new KotlinNothingValueException();
    L5:
        return r0.f();
    }

    @SinceKotlin
    @WasExperimental
    @Nullable
    public static final kotlin.t h(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return i(r1, 10);
    }

    @SinceKotlin
    @WasExperimental
    @Nullable
    public static final kotlin.t i(@NotNull String r19, int r20) {
        Intrinsics.checkNotNullParameter(r19, "<this>");
        CharsKt.checkRadix(r20);
        int r2 = r19.length();
        if (r2 != 0) goto L5;
        return null;
    L5:
        long r4 = -1;
        int r6 = 0;
        char r7 = r19.charAt(0);
        if (Intrinsics.h(r7, 48) >= 0) goto L13;
        if (r2 != 1) goto L9;
    L12:
        return null;
    L9:
        if (r7 != '+') goto L12;
        r6 = 1;
    L13:
        long r9 = kotlin.t.b(r20);
        long r11 = 0;
        long r13 = 512409557603043100L;
    L14:
        if (r6 >= r2) goto L30;
        int r15 = CharsKt__CharJVMKt.a(r19.charAt(r6), r20);
        if (r15 < 0) goto L17;
        if (u.a(r11, r13) > 0) goto L21;
    L25:
        long r12 = kotlin.t.b(r11 * r9);
        long r5 = kotlin.t.b(kotlin.t.b(((long) kotlin.r.b(r15)) & 4294967295L) + r12);
        if (u.a(r5, r12) < 0) goto L27;
        r6 = r6 + 1;
        r11 = r5;
        r4 = -1;
        goto L14
    L27:
        return null;
    L21:
        if (r13 != 512409557603043100L) goto L24;
        r13 = v.a(r4, r9);
        if (u.a(r11, r13) <= 0) goto L25;
    L24:
        return null;
    L17:
        return null;
    L30:
        return kotlin.t.a(r11);
    }

    @SinceKotlin
    @WasExperimental
    public static final short j(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        kotlin.w r0 = k(r1);
        if (r0 != null) goto L5;
        o.m(r1);
        throw new KotlinNothingValueException();
    L5:
        return r0.f();
    }

    @SinceKotlin
    @WasExperimental
    @Nullable
    public static final kotlin.w k(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return l(r1, 10);
    }

    @SinceKotlin
    @WasExperimental
    @Nullable
    public static final kotlin.w l(@NotNull String r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        kotlin.r r3 = f(r1, r2);
        if (r3 == null) goto L9;
        int r4 = r3.f();
        if (t.a(r4, kotlin.r.b(65535)) <= 0) goto L8;
        return null;
    L8:
        return kotlin.w.a(kotlin.w.b((short) r4));
    L9:
        return null;
    }
}
