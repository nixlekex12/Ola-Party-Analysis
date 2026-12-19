package com.bytedance.sdk.openadsdk.icD;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs implements com.bytedance.sdk.component.sUS.pvs.Jd.pvs.icD {
    private static final Set<String> Wyp = null;
    private String IP;
    private long Jd;
    private String Ju;
    private int Mxy;
    private long NB;
    private int OT;
    private String bNS;
    private String cR;
    protected final JSONObject icD;
    private JSONObject kj;
    private String mnm;
    private String ny;
    public final String pvs;
    private final AtomicBoolean qh;
    private String rCZ;
    private final String sUS;
    private int so;
    private String uc;
    private String vA;
    private boolean vG;
    private int yiw;
    private com.bytedance.sdk.openadsdk.icD.icD.pvs zM;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.icD.pvs$pvs, reason: collision with other inner class name */
    public static final class C0255pvs {
        private com.bytedance.sdk.openadsdk.icD.icD.icD IP;
        private String Jd;
        private String Ju;
        private String Mxy;
        private String NB;
        private JSONObject Wyp;
        private com.bytedance.sdk.openadsdk.icD.icD.pvs bNS;
        private int cR;
        private String icD;
        private final int kj;
        private final long mnm;
        public int pvs;
        private String qh;
        private String sUS;
        private String so;
        private int vA;
        private String vG;
        private String yiw;
        private boolean zM;

        public C0255pvs(long r2, cR r4) {
            this.vA = -1;
            this.cR = -1;
            this.pvs = -1;
            if (r4 == null) goto L5;
            this.zM = rCZ.icD(r4);
            this.vA = r4.vA();
            this.cR = r4.mnm();
            this.pvs = r4.Ye();
        L5:
            this.mnm = r2;
            this.kj = com.bytedance.sdk.component.utils.mnm.vG(com.bytedance.sdk.openadsdk.core.mnm.pvs());
        }

        static /* synthetic */ int IP(C0255pvs r0) {
            return r0.vA;
        }

        static /* synthetic */ String Jd(C0255pvs r0) {
            return r0.vG;
        }

        static /* synthetic */ JSONObject Ju(C0255pvs r0) {
            return r0.Wyp;
        }

        static /* synthetic */ String Mxy(C0255pvs r0) {
            return r0.Mxy;
        }

        static /* synthetic */ String NB(C0255pvs r0) {
            return r0.Jd;
        }

        static /* synthetic */ String Wyp(C0255pvs r0) {
            return r0.yiw;
        }

        static /* synthetic */ int bNS(C0255pvs r0) {
            return r0.cR;
        }

        static /* synthetic */ com.bytedance.sdk.openadsdk.icD.icD.pvs icD(C0255pvs r0) {
            return r0.bNS;
        }

        static /* synthetic */ String kj(C0255pvs r0) {
            return r0.Ju;
        }

        static /* synthetic */ boolean mnm(C0255pvs r0) {
            return r0.zM;
        }

        static /* synthetic */ String pvs(C0255pvs r0) {
            return r0.icD;
        }

        static /* synthetic */ JSONObject pvs(C0255pvs r0, JSONObject r1) {
            r0.Wyp = r1;
            return r1;
        }

        static /* synthetic */ int qh(C0255pvs r0) {
            return r0.kj;
        }

        static /* synthetic */ String sUS(C0255pvs r0) {
            return r0.NB;
        }

        static /* synthetic */ String so(C0255pvs r0) {
            return r0.so;
        }

        static /* synthetic */ String vG(C0255pvs r0) {
            return r0.sUS;
        }

        static /* synthetic */ String yiw(C0255pvs r0) {
            return r0.qh;
        }

        public C0255pvs Jd(String r1) {
            this.NB = r1;
            return this;
        }

        public C0255pvs NB(String r1) {
            this.so = r1;
            return this;
        }

        public C0255pvs icD(String r1) {
            this.vG = r1;
            return this;
        }

        public C0255pvs pvs(String r1) {
            this.Ju = r1;
            return this;
        }

        public C0255pvs pvs(JSONObject r1) {
            if (r1 != null) goto L4;
            return this;
        L4:
            this.Wyp = r1;
            return this;
        }

        public void pvs(com.bytedance.sdk.openadsdk.icD.icD.pvs r5) {
            this.bNS = r5;
            final pvs r6 = new pvs(this);
            com.bytedance.sdk.openadsdk.icD.icD.icD r0 = this.IP;     // Catch: Throwable -> L8
            if (r0 == null) goto L6;
            r0.pvs(r6.icD, this.mnm);     // Catch: Throwable -> L8
        L15:
            goto L10
        L6:
            new com.bytedance.sdk.openadsdk.icD.icD.vG().pvs(r6.icD, this.mnm);     // Catch: Throwable -> L8
        L10:
            if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L13;
            final String r1 = "dispatchEvent";
            ae.vG(new AnonymousClass1(this, r1, r6));
            return;
        L13:
            com.bytedance.sdk.openadsdk.icD.pvs.Jd.pvs(r6);
        }

        public C0255pvs sUS(String r1) {
            this.Mxy = r1;
            return this;
        }

        public C0255pvs vG(String r1) {
            this.Jd = r1;
            return this;
        }

        public C0255pvs yiw(String r1) {
            this.yiw = r1;
            return this;
        }
    }

    static {
        Wyp = new HashSet(Arrays.asList(new String[]{"insight_log"}));
    }

    pvs(C0255pvs r4) {
        this.sUS = "adiff";
        this.qh = new AtomicBoolean(false);
        this.kj = new JSONObject();
        if (TextUtils.isEmpty(C0255pvs.pvs(r4)) == false) goto L5;
        String r0 = com.bytedance.sdk.openadsdk.utils.rCZ.pvs();
    L6:
        this.pvs = r0;
        this.zM = C0255pvs.icD(r4);
        this.rCZ = C0255pvs.vG(r4);
        this.Ju = C0255pvs.Jd(r4);
        this.IP = C0255pvs.NB(r4);
        if (TextUtils.isEmpty(C0255pvs.sUS(r4)) == false) goto L9;
        String r1 = "app_union";
    L10:
        this.bNS = r1;
        this.uc = C0255pvs.yiw(r4);
        this.mnm = C0255pvs.so(r4);
        this.cR = C0255pvs.Mxy(r4);
        this.vA = C0255pvs.Wyp(r4);
        this.OT = C0255pvs.qh(r4);
        this.ny = C0255pvs.kj(r4);
        if (C0255pvs.Ju(r4) == null) goto L13;
        JSONObject r2 = C0255pvs.Ju(r4);
    L14:
        this.kj = C0255pvs.pvs(r4, r2);
        JSONObject r3 = new JSONObject();
        this.icD = r3;
        if (TextUtils.isEmpty(C0255pvs.kj(r4)) == false) goto L22;
    L20:
        this.yiw = C0255pvs.IP(r4);
        this.so = C0255pvs.bNS(r4);
        this.Mxy = r4.pvs;
        this.vG = C0255pvs.mnm(r4);
        this.NB = System.currentTimeMillis();
        sUS();
        return;
    L22:
        r3.put("app_log_url", C0255pvs.kj(r4));     // Catch: JSONException -> L18
    L18:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("AdEvent", e.getMessage());
        goto L20
    L13:
        r2 = new JSONObject();
        goto L14
    L9:
        r1 = C0255pvs.sUS(r4);
        goto L10
    L5:
        r0 = C0255pvs.pvs(r4);
        goto L6
    }

    public pvs(String r3, JSONObject r4) {
        this.sUS = "adiff";
        this.qh = new AtomicBoolean(false);
        this.kj = new JSONObject();
        this.pvs = r3;
        this.icD = r4;
    }

    private boolean icD(String r5) {
        r5.hashCode();
        byte r3 = -1;
        switch(r5.hashCode()) {
            case 111399750: goto L18;
            case 278118976: goto L14;
            case 278118978: goto L10;
            case 1844205361: goto L6;
            default: goto L21;
        };
    L21:
        switch(r3) {
            case 0: goto L24;
            case 1: goto L24;
            case 2: goto L24;
            case 3: goto L24;
            default: goto L22;
        };
    L22:
        return false;
    L24:
        return true;
    L6:
        if (r5.equals("app_union") == false) goto L21;
        r3 = 3;
        goto L21
    L10:
        if (r5.equals("event_v3") == false) goto L21;
        r3 = 2;
        goto L21
    L14:
        if (r5.equals("event_v1") == false) goto L21;
        r3 = 1;
        goto L21
    L18:
        if (r5.equals("umeng") == false) goto L21;
        r3 = 0;
        goto L21
    }

    private static void pvs(JSONObject r1, String r2) {
        Set<String> r0 = Wyp;     // Catch: Throwable -> L9
        if (r0.contains(r2) == false) goto L5;
        return;
    L5:
        if (r0.contains(r1.get("label")) == true) goto L15;
        r1.putOpt("is_ad_event", "1");     // Catch: Throwable -> L9
        return;
    L15:
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("AdEvent", new Object[]{th});
    }

    private boolean pvs(String r3, String r4, String r5) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        if (TextUtils.equals(r3, "0") == false) goto L8;
        return false;
    L8:
        if (TextUtils.isEmpty(r5) == false) goto L10;
        return false;
    L10:
        r4.hashCode();
        byte r6 = -1;
        switch(r4.hashCode()) {
            case 111399750: goto L26;
            case 278118976: goto L22;
            case 278118978: goto L18;
            case 1844205361: goto L14;
            default: goto L29;
        };
    L29:
        switch(r6) {
            case 0: goto L31;
            case 1: goto L31;
            case 2: goto L31;
            case 3: goto L31;
            default: goto L35;
        };
    L31:
        return true;
    L35:
        return false;
    L14:
        if (r4.equals("app_union") == false) goto L29;
        r6 = 3;
        goto L29
    L18:
        if (r4.equals("event_v3") == false) goto L29;
        r6 = 2;
        goto L29
    L22:
        if (r4.equals("event_v1") == false) goto L29;
        r6 = 1;
        goto L29
    L26:
        if (r4.equals("umeng") == false) goto L29;
        r6 = 0;
        goto L29
    }

    private void sUS() {
        JSONObject r0 = this.kj;
        if (r0 == null) goto L5;
        String r1 = r0.optString("value");
        String r2 = this.kj.optString("category");
        String r3 = this.kj.optString("log_extra");
        if (pvs(this.mnm, this.bNS, this.rCZ) == false) goto L20;
        if (TextUtils.isEmpty(r1) == true) goto L15;
        if (TextUtils.equals(r1, "0") == false) goto L15;
        return;
    L15:
        if (TextUtils.isEmpty(r2) == false) goto L17;
    L42:
        this.Jd = com.bytedance.sdk.openadsdk.icD.pvs.Jd.pvs.incrementAndGet();
        return;
    L17:
        if (icD(r2) == true) goto L42;
        return;
    L20:
        if (TextUtils.isEmpty(r1) == true) goto L24;
        if (TextUtils.equals(r1, "0") == true) goto L24;
    L29:
        if (TextUtils.isEmpty(this.bNS) == true) goto L33;
        if (icD(this.bNS) == false) goto L33;
    L38:
        if (TextUtils.isEmpty(this.rCZ) == false) goto L42;
        if (TextUtils.isEmpty(r3) == false) goto L42;
        return;
    L33:
        if (TextUtils.isEmpty(r2) == false) goto L35;
        return;
    L35:
        if (icD(r2) == true) goto L38;
        return;
    L24:
        if (TextUtils.isEmpty(this.mnm) == false) goto L26;
        return;
    L26:
        if (TextUtils.equals(this.mnm, "0") == false) goto L29;
        return;
    L5:
        if (pvs(this.mnm, this.bNS, this.rCZ) == true) goto L42;
    }

    private void yiw() throws JSONException {
        this.icD.putOpt("app_log_url", this.ny);
        this.icD.putOpt(RemoteMessageConst.Notification.TAG, this.Ju);
        this.icD.putOpt("label", this.IP);
        this.icD.putOpt("category", this.bNS);
        if (TextUtils.isEmpty(this.mnm) == true) goto L8;
        this.icD.putOpt("value", Long.valueOf(Long.parseLong(this.mnm)));     // Catch: NumberFormatException -> L6
    L6:
        this.icD.putOpt("value", 0L);
    L8:
        if (TextUtils.isEmpty(this.cR) == true) goto L13;
        this.icD.putOpt("ext_value", Long.valueOf(Long.parseLong(this.cR)));     // Catch: Exception -> L11
    L13:
        if (TextUtils.isEmpty(this.rCZ) == true) goto L16;
        this.icD.putOpt("log_extra", this.rCZ);
    L16:
        if (TextUtils.isEmpty(this.uc) == false) goto L27;
    L18:
        pvs(this.icD, this.IP);
        this.icD.putOpt("nt", Integer.valueOf(this.OT));     // Catch: Exception -> L26
    L20:
        Iterator<String> r0 = this.kj.keys();
    L22:
        if (r0.hasNext() == false) goto L24;
        String r1 = r0.next();
        Object r2 = this.kj.opt(r1);
        this.icD.putOpt(r1, r2);
        goto L22
    L24:
        return;
    L27:
        this.icD.putOpt("ua_policy", Integer.valueOf(Integer.parseInt(this.uc)));     // Catch: NumberFormatException -> L25
        goto L18
    }

    public String Jd() {
        return this.pvs;
    }

    public boolean NB() {
        if (this.icD != null) goto L5;
        return false;
    L5:
        Set<String> r0 = com.bytedance.sdk.openadsdk.core.mnm.Jd().IP();
        if (r0 != null) goto L8;
        return false;
    L8:
        String r2 = this.icD.optString("label");
        if (TextUtils.isEmpty(r2) == false) goto L16;
        if (TextUtils.isEmpty(this.IP) == false) goto L14;
        return false;
    L14:
        return r0.contains(this.IP);
    L16:
        return r0.contains(r2);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs.icD
    public long icD() {
        return this.Jd;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs.icD
    public long pvs() {
        return this.NB;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs.icD
    public JSONObject pvs(String r1) {
        return vG();
    }

    public JSONObject pvs(boolean r4) {
        JSONObject r0 = vG();
        if (r4 == false) goto L8;
        JSONObject r5 = new JSONObject(r0.toString());     // Catch: JSONException -> L10
        JSONObject r2 = r5.optJSONObject("params");     // Catch: JSONException -> L10
        if (r2 == null) goto L7;
        r2.remove("app_log_url");     // Catch: JSONException -> L10
    L7:
        return r5;
    L8:
        JSONObject r6 = new JSONObject(r0.toString());     // Catch: JSONException -> L10
        r6.remove("app_log_url");     // Catch: JSONException -> L10
        return r6;
    L10:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("AdEvent", e.getMessage());
        return r0;
    }

    public JSONObject vG() {
        if (this.qh.get() == true) goto L5;
        yiw();     // Catch: Throwable -> L59
        if (this.icD.has("ad_extra_data") == false) goto L48;
        Object r1 = this.icD.opt("ad_extra_data");     // Catch: Throwable -> L59
        if (r1 != null) goto L64;
    L56:
        this.qh.set(true);     // Catch: Throwable -> L59
        goto L58
    L64:
    L46:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("AdEvent", new Object[]{"json error", e.getMessage()});     // Catch: Throwable -> L59
        goto L56
    L12:
        if ((r1 instanceof JSONObject) == false) goto L29;
        com.bytedance.sdk.component.utils.Ju.pvs("AdEvent", "ad_extra_data is JSONObject");     // Catch: JSONException -> L46 Throwable -> L59
        if (((JSONObject) r1).has("adiff") == true) goto L17;
        ((JSONObject) r1).put("adiff", this.pvs);     // Catch: JSONException -> L46 Throwable -> L59
    L17:
        if (this.vG == true) goto L19;
    L27:
        this.icD.put("ad_extra_data", r1.toString());     // Catch: JSONException -> L46 Throwable -> L59
        goto L56
    L19:
        if (((JSONObject) r1).has("interaction_method") == true) goto L22;
        ((JSONObject) r1).put("interaction_method", this.yiw);     // Catch: JSONException -> L46 Throwable -> L59
    L22:
        if (((JSONObject) r1).has("real_interaction_method") == true) goto L25;
        ((JSONObject) r1).put("real_interaction_method", this.so);     // Catch: JSONException -> L46 Throwable -> L59
    L25:
        if (((JSONObject) r1).has("image_mode") == true) goto L27;
        ((JSONObject) r1).put("image_mode", this.Mxy);     // Catch: JSONException -> L46 Throwable -> L59
        goto L27
    L29:
        if ((r1 instanceof String) == false) goto L56;
        JSONObject r11 = new JSONObject((String) r1);     // Catch: JSONException -> L46 Throwable -> L59
        if (r11.has("adiff") == true) goto L34;
        r11.put("adiff", this.pvs);     // Catch: JSONException -> L46 Throwable -> L59
    L34:
        if (this.vG == true) goto L36;
    L44:
        this.icD.put("ad_extra_data", r11.toString());     // Catch: JSONException -> L46 Throwable -> L59
        goto L56
    L36:
        if (r11.has("interaction_method") == true) goto L39;
        r11.put("interaction_method", this.yiw);     // Catch: JSONException -> L46 Throwable -> L59
    L39:
        if (r11.has("real_interaction_method") == true) goto L42;
        r11.put("real_interaction_method", this.so);     // Catch: JSONException -> L46 Throwable -> L59
    L42:
        if (r11.has("image_mode") == true) goto L44;
        r11.put("image_mode", this.Mxy);     // Catch: JSONException -> L46 Throwable -> L59
        goto L44
    L48:
        JSONObject r2 = new JSONObject();     // Catch: Throwable -> L59
        r2.put("adiff", this.pvs);     // Catch: JSONException -> L54 Throwable -> L59
        if (this.vG == false) goto L52;
        r2.put("interaction_method", this.yiw);     // Catch: JSONException -> L54 Throwable -> L59
        r2.put("real_interaction_method", this.so);     // Catch: JSONException -> L54 Throwable -> L59
        r2.put("image_mode", this.Mxy);     // Catch: JSONException -> L54 Throwable -> L59
    L52:
        this.icD.put("ad_extra_data", r2.toString());     // Catch: JSONException -> L54 Throwable -> L59
    L54:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("AdEvent", new Object[]{"json error", e.getMessage()});     // Catch: Throwable -> L59
    L58:
        return this.icD;
    L5:
        return this.icD;
    }
}
