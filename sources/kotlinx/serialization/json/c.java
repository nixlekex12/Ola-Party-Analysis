package kotlinx.serialization.json;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.Serializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializer
@PublishedApi
public final class c implements kotlinx.serialization.c<b> {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    @Metadata
    private static final class a implements kotlinx.serialization.descriptors.f {

        @NotNull
        public static final a b = null;

        @NotNull
        private static final String c = null;
        private final /* synthetic */ kotlinx.serialization.descriptors.f a;

        static {
            b = new a();
            c = "kotlinx.serialization.json.JsonArray";
        }

        private a() {
            this.a = kotlinx.serialization.builtins.a.h(JsonElementSerializer.a).getDescriptor();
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
        public kotlinx.serialization.descriptors.f d(int r2) {
            return this.a.d(r2);
        }

        @Override // kotlinx.serialization.descriptors.f
        @NotNull
        public kotlinx.serialization.descriptors.h e() {
            return this.a.e();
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

        @Override // kotlinx.serialization.descriptors.f
        @NotNull
        public String i() {
            return c;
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
    }

    static {
        a = new c();
        b = a.b;
    }

    private c() {
    }

    @NotNull
    public b a(@NotNull kotlinx.serialization.encoding.e r3) {
        Intrinsics.checkNotNullParameter(r3, "decoder");
        j.b(r3);
        return new b((List) kotlinx.serialization.builtins.a.h(JsonElementSerializer.a).deserialize(r3));
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        Intrinsics.checkNotNullParameter(r3, "value");
        j.c(r2);
        kotlinx.serialization.builtins.a.h(JsonElementSerializer.a).serialize(r2, r3);
    }

    @Override // kotlinx.serialization.b
    public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
        return a(r1);
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.g
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
        b(r1, (b) r2);
    }
}
