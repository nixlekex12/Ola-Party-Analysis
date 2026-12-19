package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class a1 implements kotlinx.serialization.descriptors.f {

    @NotNull
    private final String a;

    @NotNull
    private final kotlinx.serialization.descriptors.f b;

    @NotNull
    private final kotlinx.serialization.descriptors.f c;
    private final int d;

    private a1(String r1, kotlinx.serialization.descriptors.f r2, kotlinx.serialization.descriptors.f r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = 2;
    }

    public /* synthetic */ a1(String r1, kotlinx.serialization.descriptors.f r2, kotlinx.serialization.descriptors.f r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean b() {
        return kotlinx.serialization.descriptors.f.a.c(this);
    }

    @Override // kotlinx.serialization.descriptors.f
    public int c(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "name");
        Integer r0 = kotlin.text.h.n(r3);
        if (r0 == null) goto L7;
        return r0.intValue();
    L7:
        throw new IllegalArgumentException(r3 + " is not a valid map index");
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public kotlinx.serialization.descriptors.f d(int r3) {
        if (r3 < 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L16;
        int r4 = r3 % 2;
        if (r4 == 0) goto L14;
        if (r4 != 1) goto L12;
        return this.c;
    L12:
        throw new IllegalStateException("Unreached".toString());
    L14:
        return this.b;
    L16:
        throw new IllegalArgumentException(("Illegal index " + r3 + ", " + i() + " expects only non-negative indices").toString());
    L5:
        r1 = false;
        goto L6
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public kotlinx.serialization.descriptors.h e() {
        return kotlinx.serialization.descriptors.i.c.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a1) == true) goto L8;
        return false;
    L8:
        a1 r6 = (a1) r5;
        if (Intrinsics.c(i(), r6.i()) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @Override // kotlinx.serialization.descriptors.f
    public int f() {
        return this.d;
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public String g(int r1) {
        return String.valueOf(r1);
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public List<Annotation> getAnnotations() {
        return kotlinx.serialization.descriptors.f.a.a(this);
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public List<Annotation> h(int r3) {
        if (r3 < 0) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == false) goto L9;
        return kotlin.collections.r.m();
    L9:
        throw new IllegalArgumentException(("Illegal index " + r3 + ", " + i() + " expects only non-negative indices").toString());
    L4:
        r0 = false;
        goto L5
    }

    public int hashCode() {
        return (((i().hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public String i() {
        return this.a;
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean isInline() {
        return kotlinx.serialization.descriptors.f.a.b(this);
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean j(int r3) {
        if (r3 < 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        return false;
    L9:
        throw new IllegalArgumentException(("Illegal index " + r3 + ", " + i() + " expects only non-negative indices").toString());
    L5:
        r1 = false;
        goto L6
    }

    @NotNull
    public String toString() {
        return i() + '(' + this.b + ", " + this.c + ')';
    }
}
