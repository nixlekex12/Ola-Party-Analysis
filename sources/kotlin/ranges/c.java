package kotlin.ranges;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c extends kotlin.ranges.a implements f<Character> {

    @NotNull
    public static final a f = null;

    @NotNull
    private static final c g = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
        g = new c(1, 0);
    }

    public c(char r2, char r3) {
        super(r2, r3, 1);
    }

    @Override // kotlin.ranges.f
    public /* bridge */ /* synthetic */ Comparable a() {
        return h();
    }

    @Override // kotlin.ranges.f
    public /* bridge */ /* synthetic */ Comparable b() {
        return i();
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof c) == true) goto L5;
    L13:
        return false;
    L5:
        if (isEmpty() == true) goto L7;
    L8:
        c r4 = (c) r3;
        if (d() != r4.d()) goto L13;
        if (e() != r4.e()) goto L13;
    L12:
        return true;
    L7:
        if (((c) r3).isEmpty() == true) goto L12;
        goto L8
    }

    public boolean g(char r2) {
        if (Intrinsics.h(d(), r2) <= 0) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.h(r2, e()) > 0) goto L7;
        return true;
    }

    @NotNull
    public Character h() {
        return Character.valueOf(e());
    }

    public int hashCode() {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        return (d() * 31) + e();
    }

    @NotNull
    public Character i() {
        return Character.valueOf(d());
    }

    public boolean isEmpty() {
        if (Intrinsics.h(d(), e()) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public String toString() {
        return d() + ".." + e();
    }
}
