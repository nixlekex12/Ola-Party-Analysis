package com.vungle.ads.fpd;

import com.vungle.ads.internal.util.q;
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
public final class a {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private Integer ageRange;

    @Nullable
    private Integer educationLevel;

    @Nullable
    private String email;

    @Nullable
    private Integer employmentStatus;

    @Nullable
    private Integer gender;

    @Nullable
    private Integer incomeUSD;

    @Nullable
    private Integer lengthOfResidence;

    @Nullable
    private Integer localeClassification;

    @Nullable
    private Integer maritalStatus;

    @Nullable
    private Integer medianHomeValueUSD;

    @Nullable
    private Integer monthlyHousingPaymentUSD;

    @Nullable
    private Integer ownership;

    @Nullable
    private String phoneNumber;

    @Nullable
    private Integer propertyType;

    @Nullable
    private Integer yob;

    /* JADX INFO: renamed from: com.vungle.ads.fpd.a$a, reason: collision with other inner class name */
    @Metadata
    @Deprecated
    public static final class C0676a implements g0<a> {

        @NotNull
        public static final C0676a INSTANCE = null;
        public static final /* synthetic */ f descriptor = null;

        static {
            C0676a r0 = new C0676a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.Demographic", r0, 15);
            r1.l("email", true);
            r1.l("phone_number", true);
            r1.l("age_range", true);
            r1.l("yob", true);
            r1.l("gender", true);
            r1.l("education_level", true);
            r1.l("employment_status", true);
            r1.l("locale_classification", true);
            r1.l("length_of_residence", true);
            r1.l("median_home_value_usd", true);
            r1.l("monthly_housing_payment_usd", true);
            r1.l("ownership", true);
            r1.l("property_type", true);
            r1.l("marital_status", true);
            r1.l("income_usd", true);
            descriptor = r1;
        }

