package com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.sUS.pvs.so;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class yiw extends vG {
    protected List<String> pvs;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs vG;

    public yiw(Context r1, com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r2) {
        super(r1);
        this.pvs = new ArrayList();
        this.vG = r2;
        if (r2 != null) goto L6;
        this.vG = com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs.vG();
        return;
    }

    private void icD(int r4, long r5) {
        long r0 = System.currentTimeMillis() - r5;
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(NB(), icD(), "gen_time <? AND retry >?", new String[]{String.valueOf(r0), String.valueOf(r4)});
    }

    private static String pvs(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == true) goto L5;
        return r1;
    L5:
        return r2;
    }

    private static String pvs(String r7, List<?> r8, int r9, boolean r10) {
        if (r10 == false) goto L4;
        String r0 = " IN ";
    L5:
        if (r10 == false) goto L7;
        String r11 = " OR ";
    L8:
        int r12 = Math.min(r9, 1000);
        int r1 = r8.size();
        if ((r1 % r12) != 0) goto L11;
        int r2 = r1 / r12;
    L12:
        StringBuilder r3 = new StringBuilder();
        int r4 = 0;
    L13:
        if (r4 >= r2) goto L19;
        int r5 = r4 * r12;
        String r6 = pvs(TextUtils.join("','", r8.subList(r5, Math.min(r5 + r12, r1))), "");
        if (r4 == 0) goto L17;
        r3.append(r11);
    L17:
        r3.append(r7);
        r3.append(r0);
        r3.append("('");
        r3.append(r6);
        r3.append("')");
        r4 = r4 + 1;
        goto L13
    L19:
        return pvs(r3.toString(), r7 + r0 + "('')");
    L11:
        r2 = (r1 / r12) + 1;
        goto L12
    L7:
        r11 = " AND ";
        goto L8
    L4:
        r0 = " NOT IN ";
        goto L5
    }

    public static String vG(String r2) {
        return "CREATE TABLE IF NOT EXISTS " + r2 + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public int Jd() {
        int r0 = 0;
        Cursor r1 = com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(NB(), icD(), new String[]{"count(1)"}, null, null, null, null, null);     // Catch: Throwable -> L9
        if (r1 != null) goto L19;
    L6:
        if (r1 != null) goto L15;
    L12:
        return r0;
    L15:
        r1.close();     // Catch: Exception -> L13
        goto L12
    L19:
        r1.moveToFirst();     // Catch: Throwable -> L14
        r0 = r1.getInt(0);     // Catch: Throwable -> L14
    L10:
        if (r1 == null) goto L12;
    L9:
        r1 = null;
        goto L10
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.vG
    public String icD() {
        return so.yiw().Jd().Jd();
    }

    public List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> icD(String r2) {
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r0 = this.vG;
        if (r0 != null) goto L7;
        return new ArrayList();
    L7:
        return pvs(r0.icD(), r2);
    }

    public void icD(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.size() == 0) goto L14;
        LinkedList r0 = new LinkedList();
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r1 = r6.next();
        r0.add(r1.vG());
        com.bytedance.sdk.component.sUS.pvs.vG.pvs.Wyp(r1);
        goto L8
    L10:
        icD();
        r0.size();
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(NB(), "DELETE FROM " + icD() + " WHERE " + pvs("id", r0, 1000, true));
        vG(r0);
        return;
    }

    public byte pvs() {
        return 1;
    }

    public List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> pvs(int r11, String r12) {
        long r0 = com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs(r11, NB());
        if (r0 > 0) goto L5;
        r0 = 1;
    L8:
        ArrayList r13 = new ArrayList();
        this.pvs.clear();
        Cursor r2 = com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(NB(), icD(), new String[]{"id", "value", "encrypt"}, null, null, null, null, r12 + " DESC limit " + r0);
        if (r2 != null) goto L42;
    L32:
        return r13;
    L42:
        if (r2.moveToNext() == false) goto L38;
        String r3 = r2.getString(r2.getColumnIndex("id"));     // Catch: Throwable -> L33
        String r4 = r2.getString(r2.getColumnIndex("value"));     // Catch: Throwable -> L33
        if (r2.getInt(r2.getColumnIndex("encrypt")) != 1) goto L16;
        r4 = so.yiw().mnm().pvs(r4);     // Catch: Throwable -> L33
    L16:
        if (TextUtils.isEmpty(r4) == true) goto L17;
        if (r13.size() > 100) goto L38;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs.pvs r5 = new com.bytedance.sdk.component.sUS.pvs.Jd.pvs.pvs(r3, new JSONObject(r4));     // Catch: Throwable -> L33
        r5.icD(vG());     // Catch: Throwable -> L33
        r5.pvs(pvs());     // Catch: Throwable -> L33
        r13.add(r5);     // Catch: Throwable -> L33
        goto L42
    L17:
        this.pvs.add(r3);     // Catch: Throwable -> L33
    L38:
        r2.close();     // Catch: Exception -> L35
        if (this.pvs.isEmpty() == true) goto L32;
        pvs(this.pvs);     // Catch: Exception -> L35
        this.pvs.clear();     // Catch: Exception -> L35
    L27:
        th = move-exception;
        r2.close();     // Catch: Exception -> L34
        if (this.pvs.isEmpty() == true) goto L31;
        pvs(this.pvs);     // Catch: Exception -> L34
        this.pvs.clear();     // Catch: Exception -> L34
    L31:
        throw th;
    L5:
        if (r0 <= 100) goto L8;
        r0 = 100;
        goto L8
    }

    public void pvs(int r1, long r2) {
        icD(r1, r2);
    }

    protected void pvs(List<String> r5) {
        icD();
        r5.size();
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(NB(), "DELETE FROM " + icD() + " WHERE " + pvs("id", r5, 1000, true));
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.thO(), r5.size());
        vG(r5);
    }

    public boolean pvs(int r3) {
        if (this.vG != null) goto L6;
        return false;
    L6:
        if (Jd() < this.vG.pvs()) goto L9;
        return true;
    L9:
        return false;
    }

    public byte vG() {
        return 2;
    }
}
