package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class r extends q {

    @SourceDebugExtension
    public static final class a implements Iterable<Character>, kotlin.jvm.internal.markers.a {
        final /* synthetic */ CharSequence a;

        public a(CharSequence r1) {
            this.a = r1;
        }

        @Override // java.lang.Iterable
        @NotNull
        public Iterator<Character> iterator() {
            return StringsKt__StringsKt.j0(this.a);
        }
    }

    public r() {
    }

    @NotNull
    public static Iterable<Character> k1(@NotNull CharSequence r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof String) == false) goto L12;
        if (r1.length() != 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == false) goto L12;
        return kotlin.collections.r.m();
    L7:
        r0 = false;
    L12:
        return new a(r1);
    }

    @NotNull
    public static String l1(@NotNull String r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 < 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        String r3 = r1.substring(kotlin.ranges.l.f(r2, r1.length()));
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).substring(startIndex)");
        return r3;
    L10:
        throw new IllegalArgumentException(("Requested character count " + r2 + " is less than zero.").toString());
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public static String m1(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r3 < 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L10;
        return h.s1(r2, kotlin.ranges.l.c(r2.length() - r3, 0));
    L10:
        throw new IllegalArgumentException(("Requested character count " + r3 + " is less than zero.").toString());
    L5:
        r1 = false;
        goto L6
    }

    @Nullable
    public static Character n1(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r2.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return null;
    L9:
        return Character.valueOf(r2.charAt(0));
    L5:
        r0 = false;
        goto L6
    }

    @Nullable
    public static Character o1(@NotNull CharSequence r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 >= 0) goto L5;
    L7:
        return null;
    L5:
        if (r2 > h.b0(r1)) goto L7;
        return Character.valueOf(r1.charAt(r2));
    }

    public static char p1(@NotNull CharSequence r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L10;
        return r1.charAt(h.b0(r1));
    L10:
        throw new NoSuchElementException("Char sequence is empty.");
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public static CharSequence q1(@NotNull CharSequence r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        StringBuilder r2 = new StringBuilder(r1).reverse();
        Intrinsics.checkNotNullExpressionValue(r2, "StringBuilder(this).reverse()");
        return r2;
    }

    public static char r1(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.length();
        if (r0 == 0) goto L11;
        if (r0 != 1) goto L9;
        return r2.charAt(0);
    L9:
        throw new IllegalArgumentException("Char sequence has more than one element.");
    L11:
        throw new NoSuchElementException("Char sequence is empty.");
    }

    @NotNull
    public static String s1(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r3 < 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L10;
        String r4 = r2.substring(0, kotlin.ranges.l.f(r3, r2.length()));
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String…ing(startIndex, endIndex)");
        return r4;
    L10:
        throw new IllegalArgumentException(("Requested character count " + r3 + " is less than zero.").toString());
    L5:
        r1 = false;
        goto L6
    }
}
