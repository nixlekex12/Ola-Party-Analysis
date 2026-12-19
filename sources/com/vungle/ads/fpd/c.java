package com.vungle.ads.fpd;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class c {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private String country;

    @Nullable
    private Integer dma;

    @Nullable
    private Boolean isTraveling;

    @Nullable
    private Float latitude;

    @Nullable
    private Integer locationSource;

    @Nullable
    private Float longitude;

    @Nullable
    private String postalCode;

    @Nullable
    private String regionState;

    @Metadata
    @Deprecated
    public static final class a implements g0<c> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.Location", r0, 8);
            r1.l("country", true);
            r1.l("region_state", true);
            r1.l("postal_code", true);
            r1.l("dma", true);
            r1.l("latitude", true);
            r1.l("longitude", true);
            r1.l("location_source", true);
            r1.l("is_traveling", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            z1 r1 = z1.a;
            p0 r2 = p0.a;
            f0 r3 = f0.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r3), kotlinx.serialization.builtins.a.t(r3), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(i.a)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public c deserialize(@NotNull kotlinx.serialization.encoding.e r20) {
            Intrinsics.checkNotNullParameter(r20, "decoder");
            f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r20.b(r1);
            int r3 = 7;
            Object r11 = null;
            if (r0.m() == false) goto L5;
            z1 r2 = z1.a;
            Object r9 = r0.l(r1, 0, r2, null);
            Object r10 = r0.l(r1, 1, r2, null);
            Object r4 = r0.l(r1, 2, r2, null);
            p0 r8 = p0.a;
            Object r6 = r0.l(r1, 3, r8, null);
            f0 r12 = f0.a;
            Object r7 = r0.l(r1, 4, r12, null);
            Object r5 = r0.l(r1, 5, r12, null);
            Object r13 = r0.l(r1, 6, r8, null);
            Object r14 = r0.l(r1, 7, i.a, null);
            r11 = r9;
            int r15 = 255;
        L23:
            r0.c(r1);
            return new c(r15, (String) r11, (String) r10, (String) r4, (Integer) r6, (Float) r7, (Float) r5, (Integer) r13, (Boolean) r14, null);
        L5:
            Object r16 = null;
            Object r17 = null;
            Object r18 = null;
            Object r19 = null;
            Object r110 = null;
            Object r111 = null;
            Object r112 = null;
            int r21 = 0;
            boolean r113 = true;
        L6:
            if (r113 == false) goto L22;
            int r22 = r0.S(r1);
            switch(r22) {
                case -1: goto L21;
                case 0: goto L18;
                case 1: goto L17;
                case 2: goto L16;
                case 3: goto L15;
                case 4: goto L14;
                case 5: goto L13;
                case 6: goto L12;
                case 7: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r22);
        L21:
            r3 = 7;
            r113 = false;
            goto L6
        L11:
            r16 = r0.l(r1, r3, i.a, r16);
            r21 = r21 | TJ.FLAG_FORCESSE3;
            goto L6
        L12:
            r18 = r0.l(r1, 6, p0.a, r18);
            r21 = r21 | 64;
            goto L6
        L13:
            r17 = r0.l(r1, 5, f0.a, r17);
            r21 = r21 | 32;
            goto L6
        L14:
            r112 = r0.l(r1, 4, f0.a, r112);
            r21 = r21 | 16;
            goto L6
        L15:
            r111 = r0.l(r1, 3, p0.a, r111);
            r21 = r21 | 8;
        L19:
            r3 = 7;
            goto L6
        L16:
            r110 = r0.l(r1, 2, z1.a, r110);
            r21 = r21 | 4;
            goto L19
        L17:
            r19 = r0.l(r1, 1, z1.a, r19);
            r21 = r21 | 2;
            goto L19
        L18:
            r11 = r0.l(r1, 0, z1.a, r11);
            r21 = r21 | 1;
            goto L19
        L22:
            r14 = r16;
            r5 = r17;
            r13 = r18;
            r10 = r19;
            r6 = r111;
            r7 = r112;
            r15 = r21;
            r4 = r110;
            goto L23
        }

        @Override // kotlinx.serialization.b
        public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
            return deserialize(r1);
        }

        @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
        @NotNull
        public f getDescriptor() {
            return descriptor;
        }

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull c r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            f r0 = getDescriptor();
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
    }

    @Deprecated
    public /* synthetic */ c(int r2, @SerialName String r3, @SerialName String r4, @SerialName String r5, @SerialName Integer r6, @SerialName Float r7, @SerialName Float r8, @SerialName Integer r9, @SerialName Boolean r10, u1 r11) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.INSTANCE.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.country = null;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this.regionState = null;
    L14:
        if ((r2 & 4) != 0) goto L16;
        this.postalCode = null;
    L18:
        if ((r2 & 8) != 0) goto L20;
        this.dma = null;
    L22:
        if ((r2 & 16) != 0) goto L24;
        this.latitude = null;
    L26:
        if ((r2 & 32) != 0) goto L28;
        this.longitude = null;
    L30:
        if ((r2 & 64) != 0) goto L32;
        this.locationSource = null;
    L34:
        if ((r2 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.isTraveling = null;
        return;
    L36:
        this.isTraveling = r10;
        return;
    L32:
        this.locationSource = r9;
        goto L34
    L28:
        this.longitude = r8;
        goto L30
    L24:
        this.latitude = r7;
        goto L26
    L20:
        this.dma = r6;
        goto L22
    L16:
        this.postalCode = r5;
        goto L18
    L12:
        this.regionState = r4;
        goto L14
    L8:
        this.country = r3;
        goto L10
    }

    @SerialName
    private static /* synthetic */ void getCountry$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getDma$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLatitude$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLocationSource$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLongitude$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getPostalCode$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getRegionState$annotations() {
    }

    @SerialName
    private static /* synthetic */ void isTraveling$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull c r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        boolean r0 = false;
        if (r6.E(r7, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r6.N(r7, 0, z1.a, r5.country);
    L12:
        if (r6.E(r7, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r6.N(r7, 1, z1.a, r5.regionState);
    L21:
        if (r6.E(r7, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r6.N(r7, 2, z1.a, r5.postalCode);
    L30:
        if (r6.E(r7, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r6.N(r7, 3, p0.a, r5.dma);
    L39:
        if (r6.E(r7, 4) == false) goto L42;
    L40:
        boolean r8 = true;
    L45:
        if (r8 == false) goto L48;
        r6.N(r7, 4, f0.a, r5.latitude);
    L48:
        if (r6.E(r7, 5) == false) goto L51;
    L49:
        boolean r9 = true;
    L54:
        if (r9 == false) goto L57;
        r6.N(r7, 5, f0.a, r5.longitude);
    L57:
        if (r6.E(r7, 6) == false) goto L60;
    L58:
        boolean r10 = true;
    L63:
        if (r10 == false) goto L66;
        r6.N(r7, 6, p0.a, r5.locationSource);
    L66:
        if (r6.E(r7, 7) == false) goto L69;
    L67:
        r0 = true;
    L71:
        if (r0 == false) goto L74;
        r6.N(r7, 7, i.a, r5.isTraveling);
        return;
    L74:
        return;
    L69:
        if (r5.isTraveling == null) goto L71;
    L60:
        if (r5.locationSource != null) goto L58;
        r10 = false;
        goto L63
    L51:
        if (r5.longitude != null) goto L49;
        r9 = false;
        goto L54
    L42:
        if (r5.latitude != null) goto L40;
        r8 = false;
        goto L45
    L33:
        if (r5.dma != null) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r5.postalCode != null) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r5.regionState != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r5.country != null) goto L4;
        r1 = false;
        goto L9
    }

    @NotNull
    public final c setCountry(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "country");
        this.country = r2;
        return this;
    }

    @NotNull
    public final c setDma(int r1) {
        this.dma = Integer.valueOf(r1);
        return this;
    }

    @NotNull
    public final c setIsTraveling(boolean r1) {
        this.isTraveling = Boolean.valueOf(r1);
        return this;
    }

    @NotNull
    public final c setLatitude(float r1) {
        this.latitude = Float.valueOf(r1);
        return this;
    }

    @NotNull
    public final c setLocationSource(@NotNull LocationSource r2) {
        Intrinsics.checkNotNullParameter(r2, "locationSource");
        this.locationSource = Integer.valueOf(r2.getId());
        return this;
    }

    @NotNull
    public final c setLongitude(float r1) {
        this.longitude = Float.valueOf(r1);
        return this;
    }

    @NotNull
    public final c setPostalCode(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "postalCode");
        this.postalCode = r2;
        return this;
    }

    @NotNull
    public final c setRegionState(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "regionState");
        this.regionState = r2;
        return this;
    }
}
