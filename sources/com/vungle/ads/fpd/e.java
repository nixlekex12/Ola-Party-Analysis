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
public final class e {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private List<String> friends;

    @Nullable
    private Float healthPercentile;

    @Nullable
    private Float inGamePurchasesUSD;

    @Nullable
    private Float levelPercentile;

    @Nullable
    private String page;

    @Nullable
    private Integer sessionDuration;

    @Nullable
    private Integer sessionStartTime;

    @Nullable
    private Integer signupDate;

    @Nullable
    private Integer timeSpent;

    @Nullable
    private String userID;

    @Nullable
    private Float userLevelPercentile;

    @Nullable
    private Float userScorePercentile;

    @Metadata
    @Deprecated
    public static final class a implements g0<e> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.SessionContext", r0, 12);
            r1.l("level_percentile", true);
            r1.l("page", true);
            r1.l("time_spent", true);
            r1.l("signup_date", true);
            r1.l("user_score_percentile", true);
            r1.l("user_id", true);
            r1.l("friends", true);
            r1.l("user_level_percentile", true);
            r1.l("health_percentile", true);
            r1.l("session_start_time", true);
            r1.l("session_duration", true);
            r1.l("in_game_purchases_usd", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            f0 r1 = f0.a;
            z1 r2 = z1.a;
            p0 r3 = p0.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r3), kotlinx.serialization.builtins.a.t(r3), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(r2)), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r3), kotlinx.serialization.builtins.a.t(r3), kotlinx.serialization.builtins.a.t(r1)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public e deserialize(@NotNull kotlinx.serialization.encoding.e r28) {
            Intrinsics.checkNotNullParameter(r28, "decoder");
            f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r28.b(r1);
            Object r15 = null;
            if (r0.m() == false) goto L5;
            f0 r2 = f0.a;
            Object r13 = r0.l(r1, 0, r2, null);
            z1 r3 = z1.a;
            Object r14 = r0.l(r1, 1, r3, null);
            p0 r4 = p0.a;
            Object r12 = r0.l(r1, 2, r4, null);
            Object r9 = r0.l(r1, 3, r4, null);
            Object r11 = r0.l(r1, 4, r2, null);
            Object r8 = r0.l(r1, 5, r3, null);
            Object r5 = r0.l(r1, 6, new kotlinx.serialization.internal.f(r3), null);
            Object r6 = r0.l(r1, 7, r2, null);
            Object r7 = r0.l(r1, 8, r2, null);
            Object r10 = r0.l(r1, 9, r4, null);
            Object r16 = r0.l(r1, 10, r4, null);
            Object r17 = r0.l(r1, 11, r2, null);
            Object r26 = r14;
            Object r18 = r11;
            int r19 = 4095;
        L27:
            r0.c(r1);
            return new e(r19, (Float) r13, (String) r26, (Integer) r12, (Integer) r9, (Float) r18, (String) r8, (List) r5, (Float) r6, (Float) r7, (Integer) r10, (Integer) r16, (Float) r17, null);
        L5:
            Object r20 = null;
            Object r21 = null;
            Object r22 = null;
            r10 = null;
            Object r23 = null;
            Object r24 = null;
            Object r110 = null;
            Object r111 = null;
            Object r112 = null;
            Object r113 = null;
            r18 = null;
            int r25 = 0;
            boolean r27 = true;
        L6:
            if (r27 == false) goto L26;
            int r29 = r0.S(r1);
            switch(r29) {
                case -1: goto L25;
                case 0: goto L23;
                case 1: goto L21;
                case 2: goto L20;
                case 3: goto L19;
                case 4: goto L18;
                case 5: goto L17;
                case 6: goto L16;
                case 7: goto L15;
                case 8: goto L14;
                case 9: goto L13;
                case 10: goto L12;
                case 11: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r29);
        L25:
            r20 = r20;
            r27 = false;
            goto L6
        L11:
            r110 = r0.l(r1, 11, f0.a, r110);
            r25 = r25 | 2048;
        L22:
            r15 = r15;
            goto L6
        L12:
            r22 = r0.l(r1, 10, p0.a, r22);
            r25 = r25 | Segment.SHARE_MINIMUM;
            goto L22
        L13:
            r10 = r0.l(r1, 9, p0.a, r10);
            r25 = r25 | 512;
            goto L22
        L14:
            r23 = r0.l(r1, 8, f0.a, r23);
            r25 = r25 | 256;
            goto L22
        L15:
            r111 = r0.l(r1, 7, f0.a, r111);
            r25 = r25 | TJ.FLAG_FORCESSE3;
            goto L22
        L16:
            r24 = r0.l(r1, 6, new kotlinx.serialization.internal.f(z1.a), r24);
            r25 = r25 | 64;
            goto L22
        L17:
            r112 = r0.l(r1, 5, z1.a, r112);
            r25 = r25 | 32;
            goto L22
        L18:
            r18 = r0.l(r1, 4, f0.a, r18);
            r25 = r25 | 16;
            goto L22
        L19:
            r113 = r0.l(r1, 3, p0.a, r113);
            r25 = r25 | 8;
            goto L22
        L20:
            r21 = r0.l(r1, 2, p0.a, r21);
            r25 = r25 | 4;
            goto L22
        L21:
            r20 = r0.l(r1, 1, z1.a, r20);
            r25 = r25 | 2;
            goto L22
        L23:
            r15 = r0.l(r1, 0, f0.a, r15);
            r25 = r25 | 1;
            r20 = r20;
            goto L6
        L26:
            r26 = r20;
            r16 = r22;
            r7 = r23;
            r17 = r110;
            r8 = r112;
            r12 = r21;
            r6 = r111;
            r19 = r25;
            r5 = r24;
            r9 = r113;
            r13 = r15;
            goto L27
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

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull e r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            f r0 = getDescriptor();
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
    }

    @Deprecated
    public /* synthetic */ e(int r2, @SerialName Float r3, @SerialName String r4, @SerialName Integer r5, @SerialName Integer r6, @SerialName Float r7, @SerialName String r8, @SerialName List r9, @SerialName Float r10, @SerialName Float r11, @SerialName Integer r12, @SerialName Integer r13, @SerialName Float r14, u1 r15) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.INSTANCE.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.levelPercentile = null;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this.page = null;
    L14:
        if ((r2 & 4) != 0) goto L16;
        this.timeSpent = null;
    L18:
        if ((r2 & 8) != 0) goto L20;
        this.signupDate = null;
    L22:
        if ((r2 & 16) != 0) goto L24;
        this.userScorePercentile = null;
    L26:
        if ((r2 & 32) != 0) goto L28;
        this.userID = null;
    L30:
        if ((r2 & 64) != 0) goto L32;
        this.friends = null;
    L34:
        if ((r2 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.userLevelPercentile = null;
    L38:
        if ((r2 & 256) != 0) goto L40;
        this.healthPercentile = null;
    L42:
        if ((r2 & 512) != 0) goto L44;
        this.sessionStartTime = null;
    L46:
        if ((r2 & Segment.SHARE_MINIMUM) != 0) goto L48;
        this.sessionDuration = null;
    L50:
        if ((r2 & 2048) != 0) goto L52;
        this.inGamePurchasesUSD = null;
        return;
    L52:
        this.inGamePurchasesUSD = r14;
        return;
    L48:
        this.sessionDuration = r13;
        goto L50
    L44:
        this.sessionStartTime = r12;
        goto L46
    L40:
        this.healthPercentile = r11;
        goto L42
    L36:
        this.userLevelPercentile = r10;
        goto L38
    L32:
        this.friends = r9;
        goto L34
    L28:
        this.userID = r8;
        goto L30
    L24:
        this.userScorePercentile = r7;
        goto L26
    L20:
        this.signupDate = r6;
        goto L22
    L16:
        this.timeSpent = r5;
        goto L18
    L12:
        this.page = r4;
        goto L14
    L8:
        this.levelPercentile = r3;
        goto L10
    }

    @SerialName
    private static /* synthetic */ void getFriends$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getHealthPercentile$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getInGamePurchasesUSD$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getLevelPercentile$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getPage$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getSessionDuration$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getSessionStartTime$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getSignupDate$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getTimeSpent$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getUserID$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getUserLevelPercentile$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getUserScorePercentile$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull e r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        boolean r0 = false;
        if (r6.E(r7, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r6.N(r7, 0, f0.a, r5.levelPercentile);
    L12:
        if (r6.E(r7, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r6.N(r7, 1, z1.a, r5.page);
    L21:
        if (r6.E(r7, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r6.N(r7, 2, p0.a, r5.timeSpent);
    L30:
        if (r6.E(r7, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r6.N(r7, 3, p0.a, r5.signupDate);
    L39:
        if (r6.E(r7, 4) == false) goto L42;
    L40:
        boolean r8 = true;
    L45:
        if (r8 == false) goto L48;
        r6.N(r7, 4, f0.a, r5.userScorePercentile);
    L48:
        if (r6.E(r7, 5) == false) goto L51;
    L49:
        boolean r9 = true;
    L54:
        if (r9 == false) goto L57;
        r6.N(r7, 5, z1.a, r5.userID);
    L57:
        if (r6.E(r7, 6) == false) goto L60;
    L58:
        boolean r10 = true;
    L63:
        if (r10 == false) goto L66;
        r6.N(r7, 6, new kotlinx.serialization.internal.f(z1.a), r5.friends);
    L66:
        if (r6.E(r7, 7) == false) goto L69;
    L67:
        boolean r11 = true;
    L72:
        if (r11 == false) goto L75;
        r6.N(r7, 7, f0.a, r5.userLevelPercentile);
    L75:
        if (r6.E(r7, 8) == false) goto L78;
    L76:
        boolean r12 = true;
    L81:
        if (r12 == false) goto L84;
        r6.N(r7, 8, f0.a, r5.healthPercentile);
    L84:
        if (r6.E(r7, 9) == false) goto L87;
    L85:
        boolean r13 = true;
    L90:
        if (r13 == false) goto L93;
        r6.N(r7, 9, p0.a, r5.sessionStartTime);
    L93:
        if (r6.E(r7, 10) == false) goto L96;
    L94:
        boolean r14 = true;
    L99:
        if (r14 == false) goto L102;
        r6.N(r7, 10, p0.a, r5.sessionDuration);
    L102:
        if (r6.E(r7, 11) == false) goto L105;
    L103:
        r0 = true;
    L107:
        if (r0 == false) goto L110;
        r6.N(r7, 11, f0.a, r5.inGamePurchasesUSD);
        return;
    L110:
        return;
    L105:
        if (r5.inGamePurchasesUSD == null) goto L107;
    L96:
        if (r5.sessionDuration != null) goto L94;
        r14 = false;
        goto L99
    L87:
        if (r5.sessionStartTime != null) goto L85;
        r13 = false;
        goto L90
    L78:
        if (r5.healthPercentile != null) goto L76;
        r12 = false;
        goto L81
    L69:
        if (r5.userLevelPercentile != null) goto L67;
        r11 = false;
        goto L72
    L60:
        if (r5.friends != null) goto L58;
        r10 = false;
        goto L63
    L51:
        if (r5.userID != null) goto L49;
        r9 = false;
        goto L54
    L42:
        if (r5.userScorePercentile != null) goto L40;
        r8 = false;
        goto L45
    L33:
        if (r5.signupDate != null) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r5.timeSpent != null) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r5.page != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r5.levelPercentile != null) goto L4;
        r1 = false;
        goto L9
    }

    @NotNull
    public final e setFriends(@Nullable List<String> r1) {
        if (r1 == null) goto L4;
        List<String> r2 = r.X0(r1);
    L5:
        this.friends = r2;
        return this;
    L4:
        r2 = null;
        goto L5
    }

    @NotNull
    public final e setHealthPercentile(float r4) {
        if (q.INSTANCE.isInRange(r4, 0.0f, 100.0f) == false) goto L5;
        this.healthPercentile = Float.valueOf(r4);
    L5:
        return this;
    }

    @NotNull
    public final e setInGamePurchasesUSD(float r7) {
        if (q.isInRange$default(q.INSTANCE, r7, 0.0f, 0.0f, 4, null) == false) goto L5;
        this.inGamePurchasesUSD = Float.valueOf(r7);
    L5:
        return this;
    }

    @NotNull
    public final e setLevelPercentile(float r4) {
        if (q.INSTANCE.isInRange(r4, 0.0f, 100.0f) == false) goto L5;
        this.levelPercentile = Float.valueOf(r4);
    L5:
        return this;
    }

    @NotNull
    public final e setPage(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "page");
        this.page = r2;
        return this;
    }

    @NotNull
    public final e setSessionDuration(int r1) {
        this.sessionDuration = Integer.valueOf(r1);
        return this;
    }

    @NotNull
    public final e setSessionStartTime(int r1) {
        this.sessionStartTime = Integer.valueOf(r1);
        return this;
    }

    @NotNull
    public final e setSignupDate(int r1) {
        this.signupDate = Integer.valueOf(r1);
        return this;
    }

    @NotNull
    public final e setTimeSpent(int r1) {
        this.timeSpent = Integer.valueOf(r1);
        return this;
    }

    @NotNull
    public final e setUserID(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "userID");
        this.userID = r2;
        return this;
    }

    @NotNull
    public final e setUserLevelPercentile(float r4) {
        if (q.INSTANCE.isInRange(r4, 0.0f, 100.0f) == false) goto L5;
        this.userLevelPercentile = Float.valueOf(r4);
    L5:
        return this;
    }

    @NotNull
    public final e setUserScorePercentile(float r4) {
        if (q.INSTANCE.isInRange(r4, 0.0f, 100.0f) == false) goto L5;
        this.userScorePercentile = Float.valueOf(r4);
    L5:
        return this;
    }
}
