package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    protected com.huawei.hms.framework.network.grs.local.model.a a;
    protected List<com.huawei.hms.framework.network.grs.local.model.b> b;
    protected Map<String, String> c;
    protected boolean d;
    protected boolean e;
    protected boolean f;
    protected Set<String> g;

    public a() {
        this.c = new ConcurrentHashMap(16);
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = new HashSet(16);
    }

    private Map<String, String> a(List<com.huawei.hms.framework.network.grs.local.model.b> r5, GrsBaseInfo r6, String r7) {
        ConcurrentHashMap r0 = new ConcurrentHashMap(16);
        r0.put("no_route_country", "no-country");
        Iterator<com.huawei.hms.framework.network.grs.local.model.b> r8 = r5.iterator();
    L4:
        if (r8.hasNext() == false) goto L17;
        com.huawei.hms.framework.network.grs.local.model.b r1 = r8.next();
        if (r1.a().contains(r6.getIssueCountry()) == false) goto L9;
        r0.put(r6.getIssueCountry(), r1.b());
    L9:
        if (r1.a().contains(r6.getRegCountry()) == false) goto L12;
        r0.put(r6.getRegCountry(), r1.b());
    L12:
        if (r1.a().contains(r6.getSerCountry()) == false) goto L15;
        r0.put(r6.getSerCountry(), r1.b());
    L15:
        if (r1.a().contains(r7) == false) goto L4;
        Logger.v("AbstractLocalManager", "get countryGroupID from geoIp");
        r0.put(r7, r1.b());
        goto L4
    L17:
        return r0;
    }

    private int b(String r3, Context r4) {
        if (f(com.huawei.hms.framework.network.grs.h.c.a(r3, r4)) != 0) goto L5;
        Logger.i("AbstractLocalManager", "load APP_CONFIG_FILE success{%s}.", new Object[]{r3});
        return 0;
    L5:
        return -1;
    }

    private int f(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return -1;
    L7:
        if (this.e == false) goto L11;
        int r0 = b(r2);
        if (r0 == 0) goto L11;
        return r0;
    L11:
        int r1 = a(r2);
        if (r1 == 0) goto L15;
        return r1;
    L15:
        return e(r2);
    }

    private int g(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return -1;
    L7:
        if (this.e == false) goto L16;
        List<com.huawei.hms.framework.network.grs.local.model.b> r0 = this.b;
        if (r0 != null) goto L11;
    L12:
        int r1 = c(r2);
        if (r1 == 0) goto L16;
        return r1;
    L11:
        if (r0.isEmpty() == true) goto L12;
    L16:
        return d(r2);
    }

    public abstract int a(String r1);

    int a(String r4, Context r5) {
        if (b(GrsApp.getInstance().getBrand("/") + r4, r5) == 0) goto L6;
        return -1;
    L6:
        return 0;
    }

    public String a(Context r7, com.huawei.hms.framework.network.grs.e.a r8, GrsBaseInfo r9, String r10, String r11, boolean r12) {
        Map<String, String> r13 = a(r7, r8, r9, r10, r12);
        if (r13 != null) goto L7;
        Logger.w("AbstractLocalManager", "addresses not found by routeby in local config{%s}", new Object[]{r10});
        return null;
    L7:
        return r13.get(r11);
    }

    public List<com.huawei.hms.framework.network.grs.local.model.b> a(JSONArray r13) {
        if (r13 == null) goto L36;
        if (r13.length() == 0) goto L36;
        ArrayList r4 = new ArrayList(16);     // Catch: JSONException -> L32
        int r6 = 0;
    L10:
        if (r6 >= r13.length()) goto L31;
        JSONObject r7 = r13.getJSONObject(r6);     // Catch: JSONException -> L32
        com.huawei.hms.framework.network.grs.local.model.b r8 = new com.huawei.hms.framework.network.grs.local.model.b();     // Catch: JSONException -> L32
        r8.b(r7.getString("id"));     // Catch: JSONException -> L32
        r8.c(r7.getString("name"));     // Catch: JSONException -> L32
        r8.a(r7.getString("description"));     // Catch: JSONException -> L32
        JSONArray r9 = null;
        if (r7.has("countriesOrAreas") == false) goto L16;
        JSONArray r10 = r7.getJSONArray("countriesOrAreas");     // Catch: JSONException -> L32
    L14:
        r9 = r10;
    L19:
        HashSet r11 = new HashSet(16);     // Catch: JSONException -> L32
        if (r9 == null) goto L29;
        if (r9.length() == 0) goto L29;
        int r12 = 0;
    L26:
        if (r12 >= r9.length()) goto L28;
        r11.add((String) r9.get(r12));     // Catch: JSONException -> L32
        r12 = r12 + 1;     // Catch: JSONException -> L32
        goto L26
    L28:
        r8.a(r11);     // Catch: JSONException -> L32
        r4.add(r8);     // Catch: JSONException -> L32
        r6 = r6 + 1;     // Catch: JSONException -> L32
    L29:
        return new ArrayList();
    L16:
        if (r7.has("countries") == false) goto L18;
        r10 = r7.getJSONArray("countries");     // Catch: JSONException -> L32
        goto L14
    L18:
        Logger.w("AbstractLocalManager", "current country or area group has not config countries or areas.");     // Catch: JSONException -> L32
        goto L19
    L31:
        return r4;
    L32:
        e = move-exception;
        Logger.w("AbstractLocalManager", "parse countrygroup failed maybe json style is wrong. %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return new ArrayList();
    L36:
        return new ArrayList();
    }

    public Map<String, String> a(Context r6, com.huawei.hms.framework.network.grs.e.a r7, GrsBaseInfo r8, String r9, boolean r10) {
        com.huawei.hms.framework.network.grs.local.model.a r0 = this.a;
        if (r0 != null) goto L6;
        Logger.w("AbstractLocalManager", "application data is null.");
        return null;
    L6:
        com.huawei.hms.framework.network.grs.local.model.c r1 = r0.a(r9);
        if (r1 != null) goto L10;
        Logger.w("AbstractLocalManager", "service not found in local config{%s}", new Object[]{r9});
        return null;
    L10:
        String r11 = e.b(r6, r7, r1.b(), r8, r10);
        if (r11 != null) goto L14;
        Logger.w("AbstractLocalManager", "country not found by routeby in local config{%s}", new Object[]{r1.b()});
        return null;
    L14:
        List<com.huawei.hms.framework.network.grs.local.model.b> r12 = r1.a();
        if (r12 != null) goto L17;
    L19:
        Map<String, String> r13 = this.c;
    L20:
        com.huawei.hms.framework.network.grs.local.model.d r14 = r1.a(r13.get(r11));
        if (r14 != null) goto L24;
        return null;
    L24:
        return r14.a();
    L17:
        if (r12.size() == 0) goto L19;
        r13 = a(r12, r8, r11);
        goto L20
    }

    public void a() {
        com.huawei.hms.framework.network.grs.local.model.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.a();
        this.f = true;
        return;
    }

    public void a(Context r6, List<String> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.size() <= 0) goto L23;
        Iterator<String> r8 = r7.iterator();
    L7:
        if (r8.hasNext() == false) goto L24;
        String r0 = r8.next();
        if (Pattern.matches("^grs_sdk_global_route_config_[a-zA-Z]+\\.json$", r0) == false) goto L7;
        if (g(com.huawei.hms.framework.network.grs.h.c.a(GrsApp.getInstance().getBrand("/") + r0, r6)) == 0) goto L12;
        Logger.i("AbstractLocalManager", "load SDK_CONFIG_FILE: %s, failure.", new Object[]{r0});
        goto L7
    L12:
        Logger.i("AbstractLocalManager", "load SDK_CONFIG_FILE: %s, sucess.", new Object[]{r0});
        goto L7
    L24:
        return;
    }

    public void a(GrsBaseInfo r6) {
        this.c.put("no_route_country", "no-country");
        List<com.huawei.hms.framework.network.grs.local.model.b> r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L27;
        Iterator<com.huawei.hms.framework.network.grs.local.model.b> r1 = this.b.iterator();
    L9:
        if (r1.hasNext() == false) goto L19;
        com.huawei.hms.framework.network.grs.local.model.b r2 = r1.next();
        if (r2.a().contains(r6.getIssueCountry()) == false) goto L14;
        this.c.put(r6.getIssueCountry(), r2.b());
    L14:
        if (r2.a().contains(r6.getRegCountry()) == false) goto L17;
        this.c.put(r6.getRegCountry(), r2.b());
    L17:
        if (r2.a().contains(r6.getSerCountry()) == false) goto L9;
        this.c.put(r6.getSerCountry(), r2.b());
        goto L9
    L19:
        this.b = null;
        return;
    }

    public abstract int b(String r1);

    public com.huawei.hms.framework.network.grs.local.model.a b() {
        return this.a;
    }

    protected void b(JSONArray r15) {
        if (r15 != null) goto L4;
        return;
    L4:
        if (r15.length() == 0) goto L57;
        int r1 = 0;
    L8:
        if (r1 >= r15.length()) goto L58;
        JSONObject r2 = r15.getJSONObject(r1);
        com.huawei.hms.framework.network.grs.local.model.c r3 = new com.huawei.hms.framework.network.grs.local.model.c();
        String r4 = r2.getString("name");
        r3.b(r4);
        if (this.g.contains(r4) == true) goto L43;
        this.g.add(r4);
        if (this.e == false) goto L43;
        r3.c(r2.getString("routeBy"));
        JSONArray r5 = r2.getJSONArray("servings");
        int r6 = 0;
    L15:
        if (r6 >= r5.length()) goto L32;
        JSONObject r7 = (JSONObject) r5.get(r6);
        com.huawei.hms.framework.network.grs.local.model.d r9 = new com.huawei.hms.framework.network.grs.local.model.d();
        String r10 = "countryOrAreaGroup";
        if (r7.has("countryOrAreaGroup") == false) goto L19;
    L18:
        String r8 = r7.getString(r10);
    L23:
        r9.a(r8);
        JSONObject r11 = r7.getJSONObject("addresses");
        ConcurrentHashMap r12 = new ConcurrentHashMap(16);
        Iterator<String> r13 = r11.keys();
    L25:
        if (r13.hasNext() == false) goto L31;
        String r14 = r13.next();
        String r16 = r11.getString(r14);
        if (TextUtils.isEmpty(r14) == true) goto L25;
        if (TextUtils.isEmpty(r16) == true) goto L25;
        r12.put(r14, r11.getString(r14));
        goto L25
    L31:
        r9.a(r12);
        r3.a(r9.b(), r9);
        r6 = r6 + 1;
        goto L15
    L19:
        r10 = "countryGroup";
        if (r7.has("countryGroup") == true) goto L18;
        Logger.v("AbstractLocalManager", "maybe this service{%s} routeBy is unconditional.", new Object[]{r4});
        r8 = "no-country";
        goto L23
    L32:
        List<com.huawei.hms.framework.network.grs.local.model.b> r17 = null;
        String r18 = "countryOrAreaGroups";
        if (r2.has("countryOrAreaGroups") == false) goto L35;
    L34:
        r17 = a(r2.getJSONArray(r18));
    L39:
        r3.a(r17);
        if (this.a != null) goto L42;
        this.a = new com.huawei.hms.framework.network.grs.local.model.a();
    L42:
        this.a.a(r4, r3);
        goto L43
    L35:
        r18 = "countryGroups";
        if (r2.has("countryGroups") == true) goto L34;
        Logger.i("AbstractLocalManager", "service use default countryOrAreaGroup");
    L43:
        r1 = r1 + 1;
        goto L8
    L58:
        return;
    }

    public int c(String r8) {
        this.b = new ArrayList(16);
        JSONObject r5 = new JSONObject(r8);     // Catch: JSONException -> L14
        JSONArray r9 = null;
        if (r5.has("countryOrAreaGroups") == false) goto L7;
        r9 = r5.getJSONArray("countryOrAreaGroups");     // Catch: JSONException -> L14
    L10:
        if (r9 != null) goto L12;
        return -1;
    L12:
        this.b.addAll(a(r9));     // Catch: JSONException -> L14
        return 0;
    L7:
        if (r5.has("countryGroups") == false) goto L9;
        r9 = r5.getJSONArray("countryGroups");     // Catch: JSONException -> L14
        goto L10
    L9:
        Logger.e("AbstractLocalManager", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");     // Catch: JSONException -> L14
    L14:
        e = move-exception;
        Logger.w("AbstractLocalManager", "parse countrygroup failed maybe json style is wrong. %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return -1;
    }

    public Set<String> c() {
        return this.g;
    }

    public int d(String r3) {
        b(new JSONObject(r3).getJSONArray("services"));     // Catch: JSONException -> L5
        return 0;
    L5:
        e = move-exception;
        Logger.w("AbstractLocalManager", "parse 2.0 services failed maybe because of json style.please check! %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return -1;
    }

    public boolean d() {
        return this.f;
    }

    public abstract int e(String r1);

    public boolean e() {
        return this.d;
    }
}
