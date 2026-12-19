package com.ycloud.gpuimagefilter.filter;

import com.ycloud.mediafilters.MediaFilterContext;
import com.ycloud.mediarecord.RecordConfig;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class l0 {
    private k a;
    private ArrayList<Integer> b;
    private int c;
    private com.ycloud.gpuimagefilter.param.d d;
    private int e;
    private com.ycloud.gpuimagefilter.param.u f;
    private int g;
    private com.ycloud.gpuimagefilter.param.w h;
    private int i;
    private com.ycloud.gpuimagefilter.param.v j;
    private int k;
    private com.ycloud.gpuimagefilter.param.k l;
    private int m;
    private com.ycloud.gpuimagefilter.param.g n;
    private int o;
    private com.ycloud.gpuimagefilter.param.h p;
    private int q;
    private int r;
    private int s;
    private MediaFilterContext t;
    private RecordConfig u;
    private k0 v;

    public l0(RecordConfig r2, MediaFilterContext r3) {
        int r0 = com.ycloud.gpuimagefilter.utils.m.a;
        this.c = r0;
        this.e = r0;
        this.g = r0;
        this.i = r0;
        this.k = r0;
        this.m = r0;
        this.o = r0;
        this.q = r0;
        this.r = r0;
        this.s = r0;
        this.a = h.r().i();
        this.u = r2;
        this.t = r3;
    }

    private String v(String r7) {
        JSONObject r8 = z(r7);
        String r2 = "";
        int r3 = r8.getInt("filter_count");     // Catch: JSONException -> L13
        JSONArray r9 = r8.getJSONArray("filter_list");     // Catch: JSONException -> L13
        int r4 = r3 - 1;     // Catch: JSONException -> L13
    L4:
        if (r4 < 0) goto L15;
        JSONObject r5 = r9.getJSONObject(r4);     // Catch: JSONException -> L13
        if (r5.isNull("ext_data") == true) goto L12;
        JSONObject r6 = r5.getJSONObject("ext_data");     // Catch: JSONException -> L13
        if (r6.isNull("LUTPath") == true) goto L12;
        r2 = r6.getString("LUTPath");     // Catch: JSONException -> L13
        if (r2.length() > 0) goto L15;
    L12:
        r4 = r4 - 1;
    L15:
        return r2;
    L13:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[Capture]effect json exception:" + e.toString());
        e.printStackTrace();
        goto L15
    }

    private int x(int r4) {
        int r0 = com.ycloud.gpuimagefilter.utils.q.d();
        ArrayList<Integer> r1 = this.b;
        if (r1 == null) goto L14;
        if (r1.size() == 0) goto L14;
        int r2 = 0;
    L8:
        if (r2 >= this.b.size()) goto L14;
        if (r4 == this.b.get(r2).intValue()) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        r0 = com.ycloud.gpuimagefilter.utils.q.i(r0, 536870912);
        com.ycloud.toolbox.log.c.l("RecordFilterSessionWrapper", "getZOrderIDByFilterType find filterType=" + r4);
    L14:
        if (r4 != 24) goto L19;
        return 536870911;
    L19:
        return r0;
    }

    private JSONObject z(String r6) {
        JSONObject r0 = new JSONObject();
        FileInputStream r1 = new FileInputStream(r6);     // Catch: IOException -> L13
        InputStreamReader r7 = new InputStreamReader(r1, "UTF-8");     // Catch: IOException -> L13
        BufferedReader r2 = new BufferedReader(r7);     // Catch: IOException -> L13
        StringBuilder r3 = new StringBuilder();     // Catch: IOException -> L13
    L4:
        String r4 = r2.readLine();     // Catch: IOException -> L13
        if (r4 == null) goto L7;
        r3.append(r4);     // Catch: IOException -> L13
        goto L4
    L7:
        r1.close();     // Catch: IOException -> L13
        r7.close();     // Catch: IOException -> L13
        r2.close();     // Catch: IOException -> L13
    L20:
        return new JSONObject(r3.toString());
    L10:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[Capture]config json exception:" + e.toString());     // Catch: IOException -> L13
        e.printStackTrace();     // Catch: IOException -> L13
        return r0;
    L13:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[Capture]IO exception:" + e.toString());
        e.printStackTrace();
        return r0;
    }

    public void A() {
        int r0 = this.c;
        if (r0 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        this.a.l(r0);
        this.c = com.ycloud.gpuimagefilter.utils.m.a;
        return;
    }

    public void B(int r3) {
        com.ycloud.toolbox.log.c.l("RecordFilterSessionWrapper", "[PlayerFilter]removeFilter, filterId=" + r3);
        if (r3 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        this.a.l(r3);
        return;
    }

    public void C() {
        int r0 = this.k;
        if (r0 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        this.a.l(r0);
        this.k = com.ycloud.gpuimagefilter.utils.m.a;
        return;
    }

    public void D() {
        int r0 = this.e;
        if (r0 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        this.a.l(r0);
        this.e = com.ycloud.gpuimagefilter.utils.m.a;
        return;
    }

    public void E() {
        int r0 = this.q;
        if (r0 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        this.a.l(r0);
        this.q = com.ycloud.gpuimagefilter.utils.m.a;
        return;
    }

    public void F() {
        this.a.n();
    }

    public void G(k0 r1) {
        this.v = r1;
    }

    public void H(int r4, Map<Integer, Object> r5) {
        if (r4 == com.ycloud.gpuimagefilter.utils.m.a) goto L21;
        k r0 = this.a;
        if (r0 == null) goto L21;
        List<com.ycloud.gpuimagefilter.param.c> r1 = r0.h(r4);
        if (r1 != null) goto L11;
        com.ycloud.toolbox.log.c.e("RecordFilterSessionWrapper", "updateFilterConf error, paramLilst is null");
        return;
    L11:
        com.ycloud.gpuimagefilter.param.c r2 = r1.get(0);
        if (r2 != null) goto L15;
        com.ycloud.toolbox.log.c.e("RecordFilterSessionWrapper", "updateFilterConf error, param is null");
        return;
    L15:
        r2.mOPType = 0;
        Iterator<Map.Entry<Integer, Object>> r6 = r5.entrySet().iterator();
    L17:
        if (r6.hasNext() == false) goto L19;
        r2.updateWithConf(r6.next());
        goto L17
    L19:
        this.a.j(r4, r2.mParameterID, r2);
        return;
    L21:
        com.ycloud.toolbox.log.c.e("RecordFilterSessionWrapper", "updateFilterConf error, filterId is invalid");
    }

    public void a() {
        if (com.ycloud.gpuimagefilter.utils.m.a != this.c) goto L6;
        this.c = this.a.b(5, "-1", x(5));
        this.d = new com.ycloud.gpuimagefilter.param.d();
        return;
    }

    public int b(int r5, String r6) {
        if (r6 != null) goto L4;
        r6 = "-1";
    L4:
        int r0 = this.a.a(r5, r6);
        int r1 = this.a.d(r0, com.ycloud.gpuimagefilter.param.p.a(r5));
        if (r0 < 0) goto L9;
        com.ycloud.toolbox.log.c.l("RecordFilterSessionWrapper", "addFilter filterId=" + r0 + ",paramId=" + r1 + ",filterType=" + r5 + ",filterGroupType=" + r6);
        return r0;
    L9:
        return com.ycloud.gpuimagefilter.utils.m.a;
    }

    public void c() {
        if (com.ycloud.gpuimagefilter.utils.m.a != this.k) goto L6;
        this.k = this.a.b(27, "-1", x(27));
        this.l = new com.ycloud.gpuimagefilter.param.k();
        return;
    }

    public void d() {
        if (com.ycloud.gpuimagefilter.utils.m.a != this.e) goto L6;
        this.e = this.a.b(6, "-1", x(6));
        this.f = new com.ycloud.gpuimagefilter.param.u();
        return;
    }

    public void e() {
        if (com.ycloud.gpuimagefilter.utils.m.a != this.e) goto L6;
        this.i = this.a.b(29, "-1", x(29));
        this.j = new com.ycloud.gpuimagefilter.param.v();
        return;
    }

    public void f() {
        if (com.ycloud.gpuimagefilter.utils.m.a != this.e) goto L6;
        this.g = this.a.b(28, "-1", x(28));
        this.h = new com.ycloud.gpuimagefilter.param.w();
        return;
    }

    public void g(int r5, int r6) {
        this.q = this.a.b(24, "-1", x(24));
        com.ycloud.gpuimagefilter.param.a0 r0 = new com.ycloud.gpuimagefilter.param.a0();
        r0.a = r5;
        r0.b = r6;
        this.a.d(this.q, r0);
    }

    public void h(float r3) {
        int r0 = this.c;
        if (r0 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        com.ycloud.gpuimagefilter.param.d r1 = this.d;
        r1.a = r3;
        this.a.m(r0, r1);
        return;
    }

    public void i(String r3) {
        int r0 = this.k;
        if (r0 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        com.ycloud.gpuimagefilter.param.k r1 = this.l;
        r1.b = r3;
        this.a.m(r0, r1);
        return;
    }

    public void j(float r3) {
        int r0 = this.k;
        if (r0 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        com.ycloud.gpuimagefilter.param.k r1 = this.l;
        r1.a = r3;
        this.a.m(r0, r1);
        return;
    }

    public void k(float r3) {
        int r0 = this.e;
        if (r0 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        com.ycloud.gpuimagefilter.param.u r1 = this.f;
        r1.a = r3;
        this.a.m(r0, r1);
        return;
    }

    public void l(HashMap<Integer, Float> r3) {
        int r0 = this.i;
        if (r0 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        com.ycloud.gpuimagefilter.param.v r1 = this.j;
        r1.a = r3;
        this.a.m(r0, r1);
        return;
    }

    public void m(HashMap<Integer, Float> r3) {
        int r0 = this.g;
        if (r0 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        com.ycloud.gpuimagefilter.param.w r1 = this.h;
        r1.a = r3;
        this.a.m(r0, r1);
        return;
    }

    public void n() {
        com.ycloud.toolbox.log.c.l("RecordFilterSessionWrapper", "[PlayerFilter]clearFilterActions.");
        this.a.e();
    }

    public boolean o() {
        if (this.c == com.ycloud.gpuimagefilter.utils.m.a) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean p() {
        if (this.k == com.ycloud.gpuimagefilter.utils.m.a) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean q() {
        if (this.e == com.ycloud.gpuimagefilter.utils.m.a) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean r() {
        if (this.i == com.ycloud.gpuimagefilter.utils.m.a) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean s() {
        if (this.g == com.ycloud.gpuimagefilter.utils.m.a) goto L5;
        return true;
    L5:
        return false;
    }

    public float t() {
        com.ycloud.gpuimagefilter.param.d r0 = this.d;
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        return r0.a;
    }

    public String u() {
        com.ycloud.gpuimagefilter.param.g r0 = this.n;
        if (r0 != null) goto L6;
        return "";
    L6:
        if (r0.c != 1.0f) goto L10;
        String r2 = r0.a;
        if (r2 == null) goto L10;
        return v(r2);
    L10:
        String r1 = r0.b;
        if (r1 != null) goto L13;
        return "";
    L13:
        return v(r1);
    }

    public int w() {
        return this.a.i();
    }

    public void y() {
        int r0 = this.o;
        if (r0 == com.ycloud.gpuimagefilter.utils.m.a) goto L6;
        com.ycloud.gpuimagefilter.param.h r1 = this.p;
        int r2 = r1.d + 1;
        r1.d = r2;
        r1.d = r2 % 2;
        this.a.m(r0, r1);
        return;
    }
}
