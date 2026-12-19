package com.vungle.ads.internal.signals;

import com.vungle.ads.internal.model.l;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.c;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.encoding.e;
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
public final class a {

    @NotNull
    public static final b Companion = null;
    private final int sessionCount;
    private long sessionCreationTime;
    private int sessionDepthCounter;
    private long sessionDuration;

    @NotNull
    private final String sessionId;

    @NotNull
    private List<com.vungle.ads.internal.signals.b> signaledAd;

    @NotNull
    private List<l> unclosedAd;

    /* JADX INFO: renamed from: com.vungle.ads.internal.signals.a$a, reason: collision with other inner class name */
    @Metadata
    @Deprecated
    public static final class C0697a implements g0<a> {

        @NotNull
        public static final C0697a INSTANCE = null;
        public static final /* synthetic */ f descriptor = null;

        static {
            C0697a r0 = new C0697a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.signals.SessionData", r0, 7);
            r1.l("103", false);
            r1.l("101", true);
            r1.l("100", true);
            r1.l("106", true);
            r1.l("102", true);
            r1.l("104", true);
            r1.l("105", true);
            descriptor = r1;
        }

        private C0697a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public c<?>[] childSerializers() {
            p0 r1 = p0.a;
            z0 r2 = z0.a;
            return new c[]{r1, z1.a, r2, new kotlinx.serialization.internal.f(com.vungle.ads.internal.signals.b.a.INSTANCE), r2, r1, new kotlinx.serialization.internal.f(l.a.INSTANCE)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public a deserialize(@NotNull e r25) {
            Intrinsics.checkNotNullParameter(r25, "decoder");
            f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r25.b(r1);
            int r7 = 2;
            if (r0.m() == false) goto L5;
            int r2 = r0.h(r1, 0);
            String r9 = r0.k(r1, 1);
            long r10 = r0.g(r1, 2);
            Object r5 = r0.z(r1, 3, new kotlinx.serialization.internal.f(com.vungle.ads.internal.signals.b.a.INSTANCE), null);
            long r6 = r0.g(r1, 4);
            int r4 = r0.h(r1, 5);
            Object r3 = r0.z(r1, 6, new kotlinx.serialization.internal.f(l.a.INSTANCE), null);
            int r12 = r2;
            int r19 = r4;
            long r17 = r6;
            String r13 = r9;
            long r14 = r10;
            int r11 = 127;
        L22:
            r0.c(r1);
            return new a(r11, r12, r13, r14, (List) r5, r17, r19, (List) r3, null);
        L5:
            long r15 = 0;
            Object r16 = null;
            String r18 = null;
            Object r110 = null;
            long r111 = 0;
            int r8 = 0;
            int r20 = 0;
            int r112 = 0;
            boolean r113 = true;
        L6:
            if (r113 == false) goto L21;
            int r21 = r0.S(r1);
            switch(r21) {
                case -1: goto L19;
                case 0: goto L18;
                case 1: goto L17;
                case 2: goto L16;
                case 3: goto L14;
                case 4: goto L13;
                case 5: goto L12;
                case 6: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r21);
        L17:
            r18 = r0.k(r1, 1);
            r112 = r112 | 2;
            goto L6
        L18:
            r112 = r112 | 1;
            r8 = r0.h(r1, 0);
            goto L6
        L11:
            r16 = r0.z(r1, 6, new kotlinx.serialization.internal.f(l.a.INSTANCE), r16);
            r112 = r112 | 64;
        L15:
            r7 = 2;
            goto L6
        L12:
            r20 = r0.h(r1, 5);
            r112 = r112 | 32;
            goto L15
        L13:
            r15 = r0.g(r1, 4);
            r112 = r112 | 16;
            goto L15
        L14:
            r110 = r0.z(r1, 3, new kotlinx.serialization.internal.f(com.vungle.ads.internal.signals.b.a.INSTANCE), r110);
            r112 = r112 | 8;
            goto L15
        L16:
            r111 = r0.g(r1, r7);
            r112 = r112 | 4;
            goto L6
        L19:
            r113 = false;
            goto L6
        L21:
            r19 = r20;
            r3 = r16;
            r5 = r110;
            long r22 = r15;
            r12 = r8;
            r11 = r112;
            r13 = r18;
            r14 = r111;
            r17 = r22;
            goto L22
        }

        @Override // kotlinx.serialization.b
        public /* bridge */ /* synthetic */ Object deserialize(e r1) {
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
            d r4 = r2.b(r0);
            a.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (a) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public c<?>[] typeParametersSerializers() {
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
        public final c<a> serializer() {
            return C0697a.INSTANCE;
        }
    }

    static {
        Companion = new b(null);
    }

    public a(int r5) {
        this.sessionCount = r5;
        String r6 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r6, "randomUUID().toString()");
        this.sessionId = r6;
        this.sessionCreationTime = System.currentTimeMillis() / 1000;
        this.signaledAd = new ArrayList();
        this.unclosedAd = new ArrayList();
    }

    @Deprecated
    public /* synthetic */ a(int r2, @SerialName int r3, @SerialName String r4, @SerialName long r5, @SerialName List r7, @SerialName long r8, @SerialName int r10, @SerialName List r11, u1 r12) {
        if (1 == (r2 & 1)) goto L5;
        k1.a(r2, 1, C0697a.INSTANCE.getDescriptor());
    L5:
        this.sessionCount = r3;
        if ((r2 & 2) != 0) goto L8;
        String r6 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r6, "randomUUID().toString()");
        this.sessionId = r6;
    L10:
        if ((r2 & 4) != 0) goto L12;
        this.sessionCreationTime = System.currentTimeMillis() / 1000;
    L14:
        if ((r2 & 8) != 0) goto L16;
        this.signaledAd = new ArrayList();
    L18:
        if ((r2 & 16) != 0) goto L20;
        this.sessionDuration = 0;
    L22:
        if ((r2 & 32) != 0) goto L24;
        this.sessionDepthCounter = 0;
    L26:
        if ((r2 & 64) != 0) goto L28;
        this.unclosedAd = new ArrayList();
        return;
    L28:
        this.unclosedAd = r11;
        return;
    L24:
        this.sessionDepthCounter = r10;
        goto L26
    L20:
        this.sessionDuration = r8;
        goto L22
    L16:
        this.signaledAd = r7;
        goto L18
    L12:
        this.sessionCreationTime = r5;
        goto L14
    L8:
        this.sessionId = r4;
        goto L10
    }

    public static /* synthetic */ a copy$default(a r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.sessionCount;
    L6:
        return r0.copy(r1);
    }

    @SerialName
    public static /* synthetic */ void getSessionCount$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getSessionCreationTime$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getSessionDepthCounter$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getSessionDuration$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getSessionId$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getSignaledAd$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getUnclosedAd$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull a r9, @NotNull d r10, @NotNull f r11) {
        Intrinsics.checkNotNullParameter(r9, "self");
        Intrinsics.checkNotNullParameter(r10, "output");
        Intrinsics.checkNotNullParameter(r11, "serialDesc");
        boolean r1 = false;
        r10.y(r11, 0, r9.sessionCount);
        if (r10.E(r11, 1) == false) goto L5;
    L4:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        r10.C(r11, 1, r9.sessionId);
    L12:
        if (r10.E(r11, 2) == false) goto L15;
    L13:
        boolean r3 = true;
    L18:
        if (r3 == false) goto L21;
        r10.I(r11, 2, r9.sessionCreationTime);
    L21:
        if (r10.E(r11, 3) == false) goto L24;
    L22:
        boolean r4 = true;
    L27:
        if (r4 == false) goto L30;
        r10.h0(r11, 3, new kotlinx.serialization.internal.f(com.vungle.ads.internal.signals.b.a.INSTANCE), r9.signaledAd);
    L30:
        if (r10.E(r11, 4) == false) goto L33;
    L31:
        boolean r5 = true;
    L36:
        if (r5 == false) goto L39;
        r10.I(r11, 4, r9.sessionDuration);
    L39:
        if (r10.E(r11, 5) == false) goto L42;
    L40:
        boolean r6 = true;
    L45:
        if (r6 == false) goto L48;
        r10.y(r11, 5, r9.sessionDepthCounter);
    L48:
        if (r10.E(r11, 6) == false) goto L51;
    L49:
        r1 = true;
    L53:
        if (r1 == false) goto L56;
        r10.h0(r11, 6, new kotlinx.serialization.internal.f(l.a.INSTANCE), r9.unclosedAd);
        return;
    L56:
        return;
    L51:
        if (Intrinsics.c(r9.unclosedAd, new ArrayList()) == true) goto L53;
    L42:
        if (r9.sessionDepthCounter != 0) goto L40;
        r6 = false;
        goto L45
    L33:
        if (r9.sessionDuration != 0) goto L31;
        r5 = false;
        goto L36
    L24:
        if (Intrinsics.c(r9.signaledAd, new ArrayList()) == false) goto L22;
        r4 = false;
        goto L27
    L15:
        if (r9.sessionCreationTime != (System.currentTimeMillis() / 1000)) goto L13;
        r3 = false;
        goto L18
    L5:
        String r7 = r9.sessionId;
        String r8 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r8, "randomUUID().toString()");
        if (Intrinsics.c(r7, r8) == false) goto L4;
        r2 = false;
        goto L9
    }

