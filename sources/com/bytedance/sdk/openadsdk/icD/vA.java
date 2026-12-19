package com.bytedance.sdk.openadsdk.icD;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.cR;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vA implements com.bytedance.sdk.openadsdk.icD.vG.NB {
    private Boolean Jd;
    private Boolean NB;
    private cR icD;
    private String pvs;
    private JSONObject sUS;
    private JSONArray so;
    private Boolean vG;
    private JSONArray yiw;

    protected vA() {
        this.pvs = "embeded_ad";
        Boolean r0 = Boolean.FALSE;
        this.vG = r0;
        this.Jd = r0;
        this.NB = r0;
    }

    public vA(int r2, String r3, cR r4) {
        Boolean r0 = Boolean.FALSE;
        this.vG = r0;
        this.Jd = r0;
        this.NB = r0;
        this.pvs = r3;
        this.icD = r4;
        this.sUS = new JSONObject();
        this.yiw = new JSONArray();
        this.so = new JSONArray();
        pvs(this.sUS, "webview_source", Integer.valueOf(r2));
    }

    static /* synthetic */ JSONArray Jd(vA r0) {
        return r0.so;
    }

    static /* synthetic */ boolean NB(vA r0) {
        return r0.mnm();
    }

    static /* synthetic */ JSONObject icD(vA r0) {
        return r0.sUS;
    }

    private boolean mnm() {
        if (this.NB.booleanValue() == false) goto L5;
        return true;
    L5:
        if (this.Jd.booleanValue() == true) goto L7;
        return false;
    L7:
        if (this.vG.booleanValue() == true) goto L14;
        return false;
    L14:
        return true;
    }

    static /* synthetic */ cR pvs(vA r0) {
        return r0.icD;
    }

    static /* synthetic */ Boolean pvs(vA r0, Boolean r1) {
        r0.Jd = r1;
        return r1;
    }

    static /* synthetic */ void pvs(vA r0, JSONArray r1, Object r2) {
        r0.pvs(r1, r2);
    }

    static /* synthetic */ void pvs(vA r0, JSONObject r1, String r2, Object r3) {
        r0.pvs(r1, r2, r3);
    }

    static /* synthetic */ void pvs(vA r0, JSONObject r1, String r2, Object r3, boolean r4) {
        r0.pvs(r1, r2, r3, r4);
    }

    private void pvs(JSONArray r3, Object r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() >= 10) goto L12;
        r3.put(r4);     // Catch: Exception -> L8
        return;
    L13:
        return;
    }

    private void pvs(JSONObject r2, String r3, Object r4) {
        pvs(r2, r3, r4, true);
    }

    private void pvs(JSONObject r2, String r3, Object r4, boolean r5) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r3) == true) goto L16;
        if (r5 == false) goto L13;
    L10:
        r2.put(r3, r4);     // Catch: Exception -> L12
        return;
    L17:
        return;
    L13:
        if (r2.has(r3) == false) goto L10;
        return;
    }

    static /* synthetic */ String sUS(vA r0) {
        return r0.pvs;
    }

    static /* synthetic */ JSONArray vG(vA r0) {
        return r0.yiw;
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.icD
    public void IP() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass15(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.vG
    public void Jd() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass25(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.pvs
    public void Jd(final String r3) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass17(this, r3));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.icD
    public void Ju() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass14(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.vG
    public void Mxy() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass3(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.sUS
    public void NB() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass26(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.pvs
    public void NB(final String r3) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass18(this, r3));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.getMessage();
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.vG
    public void Wyp() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass4(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.Jd
    public void bNS() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass16(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.Jd
    public void icD() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass12(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.pvs
    public void icD(final int r3, final String r4) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass13(this, r3, r4));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.sUS
    public void icD(final String r3) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass8(this, r3));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.sUS
    public void icD(final String r11, final long r12, final long r14, final int r16) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass6(this, r11, r14, r12, r16));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.sUS
    public void icD(final JSONObject r3) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass9(this, r3));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.NB
    public void kj() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass10(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.Jd
    public void pvs() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass1(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.sUS
    public void pvs(final int r3) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass22(this, r3));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.Jd
    public void pvs(final int r3, final String r4) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass23(this, r3, r4));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.sUS
    public void pvs(final String r3) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass7(this, r3));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.sUS
    public void pvs(final String r11, final long r12, final long r14, final int r16) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass5(this, r11, r14, r12, r16));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.sUS
    public void pvs(final JSONObject r3) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass28(this, r3));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.NB
    public void pvs(boolean r1) {
        this.NB = Boolean.valueOf(r1);
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.NB
    public void qh() {
        this.vG = Boolean.TRUE;
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.sUS
    public void sUS() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass27(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.pvs
    public void sUS(final String r3) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass19(this, r3));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.getMessage();
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.vG
    public void so() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass2(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.icD
    public void vG() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass24(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.pvs
    public void vG(final int r3, final String r4) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass20(this, r3, r4));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.getMessage();
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.pvs
    public void vG(final String r3) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass11(this, r3));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.vG
    public void yiw() {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass29(this));
    }

    @Override // com.bytedance.sdk.openadsdk.icD.vG.pvs
    public void yiw(final String r3) {
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass21(this, r3));
    }
}
