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
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class l {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final String eventId;

    @NotNull
    private String sessionId;

    @Metadata
    @Deprecated
    public static final class a implements g0<l> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.UnclosedAd", r0, 2);
            r1.l("107", false);
            r1.l("101", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            z1 r1 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public l deserialize(@NotNull kotlinx.serialization.encoding.e r11) {
            Intrinsics.checkNotNullParameter(r11, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r12 = r11.b(r0);
            u1 r2 = null;
            if (r12.m() == false) goto L5;
            String r1 = r12.k(r0, 0);
            String r3 = r12.k(r0, 1);
            int r4 = 3;
        L17:
            r12.c(r0);
            return new l(r4, r1, r3, r2);
        L5:
            r1 = null;
            String r5 = null;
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
            r1 = r12.k(r0, 0);
            r6 = r6 | 1;
            goto L6
        L10:
            if (r8 != 1) goto L13;
            r5 = r12.k(r0, 1);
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

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull l r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            l.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (l) r2);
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
        public final kotlinx.serialization.c<l> serializer() {
            return a.INSTANCE;
        }
    }

    static {
        Companion = new b(null);
    }

    @Deprecated
    public /* synthetic */ l(int r2, @SerialName String r3, @SerialName String r4, u1 r5) {
        if (1 == (r2 & 1)) goto L5;
        k1.a(r2, 1, a.INSTANCE.getDescriptor());
    L5:
        this.eventId = r3;
        if ((r2 & 2) != 0) goto L8;
        this.sessionId = "";
        return;
    L8:
        this.sessionId = r4;
    }

    public l(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "eventId");
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        this.eventId = r2;
        this.sessionId = r3;
    }

    public /* synthetic */ l(String r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ l copy$default(l r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.eventId;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.sessionId;
    L9:
        return r0.copy(r1, r2);
    }

    @SerialName
    public static /* synthetic */ void getEventId$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getSessionId$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull l r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r4, "self");
        Intrinsics.checkNotNullParameter(r5, "output");
        Intrinsics.checkNotNullParameter(r6, "serialDesc");
        boolean r1 = false;
        r5.C(r6, 0, r4.eventId);
        if (r5.E(r6, 1) == false) goto L6;
    L4:
        r1 = true;
    L8:
        if (r1 == false) goto L11;
        r5.C(r6, 1, r4.sessionId);
        return;
    L11:
        return;
    L6:
        if (Intrinsics.c(r4.sessionId, "") == true) goto L8;
        goto L8
    }

    @NotNull
    public final String component1() {
        return this.eventId;
    }

    @NotNull
    public final String component2() {
        return this.sessionId;
    }

    @NotNull
    public final l copy(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "eventId");
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        return new l(r2, r3);
    }

    public boolean equals(@Nullable Object r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        if (Intrinsics.c(l.class, r4.getClass()) == false) goto L16;
        l r5 = (l) r4;
        if (Intrinsics.c(this.eventId, r5.eventId) == true) goto L10;
        return false;
    L10:
        if (Intrinsics.c(this.sessionId, r5.sessionId) == false) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    }

    @NotNull
    public final String getEventId() {
        return this.eventId;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return (this.eventId.hashCode() * 31) + this.sessionId.hashCode();
    }

    public final void setSessionId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.sessionId = r2;
    }

    @NotNull
    public String toString() {
        return "UnclosedAd(eventId=" + this.eventId + ", sessionId=" + this.sessionId + ')';
    }
}
