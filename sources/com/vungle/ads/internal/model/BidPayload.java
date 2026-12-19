package com.vungle.ads.internal.model;

import android.util.Base64;
import com.facebook.ads.AdSDKNotificationListener;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.zip.GZIPInputStream;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.m;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class BidPayload {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private final com.vungle.ads.internal.model.a ad;

    @Nullable
    private final String adunit;

    @Nullable
    private final List<String> impression;

    @NotNull
    private final kotlinx.serialization.json.a json;

    @Nullable
    private final Integer version;

    @Metadata
    @Deprecated
    public static final class a implements g0<BidPayload> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.BidPayload", r0, 4);
            r1.l("version", true);
            r1.l("adunit", true);
            r1.l(AdSDKNotificationListener.IMPRESSION_EVENT, true);
            r1.l("ad", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            z1 r1 = z1.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(p0.a), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(r1)), kotlinx.serialization.builtins.a.t(com.vungle.ads.internal.model.a.C0681a.INSTANCE)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public BidPayload deserialize(@NotNull kotlinx.serialization.encoding.e r14) {
            Intrinsics.checkNotNullParameter(r14, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r15 = r14.b(r0);
            if (r15.m() == false) goto L5;
            Object r1 = r15.l(r0, 0, p0.a, null);
            z1 r5 = z1.a;
            Object r6 = r15.l(r0, 1, r5, null);
            Object r3 = r15.l(r0, 2, new kotlinx.serialization.internal.f(r5), null);
            Object r2 = r15.l(r0, 3, com.vungle.ads.internal.model.a.C0681a.INSTANCE, null);
            int r7 = 15;
        L21:
            r15.c(r0);
            return new BidPayload(r7, (Integer) r1, (String) r6, (List) r3, (com.vungle.ads.internal.model.a) r2, null);
        L5:
            r1 = null;
            Object r8 = null;
            Object r9 = null;
            Object r10 = null;
            int r4 = 0;
            boolean r11 = true;
        L6:
            if (r11 == false) goto L20;
            int r12 = r15.S(r0);
            if (r12 != (-1)) goto L9;
            r11 = false;
            goto L6
        L9:
            if (r12 != 0) goto L10;
            r1 = r15.l(r0, 0, p0.a, r1);
            r4 = r4 | 1;
            goto L6
        L10:
            if (r12 != 1) goto L11;
            r8 = r15.l(r0, 1, z1.a, r8);
            r4 = r4 | 2;
            goto L6
        L11:
            if (r12 != 2) goto L12;
            r9 = r15.l(r0, 2, new kotlinx.serialization.internal.f(z1.a), r9);
            r4 = r4 | 4;
            goto L6
        L12:
            if (r12 != 3) goto L15;
            r10 = r15.l(r0, 3, com.vungle.ads.internal.model.a.C0681a.INSTANCE, r10);
            r4 = r4 | 8;
            goto L6
        L15:
            throw new UnknownFieldException(r12);
        L20:
            r7 = r4;
            r6 = r8;
            r3 = r9;
            r2 = r10;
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

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull BidPayload r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            BidPayload.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (BidPayload) r2);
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
        public final kotlinx.serialization.c<BidPayload> serializer() {
            return a.INSTANCE;
        }
    }

    static {
        Companion = new b(null);
    }

    public BidPayload() {
        this(null, null, null, 7, null);
    }

    @Deprecated
    public /* synthetic */ BidPayload(int r2, Integer r3, String r4, List r5, com.vungle.ads.internal.model.a r6, u1 r7) {
        if ((r2 & 0) == 0) goto L5;
        k1.a(r2, 0, a.INSTANCE.getDescriptor());
    L5:
        com.vungle.ads.internal.model.a r0 = null;
        if ((r2 & 1) != 0) goto L8;
        this.version = null;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this.adunit = null;
    L14:
        if ((r2 & 4) != 0) goto L16;
        this.impression = null;
    L17:
        kotlinx.serialization.json.a r8 = m.b(null, AnonymousClass1.INSTANCE, 1, null);
        this.json = r8;
        if ((r2 & 8) == 0) goto L20;
        this.ad = r6;
        return;
    L20:
        if (this.adunit == null) goto L24;
        String r9 = getDecodedAdsResponse();
        if (r9 == null) goto L24;
        kotlinx.serialization.c<Object> r10 = kotlinx.serialization.h.b(r8.a(), z.m(com.vungle.ads.internal.model.a.class));
        Intrinsics.f(r10, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        r0 = (com.vungle.ads.internal.model.a) r8.d(r10, r9);
    L24:
        this.ad = r0;
        return;
    L16:
        this.impression = r5;
        goto L17
    L12:
        this.adunit = r4;
        goto L14
    L8:
        this.version = r3;
        goto L10
    }

    public BidPayload(@Nullable Integer r2, @Nullable String r3, @Nullable List<String> r4) {
        this.version = r2;
        this.adunit = r3;
        this.impression = r4;
        com.vungle.ads.internal.model.a r5 = null;
        kotlinx.serialization.json.a r6 = m.b(null, BidPayload$json$1.INSTANCE, 1, null);
        this.json = r6;
        if (r3 == null) goto L7;
        String r7 = getDecodedAdsResponse();
        if (r7 == null) goto L7;
        kotlinx.serialization.c<Object> r8 = kotlinx.serialization.h.b(r6.a(), z.m(com.vungle.ads.internal.model.a.class));
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        r5 = (com.vungle.ads.internal.model.a) r6.d(r8, r7);
    L7:
        this.ad = r5;
    }

    public /* synthetic */ BidPayload(Integer r2, String r3, List r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = null;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = null;
    L11:
        this(r2, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BidPayload copy$default(BidPayload r0, Integer r1, String r2, List r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.version;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.adunit;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.impression;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @Transient
    private static /* synthetic */ void getJson$annotations() {
    }

    private final String gzipDecode(byte[] r6) throws Throwable {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        ByteArrayInputStream r1 = new ByteArrayInputStream(r6);
        GZIPInputStream r7 = new GZIPInputStream(r1, Segment.SHARE_MINIMUM);     // Catch: Throwable -> L18
        byte[] r2 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L13
    L5:
        int r3 = r7.read(r2);     // Catch: Throwable -> L13
        if (r3 == (-1)) goto L8;
        r0.write(r2, 0, r3);     // Catch: Throwable -> L13
        goto L5
    L8:
        Unit r4 = Unit.a;     // Catch: Throwable -> L13
    L10:
        kotlin.io.b.a(r7, null);     // Catch: Throwable -> L18
        kotlin.io.b.a(r1, null);
        String r8 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "result.toString()");
        return r8;
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        kotlin.io.b.a(r7, th);     // Catch: Throwable -> L18
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        kotlin.io.b.a(r1, th);
        throw th;
    }

    @JvmStatic
    public static final void write$Self(@NotNull BidPayload r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
        Intrinsics.checkNotNullParameter(r8, "self");
        Intrinsics.checkNotNullParameter(r9, "output");
        Intrinsics.checkNotNullParameter(r10, "serialDesc");
        boolean r0 = false;
        if (r9.E(r10, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r9.N(r10, 0, p0.a, r8.version);
    L12:
        if (r9.E(r10, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r9.N(r10, 1, z1.a, r8.adunit);
    L21:
        if (r9.E(r10, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r9.N(r10, 2, new kotlinx.serialization.internal.f(z1.a), r8.impression);
    L30:
        if (r9.E(r10, 3) == false) goto L32;
    L31:
        r0 = true;
    L40:
        if (r0 == false) goto L43;
        r9.N(r10, 3, com.vungle.ads.internal.model.a.C0681a.INSTANCE, r8.ad);
        return;
    L43:
        return;
    L32:
        com.vungle.ads.internal.model.a r4 = r8.ad;
        com.vungle.ads.internal.model.a r5 = null;
        if (r8.adunit == null) goto L38;
        String r6 = r8.getDecodedAdsResponse();
        if (r6 == null) goto L38;
        kotlinx.serialization.json.a r7 = r8.json;
        kotlinx.serialization.c<Object> r11 = kotlinx.serialization.h.b(r7.a(), z.m(com.vungle.ads.internal.model.a.class));
        Intrinsics.f(r11, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        r5 = (com.vungle.ads.internal.model.a) r7.d(r11, r6);
    L38:
        if (Intrinsics.c(r4, r5) == true) goto L40;
    L24:
        if (r8.impression != null) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r8.adunit != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r8.version != null) goto L4;
        r1 = false;
        goto L9
    }

    @Nullable
    public final Integer component1() {
        return this.version;
    }

    @Nullable
    public final String component2() {
        return this.adunit;
    }

    @Nullable
    public final List<String> component3() {
        return this.impression;
    }

    @NotNull
    public final BidPayload copy(@Nullable Integer r2, @Nullable String r3, @Nullable List<String> r4) {
        return new BidPayload(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof BidPayload) == true) goto L8;
        return false;
    L8:
        BidPayload r6 = (BidPayload) r5;
        if (Intrinsics.c(this.version, r6.version) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.adunit, r6.adunit) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.impression, r6.impression) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @Nullable
    public final com.vungle.ads.internal.model.a getAdPayload() {
        return this.ad;
    }

    @Nullable
    public final String getAdunit() {
        return this.adunit;
    }

    @Nullable
    public final String getDecodedAdsResponse() throws Throwable {
        byte[] r0 = Base64.decode(this.adunit, 0);
        if (r0 != null) goto L7;
        return null;
    L7:
        return gzipDecode(r0);
    }

    @Nullable
    public final String getEventId() {
        com.vungle.ads.internal.model.a r0 = this.ad;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.eventId();
    }

    @Nullable
    public final List<String> getImpression() {
        return this.impression;
    }

    @Nullable
    public final String getPlacementId() {
        com.vungle.ads.internal.model.a r0 = this.ad;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.placementId();
    }

    @Nullable
    public final Integer getVersion() {
        return this.version;
    }

    public int hashCode() {
        Integer r0 = this.version;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        String r4 = this.adunit;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        List<String> r7 = this.impression;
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
        return "BidPayload(version=" + this.version + ", adunit=" + this.adunit + ", impression=" + this.impression + ')';
    }
}
