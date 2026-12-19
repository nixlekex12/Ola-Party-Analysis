package com.ycloud.gpuimagefilter.utils;

import com.orangefilter.OrangeFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class n implements k<n> {
    public int a;
    public String b;
    public int c;
    public int d;
    public int f;
    public int g;
    public OrangeFilter.OF_EffectInfo h;
    public TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> i;

    public n() {
        this.b = "-1";
        this.h = new OrangeFilter.OF_EffectInfo();
        this.i = null;
        this.a = 2;
    }

    public n(int r2, String r3) {
        this.b = "-1";
        this.h = new OrangeFilter.OF_EffectInfo();
        this.i = null;
        this.a = r2;
        this.b = r3;
    }

    public n a() {
        return b();
    }

    public n b() {
        n r0 = new n();
        r0.a = this.a;
        r0.b = this.b;
        r0.c = this.c;
        r0.g = this.g;
        r0.d = this.d;
        r0.f = this.f;
        r0.i = new TreeMap();
        TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> r1 = this.i;
        if (r1 != null) goto L5;
    L15:
        r0.h = c();
        return r0;
    L5:
        if (r1.isEmpty() == true) goto L15;
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r2 = this.i.entrySet().iterator();
    L8:
        if (r2.hasNext() == false) goto L15;
        Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c> r3 = r2.next();     // Catch: Exception -> L13
        com.ycloud.gpuimagefilter.param.c r4 = com.ycloud.gpuimagefilter.param.p.a(this.a);     // Catch: Exception -> L13
        if (r4 == null) goto L8;
        r4.assign(r3.getValue());     // Catch: Exception -> L13
        r0.i.put(Integer.valueOf(r4.mParameterID), r4);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "duplicateFilterInfo error, exception msg:" + e.getMessage());
        goto L8
    }

    public OrangeFilter.OF_EffectInfo c() {
        OrangeFilter.OF_EffectInfo r0 = new OrangeFilter.OF_EffectInfo();
        r0.duration = this.h.duration;
        return r0;
    }

    @Override // com.ycloud.gpuimagefilter.utils.k
    public int d(com.ycloud.gpuimagefilter.param.c r4) {
        if (r4 != null) goto L6;
        return -1;
    L6:
        if (this.i != null) goto L8;
        this.i = new TreeMap();
    L8:
        this.i.put(Integer.valueOf(r4.mParameterID), r4.duplicate());
        this.f++;
        return r4.mParameterID;
    }

    @Override // com.ycloud.gpuimagefilter.utils.k, com.ycloud.gpuimagefilter.utils.d
    public /* bridge */ /* synthetic */ Object duplicate() {
        return a();
    }

    public List<com.ycloud.gpuimagefilter.param.c> e() {
        TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> r0 = this.i;
        if (r0 == null) goto L9;
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r1 = r0.entrySet().iterator();
        ArrayList r2 = new ArrayList();
    L6:
        if (r1.hasNext() == false) goto L8;
        r2.add(r1.next().getValue());
        goto L6
    L8:
        return r2;
    L9:
        return null;
    }

    public void f(JSONObject r5) {
        r5.put(p.d, this.a);     // Catch: JSONException -> L10
        r5.put(p.c, this.c);     // Catch: JSONException -> L10
        r5.put(p.f, this.d);     // Catch: JSONException -> L10
        r5.put(p.l, this.f);     // Catch: JSONException -> L10
        r5.put(p.e, this.b);     // Catch: JSONException -> L10
        if (this.i == null) goto L16;
        JSONArray r0 = new JSONArray();     // Catch: JSONException -> L10
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r1 = this.i.entrySet().iterator();     // Catch: JSONException -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c> r2 = r1.next();     // Catch: JSONException -> L10
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L10
        r2.getValue().marshall(r3);     // Catch: JSONException -> L10
        r0.put(r3);     // Catch: JSONException -> L10
        goto L6
    L8:
        r5.put(p.g, r0);     // Catch: JSONException -> L10
        return;
    L16:
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.utils.k
    public boolean g(int r3, com.ycloud.gpuimagefilter.param.c r4) {
        TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> r0 = this.i;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.get(Integer.valueOf(r3)) == null) goto L11;
        if (r4 == null) goto L12;
        this.i.get(Integer.valueOf(r3)).assign(r4);
        return true;
    L12:
        return false;
    L11:
        return false;
    }

    @Override // com.ycloud.gpuimagefilter.utils.k
    public boolean h(int r3, com.ycloud.gpuimagefilter.param.c r4) {
        TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> r0 = this.i;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.get(Integer.valueOf(r3)) == null) goto L11;
        if (r4 == null) goto L12;
        this.i.get(Integer.valueOf(r3)).update(r4);
        return true;
    L12:
        return false;
    L11:
        return false;
    }

    public void i(JSONObject r5) throws JSONException {
        this.a = r5.getInt(p.d);
        this.b = r5.getString(p.e);
        this.c = r5.getInt(p.c);
        this.d = r5.getInt(p.f);
        this.f = r5.getInt(p.l);
        JSONArray r6 = r5.getJSONArray(p.g);
        if (r6 == null) goto L11;
        this.i = new TreeMap();
        int r0 = 0;
    L6:
        if (r0 >= r6.length()) goto L15;
        JSONObject r1 = (JSONObject) r6.get(r0);
        com.ycloud.gpuimagefilter.param.c r2 = com.ycloud.gpuimagefilter.param.p.a(this.a);
        if (r2 == null) goto L10;
        r2.unmarshall(r1);
        this.i.put(Integer.valueOf(r2.mParameterID), r2);
    L10:
        r0 = r0 + 1;
        goto L6
    L15:
        return;
    }

    @Override // com.ycloud.gpuimagefilter.utils.k, com.ycloud.gpuimagefilter.utils.d
    public boolean isDupable() {
        return true;
    }

    public void j(n r8) {
        this.a = r8.a;
        this.b = r8.b;
        this.c = r8.c;
        this.d = r8.d;
        this.f = r8.f;
        TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> r0 = r8.i;
        if (r0 != null) goto L5;
    L52:
        this.i = null;
        return;
    L5:
        if (r0.isEmpty() == true) goto L52;
        TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> r1 = this.i;
        if (r1 != null) goto L10;
    L50:
        this.i = r8.i;
        return;
    L10:
        if (r1.isEmpty() == true) goto L50;
        HashMap r2 = new HashMap();     // Catch: Exception -> L47
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r3 = this.i.entrySet().iterator();     // Catch: Exception -> L47
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r9 = r8.i.entrySet().iterator();     // Catch: Exception -> L47
        Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c> r4 = r3.next();     // Catch: Exception -> L47
        Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c> r5 = r9.next();     // Catch: Exception -> L47
    L13:
        Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c> r6 = r5;     // Catch: Exception -> L47
    L14:
        if (r4 == null) goto L35;
        if (r6 == null) goto L35;
        if (r4.getKey().intValue() < r6.getKey().intValue()) goto L18;
        if (r4.getKey() != r6.getKey()) goto L32;
        r4.getValue().assign(r6.getValue());     // Catch: Exception -> L47
        if (r3.hasNext() == false) goto L27;
        r4 = r3.next();     // Catch: Exception -> L47
    L29:
        if (r9.hasNext() == true) goto L30;
    L31:
        r6 = null;
        goto L14
    L30:
        r5 = r9.next();     // Catch: Exception -> L47
        goto L13
    L27:
        r4 = null;
        goto L29
    L32:
        r2.put(r6.getKey(), r6.getValue());     // Catch: Exception -> L47
        if (r9.hasNext() == false) goto L31;
        r5 = r9.next();     // Catch: Exception -> L47
        goto L13
    L18:
        r3.remove();     // Catch: Exception -> L47
        if (r3.hasNext() == true) goto L20;
        r4 = null;
        goto L14
    L20:
        r4 = r3.next();     // Catch: Exception -> L47
    L35:
        if (r4 == null) goto L40;
        r3.remove();     // Catch: Exception -> L47
        if (r3.hasNext() == true) goto L38;
        r4 = null;
        goto L35
    L38:
        r4 = r3.next();     // Catch: Exception -> L47
        goto L35
    L40:
        this.i.putAll(r2);     // Catch: Exception -> L47
    L41:
        if (r6 == null) goto L84;
        this.i.put(r6.getKey(), r6.getValue());     // Catch: Exception -> L47
        if (r9.hasNext() == true) goto L45;
        r6 = null;
        goto L41
    L45:
        r6 = r9.next();     // Catch: Exception -> L47
        goto L41
    L84:
        return;
    L47:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "FilterInfo update param exception:" + e.getMessage());
    }

    @Override // com.ycloud.gpuimagefilter.utils.k
    public int m(com.ycloud.gpuimagefilter.param.c r4) {
        if (this.i != null) goto L5;
        this.i = new TreeMap();
    L5:
        this.i.clear();
        if (r4 != null) goto L9;
        return -1;
    L9:
        this.i.put(Integer.valueOf(r4.mParameterID), r4.duplicate());
        return r4.mParameterID;
    }

    public String toString() {
        JSONObject r0 = new JSONObject();
        f(r0);
        return r0.toString();
    }
}
