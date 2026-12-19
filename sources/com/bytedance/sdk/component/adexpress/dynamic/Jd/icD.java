package com.bytedance.sdk.component.adexpress.dynamic.Jd;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.icD.Ju;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    private double Jd;
    private Ju Mxy;
    private double NB;
    public Map<String, vG> icD;
    public Map<String, vG> pvs;
    private int sUS;
    private String so;
    public Map<String, vG> vG;
    private double yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.Jd.icD$icD, reason: collision with other inner class name */
    static class C0204icD {
        double Jd;
        float NB;
        int icD;
        float pvs;
        int vG;

        C0204icD() {
        }

        static JSONObject pvs(C0204icD r4) {
            JSONObject r0 = new JSONObject();
            r0.put("fontSize", r4.pvs);     // Catch: JSONException -> L5
            r0.put("letterSpacing", r4.icD);     // Catch: JSONException -> L5
            r0.put("lineHeight", r4.Jd);     // Catch: JSONException -> L5
            r0.put("maxWidth", r4.NB);     // Catch: JSONException -> L5
            r0.put("fontWeight", r4.vG);     // Catch: JSONException -> L5
        L4:
            return r0;
        }
    }

    static class pvs implements Cloneable {
        boolean icD;
        float pvs;
        float vG;

        pvs() {
        }

        public Object clone() {
            return (pvs) super.clone();
        L4:
            return null;
        }
    }

    static class vG {
        float icD;
        float pvs;

        public vG() {
        }

        public vG(float r1, float r2) {
            this.pvs = r1;
            this.icD = r2;
        }

        public String toString() {
            return "UnitSize{width=" + this.pvs + ", height=" + this.icD + '}';
        }
    }

    public icD(double r3, int r5, double r6, String r8, Ju r9) {
        this.pvs = new HashMap();
        this.icD = new HashMap();
        this.vG = new HashMap();
        this.Jd = Math.random();
        this.NB = r3;
        this.sUS = r5;
        this.yiw = r6;
        this.so = r8;
        this.Mxy = r9;
    }

    private String Jd(List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r5) {
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L4:
        if (r1 >= r5.size()) goto L10;
        String r2 = r5.get(r1).vG();
        int r3 = r5.size() - 1;
        r0.append(r2);
        if (r1 >= r3) goto L8;
        r0.append("-");
    L8:
        r1 = r1 + 1;
        goto L4
    L10:
        return r0.toString();
    }

    private void Jd(com.bytedance.sdk.component.adexpress.dynamic.vG.so r3) {
        String r0 = NB(r3);
        this.pvs.remove(r0);
        List<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r4 = r3.vA();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.size() <= 0) goto L13;
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r5 = r4.iterator();
    L9:
        if (r5.hasNext() == false) goto L14;
        vG(r5.next());
        goto L9
    L14:
        return;
    }

    private vG NB(com.bytedance.sdk.component.adexpress.dynamic.vG.so r3, float r4, float r5) {
        String r0 = r3.vG() + "_" + r4 + "_" + r5;
        if (this.vG.containsKey(r0) == true) goto L5;
        vG r6 = sUS(r3, r4, r5);
        this.vG.put(r0, r6);
        return r6;
    L5:
        return this.vG.get(r0);
    }

    private String NB(com.bytedance.sdk.component.adexpress.dynamic.vG.so r1) {
        return r1.vG();
    }

    private vG icD(List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r4, float r5, float r6) {
        vG r0 = pvs(r4);
        if (r0 != null) goto L5;
    L8:
        vG r1 = vG(r4, r5, r6);
        pvs(r4, r1);
        return r1;
    L5:
        if (r0.pvs == 0.0f) goto L7;
        return r0;
    L7:
        if (r0.icD == 0.0f) goto L8;
        return r0;
    }

    private boolean icD(com.bytedance.sdk.component.adexpress.dynamic.vG.so r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (TextUtils.equals(r3.Wyp().NB().CvL(), "flex") == false) goto L10;
        return true;
    L10:
        return vG(r3);
    }

    private boolean icD(List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r8) {
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r0 = r8.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (TextUtils.equals(r0.next().Wyp().NB().Gp(), "flex") == false) goto L4;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return true;
    L11:
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r9 = r8.iterator();
    L12:
        boolean r2 = false;
    L14:
        if (r9.hasNext() == false) goto L28;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r3 = r9.next();
        if (TextUtils.equals(r3.Wyp().NB().Gp(), "auto") == false) goto L14;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r4 = r3.vA();
        if (r4 == null) goto L14;
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r5 = r4.iterator();
        int r6 = 0;
    L21:
        if (r5.hasNext() == false) goto L14;
        List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r7 = r5.next();
        r6 = r6 + 1;
        if (icD(r7) == false) goto L12;
        if (r6 != r7.size()) goto L21;
        r2 = true;
        goto L21
    L28:
        return r2;
    L8:
        r1 = false;
        goto L9
    }

    private vG pvs(String r18, C0204icD r19, boolean r20, boolean r21, int r22, com.bytedance.sdk.component.adexpress.dynamic.vG.so r23) {
        JSONObject r1 = C0204icD.pvs(r19);
        return qh.pvs(r18, r23.Wyp().icD(), r1.toString(), r20, r21, r22, r23, this.NB, this.sUS, this.yiw, this.so, this.Mxy);
    }

    private void pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.so r2, vG r3) {
        String r4 = NB(r2);
        this.pvs.put(r4, r3);
    }

    private void pvs(List<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r9, float r10, float r11) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (r9.size() <= 0) goto L39;
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r0 = r9.iterator();
        int r1 = 0;
        boolean r2 = false;
    L8:
        if (r0.hasNext() == false) goto L12;
        if (pvs(r0.next(), false) == false) goto L8;
        r2 = true;
        goto L8
    L12:
        ArrayList r3 = new ArrayList();
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r4 = r9.iterator();
    L14:
        if (r4.hasNext() == false) goto L20;
        List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r5 = r4.next();
        pvs r6 = new pvs();
        boolean r7 = pvs(r5, !r2);
        vG r8 = icD(r5, r10, r11);
        if (r7 == false) goto L18;
        float r12 = 1.0f;
    L19:
        r6.pvs = r12;
        r6.icD = !r7;
        r3.add(r6);
        goto L14
    L18:
        r12 = r8.icD;
        goto L19
    L20:
        List<pvs> r13 = Wyp.pvs(r11, r3);
    L22:
        if (r1 >= r9.size()) goto L40;
        if (((pvs) r3.get(r1)).pvs == r13.get(r1).pvs) goto L26;
        List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r14 = r9.get(r1);
        vG(r14);
        icD(r14, r10, r13.get(r1).pvs);
    L26:
        r1 = r1 + 1;
        goto L22
    L40:
        return;
    }

    private void pvs(List<pvs> r6, float r7, List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r8) {
        Iterator<pvs> r0 = r6.iterator();
        float r1 = 0.0f;
    L4:
        if (r0.hasNext() == false) goto L9;
        pvs r2 = r0.next();
        if (r2.icD == false) goto L4;
        r1 = r1 + r2.pvs;
        goto L4
    L9:
        if (r1 <= r7) goto L29;
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
    L12:
        if (r4 >= r8.size()) goto L19;
        if (r6.get(r4).icD == false) goto L18;
        if (r8.get(r4).OT() == false) goto L18;
        r5 = r5 + 1;
    L18:
        r4 = r4 + 1;
        goto L12
    L19:
        if (r5 <= 0) goto L43;
        float r9 = (float) (Math.ceil(((r1 - r7) / r5) * 1000.0f) / 1000.0d);
    L22:
        if (r3 >= r8.size()) goto L44;
        pvs r10 = r6.get(r3);
        if (r10.icD == false) goto L28;
        if (r8.get(r3).OT() == false) goto L28;
        r10.pvs -= r9;
    L28:
        r3 = r3 + 1;
        goto L22
    L44:
        return;
    L43:
        return;
    }

    private void pvs(List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r2, vG r3) {
        String r4 = Jd(r2);
        this.icD.put(r4, r3);
    }

    private boolean pvs(List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r9, boolean r10) {
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r0 = r9.iterator();
    L4:
        if (r0.hasNext() == false) goto L19;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r1 = r0.next();
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r4 = r1.Wyp().NB();
        String r5 = r4.CvL();
        if (TextUtils.equals(r5, "flex") == true) goto L7;
        if (r10 == false) goto L4;
        if (TextUtils.equals(r4.Gp(), "flex") == false) goto L17;
        if (TextUtils.equals(r4.CvL(), "scale") == false) goto L17;
        if (com.bytedance.sdk.component.adexpress.dynamic.vG.NB.pvs.get(r1.Wyp().icD()).intValue() == 7) goto L7;
    L17:
        if (TextUtils.equals(r5, "flex") == false) goto L4;
    L7:
        boolean r11 = true;
    L20:
        if (r11 == false) goto L22;
        return true;
    L22:
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r12 = r9.iterator();
    L24:
        if (r12.hasNext() == false) goto L28;
        if (vG(r12.next()) == false) goto L24;
        return true;
    L28:
        return false;
    L19:
        r11 = false;
        goto L20
    }

    private vG sUS(com.bytedance.sdk.component.adexpress.dynamic.vG.so r13, float r14, float r15) {
        new vG();
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r16 = r13.Wyp().NB();
        r13.Wyp().vG();
        r16.OyE();
        float r0 = r16.cR();
        int r1 = r16.cnN();
        double r2 = r16.BSi();
        int r4 = r16.joF();
        boolean r8 = r16.SE();
        boolean r9 = r16.thO();
        int r10 = r16.yWX();
        C0204icD r7 = new C0204icD();
        r7.pvs = r0;
        r7.icD = r1;
        r7.vG = r4;
        r7.Jd = r2;
        r7.NB = r14;
        return pvs(r13.Wyp().vG(), r7, r8, r9, r10, r13);
    }

    private vG vG(List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r13, float r14, float r15) {
        Jd(r13);
        vG r0 = new vG();
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r16 = r13.iterator();
    L4:
        if (r16.hasNext() == false) goto L15;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r3 = r16.next();
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r5 = r3.Wyp().NB();
        if (r5.qd() != 1) goto L8;
    L9:
        r1.add(r3);
    L11:
        if (r5.qd() == 1) goto L4;
        if (r5.qd() == 2) goto L4;
        r2.add(r3);
        goto L4
    L8:
        if (r5.qd() != 2) goto L11;
    L15:
        Iterator r17 = r1.iterator();
    L17:
        if (r17.hasNext() == false) goto L20;
        vG((com.bytedance.sdk.component.adexpress.dynamic.vG.so) r17.next(), r14, r15);
        goto L17
    L20:
        if (r2.size() > 0) goto L22;
        return r0;
    L22:
        ArrayList r18 = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r4 = r2.iterator();
    L24:
        if (r4.hasNext() == false) goto L26;
        r18.add(Float.valueOf(vG(r4.next(), r14, r15).pvs));
        goto L24
    L26:
        ArrayList r6 = new ArrayList();
        int r7 = 0;
        int r8 = 0;
    L27:
        float r9 = 0.0f;
        if (r8 >= r2.size()) goto L50;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r10 = r2.get(r8);
        String r11 = r10.Wyp().NB().Gp();
        float r12 = r10.so();
        boolean r19 = TextUtils.equals(r11, "flex");
        if (TextUtils.equals(r11, "auto") == false) goto L42;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r20 = r10.vA();
        if (r20 != null) goto L34;
    L41:
        r19 = false;
        goto L42
    L34:
        if (r20.size() <= 0) goto L41;
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r21 = r20.iterator();
    L37:
        if (r21.hasNext() == false) goto L41;
        if (icD(r21.next()) == false) goto L37;
        r19 = true;
    L42:
        pvs r22 = new pvs();
        if (r19 == true) goto L46;
        r12 = ((Float) r18.get(r8)).floatValue();
    L46:
        r22.pvs = r12;
        r22.icD = !r19;
        if (r19 == false) goto L49;
        r9 = ((Float) r18.get(r8)).floatValue();
    L49:
        r22.vG = r9;
        r6.add(r22);
        r8 = r8 + 1;
        goto L27
    L50:
        pvs(r6, r14, r2);
        List<pvs> r110 = Wyp.pvs(r14, r6);
        int r23 = 0;
        float r24 = 0.0f;
    L52:
        if (r23 >= r2.size()) goto L57;
        r24 = r24 + r110.get(r23).pvs;
        if (((Float) r18.get(r23)).floatValue() == r110.get(r23).pvs) goto L56;
        Jd(r2.get(r23));
    L56:
        r23 = r23 + 1;
        goto L52
    L57:
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r111 = r2.iterator();
        int r25 = 0;
        boolean r26 = false;
    L59:
        if (r111.hasNext() == false) goto L66;
        r25 = r25 + 1;
        if (icD(r111.next()) == false) goto L62;
        if (r25 != r2.size()) goto L59;
        r26 = true;
        goto L59
    L62:
        r26 = false;
    L66:
        if (r26 == false) goto L68;
        r9 = r15;
    L68:
        ArrayList r112 = new ArrayList();
        int r27 = 0;
    L70:
        if (r27 >= r2.size()) goto L75;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r28 = r2.get(r27);
        vG r29 = vG(r28, r110.get(r27).pvs, r15);
        if (icD(r28) == true) goto L74;
        r9 = Math.max(r9, r29.icD);
    L74:
        r112.add(r29);
        r27 = r27 + 1;
        goto L70
    L75:
        ArrayList r113 = new ArrayList();
        Iterator r114 = r112.iterator();
    L77:
        if (r114.hasNext() == false) goto L79;
        r113.add(Float.valueOf(((vG) r114.next()).icD));
        goto L77
    L79:
        if (r26 == false) goto L81;
    L88:
        r0.pvs = r24;
        r0.icD = r9;
        return r0;
    L81:
        if (r7 >= r2.size()) goto L88;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r115 = r2.get(r7);
        if (icD(r115) == false) goto L87;
        if (((Float) r113.get(r7)).floatValue() == r9) goto L87;
        Jd(r115);
        vG(r115, r110.get(r7).pvs, r9);
    L87:
        r7 = r7 + 1;
        goto L81
    }

    private void vG(List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() <= 0) goto L12;
        String r0 = Jd(r3);
        this.icD.remove(r0);
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L13;
        Jd(r4.next());
        goto L8
    L13:
        return;
    }

    private boolean vG(com.bytedance.sdk.component.adexpress.dynamic.vG.so r4) {
        if (r4.cR() == false) goto L6;
        return false;
    L6:
        if (TextUtils.equals(r4.Wyp().NB().CvL(), "auto") == true) goto L8;
        return false;
    L8:
        List<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r5 = r4.vA();
        if (r5 != null) goto L11;
    L28:
        return false;
    L11:
        if (r5.size() <= 0) goto L28;
        if (r5.size() != 1) goto L22;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r6 = r5.get(0).iterator();
    L17:
        if (r6.hasNext() == false) goto L21;
        if (icD(r6.next()) == true) goto L17;
        return false;
    L21:
        return true;
    L22:
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r7 = r5.iterator();
    L24:
        if (r7.hasNext() == false) goto L28;
        if (pvs(r7.next(), true) == false) goto L24;
        return true;
    }

    public vG Jd(com.bytedance.sdk.component.adexpress.dynamic.vG.so r21, float r22, float r23) {
        vG r3 = new vG();
        float r4 = 0.0f;
        if (r23 > 0.0f) goto L5;
    L67:
        r3.pvs = 0.0f;
        r3.icD = 0.0f;
        return r3;
    L5:
        if (r22 <= 0.0f) goto L67;
        if (r21.cR() == true) goto L10;
        float r5 = r21.so();
        float r6 = r21.Mxy();
        float r7 = r21.bNS();
        float r8 = r21.mnm();
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r9 = r21.Wyp().NB();
        String r10 = r9.Gp();
        String r11 = r9.CvL();
        if (TextUtils.equals(r10, "flex") == false) goto L14;
    L17:
        float r12 = r22;
    L18:
        float r13 = r12 - r7;
        if (TextUtils.equals(r11, "scale") == false) goto L24;
        float r14 = Math.round(r13 / r6) + r8;
        if (r14 <= r23) goto L30;
        r13 = Math.round((r23 - r8) * r6);
    L29:
        r14 = r23;
    L30:
        float r15 = r14 - r8;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r16 = r21.vA();
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r17 = r16.iterator();
        float r18 = 0.0f;
        float r19 = 0.0f;
    L32:
        if (r17.hasNext() == false) goto L42;
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r110 = r17;
        List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r111 = r17.next();
        vG r112 = r3;
        vG r20 = icD(r111, r13, r15);
        if (icD(r111) == false) goto L36;
        r4 = r4 + 1.0f;
    L37:
        float r113 = r4;
        if (r21.Wyp().icD().equals("carousel") == false) goto L40;
        r19 = Math.max(r21.Mxy(), r20.icD);
    L41:
        r3 = r112;
        r17 = r110;
        r4 = r113;
        goto L32
    L40:
        r19 = r19 + r20.icD;
        goto L41
    L36:
        r18 = Math.max(r18, r20.pvs);
        goto L37
    L42:
        vG r114 = r3;
        if (TextUtils.equals(r10, "auto") == false) goto L53;
        if (r4 != r16.size()) goto L47;
        r13 = r22;
        goto L53
    L47:
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r24 = r16.iterator();
    L49:
        if (r24.hasNext() == false) goto L51;
        List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r25 = r24.next();
        vG(r25);
        icD(r25, r18, r15);
        goto L49
    L51:
        r13 = r18;
    L53:
        if (TextUtils.equals(r11, "auto") == false) goto L59;
        if (r19 > r23) goto L57;
        r15 = r19;
    L65:
        r114.pvs = Math.min(r13 + r7, r22);
        r114.icD = Math.min(r15 + r8, r23);
        return r114;
    L57:
        pvs(r16, r13, r15);
        goto L65
    L59:
        if (TextUtils.equals(r11, "fixed") == true) goto L63;
        if (TextUtils.equals(r11, "flex") == false) goto L65;
    L63:
        if (r15 >= r19) goto L65;
    L24:
        if (TextUtils.equals(r11, "auto") == true) goto L29;
        if (TextUtils.equals(r11, "flex") == true) goto L29;
        r14 = Math.min(r6, r23);
        goto L30
    L14:
        if (TextUtils.equals(r10, "auto") == true) goto L17;
        r12 = Math.min(r5, r22);
        goto L18
    L10:
        return pvs(r21, r22, r23);
    }

    public vG icD(com.bytedance.sdk.component.adexpress.dynamic.vG.so r3, float r4, float r5) {
        vG r0 = new vG();
        if (r3.Wyp().NB() != null) goto L5;
        return r0;
    L5:
        vG r6 = NB(r3, r4, r5);
        float r1 = r6.pvs;
        float r7 = r6.icD;
        r0.pvs = Math.min(r1, r4);
        r0.icD = Math.min(r7, r5);
        return r0;
    }

    public vG pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.so r2) {
        String r3 = NB(r2);
        return this.pvs.get(r3);
    }

    public vG pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.so r13, float r14, float r15) {
        if (TextUtils.isEmpty(r13.Wyp().vG()) == false) goto L9;
        if (r13.Wyp().NB().Zm() != null) goto L9;
        return new vG(0.0f, 0.0f);
    L9:
        if (TextUtils.equals(r13.Wyp().icD(), "creative-playable-bait") == true) goto L11;
        float r0 = r13.so();
        float r1 = r13.Mxy();
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r2 = r13.Wyp().NB();
        String r3 = r2.Gp();
        String r4 = r2.CvL();
        float r5 = r13.Ju();
        float r6 = r13.IP();
        float r7 = r13.bNS();
        float r8 = r13.mnm();
        if (TextUtils.equals(r3, "fixed") == false) goto L19;
        r14 = Math.min(r0, r14);
        if (TextUtils.equals(r4, "auto") == false) goto L30;
    L16:
        vG r16 = icD(r13, r14 - r7, r15 - r8);
    L17:
        r1 = r16.icD + r8;
    L30:
        if (TextUtils.equals(r4, "scale") == false) goto L36;
        float r17 = Math.round((r14 - r5) / r1) + r6;
        if (r17 <= r15) goto L34;
        r14 = Math.round((r15 - r6) * r1) + r5;
    L42:
        vG r18 = new vG();
        r18.pvs = r14;
        r18.icD = r15;
        return r18;
    L34:
        r15 = r17;
        goto L42
    L36:
        if (TextUtils.equals(r4, "fixed") == false) goto L39;
        r15 = Math.min(r1 + r6, r15);
        goto L42
    L39:
        if (TextUtils.equals(r4, "flex") == true) goto L42;
        r15 = r1;
        goto L42
    L19:
        if (TextUtils.equals(r3, "auto") == false) goto L24;
        r16 = icD(r13, r14 - r7, r15 - r8);
        r14 = r16.pvs + r7;
        if (TextUtils.equals(r4, "auto") == false) goto L30;
    L24:
        if (TextUtils.equals(r3, "flex") == true) goto L26;
        r14 = r0;
        goto L30
    L26:
        if (TextUtils.equals(r4, "auto") == false) goto L30;
    L11:
        return new vG(0.0f, 0.0f);
    }

    public vG pvs(List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r2) {
        String r3 = Jd(r2);
        return this.icD.get(r3);
    }

    public void pvs() {
        this.vG.clear();
        this.pvs.clear();
        this.icD.clear();
    }

    public vG vG(com.bytedance.sdk.component.adexpress.dynamic.vG.so r4, float r5, float r6) {
        if (r4 != null) goto L5;
        return null;
    L5:
        vG r0 = pvs(r4);
        if (r0 != null) goto L8;
    L11:
        vG r1 = Jd(r4, r5, r6);
        pvs(r4, r1);
        return r1;
    L8:
        if (r0.pvs == 0.0f) goto L10;
        return r0;
    L10:
        if (r0.icD == 0.0f) goto L11;
        return r0;
    }
}
