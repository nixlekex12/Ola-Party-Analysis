package com.hiyo.grace.dns;

import com.hago.kmmbase.KsJsonUtils;
import com.hago.kmmbase.LocalStorage;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class RedirectHostResolver extends com.hiyo.grace.dns.b {

    @NotNull
    public static final a d = null;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final com.hago.kmmbase.k c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    @Serializable
    public static final class b {

        @NotNull
        public static final C0495b Companion = null;

        @NotNull
        private String a;
        private long b;

        @Nullable
        private List<String> c;
        private long d;
        private boolean e;

        @Metadata
        @Deprecated
        public static final class a implements g0<b> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.dns.RedirectHostResolver.RedirectIPBundle", r0, 4);
                r1.l("mHost", false);
                r1.l("mTTL", true);
                r1.l("mIps", true);
                r1.l("mStart", true);
                b = r1;
            }

            private a() {
            }

            @NotNull
            public b a(@NotNull kotlinx.serialization.encoding.e r24) {
                Intrinsics.checkNotNullParameter(r24, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r24.b(r1);
                String r3 = null;
                if (r0.m() == false) goto L5;
                String r2 = r0.k(r1, 0);
                long r6 = r0.g(r1, 1);
                Object r4 = r0.l(r1, 2, new kotlinx.serialization.internal.f(z1.a), null);
                String r16 = r2;
                long r20 = r0.g(r1, 3);
                long r17 = r6;
                int r15 = 15;
            L21:
                r0.c(r1);
                return new b(r15, r16, r17, (List) r4, r20, null);
            L5:
                long r8 = 0;
                Object r5 = null;
                long r10 = 0;
                int r12 = 0;
                boolean r13 = true;
            L6:
                if (r13 == false) goto L20;
                int r14 = r0.S(r1);
                if (r14 != (-1)) goto L9;
                r13 = false;
                goto L6
            L9:
                if (r14 != 0) goto L10;
                r3 = r0.k(r1, 0);
                r12 = r12 | 1;
                goto L6
            L10:
                if (r14 != 1) goto L11;
                r10 = r0.g(r1, 1);
                r12 = r12 | 2;
                goto L6
            L11:
                if (r14 != 2) goto L12;
                r5 = r0.l(r1, 2, new kotlinx.serialization.internal.f(z1.a), r5);
                r12 = r12 | 4;
                goto L6
            L12:
                if (r14 != 3) goto L15;
                r8 = r0.g(r1, 3);
                r12 = r12 | 8;
                goto L6
            L15:
                throw new UnknownFieldException(r14);
            L20:
                r16 = r3;
                r20 = r8;
                r17 = r10;
                r15 = r12;
                r4 = r5;
                goto L21
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull b r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                b.c(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r1 = z1.a;
                z0 r2 = z0.a;
                return new kotlinx.serialization.c[]{r1, r2, kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(r1)), r2};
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

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        /* JADX INFO: renamed from: com.hiyo.grace.dns.RedirectHostResolver$b$b, reason: collision with other inner class name */
        @Metadata
        public static final class C0495b {
            private C0495b() {
            }

            public /* synthetic */ C0495b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final b a(@NotNull f r14, @NotNull String r15) {
                Intrinsics.checkNotNullParameter(r14, "context");
                Intrinsics.checkNotNullParameter(r15, "host");
                LocalStorage r1 = com.hiyo.grace.bridge.d.e();     // Catch: Exception -> L17
                String r2 = "";
                if (r1 == null) goto L10;
                String r3 = (String) r1.a("dns_redirect_" + r15, "");     // Catch: Exception -> L17
                if (r3 == null) goto L10;
                r2 = r3;
            L10:
                r14.i("RedirectHostResolver", "get direct cache from host: " + r15 + ": " + r2);     // Catch: Exception -> L17
                if (r2.length() <= 0) goto L13;
                boolean r4 = true;
            L14:
                if (r4 == false) goto L20;
                kotlinx.serialization.json.a r5 = KsJsonUtils.a.a();     // Catch: Exception -> L17
                return (b) r5.d(kotlinx.serialization.h.b(r5.a(), z.m(b.class)), r2);
            L20:
                return new b(r15, 0, null, 0, false, 30, null);
            L13:
                r4 = false;
            L17:
                e = move-exception;
                r14.e("RedirectHostResolver", "get cache error", e);
                goto L20
            }

            @NotNull
            public final kotlinx.serialization.c<b> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new C0495b(null);
        }

        @Deprecated
        public /* synthetic */ b(int r2, @SerialName String r3, @SerialName long r4, @SerialName List r6, @SerialName long r7, u1 r9) {
            if (1 == (r2 & 1)) goto L5;
            k1.a(r2, 1, a.a.getDescriptor());
        L5:
            this.a = r3;
            if ((r2 & 2) != 0) goto L8;
            this.b = 0;
        L10:
            if ((r2 & 4) != 0) goto L12;
            this.c = null;
        L14:
            if ((r2 & 8) != 0) goto L16;
            this.d = com.hago.kmmbase.o.a.a();
        L17:
            this.e = false;
            return;
        L16:
            this.d = r7;
            goto L17
        L12:
            this.c = r6;
            goto L14
        L8:
            this.b = r4;
            goto L10
        }

        public b(@NotNull String r2, long r3, @Nullable List<String> r5, long r6, boolean r8) {
            Intrinsics.checkNotNullParameter(r2, "mHost");
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
            this.e = r8;
        }

        public /* synthetic */ b(String r7, long r8, List r10, long r11, boolean r13, int r14, DefaultConstructorMarker r15) {
            if ((r14 & 2) == 0) goto L5;
            long r0 = 0;
        L7:
            if ((r14 & 4) == 0) goto L9;
            List r2 = null;
        L11:
            if ((r14 & 8) == 0) goto L13;
            long r3 = com.hago.kmmbase.o.a.a();
        L15:
            if ((r14 & 16) == 0) goto L17;
            boolean r5 = false;
        L18:
            this(r7, r0, r2, r3, r5);
            return;
        L17:
            r5 = r13;
            goto L18
        L13:
            r3 = r11;
            goto L15
        L9:
            r2 = r10;
            goto L11
        L5:
            r0 = r8;
            goto L7
        }

        @JvmStatic
        public static final void c(@NotNull b r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
            Intrinsics.checkNotNullParameter(r8, "self");
            Intrinsics.checkNotNullParameter(r9, "output");
            Intrinsics.checkNotNullParameter(r10, "serialDesc");
            boolean r1 = false;
            r9.C(r10, 0, r8.a);
            if (r9.E(r10, 1) == false) goto L6;
        L4:
            boolean r2 = true;
        L9:
            if (r2 == false) goto L12;
            r9.I(r10, 1, r8.b);
        L12:
            if (r9.E(r10, 2) == false) goto L15;
        L13:
            boolean r3 = true;
        L18:
            if (r3 == false) goto L21;
            r9.N(r10, 2, new kotlinx.serialization.internal.f(z1.a), r8.c);
        L21:
            if (r9.E(r10, 3) == false) goto L24;
        L22:
            r1 = true;
        L26:
            if (r1 == false) goto L29;
            r9.I(r10, 3, r8.d);
            return;
        L29:
            return;
        L24:
            if (r8.d == com.hago.kmmbase.o.a.a()) goto L26;
        L15:
            if (r8.c != null) goto L13;
            r3 = false;
            goto L18
        L6:
            if (r8.b != 0) goto L4;
            r2 = false;
            goto L9
        }

        @Nullable
        public final List<String> a(@NotNull f r9) {
            Intrinsics.checkNotNullParameter(r9, "context");
            if (this.e == true) goto L20;
            List<String> r0 = this.c;
            if (r0 != null) goto L7;
        L10:
            boolean r1 = true;
        L11:
            if (r1 == true) goto L20;
            long r2 = com.hago.kmmbase.o.a.a();
            long r4 = this.d;
            if (r2 >= r4) goto L15;
        L16:
            this.e = true;
            r9.i("RedirectHostResolver", this.a + " is expired, remove form cache");
            LocalStorage r10 = com.hiyo.grace.bridge.d.e();
            if (r10 == null) goto L20;
            r10.d("dns_redirect_" + this.a);
            goto L20
        L15:
            if (r2 <= (r4 + this.b)) goto L20;
        L7:
            if (r0.isEmpty() == true) goto L10;
            r1 = false;
        L20:
            if (this.e == false) goto L24;
            return null;
        L24:
            return this.c;
        }

        public final boolean b(@NotNull f r7, long r8, @NotNull List<String> r10) {
            Intrinsics.checkNotNullParameter(r7, "context");
            Intrinsics.checkNotNullParameter(r10, "newIpList");
            List<String> r1 = a(r7);
            if (this.b == r8) goto L5;
        L8:
            this.b = r8;
            this.c = r10;
            this.d = com.hago.kmmbase.o.a.a();
            this.e = false;
            kotlinx.serialization.json.a r9 = KsJsonUtils.a.a();     // Catch: Exception -> L13
            String r11 = r9.c(kotlinx.serialization.h.b(r9.a(), z.m(b.class)), this);     // Catch: Exception -> L13
            r7.i("RedirectHostResolver", "save redirect cache " + r11 + " for host: " + this.a);     // Catch: Exception -> L13
            LocalStorage r12 = com.hiyo.grace.bridge.d.e();     // Catch: Exception -> L13
            if (r12 == null) goto L19;
            r12.c("dns_redirect_" + this.a, r11);     // Catch: Exception -> L13
            return true;
        L19:
            return true;
        L13:
            e = move-exception;
            r7.e("RedirectHostResolver", "save cache error", e);
            return true;
        L5:
            if (Intrinsics.c(r1, r10) == false) goto L8;
            return false;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof b) == true) goto L8;
            return false;
        L8:
            b r9 = (b) r8;
            if (Intrinsics.c(this.a, r9.a) == true) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r9.c) == true) goto L18;
            return false;
        L18:
            if (this.d == r9.d) goto L21;
            return false;
        L21:
            if (this.e == r9.e) goto L23;
            return false;
        L23:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v9, types: [int] */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v8, types: [int] */
        /* JADX WARN: Type inference failed for: r1v9 */
        public int hashCode() {
            int r0 = ((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31;
            List<String> r1 = this.c;
            if (r1 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = (((r0 + r2) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31;
            boolean r4 = this.e;
            ?? r5 = r4;
            if (r4 == false) goto L10;
            r5 = 1;
        L10:
            return r3 + r5;
        L5:
            r2 = r1.hashCode();
            goto L6
        }

        @NotNull
        public String toString() {
            return "RedirectIPBundle(mHost=" + this.a + ", mTTL=" + this.b + ", mIps=" + this.c + ", mStart=" + this.d + ", mObsolete=" + this.e + ')';
        }
    }

    static {
        d = new a(null);
    }

    public RedirectHostResolver(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.b = kotlin.k.b(RedirectHostResolver$mRedirectMap$2.INSTANCE);
        this.c = new com.hago.kmmbase.k();
    }

    public static final /* synthetic */ b b(RedirectHostResolver r0, String r1) {
        return r0.e(r1);
    }

    public static final /* synthetic */ HashMap c(RedirectHostResolver r0) {
        return r0.f();
    }

    private final b e(String r3) {
        b r0 = f().get(r3);
        if (r0 != null) goto L6;
        b r1 = b.Companion.a(a(), r3);
        f().put(r3, r1);
        return r1;
    L6:
        return r0;
    }

    private final HashMap<String, b> f() {
        return (HashMap) this.b.getValue();
    }

    public final void d(@NotNull final String... r4) {
        Intrinsics.checkNotNullParameter(r4, "hosts");
        com.hago.kmmbase.l.b(this.c, null, new RedirectHostResolver$clear$2(r4, this), 1, null);
    }

    public final boolean g(@NotNull final String r9, final long r10, @NotNull final String... r12) {
        Intrinsics.checkNotNullParameter(r9, "host");
        Intrinsics.checkNotNullParameter(r12, "ips");
        return ((Boolean) com.hago.kmmbase.l.d(this.c, null, new RedirectHostResolver$update$1(r12, this, r9, r10), 1, null)).booleanValue();
    }

    @Override // com.hiyo.grace.dns.h.a
    @NotNull
    public i lookup(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, "host");
        return (i) com.hago.kmmbase.l.d(this.c, null, new AnonymousClass1(this, r4), 1, null);
    }
}
