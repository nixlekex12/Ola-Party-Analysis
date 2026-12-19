package com.tradplus.ads.pushcenter.utils;

import android.content.Context;
import android.text.TextUtils;
import com.tradplus.ads.base.util.ACache;
import com.tradplus.ads.base.util.TradPlusDataConstants;
import com.tradplus.ads.pushcenter.event.request.EventShowEndRequest;

/* JADX INFO: loaded from: classes4.dex */
public class RequestUtils {
    private static RequestUtils instance;
    private final String EVURL;

    public RequestUtils() {
        this.EVURL = "ev_url";
    }

    public static RequestUtils getInstance() {
        if (instance != null) goto L6;
        instance = new RequestUtils();
    L6:
        return instance;
    }

    public long countRuntime(long r4) {
        long r0 = System.currentTimeMillis() - r4;
        if (r0 <= 0) goto L6;
        return r0;
    L6:
        return 0;
    }

    public String getCustomAs(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return "";
    L6:
        if (r3.equals("1") == false) goto L10;
        return "audience-network";
    L10:
        if (r3.equals("2") == false) goto L14;
        return "admob";
    L14:
        if (r3.equals("3") == false) goto L18;
        return "mopub";
    L18:
        if (r3.equals("4") == false) goto L22;
        return "adcolony";
    L22:
        if (r3.equals("5") == false) goto L26;
        return "unityads";
    L26:
        if (r3.equals("6") == false) goto L30;
        return "tapjoy";
    L30:
        if (r3.equals("7") == false) goto L34;
        return "vungle";
    L34:
        if (r3.equals("9") == false) goto L38;
        return "applovin";
    L38:
        if (r3.equals("10") == false) goto L42;
        return "ironsource";
    L42:
        if (r3.equals("15") == false) goto L46;
        return "Chartboost";
    L46:
        if (r3.equals("16") == false) goto L50;
        return "Tencent Ads";
    L50:
        if (r3.equals("17") == false) goto L54;
        return "Pangle(cn)";
    L54:
        if (r3.equals("18") == false) goto L58;
        return "Mintegral";
    L58:
        if (r3.equals("19") == false) goto L62;
        return "Pangle";
    L62:
        if (r3.equals("20") == false) goto L66;
        return "Kuaishou Ads";
    L66:
        if (r3.equals("21") == false) goto L70;
        return "Sigmob";
    L70:
        if (r3.equals("22") == false) goto L74;
        return "JSTag";
    L74:
        if (r3.equals("23") == false) goto L78;
        return "Inmobi";
    L78:
        if (r3.equals("24") == false) goto L82;
        return "fyber";
    L82:
        if (r3.equals("25") == false) goto L86;
        return "Youdao";
    L86:
        if (r3.equals("26") == false) goto L90;
        return "DisplayIO JSTag";
    L90:
        if (r3.equals("27") == false) goto L94;
        return "Cross Promotion";
    L94:
        if (r3.equals("28") == false) goto L98;
        return "Start.io";
    L98:
        if (r3.equals("30") == false) goto L102;
        return "Helium";
    L102:
        if (r3.equals("31") == false) goto L106;
        return "Maio";
    L106:
        if (r3.equals("32") == false) goto L110;
        return "Criteo";
    L110:
        if (r3.equals("33") == false) goto L114;
        return "Mytarget";
    L114:
        if (r3.equals("34") == false) goto L118;
        return "Ogury";
    L118:
        if (r3.equals("35") == false) goto L122;
        return "juliang";
    L122:
        if (r3.equals("36") == false) goto L126;
        return "appnext";
    L126:
        if (r3.equals("37") == false) goto L130;
        return "Kidoz";
    L130:
        if (r3.equals("38") == false) goto L134;
        return "Smaato";
    L134:
        if (r3.equals("40") == false) goto L138;
        return "Adx";
    L138:
        if (r3.equals("41") == false) goto L142;
        return "HuaWei";
    L142:
        if (r3.equals("43") == false) goto L146;
        return "Baidu Union";
    L146:
        if (r3.equals("44") == false) goto L150;
        return "Klevin";
    L150:
        if (r3.equals("45") == false) goto L154;
        return "a4g";
    L154:
        if (r3.equals("46") == false) goto L158;
        return "Mimo";
    L158:
        if (r3.equals("47") == false) goto L162;
        return "SuperAwesome";
    L162:
        if (r3.equals("48") == false) goto L166;
        return "Google Ad Manager";
    L166:
        if (r3.equals("49") == false) goto L170;
        return "GM";
    L170:
        if (r3.equals("50") == false) goto L174;
        return "Yandex";
    L174:
        if (r3.equals("51") == false) goto L178;
        return "UnKnown";
    L178:
        if (r3.equals("53") == false) goto L182;
        return "Verve";
    L182:
        if (r3.equals("56") == false) goto L186;
        return "Reklamup";
    L186:
        if (r3.equals("57") == false) goto L190;
        return "Bigo";
    L190:
        if (r3.equals("60") == false) goto L193;
        return "ONEMOB";
    L193:
        return "";
    }

    public String getEV(Context r2, int r3) {
        if (ACache.get(r2, r3) != null) goto L7;
        return "";
    L7:
        return ACache.get(r2, r3).getAsString("ev_url");
    }

    public String getNetWorkStatus(int r2) {
        if (r2 == 408) goto L6;
        return "2";
    L6:
        return "3";
    }

    public EventShowEndRequest getTrackMessage(Context r4, String r5) {
        int r0 = TradPlusDataConstants.TRACKTYPE;
        if (ACache.get(r4, r0) != null) goto L5;
        return null;
    L5:
        Object r6 = ACache.get(r4, r0).getAsObject(r5);
        if (r6 != null) goto L8;
        return null;
    L8:
        return (EventShowEndRequest) r6;
    }

    public String getTrackUrls(Context r3) {
        int r0 = TradPlusDataConstants.TRACKTYPE;
        if (ACache.get(r3, r0) != null) goto L7;
        return null;
    L7:
        return ACache.get(r3, r0).getAsString("ev_track");
    }

    public void setEV(Context r2, String r3, int r4) {
        if (ACache.get(r2, r4) != null) goto L5;
        return;
    L5:
        ACache.get(r2, r4).put("ev_url", r3);
    }
}
