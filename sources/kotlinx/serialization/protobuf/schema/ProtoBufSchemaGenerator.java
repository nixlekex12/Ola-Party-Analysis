package kotlinx.serialization.protobuf.schema;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
public final class ProtoBufSchemaGenerator {

    @NotNull
    public static final ProtoBufSchemaGenerator a = null;

    @NotNull
    private static final b b = null;

    @NotNull
    private static final Regex c = null;

    @Metadata
    private static final class a implements f {

        @NotNull
        private final f a;
        private final boolean b;

        public a(@NotNull f r2) {
            Intrinsics.checkNotNullParameter(r2, "original");
            this.a = r2;
        }

        @Override // kotlinx.serialization.descriptors.f
        public boolean b() {
            return this.b;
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
            return this.a.i();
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

    @Metadata
    private static final class b {

        @NotNull
        private final f a;
        private final boolean b;

        @Nullable
        private final String c;

        @Nullable
        private final String d;

        @Nullable
        private final String e;

        public b(@NotNull f r2, boolean r3, @Nullable String r4, @Nullable String r5, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r2, "descriptor");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        public /* synthetic */ b(f r7, boolean r8, String r9, String r10, String r11, int r12, DefaultConstructorMarker r13) {
            if ((r12 & 2) == 0) goto L5;
            boolean r2 = false;
        L7:
            if ((r12 & 4) == 0) goto L9;
            String r3 = null;
        L11:
            if ((r12 & 8) == 0) goto L13;
            String r4 = null;
        L15:
            if ((r12 & 16) == 0) goto L17;
            String r5 = null;
        L18:
            this(r7, r2, r3, r4, r5);
            return;
        L17:
            r5 = r11;
            goto L18
        L13:
            r4 = r10;
            goto L15
        L9:
            r3 = r9;
            goto L11
        L5:
            r2 = r8;
            goto L7
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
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

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        public int hashCode() {
            int r0 = this.a.hashCode() * 31;
            boolean r1 = this.b;
            ?? r2 = r1;
            if (r1 == false) goto L5;
            r2 = 1;
        L5:
            int r3 = (r0 + r2) * 31;
            String r4 = this.c;
            int r5 = 0;
            if (r4 != null) goto L8;
            int r6 = 0;
        L9:
            int r7 = (r3 + r6) * 31;
            String r8 = this.d;
            if (r8 != null) goto L12;
            int r9 = 0;
        L13:
            int r10 = (r7 + r9) * 31;
            String r11 = this.e;
            if (r11 == null) goto L18;
            r5 = r11.hashCode();
        L18:
            return r10 + r5;
        L12:
            r9 = r8.hashCode();
            goto L13
        L8:
            r6 = r4.hashCode();
            goto L9
        }

        @NotNull
        public String toString() {
            return "TypeDefinition(descriptor=" + this.a + ", isSynthetic=" + this.b + ", ability=" + this.c + ", containingMessageName=" + this.d + ", fieldName=" + this.e + ')';
        }
    }

    static {
        a = new ProtoBufSchemaGenerator();
        b = new b(SerialDescriptorsKt.b("KotlinxSerializationPolymorphic", new f[0], ProtoBufSchemaGenerator$SyntheticPolymorphicType$1.INSTANCE), true, "polymorphic types", null, null, 24, null);
        c = new Regex("[A-Za-z][A-Za-z0-9_]*");
    }

    private ProtoBufSchemaGenerator() {
    }

    public static final /* synthetic */ a a(ProtoBufSchemaGenerator r0, f r1) {
        return r0.b(r1);
    }

    private final a b(f r2) {
        return new a(r2);
    }
}
