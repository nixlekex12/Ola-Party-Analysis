package kotlinx.serialization.json;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class j {

    @Metadata
    public static final class a implements kotlinx.serialization.descriptors.f {

        @NotNull
        private final kotlin.j a;

        a(Function0<? extends kotlinx.serialization.descriptors.f> r1) {
            this.a = kotlin.k.b(r1);
        }

        private final kotlinx.serialization.descriptors.f a() {
            return (kotlinx.serialization.descriptors.f) this.a.getValue();
        }

        @Override // kotlinx.serialization.descriptors.f
        public boolean b() {
            return kotlinx.serialization.descriptors.f.a.c(this);
        }

        @Override // kotlinx.serialization.descriptors.f
        public int c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "name");
            return a().c(r2);
        }

        @Override // kotlinx.serialization.descriptors.f
        @NotNull
        public kotlinx.serialization.descriptors.f d(int r2) {
            return a().d(r2);
        }

        @Override // kotlinx.serialization.descriptors.f
        @NotNull
        public kotlinx.serialization.descriptors.h e() {
            return a().e();
        }

        @Override // kotlinx.serialization.descriptors.f
        public int f() {
            return a().f();
        }

        @Override // kotlinx.serialization.descriptors.f
        @NotNull
        public String g(int r2) {
            return a().g(r2);
        }

        @Override // kotlinx.serialization.descriptors.f
        @NotNull
        public List<Annotation> getAnnotations() {
            return kotlinx.serialization.descriptors.f.a.a(this);
        }

        @Override // kotlinx.serialization.descriptors.f
        @NotNull
        public List<Annotation> h(int r2) {
            return a().h(r2);
        }

        @Override // kotlinx.serialization.descriptors.f
        @NotNull
        public String i() {
            return a().i();
        }

        @Override // kotlinx.serialization.descriptors.f
        public boolean isInline() {
            return kotlinx.serialization.descriptors.f.a.b(this);
        }

        @Override // kotlinx.serialization.descriptors.f
        public boolean j(int r2) {
            return a().j(r2);
        }
    }

    public static final /* synthetic */ kotlinx.serialization.descriptors.f a(Function0 r0) {
        return f(r0);
    }

    public static final /* synthetic */ void b(kotlinx.serialization.encoding.e r0) {
        g(r0);
    }

    public static final /* synthetic */ void c(kotlinx.serialization.encoding.f r0) {
        h(r0);
    }

    @NotNull
    public static final f d(@NotNull kotlinx.serialization.encoding.e r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if ((r3 instanceof f) == false) goto L5;
        f r0 = (f) r3;
    L6:
        if (r0 == null) goto L9;
        return r0;
    L9:
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + z.b(r3.getClass()));
    L5:
        r0 = null;
        goto L6
    }

    @NotNull
    public static final k e(@NotNull kotlinx.serialization.encoding.f r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if ((r3 instanceof k) == false) goto L5;
        k r0 = (k) r3;
    L6:
        if (r0 == null) goto L9;
        return r0;
    L9:
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + z.b(r3.getClass()));
    L5:
        r0 = null;
        goto L6
    }

    private static final kotlinx.serialization.descriptors.f f(Function0<? extends kotlinx.serialization.descriptors.f> r1) {
        return new a(r1);
    }

    private static final void g(kotlinx.serialization.encoding.e r0) {
        d(r0);
    }

    private static final void h(kotlinx.serialization.encoding.f r0) {
        e(r0);
    }
}
