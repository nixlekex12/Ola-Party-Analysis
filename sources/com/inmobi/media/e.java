package com.inmobi.media;

import androidx.annotation.VisibleForTesting;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.AdMetaInfo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@s6
public class e {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private final String adAuctionMeta;

    @Nullable
    private JSONObject adContent;

    @NotNull
    private final kotlin.j adMetaInfo$delegate;

    @Nullable
    private AdQualityControl adQualityControl;

    @Nullable
    private String adType;
    private final boolean allowAutoRedirection;

    @Nullable
    private JSONArray assetUrls;

    @Nullable
    private final JSONObject contextData;

    @e5
    @Nullable
    private j0 features;

    @NotNull
    private final String impressionId;
    private boolean isPreloadWebView;

    @Nullable
    private JSONArray landingPageParams;
    private long mExpiryDurationInMillis;
    private long mInsertionTimestampInMillis;

    @NotNull
    private String markupType;

    @Nullable
    private final JSONObject metaInfo;

    @NotNull
    private String pubContent;

    @Nullable
    private String sf;

    @Nullable
    private final JSONArray trackers;

    @NotNull
    private final JSONObject transaction;

    @NotNull
    private String webVast;

    public static final class a {
        public a() {
        }

        @Nullable
        public final Map<String, String> a(@NotNull JSONObject r6) throws JSONException {
            Intrinsics.checkNotNullParameter(r6, "pubContent");
            if (r6.has("rewards") == false) goto L11;
            HashMap r1 = new HashMap();
            JSONObject r7 = r6.optJSONObject("rewards");
            if (r7 == null) goto L10;
            Iterator<String> r0 = r7.keys();
        L8:
            if (r0.hasNext() == false) goto L10;
            String r2 = r0.next();
            String r3 = r7.getString(r2);
            Intrinsics.checkNotNullExpressionValue(r2, "key");
            Intrinsics.checkNotNullExpressionValue(r3, "value");
            r1.put(r2, r3);
        L10:
            return r1;
        L11:
            return null;
        }
    }

    public static final class b extends Lambda implements Function0<AdMetaInfo> {
        public final /* synthetic */ e a;

        public b(e r1) {
            this.a = r1;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public AdMetaInfo invoke() {
            return new AdMetaInfo(this.a.o(), this.a.E());
        }
    }

    static {
        Companion = new a();
    }

    public e() {
        this.webVast = "";
        this.impressionId = "";
        this.transaction = new JSONObject();
        this.pubContent = "";
        this.markupType = "unknown";
        this.adMetaInfo$delegate = kotlin.k.b(new b(this));
        this.mInsertionTimestampInMillis = System.currentTimeMillis();
    }

    public e(@NotNull e r3, @Nullable JSONArray r4) {
        Intrinsics.checkNotNullParameter(r3, "ad");
        this.webVast = "";
        this.impressionId = "";
        this.transaction = new JSONObject();
        this.pubContent = "";
        this.markupType = "unknown";
        this.adMetaInfo$delegate = kotlin.k.b(new b(this));
        m6.b.b(r3, this);
        this.assetUrls = r4;
    }

    @VisibleForTesting
    public static /* synthetic */ void B() {
    }

    public static /* synthetic */ void g() {
    }

    @VisibleForTesting
    public static /* synthetic */ void r() {
    }

    public static /* synthetic */ void v() {
    }

    @Nullable
    public final String A() {
        return this.sf;
    }

    @Nullable
    public final Boolean C() {
        JSONObject r0 = this.contextData;
        if (r0 != null) goto L6;
        return null;
    L6:
        return Boolean.valueOf(r0.optBoolean("enabled"));
    }

    @Nullable
    public final JSONArray D() {
        JSONObject r0 = this.adContent;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.optJSONArray("trackingEvents");
    }

    @NotNull
    public final JSONObject E() {
        return this.transaction;
    }

    @NotNull
    public final String F() {
        return this.webVast;
    }

    public final boolean G() {
        return this.isPreloadWebView;
    }

    public final void a() throws IllegalStateException {
        if (Intrinsics.c(this.markupType, "unknown") == false) goto L5;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        p7.a((byte) 1, "e", "UnKnown MarkUp Type");
        throw new IllegalArgumentException("Invalid Ad");
    L5:
        if (this.impressionId.length() != 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == true) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        p7.a((byte) 1, "e", "Impression Id is Null");
        throw new IllegalArgumentException("Invalid Ad");
    L7:
        r0 = false;
        goto L8
    }

    public final void a(@Nullable j0 r1) {
        this.features = r1;
    }

    public final void a(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "buyerPrice");
        this.transaction.put("buyerPrice", Double.parseDouble(r5));     // Catch: Exception -> L8
        JSONObject r6 = this.adContent;     // Catch: Exception -> L8
        if (r6 == null) goto L13;
        r6.put("transaction", this.transaction);     // Catch: Exception -> L8
        return;
    L13:
        return;
    L8:
        e = move-exception;
        w5.a.a(new g2(e));
    }

