package com.bytedance.sdk.component.sUS.pvs.Jd.pvs;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs implements com.bytedance.sdk.component.sUS.pvs.Jd.pvs {
    private byte Jd;
    private String Mxy;
    private long NB;
    private byte Wyp;
    private icD icD;
    private int kj;
    protected JSONObject pvs;
    private String qh;
    private long sUS;
    private String so;
    private byte vG;
    private long yiw;

    private pvs() {
    }

    public pvs(String r1, icD r2) {
        this.Mxy = r1;
        this.icD = r2;
    }

    public pvs(String r1, JSONObject r2) {
        this.Mxy = r1;
        this.pvs = r2;
    }

    public static com.bytedance.sdk.component.sUS.pvs.Jd.pvs vG(String r3) {
        JSONObject r0 = new JSONObject(r3);     // Catch: JSONException -> L4
        int r4 = r0.optInt("type");     // Catch: JSONException -> L4
        int r1 = r0.optInt(RemoteMessageConst.Notification.PRIORITY);     // Catch: JSONException -> L4
        pvs r2 = new pvs();     // Catch: JSONException -> L4
        r2.pvs((byte) r4);     // Catch: JSONException -> L4
        r2.icD((byte) r1);     // Catch: JSONException -> L4
        r2.pvs(r0.optJSONObject("event"));     // Catch: JSONException -> L4
        r2.pvs(r0.optString("localId"));     // Catch: JSONException -> L4
        r2.icD(r0.optString("genTime"));     // Catch: JSONException -> L4
        r2.pvs(r0.optInt("channel"));     // Catch: JSONException -> L4
        return r2;
    L4:
        return null;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public byte Jd() {
        return this.vG;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public long Mxy() {
        return this.sUS;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public byte NB() {
        return this.Jd;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public int Wyp() {
        return this.kj;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public byte icD() {
        return this.Wyp;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public void icD(byte r1) {
        this.Jd = r1;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public void icD(long r1) {
        this.sUS = r1;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public void icD(String r1) {
        this.so = r1;
    }

    public String kj() {
        return this.so;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public icD pvs() {
        return this.icD;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public void pvs(byte r1) {
        this.vG = r1;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public void pvs(int r1) {
        this.kj = r1;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public void pvs(long r1) {
        this.NB = r1;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public void pvs(String r1) {
        this.Mxy = r1;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public void pvs(JSONObject r1) {
        this.pvs = r1;
    }

    public String qh() {
        return this.qh;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public String sUS() {
        if (TextUtils.isEmpty(this.Mxy) == true) goto L8;
        JSONObject r0 = new JSONObject();
        r0.put("localId", this.Mxy);     // Catch: Throwable -> L10
        r0.put("event", yiw());     // Catch: Throwable -> L10
        r0.put("genTime", kj());     // Catch: Throwable -> L10
        r0.put(RemoteMessageConst.Notification.PRIORITY, this.Jd);     // Catch: Throwable -> L10
        r0.put("type", this.vG);     // Catch: Throwable -> L10
        r0.put("channel", this.kj);     // Catch: Throwable -> L10
    L7:
        return r0.toString();
    L8:
        return null;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public long so() {
        return this.NB;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public String vG() {
        return this.Mxy;
    }

    public void vG(byte r1) {
        this.Wyp = r1;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public void vG(long r1) {
        this.yiw = r1;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.Jd.pvs
    public synchronized JSONObject yiw() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.pvs != null) goto L8;
        icD r0 = this.icD;     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        this.pvs = r0.pvs(qh());     // Catch: Throwable -> L11
    L8:
        JSONObject r1 = this.pvs;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    }
}
