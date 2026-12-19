package com.vungle.ads.internal.model;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class g {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private final String carrier;

    @Nullable
    private c ext;
    private final int h;

    @Nullable
    private String ifa;

    @Nullable
    private Integer lmt;

    @NotNull
    private final String make;

    @NotNull
    private final String model;

    @NotNull
    private final String os;

    @NotNull
    private final String osv;

    @Nullable
    private String ua;
    private final int w;

    @Metadata
    @Deprecated
    public static final class a implements g0<g> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.DeviceNode", r0, 11);
            r1.l("make", false);
            r1.l("model", false);
            r1.l("osv", false);
            r1.l("carrier", true);
            r1.l("os", false);
            r1.l("w", false);
            r1.l("h", false);
            r1.l("ua", true);
            r1.l("ifa", true);
            r1.l("lmt", true);
            r1.l("ext", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            z1 r1 = z1.a;
            p0 r2 = p0.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, kotlinx.serialization.builtins.a.t(r1), r1, r2, r2, kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(c.a.INSTANCE)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public g deserialize(@NotNull kotlinx.serialization.encoding.e r24) {
            Intrinsics.checkNotNullParameter(r24, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r24.b(r1);
            int r3 = 10;
            int r4 = 9;
            if (r0.m() == false) goto L5;
            String r2 = r0.k(r1, 0);
            String r12 = r0.k(r1, 1);
            String r11 = r0.k(r1, 2);
            z1 r13 = z1.a;
            Object r8 = r0.l(r1, 3, r13, null);
            String r10 = r0.k(r1, 4);
            int r7 = r0.h(r1, 5);
            int r6 = r0.h(r1, 6);
            Object r5 = r0.l(r1, 7, r13, null);
            Object r9 = r0.l(r1, 8, r13, null);
            Object r14 = r0.l(r1, 9, p0.a, null);
            Object r15 = r0.l(r1, 10, c.a.INSTANCE, null);
            int r16 = r6;
            int r17 = r7;
            String r18 = r10;
            String r19 = r12;
            String r110 = r2;
            String r111 = r11;
            Object r112 = r9;
            int r20 = 2047;
        L26:
            r0.c(r1);
            return new g(r20, r110, r19, r111, (String) r8, r18, r17, r16, (String) r5, (String) r112, (Integer) r14, (c) r15, null);
        L5:
            Object r21 = null;
            Object r113 = null;
            r112 = null;
            Object r114 = null;
            Object r115 = null;
            String r116 = null;
            r19 = null;
            String r117 = null;
            String r118 = null;
            int r22 = 0;
            int r119 = 0;
            int r120 = 0;
            boolean r23 = true;
        L6:
            if (r23 == false) goto L25;
            int r25 = r0.S(r1);
            switch(r25) {
                case -1: goto L24;
                case 0: goto L22;
                case 1: goto L21;
                case 2: goto L20;
                case 3: goto L19;
                case 4: goto L18;
                case 5: goto L17;
                case 6: goto L15;
                case 7: goto L14;
                case 8: goto L13;
                case 9: goto L12;
                case 10: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r25);
        L17:
            r119 = r0.h(r1, 5);
            r120 = r120 | 32;
            goto L6
        L18:
            r118 = r0.k(r1, 4);
            r120 = r120 | 16;
            r3 = 10;
            goto L6
        L19:
            r115 = r0.l(r1, 3, z1.a, r115);
            r120 = r120 | 8;
        L23:
            r3 = 10;
            r4 = 9;
            goto L6
        L20:
            r117 = r0.k(r1, 2);
            r120 = r120 | 4;
            goto L23
        L21:
            r19 = r0.k(r1, 1);
            r120 = r120 | 2;
            goto L23
        L22:
            r116 = r0.k(r1, 0);
            r120 = r120 | 1;
            goto L23
        L24:
            r3 = 10;
            r23 = false;
            goto L6
        L11:
            r113 = r0.l(r1, r3, c.a.INSTANCE, r113);
            r120 = r120 | Segment.SHARE_MINIMUM;
            goto L6
        L12:
            r21 = r0.l(r1, r4, p0.a, r21);
            r120 = r120 | 512;
            goto L6
        L13:
            r112 = r0.l(r1, 8, z1.a, r112);
            r120 = r120 | 256;
            goto L6
        L14:
            r114 = r0.l(r1, 7, z1.a, r114);
            r120 = r120 | TJ.FLAG_FORCESSE3;
            goto L6
        L15:
            r22 = r0.h(r1, 6);
            r120 = r120 | 64;
            goto L6
        L25:
            r14 = r21;
            r15 = r113;
            r5 = r114;
            r8 = r115;
            r20 = r120;
            r110 = r116;
            r111 = r117;
            r16 = r22;
            r17 = r119;
            r18 = r118;
            goto L26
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

    @Metadata
    @Serializable
    public static final class c {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private String amazonAdvertisingId;

        @Nullable
        private String appSetId;
        private float batteryLevel;
        private int batterySaverEnabled;

        @Nullable
        private String batteryState;

        @Nullable
        private String connectionType;

        @Nullable
        private String connectionTypeDetail;

        @Nullable
        private String gaid;
        private boolean isGooglePlayServicesAvailable;
        private boolean isSideloadEnabled;
        private boolean isTv;

        @Nullable
        private String language;

        @Nullable
        private String locale;
        private int sdCardAvailable;
        private int soundEnabled;

        @Nullable
        private String timeZone;
        private float volumeLevel;

        @Metadata
        @Deprecated
        public static final class a implements g0<c> {

            @NotNull
            public static final a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                a r0 = new a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.DeviceNode.VungleExt", r0, 17);
                r1.l("is_google_play_services_available", true);
                r1.l("app_set_id", true);
                r1.l("battery_level", true);
                r1.l("battery_state", true);
                r1.l("battery_saver_enabled", true);
                r1.l("connection_type", true);
                r1.l("connection_type_detail", true);
                r1.l("locale", true);
                r1.l("language", true);
                r1.l("time_zone", true);
                r1.l("volume_level", true);
                r1.l("sound_enabled", true);
                r1.l("is_tv", true);
                r1.l("sd_card_available", true);
                r1.l("is_sideload_enabled", true);
                r1.l("gaid", true);
                r1.l("amazon_advertising_id", true);
                descriptor = r1;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                kotlinx.serialization.internal.i r1 = kotlinx.serialization.internal.i.a;
                z1 r2 = z1.a;
                f0 r3 = f0.a;
                p0 r4 = p0.a;
                return new kotlinx.serialization.c[]{r1, kotlinx.serialization.builtins.a.t(r2), r3, kotlinx.serialization.builtins.a.t(r2), r4, kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), r3, r4, r1, r4, r1, kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public c deserialize(@NotNull kotlinx.serialization.encoding.e r36) {
                Intrinsics.checkNotNullParameter(r36, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r36.b(r1);
                int r7 = 11;
                int r8 = 10;
                int r6 = 0;
                if (r0.m() == false) goto L5;
                boolean r2 = r0.d0(r1, 0);
                z1 r9 = z1.a;
                Object r4 = r0.l(r1, 1, r9, null);
                float r3 = r0.W(r1, 2);
                Object r13 = r0.l(r1, 3, r9, null);
                int r14 = r0.h(r1, 4);
                Object r12 = r0.l(r1, 5, r9, null);
                Object r11 = r0.l(r1, 6, r9, null);
                Object r10 = r0.l(r1, 7, r9, null);
                Object r15 = r0.l(r1, 8, r9, null);
                Object r16 = r0.l(r1, 9, r9, null);
                float r17 = r0.W(r1, 10);
                int r18 = r0.h(r1, 11);
                boolean r5 = r0.d0(r1, 12);
                int r19 = r0.h(r1, 13);
                boolean r20 = r0.d0(r1, 14);
                Object r21 = r0.l(r1, 15, r9, null);
                Object r22 = r0.l(r1, 16, r9, null);
                boolean r24 = r5;
                int r23 = r18;
                float r32 = r17;
                Object r25 = r11;
                Object r26 = r12;
                Object r27 = r13;
                Object r28 = r15;
                Object r29 = r4;
                boolean r210 = r20;
                int r211 = r19;
                boolean r110 = r2;
                float r212 = r3;
                int r111 = 131071;
                int r112 = r14;
                Object r113 = r10;
            L34:
                r0.c(r1);
                return new c(r111, r110, (String) r29, r212, (String) r27, r112, (String) r26, (String) r25, (String) r113, (String) r28, (String) r16, r32, r23, r24, r211, r210, (String) r21, (String) r22, null);
            L5:
                int r30 = 16;
                Object r31 = null;
                Object r33 = null;
                Object r114 = null;
                Object r115 = null;
                Object r116 = null;
                Object r117 = null;
                r113 = null;
                Object r118 = null;
                Object r213 = null;
                boolean r34 = false;
                int r214 = 0;
                boolean r215 = false;
                r212 = 0.0f;
                boolean r35 = false;
                int r37 = 0;
                r32 = 0.0f;
                int r38 = 0;
                boolean r39 = true;
            L6:
                if (r39 == false) goto L33;
                int r40 = r0.S(r1);
                switch(r40) {
                    case -1: goto L32;
                    case 0: goto L29;
                    case 1: goto L28;
                    case 2: goto L26;
                    case 3: goto L25;
                    case 4: goto L24;
                    case 5: goto L23;
                    case 6: goto L22;
                    case 7: goto L21;
                    case 8: goto L20;
                    case 9: goto L19;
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
                throw new UnknownFieldException(r40);
            L32:
                r30 = 16;
                r7 = 11;
                r39 = false;
                goto L6
            L11:
                r118 = r0.l(r1, r30, z1.a, r118);
                r6 = r6 | 65536;
                goto L6
            L12:
                r114 = r0.l(r1, 15, z1.a, r114);
                r6 = r6 | 32768;
            L18:
                r30 = 16;
                goto L6
            L13:
                r215 = r0.d0(r1, 14);
                r6 = r6 | 16384;
                goto L18
            L14:
                r214 = r0.h(r1, 13);
                r6 = r6 | Segment.SIZE;
                goto L18
            L15:
                r35 = r0.d0(r1, 12);
                r6 = r6 | 4096;
                goto L18
            L16:
                r37 = r0.h(r1, r7);
                r6 = r6 | 2048;
                goto L18
            L17:
                r32 = r0.W(r1, r8);
                r6 = r6 | Segment.SHARE_MINIMUM;
                goto L18
            L19:
                r115 = r0.l(r1, 9, z1.a, r115);
                r6 = r6 | 512;
            L27:
                r30 = 16;
                r7 = 11;
                goto L6
            L20:
                r116 = r0.l(r1, 8, z1.a, r116);
                r6 = r6 | 256;
                goto L27
            L21:
                r113 = r0.l(r1, 7, z1.a, r113);
                r6 = r6 | TJ.FLAG_FORCESSE3;
                goto L27
            L22:
                r117 = r0.l(r1, 6, z1.a, r117);
                r6 = r6 | 64;
                goto L27
            L23:
                r31 = r0.l(r1, 5, z1.a, r31);
                r6 = r6 | 32;
                goto L27
            L24:
                r38 = r0.h(r1, 4);
                r6 = r6 | 16;
                goto L27
            L25:
                r33 = r0.l(r1, 3, z1.a, r33);
                r6 = r6 | 8;
                goto L27
            L26:
                r212 = r0.W(r1, 2);
                r6 = r6 | 4;
                goto L27
            L28:
                r6 = r6 | 2;
                r213 = r0.l(r1, 1, z1.a, r213);
            L30:
                r30 = 16;
                r7 = 11;
                r8 = 10;
                goto L6
            L29:
                r34 = r0.d0(r1, 0);
                r6 = r6 | 1;
                goto L30
            L33:
                Object r41 = r213;
                r16 = r115;
                r28 = r116;
                r22 = r118;
                r211 = r214;
                r210 = r215;
                r24 = r35;
                r23 = r37;
                r112 = r38;
                r110 = r34;
                r111 = r6;
                r29 = r41;
                r26 = r31;
                r27 = r33;
                r21 = r114;
                r25 = r117;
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

        public c() {
            this(false, null, 0.0f, null, 0, null, null, null, null, null, 0.0f, 0, false, 0, false, null, null, 131071, null);
        }

        @Deprecated
        public /* synthetic */ c(int r7, @SerialName boolean r8, @SerialName String r9, @SerialName float r10, @SerialName String r11, @SerialName int r12, @SerialName String r13, @SerialName String r14, @SerialName String r15, @SerialName String r16, @SerialName String r17, @SerialName float r18, @SerialName int r19, @SerialName boolean r20, @SerialName int r21, @SerialName boolean r22, @SerialName String r23, @SerialName String r24, u1 r25) {
            if ((r7 & 0) == 0) goto L6;
            k1.a(r7, 0, a.INSTANCE.getDescriptor());
        L6:
            if ((r7 & 1) != 0) goto L8;
            this.isGooglePlayServicesAvailable = false;
        L10:
            if ((r7 & 2) != 0) goto L12;
            this.appSetId = null;
        L14:
            if ((r7 & 4) != 0) goto L16;
            this.batteryLevel = 0.0f;
        L18:
            if ((r7 & 8) != 0) goto L20;
            this.batteryState = null;
        L22:
            if ((r7 & 16) != 0) goto L24;
            this.batterySaverEnabled = 0;
        L26:
            if ((r7 & 32) != 0) goto L28;
            this.connectionType = null;
        L30:
            if ((r7 & 64) != 0) goto L32;
            this.connectionTypeDetail = null;
        L34:
            if ((r7 & TJ.FLAG_FORCESSE3) != 0) goto L36;
            this.locale = null;
        L38:
            if ((r7 & 256) != 0) goto L40;
            this.language = null;
        L42:
            if ((r7 & 512) != 0) goto L44;
            this.timeZone = null;
        L46:
            if ((r7 & Segment.SHARE_MINIMUM) != 0) goto L48;
            this.volumeLevel = 0.0f;
        L50:
            if ((r7 & 2048) != 0) goto L52;
            this.soundEnabled = 1;
        L54:
            if ((r7 & 4096) != 0) goto L56;
            this.isTv = false;
        L58:
            if ((r7 & Segment.SIZE) != 0) goto L60;
            this.sdCardAvailable = 1;
        L62:
            if ((r7 & 16384) != 0) goto L64;
            this.isSideloadEnabled = false;
        L66:
            if ((32768 & r7) != 0) goto L68;
            this.gaid = null;
        L70:
            if ((r7 & 65536) != 0) goto L72;
            this.amazonAdvertisingId = null;
            return;
        L72:
            this.amazonAdvertisingId = r24;
            return;
        L68:
            this.gaid = r23;
            goto L70
        L64:
            this.isSideloadEnabled = r22;
            goto L66
        L60:
            this.sdCardAvailable = r21;
            goto L62
        L56:
            this.isTv = r20;
            goto L58
        L52:
            this.soundEnabled = r19;
            goto L54
        L48:
            this.volumeLevel = r18;
            goto L50
        L44:
            this.timeZone = r17;
            goto L46
        L40:
            this.language = r16;
            goto L42
        L36:
            this.locale = r15;
            goto L38
        L32:
            this.connectionTypeDetail = r14;
            goto L34
        L28:
            this.connectionType = r13;
            goto L30
        L24:
            this.batterySaverEnabled = r12;
            goto L26
        L20:
            this.batteryState = r11;
            goto L22
        L16:
            this.batteryLevel = r10;
            goto L18
        L12:
            this.appSetId = r9;
            goto L14
        L8:
            this.isGooglePlayServicesAvailable = r8;
            goto L10
        }

        public c(boolean r3, @Nullable String r4, float r5, @Nullable String r6, int r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @Nullable String r12, float r13, int r14, boolean r15, int r16, boolean r17, @Nullable String r18, @Nullable String r19) {
            this.isGooglePlayServicesAvailable = r3;
            this.appSetId = r4;
            this.batteryLevel = r5;
            this.batteryState = r6;
            this.batterySaverEnabled = r7;
            this.connectionType = r8;
            this.connectionTypeDetail = r9;
            this.locale = r10;
            this.language = r11;
            this.timeZone = r12;
            this.volumeLevel = r13;
            this.soundEnabled = r14;
            this.isTv = r15;
            this.sdCardAvailable = r16;
            this.isSideloadEnabled = r17;
            this.gaid = r18;
            this.amazonAdvertisingId = r19;
        }

        public /* synthetic */ c(boolean r19, String r20, float r21, String r22, int r23, String r24, String r25, String r26, String r27, String r28, float r29, int r30, boolean r31, int r32, boolean r33, String r34, String r35, int r36, DefaultConstructorMarker r37) {
            if ((r36 & 1) == 0) goto L5;
            boolean r1 = false;
        L7:
            if ((r36 & 2) == 0) goto L9;
            String r3 = null;
        L10:
            float r6 = 0.0f;
            if ((r36 & 4) == 0) goto L13;
            float r5 = 0.0f;
        L15:
            if ((r36 & 8) == 0) goto L17;
            String r7 = null;
        L19:
            if ((r36 & 16) == 0) goto L21;
            int r8 = 0;
        L23:
            if ((r36 & 32) == 0) goto L25;
            String r9 = null;
        L27:
            if ((r36 & 64) == 0) goto L29;
            String r10 = null;
        L31:
            if ((r36 & TJ.FLAG_FORCESSE3) == 0) goto L33;
            String r11 = null;
        L35:
            if ((r36 & 256) == 0) goto L37;
            String r12 = null;
        L39:
            if ((r36 & 512) == 0) goto L41;
            String r13 = null;
        L43:
            if ((r36 & Segment.SHARE_MINIMUM) != 0) goto L46;
            r6 = r29;
        L46:
            int r15 = 1;
            if ((r36 & 2048) == 0) goto L49;
            int r14 = 1;
        L51:
            if ((r36 & 4096) == 0) goto L53;
            boolean r2 = false;
        L55:
            if ((r36 & Segment.SIZE) != 0) goto L59;
            r15 = r32;
        L59:
            if ((r36 & 16384) == 0) goto L61;
            boolean r4 = false;
        L63:
            if ((r36 & 32768) == 0) goto L65;
            String r16 = null;
        L67:
            if ((r36 & 65536) == 0) goto L69;
            String r0 = null;
        L70:
            this(r1, r3, r5, r7, r8, r9, r10, r11, r12, r13, r6, r14, r2, r15, r4, r16, r0);
            return;
        L69:
            r0 = r35;
            goto L70
        L65:
            r16 = r34;
            goto L67
        L61:
            r4 = r33;
            goto L63
        L53:
            r2 = r31;
            goto L55
        L49:
            r14 = r30;
            goto L51
        L41:
            r13 = r28;
            goto L43
        L37:
            r12 = r27;
            goto L39
        L33:
            r11 = r26;
            goto L35
        L29:
            r10 = r25;
            goto L31
        L25:
            r9 = r24;
            goto L27
        L21:
            r8 = r23;
            goto L23
        L17:
            r7 = r22;
            goto L19
        L13:
            r5 = r21;
            goto L15
        L9:
            r3 = r20;
            goto L10
        L5:
            r1 = r19;
            goto L7
        }

        public static /* synthetic */ c copy$default(c r17, boolean r18, String r19, float r20, String r21, int r22, String r23, String r24, String r25, String r26, String r27, float r28, int r29, boolean r30, int r31, boolean r32, String r33, String r34, int r35, Object r36) {
            if ((r35 & 1) == 0) goto L5;
            boolean r2 = r17.isGooglePlayServicesAvailable;
        L7:
            if ((r35 & 2) == 0) goto L9;
            String r3 = r17.appSetId;
        L11:
            if ((r35 & 4) == 0) goto L13;
            float r4 = r17.batteryLevel;
        L15:
            if ((r35 & 8) == 0) goto L17;
            String r5 = r17.batteryState;
        L19:
            if ((r35 & 16) == 0) goto L21;
            int r6 = r17.batterySaverEnabled;
        L23:
            if ((r35 & 32) == 0) goto L25;
            String r7 = r17.connectionType;
        L27:
            if ((r35 & 64) == 0) goto L29;
            String r8 = r17.connectionTypeDetail;
        L31:
            if ((r35 & TJ.FLAG_FORCESSE3) == 0) goto L33;
            String r9 = r17.locale;
        L35:
            if ((r35 & 256) == 0) goto L37;
            String r10 = r17.language;
        L39:
            if ((r35 & 512) == 0) goto L41;
            String r11 = r17.timeZone;
        L43:
            if ((r35 & Segment.SHARE_MINIMUM) == 0) goto L45;
            float r12 = r17.volumeLevel;
        L47:
            if ((r35 & 2048) == 0) goto L49;
            int r13 = r17.soundEnabled;
        L51:
            if ((r35 & 4096) == 0) goto L53;
            boolean r14 = r17.isTv;
        L55:
            if ((r35 & Segment.SIZE) == 0) goto L57;
            int r15 = r17.sdCardAvailable;
        L58:
            int r37 = r15;
            if ((r35 & 16384) == 0) goto L61;
            boolean r16 = r17.isSideloadEnabled;
        L62:
            boolean r38 = r16;
            if ((r35 & 32768) == 0) goto L65;
            String r110 = r17.gaid;
        L67:
            if ((r35 & 65536) == 0) goto L69;
            String r1 = r17.amazonAdvertisingId;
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
        public static /* synthetic */ void getAmazonAdvertisingId$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getAppSetId$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getBatteryLevel$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getBatterySaverEnabled$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getBatteryState$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getConnectionType$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getConnectionTypeDetail$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getGaid$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getLanguage$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getLocale$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getSdCardAvailable$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getSoundEnabled$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getTimeZone$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getVolumeLevel$annotations() {
        }

        @SerialName
        public static /* synthetic */ void isGooglePlayServicesAvailable$annotations() {
        }

        @SerialName
        public static /* synthetic */ void isSideloadEnabled$annotations() {
        }

        @SerialName
        public static /* synthetic */ void isTv$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull c r6, @NotNull kotlinx.serialization.encoding.d r7, @NotNull kotlinx.serialization.descriptors.f r8) {
            Intrinsics.checkNotNullParameter(r6, "self");
            Intrinsics.checkNotNullParameter(r7, "output");
            Intrinsics.checkNotNullParameter(r8, "serialDesc");
            boolean r0 = false;
            if (r7.E(r8, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r7.B(r8, 0, r6.isGooglePlayServicesAvailable);
        L12:
            if (r7.E(r8, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r7.N(r8, 1, z1.a, r6.appSetId);
        L21:
            if (r7.E(r8, 2) == false) goto L24;
        L22:
            boolean r3 = true;
        L27:
            if (r3 == false) goto L30;
            r7.Z(r8, 2, r6.batteryLevel);
        L30:
            if (r7.E(r8, 3) == false) goto L33;
        L31:
            boolean r4 = true;
        L36:
            if (r4 == false) goto L39;
            r7.N(r8, 3, z1.a, r6.batteryState);
        L39:
            if (r7.E(r8, 4) == false) goto L42;
        L40:
            boolean r5 = true;
        L45:
            if (r5 == false) goto L48;
            r7.y(r8, 4, r6.batterySaverEnabled);
        L48:
            if (r7.E(r8, 5) == false) goto L51;
        L49:
            boolean r9 = true;
        L54:
            if (r9 == false) goto L57;
            r7.N(r8, 5, z1.a, r6.connectionType);
        L57:
            if (r7.E(r8, 6) == false) goto L60;
        L58:
            boolean r10 = true;
        L63:
            if (r10 == false) goto L66;
            r7.N(r8, 6, z1.a, r6.connectionTypeDetail);
        L66:
            if (r7.E(r8, 7) == false) goto L69;
        L67:
            boolean r11 = true;
        L72:
            if (r11 == false) goto L75;
            r7.N(r8, 7, z1.a, r6.locale);
        L75:
            if (r7.E(r8, 8) == false) goto L78;
        L76:
            boolean r12 = true;
        L81:
            if (r12 == false) goto L84;
            r7.N(r8, 8, z1.a, r6.language);
        L84:
            if (r7.E(r8, 9) == false) goto L87;
        L85:
            boolean r13 = true;
        L90:
            if (r13 == false) goto L93;
            r7.N(r8, 9, z1.a, r6.timeZone);
        L93:
            if (r7.E(r8, 10) == false) goto L96;
        L94:
            boolean r14 = true;
        L99:
            if (r14 == false) goto L102;
            r7.Z(r8, 10, r6.volumeLevel);
        L102:
            if (r7.E(r8, 11) == false) goto L105;
        L103:
            boolean r15 = true;
        L108:
            if (r15 == false) goto L111;
            r7.y(r8, 11, r6.soundEnabled);
        L111:
            if (r7.E(r8, 12) == false) goto L114;
        L112:
            boolean r16 = true;
        L117:
            if (r16 == false) goto L120;
            r7.B(r8, 12, r6.isTv);
        L120:
            if (r7.E(r8, 13) == false) goto L123;
        L121:
            boolean r17 = true;
        L126:
            if (r17 == false) goto L129;
            r7.y(r8, 13, r6.sdCardAvailable);
        L129:
            if (r7.E(r8, 14) == false) goto L132;
        L130:
            boolean r18 = true;
        L135:
            if (r18 == false) goto L138;
            r7.B(r8, 14, r6.isSideloadEnabled);
        L138:
            if (r7.E(r8, 15) == false) goto L141;
        L139:
            boolean r19 = true;
        L144:
            if (r19 == false) goto L147;
            r7.N(r8, 15, z1.a, r6.gaid);
        L147:
            if (r7.E(r8, 16) == false) goto L150;
        L148:
            r0 = true;
        L152:
            if (r0 == false) goto L155;
            r7.N(r8, 16, z1.a, r6.amazonAdvertisingId);
            return;
        L155:
            return;
        L150:
            if (r6.amazonAdvertisingId == null) goto L152;
        L141:
            if (r6.gaid != null) goto L139;
            r19 = false;
            goto L144
        L132:
            if (r6.isSideloadEnabled == true) goto L130;
            r18 = false;
            goto L135
        L123:
            if (r6.sdCardAvailable != 1) goto L121;
            r17 = false;
            goto L126
        L114:
            if (r6.isTv == true) goto L112;
            r16 = false;
            goto L117
        L105:
            if (r6.soundEnabled != 1) goto L103;
            r15 = false;
            goto L108
        L96:
            if (Intrinsics.c(Float.valueOf(r6.volumeLevel), Float.valueOf(0.0f)) == false) goto L94;
            r14 = false;
            goto L99
        L87:
            if (r6.timeZone != null) goto L85;
            r13 = false;
            goto L90
        L78:
            if (r6.language != null) goto L76;
            r12 = false;
            goto L81
        L69:
            if (r6.locale != null) goto L67;
            r11 = false;
            goto L72
        L60:
            if (r6.connectionTypeDetail != null) goto L58;
            r10 = false;
            goto L63
        L51:
            if (r6.connectionType != null) goto L49;
            r9 = false;
            goto L54
        L42:
            if (r6.batterySaverEnabled != 0) goto L40;
            r5 = false;
            goto L45
        L33:
            if (r6.batteryState != null) goto L31;
            r4 = false;
            goto L36
        L24:
            if (Intrinsics.c(Float.valueOf(r6.batteryLevel), Float.valueOf(0.0f)) == false) goto L22;
            r3 = false;
            goto L27
        L15:
            if (r6.appSetId != null) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r6.isGooglePlayServicesAvailable == true) goto L4;
            r1 = false;
            goto L9
        }

        public final boolean component1() {
            return this.isGooglePlayServicesAvailable;
        }

        @Nullable
        public final String component10() {
            return this.timeZone;
        }

        public final float component11() {
            return this.volumeLevel;
        }

        public final int component12() {
            return this.soundEnabled;
        }

        public final boolean component13() {
            return this.isTv;
        }

        public final int component14() {
            return this.sdCardAvailable;
        }

        public final boolean component15() {
            return this.isSideloadEnabled;
        }

        @Nullable
        public final String component16() {
            return this.gaid;
        }

        @Nullable
        public final String component17() {
            return this.amazonAdvertisingId;
        }

        @Nullable
        public final String component2() {
            return this.appSetId;
        }

        public final float component3() {
            return this.batteryLevel;
        }

        @Nullable
        public final String component4() {
            return this.batteryState;
        }

        public final int component5() {
            return this.batterySaverEnabled;
        }

        @Nullable
        public final String component6() {
            return this.connectionType;
        }

        @Nullable
        public final String component7() {
            return this.connectionTypeDetail;
        }

        @Nullable
        public final String component8() {
            return this.locale;
        }

        @Nullable
        public final String component9() {
            return this.language;
        }

        @NotNull
        public final c copy(boolean r20, @Nullable String r21, float r22, @Nullable String r23, int r24, @Nullable String r25, @Nullable String r26, @Nullable String r27, @Nullable String r28, @Nullable String r29, float r30, int r31, boolean r32, int r33, boolean r34, @Nullable String r35, @Nullable String r36) {
            return new c(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof c) == true) goto L8;
            return false;
        L8:
            c r6 = (c) r5;
            if (this.isGooglePlayServicesAvailable == r6.isGooglePlayServicesAvailable) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.appSetId, r6.appSetId) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(Float.valueOf(this.batteryLevel), Float.valueOf(r6.batteryLevel)) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.batteryState, r6.batteryState) == true) goto L21;
            return false;
        L21:
            if (this.batterySaverEnabled == r6.batterySaverEnabled) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.connectionType, r6.connectionType) == true) goto L27;
            return false;
        L27:
            if (Intrinsics.c(this.connectionTypeDetail, r6.connectionTypeDetail) == true) goto L30;
            return false;
        L30:
            if (Intrinsics.c(this.locale, r6.locale) == true) goto L33;
            return false;
        L33:
            if (Intrinsics.c(this.language, r6.language) == true) goto L36;
            return false;
        L36:
            if (Intrinsics.c(this.timeZone, r6.timeZone) == true) goto L39;
            return false;
        L39:
            if (Intrinsics.c(Float.valueOf(this.volumeLevel), Float.valueOf(r6.volumeLevel)) == true) goto L42;
            return false;
        L42:
            if (this.soundEnabled == r6.soundEnabled) goto L45;
            return false;
        L45:
            if (this.isTv == r6.isTv) goto L48;
            return false;
        L48:
            if (this.sdCardAvailable == r6.sdCardAvailable) goto L51;
            return false;
        L51:
            if (this.isSideloadEnabled == r6.isSideloadEnabled) goto L54;
            return false;
        L54:
            if (Intrinsics.c(this.gaid, r6.gaid) == true) goto L57;
            return false;
        L57:
            if (Intrinsics.c(this.amazonAdvertisingId, r6.amazonAdvertisingId) == true) goto L59;
            return false;
        L59:
            return true;
        }

        @Nullable
        public final String getAmazonAdvertisingId() {
            return this.amazonAdvertisingId;
        }

        @Nullable
        public final String getAppSetId() {
            return this.appSetId;
        }

        public final float getBatteryLevel() {
            return this.batteryLevel;
        }

        public final int getBatterySaverEnabled() {
            return this.batterySaverEnabled;
        }

        @Nullable
        public final String getBatteryState() {
            return this.batteryState;
        }

        @Nullable
        public final String getConnectionType() {
            return this.connectionType;
        }

        @Nullable
        public final String getConnectionTypeDetail() {
            return this.connectionTypeDetail;
        }

        @Nullable
        public final String getGaid() {
            return this.gaid;
        }

        @Nullable
        public final String getLanguage() {
            return this.language;
        }

        @Nullable
        public final String getLocale() {
            return this.locale;
        }

        public final int getSdCardAvailable() {
            return this.sdCardAvailable;
        }

        public final int getSoundEnabled() {
            return this.soundEnabled;
        }

        @Nullable
        public final String getTimeZone() {
            return this.timeZone;
        }

        public final float getVolumeLevel() {
            return this.volumeLevel;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v25, types: [int] */
        /* JADX WARN: Type inference failed for: r0v34 */
        /* JADX WARN: Type inference failed for: r0v35 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r2v28, types: [int] */
        /* JADX WARN: Type inference failed for: r2v31 */
        /* JADX WARN: Type inference failed for: r2v39 */
        public int hashCode() {
            boolean r0 = this.isGooglePlayServicesAvailable;
            ?? r1 = 1;
            ?? r2 = r0;
            if (r0 == false) goto L5;
            r2 = 1;
        L5:
            int r3 = r2 * 31;
            String r4 = this.appSetId;
            int r5 = 0;
            if (r4 != null) goto L8;
            int r6 = 0;
        L9:
            int r7 = (((r3 + r6) * 31) + Float.floatToIntBits(this.batteryLevel)) * 31;
            String r8 = this.batteryState;
            if (r8 != null) goto L12;
            int r9 = 0;
        L13:
            int r10 = (((r7 + r9) * 31) + this.batterySaverEnabled) * 31;
            String r11 = this.connectionType;
            if (r11 != null) goto L16;
            int r12 = 0;
        L17:
            int r13 = (r10 + r12) * 31;
            String r14 = this.connectionTypeDetail;
            if (r14 != null) goto L20;
            int r15 = 0;
        L21:
            int r16 = (r13 + r15) * 31;
            String r17 = this.locale;
            if (r17 != null) goto L24;
            int r18 = 0;
        L25:
            int r19 = (r16 + r18) * 31;
            String r20 = this.language;
            if (r20 != null) goto L28;
            int r21 = 0;
        L29:
            int r22 = (r19 + r21) * 31;
            String r23 = this.timeZone;
            if (r23 != null) goto L32;
            int r24 = 0;
        L33:
            int r25 = (((((r22 + r24) * 31) + Float.floatToIntBits(this.volumeLevel)) * 31) + this.soundEnabled) * 31;
            boolean r26 = this.isTv;
            ?? r27 = r26;
            if (r26 == false) goto L36;
            r27 = 1;
        L36:
            int r28 = (((r25 + r27) * 31) + this.sdCardAvailable) * 31;
            boolean r29 = this.isSideloadEnabled;
            if (r29 == true) goto L40;
            r1 = r29;
        L40:
            int r30 = (r28 + r1) * 31;
            String r31 = this.gaid;
            if (r31 != null) goto L43;
            int r32 = 0;
        L44:
            int r33 = (r30 + r32) * 31;
            String r34 = this.amazonAdvertisingId;
            if (r34 == null) goto L49;
            r5 = r34.hashCode();
        L49:
            return r33 + r5;
        L43:
            r32 = r31.hashCode();
            goto L44
        L32:
            r24 = r23.hashCode();
            goto L33
        L28:
            r21 = r20.hashCode();
            goto L29
        L24:
            r18 = r17.hashCode();
            goto L25
        L20:
            r15 = r14.hashCode();
            goto L21
        L16:
            r12 = r11.hashCode();
            goto L17
        L12:
            r9 = r8.hashCode();
            goto L13
        L8:
            r6 = r4.hashCode();
            goto L9
        }

        public final boolean isGooglePlayServicesAvailable() {
            return this.isGooglePlayServicesAvailable;
        }

        public final boolean isSideloadEnabled() {
            return this.isSideloadEnabled;
        }

        public final boolean isTv() {
            return this.isTv;
        }

        public final void setAmazonAdvertisingId(@Nullable String r1) {
            this.amazonAdvertisingId = r1;
        }

        public final void setAppSetId(@Nullable String r1) {
            this.appSetId = r1;
        }

        public final void setBatteryLevel(float r1) {
            this.batteryLevel = r1;
        }

        public final void setBatterySaverEnabled(int r1) {
            this.batterySaverEnabled = r1;
        }

        public final void setBatteryState(@Nullable String r1) {
            this.batteryState = r1;
        }

        public final void setConnectionType(@Nullable String r1) {
            this.connectionType = r1;
        }

        public final void setConnectionTypeDetail(@Nullable String r1) {
            this.connectionTypeDetail = r1;
        }

        public final void setGaid(@Nullable String r1) {
            this.gaid = r1;
        }

        public final void setGooglePlayServicesAvailable(boolean r1) {
            this.isGooglePlayServicesAvailable = r1;
        }

        public final void setLanguage(@Nullable String r1) {
            this.language = r1;
        }

        public final void setLocale(@Nullable String r1) {
            this.locale = r1;
        }

        public final void setSdCardAvailable(int r1) {
            this.sdCardAvailable = r1;
        }

        public final void setSideloadEnabled(boolean r1) {
            this.isSideloadEnabled = r1;
        }

        public final void setSoundEnabled(int r1) {
            this.soundEnabled = r1;
        }

        public final void setTimeZone(@Nullable String r1) {
            this.timeZone = r1;
        }

        public final void setTv(boolean r1) {
            this.isTv = r1;
        }

        public final void setVolumeLevel(float r1) {
            this.volumeLevel = r1;
        }

        @NotNull
        public String toString() {
            return "VungleExt(isGooglePlayServicesAvailable=" + this.isGooglePlayServicesAvailable + ", appSetId=" + this.appSetId + ", batteryLevel=" + this.batteryLevel + ", batteryState=" + this.batteryState + ", batterySaverEnabled=" + this.batterySaverEnabled + ", connectionType=" + this.connectionType + ", connectionTypeDetail=" + this.connectionTypeDetail + ", locale=" + this.locale + ", language=" + this.language + ", timeZone=" + this.timeZone + ", volumeLevel=" + this.volumeLevel + ", soundEnabled=" + this.soundEnabled + ", isTv=" + this.isTv + ", sdCardAvailable=" + this.sdCardAvailable + ", isSideloadEnabled=" + this.isSideloadEnabled + ", gaid=" + this.gaid + ", amazonAdvertisingId=" + this.amazonAdvertisingId + ')';
        }
    }

    static {
        Companion = new b(null);
    }

    @Deprecated
    public /* synthetic */ g(int r2, String r3, String r4, String r5, String r6, String r7, int r8, int r9, String r10, String r11, Integer r12, c r13, u1 r14) {
        if (119 == (r2 & 119)) goto L5;
        k1.a(r2, 119, a.INSTANCE.getDescriptor());
    L5:
        this.make = r3;
        this.model = r4;
        this.osv = r5;
        if ((r2 & 8) != 0) goto L8;
        this.carrier = null;
    L9:
        this.os = r7;
        this.w = r8;
        this.h = r9;
        if ((r2 & TJ.FLAG_FORCESSE3) != 0) goto L12;
        this.ua = null;
    L14:
        if ((r2 & 256) != 0) goto L16;
        this.ifa = null;
    L18:
        if ((r2 & 512) != 0) goto L20;
        this.lmt = null;
    L22:
        if ((r2 & Segment.SHARE_MINIMUM) != 0) goto L24;
        this.ext = null;
        return;
    L24:
        this.ext = r13;
        return;
    L20:
        this.lmt = r12;
        goto L22
    L16:
        this.ifa = r11;
        goto L18
    L12:
        this.ua = r10;
        goto L14
    L8:
        this.carrier = r6;
        goto L9
    }

    public g(@NotNull String r2, @NotNull String r3, @NotNull String r4, @Nullable String r5, @NotNull String r6, int r7, int r8, @Nullable String r9, @Nullable String r10, @Nullable Integer r11, @Nullable c r12) {
        Intrinsics.checkNotNullParameter(r2, "make");
        Intrinsics.checkNotNullParameter(r3, "model");
        Intrinsics.checkNotNullParameter(r4, "osv");
        Intrinsics.checkNotNullParameter(r6, "os");
        this.make = r2;
        this.model = r3;
        this.osv = r4;
        this.carrier = r5;
        this.os = r6;
        this.w = r7;
        this.h = r8;
        this.ua = r9;
        this.ifa = r10;
        this.lmt = r11;
        this.ext = r12;
    }

    public /* synthetic */ g(String r16, String r17, String r18, String r19, String r20, int r21, int r22, String r23, String r24, Integer r25, c r26, int r27, DefaultConstructorMarker r28) {
        if ((r27 & 8) == 0) goto L5;
        String r7 = null;
    L7:
        if ((r27 & TJ.FLAG_FORCESSE3) == 0) goto L9;
        String r11 = null;
    L11:
        if ((r27 & 256) == 0) goto L13;
        String r12 = null;
    L15:
        if ((r27 & 512) == 0) goto L17;
        Integer r13 = null;
    L19:
        if ((r27 & Segment.SHARE_MINIMUM) == 0) goto L21;
        c r14 = null;
    L22:
        this(r16, r17, r18, r7, r20, r21, r22, r11, r12, r13, r14);
        return;
    L21:
        r14 = r26;
        goto L22
    L17:
        r13 = r25;
        goto L19
    L13:
        r12 = r24;
        goto L15
    L9:
        r11 = r23;
        goto L11
    L5:
        r7 = r19;
        goto L7
    }

    public static /* synthetic */ g copy$default(g r12, String r13, String r14, String r15, String r16, String r17, int r18, int r19, String r20, String r21, Integer r22, c r23, int r24, Object r25) {
        if ((r24 & 1) == 0) goto L5;
        String r2 = r12.make;
    L7:
        if ((r24 & 2) == 0) goto L9;
        String r3 = r12.model;
    L11:
        if ((r24 & 4) == 0) goto L13;
        String r4 = r12.osv;
    L15:
        if ((r24 & 8) == 0) goto L17;
        String r5 = r12.carrier;
    L19:
        if ((r24 & 16) == 0) goto L21;
        String r6 = r12.os;
    L23:
        if ((r24 & 32) == 0) goto L25;
        int r7 = r12.w;
    L27:
        if ((r24 & 64) == 0) goto L29;
        int r8 = r12.h;
    L31:
        if ((r24 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r9 = r12.ua;
    L35:
        if ((r24 & 256) == 0) goto L37;
        String r10 = r12.ifa;
    L39:
        if ((r24 & 512) == 0) goto L41;
        Integer r11 = r12.lmt;
    L43:
        if ((r24 & Segment.SHARE_MINIMUM) == 0) goto L45;
        c r1 = r12.ext;
    L47:
        return r12.copy(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r1);
    L45:
        r1 = r23;
        goto L47
    L41:
        r11 = r22;
        goto L43
    L37:
        r10 = r21;
        goto L39
    L33:
        r9 = r20;
        goto L35
    L29:
        r8 = r19;
        goto L31
    L25:
        r7 = r18;
        goto L27
    L21:
        r6 = r17;
        goto L23
    L17:
        r5 = r16;
        goto L19
    L13:
        r4 = r15;
        goto L15
    L9:
        r3 = r14;
        goto L11
    L5:
        r2 = r13;
        goto L7
    }

    @JvmStatic
    public static final void write$Self(@NotNull g r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        boolean r1 = false;
        r6.C(r7, 0, r5.make);
        r6.C(r7, 1, r5.model);
        r6.C(r7, 2, r5.osv);
        if (r6.E(r7, 3) == false) goto L6;
    L4:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        r6.N(r7, 3, z1.a, r5.carrier);
    L11:
        r6.C(r7, 4, r5.os);
        r6.y(r7, 5, r5.w);
        r6.y(r7, 6, r5.h);
        if (r6.E(r7, 7) == false) goto L15;
    L13:
        boolean r4 = true;
    L18:
        if (r4 == false) goto L21;
        r6.N(r7, 7, z1.a, r5.ua);
    L21:
        if (r6.E(r7, 8) == false) goto L24;
    L22:
        boolean r8 = true;
    L27:
        if (r8 == false) goto L30;
        r6.N(r7, 8, z1.a, r5.ifa);
    L30:
        if (r6.E(r7, 9) == false) goto L33;
    L31:
        boolean r9 = true;
    L36:
        if (r9 == false) goto L39;
        r6.N(r7, 9, p0.a, r5.lmt);
    L39:
        if (r6.E(r7, 10) == false) goto L42;
    L40:
        r1 = true;
    L44:
        if (r1 == false) goto L47;
        r6.N(r7, 10, c.a.INSTANCE, r5.ext);
        return;
    L47:
        return;
    L42:
        if (r5.ext == null) goto L44;
    L33:
        if (r5.lmt != null) goto L31;
        r9 = false;
        goto L36
    L24:
        if (r5.ifa != null) goto L22;
        r8 = false;
        goto L27
    L15:
        if (r5.ua != null) goto L13;
        r4 = false;
        goto L18
    L6:
        if (r5.carrier != null) goto L4;
        r3 = false;
        goto L9
    }

    @NotNull
    public final String component1() {
        return this.make;
    }

    @Nullable
    public final Integer component10() {
        return this.lmt;
    }

    @Nullable
    public final c component11() {
        return this.ext;
    }

    @NotNull
    public final String component2() {
        return this.model;
    }

    @NotNull
    public final String component3() {
        return this.osv;
    }

    @Nullable
    public final String component4() {
        return this.carrier;
    }

    @NotNull
    public final String component5() {
        return this.os;
    }

    public final int component6() {
        return this.w;
    }

    public final int component7() {
        return this.h;
    }

    @Nullable
    public final String component8() {
        return this.ua;
    }

    @Nullable
    public final String component9() {
        return this.ifa;
    }

    @NotNull
    public final g copy(@NotNull String r14, @NotNull String r15, @NotNull String r16, @Nullable String r17, @NotNull String r18, int r19, int r20, @Nullable String r21, @Nullable String r22, @Nullable Integer r23, @Nullable c r24) {
        Intrinsics.checkNotNullParameter(r14, "make");
        Intrinsics.checkNotNullParameter(r15, "model");
        Intrinsics.checkNotNullParameter(r16, "osv");
        Intrinsics.checkNotNullParameter(r18, "os");
        return new g(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof g) == true) goto L8;
        return false;
    L8:
        g r6 = (g) r5;
        if (Intrinsics.c(this.make, r6.make) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.model, r6.model) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.osv, r6.osv) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.carrier, r6.carrier) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.os, r6.os) == true) goto L24;
        return false;
    L24:
        if (this.w == r6.w) goto L27;
        return false;
    L27:
        if (this.h == r6.h) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.ua, r6.ua) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.ifa, r6.ifa) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.lmt, r6.lmt) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.ext, r6.ext) == true) goto L41;
        return false;
    L41:
        return true;
    }

    @Nullable
    public final String getCarrier() {
        return this.carrier;
    }

    @Nullable
    public final c getExt() {
        return this.ext;
    }

    public final int getH() {
        return this.h;
    }

    @Nullable
    public final String getIfa() {
        return this.ifa;
    }

    @Nullable
    public final Integer getLmt() {
        return this.lmt;
    }

    @NotNull
    public final String getMake() {
        return this.make;
    }

    @NotNull
    public final String getModel() {
        return this.model;
    }

    @NotNull
    public final String getOs() {
        return this.os;
    }

    @NotNull
    public final String getOsv() {
        return this.osv;
    }

    @Nullable
    public final String getUa() {
        return this.ua;
    }

    public final int getW() {
        return this.w;
    }

    public int hashCode() {
        int r0 = ((((this.make.hashCode() * 31) + this.model.hashCode()) * 31) + this.osv.hashCode()) * 31;
        String r1 = this.carrier;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (((((((r0 + r3) * 31) + this.os.hashCode()) * 31) + this.w) * 31) + this.h) * 31;
        String r5 = this.ua;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        String r8 = this.ifa;
        if (r8 != null) goto L13;
        int r9 = 0;
    L14:
        int r10 = (r7 + r9) * 31;
        Integer r11 = this.lmt;
        if (r11 != null) goto L17;
        int r12 = 0;
    L18:
        int r13 = (r10 + r12) * 31;
        c r14 = this.ext;
        if (r14 == null) goto L23;
        r2 = r14.hashCode();
    L23:
        return r13 + r2;
    L17:
        r12 = r11.hashCode();
        goto L18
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

    public final void setExt(@Nullable c r1) {
        this.ext = r1;
    }

    public final void setIfa(@Nullable String r1) {
        this.ifa = r1;
    }

    public final void setLmt(@Nullable Integer r1) {
        this.lmt = r1;
    }

    public final void setUa(@Nullable String r1) {
        this.ua = r1;
    }

    @NotNull
    public String toString() {
        return "DeviceNode(make=" + this.make + ", model=" + this.model + ", osv=" + this.osv + ", carrier=" + this.carrier + ", os=" + this.os + ", w=" + this.w + ", h=" + this.h + ", ua=" + this.ua + ", ifa=" + this.ifa + ", lmt=" + this.lmt + ", ext=" + this.ext + ')';
    }
}
