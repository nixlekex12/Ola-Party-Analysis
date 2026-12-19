package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class t1 implements kotlinx.serialization.descriptors.f, n {

    @NotNull
    private final kotlinx.serialization.descriptors.f a;

    @NotNull
    private final String b;

    @NotNull
    private final Set<String> c;

    public t1(@NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r3, "original");
        this.a = r3;
        this.b = r3.i() + '?';
        this.c = j1.a(r3);
    }

    @Override // kotlinx.serialization.internal.n
    @NotNull
    public Set<String> a() {
        return this.c;
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean b() {
        return true;
    }

    @Override // kotlinx.serialization.descriptors.f
    @ExperimentalSerializationApi
    public int c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        return this.a.c(r2);
    }

    @Override // kotlinx.serialization.descriptors.f
    @ExperimentalSerializationApi
    @NotNull
    public kotlinx.serialization.descriptors.f d(int r2) {
        return this.a.d(r2);
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public kotlinx.serialization.descriptors.h e() {
        return this.a.e();
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof t1) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((t1) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // kotlinx.serialization.descriptors.f
    public int f() {
        return this.a.f();
    }

    @Override // kotlinx.serialization.descriptors.f
    @ExperimentalSerializationApi
    @NotNull
    public String g(int r2) {
        return this.a.g(r2);
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public List<Annotation> getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // kotlinx.serialization.descriptors.f
    @ExperimentalSerializationApi
    @NotNull
    public List<Annotation> h(int r2) {
        return this.a.h(r2);
    }

    public int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public String i() {
        return this.b;
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean isInline() {
        return this.a.isInline();
    }

    @Override // kotlinx.serialization.descriptors.f
    @ExperimentalSerializationApi
    public boolean j(int r2) {
        return this.a.j(r2);
    }

    @NotNull
    public final kotlinx.serialization.descriptors.f k() {
        return this.a;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.a);
        r0.append('?');
        return r0.toString();
    }
}
