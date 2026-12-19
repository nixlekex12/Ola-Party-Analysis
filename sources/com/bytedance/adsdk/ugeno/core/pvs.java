package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private long Jd;
    private long NB;
    private float icD;
    private String pvs;
    private String sUS;
    private List<C0198pvs> vG;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.pvs$pvs, reason: collision with other inner class name */
    public static class C0198pvs {
        private long Jd;
        private String Mxy;
        private String NB;
        private String Wyp;
        private float icD;
        private long pvs;
        private float sUS;
        private float[] so;
        private String vG;
        private float yiw;

        public C0198pvs() {
        }

        public static C0198pvs pvs(JSONObject r9, com.bytedance.adsdk.ugeno.component.icD r10) {
            Context r0 = null;
            if (r9 != null) goto L5;
            return null;
        L5:
            C0198pvs r1 = new C0198pvs();
            r1.pvs(r9.optLong("duration"));
            String r2 = r9.optString("loop");
            if (TextUtils.equals("infinite", r2) == false) goto L48;
            float r3 = -1.0f;
        L8:
            r1.pvs(r3);
        L12:
            r1.pvs(r9.optString("loopMode"));
            r1.icD(r9.optString("type"));
            if (TextUtils.equals(r1.NB(), "ripple") == false) goto L15;
            r1.vG(r9.optString("rippleColor"));
        L15:
            View r4 = r10.Mxy();
            if (r4 == null) goto L19;
            r0 = r4.getContext();
        L19:
            if (TextUtils.equals(r1.NB(), "backgroundColor") == false) goto L23;
            String r5 = com.bytedance.adsdk.ugeno.pvs.vG.pvs(r9.optString("valueTo"), r10.Wyp());
            int r6 = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r9.optString("valueFrom"));
            int r7 = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r5);
            r1.icD(r6);
            float r8 = r7;
        L21:
            r1.vG(r8);
        L31:
            r1.Jd(r9.optString("interpolator"));
            r1.icD(com.bytedance.adsdk.ugeno.icD.vG.pvs(com.bytedance.adsdk.ugeno.pvs.vG.pvs(r9.optString("startDelay"), r10.Wyp()), 0));
            JSONArray r11 = r9.optJSONArray("values");
            if (r11 != null) goto L34;
        L47:
            return r1;
        L34:
            if (r11.length() <= 0) goto L47;
            float[] r12 = new float[r11.length()];
            int r13 = 0;
            if (TextUtils.equals(r1.NB(), "translateX") == false) goto L38;
        L39:
            if (r0 != null) goto L41;
        L44:
            if (r13 >= r11.length()) goto L46;
            r12[r13] = (float) r11.optDouble(r13);
            r13 = r13 + 1;
        L46:
            r1.pvs(r12);
        L41:
            if (r13 >= r11.length()) goto L46;
            r12[r13] = com.bytedance.adsdk.ugeno.icD.so.pvs(r0, (float) r11.optDouble(r13));
            r13 = r13 + 1;
            goto L41
        L38:
            if (TextUtils.equals(r1.NB(), "translateY") == false) goto L44;
        L23:
            if (TextUtils.equals(r1.NB(), "translateX") == false) goto L25;
        L26:
            if (r0 != null) goto L50;
        L30:
            r1.icD((float) r9.optDouble("valueFrom"));
            r8 = (float) r9.optDouble("valueTo");
            goto L21
        L50:
            float r14 = com.bytedance.adsdk.ugeno.icD.so.pvs(r0, (float) r9.optDouble("valueFrom"));     // Catch: Exception -> L29
            float r15 = com.bytedance.adsdk.ugeno.icD.so.pvs(r0, (float) r9.optDouble("valueTo"));     // Catch: Exception -> L29
            r1.icD(r14);     // Catch: Exception -> L29
            r1.vG(r15);     // Catch: Exception -> L29
        L29:
            Log.e("animation", "animation ");
            goto L31
        L25:
            if (TextUtils.equals(r1.NB(), "translateY") == false) goto L30;
        L48:
            r1.pvs(Float.parseFloat(r2));     // Catch: NumberFormatException -> L11
        L11:
            r3 = 0.0f;
            goto L8
        }

        public long Jd() {
            return this.Jd;
        }

        public void Jd(String r1) {
            this.Mxy = r1;
        }

        public String Mxy() {
            return this.Mxy;
        }

        public String NB() {
            return this.NB;
        }

        public String Wyp() {
            return this.Wyp;
        }

        public float icD() {
            return this.icD;
        }

        public void icD(float r1) {
            this.sUS = r1;
        }

        public void icD(long r1) {
            this.Jd = r1;
        }

        public void icD(String r1) {
            this.NB = r1;
        }

        public long pvs() {
            return this.pvs;
        }

        public void pvs(float r1) {
            this.icD = r1;
        }

        public void pvs(long r1) {
            this.pvs = r1;
        }

        public void pvs(String r1) {
            this.vG = r1;
        }

        public void pvs(float[] r1) {
            this.so = r1;
        }

        public float sUS() {
            return this.sUS;
        }

        public float[] so() {
            return this.so;
        }

        public String vG() {
            return this.vG;
        }

        public void vG(float r1) {
            this.yiw = r1;
        }

        public void vG(String r1) {
            this.Wyp = r1;
        }

        public float yiw() {
            return this.yiw;
        }
    }

    public pvs() {
    }

    public static pvs pvs(String r2, com.bytedance.adsdk.ugeno.component.icD r3) {
        if (TextUtils.isEmpty(r2) == false) goto L8;
        return null;
    L8:
        return pvs(new JSONObject(r2), r3);
    L7:
        return null;
    }

    public static pvs pvs(JSONObject r1, com.bytedance.adsdk.ugeno.component.icD r2) {
        return pvs(r1, null, r2);
    }

    public static pvs pvs(JSONObject r6, JSONObject r7, com.bytedance.adsdk.ugeno.component.icD r8) {
        if (r6 != null) goto L5;
        return null;
    L5:
        pvs r0 = new pvs();
        r0.pvs(r6.optString("ordering"));
        String r1 = r6.optString("loop");
        if (TextUtils.equals("infinite", r1) == false) goto L23;
        float r2 = -1.0f;
    L8:
        r0.pvs(r2);
    L12:
        r0.pvs(r6.optLong("duration", 0));
        r0.icD(com.bytedance.adsdk.ugeno.icD.vG.pvs(com.bytedance.adsdk.ugeno.pvs.vG.pvs(r6.optString("startDelay"), r8.Wyp()), 0));
        r0.icD(r6.optString("loopMode"));
        JSONArray r9 = r6.optJSONArray("animators");
        if (r9 == null) goto L22;
        ArrayList r3 = new ArrayList();
        int r4 = 0;
    L16:
        if (r4 >= r9.length()) goto L21;
        JSONObject r5 = r9.optJSONObject(r4);
        if (r7 == null) goto L20;
        com.bytedance.adsdk.ugeno.icD.icD.pvs(r7, r5);
    L20:
        r3.add(C0198pvs.pvs(r5, r8));
        r4 = r4 + 1;
        goto L16
    L21:
        r0.pvs(r3);
    L22:
        return r0;
    L23:
        r0.pvs(Float.parseFloat(r1));     // Catch: NumberFormatException -> L11
    L11:
        r2 = 0.0f;
        goto L8
    }

    public long Jd() {
        return this.Jd;
    }

    public long NB() {
        return this.NB;
    }

    public float icD() {
        return this.icD;
    }

    public void icD(long r1) {
        this.NB = r1;
    }

    public void icD(String r1) {
        this.sUS = r1;
    }

    public String pvs() {
        return this.pvs;
    }

    public void pvs(float r1) {
        this.icD = r1;
    }

    public void pvs(long r1) {
        this.Jd = r1;
    }

    public void pvs(String r1) {
        this.pvs = r1;
    }

    public void pvs(List<C0198pvs> r1) {
        this.vG = r1;
    }

    public String sUS() {
        return this.sUS;
    }

    public List<C0198pvs> vG() {
        return this.vG;
    }
}
