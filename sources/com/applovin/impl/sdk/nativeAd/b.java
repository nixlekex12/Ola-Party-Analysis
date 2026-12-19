package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.bn;
import com.applovin.impl.bq;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sm;
import com.applovin.impl.xl;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b extends xl implements a.InterfaceC0140a, AppLovinAdLoadListener {
    private final List A;
    private final List B;
    private final JSONObject h;
    private final JSONObject i;
    private final AppLovinNativeAdLoadListener j;
    private String k;
    private String l;
    private String m;
    private Double n;
    private String o;
    private Uri p;
    private Uri q;
    private bq r;
    private Uri s;
    private Uri t;
    private Uri u;
    private Uri v;
    private final List w;
    private final List x;
    private final List y;
    private final List z;

    public b(JSONObject r2, JSONObject r3, AppLovinNativeAdLoadListener r4, k r5) {
        super("TaskRenderNativeAd", r5);
        this.k = "";
        this.l = "";
        this.m = "";
        this.n = null;
        this.o = "";
        this.p = null;
        this.q = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.h = r2;
        this.i = r3;
        this.j = r4;
    }

    private void a(JSONObject r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        String r0 = JsonUtils.getString(r6, RemoteMessageConst.Notification.URL, null);
        if (StringUtils.isValidString(r0) == false) goto L9;
        this.u = Uri.parse(r0);
        if (t.a() == false) goto L9;
        this.c.a(this.b, "Processed click destination URL: " + this.u);
    L9:
        String r1 = JsonUtils.getString(r6, "fallback", null);
        if (StringUtils.isValidString(r1) == false) goto L14;
        this.v = Uri.parse(r1);
        if (t.a() == false) goto L14;
        this.c.a(this.b, "Processed click destination backup URL: " + this.v);
    L14:
        JSONArray r7 = JsonUtils.getJSONArray(r6, "clicktrackers", null);
        if (r7 == null) goto L27;
        this.w.addAll(JsonUtils.toList(r7));     // Catch: Throwable -> L20
        if (t.a() == false) goto L28;
        this.c.a(this.b, "Processed click tracking URLs: " + this.w);     // Catch: Throwable -> L20
        return;
    L28:
        return;
    L20:
        th = move-exception;
        if (t.a() == false) goto L29;
        this.c.a(this.b, "Failed to render click tracking URLs", th);
        return;
    L29:
        return;
    }

    private /* synthetic */ void b(AppLovinNativeAdImpl r4) {
        if (t.a() == false) goto L17;
        this.c.a(this.b, "Preparing native ad view components...");
    L17:
        r4.setUpNativeAdViewComponents();     // Catch: Throwable -> L11
        if (t.a() == false) goto L9;
        this.c.a(this.b, "Successfully prepared native ad view components");
    L9:
        r4.getAdEventTracker().h();
        this.j.onNativeAdLoaded(r4);
        return;
    L11:
        th = move-exception;
        if (t.a() == false) goto L15;
        this.c.a(this.b, "Failed to prepare native ad view components", th);
    L15:
        b(th.getMessage());
        this.a.B().a(this.b, "prepareNativeComponents", th);
    }

    private void b(String r3) {
        AppLovinError r0 = new AppLovinError(-6, r3);
        this.j.onNativeAdLoadFailed(r0);
    }

    private void c(final AppLovinNativeAdImpl r2) {
        AppLovinSdkUtils.runOnUiThread(new i(this, r2));
    }

    private void e() {
        AppLovinNativeAdImpl r0 = new AppLovinNativeAdImpl.Builder(JsonUtils.shallowCopy(this.h), JsonUtils.shallowCopy(this.i), this.a).setTitle(this.k).setAdvertiser(this.l).setBody(this.m).setCallToAction(this.o).setStarRating(this.n).setIconUri(this.p).setMainImageUri(this.q).setPrivacyIconUri(this.s).setVastAd(this.r).setPrivacyDestinationUri(this.t).setClickDestinationUri(this.u).setClickDestinationBackupUri(this.v).setClickTrackingUrls(this.w).setJsTrackers(this.x).setImpressionRequests(this.y).setViewableMRC50Requests(this.z).setViewableMRC100Requests(this.A).setViewableVideo50Requests(this.B).build();
        r0.getAdEventTracker().e();
        if (t.a() == false) goto L5;
        this.c.a(this.b, "Starting cache task for type: " + r0.getType() + "...");
    L5:
        this.a.l0().a(new a(r0, this.a, this), sm.b.a);
    }

    public static /* synthetic */ void e(b r0, AppLovinNativeAdImpl r1) {
        r0.b(r1);
    }

    @Override // com.applovin.impl.sdk.nativeAd.a.InterfaceC0140a
    public void a(AppLovinNativeAdImpl r4) {
        if (t.a() == false) goto L5;
        this.c.a(this.b, "Successfully cached and loaded ad");
    L5:
        c(r4);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd r4) {
        if (t.a() == false) goto L5;
        this.c.a(this.b, "VAST ad rendered successfully");
    L5:
        this.r = (bq) r4;
        e();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int r3) {
        if (t.a() == false) goto L5;
        this.c.b(this.b, "VAST ad failed to render");
    L5:
        e();
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // java.lang.Runnable
    public void run() {
        ?? r3 = 0;
        String r1 = JsonUtils.getString(this.h, "privacy_icon_url", null);
        if (URLUtil.isValidUrl(r1) == false) goto L5;
        this.s = Uri.parse(r1);
    L5:
        String r2 = JsonUtils.getString(this.h, "privacy_url", null);
        if (URLUtil.isValidUrl(r2) == false) goto L8;
        this.t = Uri.parse(r2);
    L8:
        JSONObject r4 = JsonUtils.getJSONObject(this.h, "ortb_response", null);
        if (r4 == null) goto L213;
        if (r4.length() == 0) goto L213;
        String r5 = JsonUtils.getString(r4, "version", null);
        JSONObject r6 = JsonUtils.getJSONObject(r4, "value", null);
        if (t.a() == false) goto L16;
        this.c.a(this.b, "Rendering native ad for oRTB version: " + r5);
    L16:
        JSONObject r7 = JsonUtils.getJSONObject(r6, "native", r6);
        a(JsonUtils.getJSONObject(r7, "link", null));
        JSONArray r8 = JsonUtils.getJSONArray(r7, "assets", null);
        if (r8 == null) goto L207;
        if (r8.length() == 0) goto L207;
        String r9 = "";
        int r10 = 0;
    L23:
        if (r10 >= r8.length()) goto L125;
        JSONObject r11 = JsonUtils.getJSONObject(r8, r10, r3);
        if (r11.has("title") == false) goto L30;
        this.k = JsonUtils.getString(JsonUtils.getJSONObject(r11, "title", r3), "text", r3);
        if (t.a() == false) goto L124;
        this.c.a(this.b, "Processed title: " + this.k);
    L124:
        r10 = r10 + 1;
        r3 = 0;
        goto L23
    L30:
        if (r11.has("link") == false) goto L33;
        a(JsonUtils.getJSONObject(r11, "link", r3));
        goto L124
    L33:
        if (r11.has("img") == false) goto L69;
        int r13 = JsonUtils.getInt(r11, "id", -1);
        JSONObject r12 = JsonUtils.getJSONObject(r11, "img", r3);
        int r14 = JsonUtils.getInt(r12, "type", -1);
        String r15 = JsonUtils.getString(r12, RemoteMessageConst.Notification.URL, r3);
        if (r14 == 1) goto L63;
        if (3 == r13) goto L63;
        if (r14 != 3) goto L40;
    L60:
        this.q = Uri.parse(r15);
        if (t.a() == false) goto L124;
        t r16 = this.c;
        String r17 = this.b;
        StringBuilder r18 = new StringBuilder();
        r18.append("Processed main image URL: ");
        Object r19 = this.q;
    L66:
        r18.append(r19);
    L67:
        r16.a(r17, r18.toString());
        goto L124
    L40:
        if (2 == r13) goto L60;
        if (t.a() == false) goto L45;
        this.c.k(this.b, "Unrecognized image: " + r11);
    L45:
        int r20 = JsonUtils.getInt(r12, "w", -1);
        int r21 = JsonUtils.getInt(r12, "h", -1);
        if (r20 <= 0) goto L57;
        if (r21 <= 0) goto L57;
        double r110 = r20 / r21;
        boolean r111 = t.a();
        if (r110 <= 1.0d) goto L53;
        if (r111 == false) goto L52;
        this.c.a(this.b, "Inferring main image from " + r20 + "x" + r21 + "...");
    L52:
        this.q = Uri.parse(r15);
        goto L124
    L53:
        if (r111 == false) goto L55;
        this.c.a(this.b, "Inferring icon image from " + r20 + "x" + r21 + "...");
    L55:
        this.p = Uri.parse(r15);
    L57:
        if (t.a() == false) goto L124;
        t r22 = this.c;
        String r23 = this.b;
        String r24 = "Skipping...";
    L59:
        r22.k(r23, r24);
    L63:
        this.p = Uri.parse(r15);
        if (t.a() == false) goto L124;
        r16 = this.c;
        r17 = this.b;
        r18 = new StringBuilder();
        r18.append("Processed icon URL: ");
        r19 = this.p;
        goto L66
    L69:
        if (r11.has("video") == false) goto L80;
        String r25 = JsonUtils.getString(JsonUtils.getJSONObject(r11, "video", null), "vasttag", null);
        if (StringUtils.isValidString(r25) == false) goto L76;
        if (t.a() == false) goto L78;
        this.c.a(this.b, "Processed VAST video");
    L78:
        r9 = r25;
        goto L124
    L76:
        if (t.a() == false) goto L78;
        this.c.k(this.b, "Ignoring invalid \"vasttag\" for video: " + r11);
        goto L78
    L80:
        if (r11.has(RemoteMessageConst.DATA) == false) goto L122;
        int r26 = JsonUtils.getInt(r11, "id", -1);
        JSONObject r27 = JsonUtils.getJSONObject(r11, RemoteMessageConst.DATA, null);
        int r112 = JsonUtils.getInt(r27, "type", -1);
        String r28 = JsonUtils.getString(r27, "value", null);
        if (r112 != 1) goto L84;
    L117:
        this.l = r28;
        if (t.a() == false) goto L124;
        r16 = this.c;
        r17 = this.b;
        r18 = new StringBuilder();
        r18.append("Processed advertiser: ");
        String r113 = this.l;
    L120:
        r18.append(r113);
        goto L67
    L84:
        if (r26 == 8) goto L117;
        if (r112 != 2) goto L89;
    L114:
        this.m = r28;
        if (t.a() == false) goto L124;
        r16 = this.c;
        r17 = this.b;
        r18 = new StringBuilder();
        r18.append("Processed body: ");
        r113 = this.m;
        goto L120
    L89:
        if (r26 == 4) goto L114;
        if (r112 != 12) goto L94;
    L111:
        this.o = r28;
        if (t.a() == false) goto L124;
        r16 = this.c;
        r17 = this.b;
        r18 = new StringBuilder();
        r18.append("Processed cta: ");
        r113 = this.o;
        goto L120
    L94:
        if (r26 == 5) goto L111;
        if (r112 != 3) goto L98;
    L103:
        double r114 = zp.a(r28, -1.0d);
        if (r114 == (-1.0d)) goto L106;
        this.n = Double.valueOf(r114);
        if (t.a() == false) goto L124;
        r16 = this.c;
        r17 = this.b;
        r18 = new StringBuilder();
        r18.append("Processed star rating: ");
        r19 = this.n;
        goto L66
    L106:
        if (t.a() == false) goto L124;
        this.c.a(this.b, "Received invalid star rating: " + r28);
        goto L124
    L98:
        if (r26 == 6) goto L103;
        if (t.a() == false) goto L124;
        r22 = this.c;
        r23 = this.b;
        r24 = "Skipping unsupported data: " + r11;
        goto L59
    L122:
        if (t.a() == false) goto L124;
        this.c.b(this.b, "Unsupported asset object: " + r11);
        goto L124
    L125:
        String r29 = JsonUtils.getString(r7, "jstracker", null);
        if (StringUtils.isValidString(r29) == false) goto L130;
        this.x.add(r29);
        if (t.a() == false) goto L130;
        this.c.a(this.b, "Processed jstracker: " + r29);
    L130:
        Object r30 = null;
        JSONArray r31 = JsonUtils.getJSONArray(r7, "imptrackers", null);
        if (r31 == null) goto L145;
        int r32 = 0;
    L134:
        if (r32 >= r31.length()) goto L145;
        Object r33 = JsonUtils.getObjectAtIndex(r31, r32, r30);
        if ((r33 instanceof String) == false) goto L144;
        String r34 = (String) r33;
        if (TextUtils.isEmpty(r34) == true) goto L144;
        this.y.add(new com.applovin.impl.sdk.network.e.a(this.a).f(r34).i(false).g(false).b());
        if (t.a() == false) goto L144;
        this.c.a(this.b, "Processed imptracker URL: " + r34);
    L144:
        r32 = r32 + 1;
        r30 = null;
    L145:
        ?? r35 = 0;
        JSONArray r36 = JsonUtils.getJSONArray(r7, "eventtrackers", null);
        if (r36 == null) goto L199;
        int r37 = 0;
    L149:
        if (r37 >= r36.length()) goto L199;
        JSONObject r38 = JsonUtils.getJSONObject(r36, r37, r35);
        int r39 = JsonUtils.getInt(r38, "event", -1);
        int r40 = JsonUtils.getInt(r38, "method", -1);
        String r41 = JsonUtils.getString(r38, RemoteMessageConst.Notification.URL, r35);
        if (TextUtils.isEmpty(r41) == false) goto L155;
    L197:
        r37 = r37 + 1;
        r35 = 0;
        goto L149
    L155:
        if (r40 == 1) goto L160;
        if (r40 == 2) goto L160;
        if (t.a() == false) goto L197;
        this.c.b(this.b, "Unsupported method for event tracker: " + r38);
    L160:
        if (r40 == 2) goto L162;
    L164:
        com.applovin.impl.sdk.network.e.a r42 = new com.applovin.impl.sdk.network.e.a(this.a).f(r41).i(false).g(false);
        if (r40 != 2) goto L167;
        boolean r43 = true;
    L168:
        com.applovin.impl.sdk.network.e r44 = r42.h(r43).b();
        if (r39 != 1) goto L175;
        this.y.add(r44);
        if (t.a() == false) goto L197;
        this.c.a(this.b, "Processed impression URL: " + r41);
        goto L197
    L175:
        if (r39 != 2) goto L180;
        this.z.add(r44);
        if (t.a() == false) goto L197;
        t r45 = this.c;
        String r46 = this.b;
        StringBuilder r47 = new StringBuilder();
        String r115 = "Processed viewable MRC50 URL: ";
    L179:
        r47.append(r115);
        r47.append(r41);
        r45.a(r46, r47.toString());
        goto L197
    L180:
        if (r39 != 3) goto L185;
        this.A.add(r44);
        if (t.a() == false) goto L197;
        r45 = this.c;
        r46 = this.b;
        r47 = new StringBuilder();
        r115 = "Processed viewable MRC100 URL: ";
        goto L179
    L185:
        if (r39 != 4) goto L190;
        this.B.add(r44);
        if (t.a() == false) goto L197;
        this.c.a(this.b, "Processed viewable video 50 URL: " + r41);
        goto L197
    L190:
        if (r39 != 555) goto L195;
        if (t.a() == false) goto L197;
        this.c.a(this.b, "Ignoring processing of OMID URL: " + r41);
        goto L197
    L195:
        if (t.a() == false) goto L197;
        this.c.b(this.b, "Unsupported event tracker: " + r38);
        goto L197
    L167:
        r43 = false;
        goto L168
    L162:
        if (r41.startsWith("<script") == false) goto L164;
        this.x.add(r41);
    L199:
        if (StringUtils.isValidString(r9) == true) goto L201;
        e();
        return;
    L201:
        if (t.a() == false) goto L203;
        this.c.a(this.b, "Processing VAST video...");
    L203:
        this.a.l0().a(bn.a(r9, JsonUtils.shallowCopy(this.h), JsonUtils.shallowCopy(this.i), this, this.a));
        return;
    L207:
        if (t.a() == false) goto L209;
        this.c.b(this.b, "Unable to retrieve assets - failing ad load: " + this.h);
    L209:
        String r48 = "Unable to retrieve assets";
    L210:
        b(r48);
        return;
    L213:
        if (t.a() == false) goto L215;
        this.c.b(this.b, "No oRtb response provided: " + this.h);
    L215:
        r48 = "No oRtb response provided";
        goto L210
    }
}