        private C0676a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            z1 r1 = z1.a;
            p0 r2 = p0.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public a deserialize(@NotNull kotlinx.serialization.encoding.e r41) {
            Intrinsics.checkNotNullParameter(r41, "decoder");
            f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r41.b(r1);
            if (r0.m() == false) goto L5;
            z1 r2 = z1.a;
            Object r3 = r0.l(r1, 0, r2, null);
            Object r4 = r0.l(r1, 1, r2, null);
            p0 r5 = p0.a;
            Object r15 = r0.l(r1, 2, r5, null);
            Object r12 = r0.l(r1, 3, r5, null);
            Object r14 = r0.l(r1, 4, r5, null);
            Object r11 = r0.l(r1, 5, r5, null);
            Object r10 = r0.l(r1, 6, r5, null);
            Object r9 = r0.l(r1, 7, r5, null);
            Object r13 = r0.l(r1, 8, r5, null);
            Object r8 = r0.l(r1, 9, r5, null);
            Object r7 = r0.l(r1, 10, r5, null);
            Object r6 = r0.l(r1, 11, r5, null);
            Object r17 = r0.l(r1, 12, r5, null);
            Object r20 = r0.l(r1, 13, r5, null);
            Object r16 = r4;
            int r22 = 32767;
            Object r18 = r0.l(r1, 14, r5, null);
            Object r19 = r3;
        L32:
            r0.c(r1);
            return new a(r22, (String) r19, (String) r16, (Integer) r15, (Integer) r12, (Integer) r14, (Integer) r11, (Integer) r10, (Integer) r9, (Integer) r13, (Integer) r8, (Integer) r7, (Integer) r6, (Integer) r17, (Integer) r20, (Integer) r18, null);
        L5:
            Object r21 = null;
            Object r23 = null;
            Object r24 = null;
            Object r25 = null;
            Object r26 = null;
            Object r27 = null;
            Object r110 = null;
            Object r111 = null;
            Object r112 = null;
            Object r113 = null;
            Object r114 = null;
            Object r115 = null;
            Object r116 = null;
            Object r30 = null;
            Object r31 = null;
            int r28 = 0;
            boolean r32 = true;
        L6:
            if (r32 == false) goto L31;
            int r29 = r0.S(r1);
            switch(r29) {
                case -1: goto L29;
                case 0: goto L28;
                case 1: goto L26;
                case 2: goto L25;
                case 3: goto L22;
                case 4: goto L21;
                case 5: goto L20;
                case 6: goto L19;
                case 7: goto L18;
                case 8: goto L17;
                case 9: goto L16;
                case 10: goto L15;
                case 11: goto L14;
                case 12: goto L13;
                case 13: goto L12;
                case 14: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r29);
        L28:
            Object r117 = r31;
            r116 = r0.l(r1, 0, z1.a, r116);
            r28 = r28 | 1;
            r21 = r21;
            r23 = r23;
        L30:
            r31 = r117;
            goto L6
        L29:
            r117 = r31;
            r21 = r21;
            r23 = r23;
            r32 = false;
            goto L30
        L11:
            r23 = r23;
            r21 = r0.l(r1, 14, p0.a, r21);
            r28 = r28 | 16384;
        L24:
            r23 = r23;
            goto L6
        L12:
            r30 = r0.l(r1, 13, p0.a, r30);
            r28 = r28 | Segment.SIZE;
        L23:
            r21 = r21;
            goto L24
        L13:
            r24 = r0.l(r1, 12, p0.a, r24);
            r28 = r28 | 4096;
            goto L23
        L14:
            r25 = r0.l(r1, 11, p0.a, r25);
            r28 = r28 | 2048;
            goto L23
        L15:
            r26 = r0.l(r1, 10, p0.a, r26);
            r28 = r28 | Segment.SHARE_MINIMUM;
            goto L23
        L16:
            r113 = r0.l(r1, 9, p0.a, r113);
            r28 = r28 | 512;
            goto L23
        L17:
            r27 = r0.l(r1, 8, p0.a, r27);
            r28 = r28 | 256;
            goto L23
        L18:
            r110 = r0.l(r1, 7, p0.a, r110);
            r28 = r28 | TJ.FLAG_FORCESSE3;
            goto L23
        L19:
            r111 = r0.l(r1, 6, p0.a, r111);
            r28 = r28 | 64;
            goto L23
        L20:
            r114 = r0.l(r1, 5, p0.a, r114);
            r28 = r28 | 32;
            goto L23
        L21:
            r112 = r0.l(r1, 4, p0.a, r112);
            r28 = r28 | 16;
            goto L23
        L22:
            r115 = r0.l(r1, 3, p0.a, r115);
            r28 = r28 | 8;
            goto L23
        L25:
            r28 = r28 | 4;
            r23 = r0.l(r1, 2, p0.a, r23);
            r21 = r21;
            r30 = r30;
            goto L6
        L26:
            Object r118 = r21;
            r28 = r28 | 2;
            r21 = r118;
            r23 = r23;
            r31 = r0.l(r1, 1, z1.a, r31);
            goto L6
        L31:
            r18 = r21;
            r20 = r30;
            r19 = r116;
            r22 = r28;
            r17 = r24;
            r6 = r25;
            r7 = r26;
            r8 = r113;
            r16 = r31;
            r13 = r27;
            r9 = r110;
            r10 = r111;
            r11 = r114;
            r14 = r112;
            r12 = r115;
            r15 = r23;
            goto L32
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

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull a r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            a.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (a) r2);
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
        public final kotlinx.serialization.c<a> serializer() {
            return C0676a.INSTANCE;
        }
    }

    static {
        Companion = new b(null);
    }

    public a() {
    }

