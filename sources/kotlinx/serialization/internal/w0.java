package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
public abstract class w0 implements kotlinx.serialization.descriptors.f {

    @NotNull
    private final kotlinx.serialization.descriptors.f a;
    private final int b;

    private w0(kotlinx.serialization.descriptors.f r1) {
        this.a = r1;
        this.b = 1;
    }

    public /* synthetic */ w0(kotlinx.serialization.descriptors.f r1, DefaultConstructorMarker r2) {
        this(r1);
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
        throw new IllegalArgumentException(r3 + " is not a valid list index");
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public kotlinx.serialization.descriptors.f d(int r3) {
        if (r3 < 0) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == false) goto L9;
        return this.a;
    L9:
        throw new IllegalArgumentException(("Illegal index " + r3 + ", " + i() + " expects only non-negative indices").toString());
    L4:
        r0 = false;
        goto L5
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public kotlinx.serialization.descriptors.h e() {
        return kotlinx.serialization.descriptors.i.b.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof w0) == true) goto L8;
        return false;
    L8:
        w0 r6 = (w0) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L11;
    L13:
        return false;
    L11:
        if (Intrinsics.c(i(), r6.i()) == false) goto L13;
        return true;
    }

    @Override // kotlinx.serialization.descriptors.f
    public int f() {
        return this.b;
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
        return (this.a.hashCode() * 31) + i().hashCode();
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
        return i() + '(' + this.a + ')';
    }
}
