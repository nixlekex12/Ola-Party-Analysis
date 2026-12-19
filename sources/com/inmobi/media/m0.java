package com.inmobi.media;

import com.inmobi.ads.exceptions.VastException;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@s6
public final class m0 {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private final String adSetAuctionMeta;

    @NotNull
    private final String adSetId;

    @Nullable
    private String adType;

    @NotNull
    private final LinkedList<e> ads;
    private boolean isAuctionClosed;
    private final boolean isPod;

    @Nullable
    private Boolean isRewarded;
    private boolean logEnabled;

    @Nullable
    private JSONObject macros;
    private long placementId;

    @NotNull
    private String requestId;

    @NotNull
    private String transactionID;

    public static final class a {
        public a() {
        }

        @Nullable
        public final m0 a(@NotNull JSONObject r19, long r20, @Nullable String r22, @NotNull String r23, @Nullable l5 r24) {
            Intrinsics.checkNotNullParameter(r19, "adContent");
            Intrinsics.checkNotNullParameter(r23, "requestId");
            long r5 = -1;
            long r10 = r19.optLong("expiry", -1);     // Catch: JSONException -> L68
            if (r10 > 0) goto L6;
        L5:
            long r11 = r5;
            JSONArray r12 = r19.getJSONArray("ads");     // Catch: JSONException -> L68
            if (r12.length() != 0) goto L13;
            if (r24 == null) goto L12;
            String r0 = m0.a();     // Catch: JSONException -> L68
            Intrinsics.checkNotNullExpressionValue(r0, "TAG");     // Catch: JSONException -> L68
            r24.b(r0, "no ads");     // Catch: JSONException -> L68
        L12:
            return null;
        L13:
            m0 r13 = (m0) new m6().a(new kc("ads", m0.class), new d7(new l0(), e.class)).a(r19, m0.class);     // Catch: JSONException -> L68
            if (r24 == null) goto L17;
            String r1 = m0.a();     // Catch: JSONException -> L68
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");     // Catch: JSONException -> L68
            r24.c(r1, "adSet parsing success");     // Catch: JSONException -> L68
        L17:
            if (r13 != null) goto L19;
        L72:
            return null;
        L19:
            if (r13.c().length() <= 0) goto L21;
            boolean r2 = true;
        L22:
            if (r2 == false) goto L72;
            m0.a(r13, r20);     // Catch: JSONException -> L68
            m0.b(r13, r23);     // Catch: JSONException -> L68
            m0.a(r13, r22);     // Catch: JSONException -> L68
            int r6 = r12.length();     // Catch: JSONException -> L68
            if (r6 <= 0) goto L65;
            int r3 = 0;
        L26:
            int r4 = r3 + 1;     // Catch: JSONException -> L68
            JSONObject r7 = r12.getJSONObject(r3);     // Catch: JSONException -> L68
            Iterator<T> r8 = r13.f().iterator();     // Catch: JSONException -> L68
            int r9 = 0;
        L28:
            if (r8.hasNext() == false) goto L50;
            Object r14 = r8.next();     // Catch: JSONException -> L68
            int r16 = r9 + 1;     // Catch: JSONException -> L68
            if (r9 >= 0) goto L32;
            kotlin.collections.r.v();     // Catch: JSONException -> L68
        L32:
            e r17 = (e) r14;     // Catch: JSONException -> L68
            if (Intrinsics.c(r7.optString("impressionId"), r17.s()) == true) goto L34;
            r9 = r16;
            goto L28
        L34:
            if (r24 != null) goto L75;
        L37:
            n r15 = n.a;     // Catch: Exception -> L43
            JSONObject r18 = r12.getJSONObject(r3);     // Catch: Exception -> L43
            Intrinsics.checkNotNullExpressionValue(r18, "ads.getJSONObject(i)");     // Catch: Exception -> L43
            int r21 = r4;
            int r110 = r6;
            r15.a(r17, r18, r22, r11, r24);     // Catch: Exception -> L41
        L51:
            e r25 = null;
        L52:
            if (r25 == null) goto L61;
            if (r24 == null) goto L56;
            String r26 = m0.a();     // Catch: JSONException -> L68
            Intrinsics.checkNotNullExpressionValue(r26, "TAG");     // Catch: JSONException -> L68
            r24.b(r26, Intrinsics.o("removing invalid ad  at index - ", Integer.valueOf(kotlin.collections.r.m0(r13.f(), r25))));     // Catch: JSONException -> L68
        L56:
            LinkedList<e> r27 = r13.f();     // Catch: JSONException -> L68
            if (r27 == null) goto L60;
            kotlin.jvm.internal.e0.a(r27).remove(r25);     // Catch: JSONException -> L68
            goto L61
        L60:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");     // Catch: JSONException -> L68
        L61:
            if (r21 >= r110) goto L65;
            r3 = r21;
            r6 = r110;
        L41:
            e = e;
        L45:
            if (r24 == null) goto L48;
            String r28 = m0.a();     // Catch: JSONException -> L68
            Intrinsics.checkNotNullExpressionValue(r28, "TAG");     // Catch: JSONException -> L68
            r24.a(r28, "Error inflating ad", e);     // Catch: JSONException -> L68
        L48:
            w5.a.a(new g2(e));     // Catch: JSONException -> L68
            r25 = r17;
            goto L52
        L75:
            String r29 = m0.a();     // Catch: Exception -> L43
            Intrinsics.checkNotNullExpressionValue(r29, "TAG");     // Catch: Exception -> L43
            r24.c(r29, Intrinsics.o("inflating ad at index - ", Integer.valueOf(r9)));     // Catch: Exception -> L43
        L43:
            e = e;
            r21 = r4;
            r110 = r6;
            goto L45
        L50:
            r21 = r4;
            r110 = r6;
        L65:
            if (r13.f().isEmpty() == true) goto L72;
            return r13;
        L21:
            r2 = false;
            goto L22
        L6:
            r5 = TimeUnit.SECONDS.toMillis(r10);     // Catch: JSONException -> L68
        L68:
            e = move-exception;
            if (r24 == null) goto L72;
            String r30 = m0.a();
            Intrinsics.checkNotNullExpressionValue(r30, "TAG");
            r24.a(r30, "Exception while inflating AdSet", e);
            goto L72
        }
    }

