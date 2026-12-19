package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import java.io.File;
import java.io.InputStream;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    static File a;
    static Context b;
    static String c;
    private static final Set<String> g = null;
    INetWork d;
    private Map.Entry<String, JSONObject> e;
    private Map.Entry<String, JSONObject> f;

    static class a {
        private static c a;

        static {
            a = new c(0);
        }

        static /* synthetic */ c a() {
            return a;
        }
    }

    static {
        g = new HashSet(Arrays.asList(new String[]{"js", "css", "html", "ico", "jpeg", "jpg", "png", "gif", "woff", "svg", "ttf", "woff2", "webp", "otf", "sfnt"}));
    }

    private c() {
    }

    /* synthetic */ c(byte r1) {
        this();
    }

    public static int a(ILoader r4, String r5) {
        if (r4 != null) goto L5;
        return 0;
    L5:
        if (r5 != null) goto L22;
        return 0;
    L22:
        com.bykv.vk.openvk.preload.falconx.loader.a r6 = new com.bykv.vk.openvk.preload.falconx.loader.a(b, "cca47107bfcbdb211d88f3385aeede40", a);     // Catch: Throwable -> L21
        String r7 = r5 + File.separator;     // Catch: Throwable -> L21
        if (r6.b.get() == true) goto L20;
        com.bykv.vk.openvk.preload.geckox.f.b r8 = r6.a;     // Catch: Throwable -> L21
        if (r8.b.get() == true) goto L18;
        if (TextUtils.isEmpty(r7) == true) goto L16;
        return r8.a(r7.trim()).b(r7);
    L16:
        throw new RuntimeException("relativePath empty");     // Catch: Throwable -> L21
    L18:
        throw new RuntimeException("released");     // Catch: Throwable -> L21
    L20:
        throw new RuntimeException("released!");     // Catch: Throwable -> L21
    L21:
        return 0;
    }

    public static c a() {
        return a.a();
    }

    public static c a(Context r2) {
        b = r2;
        if (a != null) goto L6;
        a = new File(b.getCacheDir() + File.separator + "gecko");
    L6:
        return a.a();
    }

    private static String a(String r0, JSONObject r1) {
        return r1.getJSONObject(r0).getString("md5");
    L4:
        return "";
    }

    private JSONObject a(String r6, String r7) {
        if (r6 == null) goto L34;
        if (r7 == null) goto L34;
        Map.Entry<String, JSONObject> r1 = this.e;     // Catch: Throwable -> L35
        if (r1 != null) goto L10;
    L11:
        String r2 = com.bykv.vk.openvk.preload.geckox.utils.c.a(new com.bykv.vk.openvk.preload.falconx.loader.a(b, "cca47107bfcbdb211d88f3385aeede40", a).getInputStream(r6 + "/manifest.json"));     // Catch: Throwable -> L35
        if (TextUtils.isEmpty(r2) == false) goto L14;
        return null;
    L14:
        this.e = new AbstractMap.SimpleEntry(r6, new JSONObject(r2));     // Catch: Throwable -> L35
    L15:
        Map.Entry<String, JSONObject> r3 = this.f;     // Catch: Throwable -> L35
        if (r3 != null) goto L18;
    L19:
        String r4 = com.bykv.vk.openvk.preload.geckox.utils.c.a(new com.bykv.vk.openvk.preload.falconx.loader.a(b, "cca47107bfcbdb211d88f3385aeede40", a).getInputStream(r6 + "/md5_url_map.json"));     // Catch: Throwable -> L35
        if (TextUtils.isEmpty(r4) == false) goto L22;
        return null;
    L22:
        this.f = new AbstractMap.SimpleEntry(r6, new JSONObject(r4));     // Catch: Throwable -> L35
    L23:
        JSONObject r8 = this.e.getValue();     // Catch: Throwable -> L35
        JSONObject r5 = this.f.getValue();     // Catch: Throwable -> L35
        String r9 = a(r7, r5);     // Catch: Throwable -> L35
        if (r8.has(r9) == false) goto L27;
        JSONObject r10 = r8.getJSONObject(r9);     // Catch: Throwable -> L35
        a(r8, r9, r7);     // Catch: Throwable -> L35
        return r10;
    L27:
        String r11 = b(r7);     // Catch: Throwable -> L35
        if (r11 != null) goto L30;
        return null;
    L30:
        String r12 = a(r11, r5);     // Catch: Throwable -> L35
        if (r8.has(r12) == false) goto L34;
        JSONObject r13 = r8.getJSONObject(r12);     // Catch: Throwable -> L35
        a(r8, r12, r7);     // Catch: Throwable -> L35
        return r13;
    L18:
        if (r6.equals(r3.getKey()) == true) goto L23;
    L10:
        if (r6.equals(r1.getKey()) == true) goto L15;
    L34:
        return null;
    }

    public static void a(ILoader r0) {
        if (r0 == null) goto L8;
        r0.release();     // Catch: Throwable -> L5
        return;
    L9:
        return;
    }

    public static void a(String r0) {
        c = r0;
    }

    private void a(JSONObject r4, String r5, String r6) {
        if ("once".equals(r4.getJSONObject(r5).optJSONObject("cacheStrategy").optString("hitStrategy")) == false) goto L9;
        r4.remove(r5);     // Catch: Throwable -> L6
        c(r6);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    public static com.bykv.vk.openvk.preload.falconx.loader.a b() {
        return new com.bykv.vk.openvk.preload.falconx.loader.a(b, "cca47107bfcbdb211d88f3385aeede40", a);
    L4:
        return null;
    }

    private static String b(String r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        int r0 = r2.indexOf("?");
        if (r0 != (-1)) goto L9;
        return r2;
    L9:
        return r2.substring(0, r0);
    }

    private void c(String r2) {
        if (this.d != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        this.d.syncDoGet(r2);     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }

    public final WebResourceResponseModel a(ILoader r8, String r9, String r10) {
        if (r8 == null) goto L5;
        boolean r4 = false;
        if (TextUtils.isEmpty(r10) == false) goto L10;
    L33:
        if (r4 == false) goto L35;
        JSONObject r3 = a(r9, r10);     // Catch: Throwable -> L71
        Set<String> r5 = g;     // Catch: Throwable -> L71
        String r11 = b(r10);     // Catch: Throwable -> L71
        int r6 = r11.lastIndexOf(".");     // Catch: Throwable -> L71
        if (r6 != (-1)) goto L39;
        String r12 = "";
    L41:
        if (r5.contains(r12) == false) goto L43;
        int r13 = 2;
    L44:
        if (r3 == null) goto L46;
        String r7 = r3.optString("fileName", null);     // Catch: Throwable -> L71
        if (r7 != null) goto L52;
        return new WebResourceResponseModel(r13, null);
    L52:
        if (r3.has("respHeader") == false) goto L54;
        JSONObject r0 = r3.getJSONObject("respHeader");     // Catch: Throwable -> L71
    L55:
        if (r0 == null) goto L57;
        String r14 = r9 + File.separator + r7;     // Catch: Throwable -> L71
        if (r8.exist(r14) == true) goto L61;
        InputStream r15 = null;
    L62:
        if (r15 == null) goto L64;
        HashMap r16 = new HashMap();     // Catch: Throwable -> L71
        Iterator<String> r17 = r0.keys();     // Catch: Throwable -> L71
    L67:
        if (r17.hasNext() == false) goto L70;
        String r18 = r17.next();     // Catch: Throwable -> L71
        r16.put(r18, r0.getString(r18));     // Catch: Throwable -> L71
        goto L67
    L70:
        return new WebResourceResponseModel(r13, com.bykv.vk.openvk.preload.falconx.a.a.a(r15, r16));
    L64:
        return new WebResourceResponseModel(r13, null);
    L61:
        r15 = r8.getInputStream(r14);     // Catch: Throwable -> L71
        goto L62
    L57:
        return new WebResourceResponseModel(r13, null);
    L54:
        r0 = null;
        goto L55
    L46:
        return new WebResourceResponseModel(r13, null);
    L43:
        r13 = -1;
        goto L44
    L39:
        r12 = r11.substring(r6 + 1);     // Catch: Throwable -> L71
        goto L41
    L35:
        return new WebResourceResponseModel(1, null);
    L10:
        if (r10.matches("^https?:\\/\\/www\\.google-analytics\\.com/(?:ga|urchin|analytics)\\.js") == true) goto L33;
        if (r10.matches("^https?:\\/\\/www\\.googletagmanager\\.com\\/(gtag\\/js|gtm\\.js)") == true) goto L33;
        if (r10.matches("^https?:\\/\\/analytics\\.tiktok\\.com\\/i18n\\/pixel") == true) goto L33;
        if (r10.matches("https?:\\/\\/connect\\.facebook\\.net\\/(.*)\\/fbevents\\.js") == true) goto L33;
        if (r10.matches("https?:\\/\\/mc\\.yandex\\.ru\\/") == true) goto L33;
        if (r10.contains("jsonp") == true) goto L33;
        if (r10.contains("Callback") == true) goto L33;
        if (r10.contains("analytics.tiktok.com/i18n/pixel") == true) goto L33;
        if (r10.contains("google-analytics.com/analytics") == true) goto L33;
        if (r10.contains("connect.facebook.net") == true) goto L33;
        if (r10.contains("www.googletagmanager.com") == true) goto L33;
        r4 = true;
        goto L33
    L5:
        return new WebResourceResponseModel(-1, null);
    L72:
        return new WebResourceResponseModel(-1, null);
    }
}
