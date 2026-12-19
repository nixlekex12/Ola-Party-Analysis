package com.vungle.ads.internal.model;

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
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class f {

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final b cleverCache;

    @Nullable
    private final String configExtension;

    @Nullable
    private final d configSettings;

    @Nullable
    private final Boolean disableAdId;

    @Nullable
    private final e endpoints;

    @Nullable
    private final Boolean fpdEnabled;

    @Nullable
    private final Boolean isCacheableAssetsRequired;

    @Nullable
    private final Boolean isReportIncentivizedEnabled;

    @Nullable
    private final g logMetricsSettings;

    @Nullable
    private final List<com.vungle.ads.internal.model.i> placements;

    @Nullable
    private final Boolean rtaDebugging;

    @Nullable
    private final Integer sessionTimeout;

    @Nullable
    private final Integer signalSessionTimeout;

    @Nullable
    private final Boolean signalsDisabled;

    @Nullable
    private final h userPrivacy;

    @Nullable
    private final i viewAbility;

    @Nullable
    private final Boolean waitForConnectivityForTPAT;

    @Metadata
    @Deprecated
    public static final class a implements g0<f> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload", r0, 17);
            r1.l("reuse_assets", true);
            r1.l("config", true);
            r1.l("endpoints", true);
            r1.l("log_metrics", true);
            r1.l("placements", true);
            r1.l("user", true);
            r1.l("viewability", true);
            r1.l("config_extension", true);
            r1.l("disable_ad_id", true);
            r1.l("ri_enabled", true);
            r1.l("session_timeout", true);
            r1.l("wait_for_connectivity_for_tpat", true);
            r1.l("sdk_session_timeout", true);
            r1.l("cacheable_assets_required", true);
            r1.l("signals_disabled", true);
            r1.l("fpd_enabled", true);
            r1.l("rta_debugging", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.i r1 = kotlinx.serialization.internal.i.a;
            p0 r2 = p0.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(b.a.INSTANCE), kotlinx.serialization.builtins.a.t(d.a.INSTANCE), kotlinx.serialization.builtins.a.t(e.a.INSTANCE), kotlinx.serialization.builtins.a.t(g.a.INSTANCE), kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(com.vungle.ads.internal.model.i.a.INSTANCE)), kotlinx.serialization.builtins.a.t(h.a.INSTANCE), kotlinx.serialization.builtins.a.t(i.a.INSTANCE), kotlinx.serialization.builtins.a.t(z1.a), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public f deserialize(@NotNull kotlinx.serialization.encoding.e r51) {
            Intrinsics.checkNotNullParameter(r51, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r51.b(r1);
            if (r0.m() == false) goto L5;
            Object r2 = r0.l(r1, 0, b.a.INSTANCE, null);
            Object r4 = r0.l(r1, 1, d.a.INSTANCE, null);
            Object r3 = r0.l(r1, 2, e.a.INSTANCE, null);
            Object r5 = r0.l(r1, 3, g.a.INSTANCE, null);
            Object r7 = r0.l(r1, 4, new kotlinx.serialization.internal.f(com.vungle.ads.internal.model.i.a.INSTANCE), null);
            Object r12 = r0.l(r1, 5, h.a.INSTANCE, null);
            Object r11 = r0.l(r1, 6, i.a.INSTANCE, null);
            Object r10 = r0.l(r1, 7, z1.a, null);
            kotlinx.serialization.internal.i r13 = kotlinx.serialization.internal.i.a;
            Object r14 = r0.l(r1, 8, r13, null);
            Object r9 = r0.l(r1, 9, r13, null);
            p0 r15 = p0.a;
            Object r8 = r0.l(r1, 10, r15, null);
            Object r20 = r0.l(r1, 11, r13, null);
            Object r6 = r0.l(r1, 12, r15, null);
            Object r16 = r0.l(r1, 13, r13, null);
            Object r18 = r6;
            Object r17 = r0.l(r1, 14, r13, null);
            Object r28 = r5;
            int r30 = 131071;
            Object r19 = r3;
            Object r21 = r0.l(r1, 15, r13, null);
            Object r22 = r2;
            Object r110 = r0.l(r1, 16, r13, null);
            Object r23 = r4;
        L34:
            r0.c(r1);
            return new f(r30, (b) r22, (d) r23, (e) r19, (g) r28, (List) r7, (h) r12, (i) r11, (String) r10, (Boolean) r14, (Boolean) r9, (Integer) r8, (Boolean) r20, (Integer) r18, (Boolean) r16, (Boolean) r17, (Boolean) r21, (Boolean) r110, null);
        L5:
            Object r24 = null;
            Object r25 = null;
            r19 = null;
            Object r26 = null;
            Object r27 = null;
            Object r29 = null;
            Object r111 = null;
            Object r112 = null;
            Object r113 = null;
            Object r114 = null;
            Object r115 = null;
            Object r116 = null;
            Object r210 = null;
            Object r211 = null;
            Object r212 = null;
            Object r213 = null;
            Object r214 = null;
            int r31 = 0;
            boolean r215 = true;
        L6:
            if (r215 == false) goto L33;
            int r32 = r0.S(r1);
            switch(r32) {
                case -1: goto L32;
                case 0: goto L29;
                case 1: goto L28;
                case 2: goto L25;
                case 3: goto L24;
                case 4: goto L23;
                case 5: goto L22;
                case 6: goto L21;
                case 7: goto L20;
                case 8: goto L19;
                case 9: goto L18;
                case 10: goto L17;
                case 11: goto L16;
                case 12: goto L15;
                case 13: goto L14;
                case 14: goto L13;
                case 15: goto L12;
                case 16: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r32);
        L32:
            r26 = r26;
            r24 = r24;
            r25 = r25;
            r215 = false;
            goto L6
        L11:
            r24 = r24;
            r26 = r0.l(r1, 16, kotlinx.serialization.internal.i.a, r26);
            r31 = r31 | 65536;
        L27:
            r24 = r24;
            goto L6
        L12:
            r213 = r0.l(r1, 15, kotlinx.serialization.internal.i.a, r213);
            r31 = r31 | 32768;
        L26:
            r26 = r26;
            goto L27
        L13:
            r24 = r24;
            r212 = r0.l(r1, 14, kotlinx.serialization.internal.i.a, r212);
            r31 = r31 | 16384;
            r26 = r26;
            r213 = r213;
            goto L27
        L14:
            r24 = r24;
            r211 = r0.l(r1, 13, kotlinx.serialization.internal.i.a, r211);
            r31 = r31 | Segment.SIZE;
            r26 = r26;
            r212 = r212;
            goto L27
        L15:
            r24 = r24;
            r210 = r0.l(r1, 12, p0.a, r210);
            r31 = r31 | 4096;
            r26 = r26;
            r211 = r211;
            goto L27
        L16:
            r27 = r0.l(r1, 11, kotlinx.serialization.internal.i.a, r27);
            r31 = r31 | 2048;
            goto L26
        L17:
            r29 = r0.l(r1, 10, p0.a, r29);
            r31 = r31 | Segment.SHARE_MINIMUM;
            goto L26
        L18:
            r116 = r0.l(r1, 9, kotlinx.serialization.internal.i.a, r116);
            r31 = r31 | 512;
            goto L26
        L19:
            r111 = r0.l(r1, 8, kotlinx.serialization.internal.i.a, r111);
            r31 = r31 | 256;
            goto L26
        L20:
            r112 = r0.l(r1, 7, z1.a, r112);
            r31 = r31 | TJ.FLAG_FORCESSE3;
            goto L26
        L21:
            r113 = r0.l(r1, 6, i.a.INSTANCE, r113);
            r31 = r31 | 64;
            goto L26
        L22:
            r115 = r0.l(r1, 5, h.a.INSTANCE, r115);
            r31 = r31 | 32;
            goto L26
        L23:
            r114 = r0.l(r1, 4, new kotlinx.serialization.internal.f(com.vungle.ads.internal.model.i.a.INSTANCE), r114);
            r31 = r31 | 16;
            goto L26
        L24:
            r25 = r0.l(r1, 3, g.a.INSTANCE, r25);
            r31 = r31 | 8;
            goto L26
        L25:
            r19 = r0.l(r1, 2, e.a.INSTANCE, r19);
            r31 = r31 | 4;
            goto L26
        L28:
            r24 = r0.l(r1, 1, d.a.INSTANCE, r24);
            r31 = r31 | 2;
            r26 = r26;
        L30:
            r25 = r25;
            goto L6
        L29:
            r214 = r0.l(r1, 0, b.a.INSTANCE, r214);
            r31 = r31 | 1;
            r26 = r26;
            r24 = r24;
            goto L30
        L33:
            Object r216 = r24;
            r28 = r25;
            r110 = r26;
            r22 = r214;
            r30 = r31;
            r20 = r27;
            r8 = r29;
            r9 = r116;
            r21 = r213;
            r17 = r212;
            r16 = r211;
            r23 = r216;
            r18 = r210;
            r7 = r114;
            Object r49 = r115;
            r14 = r111;
            r10 = r112;
            r11 = r113;
            r12 = r49;
            goto L34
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
    @Serializable
    public static final class b {

        @NotNull
        public static final C0692b Companion = null;

        @Nullable
        private final Integer diskPercentage;

        @Nullable
        private final Long diskSize;

        @Nullable
        private final Boolean enabled;

        @Metadata
        @Deprecated
        public static final class a implements g0<b> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.CleverCache", r0, 3);
                r1.l("enabled", true);
                r1.l("disk_size", true);
                r1.l("disk_percentage", true);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(kotlinx.serialization.internal.i.a), kotlinx.serialization.builtins.a.t(z0.a), kotlinx.serialization.builtins.a.t(p0.a)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public b deserialize(@NotNull kotlinx.serialization.encoding.e r12) {
                Intrinsics.checkNotNullParameter(r12, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r13 = r12.b(r0);
                Object r2 = null;
                if (r13.m() == false) goto L5;
                Object r1 = r13.l(r0, 0, kotlinx.serialization.internal.i.a, null);
                Object r4 = r13.l(r0, 1, z0.a, null);
                Object r3 = r13.l(r0, 2, p0.a, null);
                Object r5 = r4;
                int r6 = 7;
            L19:
                r13.c(r0);
                return new b(r6, (Boolean) r1, (Long) r5, (Integer) r3, null);
            L5:
                Object r7 = null;
                Object r8 = null;
                int r9 = 0;
                boolean r10 = true;
            L6:
                if (r10 == false) goto L18;
                int r11 = r13.S(r0);
                if (r11 != (-1)) goto L9;
                r10 = false;
                goto L6
            L9:
                if (r11 != 0) goto L10;
                r2 = r13.l(r0, 0, kotlinx.serialization.internal.i.a, r2);
                r9 = r9 | 1;
                goto L6
            L10:
                if (r11 != 1) goto L11;
                r7 = r13.l(r0, 1, z0.a, r7);
                r9 = r9 | 2;
                goto L6
            L11:
                if (r11 != 2) goto L14;
                r8 = r13.l(r0, 2, p0.a, r8);
                r9 = r9 | 4;
                goto L6
            L14:
                throw new UnknownFieldException(r11);
            L18:
                r5 = r7;
                r1 = r2;
                r3 = r8;
                r6 = r9;
                goto L19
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

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.f$b$b, reason: collision with other inner class name */
        @Metadata
        public static final class C0692b {
            private C0692b() {
            }

            public /* synthetic */ C0692b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<b> serializer() {
                return a.INSTANCE;
            }
        }

        static {
            Companion = new C0692b(null);
        }

        public b() {
            this(null, null, null, 7, null);
        }

        @Deprecated
        public /* synthetic */ b(int r2, @SerialName Boolean r3, @SerialName Long r4, @SerialName Integer r5, u1 r6) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            r3 = Boolean.FALSE;
        L8:
            this.enabled = r3;
            if ((r2 & 2) != 0) goto L11;
            this.diskSize = 1000L;
        L13:
            if ((r2 & 4) != 0) goto L15;
            this.diskPercentage = 3;
            return;
        L15:
            this.diskPercentage = r5;
            return;
        L11:
            this.diskSize = r4;
            goto L13
        }

        public b(@Nullable Boolean r1, @Nullable Long r2, @Nullable Integer r3) {
            this.enabled = r1;
            this.diskSize = r2;
            this.diskPercentage = r3;
        }

        public /* synthetic */ b(Boolean r3, Long r4, Integer r5, int r6, DefaultConstructorMarker r7) {
            if ((r6 & 1) == 0) goto L6;
            r3 = Boolean.FALSE;
        L6:
            if ((r6 & 2) == 0) goto L9;
            r4 = 1000L;
        L9:
            if ((r6 & 4) == 0) goto L11;
            r5 = 3;
        L11:
            this(r3, r4, r5);
        }

        public static /* synthetic */ b copy$default(b r0, Boolean r1, Long r2, Integer r3, int r4, Object r5) {
            if ((r4 & 1) == 0) goto L6;
            r1 = r0.enabled;
        L6:
            if ((r4 & 2) == 0) goto L9;
            r2 = r0.diskSize;
        L9:
            if ((r4 & 4) == 0) goto L12;
            r3 = r0.diskPercentage;
        L12:
            return r0.copy(r1, r2, r3);
        }

        @SerialName
        public static /* synthetic */ void getDiskPercentage$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getDiskSize$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getEnabled$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull b r7, @NotNull kotlinx.serialization.encoding.d r8, @NotNull kotlinx.serialization.descriptors.f r9) {
            Intrinsics.checkNotNullParameter(r7, "self");
            Intrinsics.checkNotNullParameter(r8, "output");
            Intrinsics.checkNotNullParameter(r9, "serialDesc");
            boolean r0 = false;
            if (r8.E(r9, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r8.N(r9, 0, kotlinx.serialization.internal.i.a, r7.enabled);
        L12:
            if (r8.E(r9, 1) == false) goto L14;
        L13:
            boolean r2 = true;
        L21:
            if (r2 == false) goto L24;
            r8.N(r9, 1, z0.a, r7.diskSize);
        L24:
            if (r8.E(r9, 2) == false) goto L26;
        L25:
            r0 = true;
        L32:
            if (r0 == false) goto L35;
            r8.N(r9, 2, p0.a, r7.diskPercentage);
            return;
        L35:
            return;
        L26:
            Integer r3 = r7.diskPercentage;
            if (r3 == null) goto L25;
            if (r3.intValue() == 3) goto L32;
        L14:
            Long r4 = r7.diskSize;
            if (r4 == null) goto L13;
            if (r4.longValue() != 1000) goto L13;
            r2 = false;
            goto L21
        L6:
            if (Intrinsics.c(r7.enabled, Boolean.FALSE) == false) goto L4;
            r1 = false;
            goto L9
        }

        @Nullable
        public final Boolean component1() {
            return this.enabled;
        }

        @Nullable
        public final Long component2() {
            return this.diskSize;
        }

        @Nullable
        public final Integer component3() {
            return this.diskPercentage;
        }

        @NotNull
        public final b copy(@Nullable Boolean r2, @Nullable Long r3, @Nullable Integer r4) {
            return new b(r2, r3, r4);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (Intrinsics.c(this.enabled, r6.enabled) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.diskSize, r6.diskSize) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.diskPercentage, r6.diskPercentage) == true) goto L17;
            return false;
        L17:
            return true;
        }

        @Nullable
        public final Integer getDiskPercentage() {
            return this.diskPercentage;
        }

        @Nullable
        public final Long getDiskSize() {
            return this.diskSize;
        }

        @Nullable
        public final Boolean getEnabled() {
            return this.enabled;
        }

        public int hashCode() {
            Boolean r0 = this.enabled;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            Long r4 = this.diskSize;
            if (r4 != null) goto L9;
            int r5 = 0;
        L10:
            int r6 = (r3 + r5) * 31;
            Integer r7 = this.diskPercentage;
            if (r7 == null) goto L15;
            r1 = r7.hashCode();
        L15:
            return r6 + r1;
        L9:
            r5 = r4.hashCode();
            goto L10
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        @NotNull
        public String toString() {
            return "CleverCache(enabled=" + this.enabled + ", diskSize=" + this.diskSize + ", diskPercentage=" + this.diskPercentage + ')';
        }
    }

    @Metadata
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<f> serializer() {
            return a.INSTANCE;
        }
    }

    @Metadata
    @Serializable
    public static final class d {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final Long refreshTime;

        @Metadata
        @Deprecated
        public static final class a implements g0<d> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.ConfigSettings", r0, 1);
                r1.l("refresh_interval", true);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(z0.a)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public d deserialize(@NotNull kotlinx.serialization.encoding.e r9) {
                Intrinsics.checkNotNullParameter(r9, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r10 = r9.b(r0);
                u1 r2 = null;
                int r3 = 1;
                if (r10.m() == false) goto L5;
                Object r1 = r10.l(r0, 0, z0.a, null);
            L15:
                r10.c(r0);
                return new d(r3, (Long) r1, r2);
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
                r1 = r10.l(r0, 0, z0.a, r1);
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
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<d> serializer() {
                return a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Deprecated
        public /* synthetic */ d(int r2, @SerialName Long r3, u1 r4) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.refreshTime = null;
            return;
        L8:
            this.refreshTime = r3;
        }

        public d(@Nullable Long r1) {
            this.refreshTime = r1;
        }

        public /* synthetic */ d(Long r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = null;
        L5:
            this(r1);
        }

        public static /* synthetic */ d copy$default(d r0, Long r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.refreshTime;
        L6:
            return r0.copy(r1);
        }

        @SerialName
        public static /* synthetic */ void getRefreshTime$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull d r3, @NotNull kotlinx.serialization.encoding.d r4, @NotNull kotlinx.serialization.descriptors.f r5) {
            Intrinsics.checkNotNullParameter(r3, "self");
            Intrinsics.checkNotNullParameter(r4, "output");
            Intrinsics.checkNotNullParameter(r5, "serialDesc");
            boolean r2 = true;
            if (r4.E(r5, 0) == false) goto L6;
        L9:
            if (r2 == false) goto L12;
            r4.N(r5, 0, z0.a, r3.refreshTime);
            return;
        L12:
            return;
        L6:
            if (r3.refreshTime != null) goto L9;
            r2 = false;
            goto L9
        }

        @Nullable
        public final Long component1() {
            return this.refreshTime;
        }

        @NotNull
        public final d copy(@Nullable Long r2) {
            return new d(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof d) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.refreshTime, ((d) r4).refreshTime) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Nullable
        public final Long getRefreshTime() {
            return this.refreshTime;
        }

        public int hashCode() {
            Long r0 = this.refreshTime;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConfigSettings(refreshTime=" + this.refreshTime + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class e {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final String adsEndpoint;

        @Nullable
        private final String errorLogsEndpoint;

        @Nullable
        private final String metricsEndpoint;

        @Nullable
        private final String mraidEndpoint;

        @Nullable
        private final String riEndpoint;

        @Metadata
        @Deprecated
        public static final class a implements g0<e> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.Endpoints", r0, 5);
                r1.l("ads", true);
                r1.l("ri", true);
                r1.l("error_logs", true);
                r1.l("metrics", true);
                r1.l("mraid_js", true);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r1 = z1.a;
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public e deserialize(@NotNull kotlinx.serialization.encoding.e r17) {
                Intrinsics.checkNotNullParameter(r17, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r17.b(r1);
                Object r7 = null;
                if (r0.m() == false) goto L5;
                z1 r2 = z1.a;
                Object r6 = r0.l(r1, 0, r2, null);
                Object r8 = r0.l(r1, 1, r2, null);
                Object r5 = r0.l(r1, 2, r2, null);
                Object r3 = r0.l(r1, 3, r2, null);
                Object r4 = r0.l(r1, 4, r2, null);
                Object r10 = r5;
                int r9 = 31;
            L23:
                r0.c(r1);
                return new e(r9, (String) r6, (String) r8, (String) r10, (String) r3, (String) r4, null);
            L5:
                Object r11 = null;
                r10 = null;
                Object r12 = null;
                Object r13 = null;
                int r14 = 0;
                boolean r15 = true;
            L6:
                if (r15 == false) goto L22;
                int r16 = r0.S(r1);
                if (r16 != (-1)) goto L9;
                r15 = false;
                goto L6
            L9:
                if (r16 != 0) goto L10;
                r7 = r0.l(r1, 0, z1.a, r7);
                r14 = r14 | 1;
                goto L6
            L10:
                if (r16 != 1) goto L11;
                r11 = r0.l(r1, 1, z1.a, r11);
                r14 = r14 | 2;
                goto L6
            L11:
                if (r16 != 2) goto L12;
                r10 = r0.l(r1, 2, z1.a, r10);
                r14 = r14 | 4;
                goto L6
            L12:
                if (r16 != 3) goto L13;
                r12 = r0.l(r1, 3, z1.a, r12);
                r14 = r14 | 8;
                goto L6
            L13:
                if (r16 != 4) goto L16;
                r13 = r0.l(r1, 4, z1.a, r13);
                r14 = r14 | 16;
                goto L6
            L16:
                throw new UnknownFieldException(r16);
            L22:
                r9 = r14;
                r6 = r7;
                r8 = r11;
                r3 = r12;
                r4 = r13;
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

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull e r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                e.write$Self(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                serialize(r1, (e) r2);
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
            public final kotlinx.serialization.c<e> serializer() {
                return a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        public e() {
            this(null, null, null, null, null, 31, null);
        }

        @Deprecated
        public /* synthetic */ e(int r2, @SerialName String r3, @SerialName String r4, @SerialName String r5, @SerialName String r6, @SerialName String r7, u1 r8) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.adsEndpoint = null;
        L10:
            if ((r2 & 2) != 0) goto L12;
            this.riEndpoint = null;
        L14:
            if ((r2 & 4) != 0) goto L16;
            this.errorLogsEndpoint = null;
        L18:
            if ((r2 & 8) != 0) goto L20;
            this.metricsEndpoint = null;
        L22:
            if ((r2 & 16) != 0) goto L24;
            this.mraidEndpoint = null;
            return;
        L24:
            this.mraidEndpoint = r7;
            return;
        L20:
            this.metricsEndpoint = r6;
            goto L22
        L16:
            this.errorLogsEndpoint = r5;
            goto L18
        L12:
            this.riEndpoint = r4;
            goto L14
        L8:
            this.adsEndpoint = r3;
            goto L10
        }

        public e(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable String r5) {
            this.adsEndpoint = r1;
            this.riEndpoint = r2;
            this.errorLogsEndpoint = r3;
            this.metricsEndpoint = r4;
            this.mraidEndpoint = r5;
        }

        public /* synthetic */ e(String r5, String r6, String r7, String r8, String r9, int r10, DefaultConstructorMarker r11) {
            if ((r10 & 1) == 0) goto L5;
            String r12 = null;
        L7:
            if ((r10 & 2) == 0) goto L9;
            String r1 = null;
        L11:
            if ((r10 & 4) == 0) goto L13;
            String r2 = null;
        L15:
            if ((r10 & 8) == 0) goto L17;
            String r3 = null;
        L19:
            if ((r10 & 16) == 0) goto L21;
            String r13 = null;
        L22:
            this(r12, r1, r2, r3, r13);
            return;
        L21:
            r13 = r9;
            goto L22
        L17:
            r3 = r8;
            goto L19
        L13:
            r2 = r7;
            goto L15
        L9:
            r1 = r6;
            goto L11
        L5:
            r12 = r5;
            goto L7
        }

        public static /* synthetic */ e copy$default(e r3, String r4, String r5, String r6, String r7, String r8, int r9, Object r10) {
            if ((r9 & 1) == 0) goto L6;
            r4 = r3.adsEndpoint;
        L6:
            if ((r9 & 2) == 0) goto L8;
            r5 = r3.riEndpoint;
        L8:
            String r11 = r5;
            if ((r9 & 4) == 0) goto L11;
            r6 = r3.errorLogsEndpoint;
        L11:
            String r0 = r6;
            if ((r9 & 8) == 0) goto L14;
            r7 = r3.metricsEndpoint;
        L14:
            String r1 = r7;
            if ((r9 & 16) == 0) goto L17;
            r8 = r3.mraidEndpoint;
        L17:
            String r12 = r4;
            return r3.copy(r12, r11, r0, r1, r8);
        }

        @SerialName
        public static /* synthetic */ void getAdsEndpoint$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getErrorLogsEndpoint$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getMetricsEndpoint$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getMraidEndpoint$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getRiEndpoint$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull e r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
            Intrinsics.checkNotNullParameter(r5, "self");
            Intrinsics.checkNotNullParameter(r6, "output");
            Intrinsics.checkNotNullParameter(r7, "serialDesc");
            boolean r0 = false;
            if (r6.E(r7, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r6.N(r7, 0, z1.a, r5.adsEndpoint);
        L12:
            if (r6.E(r7, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r6.N(r7, 1, z1.a, r5.riEndpoint);
        L21:
            if (r6.E(r7, 2) == false) goto L24;
        L22:
            boolean r3 = true;
        L27:
            if (r3 == false) goto L30;
            r6.N(r7, 2, z1.a, r5.errorLogsEndpoint);
        L30:
            if (r6.E(r7, 3) == false) goto L33;
        L31:
            boolean r4 = true;
        L36:
            if (r4 == false) goto L39;
            r6.N(r7, 3, z1.a, r5.metricsEndpoint);
        L39:
            if (r6.E(r7, 4) == false) goto L42;
        L40:
            r0 = true;
        L44:
            if (r0 == false) goto L47;
            r6.N(r7, 4, z1.a, r5.mraidEndpoint);
            return;
        L47:
            return;
        L42:
            if (r5.mraidEndpoint == null) goto L44;
        L33:
            if (r5.metricsEndpoint != null) goto L31;
            r4 = false;
            goto L36
        L24:
            if (r5.errorLogsEndpoint != null) goto L22;
            r3 = false;
            goto L27
        L15:
            if (r5.riEndpoint != null) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r5.adsEndpoint != null) goto L4;
            r1 = false;
            goto L9
        }

        @Nullable
        public final String component1() {
            return this.adsEndpoint;
        }

        @Nullable
        public final String component2() {
            return this.riEndpoint;
        }

        @Nullable
        public final String component3() {
            return this.errorLogsEndpoint;
        }

        @Nullable
        public final String component4() {
            return this.metricsEndpoint;
        }

        @Nullable
        public final String component5() {
            return this.mraidEndpoint;
        }

        @NotNull
        public final e copy(@Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @Nullable String r12) {
            return new e(r8, r9, r10, r11, r12);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof e) == true) goto L8;
            return false;
        L8:
            e r6 = (e) r5;
            if (Intrinsics.c(this.adsEndpoint, r6.adsEndpoint) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.riEndpoint, r6.riEndpoint) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.errorLogsEndpoint, r6.errorLogsEndpoint) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.metricsEndpoint, r6.metricsEndpoint) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.mraidEndpoint, r6.mraidEndpoint) == true) goto L23;
            return false;
        L23:
            return true;
        }

        @Nullable
        public final String getAdsEndpoint() {
            return this.adsEndpoint;
        }

        @Nullable
        public final String getErrorLogsEndpoint() {
            return this.errorLogsEndpoint;
        }

        @Nullable
        public final String getMetricsEndpoint() {
            return this.metricsEndpoint;
        }

        @Nullable
        public final String getMraidEndpoint() {
            return this.mraidEndpoint;
        }

        @Nullable
        public final String getRiEndpoint() {
            return this.riEndpoint;
        }

        public int hashCode() {
            String r0 = this.adsEndpoint;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            String r4 = this.riEndpoint;
            if (r4 != null) goto L9;
            int r5 = 0;
        L10:
            int r6 = (r3 + r5) * 31;
            String r7 = this.errorLogsEndpoint;
            if (r7 != null) goto L13;
            int r8 = 0;
        L14:
            int r9 = (r6 + r8) * 31;
            String r10 = this.metricsEndpoint;
            if (r10 != null) goto L17;
            int r11 = 0;
        L18:
            int r12 = (r9 + r11) * 31;
            String r13 = this.mraidEndpoint;
            if (r13 == null) goto L23;
            r1 = r13.hashCode();
        L23:
            return r12 + r1;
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

        @NotNull
        public String toString() {
            return "Endpoints(adsEndpoint=" + this.adsEndpoint + ", riEndpoint=" + this.riEndpoint + ", errorLogsEndpoint=" + this.errorLogsEndpoint + ", metricsEndpoint=" + this.metricsEndpoint + ", mraidEndpoint=" + this.mraidEndpoint + ')';
        }
    }

    /* JADX INFO: renamed from: com.vungle.ads.internal.model.f$f, reason: collision with other inner class name */
    @Metadata
    @Serializable
    public static final class C0693f {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final String buttonAccept;

        @Nullable
        private final String buttonDeny;

        @Nullable
        private final String consentMessage;

        @Nullable
        private final String consentMessageVersion;

        @Nullable
        private final String consentTitle;

        @Nullable
        private final Boolean isCountryDataProtected;

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.f$f$a */
        @Metadata
        @Deprecated
        public static final class a implements g0<C0693f> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.GDPRSettings", r0, 6);
                r1.l("is_country_data_protected", true);
                r1.l("consent_title", true);
                r1.l("consent_message", true);
                r1.l("consent_message_version", true);
                r1.l("button_accept", true);
                r1.l("button_deny", true);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r1 = z1.a;
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(kotlinx.serialization.internal.i.a), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public C0693f deserialize(@NotNull kotlinx.serialization.encoding.e r17) {
                Intrinsics.checkNotNullParameter(r17, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r17.b(r1);
                int r3 = 5;
                Object r9 = null;
                if (r0.m() == false) goto L5;
                Object r2 = r0.l(r1, 0, kotlinx.serialization.internal.i.a, null);
                z1 r7 = z1.a;
                Object r8 = r0.l(r1, 1, r7, null);
                Object r6 = r0.l(r1, 2, r7, null);
                Object r4 = r0.l(r1, 3, r7, null);
                Object r5 = r0.l(r1, 4, r7, null);
                Object r10 = r0.l(r1, 5, r7, null);
                Object r11 = r8;
                int r12 = 63;
            L20:
                r0.c(r1);
                return new C0693f(r12, (Boolean) r2, (String) r11, (String) r6, (String) r4, (String) r5, (String) r10, null);
            L5:
                r11 = null;
                Object r13 = null;
                Object r14 = null;
                Object r15 = null;
                Object r16 = null;
                int r18 = 0;
                boolean r19 = true;
            L6:
                if (r19 == false) goto L19;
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
                r19 = false;
                goto L6
            L11:
                r16 = r0.l(r1, r3, z1.a, r16);
                r18 = r18 | 32;
                goto L6
            L12:
                r15 = r0.l(r1, 4, z1.a, r15);
                r18 = r18 | 16;
                goto L6
            L13:
                r14 = r0.l(r1, 3, z1.a, r14);
                r18 = r18 | 8;
                goto L6
            L14:
                r13 = r0.l(r1, 2, z1.a, r13);
                r18 = r18 | 4;
                goto L6
            L15:
                r11 = r0.l(r1, 1, z1.a, r11);
                r18 = r18 | 2;
                goto L6
            L16:
                r9 = r0.l(r1, 0, kotlinx.serialization.internal.i.a, r9);
                r18 = r18 | 1;
                r3 = 5;
                goto L6
            L19:
                r12 = r18;
                r2 = r9;
                r6 = r13;
                r4 = r14;
                r5 = r15;
                r10 = r16;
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

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull C0693f r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                C0693f.write$Self(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                serialize(r1, (C0693f) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.f$f$b */
        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<C0693f> serializer() {
                return a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        public C0693f() {
            this(null, null, null, null, null, null, 63, null);
        }

        @Deprecated
        public /* synthetic */ C0693f(int r2, @SerialName Boolean r3, @SerialName String r4, @SerialName String r5, @SerialName String r6, @SerialName String r7, @SerialName String r8, u1 r9) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.isCountryDataProtected = null;
        L10:
            if ((r2 & 2) != 0) goto L12;
            this.consentTitle = null;
        L14:
            if ((r2 & 4) != 0) goto L16;
            this.consentMessage = null;
        L18:
            if ((r2 & 8) != 0) goto L20;
            this.consentMessageVersion = null;
        L22:
            if ((r2 & 16) != 0) goto L24;
            this.buttonAccept = null;
        L26:
            if ((r2 & 32) != 0) goto L28;
            this.buttonDeny = null;
            return;
        L28:
            this.buttonDeny = r8;
            return;
        L24:
            this.buttonAccept = r7;
            goto L26
        L20:
            this.consentMessageVersion = r6;
            goto L22
        L16:
            this.consentMessage = r5;
            goto L18
        L12:
            this.consentTitle = r4;
            goto L14
        L8:
            this.isCountryDataProtected = r3;
            goto L10
        }

        public C0693f(@Nullable Boolean r1, @Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6) {
            this.isCountryDataProtected = r1;
            this.consentTitle = r2;
            this.consentMessage = r3;
            this.consentMessageVersion = r4;
            this.buttonAccept = r5;
            this.buttonDeny = r6;
        }

        public /* synthetic */ C0693f(Boolean r6, String r7, String r8, String r9, String r10, String r11, int r12, DefaultConstructorMarker r13) {
            if ((r12 & 1) == 0) goto L5;
            Boolean r14 = null;
        L7:
            if ((r12 & 2) == 0) goto L9;
            String r1 = null;
        L11:
            if ((r12 & 4) == 0) goto L13;
            String r2 = null;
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

        public static /* synthetic */ C0693f copy$default(C0693f r4, Boolean r5, String r6, String r7, String r8, String r9, String r10, int r11, Object r12) {
            if ((r11 & 1) == 0) goto L6;
            r5 = r4.isCountryDataProtected;
        L6:
            if ((r11 & 2) == 0) goto L8;
            r6 = r4.consentTitle;
        L8:
            String r13 = r6;
            if ((r11 & 4) == 0) goto L11;
            r7 = r4.consentMessage;
        L11:
            String r0 = r7;
            if ((r11 & 8) == 0) goto L14;
            r8 = r4.consentMessageVersion;
        L14:
            String r1 = r8;
            if ((r11 & 16) == 0) goto L17;
            r9 = r4.buttonAccept;
        L17:
            String r2 = r9;
            if ((r11 & 32) == 0) goto L20;
            r10 = r4.buttonDeny;
        L20:
            Boolean r14 = r5;
            return r4.copy(r14, r13, r0, r1, r2, r10);
        }

        @SerialName
        public static /* synthetic */ void getButtonAccept$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getButtonDeny$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getConsentMessage$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getConsentMessageVersion$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getConsentTitle$annotations() {
        }

        @SerialName
        public static /* synthetic */ void isCountryDataProtected$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull C0693f r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
            Intrinsics.checkNotNullParameter(r5, "self");
            Intrinsics.checkNotNullParameter(r6, "output");
            Intrinsics.checkNotNullParameter(r7, "serialDesc");
            boolean r0 = false;
            if (r6.E(r7, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r6.N(r7, 0, kotlinx.serialization.internal.i.a, r5.isCountryDataProtected);
        L12:
            if (r6.E(r7, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r6.N(r7, 1, z1.a, r5.consentTitle);
        L21:
            if (r6.E(r7, 2) == false) goto L24;
        L22:
            boolean r3 = true;
        L27:
            if (r3 == false) goto L30;
            r6.N(r7, 2, z1.a, r5.consentMessage);
        L30:
            if (r6.E(r7, 3) == false) goto L33;
        L31:
            boolean r4 = true;
        L36:
            if (r4 == false) goto L39;
            r6.N(r7, 3, z1.a, r5.consentMessageVersion);
        L39:
            if (r6.E(r7, 4) == false) goto L42;
        L40:
            boolean r8 = true;
        L45:
            if (r8 == false) goto L48;
            r6.N(r7, 4, z1.a, r5.buttonAccept);
        L48:
            if (r6.E(r7, 5) == false) goto L51;
        L49:
            r0 = true;
        L53:
            if (r0 == false) goto L56;
            r6.N(r7, 5, z1.a, r5.buttonDeny);
            return;
        L56:
            return;
        L51:
            if (r5.buttonDeny == null) goto L53;
        L42:
            if (r5.buttonAccept != null) goto L40;
            r8 = false;
            goto L45
        L33:
            if (r5.consentMessageVersion != null) goto L31;
            r4 = false;
            goto L36
        L24:
            if (r5.consentMessage != null) goto L22;
            r3 = false;
            goto L27
        L15:
            if (r5.consentTitle != null) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r5.isCountryDataProtected != null) goto L4;
            r1 = false;
            goto L9
        }

        @Nullable
        public final Boolean component1() {
            return this.isCountryDataProtected;
        }

        @Nullable
        public final String component2() {
            return this.consentTitle;
        }

        @Nullable
        public final String component3() {
            return this.consentMessage;
        }

        @Nullable
        public final String component4() {
            return this.consentMessageVersion;
        }

        @Nullable
        public final String component5() {
            return this.buttonAccept;
        }

        @Nullable
        public final String component6() {
            return this.buttonDeny;
        }

        @NotNull
        public final C0693f copy(@Nullable Boolean r9, @Nullable String r10, @Nullable String r11, @Nullable String r12, @Nullable String r13, @Nullable String r14) {
            return new C0693f(r9, r10, r11, r12, r13, r14);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof C0693f) == true) goto L8;
            return false;
        L8:
            C0693f r6 = (C0693f) r5;
            if (Intrinsics.c(this.isCountryDataProtected, r6.isCountryDataProtected) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.consentTitle, r6.consentTitle) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.consentMessage, r6.consentMessage) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.consentMessageVersion, r6.consentMessageVersion) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.buttonAccept, r6.buttonAccept) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.buttonDeny, r6.buttonDeny) == true) goto L26;
            return false;
        L26:
            return true;
        }

        @Nullable
        public final String getButtonAccept() {
            return this.buttonAccept;
        }

        @Nullable
        public final String getButtonDeny() {
            return this.buttonDeny;
        }

        @Nullable
        public final String getConsentMessage() {
            return this.consentMessage;
        }

        @Nullable
        public final String getConsentMessageVersion() {
            return this.consentMessageVersion;
        }

        @Nullable
        public final String getConsentTitle() {
            return this.consentTitle;
        }

        public int hashCode() {
            Boolean r0 = this.isCountryDataProtected;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            String r4 = this.consentTitle;
            if (r4 != null) goto L9;
            int r5 = 0;
        L10:
            int r6 = (r3 + r5) * 31;
            String r7 = this.consentMessage;
            if (r7 != null) goto L13;
            int r8 = 0;
        L14:
            int r9 = (r6 + r8) * 31;
            String r10 = this.consentMessageVersion;
            if (r10 != null) goto L17;
            int r11 = 0;
        L18:
            int r12 = (r9 + r11) * 31;
            String r13 = this.buttonAccept;
            if (r13 != null) goto L21;
            int r14 = 0;
        L22:
            int r15 = (r12 + r14) * 31;
            String r16 = this.buttonDeny;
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

        @Nullable
        public final Boolean isCountryDataProtected() {
            return this.isCountryDataProtected;
        }

        @NotNull
        public String toString() {
            return "GDPRSettings(isCountryDataProtected=" + this.isCountryDataProtected + ", consentTitle=" + this.consentTitle + ", consentMessage=" + this.consentMessage + ", consentMessageVersion=" + this.consentMessageVersion + ", buttonAccept=" + this.buttonAccept + ", buttonDeny=" + this.buttonDeny + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class g {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final Integer errorLogLevel;

        @Nullable
        private final Boolean metricsEnabled;

        @Metadata
        @Deprecated
        public static final class a implements g0<g> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.LogMetricsSettings", r0, 2);
                r1.l("error_log_level", true);
                r1.l("metrics_is_enabled", true);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(p0.a), kotlinx.serialization.builtins.a.t(kotlinx.serialization.internal.i.a)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public g deserialize(@NotNull kotlinx.serialization.encoding.e r11) {
                Intrinsics.checkNotNullParameter(r11, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r12 = r11.b(r0);
                u1 r2 = null;
                if (r12.m() == false) goto L5;
                Object r1 = r12.l(r0, 0, p0.a, null);
                Object r3 = r12.l(r0, 1, kotlinx.serialization.internal.i.a, null);
                int r4 = 3;
            L17:
                r12.c(r0);
                return new g(r4, (Integer) r1, (Boolean) r3, r2);
            L5:
                r1 = null;
                Object r5 = null;
                int r6 = 0;
                boolean r7 = true;
            L6:
                if (r7 == false) goto L16;
                int r8 = r12.S(r0);
                if (r8 != (-1)) goto L9;
                r7 = false;
                goto L6
            L9:
                if (r8 != 0) goto L10;
                r1 = r12.l(r0, 0, p0.a, r1);
                r6 = r6 | 1;
                goto L6
            L10:
                if (r8 != 1) goto L13;
                r5 = r12.l(r0, 1, kotlinx.serialization.internal.i.a, r5);
                r6 = r6 | 2;
                goto L6
            L13:
                throw new UnknownFieldException(r8);
            L16:
                r3 = r5;
                r4 = r6;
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
        public /* synthetic */ g(int r2, @SerialName Integer r3, @SerialName Boolean r4, u1 r5) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.errorLogLevel = null;
        L10:
            if ((r2 & 2) != 0) goto L12;
            this.metricsEnabled = null;
            return;
        L12:
            this.metricsEnabled = r4;
            return;
        L8:
            this.errorLogLevel = r3;
            goto L10
        }

        public g(@Nullable Integer r1, @Nullable Boolean r2) {
            this.errorLogLevel = r1;
            this.metricsEnabled = r2;
        }

        public /* synthetic */ g(Integer r2, Boolean r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r2 = null;
        L6:
            if ((r4 & 2) == 0) goto L8;
            r3 = null;
        L8:
            this(r2, r3);
        }

        public static /* synthetic */ g copy$default(g r0, Integer r1, Boolean r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.errorLogLevel;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.metricsEnabled;
        L9:
            return r0.copy(r1, r2);
        }

        @SerialName
        public static /* synthetic */ void getErrorLogLevel$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getMetricsEnabled$annotations() {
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
            r5.N(r6, 0, p0.a, r4.errorLogLevel);
        L12:
            if (r5.E(r6, 1) == false) goto L15;
        L13:
            r0 = true;
        L17:
            if (r0 == false) goto L20;
            r5.N(r6, 1, kotlinx.serialization.internal.i.a, r4.metricsEnabled);
            return;
        L20:
            return;
        L15:
            if (r4.metricsEnabled == null) goto L17;
        L6:
            if (r4.errorLogLevel != null) goto L4;
            r1 = false;
            goto L9
        }

        @Nullable
        public final Integer component1() {
            return this.errorLogLevel;
        }

        @Nullable
        public final Boolean component2() {
            return this.metricsEnabled;
        }

        @NotNull
        public final g copy(@Nullable Integer r2, @Nullable Boolean r3) {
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
            if (Intrinsics.c(this.errorLogLevel, r6.errorLogLevel) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.metricsEnabled, r6.metricsEnabled) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @Nullable
        public final Integer getErrorLogLevel() {
            return this.errorLogLevel;
        }

        @Nullable
        public final Boolean getMetricsEnabled() {
            return this.metricsEnabled;
        }

        public int hashCode() {
            Integer r0 = this.errorLogLevel;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            Boolean r4 = this.metricsEnabled;
            if (r4 == null) goto L11;
            r1 = r4.hashCode();
        L11:
            return r3 + r1;
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        @NotNull
        public String toString() {
            return "LogMetricsSettings(errorLogLevel=" + this.errorLogLevel + ", metricsEnabled=" + this.metricsEnabled + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class h {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final C0693f gdpr;

        @Metadata
        @Deprecated
        public static final class a implements g0<h> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.UserPrivacy", r0, 1);
                r1.l("gdpr", true);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(C0693f.a.INSTANCE)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public h deserialize(@NotNull kotlinx.serialization.encoding.e r9) {
                Intrinsics.checkNotNullParameter(r9, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r10 = r9.b(r0);
                u1 r2 = null;
                int r3 = 1;
                if (r10.m() == false) goto L5;
                Object r1 = r10.l(r0, 0, C0693f.a.INSTANCE, null);
            L15:
                r10.c(r0);
                return new h(r3, (C0693f) r1, r2);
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
                r1 = r10.l(r0, 0, C0693f.a.INSTANCE, r1);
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

        /* JADX WARN: Multi-variable type inference failed */
        public h() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Deprecated
        public /* synthetic */ h(int r2, @SerialName C0693f r3, u1 r4) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.gdpr = null;
            return;
        L8:
            this.gdpr = r3;
        }

        public h(@Nullable C0693f r1) {
            this.gdpr = r1;
        }

        public /* synthetic */ h(C0693f r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = null;
        L5:
            this(r1);
        }

        public static /* synthetic */ h copy$default(h r0, C0693f r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.gdpr;
        L6:
            return r0.copy(r1);
        }

        @SerialName
        public static /* synthetic */ void getGdpr$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull h r3, @NotNull kotlinx.serialization.encoding.d r4, @NotNull kotlinx.serialization.descriptors.f r5) {
            Intrinsics.checkNotNullParameter(r3, "self");
            Intrinsics.checkNotNullParameter(r4, "output");
            Intrinsics.checkNotNullParameter(r5, "serialDesc");
            boolean r2 = true;
            if (r4.E(r5, 0) == false) goto L6;
        L9:
            if (r2 == false) goto L12;
            r4.N(r5, 0, C0693f.a.INSTANCE, r3.gdpr);
            return;
        L12:
            return;
        L6:
            if (r3.gdpr != null) goto L9;
            r2 = false;
            goto L9
        }

        @Nullable
        public final C0693f component1() {
            return this.gdpr;
        }

        @NotNull
        public final h copy(@Nullable C0693f r2) {
            return new h(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof h) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.gdpr, ((h) r4).gdpr) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Nullable
        public final C0693f getGdpr() {
            return this.gdpr;
        }

        public int hashCode() {
            C0693f r0 = this.gdpr;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.hashCode();
        }

        @NotNull
        public String toString() {
            return "UserPrivacy(gdpr=" + this.gdpr + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class i {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final Boolean om;

        @Metadata
        @Deprecated
        public static final class a implements g0<i> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.ViewAbilitySettings", r0, 1);
                r1.l("om", true);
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
            public i deserialize(@NotNull kotlinx.serialization.encoding.e r9) {
                Intrinsics.checkNotNullParameter(r9, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r10 = r9.b(r0);
                u1 r2 = null;
                int r3 = 1;
                if (r10.m() == false) goto L5;
                Object r1 = r10.l(r0, 0, kotlinx.serialization.internal.i.a, null);
            L15:
                r10.c(r0);
                return new i(r3, (Boolean) r1, r2);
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

        /* JADX WARN: Multi-variable type inference failed */
        public i() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Deprecated
        public /* synthetic */ i(int r2, @SerialName Boolean r3, u1 r4) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.om = null;
            return;
        L8:
            this.om = r3;
        }

        public i(@Nullable Boolean r1) {
            this.om = r1;
        }

        public /* synthetic */ i(Boolean r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = null;
        L5:
            this(r1);
        }

        public static /* synthetic */ i copy$default(i r0, Boolean r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.om;
        L6:
            return r0.copy(r1);
        }

        @SerialName
        public static /* synthetic */ void getOm$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull i r3, @NotNull kotlinx.serialization.encoding.d r4, @NotNull kotlinx.serialization.descriptors.f r5) {
            Intrinsics.checkNotNullParameter(r3, "self");
            Intrinsics.checkNotNullParameter(r4, "output");
            Intrinsics.checkNotNullParameter(r5, "serialDesc");
            boolean r2 = true;
            if (r4.E(r5, 0) == false) goto L6;
        L9:
            if (r2 == false) goto L12;
            r4.N(r5, 0, kotlinx.serialization.internal.i.a, r3.om);
            return;
        L12:
            return;
        L6:
            if (r3.om != null) goto L9;
            r2 = false;
            goto L9
        }

        @Nullable
        public final Boolean component1() {
            return this.om;
        }

        @NotNull
        public final i copy(@Nullable Boolean r2) {
            return new i(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof i) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.om, ((i) r4).om) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Nullable
        public final Boolean getOm() {
            return this.om;
        }

        public int hashCode() {
            Boolean r0 = this.om;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewAbilitySettings(om=" + this.om + ')';
        }
    }

    static {
        Companion = new c(null);
    }

    public f() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    @Deprecated
    public /* synthetic */ f(int r5, @SerialName b r6, @SerialName d r7, @SerialName e r8, @SerialName g r9, @SerialName List r10, @SerialName h r11, @SerialName i r12, @SerialName String r13, @SerialName Boolean r14, @SerialName Boolean r15, @SerialName Integer r16, @SerialName Boolean r17, @SerialName Integer r18, @SerialName Boolean r19, @SerialName Boolean r20, @SerialName Boolean r21, @SerialName Boolean r22, u1 r23) {
        if ((r5 & 0) == 0) goto L6;
        k1.a(r5, 0, a.INSTANCE.getDescriptor());
    L6:
        if ((r5 & 1) != 0) goto L8;
        this.cleverCache = null;
    L10:
        if ((r5 & 2) != 0) goto L12;
        this.configSettings = null;
    L14:
        if ((r5 & 4) != 0) goto L16;
        this.endpoints = null;
    L18:
        if ((r5 & 8) != 0) goto L20;
        this.logMetricsSettings = null;
    L22:
        if ((r5 & 16) != 0) goto L24;
        this.placements = null;
    L26:
        if ((r5 & 32) != 0) goto L28;
        this.userPrivacy = null;
    L30:
        if ((r5 & 64) != 0) goto L32;
        this.viewAbility = null;
    L34:
        if ((r5 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.configExtension = null;
    L38:
        if ((r5 & 256) != 0) goto L40;
        Boolean r2 = Boolean.TRUE;
    L41:
        this.disableAdId = r2;
        if ((r5 & 512) != 0) goto L44;
        this.isReportIncentivizedEnabled = null;
    L46:
        if ((r5 & Segment.SHARE_MINIMUM) != 0) goto L48;
        this.sessionTimeout = null;
    L50:
        if ((r5 & 2048) != 0) goto L52;
        this.waitForConnectivityForTPAT = null;
    L54:
        if ((r5 & 4096) != 0) goto L56;
        this.signalSessionTimeout = null;
    L58:
        if ((r5 & Segment.SIZE) != 0) goto L60;
        this.isCacheableAssetsRequired = null;
    L62:
        if ((r5 & 16384) != 0) goto L64;
        this.signalsDisabled = null;
    L66:
        if ((32768 & r5) != 0) goto L68;
        this.fpdEnabled = null;
    L70:
        if ((r5 & 65536) != 0) goto L72;
        this.rtaDebugging = null;
        return;
    L72:
        this.rtaDebugging = r22;
        return;
    L68:
        this.fpdEnabled = r21;
        goto L70
    L64:
        this.signalsDisabled = r20;
        goto L66
    L60:
        this.isCacheableAssetsRequired = r19;
        goto L62
    L56:
        this.signalSessionTimeout = r18;
        goto L58
    L52:
        this.waitForConnectivityForTPAT = r17;
        goto L54
    L48:
        this.sessionTimeout = r16;
        goto L50
    L44:
        this.isReportIncentivizedEnabled = r15;
        goto L46
    L40:
        r2 = r14;
        goto L41
    L36:
        this.configExtension = r13;
        goto L38
    L32:
        this.viewAbility = r12;
        goto L34
    L28:
        this.userPrivacy = r11;
        goto L30
    L24:
        this.placements = r10;
        goto L26
    L20:
        this.logMetricsSettings = r9;
        goto L22
    L16:
        this.endpoints = r8;
        goto L18
    L12:
        this.configSettings = r7;
        goto L14
    L8:
        this.cleverCache = r6;
        goto L10
    }

    public f(@Nullable b r3, @Nullable d r4, @Nullable e r5, @Nullable g r6, @Nullable List<com.vungle.ads.internal.model.i> r7, @Nullable h r8, @Nullable i r9, @Nullable String r10, @Nullable Boolean r11, @Nullable Boolean r12, @Nullable Integer r13, @Nullable Boolean r14, @Nullable Integer r15, @Nullable Boolean r16, @Nullable Boolean r17, @Nullable Boolean r18, @Nullable Boolean r19) {
        this.cleverCache = r3;
        this.configSettings = r4;
        this.endpoints = r5;
        this.logMetricsSettings = r6;
        this.placements = r7;
        this.userPrivacy = r8;
        this.viewAbility = r9;
        this.configExtension = r10;
        this.disableAdId = r11;
        this.isReportIncentivizedEnabled = r12;
        this.sessionTimeout = r13;
        this.waitForConnectivityForTPAT = r14;
        this.signalSessionTimeout = r15;
        this.isCacheableAssetsRequired = r16;
        this.signalsDisabled = r17;
        this.fpdEnabled = r18;
        this.rtaDebugging = r19;
    }

    public /* synthetic */ f(b r19, d r20, e r21, g r22, List r23, h r24, i r25, String r26, Boolean r27, Boolean r28, Integer r29, Boolean r30, Integer r31, Boolean r32, Boolean r33, Boolean r34, Boolean r35, int r36, DefaultConstructorMarker r37) {
        if ((r36 & 1) == 0) goto L5;
        b r1 = null;
    L7:
        if ((r36 & 2) == 0) goto L9;
        d r3 = null;
    L11:
        if ((r36 & 4) == 0) goto L13;
        e r4 = null;
    L15:
        if ((r36 & 8) == 0) goto L17;
        g r5 = null;
    L19:
        if ((r36 & 16) == 0) goto L21;
        List r6 = null;
    L23:
        if ((r36 & 32) == 0) goto L25;
        h r7 = null;
    L27:
        if ((r36 & 64) == 0) goto L29;
        i r8 = null;
    L31:
        if ((r36 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r9 = null;
    L35:
        if ((r36 & 256) == 0) goto L37;
        Boolean r10 = Boolean.TRUE;
    L39:
        if ((r36 & 512) == 0) goto L41;
        Boolean r11 = null;
    L43:
        if ((r36 & Segment.SHARE_MINIMUM) == 0) goto L45;
        Integer r12 = null;
    L47:
        if ((r36 & 2048) == 0) goto L49;
        Boolean r13 = null;
    L51:
        if ((r36 & 4096) == 0) goto L53;
        Integer r14 = null;
    L55:
        if ((r36 & Segment.SIZE) == 0) goto L57;
        Boolean r15 = null;
    L59:
        if ((r36 & 16384) == 0) goto L61;
        Boolean r2 = null;
    L63:
        if ((r36 & 32768) == 0) goto L65;
        Boolean r16 = null;
    L67:
        if ((r36 & 65536) == 0) goto L69;
        Boolean r0 = null;
    L70:
        this(r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r2, r16, r0);
        return;
    L69:
        r0 = r35;
        goto L70
    L65:
        r16 = r34;
        goto L67
    L61:
        r2 = r33;
        goto L63
    L57:
        r15 = r32;
        goto L59
    L53:
        r14 = r31;
        goto L55
    L49:
        r13 = r30;
        goto L51
    L45:
        r12 = r29;
        goto L47
    L41:
        r11 = r28;
        goto L43
    L37:
        r10 = r27;
        goto L39
    L33:
        r9 = r26;
        goto L35
    L29:
        r8 = r25;
        goto L31
    L25:
        r7 = r24;
        goto L27
    L21:
        r6 = r23;
        goto L23
    L17:
        r5 = r22;
        goto L19
    L13:
        r4 = r21;
        goto L15
    L9:
        r3 = r20;
        goto L11
    L5:
        r1 = r19;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ f copy$default(f r17, b r18, d r19, e r20, g r21, List r22, h r23, i r24, String r25, Boolean r26, Boolean r27, Integer r28, Boolean r29, Integer r30, Boolean r31, Boolean r32, Boolean r33, Boolean r34, int r35, Object r36) {
        if ((r35 & 1) == 0) goto L5;
        b r2 = r17.cleverCache;
    L7:
        if ((r35 & 2) == 0) goto L9;
        d r3 = r17.configSettings;
    L11:
        if ((r35 & 4) == 0) goto L13;
        e r4 = r17.endpoints;
    L15:
        if ((r35 & 8) == 0) goto L17;
        g r5 = r17.logMetricsSettings;
    L19:
        if ((r35 & 16) == 0) goto L21;
        List r6 = r17.placements;
    L23:
        if ((r35 & 32) == 0) goto L25;
        h r7 = r17.userPrivacy;
    L27:
        if ((r35 & 64) == 0) goto L29;
        i r8 = r17.viewAbility;
    L31:
        if ((r35 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r9 = r17.configExtension;
    L35:
        if ((r35 & 256) == 0) goto L37;
        Boolean r10 = r17.disableAdId;
    L39:
        if ((r35 & 512) == 0) goto L41;
        Boolean r11 = r17.isReportIncentivizedEnabled;
    L43:
        if ((r35 & Segment.SHARE_MINIMUM) == 0) goto L45;
        Integer r12 = r17.sessionTimeout;
    L47:
        if ((r35 & 2048) == 0) goto L49;
        Boolean r13 = r17.waitForConnectivityForTPAT;
    L51:
        if ((r35 & 4096) == 0) goto L53;
        Integer r14 = r17.signalSessionTimeout;
    L55:
        if ((r35 & Segment.SIZE) == 0) goto L57;
        Boolean r15 = r17.isCacheableAssetsRequired;
    L58:
        Boolean r37 = r15;
        if ((r35 & 16384) == 0) goto L61;
        Boolean r16 = r17.signalsDisabled;
    L62:
        Boolean r38 = r16;
        if ((r35 & 32768) == 0) goto L65;
        Boolean r110 = r17.fpdEnabled;
    L67:
        if ((r35 & 65536) == 0) goto L69;
        Boolean r1 = r17.rtaDebugging;
    L71:
        return r17.copy(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r37, r38, r110, r1);
    L69:
        r1 = r34;
        goto L71
    L65:
        r110 = r33;
        goto L67
    L61:
        r16 = r32;
        goto L62
    L57:
        r15 = r31;
        goto L58
    L53:
        r14 = r30;
        goto L55
    L49:
        r13 = r29;
        goto L51
    L45:
        r12 = r28;
        goto L47
    L41:
        r11 = r27;
        goto L43
    L37:
        r10 = r26;
        goto L39
    L33:
        r9 = r25;
        goto L35
    L29:
        r8 = r24;
        goto L31
    L25:
        r7 = r23;
        goto L27
    L21:
        r6 = r22;
        goto L23
    L17:
        r5 = r21;
        goto L19
    L13:
        r4 = r20;
        goto L15
    L9:
        r3 = r19;
        goto L11
    L5:
        r2 = r18;
        goto L7
    }

    @SerialName
    public static /* synthetic */ void getCleverCache$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getConfigExtension$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getConfigSettings$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getDisableAdId$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getEndpoints$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getFpdEnabled$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getLogMetricsSettings$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getPlacements$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getRtaDebugging$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getSessionTimeout$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getSignalSessionTimeout$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getSignalsDisabled$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getUserPrivacy$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getViewAbility$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getWaitForConnectivityForTPAT$annotations() {
    }

    @SerialName
    public static /* synthetic */ void isCacheableAssetsRequired$annotations() {
    }

    @SerialName
    public static /* synthetic */ void isReportIncentivizedEnabled$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull f r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        boolean r0 = false;
        if (r6.E(r7, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r6.N(r7, 0, b.a.INSTANCE, r5.cleverCache);
    L12:
        if (r6.E(r7, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r6.N(r7, 1, d.a.INSTANCE, r5.configSettings);
    L21:
        if (r6.E(r7, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r6.N(r7, 2, e.a.INSTANCE, r5.endpoints);
    L30:
        if (r6.E(r7, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r6.N(r7, 3, g.a.INSTANCE, r5.logMetricsSettings);
    L39:
        if (r6.E(r7, 4) == false) goto L42;
    L40:
        boolean r8 = true;
    L45:
        if (r8 == false) goto L48;
        r6.N(r7, 4, new kotlinx.serialization.internal.f(com.vungle.ads.internal.model.i.a.INSTANCE), r5.placements);
    L48:
        if (r6.E(r7, 5) == false) goto L51;
    L49:
        boolean r9 = true;
    L54:
        if (r9 == false) goto L57;
        r6.N(r7, 5, h.a.INSTANCE, r5.userPrivacy);
    L57:
        if (r6.E(r7, 6) == false) goto L60;
    L58:
        boolean r10 = true;
    L63:
        if (r10 == false) goto L66;
        r6.N(r7, 6, i.a.INSTANCE, r5.viewAbility);
    L66:
        if (r6.E(r7, 7) == false) goto L69;
    L67:
        boolean r11 = true;
    L72:
        if (r11 == false) goto L75;
        r6.N(r7, 7, z1.a, r5.configExtension);
    L75:
        if (r6.E(r7, 8) == false) goto L78;
    L76:
        boolean r12 = true;
    L81:
        if (r12 == false) goto L84;
        r6.N(r7, 8, kotlinx.serialization.internal.i.a, r5.disableAdId);
    L84:
        if (r6.E(r7, 9) == false) goto L87;
    L85:
        boolean r13 = true;
    L90:
        if (r13 == false) goto L93;
        r6.N(r7, 9, kotlinx.serialization.internal.i.a, r5.isReportIncentivizedEnabled);
    L93:
        if (r6.E(r7, 10) == false) goto L96;
    L94:
        boolean r14 = true;
    L99:
        if (r14 == false) goto L102;
        r6.N(r7, 10, p0.a, r5.sessionTimeout);
    L102:
        if (r6.E(r7, 11) == false) goto L105;
    L103:
        boolean r15 = true;
    L108:
        if (r15 == false) goto L111;
        r6.N(r7, 11, kotlinx.serialization.internal.i.a, r5.waitForConnectivityForTPAT);
    L111:
        if (r6.E(r7, 12) == false) goto L114;
    L112:
        boolean r16 = true;
    L117:
        if (r16 == false) goto L120;
        r6.N(r7, 12, p0.a, r5.signalSessionTimeout);
    L120:
        if (r6.E(r7, 13) == false) goto L123;
    L121:
        boolean r17 = true;
    L126:
        if (r17 == false) goto L129;
        r6.N(r7, 13, kotlinx.serialization.internal.i.a, r5.isCacheableAssetsRequired);
    L129:
        if (r6.E(r7, 14) == false) goto L132;
    L130:
        boolean r18 = true;
    L135:
        if (r18 == false) goto L138;
        r6.N(r7, 14, kotlinx.serialization.internal.i.a, r5.signalsDisabled);
    L138:
        if (r6.E(r7, 15) == false) goto L141;
    L139:
        boolean r19 = true;
    L144:
        if (r19 == false) goto L147;
        r6.N(r7, 15, kotlinx.serialization.internal.i.a, r5.fpdEnabled);
    L147:
        if (r6.E(r7, 16) == false) goto L150;
    L148:
        r0 = true;
    L152:
        if (r0 == false) goto L155;
        r6.N(r7, 16, kotlinx.serialization.internal.i.a, r5.rtaDebugging);
        return;
    L155:
        return;
    L150:
        if (r5.rtaDebugging == null) goto L152;
    L141:
        if (r5.fpdEnabled != null) goto L139;
        r19 = false;
        goto L144
    L132:
        if (r5.signalsDisabled != null) goto L130;
        r18 = false;
        goto L135
    L123:
        if (r5.isCacheableAssetsRequired != null) goto L121;
        r17 = false;
        goto L126
    L114:
        if (r5.signalSessionTimeout != null) goto L112;
        r16 = false;
        goto L117
    L105:
        if (r5.waitForConnectivityForTPAT != null) goto L103;
        r15 = false;
        goto L108
    L96:
        if (r5.sessionTimeout != null) goto L94;
        r14 = false;
        goto L99
    L87:
        if (r5.isReportIncentivizedEnabled != null) goto L85;
        r13 = false;
        goto L90
    L78:
        if (Intrinsics.c(r5.disableAdId, Boolean.TRUE) == false) goto L76;
        r12 = false;
        goto L81
    L69:
        if (r5.configExtension != null) goto L67;
        r11 = false;
        goto L72
    L60:
        if (r5.viewAbility != null) goto L58;
        r10 = false;
        goto L63
    L51:
        if (r5.userPrivacy != null) goto L49;
        r9 = false;
        goto L54
    L42:
        if (r5.placements != null) goto L40;
        r8 = false;
        goto L45
    L33:
        if (r5.logMetricsSettings != null) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r5.endpoints != null) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r5.configSettings != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r5.cleverCache != null) goto L4;
        r1 = false;
        goto L9
    }

    @Nullable
    public final b component1() {
        return this.cleverCache;
    }

    @Nullable
    public final Boolean component10() {
        return this.isReportIncentivizedEnabled;
    }

    @Nullable
    public final Integer component11() {
        return this.sessionTimeout;
    }

    @Nullable
    public final Boolean component12() {
        return this.waitForConnectivityForTPAT;
    }

    @Nullable
    public final Integer component13() {
        return this.signalSessionTimeout;
    }

    @Nullable
    public final Boolean component14() {
        return this.isCacheableAssetsRequired;
    }

    @Nullable
    public final Boolean component15() {
        return this.signalsDisabled;
    }

    @Nullable
    public final Boolean component16() {
        return this.fpdEnabled;
    }

    @Nullable
    public final Boolean component17() {
        return this.rtaDebugging;
    }

    @Nullable
    public final d component2() {
        return this.configSettings;
    }

    @Nullable
    public final e component3() {
        return this.endpoints;
    }

    @Nullable
    public final g component4() {
        return this.logMetricsSettings;
    }

    @Nullable
    public final List<com.vungle.ads.internal.model.i> component5() {
        return this.placements;
    }

    @Nullable
    public final h component6() {
        return this.userPrivacy;
    }

    @Nullable
    public final i component7() {
        return this.viewAbility;
    }

    @Nullable
    public final String component8() {
        return this.configExtension;
    }

    @Nullable
    public final Boolean component9() {
        return this.disableAdId;
    }

    @NotNull
    public final f copy(@Nullable b r20, @Nullable d r21, @Nullable e r22, @Nullable g r23, @Nullable List<com.vungle.ads.internal.model.i> r24, @Nullable h r25, @Nullable i r26, @Nullable String r27, @Nullable Boolean r28, @Nullable Boolean r29, @Nullable Integer r30, @Nullable Boolean r31, @Nullable Integer r32, @Nullable Boolean r33, @Nullable Boolean r34, @Nullable Boolean r35, @Nullable Boolean r36) {
        return new f(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f) == true) goto L8;
        return false;
    L8:
        f r6 = (f) r5;
        if (Intrinsics.c(this.cleverCache, r6.cleverCache) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.configSettings, r6.configSettings) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.endpoints, r6.endpoints) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.logMetricsSettings, r6.logMetricsSettings) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.placements, r6.placements) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.userPrivacy, r6.userPrivacy) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.viewAbility, r6.viewAbility) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.configExtension, r6.configExtension) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.disableAdId, r6.disableAdId) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.isReportIncentivizedEnabled, r6.isReportIncentivizedEnabled) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.sessionTimeout, r6.sessionTimeout) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.waitForConnectivityForTPAT, r6.waitForConnectivityForTPAT) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.signalSessionTimeout, r6.signalSessionTimeout) == true) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.isCacheableAssetsRequired, r6.isCacheableAssetsRequired) == true) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.signalsDisabled, r6.signalsDisabled) == true) goto L54;
        return false;
    L54:
        if (Intrinsics.c(this.fpdEnabled, r6.fpdEnabled) == true) goto L57;
        return false;
    L57:
        if (Intrinsics.c(this.rtaDebugging, r6.rtaDebugging) == true) goto L59;
        return false;
    L59:
        return true;
    }

    @Nullable
    public final b getCleverCache() {
        return this.cleverCache;
    }

    @Nullable
    public final String getConfigExtension() {
        return this.configExtension;
    }

    @Nullable
    public final d getConfigSettings() {
        return this.configSettings;
    }

    @Nullable
    public final Boolean getDisableAdId() {
        return this.disableAdId;
    }

    @Nullable
    public final e getEndpoints() {
        return this.endpoints;
    }

    @Nullable
    public final Boolean getFpdEnabled() {
        return this.fpdEnabled;
    }

    @Nullable
    public final g getLogMetricsSettings() {
        return this.logMetricsSettings;
    }

    @Nullable
    public final List<com.vungle.ads.internal.model.i> getPlacements() {
        return this.placements;
    }

    @Nullable
    public final Boolean getRtaDebugging() {
        return this.rtaDebugging;
    }

    @Nullable
    public final Integer getSessionTimeout() {
        return this.sessionTimeout;
    }

    @Nullable
    public final Integer getSignalSessionTimeout() {
        return this.signalSessionTimeout;
    }

    @Nullable
    public final Boolean getSignalsDisabled() {
        return this.signalsDisabled;
    }

    @Nullable
    public final h getUserPrivacy() {
        return this.userPrivacy;
    }

    @Nullable
    public final i getViewAbility() {
        return this.viewAbility;
    }

    @Nullable
    public final Boolean getWaitForConnectivityForTPAT() {
        return this.waitForConnectivityForTPAT;
    }

    public int hashCode() {
        b r0 = this.cleverCache;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        d r4 = this.configSettings;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        e r7 = this.endpoints;
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        int r9 = (r6 + r8) * 31;
        g r10 = this.logMetricsSettings;
        if (r10 != null) goto L17;
        int r11 = 0;
    L18:
        int r12 = (r9 + r11) * 31;
        List<com.vungle.ads.internal.model.i> r13 = this.placements;
        if (r13 != null) goto L21;
        int r14 = 0;
    L22:
        int r15 = (r12 + r14) * 31;
        h r16 = this.userPrivacy;
        if (r16 != null) goto L25;
        int r17 = 0;
    L26:
        int r18 = (r15 + r17) * 31;
        i r19 = this.viewAbility;
        if (r19 != null) goto L29;
        int r20 = 0;
    L30:
        int r21 = (r18 + r20) * 31;
        String r22 = this.configExtension;
        if (r22 != null) goto L33;
        int r23 = 0;
    L34:
        int r24 = (r21 + r23) * 31;
        Boolean r25 = this.disableAdId;
        if (r25 != null) goto L37;
        int r26 = 0;
    L38:
        int r27 = (r24 + r26) * 31;
        Boolean r28 = this.isReportIncentivizedEnabled;
        if (r28 != null) goto L41;
        int r29 = 0;
    L42:
        int r30 = (r27 + r29) * 31;
        Integer r31 = this.sessionTimeout;
        if (r31 != null) goto L45;
        int r32 = 0;
    L46:
        int r33 = (r30 + r32) * 31;
        Boolean r34 = this.waitForConnectivityForTPAT;
        if (r34 != null) goto L49;
        int r35 = 0;
    L50:
        int r36 = (r33 + r35) * 31;
        Integer r37 = this.signalSessionTimeout;
        if (r37 != null) goto L53;
        int r38 = 0;
    L54:
        int r39 = (r36 + r38) * 31;
        Boolean r40 = this.isCacheableAssetsRequired;
        if (r40 != null) goto L57;
        int r41 = 0;
    L58:
        int r42 = (r39 + r41) * 31;
        Boolean r43 = this.signalsDisabled;
        if (r43 != null) goto L61;
        int r44 = 0;
    L62:
        int r45 = (r42 + r44) * 31;
        Boolean r46 = this.fpdEnabled;
        if (r46 != null) goto L65;
        int r47 = 0;
    L66:
        int r48 = (r45 + r47) * 31;
        Boolean r49 = this.rtaDebugging;
        if (r49 == null) goto L71;
        r1 = r49.hashCode();
    L71:
        return r48 + r1;
    L65:
        r47 = r46.hashCode();
        goto L66
    L61:
        r44 = r43.hashCode();
        goto L62
    L57:
        r41 = r40.hashCode();
        goto L58
    L53:
        r38 = r37.hashCode();
        goto L54
    L49:
        r35 = r34.hashCode();
        goto L50
    L45:
        r32 = r31.hashCode();
        goto L46
    L41:
        r29 = r28.hashCode();
        goto L42
    L37:
        r26 = r25.hashCode();
        goto L38
    L33:
        r23 = r22.hashCode();
        goto L34
    L29:
        r20 = r19.hashCode();
        goto L30
    L25:
        r17 = r16.hashCode();
        goto L26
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

    @Nullable
    public final Boolean isCacheableAssetsRequired() {
        return this.isCacheableAssetsRequired;
    }

    @Nullable
    public final Boolean isReportIncentivizedEnabled() {
        return this.isReportIncentivizedEnabled;
    }

    @NotNull
    public String toString() {
        return "ConfigPayload(cleverCache=" + this.cleverCache + ", configSettings=" + this.configSettings + ", endpoints=" + this.endpoints + ", logMetricsSettings=" + this.logMetricsSettings + ", placements=" + this.placements + ", userPrivacy=" + this.userPrivacy + ", viewAbility=" + this.viewAbility + ", configExtension=" + this.configExtension + ", disableAdId=" + this.disableAdId + ", isReportIncentivizedEnabled=" + this.isReportIncentivizedEnabled + ", sessionTimeout=" + this.sessionTimeout + ", waitForConnectivityForTPAT=" + this.waitForConnectivityForTPAT + ", signalSessionTimeout=" + this.signalSessionTimeout + ", isCacheableAssetsRequired=" + this.isCacheableAssetsRequired + ", signalsDisabled=" + this.signalsDisabled + ", fpdEnabled=" + this.fpdEnabled + ", rtaDebugging=" + this.rtaDebugging + ')';
    }
}