    @Deprecated
    public /* synthetic */ a(int r5, @SerialName String r6, @SerialName String r7, @SerialName Integer r8, @SerialName Integer r9, @SerialName Integer r10, @SerialName Integer r11, @SerialName Integer r12, @SerialName Integer r13, @SerialName Integer r14, @SerialName Integer r15, @SerialName Integer r16, @SerialName Integer r17, @SerialName Integer r18, @SerialName Integer r19, @SerialName Integer r20, u1 r21) {
        if ((r5 & 0) == 0) goto L6;
        k1.a(r5, 0, C0676a.INSTANCE.getDescriptor());
    L6:
        if ((r5 & 1) != 0) goto L8;
        this.email = null;
    L10:
        if ((r5 & 2) != 0) goto L12;
        this.phoneNumber = null;
    L14:
        if ((r5 & 4) != 0) goto L16;
        this.ageRange = null;
    L18:
        if ((r5 & 8) != 0) goto L20;
        this.yob = null;
    L22:
        if ((r5 & 16) != 0) goto L24;
        this.gender = null;
    L26:
        if ((r5 & 32) != 0) goto L28;
        this.educationLevel = null;
    L30:
        if ((r5 & 64) != 0) goto L32;
        this.employmentStatus = null;
    L34:
        if ((r5 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.localeClassification = null;
    L38:
        if ((r5 & 256) != 0) goto L40;
        this.lengthOfResidence = null;
    L42:
        if ((r5 & 512) != 0) goto L44;
        this.medianHomeValueUSD = null;
    L46:
        if ((r5 & Segment.SHARE_MINIMUM) != 0) goto L48;
        this.monthlyHousingPaymentUSD = null;
    L50:
        if ((r5 & 2048) != 0) goto L52;
        this.ownership = null;
    L54:
        if ((r5 & 4096) != 0) goto L56;
        this.propertyType = null;
    L58:
        if ((r5 & Segment.SIZE) != 0) goto L60;
        this.maritalStatus = null;
    L62:
        if ((r5 & 16384) != 0) goto L64;
        this.incomeUSD = null;
        return;
    L64:
        this.incomeUSD = r20;
        return;
    L60:
        this.maritalStatus = r19;
        goto L62
    L56:
        this.propertyType = r18;
        goto L58
    L52:
        this.ownership = r17;
        goto L54
    L48:
        this.monthlyHousingPaymentUSD = r16;
        goto L50
    L44:
        this.medianHomeValueUSD = r15;
        goto L46
    L40:
        this.lengthOfResidence = r14;
        goto L42
    L36:
        this.localeClassification = r13;
        goto L38
    L32:
        this.employmentStatus = r12;
        goto L34
    L28:
        this.educationLevel = r11;
        goto L30
    L24:
        this.gender = r10;
        goto L26
    L20:
        this.yob = r9;
        goto L22
    L16:
        this.ageRange = r8;
        goto L18
    L12:
        this.phoneNumber = r7;
        goto L14
    L8:
        this.email = r6;
        goto L10
    }

    @SerialName
    private static /* synthetic */ void getAgeRange$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getEducationLevel$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getEmail$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getEmploymentStatus$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getGender$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getIncomeUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLengthOfResidence$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLocaleClassification$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getMaritalStatus$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getMedianHomeValueUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getMonthlyHousingPaymentUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getOwnership$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getPhoneNumber$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getPropertyType$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getYob$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull a r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        boolean r0 = false;
        if (r6.E(r7, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r6.N(r7, 0, z1.a, r5.email);
    L12:
        if (r6.E(r7, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r6.N(r7, 1, z1.a, r5.phoneNumber);
    L21:
        if (r6.E(r7, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r6.N(r7, 2, p0.a, r5.ageRange);
    L30:
        if (r6.E(r7, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r6.N(r7, 3, p0.a, r5.yob);
    L39:
        if (r6.E(r7, 4) == false) goto L42;
    L40:
        boolean r8 = true;
    L45:
        if (r8 == false) goto L48;
        r6.N(r7, 4, p0.a, r5.gender);
    L48:
        if (r6.E(r7, 5) == false) goto L51;
    L49:
        boolean r9 = true;
    L54:
        if (r9 == false) goto L57;
        r6.N(r7, 5, p0.a, r5.educationLevel);
    L57:
        if (r6.E(r7, 6) == false) goto L60;
    L58:
        boolean r10 = true;
    L63:
        if (r10 == false) goto L66;
        r6.N(r7, 6, p0.a, r5.employmentStatus);
    L66:
        if (r6.E(r7, 7) == false) goto L69;
    L67:
        boolean r11 = true;
    L72:
        if (r11 == false) goto L75;
        r6.N(r7, 7, p0.a, r5.localeClassification);
    L75:
        if (r6.E(r7, 8) == false) goto L78;
    L76:
        boolean r12 = true;
    L81:
        if (r12 == false) goto L84;
        r6.N(r7, 8, p0.a, r5.lengthOfResidence);
    L84:
        if (r6.E(r7, 9) == false) goto L87;
    L85:
        boolean r13 = true;
    L90:
        if (r13 == false) goto L93;
        r6.N(r7, 9, p0.a, r5.medianHomeValueUSD);
    L93:
        if (r6.E(r7, 10) == false) goto L96;
    L94:
        boolean r14 = true;
    L99:
        if (r14 == false) goto L102;
        r6.N(r7, 10, p0.a, r5.monthlyHousingPaymentUSD);
    L102:
        if (r6.E(r7, 11) == false) goto L105;
    L103:
        boolean r15 = true;
    L108:
        if (r15 == false) goto L111;
        r6.N(r7, 11, p0.a, r5.ownership);
    L111:
        if (r6.E(r7, 12) == false) goto L114;
    L112:
        boolean r16 = true;
    L117:
        if (r16 == false) goto L120;
        r6.N(r7, 12, p0.a, r5.propertyType);
    L120:
        if (r6.E(r7, 13) == false) goto L123;
    L121:
        boolean r17 = true;
    L126:
        if (r17 == false) goto L129;
        r6.N(r7, 13, p0.a, r5.maritalStatus);
    L129:
        if (r6.E(r7, 14) == false) goto L132;
    L130:
        r0 = true;
    L134:
        if (r0 == false) goto L137;
        r6.N(r7, 14, p0.a, r5.incomeUSD);
        return;
    L137:
        return;
    L132:
        if (r5.incomeUSD == null) goto L134;
    L123:
        if (r5.maritalStatus != null) goto L121;
        r17 = false;
        goto L126
    L114:
        if (r5.propertyType != null) goto L112;
        r16 = false;
        goto L117
    L105:
        if (r5.ownership != null) goto L103;
        r15 = false;
        goto L108
    L96:
        if (r5.monthlyHousingPaymentUSD != null) goto L94;
        r14 = false;
        goto L99
    L87:
        if (r5.medianHomeValueUSD != null) goto L85;
        r13 = false;
        goto L90
    L78:
        if (r5.lengthOfResidence != null) goto L76;
        r12 = false;
        goto L81
    L69:
        if (r5.localeClassification != null) goto L67;
        r11 = false;
        goto L72
    L60:
        if (r5.employmentStatus != null) goto L58;
        r10 = false;
        goto L63
    L51:
        if (r5.educationLevel != null) goto L49;
        r9 = false;
        goto L54
    L42:
        if (r5.gender != null) goto L40;
        r8 = false;
        goto L45
    L33:
        if (r5.yob != null) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r5.ageRange != null) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r5.phoneNumber != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r5.email != null) goto L4;
        r1 = false;
        goto L9
    }

    @NotNull
    public final a setAgeRange(int r2) {
        this.ageRange = Integer.valueOf(AgeRange.Companion.fromAge$vungle_ads_release(r2).getId());
        return this;
    }

    @NotNull
    public final a setEducationLevel(@NotNull EducationLevel r2) {
        Intrinsics.checkNotNullParameter(r2, "educationLevel");
        this.educationLevel = Integer.valueOf(r2.getId());
        return this;
    }

    @NotNull
    public final a setEmail(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "email");
        this.email = r2;
        return this;
    }

    @NotNull
    public final a setEmploymentStatus(@NotNull EmploymentStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "employmentStatus");
        this.employmentStatus = Integer.valueOf(r2.getId());
        return this;
    }

    @NotNull
    public final a setGender(@NotNull Gender r2) {
        Intrinsics.checkNotNullParameter(r2, "gender");
        this.gender = Integer.valueOf(r2.getId());
        return this;
    }

    @NotNull
    public final a setIncomeUSD(int r2) {
        this.incomeUSD = Integer.valueOf(IncomeBracket.Companion.fromIncome$vungle_ads_release(r2).getId());
        return this;
    }

    @NotNull
    public final a setLengthOfResidence(int r2) {
        this.lengthOfResidence = Integer.valueOf(LengthOfResidence.Companion.fromYears$vungle_ads_release(r2).getId());
        return this;
    }

    @NotNull
    public final a setLocaleClassification(@NotNull LocationClassification r2) {
        Intrinsics.checkNotNullParameter(r2, "localeClassification");
        this.localeClassification = Integer.valueOf(r2.getId());
        return this;
    }

    @NotNull
    public final a setMaritalStatus(@NotNull MaritalStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "maritalStatus");
        this.maritalStatus = Integer.valueOf(r2.getId());
        return this;
    }

    @NotNull
    public final a setMedianHomeValueUSD(int r2) {
        this.medianHomeValueUSD = Integer.valueOf(MedianHomeValueUSD.Companion.fromPrice$vungle_ads_release(r2).getId());
        return this;
    }

    @NotNull
    public final a setMonthlyHousingCosts(int r2) {
        this.monthlyHousingPaymentUSD = Integer.valueOf(MonthlyHousingCosts.Companion.fromCost$vungle_ads_release(r2).getId());
        return this;
    }

    @NotNull
    public final a setOwnershipStatus(@NotNull OwnershipStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "ownershipStatus");
        this.ownership = Integer.valueOf(r2.getId());
        return this;
    }

    @NotNull
    public final a setPhoneNumber(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "phoneNumber");
        this.phoneNumber = r2;
        return this;
    }

    @NotNull
    public final a setPropertyType(@NotNull PropertyType r2) {
        Intrinsics.checkNotNullParameter(r2, "propertyType");
        this.propertyType = Integer.valueOf(r2.getId());
        return this;
    }

    @NotNull
    public final a setYob(int r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 1900, 0, 4, null) == false) goto L5;
        this.yob = Integer.valueOf(r7);
    L5:
        return this;
    }
}
