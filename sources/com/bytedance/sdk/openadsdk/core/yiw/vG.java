package com.bytedance.sdk.openadsdk.core.yiw;

import com.bytedance.sdk.openadsdk.core.model.cR;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    protected com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD Jd;
    protected String Mxy;
    protected String NB;
    private String Wyp;
    protected int icD;
    private cR kj;
    protected int pvs;
    private final AtomicBoolean qh;
    protected List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> sUS;
    protected String so;
    protected com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs vG;
    protected List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.yiw.vG$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.values().length];
            pvs = r0;
            r0[com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.icD.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            pvs[com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.pvs.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            pvs[com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.vG.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public vG(int r3, int r4, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r5, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD r6, String r7, List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r8, List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r9, String r10) {
        this.sUS = new ArrayList();
        this.yiw = new ArrayList();
        this.qh = new AtomicBoolean(false);
        this.pvs = r3;
        this.icD = r4;
        this.vG = r5;
        this.Jd = r6;
        this.NB = r7;
        this.sUS = r8;
        this.yiw = r9;
        this.so = r10;
        this.Mxy = "endcard_click";
    }

    public static vG icD(JSONObject r12) {
        if (r12 != null) goto L5;
        return null;
    L5:
        int r2 = r12.optInt("width");
        int r3 = r12.optInt("height");
        String r0 = r12.optString("creativeType", com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.pvs.toString());
        String r1 = r12.optString("resourceType", com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.pvs.toString());
        String r6 = r12.optString("contentUrl");
        String r9 = r12.optString("clickThroughUri");
        JSONArray r4 = r12.optJSONArray("clickTrackers");
        JSONArray r13 = r12.optJSONArray("creativeViewTrackers");
        ArrayList r7 = new ArrayList();
        int r5 = 0;
        int r8 = 0;
    L7:
        if (r8 >= r4.length()) goto L9;
        r7.add(new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r4.optString(r8)).pvs());
        r8 = r8 + 1;
        goto L7
    L9:
        ArrayList r10 = new ArrayList();
    L11:
        if (r5 >= r13.length()) goto L14;
        r10.add(new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r13.optString(r5)).pvs());
        r5 = r5 + 1;
        goto L11
    L14:
        return new vG(r2, r3, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.valueOf(r0), com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.valueOf(r1), r6, r7, r10, r9);
    }

    public static float pvs(int r0, int r1, int r2, int r3, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD r4, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r5) {
        if (r1 == 0) goto L7;
        if (r3 == 0) goto L9;
        float r6 = r0;
        float r7 = r2;
        return pvs(r4, r5) / ((Math.abs((r6 / r1) - (r7 / r3)) + Math.abs((r6 - r7) / r6)) + 1.0f);
    L9:
        return 0.0f;
    L7:
        return 0.0f;
    }

    private static float pvs(com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD r3, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r4) {
        int r5 = AnonymousClass1.pvs[r3.ordinal()];
        if (r5 == 1) goto L13;
        if (r5 != 2) goto L7;
        return 1.2f;
    L7:
        if (r5 == 3) goto L9;
        return 0.0f;
    L9:
        return 1.0f;
    L13:
        if (com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.vG.equals(r4) == false) goto L16;
        return 1.0f;
    L16:
        if (com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.icD.equals(r4) == false) goto L19;
        return 0.8f;
    L19:
        return 0.0f;
    }

    public String Jd() {
        int r0 = AnonymousClass1.pvs[this.Jd.ordinal()];
        if (r0 != 1) goto L5;
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r1 = this.vG;
        if (r1 != com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.icD) goto L18;
        StringBuilder r2 = new StringBuilder("<html><head></head><body style=\"margin:0;padding:0\"><img src=\"");
        r2.append(this.NB);
        String r3 = "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
    L10:
        r2.append(r3);
        return r2.toString();
    L18:
        if (r1 != com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.vG) goto L20;
        r2 = new StringBuilder("<script src=\"");
        r2.append(this.NB);
        r3 = "\"></script>";
        goto L10
    L20:
        return null;
    L5:
        if (r0 == 2) goto L13;
        if (r0 != 3) goto L22;
        r2 = new StringBuilder("<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"");
        r2.append(this.pvs);
        r2.append("\" height=\"");
        r2.append(this.icD);
        r2.append("\" src=\"");
        r2.append(this.NB);
        r3 = "\"></iframe>";
        goto L10
    L22:
        return null;
    L13:
        return this.NB;
    }

    public String NB() {
        if (this.Jd == com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.icD) goto L5;
        return null;
    L5:
        if (this.vG == com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.icD) goto L7;
        return null;
    L7:
        return this.NB;
    }

    public int icD() {
        return this.pvs;
    }

    public void icD(long r4) {
        if (this.qh.compareAndSet(false, true) == false) goto L6;
        com.bytedance.sdk.openadsdk.core.yiw.icD.vG.icD(this.yiw, null, r4, this.Wyp);
        return;
    }

    public JSONObject pvs() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("width", this.pvs);
        r0.put("height", this.icD);
        r0.put("creativeType", this.vG.toString());
        r0.put("resourceType", this.Jd.toString());
        r0.put("contentUrl", this.NB);
        r0.put("clickThroughUri", this.so);
        r0.put("clickTrackers", com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.sUS));
        r0.put("creativeViewTrackers", com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.yiw));
        return r0;
    }

    public void pvs(long r7) {
        com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.sUS, null, r7, this.Wyp, new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.icD(this.Mxy, this.kj));
    }

    public void pvs(cR r1) {
        this.kj = r1;
    }

    public void pvs(String r1) {
        this.Wyp = r1;
    }

    public String sUS() {
        return this.NB;
    }

    public int vG() {
        return this.icD;
    }
}
