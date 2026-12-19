package com.hiyo.grace;

import android.text.TextUtils;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class f implements j.a {

    @Metadata
    private static final class a implements j<s1, byte[]> {

        @NotNull
        public static final a a = null;

        static {
            a = new a();
        }

        private a() {
        }

        @Override // com.hiyo.grace.j
        public /* bridge */ /* synthetic */ byte[] a(Grace r1, s1 r2, g<byte[]> r3, h<byte[]> r4, com.hiyo.grace.a r5) {
            return b(r1, r2, r3, r4, r5);
        }

        @Nullable
        public byte[] b(@NotNull Grace r1, @NotNull s1 r2, @Nullable g<byte[]> r3, @Nullable h<byte[]> r4, @Nullable com.hiyo.grace.a r5) {
            Intrinsics.checkNotNullParameter(r1, "grace");
            Intrinsics.checkNotNullParameter(r2, "value");
            return r2.b();
        }
    }

    @Metadata
    private static final class b implements j<Map<String, ? extends String>, com.hiyo.grace.d> {

        @NotNull
        public static final b a = null;

        static {
            a = new b();
        }

        private b() {
        }

        @Override // com.hiyo.grace.j
        public /* bridge */ /* synthetic */ com.hiyo.grace.d a(Grace r1, Map<String, ? extends String> r2, g<com.hiyo.grace.d> r3, h<com.hiyo.grace.d> r4, com.hiyo.grace.a r5) {
            return b(r1, r2, r3, r4, r5);
        }

        @Nullable
        public com.hiyo.grace.d b(@NotNull Grace r1, @NotNull Map<String, String> r2, @Nullable g<com.hiyo.grace.d> r3, @Nullable h<com.hiyo.grace.d> r4, @Nullable com.hiyo.grace.a r5) {
            Intrinsics.checkNotNullParameter(r1, "grace");
            Intrinsics.checkNotNullParameter(r2, "value");
            y.a r6 = new y.a(null, 1, null);
            Iterator<Map.Entry<String, String>> r7 = r2.entrySet().iterator();
        L4:
            if (r7.hasNext() == false) goto L11;
            Map.Entry<String, String> r8 = r7.next();
            String r9 = r8.getKey();
            String r10 = r8.getValue();
            if (TextUtils.isEmpty(r9) == true) goto L9;
            if (r10 != null) goto L9;
            r10 = "";
        L9:
            r6.a(r9, r10);
            goto L4
        L11:
            return r6.b();
        }
    }

    @Metadata
    private static final class c implements j<com.hiyo.grace.d, com.hiyo.grace.d> {

        @NotNull
        public static final c a = null;

        static {
            a = new c();
        }

        private c() {
        }

        @Override // com.hiyo.grace.j
        public /* bridge */ /* synthetic */ com.hiyo.grace.d a(Grace r1, com.hiyo.grace.d r2, g<com.hiyo.grace.d> r3, h<com.hiyo.grace.d> r4, com.hiyo.grace.a r5) {
            return b(r1, r2, r3, r4, r5);
        }

        @Nullable
        public com.hiyo.grace.d b(@NotNull Grace r1, @Nullable com.hiyo.grace.d r2, @Nullable g<com.hiyo.grace.d> r3, @Nullable h<com.hiyo.grace.d> r4, @Nullable com.hiyo.grace.a r5) {
            Intrinsics.checkNotNullParameter(r1, "grace");
            return r2;
        }
    }

    @Metadata
    private static final class d implements j<s1, s1> {

        @NotNull
        public static final d a = null;

        static {
            a = new d();
        }

        private d() {
        }

        @Override // com.hiyo.grace.j
        public /* bridge */ /* synthetic */ s1 a(Grace r1, s1 r2, g<s1> r3, h<s1> r4, com.hiyo.grace.a r5) {
            return b(r1, r2, r3, r4, r5);
        }

        @Nullable
        public s1 b(@NotNull Grace r1, @NotNull s1 r2, @Nullable g<s1> r3, @Nullable h<s1> r4, @Nullable com.hiyo.grace.a r5) {
            Intrinsics.checkNotNullParameter(r1, "grace");
            Intrinsics.checkNotNullParameter(r2, "value");
            return r2;
        }
    }

    @Metadata
    private static final class e implements j<s1, String> {

        @NotNull
        public static final e a = null;

        static {
            a = new e();
        }

        private e() {
        }

        @Override // com.hiyo.grace.j
        public /* bridge */ /* synthetic */ String a(Grace r1, s1 r2, g<String> r3, h<String> r4, com.hiyo.grace.a r5) {
            return b(r1, r2, r3, r4, r5);
        }

        @Nullable
        public String b(@NotNull Grace r1, @NotNull s1 r2, @Nullable g<String> r3, @Nullable h<String> r4, @Nullable com.hiyo.grace.a r5) {
            Intrinsics.checkNotNullParameter(r1, "grace");
            Intrinsics.checkNotNullParameter(r2, "value");
            return r2.string();
        L5:
            return "";
        }
    }

    /* JADX INFO: renamed from: com.hiyo.grace.f$f, reason: collision with other inner class name */
    @Metadata
    private static final class C0497f implements j<s1, Void> {

        @NotNull
        public static final C0497f a = null;

        static {
            a = new C0497f();
        }

        private C0497f() {
        }

        @Override // com.hiyo.grace.j
        public /* bridge */ /* synthetic */ Void a(Grace r1, s1 r2, g<Void> r3, h<Void> r4, com.hiyo.grace.a r5) {
            return b(r1, r2, r3, r4, r5);
        }

        @Nullable
        public Void b(@NotNull Grace r1, @NotNull s1 r2, @Nullable g<Void> r3, @Nullable h<Void> r4, @Nullable com.hiyo.grace.a r5) {
            Intrinsics.checkNotNullParameter(r1, "grace");
            Intrinsics.checkNotNullParameter(r2, "value");
            r2.close();
            return null;
        }
    }

    public f() {
    }

    @Override // com.hiyo.grace.j.a
    @Nullable
    public <T> j<T, com.hiyo.grace.d> a(@Nullable com.hiyo.grace.bridge.c r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        Class<?> r5 = r4.a();
        Intrinsics.f(r5, "null cannot be cast to non-null type java.lang.reflect.Type");
        Class<?> r6 = e0.a.i(r5);
        if (com.hiyo.grace.d.class.isAssignableFrom(r6) == false) goto L10;
        c r7 = c.a;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.hiyo.grace.Converter<T of com.hiyo.grace.BuiltInConverters.requestBodyConverter, com.hiyo.grace.AndroidRequestBody?{ com.hiyo.grace.bridge.AcutalClassKt.RequestBody? }>");
        return r7;
    L10:
        if (Map.class.isAssignableFrom(r6) == false) goto L13;
        b r0 = b.a;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.hiyo.grace.Converter<T of com.hiyo.grace.BuiltInConverters.requestBodyConverter, com.hiyo.grace.AndroidRequestBody?{ com.hiyo.grace.bridge.AcutalClassKt.RequestBody? }>");
        return r0;
    L13:
        return null;
    }

    @Override // com.hiyo.grace.j.a
    @Nullable
    public <T> j<s1, T> b(@Nullable com.hiyo.grace.bridge.l r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        Object r5 = r4.a();
        Intrinsics.f(r5, "null cannot be cast to non-null type java.lang.reflect.Type");
        Type r6 = (Type) r5;
        if (Intrinsics.c(r6, s1.class) == false) goto L11;
        j<s1, T> r7 = d.a;
    L8:
        Intrinsics.f(r7, "null cannot be cast to non-null type com.hiyo.grace.Converter<com.hiyo.grace.ResponseBody, T of com.hiyo.grace.BuiltInConverters.responseConverter>");
        return r7;
    L11:
        if (Intrinsics.c(r6, Void.class) == false) goto L14;
        r7 = C0497f.a;
        goto L8
    L14:
        if (Intrinsics.c(r6, String.class) == false) goto L17;
        r7 = e.a;
        goto L8
    L17:
        if ((r6 instanceof GenericArrayType) == true) goto L19;
    L21:
        return null;
    L19:
        if (Intrinsics.c(((GenericArrayType) r6).getGenericComponentType(), Byte.TYPE) == false) goto L21;
        r7 = a.a;
        goto L8
    }

    @Override // com.hiyo.grace.j.a
    @Nullable
    public <T> n1<T> c(@Nullable com.hiyo.grace.bridge.l r1) {
        return null;
    }
}
