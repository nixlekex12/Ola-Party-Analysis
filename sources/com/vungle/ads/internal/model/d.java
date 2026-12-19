package com.vungle.ads.internal.model;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class d {

    @NotNull
    public static final e Companion = null;

    @Nullable
    private final com.vungle.ads.internal.model.c app;

    @NotNull
    private final com.vungle.ads.internal.model.g device;

    @Nullable
    private g ext;

    @Nullable
    private h request;

    @Nullable
    private final i user;

    @Metadata
    @Deprecated
    public static final class a implements g0<d> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody", r0, 5);
            r1.l("device", false);
            r1.l("app", true);
            r1.l("user", true);
            r1.l("ext", true);
            r1.l("request", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[]{com.vungle.ads.internal.model.g.a.INSTANCE, kotlinx.serialization.builtins.a.t(com.vungle.ads.internal.model.c.a.INSTANCE), kotlinx.serialization.builtins.a.t(i.a.INSTANCE), kotlinx.serialization.builtins.a.t(g.a.INSTANCE), kotlinx.serialization.builtins.a.t(h.a.INSTANCE)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public d deserialize(@NotNull kotlinx.serialization.encoding.e r17) {
            Intrinsics.checkNotNullParameter(r17, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r17.b(r1);
            if (r0.m() == false) goto L5;
            Object r2 = r0.z(r1, 0, com.vungle.ads.internal.model.g.a.INSTANCE, null);
            Object r6 = r0.l(r1, 1, com.vungle.ads.internal.model.c.a.INSTANCE, null);
            Object r5 = r0.l(r1, 2, i.a.INSTANCE, null);
            Object r3 = r0.l(r1, 3, g.a.INSTANCE, null);
            Object r4 = r0.l(r1, 4, h.a.INSTANCE, null);
            int r8 = 31;
        L23:
            r0.c(r1);
            return new d(r8, (com.vungle.ads.internal.model.g) r2, (com.vungle.ads.internal.model.c) r6, (i) r5, (g) r3, (h) r4, null);
        L5:
            r2 = null;
            Object r9 = null;
            Object r10 = null;
            Object r11 = null;
            Object r12 = null;
            int r7 = 0;
            boolean r13 = true;
        L6:
            if (r13 == false) goto L22;
            int r14 = r0.S(r1);
            if (r14 != (-1)) goto L9;
            r13 = false;
            goto L6
        L9:
            if (r14 != 0) goto L10;
            r2 = r0.z(r1, 0, com.vungle.ads.internal.model.g.a.INSTANCE, r2);
            r7 = r7 | 1;
            goto L6
        L10:
            if (r14 != 1) goto L11;
            r9 = r0.l(r1, 1, com.vungle.ads.internal.model.c.a.INSTANCE, r9);
            r7 = r7 | 2;
            goto L6
        L11:
            if (r14 != 2) goto L12;
            r10 = r0.l(r1, 2, i.a.INSTANCE, r10);
            r7 = r7 | 4;
            goto L6
        L12:
            if (r14 != 3) goto L13;
            r11 = r0.l(r1, 3, g.a.INSTANCE, r11);
            r7 = r7 | 8;
            goto L6
        L13:
            if (r14 != 4) goto L16;
            r12 = r0.l(r1, 4, h.a.INSTANCE, r12);
            r7 = r7 | 16;
            goto L6
        L16:
            throw new UnknownFieldException(r14);
        L22:
            r8 = r7;
            r6 = r9;
            r5 = r10;
            r3 = r11;
            r4 = r12;
            goto L23
        }

        @Override // kotlinx.serialization.b
        public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
            return deserialize(r1);
        }

        @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
        @NotNull
        public kotlinx.serialization.descriptors.f getDescriptor() {
            return descriptor;
        }

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            d.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (d) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return g0.a.a(this);
        }
    }

    @Metadata
    @Serializable
    public static final class b {

        @NotNull
        public static final C0690b Companion = null;
        private final int height;
        private final int width;

        @Metadata
        @Deprecated
        public static final class a implements g0<b> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.AdSizeParam", r0, 2);
                r1.l("w", false);
                r1.l("h", false);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                p0 r1 = p0.a;
                return new kotlinx.serialization.c[]{r1, r1};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public b deserialize(@NotNull kotlinx.serialization.encoding.e r10) {
                Intrinsics.checkNotNullParameter(r10, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r11 = r10.b(r0);
                if (r11.m() == false) goto L5;
                int r1 = r11.h(r0, 0);
                int r2 = r11.h(r0, 1);
                int r3 = 3;
            L17:
                r11.c(r0);
                return new b(r3, r1, r2, null);
            L5:
                r1 = 0;
                int r4 = 0;
                int r5 = 0;
                boolean r6 = true;
            L6:
                if (r6 == false) goto L16;
                int r7 = r11.S(r0);
                if (r7 != (-1)) goto L9;
                r6 = false;
                goto L6
            L9:
                if (r7 != 0) goto L10;
                r1 = r11.h(r0, 0);
                r5 = r5 | 1;
                goto L6
            L10:
                if (r7 != 1) goto L13;
                r4 = r11.h(r0, 1);
                r5 = r5 | 2;
                goto L6
            L13:
                throw new UnknownFieldException(r7);
            L16:
                r2 = r4;
                r3 = r5;
                goto L17
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return deserialize(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return descriptor;
            }

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull b r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                b.write$Self(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                serialize(r1, (b) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.d$b$b, reason: collision with other inner class name */
        @Metadata
        public static final class C0690b {
            private C0690b() {
            }

            public /* synthetic */ C0690b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<b> serializer() {
                return a.INSTANCE;
            }
        }

        static {
            Companion = new C0690b(null);
        }

        public b(int r1, int r2) {
            this.width = r1;
            this.height = r2;
        }

        @Deprecated
        public /* synthetic */ b(int r2, @SerialName int r3, @SerialName int r4, u1 r5) {
            if (3 == (r2 & 3)) goto L5;
            k1.a(r2, 3, a.INSTANCE.getDescriptor());
        L5:
            this.width = r3;
            this.height = r4;
        }

        public static /* synthetic */ b copy$default(b r0, int r1, int r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.width;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.height;
        L9:
            return r0.copy(r1, r2);
        }

        @SerialName
        public static /* synthetic */ void getHeight$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getWidth$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull b r2, @NotNull kotlinx.serialization.encoding.d r3, @NotNull kotlinx.serialization.descriptors.f r4) {
            Intrinsics.checkNotNullParameter(r2, "self");
            Intrinsics.checkNotNullParameter(r3, "output");
            Intrinsics.checkNotNullParameter(r4, "serialDesc");
            r3.y(r4, 0, r2.width);
            r3.y(r4, 1, r2.height);
        }

        public final int component1() {
            return this.width;
        }

        public final int component2() {
            return this.height;
        }

        @NotNull
        public final b copy(int r2, int r3) {
            return new b(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.width == r6.width) goto L12;
            return false;
        L12:
            if (this.height == r6.height) goto L14;
            return false;
        L14:
            return true;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            return (this.width * 31) + this.height;
        }

        @NotNull
        public String toString() {
            return "AdSizeParam(width=" + this.width + ", height=" + this.height + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class c {

        @NotNull
        public static final b Companion = null;

        @NotNull
        private final String status;

        @Metadata
        @Deprecated
        public static final class a implements g0<c> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.CCPA", r0, 1);
                r1.l("status", false);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{z1.a};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public c deserialize(@NotNull kotlinx.serialization.encoding.e r9) {
                Intrinsics.checkNotNullParameter(r9, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r10 = r9.b(r0);
                u1 r2 = null;
                int r3 = 1;
                if (r10.m() == false) goto L5;
                String r1 = r10.k(r0, 0);
            L15:
                r10.c(r0);
                return new c(r3, r1, r2);
            L5:
                r1 = null;
                int r5 = 0;
            L6:
                if (r3 == 0) goto L14;
                int r6 = r10.S(r0);
                if (r6 != (-1)) goto L9;
                r3 = 0;
                goto L6
            L9:
                if (r6 != 0) goto L12;
                r1 = r10.k(r0, 0);
                r5 = r5 | 1;
                goto L6
            L12:
                throw new UnknownFieldException(r6);
            L14:
                r3 = r5;
                goto L15
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return deserialize(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return descriptor;
            }

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull c r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                c.write$Self(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                serialize(r1, (c) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<c> serializer() {
                return a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        @Deprecated
        public /* synthetic */ c(int r2, String r3, u1 r4) {
            if (1 == (r2 & 1)) goto L5;
            k1.a(r2, 1, a.INSTANCE.getDescriptor());
        L5:
            this.status = r3;
        }

        public c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "status");
            this.status = r2;
        }

        public static /* synthetic */ c copy$default(c r0, String r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.status;
        L6:
            return r0.copy(r1);
        }

        @JvmStatic
        public static final void write$Self(@NotNull c r1, @NotNull kotlinx.serialization.encoding.d r2, @NotNull kotlinx.serialization.descriptors.f r3) {
            Intrinsics.checkNotNullParameter(r1, "self");
            Intrinsics.checkNotNullParameter(r2, "output");
            Intrinsics.checkNotNullParameter(r3, "serialDesc");
            r2.C(r3, 0, r1.status);
        }

        @NotNull
        public final String component1() {
            return this.status;
        }

        @NotNull
        public final c copy(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "status");
            return new c(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof c) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.status, ((c) r4).status) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @NotNull
        public final String getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.status.hashCode();
        }

        @NotNull
        public String toString() {
            return "CCPA(status=" + this.status + ')';
        }
    }

    /* JADX INFO: renamed from: com.vungle.ads.internal.model.d$d, reason: collision with other inner class name */
    @Metadata
    @Serializable
    public static final class C0691d {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final Boolean isCoppa;

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.d$d$a */
        @Metadata
        @Deprecated
        public static final class a implements g0<C0691d> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.COPPA", r0, 1);
                r1.l("is_coppa", false);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(kotlinx.serialization.internal.i.a)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public C0691d deserialize(@NotNull kotlinx.serialization.encoding.e r9) {
                Intrinsics.checkNotNullParameter(r9, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r10 = r9.b(r0);
                u1 r2 = null;
                int r3 = 1;
                if (r10.m() == false) goto L5;
                Object r1 = r10.l(r0, 0, kotlinx.serialization.internal.i.a, null);
            L15:
                r10.c(r0);
                return new C0691d(r3, (Boolean) r1, r2);
            L5:
                r1 = null;
                int r5 = 0;
            L6:
                if (r3 == 0) goto L14;
                int r6 = r10.S(r0);
                if (r6 != (-1)) goto L9;
                r3 = 0;
                goto L6
            L9:
                if (r6 != 0) goto L12;
                r1 = r10.l(r0, 0, kotlinx.serialization.internal.i.a, r1);
                r5 = r5 | 1;
                goto L6
            L12:
                throw new UnknownFieldException(r6);
            L14:
                r3 = r5;
                goto L15
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return deserialize(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return descriptor;
            }

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull C0691d r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                C0691d.write$Self(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                serialize(r1, (C0691d) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.d$d$b */
        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<C0691d> serializer() {
                return a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        @Deprecated
        public /* synthetic */ C0691d(int r2, @SerialName Boolean r3, u1 r4) {
            if (1 == (r2 & 1)) goto L5;
            k1.a(r2, 1, a.INSTANCE.getDescriptor());
        L5:
            this.isCoppa = r3;
        }

        public C0691d(@Nullable Boolean r1) {
            this.isCoppa = r1;
        }

        public static /* synthetic */ C0691d copy$default(C0691d r0, Boolean r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.isCoppa;
        L6:
            return r0.copy(r1);
        }

        @SerialName
        public static /* synthetic */ void isCoppa$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull C0691d r2, @NotNull kotlinx.serialization.encoding.d r3, @NotNull kotlinx.serialization.descriptors.f r4) {
            Intrinsics.checkNotNullParameter(r2, "self");
            Intrinsics.checkNotNullParameter(r3, "output");
            Intrinsics.checkNotNullParameter(r4, "serialDesc");
            r3.N(r4, 0, kotlinx.serialization.internal.i.a, r2.isCoppa);
        }

        @Nullable
        public final Boolean component1() {
            return this.isCoppa;
        }

        @NotNull
        public final C0691d copy(@Nullable Boolean r2) {
            return new C0691d(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof C0691d) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.isCoppa, ((C0691d) r4).isCoppa) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            Boolean r0 = this.isCoppa;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.hashCode();
        }

        @Nullable
        public final Boolean isCoppa() {
            return this.isCoppa;
        }

        @NotNull
        public String toString() {
            return "COPPA(isCoppa=" + this.isCoppa + ')';
        }
    }

    @Metadata
    public static final class e {
        private e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<d> serializer() {
            return a.INSTANCE;
        }
    }

    @Metadata
    @Serializable
    public static final class f {

        @NotNull
        public static final b Companion = null;

        @NotNull
        private final String consentMessageVersion;

        @NotNull
        private final String consentSource;

        @NotNull
        private final String consentStatus;
        private final long consentTimestamp;

        @Metadata
        @Deprecated
        public static final class a implements g0<f> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.GDPR", r0, 4);
                r1.l("consent_status", false);
                r1.l("consent_source", false);
                r1.l("consent_timestamp", false);
                r1.l("consent_message_version", false);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r1 = z1.a;
                return new kotlinx.serialization.c[]{r1, r1, z0.a, r1};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public f deserialize(@NotNull kotlinx.serialization.encoding.e r22) {
                Intrinsics.checkNotNullParameter(r22, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r22.b(r1);
                if (r0.m() == false) goto L5;
                String r2 = r0.k(r1, 0);
                String r5 = r0.k(r1, 1);
                long r6 = r0.g(r1, 2);
                String r15 = r2;
                String r19 = r0.k(r1, 3);
                String r16 = r5;
                long r17 = r6;
                int r14 = 15;
            L21:
                r0.c(r1);
                return new f(r14, r15, r16, r17, r19, null);
            L5:
                String r3 = null;
                String r9 = null;
                long r10 = 0;
                int r8 = 0;
                boolean r12 = true;
                String r7 = null;
            L6:
                if (r12 == false) goto L20;
                int r13 = r0.S(r1);
                if (r13 != (-1)) goto L9;
                r12 = false;
                goto L6
            L9:
                if (r13 != 0) goto L10;
                r3 = r0.k(r1, 0);
                r8 = r8 | 1;
                goto L6
            L10:
                if (r13 != 1) goto L11;
                r9 = r0.k(r1, 1);
                r8 = r8 | 2;
                goto L6
            L11:
                if (r13 != 2) goto L12;
                r10 = r0.g(r1, 2);
                r8 = r8 | 4;
                goto L6
            L12:
                if (r13 != 3) goto L15;
                r7 = r0.k(r1, 3);
                r8 = r8 | 8;
                goto L6
            L15:
                throw new UnknownFieldException(r13);
            L20:
                r15 = r3;
                r19 = r7;
                r14 = r8;
                r16 = r9;
                r17 = r10;
                goto L21
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return deserialize(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return descriptor;
            }

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull f r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                f.write$Self(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                serialize(r1, (f) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<f> serializer() {
                return a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        @Deprecated
        public /* synthetic */ f(int r2, @SerialName String r3, @SerialName String r4, @SerialName long r5, @SerialName String r7, u1 r8) {
            if (15 == (r2 & 15)) goto L5;
            k1.a(r2, 15, a.INSTANCE.getDescriptor());
        L5:
            this.consentStatus = r3;
            this.consentSource = r4;
            this.consentTimestamp = r5;
            this.consentMessageVersion = r7;
        }

        public f(@NotNull String r2, @NotNull String r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r2, "consentStatus");
            Intrinsics.checkNotNullParameter(r3, "consentSource");
            Intrinsics.checkNotNullParameter(r6, "consentMessageVersion");
            this.consentStatus = r2;
            this.consentSource = r3;
            this.consentTimestamp = r4;
            this.consentMessageVersion = r6;
        }

        public static /* synthetic */ f copy$default(f r3, String r4, String r5, long r6, String r8, int r9, Object r10) {
            if ((r9 & 1) == 0) goto L6;
            r4 = r3.consentStatus;
        L6:
            if ((r9 & 2) == 0) goto L8;
            r5 = r3.consentSource;
        L8:
            String r11 = r5;
            if ((r9 & 4) == 0) goto L11;
            r6 = r3.consentTimestamp;
        L11:
            long r0 = r6;
            if ((r9 & 8) == 0) goto L14;
            r8 = r3.consentMessageVersion;
        L14:
            String r7 = r4;
            return r3.copy(r7, r11, r0, r8);
        }

        @SerialName
        public static /* synthetic */ void getConsentMessageVersion$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getConsentSource$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getConsentStatus$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getConsentTimestamp$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull f r3, @NotNull kotlinx.serialization.encoding.d r4, @NotNull kotlinx.serialization.descriptors.f r5) {
            Intrinsics.checkNotNullParameter(r3, "self");
            Intrinsics.checkNotNullParameter(r4, "output");
            Intrinsics.checkNotNullParameter(r5, "serialDesc");
            r4.C(r5, 0, r3.consentStatus);
            r4.C(r5, 1, r3.consentSource);
            r4.I(r5, 2, r3.consentTimestamp);
            r4.C(r5, 3, r3.consentMessageVersion);
        }

        @NotNull
        public final String component1() {
            return this.consentStatus;
        }

        @NotNull
        public final String component2() {
            return this.consentSource;
        }

        public final long component3() {
            return this.consentTimestamp;
        }

        @NotNull
        public final String component4() {
            return this.consentMessageVersion;
        }

        @NotNull
        public final f copy(@NotNull String r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r8, "consentStatus");
            Intrinsics.checkNotNullParameter(r9, "consentSource");
            Intrinsics.checkNotNullParameter(r12, "consentMessageVersion");
            return new f(r8, r9, r10, r12);
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof f) == true) goto L8;
            return false;
        L8:
            f r9 = (f) r8;
            if (Intrinsics.c(this.consentStatus, r9.consentStatus) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.consentSource, r9.consentSource) == true) goto L15;
            return false;
        L15:
            if (this.consentTimestamp == r9.consentTimestamp) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.consentMessageVersion, r9.consentMessageVersion) == true) goto L20;
            return false;
        L20:
            return true;
        }

        @NotNull
        public final String getConsentMessageVersion() {
            return this.consentMessageVersion;
        }

        @NotNull
        public final String getConsentSource() {
            return this.consentSource;
        }

        @NotNull
        public final String getConsentStatus() {
            return this.consentStatus;
        }

        public final long getConsentTimestamp() {
            return this.consentTimestamp;
        }

        public int hashCode() {
            return (((((this.consentStatus.hashCode() * 31) + this.consentSource.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.consentTimestamp)) * 31) + this.consentMessageVersion.hashCode();
        }

        @NotNull
        public String toString() {
            return "GDPR(consentStatus=" + this.consentStatus + ", consentSource=" + this.consentSource + ", consentTimestamp=" + this.consentTimestamp + ", consentMessageVersion=" + this.consentMessageVersion + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class g {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final String configExtension;

        @Nullable
        private String signals;

        @Metadata
        @Deprecated
        public static final class a implements g0<g> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.RequestExt", r0, 2);
                r1.l("config_extension", true);
                r1.l("signals", true);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r1 = z1.a;
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public g deserialize(@NotNull kotlinx.serialization.encoding.e r11) {
                Intrinsics.checkNotNullParameter(r11, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r12 = r11.b(r0);
                u1 r2 = null;
                if (r12.m() == false) goto L5;
                z1 r1 = z1.a;
                Object r3 = r12.l(r0, 0, r1, null);
                Object r4 = r12.l(r0, 1, r1, null);
                int r5 = 3;
            L17:
                r12.c(r0);
                return new g(r5, (String) r3, (String) r4, r2);
            L5:
                r4 = null;
                Object r6 = null;
                int r7 = 0;
                boolean r8 = true;
            L6:
                if (r8 == false) goto L16;
                int r9 = r12.S(r0);
                if (r9 != (-1)) goto L9;
                r8 = false;
                goto L6
            L9:
                if (r9 != 0) goto L10;
                r6 = r12.l(r0, 0, z1.a, r6);
                r7 = r7 | 1;
                goto L6
            L10:
                if (r9 != 1) goto L13;
                r4 = r12.l(r0, 1, z1.a, r4);
                r7 = r7 | 2;
                goto L6
            L13:
                throw new UnknownFieldException(r9);
            L16:
                r3 = r6;
                r5 = r7;
                goto L17
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return deserialize(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return descriptor;
            }

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull g r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                g.write$Self(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                serialize(r1, (g) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<g> serializer() {
                return a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g() {
            Object[] r0 = 0 == true ? 1 : 0;
            this(null, r0, 3, 0 == true ? 1 : 0);
        }

        @Deprecated
        public /* synthetic */ g(int r2, @SerialName String r3, @SerialName String r4, u1 r5) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.configExtension = null;
        L10:
            if ((r2 & 2) != 0) goto L12;
            this.signals = null;
            return;
        L12:
            this.signals = r4;
            return;
        L8:
            this.configExtension = r3;
            goto L10
        }

        public g(@Nullable String r1, @Nullable String r2) {
            this.configExtension = r1;
            this.signals = r2;
        }

        public /* synthetic */ g(String r2, String r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r2 = null;
        L6:
            if ((r4 & 2) == 0) goto L8;
            r3 = null;
        L8:
            this(r2, r3);
        }

        public static /* synthetic */ g copy$default(g r0, String r1, String r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.configExtension;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.signals;
        L9:
            return r0.copy(r1, r2);
        }

        @SerialName
        public static /* synthetic */ void getConfigExtension$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getSignals$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull g r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
            Intrinsics.checkNotNullParameter(r4, "self");
            Intrinsics.checkNotNullParameter(r5, "output");
            Intrinsics.checkNotNullParameter(r6, "serialDesc");
            boolean r0 = false;
            if (r5.E(r6, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r5.N(r6, 0, z1.a, r4.configExtension);
        L12:
            if (r5.E(r6, 1) == false) goto L15;
        L13:
            r0 = true;
        L17:
            if (r0 == false) goto L20;
            r5.N(r6, 1, z1.a, r4.signals);
            return;
        L20:
            return;
        L15:
            if (r4.signals == null) goto L17;
        L6:
            if (r4.configExtension != null) goto L4;
            r1 = false;
            goto L9
        }

        @Nullable
        public final String component1() {
            return this.configExtension;
        }

        @Nullable
        public final String component2() {
            return this.signals;
        }

        @NotNull
        public final g copy(@Nullable String r2, @Nullable String r3) {
            return new g(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof g) == true) goto L8;
            return false;
        L8:
            g r6 = (g) r5;
            if (Intrinsics.c(this.configExtension, r6.configExtension) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.signals, r6.signals) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @Nullable
        public final String getConfigExtension() {
            return this.configExtension;
        }

        @Nullable
        public final String getSignals() {
            return this.signals;
        }

        public int hashCode() {
            String r0 = this.configExtension;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            String r4 = this.signals;
            if (r4 == null) goto L11;
            r1 = r4.hashCode();
        L11:
            return r3 + r1;
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        public final void setSignals(@Nullable String r1) {
            this.signals = r1;
        }

        @NotNull
        public String toString() {
            return "RequestExt(configExtension=" + this.configExtension + ", signals=" + this.signals + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class h {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private b adSize;

        @Nullable
        private final Long adStartTime;

        @Nullable
        private final String advAppId;

        @Nullable
        private final String placementReferenceId;

        @Nullable
        private final List<String> placements;

        @Nullable
        private final String user;

        @Metadata
        @Deprecated
        public static final class a implements g0<h> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.RequestParam", r0, 6);
                r1.l("placements", true);
                r1.l("ad_size", true);
                r1.l("ad_start_time", true);
                r1.l(HiAnalyticsConstant.BI_KEY_APP_ID, true);
                r1.l("placement_reference_id", true);
                r1.l("user", true);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r2 = z1.a;
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(r2)), kotlinx.serialization.builtins.a.t(b.a.INSTANCE), kotlinx.serialization.builtins.a.t(z0.a), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public h deserialize(@NotNull kotlinx.serialization.encoding.e r19) {
                Intrinsics.checkNotNullParameter(r19, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r19.b(r1);
                int r3 = 5;
                Object r9 = null;
                if (r0.m() == false) goto L5;
                z1 r10 = z1.a;
                Object r2 = r0.l(r1, 0, new kotlinx.serialization.internal.f(r10), null);
                Object r7 = r0.l(r1, 1, b.a.INSTANCE, null);
                Object r6 = r0.l(r1, 2, z0.a, null);
                Object r4 = r0.l(r1, 3, r10, null);
                Object r5 = r0.l(r1, 4, r10, null);
                Object r8 = r0.l(r1, 5, r10, null);
                int r11 = 63;
            L20:
                r0.c(r1);
                return new h(r11, (List) r2, (b) r7, (Long) r6, (String) r4, (String) r5, (String) r8, null);
            L5:
                Object r12 = null;
                Object r13 = null;
                Object r14 = null;
                Object r15 = null;
                Object r16 = null;
                int r17 = 0;
                boolean r18 = true;
            L6:
                if (r18 == false) goto L19;
                int r20 = r0.S(r1);
                switch(r20) {
                    case -1: goto L18;
                    case 0: goto L16;
                    case 1: goto L15;
                    case 2: goto L14;
                    case 3: goto L13;
                    case 4: goto L12;
                    case 5: goto L11;
                    default: goto L10;
                };
            L10:
                throw new UnknownFieldException(r20);
            L18:
                r3 = 5;
                r18 = false;
                goto L6
            L11:
                r16 = r0.l(r1, r3, z1.a, r16);
                r17 = r17 | 32;
                goto L6
            L12:
                r15 = r0.l(r1, 4, z1.a, r15);
                r17 = r17 | 16;
                goto L6
            L13:
                r14 = r0.l(r1, 3, z1.a, r14);
                r17 = r17 | 8;
                goto L6
            L14:
                r13 = r0.l(r1, 2, z0.a, r13);
                r17 = r17 | 4;
                goto L6
            L15:
                r12 = r0.l(r1, 1, b.a.INSTANCE, r12);
                r17 = r17 | 2;
                goto L6
            L16:
                r9 = r0.l(r1, 0, new kotlinx.serialization.internal.f(z1.a), r9);
                r17 = r17 | 1;
                r3 = 5;
                goto L6
            L19:
                r7 = r12;
                r6 = r13;
                r4 = r14;
                r5 = r15;
                r8 = r16;
                Object r110 = r9;
                r11 = r17;
                r2 = r110;
                goto L20
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return deserialize(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return descriptor;
            }

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull h r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                h.write$Self(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                serialize(r1, (h) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<h> serializer() {
                return a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        public h() {
            this(null, null, null, null, null, null, 63, null);
        }

        @Deprecated
        public /* synthetic */ h(int r2, List r3, @SerialName b r4, @SerialName Long r5, @SerialName String r6, @SerialName String r7, String r8, u1 r9) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.placements = null;
        L10:
            if ((r2 & 2) != 0) goto L12;
            this.adSize = null;
        L14:
            if ((r2 & 4) != 0) goto L16;
            this.adStartTime = null;
        L18:
            if ((r2 & 8) != 0) goto L20;
            this.advAppId = null;
        L22:
            if ((r2 & 16) != 0) goto L24;
            this.placementReferenceId = null;
        L26:
            if ((r2 & 32) != 0) goto L28;
            this.user = null;
            return;
        L28:
            this.user = r8;
            return;
        L24:
            this.placementReferenceId = r7;
            goto L26
        L20:
            this.advAppId = r6;
            goto L22
        L16:
            this.adStartTime = r5;
            goto L18
        L12:
            this.adSize = r4;
            goto L14
        L8:
            this.placements = r3;
            goto L10
        }

        public h(@Nullable List<String> r1, @Nullable b r2, @Nullable Long r3, @Nullable String r4, @Nullable String r5, @Nullable String r6) {
            this.placements = r1;
            this.adSize = r2;
            this.adStartTime = r3;
            this.advAppId = r4;
            this.placementReferenceId = r5;
            this.user = r6;
        }

        public /* synthetic */ h(List r6, b r7, Long r8, String r9, String r10, String r11, int r12, DefaultConstructorMarker r13) {
            if ((r12 & 1) == 0) goto L5;
            List r14 = null;
        L7:
            if ((r12 & 2) == 0) goto L9;
            b r1 = null;
        L11:
            if ((r12 & 4) == 0) goto L13;
            Long r2 = null;
        L15:
            if ((r12 & 8) == 0) goto L17;
            String r3 = null;
        L19:
            if ((r12 & 16) == 0) goto L21;
            String r4 = null;
        L23:
            if ((r12 & 32) == 0) goto L25;
            String r15 = null;
        L26:
            this(r14, r1, r2, r3, r4, r15);
            return;
        L25:
            r15 = r11;
            goto L26
        L21:
            r4 = r10;
            goto L23
        L17:
            r3 = r9;
            goto L19
        L13:
            r2 = r8;
            goto L15
        L9:
            r1 = r7;
            goto L11
        L5:
            r14 = r6;
            goto L7
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ h copy$default(h r4, List r5, b r6, Long r7, String r8, String r9, String r10, int r11, Object r12) {
            if ((r11 & 1) == 0) goto L6;
            r5 = r4.placements;
        L6:
            if ((r11 & 2) == 0) goto L8;
            r6 = r4.adSize;
        L8:
            b r13 = r6;
            if ((r11 & 4) == 0) goto L11;
            r7 = r4.adStartTime;
        L11:
            Long r0 = r7;
            if ((r11 & 8) == 0) goto L14;
            r8 = r4.advAppId;
        L14:
            String r1 = r8;
            if ((r11 & 16) == 0) goto L17;
            r9 = r4.placementReferenceId;
        L17:
            String r2 = r9;
            if ((r11 & 32) == 0) goto L20;
            r10 = r4.user;
        L20:
            List r14 = r5;
            return r4.copy(r14, r13, r0, r1, r2, r10);
        }

        @SerialName
        public static /* synthetic */ void getAdSize$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getAdStartTime$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getAdvAppId$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getPlacementReferenceId$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull h r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
            Intrinsics.checkNotNullParameter(r5, "self");
            Intrinsics.checkNotNullParameter(r6, "output");
            Intrinsics.checkNotNullParameter(r7, "serialDesc");
            boolean r0 = false;
            if (r6.E(r7, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r6.N(r7, 0, new kotlinx.serialization.internal.f(z1.a), r5.placements);
        L12:
            if (r6.E(r7, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r6.N(r7, 1, b.a.INSTANCE, r5.adSize);
        L21:
            if (r6.E(r7, 2) == false) goto L24;
        L22:
            boolean r3 = true;
        L27:
            if (r3 == false) goto L30;
            r6.N(r7, 2, z0.a, r5.adStartTime);
        L30:
            if (r6.E(r7, 3) == false) goto L33;
        L31:
            boolean r4 = true;
        L36:
            if (r4 == false) goto L39;
            r6.N(r7, 3, z1.a, r5.advAppId);
        L39:
            if (r6.E(r7, 4) == false) goto L42;
        L40:
            boolean r8 = true;
        L45:
            if (r8 == false) goto L48;
            r6.N(r7, 4, z1.a, r5.placementReferenceId);
        L48:
            if (r6.E(r7, 5) == false) goto L51;
        L49:
            r0 = true;
        L53:
            if (r0 == false) goto L56;
            r6.N(r7, 5, z1.a, r5.user);
            return;
        L56:
            return;
        L51:
            if (r5.user == null) goto L53;
        L42:
            if (r5.placementReferenceId != null) goto L40;
            r8 = false;
            goto L45
        L33:
            if (r5.advAppId != null) goto L31;
            r4 = false;
            goto L36
        L24:
            if (r5.adStartTime != null) goto L22;
            r3 = false;
            goto L27
        L15:
            if (r5.adSize != null) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r5.placements != null) goto L4;
            r1 = false;
            goto L9
        }

        @Nullable
        public final List<String> component1() {
            return this.placements;
        }

        @Nullable
        public final b component2() {
            return this.adSize;
        }

        @Nullable
        public final Long component3() {
            return this.adStartTime;
        }

        @Nullable
        public final String component4() {
            return this.advAppId;
        }

        @Nullable
        public final String component5() {
            return this.placementReferenceId;
        }

        @Nullable
        public final String component6() {
            return this.user;
        }

        @NotNull
        public final h copy(@Nullable List<String> r9, @Nullable b r10, @Nullable Long r11, @Nullable String r12, @Nullable String r13, @Nullable String r14) {
            return new h(r9, r10, r11, r12, r13, r14);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof h) == true) goto L8;
            return false;
        L8:
            h r6 = (h) r5;
            if (Intrinsics.c(this.placements, r6.placements) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.adSize, r6.adSize) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.adStartTime, r6.adStartTime) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.advAppId, r6.advAppId) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.placementReferenceId, r6.placementReferenceId) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.user, r6.user) == true) goto L26;
            return false;
        L26:
            return true;
        }

        @Nullable
        public final b getAdSize() {
            return this.adSize;
        }

        @Nullable
        public final Long getAdStartTime() {
            return this.adStartTime;
        }

        @Nullable
        public final String getAdvAppId() {
            return this.advAppId;
        }

        @Nullable
        public final String getPlacementReferenceId() {
            return this.placementReferenceId;
        }

        @Nullable
        public final List<String> getPlacements() {
            return this.placements;
        }

        @Nullable
        public final String getUser() {
            return this.user;
        }

        public int hashCode() {
            List<String> r0 = this.placements;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            b r4 = this.adSize;
            if (r4 != null) goto L9;
            int r5 = 0;
        L10:
            int r6 = (r3 + r5) * 31;
            Long r7 = this.adStartTime;
            if (r7 != null) goto L13;
            int r8 = 0;
        L14:
            int r9 = (r6 + r8) * 31;
            String r10 = this.advAppId;
            if (r10 != null) goto L17;
            int r11 = 0;
        L18:
            int r12 = (r9 + r11) * 31;
            String r13 = this.placementReferenceId;
            if (r13 != null) goto L21;
            int r14 = 0;
        L22:
            int r15 = (r12 + r14) * 31;
            String r16 = this.user;
            if (r16 == null) goto L27;
            r1 = r16.hashCode();
        L27:
            return r15 + r1;
        L21:
            r14 = r13.hashCode();
            goto L22
        L17:
            r11 = r10.hashCode();
            goto L18
        L13:
            r8 = r7.hashCode();
            goto L14
        L9:
            r5 = r4.hashCode();
            goto L10
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        public final void setAdSize(@Nullable b r1) {
            this.adSize = r1;
        }

        @NotNull
        public String toString() {
            return "RequestParam(placements=" + this.placements + ", adSize=" + this.adSize + ", adStartTime=" + this.adStartTime + ", advAppId=" + this.advAppId + ", placementReferenceId=" + this.placementReferenceId + ", user=" + this.user + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class i {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private c ccpa;

        @Nullable
        private C0691d coppa;

        @Nullable
        private com.vungle.ads.fpd.b fpd;

        @Nullable
        private f gdpr;

        @Metadata
        @Deprecated
        public static final class a implements g0<i> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.User", r0, 4);
                r1.l("gdpr", true);
                r1.l("ccpa", true);
                r1.l("coppa", true);
                r1.l("fpd", true);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(f.a.INSTANCE), kotlinx.serialization.builtins.a.t(c.a.INSTANCE), kotlinx.serialization.builtins.a.t(C0691d.a.INSTANCE), kotlinx.serialization.builtins.a.t(com.vungle.ads.fpd.b.a.INSTANCE)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public i deserialize(@NotNull kotlinx.serialization.encoding.e r14) {
                Intrinsics.checkNotNullParameter(r14, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r15 = r14.b(r0);
                if (r15.m() == false) goto L5;
                Object r1 = r15.l(r0, 0, f.a.INSTANCE, null);
                Object r5 = r15.l(r0, 1, c.a.INSTANCE, null);
                Object r3 = r15.l(r0, 2, C0691d.a.INSTANCE, null);
                Object r2 = r15.l(r0, 3, com.vungle.ads.fpd.b.a.INSTANCE, null);
                Object r7 = r5;
                int r6 = 15;
            L21:
                r15.c(r0);
                return new i(r6, (f) r1, (c) r7, (C0691d) r3, (com.vungle.ads.fpd.b) r2, null);
            L5:
                r1 = null;
                r7 = null;
                Object r8 = null;
                Object r9 = null;
                int r4 = 0;
                boolean r10 = true;
            L6:
                if (r10 == false) goto L20;
                int r11 = r15.S(r0);
                if (r11 != (-1)) goto L9;
                r10 = false;
                goto L6
            L9:
                if (r11 != 0) goto L10;
                r1 = r15.l(r0, 0, f.a.INSTANCE, r1);
                r4 = r4 | 1;
                goto L6
            L10:
                if (r11 != 1) goto L11;
                r7 = r15.l(r0, 1, c.a.INSTANCE, r7);
                r4 = r4 | 2;
                goto L6
            L11:
                if (r11 != 2) goto L12;
                r8 = r15.l(r0, 2, C0691d.a.INSTANCE, r8);
                r4 = r4 | 4;
                goto L6
            L12:
                if (r11 != 3) goto L15;
                r9 = r15.l(r0, 3, com.vungle.ads.fpd.b.a.INSTANCE, r9);
                r4 = r4 | 8;
                goto L6
            L15:
                throw new UnknownFieldException(r11);
            L20:
                r6 = r4;
                r3 = r8;
                r2 = r9;
                goto L21
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return deserialize(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return descriptor;
            }

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull i r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                i.write$Self(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                serialize(r1, (i) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<i> serializer() {
                return a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        public i() {
            this(null, null, null, null, 15, null);
        }

        @Deprecated
        public /* synthetic */ i(int r2, f r3, c r4, C0691d r5, com.vungle.ads.fpd.b r6, u1 r7) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.gdpr = null;
        L10:
            if ((r2 & 2) != 0) goto L12;
            this.ccpa = null;
        L14:
            if ((r2 & 4) != 0) goto L16;
            this.coppa = null;
        L18:
            if ((r2 & 8) != 0) goto L20;
            this.fpd = null;
            return;
        L20:
            this.fpd = r6;
            return;
        L16:
            this.coppa = r5;
            goto L18
        L12:
            this.ccpa = r4;
            goto L14
        L8:
            this.gdpr = r3;
            goto L10
        }

        public i(@Nullable f r1, @Nullable c r2, @Nullable C0691d r3, @Nullable com.vungle.ads.fpd.b r4) {
            this.gdpr = r1;
            this.ccpa = r2;
            this.coppa = r3;
            this.fpd = r4;
        }

        public /* synthetic */ i(f r2, c r3, C0691d r4, com.vungle.ads.fpd.b r5, int r6, DefaultConstructorMarker r7) {
            if ((r6 & 1) == 0) goto L6;
            r2 = null;
        L6:
            if ((r6 & 2) == 0) goto L9;
            r3 = null;
        L9:
            if ((r6 & 4) == 0) goto L12;
            r4 = null;
        L12:
            if ((r6 & 8) == 0) goto L14;
            r5 = null;
        L14:
            this(r2, r3, r4, r5);
        }

        public static /* synthetic */ i copy$default(i r0, f r1, c r2, C0691d r3, com.vungle.ads.fpd.b r4, int r5, Object r6) {
            if ((r5 & 1) == 0) goto L6;
            r1 = r0.gdpr;
        L6:
            if ((r5 & 2) == 0) goto L9;
            r2 = r0.ccpa;
        L9:
            if ((r5 & 4) == 0) goto L12;
            r3 = r0.coppa;
        L12:
            if ((r5 & 8) == 0) goto L15;
            r4 = r0.fpd;
        L15:
            return r0.copy(r1, r2, r3, r4);
        }

        @JvmStatic
        public static final void write$Self(@NotNull i r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
            Intrinsics.checkNotNullParameter(r5, "self");
            Intrinsics.checkNotNullParameter(r6, "output");
            Intrinsics.checkNotNullParameter(r7, "serialDesc");
            boolean r0 = false;
            if (r6.E(r7, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r6.N(r7, 0, f.a.INSTANCE, r5.gdpr);
        L12:
            if (r6.E(r7, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r6.N(r7, 1, c.a.INSTANCE, r5.ccpa);
        L21:
            if (r6.E(r7, 2) == false) goto L24;
        L22:
            boolean r3 = true;
        L27:
            if (r3 == false) goto L30;
            r6.N(r7, 2, C0691d.a.INSTANCE, r5.coppa);
        L30:
            if (r6.E(r7, 3) == false) goto L33;
        L31:
            r0 = true;
        L35:
            if (r0 == false) goto L38;
            r6.N(r7, 3, com.vungle.ads.fpd.b.a.INSTANCE, r5.fpd);
            return;
        L38:
            return;
        L33:
            if (r5.fpd == null) goto L35;
        L24:
            if (r5.coppa != null) goto L22;
            r3 = false;
            goto L27
        L15:
            if (r5.ccpa != null) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r5.gdpr != null) goto L4;
            r1 = false;
            goto L9
        }

        @Nullable
        public final f component1() {
            return this.gdpr;
        }

        @Nullable
        public final c component2() {
            return this.ccpa;
        }

        @Nullable
        public final C0691d component3() {
            return this.coppa;
        }

        @Nullable
        public final com.vungle.ads.fpd.b component4() {
            return this.fpd;
        }

        @NotNull
        public final i copy(@Nullable f r2, @Nullable c r3, @Nullable C0691d r4, @Nullable com.vungle.ads.fpd.b r5) {
            return new i(r2, r3, r4, r5);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof i) == true) goto L8;
            return false;
        L8:
            i r6 = (i) r5;
            if (Intrinsics.c(this.gdpr, r6.gdpr) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.ccpa, r6.ccpa) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.coppa, r6.coppa) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.fpd, r6.fpd) == true) goto L20;
            return false;
        L20:
            return true;
        }

        @Nullable
        public final c getCcpa() {
            return this.ccpa;
        }

        @Nullable
        public final C0691d getCoppa() {
            return this.coppa;
        }

        @Nullable
        public final com.vungle.ads.fpd.b getFpd() {
            return this.fpd;
        }

        @Nullable
        public final f getGdpr() {
            return this.gdpr;
        }

        public int hashCode() {
            f r0 = this.gdpr;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            c r4 = this.ccpa;
            if (r4 != null) goto L9;
            int r5 = 0;
        L10:
            int r6 = (r3 + r5) * 31;
            C0691d r7 = this.coppa;
            if (r7 != null) goto L13;
            int r8 = 0;
        L14:
            int r9 = (r6 + r8) * 31;
            com.vungle.ads.fpd.b r10 = this.fpd;
            if (r10 == null) goto L19;
            r1 = r10.hashCode();
        L19:
            return r9 + r1;
        L13:
            r8 = r7.hashCode();
            goto L14
        L9:
            r5 = r4.hashCode();
            goto L10
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        public final void setCcpa(@Nullable c r1) {
            this.ccpa = r1;
        }

        public final void setCoppa(@Nullable C0691d r1) {
            this.coppa = r1;
        }

        public final void setFpd(@Nullable com.vungle.ads.fpd.b r1) {
            this.fpd = r1;
        }

        public final void setGdpr(@Nullable f r1) {
            this.gdpr = r1;
        }

        @NotNull
        public String toString() {
            return "User(gdpr=" + this.gdpr + ", ccpa=" + this.ccpa + ", coppa=" + this.coppa + ", fpd=" + this.fpd + ')';
        }
    }

    static {
        Companion = new e(null);
    }

    @Deprecated
    public /* synthetic */ d(int r2, com.vungle.ads.internal.model.g r3, com.vungle.ads.internal.model.c r4, i r5, g r6, h r7, u1 r8) {
        if (1 == (r2 & 1)) goto L5;
        k1.a(r2, 1, a.INSTANCE.getDescriptor());
    L5:
        this.device = r3;
        if ((r2 & 2) != 0) goto L8;
        this.app = null;
    L10:
        if ((r2 & 4) != 0) goto L12;
        this.user = null;
    L14:
        if ((r2 & 8) != 0) goto L16;
        this.ext = null;
    L18:
        if ((r2 & 16) != 0) goto L20;
        this.request = null;
        return;
    L20:
        this.request = r7;
        return;
    L16:
        this.ext = r6;
        goto L18
    L12:
        this.user = r5;
        goto L14
    L8:
        this.app = r4;
        goto L10
    }

    public d(@NotNull com.vungle.ads.internal.model.g r2, @Nullable com.vungle.ads.internal.model.c r3, @Nullable i r4, @Nullable g r5, @Nullable h r6) {
        Intrinsics.checkNotNullParameter(r2, "device");
        this.device = r2;
        this.app = r3;
        this.user = r4;
        this.ext = r5;
        this.request = r6;
    }

    public /* synthetic */ d(com.vungle.ads.internal.model.g r8, com.vungle.ads.internal.model.c r9, i r10, g r11, h r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 2) == 0) goto L5;
        com.vungle.ads.internal.model.c r3 = null;
    L7:
        if ((r13 & 4) == 0) goto L9;
        i r4 = null;
    L11:
        if ((r13 & 8) == 0) goto L13;
        g r5 = null;
    L15:
        if ((r13 & 16) == 0) goto L17;
        h r6 = null;
    L18:
        this(r8, r3, r4, r5, r6);
        return;
    L17:
        r6 = r12;
        goto L18
    L13:
        r5 = r11;
        goto L15
    L9:
        r4 = r10;
        goto L11
    L5:
        r3 = r9;
        goto L7
    }

    public static /* synthetic */ d copy$default(d r3, com.vungle.ads.internal.model.g r4, com.vungle.ads.internal.model.c r5, i r6, g r7, h r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.device;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = r3.app;
    L8:
        com.vungle.ads.internal.model.c r11 = r5;
        if ((r9 & 4) == 0) goto L11;
        r6 = r3.user;
    L11:
        i r0 = r6;
        if ((r9 & 8) == 0) goto L14;
        r7 = r3.ext;
    L14:
        g r1 = r7;
        if ((r9 & 16) == 0) goto L17;
        r8 = r3.request;
    L17:
        com.vungle.ads.internal.model.g r12 = r4;
        return r3.copy(r12, r11, r0, r1, r8);
    }

    @JvmStatic
    public static final void write$Self(@NotNull d r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        boolean r2 = false;
        r6.h0(r7, 0, com.vungle.ads.internal.model.g.a.INSTANCE, r5.device);
        if (r6.E(r7, 1) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r6.N(r7, 1, com.vungle.ads.internal.model.c.a.INSTANCE, r5.app);
    L12:
        if (r6.E(r7, 2) == false) goto L15;
    L13:
        boolean r3 = true;
    L18:
        if (r3 == false) goto L21;
        r6.N(r7, 2, i.a.INSTANCE, r5.user);
    L21:
        if (r6.E(r7, 3) == false) goto L24;
    L22:
        boolean r4 = true;
    L27:
        if (r4 == false) goto L30;
        r6.N(r7, 3, g.a.INSTANCE, r5.ext);
    L30:
        if (r6.E(r7, 4) == false) goto L33;
    L31:
        r2 = true;
    L35:
        if (r2 == false) goto L38;
        r6.N(r7, 4, h.a.INSTANCE, r5.request);
        return;
    L38:
        return;
    L33:
        if (r5.request == null) goto L35;
    L24:
        if (r5.ext != null) goto L22;
        r4 = false;
        goto L27
    L15:
        if (r5.user != null) goto L13;
        r3 = false;
        goto L18
    L6:
        if (r5.app != null) goto L4;
        r1 = false;
        goto L9
    }

    @NotNull
    public final com.vungle.ads.internal.model.g component1() {
        return this.device;
    }

    @Nullable
    public final com.vungle.ads.internal.model.c component2() {
        return this.app;
    }

    @Nullable
    public final i component3() {
        return this.user;
    }

    @Nullable
    public final g component4() {
        return this.ext;
    }

    @Nullable
    public final h component5() {
        return this.request;
    }

    @NotNull
    public final d copy(@NotNull com.vungle.ads.internal.model.g r8, @Nullable com.vungle.ads.internal.model.c r9, @Nullable i r10, @Nullable g r11, @Nullable h r12) {
        Intrinsics.checkNotNullParameter(r8, "device");
        return new d(r8, r9, r10, r11, r12);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof d) == true) goto L8;
        return false;
    L8:
        d r6 = (d) r5;
        if (Intrinsics.c(this.device, r6.device) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.app, r6.app) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.user, r6.user) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.ext, r6.ext) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.request, r6.request) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @Nullable
    public final com.vungle.ads.internal.model.c getApp() {
        return this.app;
    }

    @NotNull
    public final com.vungle.ads.internal.model.g getDevice() {
        return this.device;
    }

    @Nullable
    public final g getExt() {
        return this.ext;
    }

    @Nullable
    public final h getRequest() {
        return this.request;
    }

    @Nullable
    public final i getUser() {
        return this.user;
    }

    public int hashCode() {
        int r0 = this.device.hashCode() * 31;
        com.vungle.ads.internal.model.c r1 = this.app;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        i r5 = this.user;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        g r8 = this.ext;
        if (r8 != null) goto L13;
        int r9 = 0;
    L14:
        int r10 = (r7 + r9) * 31;
        h r11 = this.request;
        if (r11 == null) goto L19;
        r2 = r11.hashCode();
    L19:
        return r10 + r2;
    L13:
        r9 = r8.hashCode();
        goto L14
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    public final void setExt(@Nullable g r1) {
        this.ext = r1;
    }

    public final void setRequest(@Nullable h r1) {
        this.request = r1;
    }

    @NotNull
    public String toString() {
        return "CommonRequestBody(device=" + this.device + ", app=" + this.app + ", user=" + this.user + ", ext=" + this.ext + ", request=" + this.request + ')';
    }
}