    static {
        Companion = new a();
    }

    public m0() {
        this.adSetId = "";
        this.requestId = "";
        this.isAuctionClosed = true;
        this.transactionID = "";
        this.ads = new LinkedList();
    }

    public static final /* synthetic */ String a() {
        return "m0";
    }

    public static final /* synthetic */ void a(m0 r0, long r1) {
        r0.placementId = r1;
    }

    public static final /* synthetic */ void a(m0 r0, String r1) {
        r0.adType = r1;
    }

    public static final /* synthetic */ void b(m0 r0, String r1) {
        r0.requestId = r1;
    }

    public static /* synthetic */ void e() {
    }

    public final void a(@NotNull AdConfig r3, @Nullable te r4, @Nullable l5 r5) {
        Intrinsics.checkNotNullParameter(r3, "adConfig");
        e r0 = p();
        if (r0 == null) goto L6;
        se.a.a(r0, r3, r4, r5);
        return;
    }

    public final void a(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        if (p() == null) goto L6;
        this.ads.removeFirst();     // Catch: Exception -> L8
    L6:
        this.ads.addFirst(r2);
    }

    public final void a(@Nullable Boolean r1) {
        this.isRewarded = r1;
    }

    public final void a(@NotNull JSONObject r9, @NotNull AdConfig r10, @Nullable l5 r11) throws JSONException {
        Intrinsics.checkNotNullParameter(r9, "responseJson");
        Intrinsics.checkNotNullParameter(r10, "adConfig");
        if ((!this.isAuctionClosed) == false) goto L50;
        String r0 = r9.getString("requestId");
        JSONArray r12 = r9.getJSONArray("ads");
        if (Intrinsics.c(this.requestId, r0) == false) goto L48;
        int r1 = r12.length();
        int r2 = 0;
        if (r1 == 0) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L46;
        LinkedList r4 = new LinkedList();
        if (r1 <= 0) goto L39;
    L13:
        int r5 = r2 + 1;
        JSONObject r6 = r12.getJSONObject(r2);
        String r7 = r6.getString("impressionId");
        this.macros = r6.optJSONObject("macros");
        Intrinsics.checkNotNullExpressionValue(r7, "id");
        Iterator<T> r8 = this.ads.iterator();
    L15:
        if (r8.hasNext() == false) goto L19;
        e r13 = (e) r8.next();
        if (Intrinsics.c(r7, r13.s()) == false) goto L15;
    L20:
        if (r13 == null) goto L36;
        r13.a(this.macros);
        r13 = n.a(r13, r10, r11);     // Catch: VastException -> L24
    L25:
        if (r13 == null) goto L36;
        JSONObject r14 = this.macros;
        if (r14 != null) goto L30;
    L35:
        r4.add(r13);
        goto L36
    L30:
        if (r14.has("${advPrice}") == false) goto L33;
        String r15 = r14.getString("${advPrice}");
        Intrinsics.checkNotNullExpressionValue(r15, "it.getString(MACRO_ADV_PRICE)");
        r13.a(r15);
    L33:
        if (r14.has("${ctxhash}") == false) goto L35;
        r13.b(r14.getString("${ctxhash}"));
    L36:
        if (r5 >= r1) goto L39;
        r2 = r5;
        goto L13
    L19:
        r13 = null;
    L39:
        this.ads.clear();
        this.ads.addAll(r4);
        if ((!this.ads.isEmpty()) == false) goto L44;
        this.isAuctionClosed = true;
        return;
    L44:
        throw new IllegalArgumentException("No matching ads to render".toString());
    L46:
        throw new IllegalArgumentException("UAS response supplied doesn't have any ads".toString());
    L9:
        r3 = false;
        goto L10
    L48:
        throw new IllegalArgumentException("UAS response supplied was of a different requestId".toString());
    L50:
        throw new IllegalStateException("Auction was already closed. Can't process UAS response".toString());
    }

    @Nullable
    public final String b() {
        return this.adSetAuctionMeta;
    }

    @NotNull
    public final String c() {
        return this.adSetId;
    }

    @Nullable
    public final String d() {
        return this.adType;
    }

    @NotNull
    public final LinkedList<e> f() {
        return this.ads;
    }

    public final boolean g() {
        return this.logEnabled;
    }

    @Nullable
    public final JSONObject h() {
        return this.macros;
    }

    @Nullable
    public final e i() {
        if ((!this.ads.isEmpty()) == false) goto L6;
        this.ads.removeFirst();     // Catch: Exception -> L7
    L6:
        return p();
    }

    public final long j() {
        return this.placementId;
    }

    @NotNull
    public final String k() {
        return this.requestId;
    }

    @NotNull
    public final String l() {
        return this.transactionID;
    }

    public final boolean m() {
        return this.isAuctionClosed;
    }

    public final boolean n() {
        return this.isPod;
    }

    @Nullable
    public final Boolean o() {
        return this.isRewarded;
    }

    @Nullable
    public final e p() {
        if (this.ads.isEmpty() == true) goto L7;
        return this.ads.getFirst();
    L7:
        return null;
    }
}
