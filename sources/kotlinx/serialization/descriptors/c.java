package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class c implements f {

    @NotNull
    private final f a;

    @JvmField
    @NotNull
    public final kotlin.reflect.c<?> b;

    @NotNull
    private final String c;

    public c(@NotNull f r2, @NotNull kotlin.reflect.c<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "original");
        Intrinsics.checkNotNullParameter(r3, "kClass");
        this.a = r2;
        this.b = r3;
        this.c = r2.i() + '<' + r3.f() + '>';
    }

    @Override // kotlinx.serialization.descriptors.f
    public boolean b() {
        return this.a.b();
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
    public f d(int r2) {
        return this.a.d(r2);
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public h e() {
        return this.a.e();
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof c) == false) goto L5;
        c r5 = (c) r4;
    L7:
        if (r5 != null) goto L10;
        return false;
    L10:
        if (Intrinsics.c(this.a, r5.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(r5.b, this.b) == false) goto L16;
        return true;
    L16:
        return false;
    L5:
        r5 = null;
        goto L7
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
        return (this.b.hashCode() * 31) + i().hashCode();
    }

    @Override // kotlinx.serialization.descriptors.f
    @NotNull
    public String i() {
        return this.c;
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
    public String toString() {
        return "ContextDescriptor(kClass: " + this.b + ", original: " + this.a + ')';
    }
}
