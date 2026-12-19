package com.vungle.ads.fpd;

import com.vungle.ads.internal.util.q;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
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
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class d {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private Float earningsByPlacementUSD;

    @Nullable
    private Boolean isUserAPurchaser;

    @Nullable
    private Boolean isUserASubscriber;

    @Nullable
    private Float last30DaysMeanSpendUSD;

    @Nullable
    private Float last30DaysMedianSpendUSD;

    @Nullable
    private Float last30DaysPlacementFillRate;

    @Nullable
    private Float last30DaysTotalSpendUSD;

    @Nullable
    private Float last30DaysUserLtvUSD;

    @Nullable
    private Float last30DaysUserPltvUSD;

    @Nullable
    private Float last7DaysMeanSpendUSD;

    @Nullable
    private Float last7DaysMedianSpendUSD;

    @Nullable
    private Float last7DaysPlacementFillRate;

    @Nullable
    private Float last7DaysTotalSpendUSD;

    @Nullable
    private Float last7DaysUserLtvUSD;

    @Nullable
    private Float last7DaysUserPltvUSD;

    @Nullable
    private List<String> topNAdomain;

    @Nullable
    private Float totalEarningsUSD;

    @Metadata
    @Deprecated
    public static final class a implements g0<d> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.Revenue", r0, 17);
            r1.l("total_earnings_usd", true);
            r1.l("earnings_by_placement_usd", true);
            r1.l("top_n_adomain", true);
            r1.l("is_user_a_purchaser", true);
            r1.l("is_user_a_subscriber", true);
            r1.l("last_7_days_total_spend_usd", true);
            r1.l("last_7_days_median_spend_usd", true);
            r1.l("last_7_days_mean_spend_usd", true);
            r1.l("last_30_days_total_spend_usd", true);
            r1.l("last_30_days_median_spend_usd", true);
            r1.l("last_30_days_mean_spend_usd", true);
            r1.l("last_7_days_user_pltv_usd", true);
            r1.l("last_7_days_user_ltv_usd", true);
            r1.l("last_30_days_user_pltv_usd", true);
            r1.l("last_30_days_user_ltv_usd", true);
            r1.l("last_7_days_placement_fill_rate", true);
            r1.l("last_30_days_placement_fill_rate", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            f0 r1 = f0.a;
            i r2 = i.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(z1.a)), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public d deserialize(@NotNull kotlinx.serialization.encoding.e r44) {
            Intrinsics.checkNotNullParameter(r44, "decoder");
            f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r44.b(r1);
            if (r0.m() == false) goto L5;
            f0 r2 = f0.a;
            Object r4 = r0.l(r1, 0, r2, null);
            Object r5 = r0.l(r1, 1, r2, null);
            Object r3 = r0.l(r1, 2, new kotlinx.serialization.internal.f(z1.a), null);
            i r7 = i.a;
            Object r8 = r0.l(r1, 3, r7, null);
            Object r9 = r0.l(r1, 4, r7, null);
            Object r12 = r0.l(r1, 5, r2, null);
            Object r11 = r0.l(r1, 6, r2, null);
            Object r10 = r0.l(r1, 7, r2, null);
            Object r13 = r0.l(r1, 8, r2, null);
            Object r14 = r0.l(r1, 9, r2, null);
            Object r15 = r0.l(r1, 10, r2, null);
            Object r16 = r0.l(r1, 11, r2, null);
            Object r19 = r0.l(r1, 12, r2, null);
            Object r18 = r0.l(r1, 13, r2, null);
            Object r17 = r0.l(r1, 14, r2, null);
            Object r6 = r0.l(r1, 15, r2, null);
            Object r110 = r4;
            Object r20 = r0.l(r1, 16, r2, null);
            Object r21 = r6;
            Object r22 = r3;
            int r23 = 131071;
        L34:
            r0.c(r1);
            return new d(r23, (Float) r110, (Float) r5, (List) r22, (Boolean) r8, (Boolean) r9, (Float) r12, (Float) r11, (Float) r10, (Float) r13, (Float) r14, (Float) r15, (Float) r16, (Float) r19, (Float) r18, (Float) r17, (Float) r21, (Float) r20, null);
        L5:
            Object r24 = null;
            Object r25 = null;
            Object r26 = null;
            Object r27 = null;
            Object r28 = null;
            Object r29 = null;
            Object r111 = null;
            Object r112 = null;
            Object r113 = null;
            Object r114 = null;
            Object r115 = null;
            Object r116 = null;
            Object r31 = null;
            Object r32 = null;
            Object r33 = null;
            Object r34 = null;
            Object r35 = null;
            int r30 = 0;
            boolean r36 = true;
        L6:
            if (r36 == false) goto L33;
            int r37 = r0.S(r1);
            switch(r37) {
                case -1: goto L31;
                case 0: goto L30;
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
            throw new UnknownFieldException(r37);
        L30:
            Object r38 = r0.l(r1, 0, f0.a, r35);
            r30 = r30 | 1;
            r27 = r27;
            r25 = r25;
        L32:
            r35 = r38;
            r24 = r24;
            goto L6
        L31:
            r38 = r35;
            r27 = r27;
            r25 = r25;
            r36 = false;
            goto L32
        L11:
            r28 = r28;
            r27 = r0.l(r1, 16, f0.a, r27);
            r30 = r30 | 65536;
        L27:
            r28 = r28;
            goto L6
        L12:
            r34 = r0.l(r1, 15, f0.a, r34);
            r30 = r30 | 32768;
        L26:
            r27 = r27;
            goto L27
        L13:
            r28 = r28;
            r33 = r0.l(r1, 14, f0.a, r33);
            r30 = r30 | 16384;
            r27 = r27;
            r34 = r34;
            goto L27
        L14:
            r28 = r28;
            r32 = r0.l(r1, 13, f0.a, r32);
            r30 = r30 | Segment.SIZE;
            r27 = r27;
            r33 = r33;
            goto L27
        L15:
            r28 = r28;
            r31 = r0.l(r1, 12, f0.a, r31);
            r30 = r30 | 4096;
            r27 = r27;
            r32 = r32;
            goto L27
        L16:
            r29 = r0.l(r1, 11, f0.a, r29);
            r30 = r30 | 2048;
            goto L26
        L17:
            r116 = r0.l(r1, 10, f0.a, r116);
            r30 = r30 | Segment.SHARE_MINIMUM;
            goto L26
        L18:
            r111 = r0.l(r1, 9, f0.a, r111);
            r30 = r30 | 512;
            goto L26
        L19:
            r112 = r0.l(r1, 8, f0.a, r112);
            r30 = r30 | 256;
            goto L26
        L20:
            r113 = r0.l(r1, 7, f0.a, r113);
            r30 = r30 | TJ.FLAG_FORCESSE3;
            goto L26
        L21:
            r115 = r0.l(r1, 6, f0.a, r115);
            r30 = r30 | 64;
            goto L26
        L22:
            r114 = r0.l(r1, 5, f0.a, r114);
            r30 = r30 | 32;
            goto L26
        L23:
            r25 = r0.l(r1, 4, i.a, r25);
            r30 = r30 | 16;
            goto L26
        L24:
            r26 = r0.l(r1, 3, i.a, r26);
            r30 = r30 | 8;
            goto L26
        L25:
            r24 = r0.l(r1, 2, new kotlinx.serialization.internal.f(z1.a), r24);
            r30 = r30 | 4;
            goto L26
        L28:
            r28 = r0.l(r1, 1, f0.a, r28);
            r30 = r30 | 2;
            r27 = r27;
            r24 = r24;
            goto L6
        L33:
            Object r210 = r24;
            Object r117 = r27;
            Object r39 = r35;
            Object r310 = r25;
            r23 = r30;
            r21 = r34;
            r17 = r33;
            r18 = r32;
            r22 = r210;
            r19 = r31;
            r9 = r310;
            r110 = r39;
            r20 = r117;
            Object r41 = r28;
            r8 = r26;
            r5 = r41;
            Object r42 = r116;
            r16 = r29;
            r14 = r111;
            r10 = r113;
            r12 = r114;
            r13 = r112;
            r11 = r115;
            r15 = r42;
            goto L34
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

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            f r0 = getDescriptor();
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

    public d() {
    }

    @Deprecated
    public /* synthetic */ d(int r5, @SerialName Float r6, @SerialName Float r7, @SerialName List r8, @SerialName Boolean r9, @SerialName Boolean r10, @SerialName Float r11, @SerialName Float r12, @SerialName Float r13, @SerialName Float r14, @SerialName Float r15, @SerialName Float r16, @SerialName Float r17, @SerialName Float r18, @SerialName Float r19, @SerialName Float r20, @SerialName Float r21, @SerialName Float r22, u1 r23) {
        if ((r5 & 0) == 0) goto L6;
        k1.a(r5, 0, a.INSTANCE.getDescriptor());
    L6:
        if ((r5 & 1) != 0) goto L8;
        this.totalEarningsUSD = null;
    L10:
        if ((r5 & 2) != 0) goto L12;
        this.earningsByPlacementUSD = null;
    L14:
        if ((r5 & 4) != 0) goto L16;
        this.topNAdomain = null;
    L18:
        if ((r5 & 8) != 0) goto L20;
        this.isUserAPurchaser = null;
    L22:
        if ((r5 & 16) != 0) goto L24;
        this.isUserASubscriber = null;
    L26:
        if ((r5 & 32) != 0) goto L28;
        this.last7DaysTotalSpendUSD = null;
    L30:
        if ((r5 & 64) != 0) goto L32;
        this.last7DaysMedianSpendUSD = null;
    L34:
        if ((r5 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.last7DaysMeanSpendUSD = null;
    L38:
        if ((r5 & 256) != 0) goto L40;
        this.last30DaysTotalSpendUSD = null;
    L42:
        if ((r5 & 512) != 0) goto L44;
        this.last30DaysMedianSpendUSD = null;
    L46:
        if ((r5 & Segment.SHARE_MINIMUM) != 0) goto L48;
        this.last30DaysMeanSpendUSD = null;
    L50:
        if ((r5 & 2048) != 0) goto L52;
        this.last7DaysUserPltvUSD = null;
    L54:
        if ((r5 & 4096) != 0) goto L56;
        this.last7DaysUserLtvUSD = null;
    L58:
        if ((r5 & Segment.SIZE) != 0) goto L60;
        this.last30DaysUserPltvUSD = null;
    L62:
        if ((r5 & 16384) != 0) goto L64;
        this.last30DaysUserLtvUSD = null;
    L66:
        if ((32768 & r5) != 0) goto L68;
        this.last7DaysPlacementFillRate = null;
    L70:
        if ((r5 & 65536) != 0) goto L72;
        this.last30DaysPlacementFillRate = null;
        return;
    L72:
        this.last30DaysPlacementFillRate = r22;
        return;
    L68:
        this.last7DaysPlacementFillRate = r21;
        goto L70
    L64:
        this.last30DaysUserLtvUSD = r20;
        goto L66
    L60:
        this.last30DaysUserPltvUSD = r19;
        goto L62
    L56:
        this.last7DaysUserLtvUSD = r18;
        goto L58
    L52:
        this.last7DaysUserPltvUSD = r17;
        goto L54
    L48:
        this.last30DaysMeanSpendUSD = r16;
        goto L50
    L44:
        this.last30DaysMedianSpendUSD = r15;
        goto L46
    L40:
        this.last30DaysTotalSpendUSD = r14;
        goto L42
    L36:
        this.last7DaysMeanSpendUSD = r13;
        goto L38
    L32:
        this.last7DaysMedianSpendUSD = r12;
        goto L34
    L28:
        this.last7DaysTotalSpendUSD = r11;
        goto L30
    L24:
        this.isUserASubscriber = r10;
        goto L26
    L20:
        this.isUserAPurchaser = r9;
        goto L22
    L16:
        this.topNAdomain = r8;
        goto L18
    L12:
        this.earningsByPlacementUSD = r7;
        goto L14
    L8:
        this.totalEarningsUSD = r6;
        goto L10
    }

    @SerialName
    private static /* synthetic */ void getEarningsByPlacementUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLast30DaysMeanSpendUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLast30DaysMedianSpendUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLast30DaysPlacementFillRate$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLast30DaysTotalSpendUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLast30DaysUserLtvUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLast30DaysUserPltvUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLast7DaysMeanSpendUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLast7DaysMedianSpendUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLast7DaysPlacementFillRate$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLast7DaysTotalSpendUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLast7DaysUserLtvUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLast7DaysUserPltvUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getTopNAdomain$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getTotalEarningsUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void isUserAPurchaser$annotations() {
    }

    @SerialName
    private static /* synthetic */ void isUserASubscriber$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull d r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        boolean r0 = false;
        if (r6.E(r7, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r6.N(r7, 0, f0.a, r5.totalEarningsUSD);
    L12:
        if (r6.E(r7, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r6.N(r7, 1, f0.a, r5.earningsByPlacementUSD);
    L21:
        if (r6.E(r7, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r6.N(r7, 2, new kotlinx.serialization.internal.f(z1.a), r5.topNAdomain);
    L30:
        if (r6.E(r7, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r6.N(r7, 3, i.a, r5.isUserAPurchaser);
    L39:
        if (r6.E(r7, 4) == false) goto L42;
    L40:
        boolean r8 = true;
    L45:
        if (r8 == false) goto L48;
        r6.N(r7, 4, i.a, r5.isUserASubscriber);
    L48:
        if (r6.E(r7, 5) == false) goto L51;
    L49:
        boolean r9 = true;
    L54:
        if (r9 == false) goto L57;
        r6.N(r7, 5, f0.a, r5.last7DaysTotalSpendUSD);
    L57:
        if (r6.E(r7, 6) == false) goto L60;
    L58:
        boolean r10 = true;
    L63:
        if (r10 == false) goto L66;
        r6.N(r7, 6, f0.a, r5.last7DaysMedianSpendUSD);
    L66:
        if (r6.E(r7, 7) == false) goto L69;
    L67:
        boolean r11 = true;
    L72:
        if (r11 == false) goto L75;
        r6.N(r7, 7, f0.a, r5.last7DaysMeanSpendUSD);
    L75:
        if (r6.E(r7, 8) == false) goto L78;
    L76:
        boolean r12 = true;
    L81:
        if (r12 == false) goto L84;
        r6.N(r7, 8, f0.a, r5.last30DaysTotalSpendUSD);
    L84:
        if (r6.E(r7, 9) == false) goto L87;
    L85:
        boolean r13 = true;
    L90:
        if (r13 == false) goto L93;
        r6.N(r7, 9, f0.a, r5.last30DaysMedianSpendUSD);
    L93:
        if (r6.E(r7, 10) == false) goto L96;
    L94:
        boolean r14 = true;
    L99:
        if (r14 == false) goto L102;
        r6.N(r7, 10, f0.a, r5.last30DaysMeanSpendUSD);
    L102:
        if (r6.E(r7, 11) == false) goto L105;
    L103:
        boolean r15 = true;
    L108:
        if (r15 == false) goto L111;
        r6.N(r7, 11, f0.a, r5.last7DaysUserPltvUSD);
    L111:
        if (r6.E(r7, 12) == false) goto L114;
    L112:
        boolean r16 = true;
    L117:
        if (r16 == false) goto L120;
        r6.N(r7, 12, f0.a, r5.last7DaysUserLtvUSD);
    L120:
        if (r6.E(r7, 13) == false) goto L123;
    L121:
        boolean r17 = true;
    L126:
        if (r17 == false) goto L129;
        r6.N(r7, 13, f0.a, r5.last30DaysUserPltvUSD);
    L129:
        if (r6.E(r7, 14) == false) goto L132;
    L130:
        boolean r18 = true;
    L135:
        if (r18 == false) goto L138;
        r6.N(r7, 14, f0.a, r5.last30DaysUserLtvUSD);
    L138:
        if (r6.E(r7, 15) == false) goto L141;
    L139:
        boolean r19 = true;
    L144:
        if (r19 == false) goto L147;
        r6.N(r7, 15, f0.a, r5.last7DaysPlacementFillRate);
    L147:
        if (r6.E(r7, 16) == false) goto L150;
    L148:
        r0 = true;
    L152:
        if (r0 == false) goto L155;
        r6.N(r7, 16, f0.a, r5.last30DaysPlacementFillRate);
        return;
    L155:
        return;
    L150:
        if (r5.last30DaysPlacementFillRate == null) goto L152;
    L141:
        if (r5.last7DaysPlacementFillRate != null) goto L139;
        r19 = false;
        goto L144
    L132:
        if (r5.last30DaysUserLtvUSD != null) goto L130;
        r18 = false;
        goto L135
    L123:
        if (r5.last30DaysUserPltvUSD != null) goto L121;
        r17 = false;
        goto L126
    L114:
        if (r5.last7DaysUserLtvUSD != null) goto L112;
        r16 = false;
        goto L117
    L105:
        if (r5.last7DaysUserPltvUSD != null) goto L103;
        r15 = false;
        goto L108
    L96:
        if (r5.last30DaysMeanSpendUSD != null) goto L94;
        r14 = false;
        goto L99
    L87:
        if (r5.last30DaysMedianSpendUSD != null) goto L85;
        r13 = false;
        goto L90
    L78:
        if (r5.last30DaysTotalSpendUSD != null) goto L76;
        r12 = false;
        goto L81
    L69:
        if (r5.last7DaysMeanSpendUSD != null) goto L67;
        r11 = false;
        goto L72
    L60:
        if (r5.last7DaysMedianSpendUSD != null) goto L58;
        r10 = false;
        goto L63
    L51:
        if (r5.last7DaysTotalSpendUSD != null) goto L49;
        r9 = false;
        goto L54
    L42:
        if (r5.isUserASubscriber != null) goto L40;
        r8 = false;
        goto L45
    L33:
        if (r5.isUserAPurchaser != null) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r5.topNAdomain != null) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r5.earningsByPlacementUSD != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r5.totalEarningsUSD != null) goto L4;
        r1 = false;
        goto L9
    }

    @NotNull
    public final d setEarningsByPlacement(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.earningsByPlacementUSD = Float.valueOf(r7);
    L5:
        return this;
    }

    @NotNull
    public final d setIsUserAPurchaser(boolean r1) {
        this.isUserAPurchaser = Boolean.valueOf(r1);
        return this;
    }

    @NotNull
    public final d setIsUserASubscriber(boolean r1) {
        this.isUserASubscriber = Boolean.valueOf(r1);
        return this;
    }

    @NotNull
    public final d setLast30DaysMeanSpendUsd(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.last30DaysMeanSpendUSD = Float.valueOf(r7);
    L5:
        return this;
    }

    @NotNull
    public final d setLast30DaysMedianSpendUsd(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.last30DaysMedianSpendUSD = Float.valueOf(r7);
    L5:
        return this;
    }

    @NotNull
    public final d setLast30DaysPlacementFillRate(float r4) {
        if (q.INSTANCE.isInRange(r4, 0.0f, 100.0f) == false) goto L5;
        this.last30DaysPlacementFillRate = Float.valueOf(r4);
    L5:
        return this;
    }

    @NotNull
    public final d setLast30DaysTotalSpendUsd(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.last30DaysTotalSpendUSD = Float.valueOf(r7);
    L5:
        return this;
    }

    @NotNull
    public final d setLast30DaysUserLtvUsd(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.last30DaysUserLtvUSD = Float.valueOf(r7);
    L5:
        return this;
    }

    @NotNull
    public final d setLast30DaysUserPltvUsd(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.last30DaysUserPltvUSD = Float.valueOf(r7);
    L5:
        return this;
    }

    @NotNull
    public final d setLast7DaysMeanSpendUsd(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.last7DaysMeanSpendUSD = Float.valueOf(r7);
    L5:
        return this;
    }

    @NotNull
    public final d setLast7DaysMedianSpendUsd(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.last7DaysMedianSpendUSD = Float.valueOf(r7);
    L5:
        return this;
    }

    @NotNull
    public final d setLast7DaysPlacementFillRate(float r4) {
        if (q.INSTANCE.isInRange(r4, 0.0f, 100.0f) == false) goto L5;
        this.last7DaysPlacementFillRate = Float.valueOf(r4);
    L5:
        return this;
    }

    @NotNull
    public final d setLast7DaysTotalSpendUsd(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.last7DaysTotalSpendUSD = Float.valueOf(r7);
    L5:
        return this;
    }

    @NotNull
    public final d setLast7DaysUserLtvUsd(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.last7DaysUserLtvUSD = Float.valueOf(r7);
    L5:
        return this;
    }

    @NotNull
    public final d setLast7DaysUserPltvUsd(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.last7DaysUserPltvUSD = Float.valueOf(r7);
    L5:
        return this;
    }

    @NotNull
    public final d setTopNAdomain(@Nullable List<String> r1) {
        if (r1 == null) goto L4;
        List<String> r2 = r.X0(r1);
    L5:
        this.topNAdomain = r2;
        return this;
    L4:
        r2 = null;
        goto L5
    }

    @NotNull
    public final d setTotalEarningsUsd(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.totalEarningsUSD = Float.valueOf(r7);
    L5:
        return this;
    }
}