    public final int component1() {
        return this.sessionCount;
    }

    @NotNull
    public final a copy(int r2) {
        return new a(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof a) == true) goto L9;
        return false;
    L9:
        if (this.sessionCount == ((a) r4).sessionCount) goto L11;
        return false;
    L11:
        return true;
    }

    public final int getSessionCount() {
        return this.sessionCount;
    }

    public final long getSessionCreationTime() {
        return this.sessionCreationTime;
    }

    public final int getSessionDepthCounter() {
        return this.sessionDepthCounter;
    }

    public final long getSessionDuration() {
        return this.sessionDuration;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final List<com.vungle.ads.internal.signals.b> getSignaledAd() {
        return this.signaledAd;
    }

    @NotNull
    public final List<l> getUnclosedAd() {
        return this.unclosedAd;
    }

    public int hashCode() {
        return this.sessionCount;
    }

    public final void setSessionCreationTime(long r1) {
        this.sessionCreationTime = r1;
    }

    public final void setSessionDepthCounter(int r1) {
        this.sessionDepthCounter = r1;
    }

    public final void setSessionDuration(long r1) {
        this.sessionDuration = r1;
    }

    public final void setSignaledAd(@NotNull List<com.vungle.ads.internal.signals.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.signaledAd = r2;
    }

    public final void setUnclosedAd(@NotNull List<l> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.unclosedAd = r2;
    }

    @NotNull
    public String toString() {
        return "SessionData(sessionCount=" + this.sessionCount + ')';
    }
}