    public final void a(@Nullable JSONArray r1) {
        this.assetUrls = r1;
    }

    public final void a(@Nullable JSONObject r9) throws JSONException {
        if (r9 == null) goto L7;
        Iterator<String> r0 = r9.keys();
    L5:
        if (r0.hasNext() == false) goto L7;
        String r3 = r0.next();
        String r2 = this.pubContent;
        Intrinsics.checkNotNullExpressionValue(r3, "key");
        String r4 = r9.getString(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "macros.getString(key)");
        this.pubContent = kotlin.text.h.J(r2, r3, r4, false, 4, null);
    L7:
        f(this.pubContent);
    }

    public final void a(@Nullable JSONObject r1, @Nullable String r2, long r3) {
        this.adContent = r1;
        this.adType = r2;
        this.mInsertionTimestampInMillis = System.currentTimeMillis();
        this.mExpiryDurationInMillis = r3;
        String r4 = this.sf;
        if (r4 != null) goto L6;
        return;
    L6:
        if (r2.a(r4) == true) goto L9;
        r4 = null;
    L9:
        if (r4 == null) goto L14;
        a(new j0(r4));
        return;
    }

    public final void a(boolean r1) {
        this.isPreloadWebView = r1;
    }

    public final boolean a(long r9) {
        long r0 = this.mExpiryDurationInMillis;
        long r2 = -1;
        if (r0 != (-1)) goto L5;
        long r5 = -1;
    L7:
        if (r5 != (-1)) goto L9;
        long r1 = (this.mInsertionTimestampInMillis + TimeUnit.SECONDS.toMillis(r9)) - System.currentTimeMillis();
    L14:
        if (r1 >= 0) goto L16;
        return true;
    L16:
        return false;
    L9:
        if (r0 == (-1)) goto L12;
        r2 = this.mInsertionTimestampInMillis + r0;
    L12:
        r1 = r2 - System.currentTimeMillis();
        goto L14
    L5:
        r5 = this.mInsertionTimestampInMillis + r0;
        goto L7
    }

    @Nullable
    public final String b() {
        return this.adAuctionMeta;
    }

    public final void b(@Nullable String r3) {
        this.transaction.put("ctxHash", r3);     // Catch: JSONException -> L7
        JSONObject r4 = this.adContent;     // Catch: JSONException -> L7
        if (r4 == null) goto L12;
        r4.put("transaction", this.transaction);     // Catch: JSONException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        w5.a.a(new g2(e));
    }

