package com.bytedance.sdk.component.sUS.pvs.sUS;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class sUS implements NB {
    private Context pvs;

    public sUS(Context r1) {
        this.pvs = r1;
    }

    public static String icD() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS.NB
    public void icD(Jd r5) {
        ContentValues r0 = new ContentValues();
        r0.put("id", r5.pvs());
        r0.put(RemoteMessageConst.Notification.URL, r5.icD());
        r0.put("replaceholder", Integer.valueOf(r5.vG() ? 1 : 0));
        r0.put("retry", Integer.valueOf(r5.Jd()));
        r0.put("error_code", r5.yiw());
        r0.put("error_msg", r5.Mxy());
        r0.put("url_type", Integer.valueOf(r5.NB()));
        r0.put("ad_id", r5.sUS());
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(this.pvs, "trackurl", r0, "id=?", new String[]{r5.pvs()});
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS.NB
    public Jd pvs(String r12) {
        Cursor r13 = com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(this.pvs, "trackurl", null, "id=?", new String[]{r12}, null, null, null);
        if (r13 != null) goto L5;
    L24:
        if (r13 == null) goto L26;
        r13.close();
    L26:
        return null;
    L5:
        if (r13.moveToFirst() == false) goto L24;
        String r4 = r13.getString(r13.getColumnIndex("id"));     // Catch: Throwable -> L18
        String r5 = r13.getString(r13.getColumnIndex(RemoteMessageConst.Notification.URL));     // Catch: Throwable -> L18
        if (r13.getInt(r13.getColumnIndex("replaceholder")) <= 0) goto L9;
        boolean r6 = true;
    L10:
        int r0 = r13.getInt(r13.getColumnIndex("retry"));     // Catch: Throwable -> L18
        int r7 = r13.getInt(r13.getColumnIndex("url_type"));     // Catch: Throwable -> L18
        String r8 = r13.getString(r13.getColumnIndex("ad_id"));     // Catch: Throwable -> L18
        String r2 = r13.getString(r13.getColumnIndex("error_code"));     // Catch: Throwable -> L18
        String r9 = r13.getString(r13.getColumnIndex("error_msg"));     // Catch: Throwable -> L18
        Jd r10 = new Jd(r4, r5, r6, r7, r8);     // Catch: Throwable -> L18
        r10.pvs(r0);     // Catch: Throwable -> L18
        if (TextUtils.isEmpty(r2) == true) goto L14;
        r10.pvs(r2);     // Catch: Throwable -> L18
    L14:
        if (TextUtils.isEmpty(r9) == true) goto L16;
        r10.icD(r9);     // Catch: Throwable -> L18
    L16:
        r13.close();
        return r10;
    L9:
        r6 = false;
    L18:
        th = move-exception;
        th.getMessage();     // Catch: Throwable -> L21
        r13.close();
        r13 = null;
    L21:
        th = move-exception;
        r13.close();
        throw th;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS.NB
    public List<Jd> pvs() {
        LinkedList r0 = new LinkedList();
        Cursor r1 = com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(this.pvs, "trackurl", null, null, null, null, null, null);
        if (r1 != null) goto L25;
    L24:
        return r0;
    L25:
        if (r1.moveToNext() == false) goto L18;
        String r4 = r1.getString(r1.getColumnIndex("id"));     // Catch: Throwable -> L19
        String r5 = r1.getString(r1.getColumnIndex(RemoteMessageConst.Notification.URL));     // Catch: Throwable -> L19
        if (r1.getInt(r1.getColumnIndex("replaceholder")) <= 0) goto L9;
        boolean r6 = true;
    L10:
        int r2 = r1.getInt(r1.getColumnIndex("retry"));     // Catch: Throwable -> L19
        int r7 = r1.getInt(r1.getColumnIndex("url_type"));     // Catch: Throwable -> L19
        String r8 = r1.getString(r1.getColumnIndex("ad_id"));     // Catch: Throwable -> L19
        String r9 = r1.getString(r1.getColumnIndex("error_code"));     // Catch: Throwable -> L19
        String r10 = r1.getString(r1.getColumnIndex("error_msg"));     // Catch: Throwable -> L19
        Jd r11 = new Jd(r4, r5, r6, r7, r8);     // Catch: Throwable -> L19
        r11.pvs(r2);     // Catch: Throwable -> L19
        if (TextUtils.isEmpty(r9) == true) goto L14;
        r11.pvs(r9);     // Catch: Throwable -> L19
    L14:
        if (TextUtils.isEmpty(r10) == true) goto L16;
        r11.icD(r10);     // Catch: Throwable -> L19
    L16:
        r0.add(r11);     // Catch: Throwable -> L19
        goto L25
    L9:
        r6 = false;
        goto L10
    L18:
        r1.close();
    L19:
        r1.close();     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        r1.close();
        throw th;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS.NB
    public void pvs(Jd r4) {
        ContentValues r0 = new ContentValues();
        r0.put("id", r4.pvs());
        r0.put(RemoteMessageConst.Notification.URL, r4.icD());
        r0.put("replaceholder", Integer.valueOf(r4.vG() ? 1 : 0));
        r0.put("retry", Integer.valueOf(r4.Jd()));
        r0.put("url_type", Integer.valueOf(r4.NB()));
        r0.put("ad_id", r4.sUS());
        r0.put("error_code", r4.yiw());
        r0.put("error_msg", r4.Mxy());
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(this.pvs, "trackurl", r0);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS.NB
    public void vG(Jd r4) {
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(this.pvs, "trackurl", "id=?", new String[]{r4.pvs()});
    }
}
