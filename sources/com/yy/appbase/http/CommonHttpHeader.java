package com.yy.appbase.http;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.tags.IgnorePCIDTag;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.u;
import com.yy.hiyo.proto.RPCManagerWrapper;
import com.yy.hiyo.proto.o;
import com.yy.mobile.http.BaseNetwork;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class CommonHttpHeader {
    private static String apkABI = null;
    private static String appVer = null;
    private static volatile String authToken = "";
    private static String deviceId;
    private static String deviceType;
    private static String encodeChannelId;
    private static volatile boolean hasLoginedBefore;
    private static String lang;
    private static final ConcurrentHashMap<String, String> mHeader = null;
    private static final Map<String, String> mRevenueHeader = null;
    private static String netTye;
    private static String osType;
    private static String osVer;
    private static volatile boolean sHeadersInited;
    private static String sdkVer;

    static {
        mHeader = new ConcurrentHashMap();
        mRevenueHeader = new HashMap(10);
        sHeadersInited = false;
        RPCManagerWrapper.t0(new AnonymousClass1());
        encodeChannelId = null;
    }

    public CommonHttpHeader() {
    }

    static /* synthetic */ void access$000() {
        ensureHeadersInited();
    }

    static /* synthetic */ ConcurrentHashMap access$100() {
        return mHeader;
    }

    static /* synthetic */ String access$200() {
        return deviceType;
    }

    static /* synthetic */ String access$300() {
        return appVer;
    }

    static /* synthetic */ String access$400() {
        return osVer;
    }

    static /* synthetic */ String access$500() {
        return lang;
    }

    static /* synthetic */ String access$600() {
        return deviceId;
    }

    public static boolean checkHttpHeaderUpdate(String r5, String r6, Object r7, Map<String, String> r8, List<String> r9, String r10, int r11) {
        ensureHeadersInited();
        if (r11 != BizScenc.WEB.group()) goto L5;
    L26:
        boolean r0 = true;
        if (isThirdHost(r6) == false) goto L30;
        r9.add("X-Auth-Token");
    L37:
        if (r11 != BizScenc.IMAGELOADER.group()) goto L40;
        r9.add("X-Auth-Token");
        r0 = false;
    L40:
        if ((r7 instanceof BaseNetwork.b) == false) goto L46;
        if (r5.startsWith("http://") == true) goto L51;
    L44:
        r0 = false;
    L58:
        if (r11 == BizScenc.HTTP_RPC.group()) goto L66;
        if (r11 == BizScenc.HTTP_SERVICE.group()) goto L66;
        if (r11 == BizScenc.UDB.group()) goto L66;
        if (r11 == BizScenc.NORMAL_LOGIN.group()) goto L66;
    L78:
        if (com.yy.base.g.f == false) goto L80;
        m.l("CommonHttpHeader", "request not add pcid, url: " + r5, new Object[0]);
    L80:
        return r0;
    L66:
        if ((r7 instanceof IgnorePCIDTag) == true) goto L78;
        long r12 = -1;
        if (com.yy.base.g.f == false) goto L71;
        r12 = System.currentTimeMillis();
    L71:
        if (com.yy.base.g.f == false) goto L73;
        m.l("CommonHttpHeader", "start get pcid time " + r12 + " url " + r5 + "", new Object[0]);
    L73:
        String r13 = o.a();
        if (p1.G(r13) == false) goto L76;
        r8.put("X-Pcid", r13);
    L76:
        r8.put("seqid", RPCManagerWrapper.d0() + "");
    L51:
        r9.add("X-Auth-Token");
        goto L44
    L46:
        if (r5.startsWith("http://") == false) goto L53;
        if (r5.endsWith(".pkg") == true) goto L51;
        if (r5.endsWith(".patch") == true) goto L51;
    L53:
        if (com.yy.base.utils.g.e() == false) goto L58;
        if (r5.startsWith("http://project.sysop.duowan.com") == false) goto L58;
    L30:
        if (d1.g("key_removetoken_by_host", false) == false) goto L37;
        if (isOurHost(r6) == true) goto L37;
        r9.add("X-Auth-Token");
        if (com.yy.base.g.f == false) goto L37;
        m.d("CommonHttpHeader", "url: %s is not Hago Host!", new Object[]{r5});
        goto L37
    L5:
        if (r11 == BizScenc.UPLOAD.group()) goto L26;
        if (r11 == BizScenc.IMAGELOADER.group()) goto L26;
        if (r11 == BizScenc.DOWNLOAD.group()) goto L26;
        if (r11 == BizScenc.GENERAL_DOWNLOAD.group()) goto L26;
        if (r11 == BizScenc.VIDEO.group()) goto L26;
        Iterator<Map.Entry<String, String>> r1 = mHeader.entrySet().iterator();
    L16:
        if (r1.hasNext() == false) goto L26;
        Map.Entry<String, String> r2 = r1.next();
        String r3 = r2.getKey();
        boolean r4 = p1.k("X-Auth-Token", r3);
        String r14 = r2.getValue();
        if (r4 == false) goto L25;
        if (p1.E(r14) == false) goto L25;
        if (p1.G(authToken) == false) goto L24;
        r14 = authToken;
    L24:
        warnRequestLoginStatus(r5, r10);
    L25:
        r8.put(r3, r14);
        goto L16
    }

    private static String countryCode() {
        String r0 = com.yy.appbase.account.b.v();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        r0 = SystemUtils.e();
    L5:
        if (r0 != null) goto L9;
        return "";
    L9:
        return r0.toUpperCase(Locale.US);
    }

    private static String encodeHeadInfo(String r6) {
        StringBuffer r0 = new StringBuffer();
        int r1 = r6.length();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L13;
        char r4 = r6.charAt(r3);
        if (r4 > 31) goto L7;
    L10:
        r0.append(String.format("\\u%04x", new Object[]{Integer.valueOf(r4)}));
    L11:
        r3 = r3 + 1;
        goto L3
    L7:
        if (r4 >= 127) goto L10;
        r0.append(r4);
        goto L11
    L13:
        return r0.toString();
    }

    private static void ensureHeadersInited() {
        if (sHeadersInited == false) goto L5;
        return;
    L5:
        m.l("CommonHttpHeader", "init Headers!", new Object[0]);
        ConcurrentHashMap<String, String> r0 = mHeader;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L8:
        if (sHeadersInited == false) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L11:
        r0.put("X-App-Ver", getHagoAppVer());     // Catch: Throwable -> L15
        r0.put("X-App-Real-Ver", getAppVer());     // Catch: Throwable -> L15
        r0.put("X-App-Name", "olaparty");     // Catch: Throwable -> L15
        r0.put("X-App-LastVer", l.t());     // Catch: Throwable -> L15
        r0.put("X-OlaParty-Ver", getAppVer());     // Catch: Throwable -> L15
        r0.put("X-DeviceId", getHagoDeviceId());     // Catch: Throwable -> L15
        r0.put("X-DeviceType", getDeviceType());     // Catch: Throwable -> L15
        r0.put("X-Client-Net", getNetTye());     // Catch: Throwable -> L15
        r0.put("X-OsType", getOsType());     // Catch: Throwable -> L15
        r0.put("X-Os-Ver", getOsVer());     // Catch: Throwable -> L15
        r0.put("X-Lang", getLang());     // Catch: Throwable -> L15
        r0.put("X-Reg-Country", SystemUtils.e());     // Catch: Throwable -> L15
        r0.put("X-Region", com.yy.appbase.account.b.w());     // Catch: Throwable -> L15
        r0.put("X-Auth-Token", getAuthToken());     // Catch: Throwable -> L15
        r0.put("X-Sdk-Ver", getSdkVer());     // Catch: Throwable -> L15
        r0.put("X-CpuArch", u.q());     // Catch: Throwable -> L15
        r0.put("X-Apk-Abi", getApkABI());     // Catch: Throwable -> L15
        r0.put("X-SimCIso", getSimCountryIso());     // Catch: Throwable -> L15
        r0.put("X-App-Channel", getEncodeChannelId());     // Catch: Throwable -> L15
        r0.put("X-BuildCode", "" + com.yy.base.utils.g.c());     // Catch: Throwable -> L15
        Map<String, String> r1 = mRevenueHeader;     // Catch: Throwable -> L15
        r1.put("X-AppId", String.valueOf(1802));     // Catch: Throwable -> L15
        r1.put("X-App-Name", "olaparty");     // Catch: Throwable -> L15
        r1.put("X-AuthToken", getAuthToken());     // Catch: Throwable -> L15
        r1.put("X-AuthType", String.valueOf(3));     // Catch: Throwable -> L15
        r1.put("country", countryCode());     // Catch: Throwable -> L15
        r1.put("language", languageCode());     // Catch: Throwable -> L15
        r1.put("stype", "1");     // Catch: Throwable -> L15
        r1.put("version", getHagoAppVerStr());     // Catch: Throwable -> L15
        r1.put("OlaParty-Ver", getAppVer());     // Catch: Throwable -> L15
        r1.put("hdid", getHagoDeviceId());     // Catch: Throwable -> L15
        r1.put("osVersion", getOsVer());     // Catch: Throwable -> L15
        r1.put("machine", getDeviceType());     // Catch: Throwable -> L15
        r1.put("X-SimCIso", getSimCountryIso());     // Catch: Throwable -> L15
        r1.put("packagename", "com.live.party");     // Catch: Throwable -> L15
        sHeadersInited = true;     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        m.l("CommonHttpHeader", "init Headers end!", new Object[0]);
    }

    public static void fillHttpHeaderMap(String r5, Map<String, String> r6, Map<String, String> r7) {
        ensureHeadersInited();
        if (r6 != null) goto L5;
        return;
    L5:
        r6.putAll(mHeader);
        Iterator<Map.Entry<String, String>> r1 = r6.entrySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L34;
        Map.Entry<String, String> r2 = r1.next();
        String r4 = r2.getKey();
        if (p1.k("X-Auth-Token", r4) == false) goto L7;
        if (p1.E(r2.getValue()) == false) goto L7;
        if (p1.G(authToken) == false) goto L15;
        r6.put(r4, authToken);
    L15:
        if (r7 != null) goto L17;
        String r3 = "";
    L18:
        warnRequestLoginStatus(r5, r3);
        goto L7
    L17:
        r3 = r7.toString();
        goto L18
    L34:
        URL r8 = new URL(r5);     // Catch: MalformedURLException -> L30
        if (isThirdHost(r8.getHost()) == false) goto L23;
        r6.remove("X-Auth-Token");     // Catch: MalformedURLException -> L30
    L33:
        return;
    L23:
        if (d1.g("key_removetoken_by_host", false) == false) goto L33;
        if (isOurHost(r8.getHost()) == true) goto L33;
        r6.remove("X-Auth-Token");     // Catch: MalformedURLException -> L30
        if (com.yy.base.g.f == false) goto L33;
        m.d("CommonHttpHeader", "url:%s is not Hago Host!", new Object[]{r5});     // Catch: MalformedURLException -> L30
    L30:
        e = move-exception;
        m.e("CommonHttpHeader", e);
    }

    public static String getApkABI() {
        if (TextUtils.isEmpty(apkABI) == false) goto L33;
        String r0 = Build.CPU_ABI;
        r0.hashCode();
        byte r1 = -1;
        switch(r0.hashCode()) {
            case -806050265: goto L24;
            case -738963905: goto L20;
            case 117110: goto L16;
            case 145444210: goto L12;
            case 1431565292: goto L8;
            default: goto L27;
        };
    L27:
        switch(r1) {
            case 0: goto L30;
            case 1: goto L29;
            case 2: goto L29;
            case 3: goto L29;
            case 4: goto L30;
            default: goto L28;
        };
    L28:
        apkABI = "unknown";
        m.w("CommonHttpHeader", "getApkABI unknown abi: %s", new Object[]{r0});
        goto L33
    L29:
        String r2 = "abi32";
    L31:
        apkABI = r2;
        goto L33
    L30:
        r2 = "abi64";
        goto L31
    L8:
        if (r0.equals("arm64-v8a") == false) goto L27;
        r1 = 4;
        goto L27
    L12:
        if (r0.equals("armeabi-v7a") == false) goto L27;
        r1 = 3;
        goto L27
    L16:
        if (r0.equals("x86") == false) goto L27;
        r1 = 2;
        goto L27
    L20:
        if (r0.equals("armeabi") == false) goto L27;
        r1 = 1;
        goto L27
    L24:
        if (r0.equals("x86_64") == false) goto L27;
        r1 = 0;
    L33:
        return apkABI;
    }

    public static String getAppVer() {
        if (TextUtils.isEmpty(appVer) == false) goto L5;
        String r0 = VersionUtils.j();
        appVer = r0;
        m.l("CommonHttpHeader", "appVer:%s", new Object[]{r0});
    L5:
        String r1 = appVer;
        if (r1 != null) goto L10;
        return "";
    L10:
        return r1;
    }

    public static String getAuthToken() {
        if (authToken != null) goto L7;
        return "";
    L7:
        return authToken;
    }

    public static String getDeviceType() {
        if (TextUtils.isEmpty(deviceType) == false) goto L5;
        deviceType = encodeHeadInfo(Build.MANUFACTURER + " " + Build.MODEL);
        com.yy.base.taskexecutor.u.r(new AnonymousClass2(), 5000);
    L5:
        String r0 = deviceType;
        if (r0 != null) goto L10;
        return "";
    L10:
        return r0;
    }

    private static String getEncodeChannelId() {
        if (p1.G(encodeChannelId) == true) goto L5;
        String r0 = t1.t(com.yy.base.utils.a.d(com.yy.base.g.b));
        encodeChannelId = r0;
        return r0;
    L5:
        return encodeChannelId;
    }

    public static String getHagoAppVer() {
        return getAppVer();
    }

    public static String getHagoAppVerStr() {
        return VersionUtils.g();
    }

    public static String getHagoDeviceId() {
        if (TextUtils.isEmpty(deviceId) == false) goto L5;
        String r0 = com.yy.yylite.commonbase.hiido.l.a();
        deviceId = r0;
        m.l("CommonHttpHeader", "device id:%s", new Object[]{r0});
    L5:
        String r1 = deviceId;
        if (r1 != null) goto L10;
        return "";
    L10:
        return r1;
    }

    public static String getLang() {
        if (TextUtils.isEmpty(lang) == false) goto L5;
        lang = SystemUtils.g();
    L5:
        String r0 = lang;
        if (r0 != null) goto L10;
        return "";
    L10:
        return r0;
    }

    private static String getNetTye() {
        if (TextUtils.isEmpty(netTye) == false) goto L5;
        netTye = String.valueOf(com.yy.base.utils.network.g.G(com.yy.base.g.b));
    L5:
        String r0 = netTye;
        if (r0 != null) goto L10;
        return "";
    L10:
        return r0;
    }

    public static String getOsType() {
        if (TextUtils.isEmpty(osType) == false) goto L6;
        osType = "android";
    L6:
        return osType;
    }

    public static String getOsVer() {
        if (TextUtils.isEmpty(osVer) == false) goto L5;
        osVer = Build.VERSION.RELEASE;
    L5:
        String r0 = osVer;
        if (r0 != null) goto L10;
        return "";
    L10:
        return r0;
    }

    @NonNull
    public static Map<String, String> getRevenueHeaderMap() {
        ensureHeadersInited();
        return new HashMap(mRevenueHeader);
    }

    public static String getSdkVer() {
        if (TextUtils.isEmpty(sdkVer) == false) goto L5;
        sdkVer = "" + Build.VERSION.SDK_INT;
    L5:
        String r0 = sdkVer;
        if (r0 != null) goto L8;
        return "";
    L8:
        return r0;
    }

    private static String getSimCountryIso() {
        return SystemUtils.l();
    }

    private static boolean isOurHost(String r1) {
        if (p1.E(r1) == false) goto L7;
        return false;
    L7:
        return t1.h(r1);
    }

    public static boolean isThirdHost(String r5) {
        if (p1.E(r5) == false) goto L5;
        return false;
    L5:
        String[] r0 = UriProvider.c1;
        int r2 = r0.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L14;
        String r4 = r0[r3];
        if (r4 == null) goto L13;
        if (r5.endsWith(r4) == false) goto L13;
        return true;
    L13:
        r3 = r3 + 1;
        goto L6
    L14:
        return false;
    }

    private static String languageCode() {
        String r0 = SystemUtils.f();
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.toLowerCase(Locale.US);
    }

    private static void resetLangAndCountry() {
        lang = SystemUtils.g();
        ConcurrentHashMap<String, String> r0 = mHeader;
        r0.put("X-Lang", getLang());
        r0.put("X-Reg-Country", SystemUtils.e());
        r0.put("X-Region", com.yy.appbase.account.b.w());
    }

    public static void setAuthToken(String r3) {
        authToken = r3;
        mHeader.put("X-Auth-Token", authToken);
        mRevenueHeader.put("X-AuthToken", authToken);
        if (p1.G(r3) == false) goto L6;
        hasLoginedBefore = true;
    L6:
        if (com.yy.base.g.f == false) goto L9;
        m.l("CommonHttpHeader", " authToken %s", new Object[]{authToken});
        return;
    }

    public static void setCountryCode() {
        mRevenueHeader.put("country", countryCode());
        resetLangAndCountry();
    }

    public static void setNetTye(int r2) {
        String r3 = String.valueOf(r2);
        netTye = r3;
        mHeader.put("X-Client-Net", String.valueOf(r3));
    }

    private static void warnRequestLoginStatus(String r6, String r7) {
        if (com.yy.base.g.f == true) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() > 0) goto L31;
        if (r6 != null) goto L8;
        return;
    L8:
        if (r6.startsWith("https://") == true) goto L10;
        return;
    L10:
        if (r6.contains(UriProvider.v0()) == false) goto L12;
        return;
    L12:
        if (r6.contains(UriProvider.E0()) == false) goto L14;
        return;
    L14:
        if (r6.contains("web/appconfig") == false) goto L16;
        return;
    L16:
        if (r6.contains("uinfo/get_uinfo_byver") == false) goto L18;
        return;
    L18:
        if (r6.contains("boss_config/get") == false) goto L20;
        return;
    L20:
        if (r6.contains("tiktok.com") == false) goto L22;
        return;
    L22:
        if (r6.contains("iab.ihago.net") == false) goto L24;
        return;
    L24:
        if (r6.contains("hiido.com") == false) goto L26;
        return;
    L26:
        if (hasLoginedBefore == true) goto L28;
        RuntimeException r0 = new RuntimeException("未登录发起了非登录相关的请求:" + r6 + ", originalHeaders: " + r7);
    L29:
        m.e("Warn", r0);
        return;
    L28:
        r0 = new RuntimeException("未登录发起了非登录相关的请求:" + r6 + ", originalHeaders: " + r7);
        goto L29
    L31:
        throw new RuntimeException("lllllllllllllllllll:" + r6 + ", originalHeaders: " + r7);
    }
}
