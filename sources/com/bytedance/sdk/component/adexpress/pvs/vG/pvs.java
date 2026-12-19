package com.bytedance.sdk.component.adexpress.pvs.vG;

import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private List<C0207pvs> Jd;
    private icD NB;
    private String icD;
    private String pvs;
    private Map<String, pvs> sUS;
    private String vG;

    public static class icD {
        private String icD;
        private String pvs;
        private List<Pair<String, String>> vG;

        public icD() {
        }

        static /* synthetic */ String icD(icD r0) {
            return r0.icD;
        }

        static /* synthetic */ String pvs(icD r0) {
            return r0.pvs;
        }

        public List<Pair<String, String>> icD() {
            return this.vG;
        }

        public void icD(String r1) {
            this.icD = r1;
        }

        public String pvs() {
            return this.pvs;
        }

        public void pvs(String r1) {
            this.pvs = r1;
        }

        public void pvs(List<Pair<String, String>> r1) {
            this.vG = r1;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.pvs.vG.pvs$pvs, reason: collision with other inner class name */
    public static class C0207pvs {
        private String icD;
        private String pvs;
        private int vG;

        public C0207pvs() {
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof C0207pvs) == false) goto L16;
            String r0 = this.pvs;
            if (r0 == null) goto L14;
            C0207pvs r5 = (C0207pvs) r4;
            if (r0.equals(r5.pvs()) == false) goto L14;
            String r1 = this.icD;
            if (r1 == null) goto L14;
            if (r1.equals(r5.icD()) == false) goto L14;
            return true;
        L14:
            return false;
        L16:
            return super.equals(r4);
        }

        public String icD() {
            return this.icD;
        }

        public void icD(String r1) {
            this.icD = r1;
        }

        public String pvs() {
            return this.pvs;
        }

        public void pvs(int r1) {
            this.vG = r1;
        }

        public void pvs(String r1) {
            this.pvs = r1;
        }

        public int vG() {
            return this.vG;
        }
    }

    public pvs() {
        this.sUS = new ConcurrentHashMap();
    }

    public static pvs Jd(String r2) {
        if (r2 != null) goto L8;
        return null;
    L8:
        return pvs(new JSONObject(r2));
    L7:
        return null;
    }

    public static pvs pvs(JSONObject r10) {
        if (r10 != null) goto L5;
        return null;
    L5:
        pvs r1 = new pvs();
        r1.pvs(r10.optString("name"));
        r1.icD(r10.optString("version"));
        r1.vG(r10.optString("main"));
        JSONArray r2 = r10.optJSONArray("resources");
        ArrayList r3 = new ArrayList();
        if (r2 != null) goto L8;
    L13:
        r1.pvs(r3);
        JSONObject r4 = r10.optJSONObject("engines");     // Catch: Exception -> L23
        if (r4 == null) goto L26;
        Iterator<String> r5 = r4.keys();     // Catch: Exception -> L23
    L18:
        if (r5.hasNext() == false) goto L26;
        String r6 = r5.next();     // Catch: Exception -> L23
        pvs r7 = pvs(r4.optJSONObject(r6));     // Catch: Exception -> L23
        if (r7 == null) goto L18;
        r1.pvs().put(r6, r7);     // Catch: Exception -> L23
    L26:
        if (r10.has("resources_archive") == false) goto L38;
        JSONObject r11 = r10.optJSONObject("resources_archive");
        if (r11 == null) goto L38;
        icD r8 = new icD();
        r8.pvs(r11.optString(RemoteMessageConst.Notification.URL));
        r8.icD(r11.optString("md5"));
        JSONObject r12 = r11.optJSONObject("map");
        if (r12 == null) goto L36;
        Iterator<String> r9 = r12.keys();
        ArrayList r13 = new ArrayList();
    L33:
        if (r9.hasNext() == false) goto L35;
        String r14 = r9.next();
        r13.add(new Pair(r14, r12.optString(r14)));
        goto L33
    L35:
        r8.pvs(r13);
    L36:
        r1.pvs(r8);
    L38:
        if (r1.yiw() == true) goto L41;
        return null;
    L41:
        return r1;
    L23:
        e = move-exception;
        e.getMessage();
        goto L26
    L8:
        if (r2.length() <= 0) goto L13;
        int r15 = 0;
    L11:
        if (r15 >= r2.length()) goto L13;
        JSONObject r16 = r2.optJSONObject(r15);
        C0207pvs r17 = new C0207pvs();
        r17.pvs(r16.optString(RemoteMessageConst.Notification.URL));
        r17.icD(r16.optString("md5"));
        r17.pvs(r16.optInt("level"));
        r3.add(r17);
        r15 = r15 + 1;
        goto L11
    }

    public String Jd() {
        return this.vG;
    }

    public String Mxy() {
        if (yiw() == false) goto L8;
        JSONObject r0 = so();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.toString();
    L8:
        return null;
    }

    public icD NB() {
        return this.NB;
    }

    public String icD() {
        return this.pvs;
    }

    public void icD(String r1) {
        this.icD = r1;
    }

    public Map<String, pvs> pvs() {
        return this.sUS;
    }

    public void pvs(icD r1) {
        this.NB = r1;
    }

    public void pvs(String r1) {
        this.pvs = r1;
    }

    public void pvs(List<C0207pvs> r1) {
        if (r1 != null) goto L4;
        r1 = new ArrayList();
    L4:
        this.Jd = r1;
    }

    public List<C0207pvs> sUS() {
        if (this.Jd != null) goto L6;
        this.Jd = new ArrayList();
    L6:
        return this.Jd;
    }

    public JSONObject so() {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L29
        r0.putOpt("name", icD());     // Catch: Throwable -> L29
        r0.putOpt("version", vG());     // Catch: Throwable -> L29
        r0.putOpt("main", Jd());     // Catch: Throwable -> L29
        JSONArray r1 = new JSONArray();     // Catch: Throwable -> L29
        if (sUS() == null) goto L9;
        Iterator<C0207pvs> r2 = sUS().iterator();     // Catch: Throwable -> L29
    L7:
        if (r2.hasNext() == false) goto L9;
        C0207pvs r5 = r2.next();     // Catch: Throwable -> L29
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L29
        r6.putOpt(RemoteMessageConst.Notification.URL, r5.pvs());     // Catch: Throwable -> L29
        r6.putOpt("md5", r5.icD());     // Catch: Throwable -> L29
        r6.putOpt("level", Integer.valueOf(r5.vG()));     // Catch: Throwable -> L29
        r1.put(r6);     // Catch: Throwable -> L29
    L9:
        r0.putOpt("resources", r1);     // Catch: Throwable -> L29
        if (this.sUS.isEmpty() == true) goto L19;
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L29
        boolean r4 = false;
        Iterator<String> r7 = this.sUS.keySet().iterator();     // Catch: Throwable -> L29
    L13:
        if (r7.hasNext() == false) goto L17;
        String r8 = r7.next();     // Catch: Throwable -> L29
        pvs r9 = this.sUS.get(r8);     // Catch: Throwable -> L29
        if (r9 == null) goto L13;
        r3.put(r8, r9.so());     // Catch: Throwable -> L29
        r4 = true;
        goto L13
    L17:
        if (r4 == false) goto L19;
        r0.put("engines", r3);     // Catch: Throwable -> L29
    L19:
        icD r10 = NB();     // Catch: Throwable -> L29
        if (r10 == null) goto L28;
        JSONObject r11 = new JSONObject();     // Catch: Throwable -> L29
        r11.put(RemoteMessageConst.Notification.URL, icD.pvs(r10));     // Catch: Throwable -> L29
        r11.put("md5", icD.icD(r10));     // Catch: Throwable -> L29
        JSONObject r12 = new JSONObject();     // Catch: Throwable -> L29
        List<Pair<String, String>> r13 = r10.icD();     // Catch: Throwable -> L29
        if (r13 == null) goto L27;
        Iterator<Pair<String, String>> r14 = r13.iterator();     // Catch: Throwable -> L29
    L25:
        if (r14.hasNext() == false) goto L27;
        Pair<String, String> r15 = r14.next();     // Catch: Throwable -> L29
        r12.put((String) r15.first, r15.second);     // Catch: Throwable -> L29
    L27:
        r11.put("map", r12);     // Catch: Throwable -> L29
        r0.putOpt("resources_archive", r11);     // Catch: Throwable -> L29
    L28:
        return r0;
    L29:
        return null;
    }

    public String vG() {
        return this.icD;
    }

    public void vG(String r1) {
        this.vG = r1;
    }

    public boolean yiw() {
        if (TextUtils.isEmpty(Jd()) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(vG()) == false) goto L7;
        return false;
    L7:
        if (TextUtils.isEmpty(icD()) == true) goto L13;
        return true;
    L13:
        return false;
    }
}