    @Nullable
    public final List<String> c(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, "type");
        if (this.trackers == null) goto L33;
        LinkedList r1 = new LinkedList();
        int r3 = this.trackers.length();
        if (r3 <= 0) goto L25;
        int r5 = 0;
    L8:
        int r6 = r5 + 1;
        JSONObject r7 = this.trackers.getJSONObject(r5);     // Catch: JSONException -> L23
        if (Intrinsics.c(r11, r7.optString("type")) == false) goto L20;
        JSONArray r8 = r7.optJSONArray(RemoteMessageConst.Notification.URL);     // Catch: JSONException -> L23
        if (r8 == null) goto L20;
        int r9 = r8.length();     // Catch: JSONException -> L23
        if (r9 <= 0) goto L20;
        int r10 = 0;
    L16:
        int r12 = r10 + 1;     // Catch: JSONException -> L23
        r1.add(r8.getString(r10));     // Catch: JSONException -> L23
        if (r12 >= r9) goto L20;
        r10 = r12;
    L20:
        if (r6 >= r3) goto L25;
        r5 = r6;
    L23:
        return null;
    L25:
        if (r1.isEmpty() == false) goto L28;
        return null;
    L28:
        return r1;
    L33:
        return null;
    }

    @Nullable
    public final JSONObject c() {
        return this.adContent;
    }

    @NotNull
    public final AdMetaInfo d() {
        return (AdMetaInfo) this.adMetaInfo$delegate.getValue();
    }

    public final void d(@Nullable String r1) {
        this.sf = r1;
    }

    @Nullable
    public final AdQualityControl e() {
        return this.adQualityControl;
    }

    public final void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.webVast = r2;
    }

    @Nullable
    public final String f() {
        return this.adType;
    }

    public final void f(@NotNull String r4) throws JSONException {
        Intrinsics.checkNotNullParameter(r4, "pubContent");
        if (Intrinsics.c("inmobiJson", this.markupType) == false) goto L8;
        JSONObject r1 = this.adContent;
        if (r1 == null) goto L12;
        r1.put("pubContent", new JSONObject(r4));
    L12:
        this.pubContent = r4;
        return;
    L8:
        JSONObject r2 = this.adContent;
        if (r2 == null) goto L12;
        r2.put("pubContent", r4);
        goto L12
    }

    @Nullable
    public final String h() {
        JSONObject r0 = this.contextData;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.optString("advertisedContent", null);
    }

    public final boolean i() {
        return this.allowAutoRedirection;
    }

    @Nullable
    public final Long j() {
        JSONObject r2 = this.adContent;     // Catch: JSONException -> L10
        if (r2 != null) goto L7;
    L12:
        return null;
    L7:
        if (r2.has("asPlcId") == false) goto L15;
        return Long.valueOf(r2.getLong("asPlcId"));
    L15:
        return null;
    L10:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        w5.a.a(new g2(e));
        goto L12
    }

    @Nullable
    public final JSONArray k() {
        return this.assetUrls;
    }

    @Nullable
    public final String l() {
        JSONObject r0 = this.adContent;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.optString("baseEventUrl", null);
    }

    @Nullable
    public final Long m() {
        JSONObject r0 = this.contextData;
        if (r0 != null) goto L6;
        return null;
    L6:
        return Long.valueOf(r0.optLong("bidderId"));
    }

    public final int n() {
        JSONObject r0 = this.contextData;
        if (r0 != null) goto L6;
        return -1;
    L6:
        return r0.optInt("casAdTypeId", -1);
    }

    @NotNull
    public final String o() {
        JSONObject r0 = this.adContent;
        if (r0 == null) goto L7;
        String r1 = r0.optString("creativeId");
        if (r1 == null) goto L7;
        return r1;
    L7:
        return "";
    }

    @Nullable
    public final String p() {
        JSONObject r0 = this.metaInfo;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.optString("creativeType", null);
    }

    @Nullable
    public final j0 q() {
        return this.features;
    }

    @NotNull
    public final String s() {
        return this.impressionId;
    }

    @NotNull
    public final String t() {
        JSONObject r0 = this.metaInfo;
        if (r0 == null) goto L13;
        JSONArray r1 = r0.optJSONArray("landingPageParams");
        this.landingPageParams = r1;
        if (r1 == null) goto L14;
        Object r2 = r1.opt(0);
        if ((r2 instanceof JSONObject) == false) goto L9;
        JSONObject r3 = (JSONObject) r2;
    L10:
        if (r3 == null) goto L15;
        String r4 = r3.optString("openMode", "DEFAULT");
        Intrinsics.checkNotNullExpressionValue(r4, "landingPageParamObject.o…                        )");
        return r4;
    L15:
        return "DEFAULT";
    L9:
        r3 = null;
        goto L10
    L14:
        return "DEFAULT";
    L13:
        return "DEFAULT";
    }

    @NotNull
    public final String u() {
        return this.markupType;
    }

    @NotNull
    public final String w() {
        JSONObject r0 = this.adContent;
        if (r0 == null) goto L7;
        String r1 = r0.optString("telemetryMetadataBlob");
        if (r1 == null) goto L7;
        return r1;
    L7:
        return "";
    }

    @NotNull
    public final String x() {
        return this.pubContent;
    }

    @NotNull
    public final Set<pb> y() {
        HashSet r1 = new HashSet();
        JSONArray r2 = this.assetUrls;     // Catch: JSONException -> L18
        if (r2 == null) goto L20;
        int r3 = r2.length();     // Catch: JSONException -> L18
        if (r3 <= 0) goto L20;
        int r5 = 0;
    L9:
        int r6 = r5 + 1;     // Catch: JSONException -> L18
        JSONObject r7 = new JSONObject(r2.getString(r5));     // Catch: JSONException -> L18
        byte r8 = (byte) r7.getInt("type");     // Catch: JSONException -> L18
        String r9 = r7.optString(RemoteMessageConst.Notification.URL);     // Catch: JSONException -> L18
        Intrinsics.checkNotNullExpressionValue(r9, RemoteMessageConst.Notification.URL);     // Catch: JSONException -> L18
        if (r9.length() <= 0) goto L12;
        boolean r10 = true;
    L13:
        if (r10 == false) goto L15;
        r1.add(new pb(r8, r9));     // Catch: JSONException -> L18
    L15:
        if (r6 >= r3) goto L20;
        r5 = r6;
        goto L9
    L12:
        r10 = false;
    L20:
        return r1;
    L18:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        w5.a.a(new g2(e));
        goto L20
    }

    @Nullable
    public final Map<String, String> z() {
        JSONObject r1 = this.adContent;     // Catch: JSONException -> L10
        if (r1 != null) goto L6;
        JSONObject r2 = null;
    L7:
        if (r2 == null) goto L12;
        return Companion.a(r2);
    L12:
        return null;
    L6:
        r2 = r1.getJSONObject("pubContent");     // Catch: JSONException -> L10
    L10:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("e", "TAG");
        w5.a.a(new g2(e));
        goto L12
    }
}
