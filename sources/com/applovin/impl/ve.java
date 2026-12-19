package com.applovin.impl;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.AdSize;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class ve {
    private static final TreeMap a = null;
    private static final List b = null;
    private static JSONArray c;
    private static final Object d = null;
    private static final Map e = null;

    static {
        d = new Object();
        e = Collections.synchronizedMap(new HashMap(1));
        TreeMap r0 = new TreeMap();
        a = r0;
        r0.put("com.applovin.mediation.adapters.AmazonAdMarketplaceMediationAdapter", "Amazon Publisher Services");
        r0.put("com.applovin.mediation.adapters.AppLovinMediationAdapter", "AppLovin");
        r0.put("com.applovin.mediation.adapters.BidMachineMediationAdapter", "BidMachine");
        r0.put("com.applovin.mediation.adapters.BigoAdsMediationAdapter", "Bigo Ads");
        r0.put("com.applovin.mediation.adapters.ByteDanceMediationAdapter", "Pangle");
        r0.put("com.applovin.mediation.adapters.ChartboostMediationAdapter", "Chartboost");
        r0.put("com.applovin.mediation.adapters.CSJMediationAdapter", "CSJ");
        r0.put("com.applovin.mediation.adapters.DataseatMediationAdapter", "Dataseat");
        r0.put("com.applovin.mediation.adapters.FacebookMediationAdapter", "Facebook");
        r0.put("com.applovin.mediation.adapters.GoogleMediationAdapter", "AdMob");
        r0.put("com.applovin.mediation.adapters.GoogleAdManagerMediationAdapter", "Google Ad Manager");
        r0.put("com.applovin.mediation.adapters.HyprMXMediationAdapter", "HyprMX");
        r0.put("com.applovin.mediation.adapters.InMobiMediationAdapter", "InMobi");
        r0.put("com.applovin.mediation.adapters.InneractiveMediationAdapter", "Fyber");
        r0.put("com.applovin.mediation.adapters.IronSourceMediationAdapter", "ironSource");
        r0.put("com.applovin.mediation.adapters.LineMediationAdapter", "LINE");
        r0.put("com.applovin.mediation.adapters.MaioMediationAdapter", "Maio");
        r0.put("com.applovin.mediation.adapters.MintegralMediationAdapter", "Mintegral");
        r0.put("com.applovin.mediation.adapters.MobileFuseMediationAdapter", "MobileFuse");
        r0.put("com.applovin.mediation.adapters.MolocoMediationAdapter", "Moloco");
        r0.put("com.applovin.mediation.adapters.MyTargetMediationAdapter", "myTarget");
        r0.put("com.applovin.mediation.adapters.NimbusMediationAdapter", "Nimbus");
        r0.put("com.applovin.mediation.adapters.OguryMediationAdapter", "Ogury");
        r0.put("com.applovin.mediation.adapters.OguryPresageMediationAdapter", "Ogury Presage");
        r0.put("com.applovin.mediation.adapters.PangleMediationAdapter", "Pangle");
        r0.put("com.applovin.mediation.adapters.SayGamesMediationAdapter", "SayGames");
        r0.put("com.applovin.mediation.adapters.SmaatoMediationAdapter", "Smaato");
        r0.put("com.applovin.mediation.adapters.TencentMediationAdapter", "Tencent");
        r0.put("com.applovin.mediation.adapters.TaboolaMediationAdapter", "Taboola");
        r0.put("com.applovin.mediation.adapters.UnityAdsMediationAdapter", "Unity Ads");
        r0.put("com.applovin.mediation.adapters.VerveMediationAdapter", "Verve");
        r0.put("com.applovin.mediation.adapters.VungleMediationAdapter", "Vungle");
        r0.put("com.applovin.mediation.adapters.YandexMediationAdapter", "Yandex");
        r0.put("com.applovin.mediation.adapters.AdColonyMediationAdapter", "AdColony");
        r0.put("com.applovin.mediation.adapters.AmazonMediationAdapter", "Amazon");
        r0.put("com.applovin.mediation.adapters.AmazonPublisherServicesMediationAdapter", "Amazon Publisher Services");
        r0.put("com.applovin.mediation.adapters.CriteoMediationAdapter", "Criteo");
        r0.put("com.applovin.mediation.adapters.NendMediationAdapter", "Nend");
        r0.put("com.applovin.mediation.adapters.SnapMediationAdapter", "Snap");
        r0.put("com.applovin.mediation.adapters.TapjoyMediationAdapter", "Tapjoy");
        r0.put("com.applovin.mediation.adapters.VerizonAdsMediationAdapter", "Verizon");
        r0.put("com.applovin.mediation.adapters.YahooMediationAdapter", "Yahoo");
        b = new ArrayList(r0.keySet());
    }

    public static MaxAdapter a(String r7, com.applovin.impl.sdk.k r8) {
        if (TextUtils.isEmpty(r7) == false) goto L22;
        r8.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        r8.L().b("AppLovinSdk", "Failed to create adapter instance. No class name provided");
    L7:
        return null;
    L22:
        Class<?> r1 = Class.forName(r7);     // Catch: Throwable -> L16 ClassNotFoundException -> L21
        if (MaxAdapter.class.isAssignableFrom(r1) == true) goto L11;
        r8.L();     // Catch: Throwable -> L16 ClassNotFoundException -> L21
        if (com.applovin.impl.sdk.t.a() == false) goto L20;
        r8.L().b("AppLovinSdk", r7 + " error: not an instance of '" + MaxAdapter.class.getName() + "'.");     // Catch: Throwable -> L16 ClassNotFoundException -> L21
        goto L20
    L11:
        return (MaxAdapter) r1.getConstructor(new Class[]{AppLovinSdk.class}).newInstance(new Object[]{r8.v0()});
    L16:
        th = move-exception;
        r8.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L20;
        r8.L().a("AppLovinSdk", "Failed to load: " + r7, th);
    L20:
        return null;
    }

    public static AppLovinSdkUtils.Size a(int r9, MaxAdFormat r10, Context r11) {
        if (r9 < 0) goto L11;
    L4:
        Map r0 = e;     // Catch: Throwable -> L9
        AppLovinSdkUtils.Size r1 = (AppLovinSdkUtils.Size) r0.get(Integer.valueOf(r9));     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        return r1;
    L7:
        AdSize r2 = AdSize.BANNER;     // Catch: Throwable -> L9
        Method r3 = AdSize.class.getMethod("getCurrentOrientationAnchoredAdaptiveBannerAdSize", new Class[]{Context.class, Integer.TYPE});     // Catch: Throwable -> L9
        Method r4 = AdSize.class.getMethod("getWidth", new Class[0]);     // Catch: Throwable -> L9
        Method r5 = AdSize.class.getMethod("getHeight", new Class[0]);     // Catch: Throwable -> L9
        Object r12 = r3.invoke(null, new Object[]{r11, Integer.valueOf(r9)});     // Catch: Throwable -> L9
        AppLovinSdkUtils.Size r6 = new AppLovinSdkUtils.Size(((Integer) r4.invoke(r12, new Object[0])).intValue(), ((Integer) r5.invoke(r12, new Object[0])).intValue());     // Catch: Throwable -> L9
        r0.put(Integer.valueOf(r9), r6);     // Catch: Throwable -> L9
        return r6;
    L10:
        return r10.getSize();
    L11:
        r9 = AppLovinSdkUtils.pxToDp(r11, x3.a(r11).x);     // Catch: Throwable -> L9
        goto L4
    }

    public static String a(MaxAdapter r3) {
        return StringUtils.emptyIfNull(r3.getSdkVersion());
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("MediationUtils", "Failed to retrieve SDK version for adapter: " + r3, th);
        return "";
    }

    public static JSONArray a(com.applovin.impl.sdk.k r6) {
        if (c == null) goto L6;
        b(r6);
        return c;
    L6:
        c = new JSONArray();
        Iterator r0 = b.iterator();
    L8:
        if (r0.hasNext() == false) goto L22;
        String r1 = (String) r0.next();
        MaxAdapter r2 = a(r1, r6);
        if (r2 == null) goto L8;
        JSONObject r3 = new JSONObject();
        r3.put("name", a.get(r1));     // Catch: Throwable -> L23
        r3.put("class", r1);     // Catch: Throwable -> L23
        r3.put(HianalyticsBaseData.SDK_VERSION, a(r2));     // Catch: Throwable -> L23
        r3.put("version", r2.getAdapterVersion());     // Catch: Throwable -> L23
    L13:
        Object r4 = d;
        monitor-enter(r4);
        c.put(r3);     // Catch: Throwable -> L18
        monitor-exit(r4);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L22:
        return c;
    }

    public static boolean a(Object r1) {
        if ((r1 instanceof be) == true) goto L5;
    L7:
        return false;
    L5:
        if ("APPLOVIN".equals(((be) r1).k()) == false) goto L7;
        return true;
    }

    public static boolean a(JSONObject r2, String r3, com.applovin.impl.sdk.k r4) {
        if (JsonUtils.containsJSONObjectContainingInt(r2.optJSONArray("no_fill_reason"), 1035, "code") == false) goto L6;
        String r5 = "invalid_or_disabled_ad_unit_id" + r3;
        r4.B().a(com.applovin.impl.sdk.o.b.l, "invalid_or_disabled_ad_unit_id", CollectionUtils.hashMap("ad_unit_id", r3), r5);
        return true;
    L6:
        return false;
    }

    public static JSONObject b(String r4, com.applovin.impl.sdk.k r5) {
        JSONArray r6 = a(r5);
        int r0 = 0;
    L4:
        if (r0 >= r6.length()) goto L11;
        JSONObject r1 = JsonUtils.getJSONObject(r6, r0, null);
        if (r1 == null) goto L10;
        if (r4.equals(JsonUtils.getString(r1, "class", null)) == false) goto L10;
        return r1;
    L10:
        r0 = r0 + 1;
        goto L4
    L11:
        return null;
    }

    private static void b(com.applovin.impl.sdk.k r5) {
        int r0 = 0;
    L4:
        if (r0 >= c.length()) goto L22;
        JSONObject r1 = JsonUtils.getJSONObject(c, r0, null);
        String r2 = JsonUtils.getString(r1, "class", "");
        if (StringUtils.isValidString(JsonUtils.getString(r1, HianalyticsBaseData.SDK_VERSION, "")) == true) goto L21;
        MaxAdapter r3 = a(r2, r5);
        if (r3 == null) goto L21;
        String r4 = a(r3);
        if (StringUtils.isValidString(r4) == false) goto L21;
        Object r6 = d;
        monitor-enter(r6);
        JsonUtils.putString(r1, HianalyticsBaseData.SDK_VERSION, r4);     // Catch: Throwable -> L18
        monitor-exit(r6);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L21:
        r0 = r0 + 1;
        goto L4
    }

    public static boolean b(Object r1) {
        if ((r1 instanceof com.applovin.impl.sdk.ad.b) == true) goto L5;
    L7:
        return false;
    L5:
        if (StringUtils.isValidString(((com.applovin.impl.sdk.ad.b) r1).H()) == false) goto L7;
        return true;
    }
}
