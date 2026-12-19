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
public class pvs extends vG {
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Jd;
    protected List<String> pvs;
    private final Context vG;

    public pvs(Context r2, com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r3) {
        super(r2);
        this.pvs = new ArrayList();
        this.vG = r2;
        this.Jd = r3;
        if (r3 != null) goto L6;
        this.Jd = com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs.vG();
        return;
    }

    public static String icD(String r2) {
        return "CREATE TABLE IF NOT EXISTS " + r2 + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    private void icD(int r5, long r6) {
        if (r6 > 0) goto L6;
        if (r5 > 0) goto L6;
        return;
    L6:
        long r0 = System.currentTimeMillis() - r6;
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(NB(), icD(), "gen_time <? OR retry >?", new String[]{String.valueOf(r0), String.valueOf(r5)});
        icD();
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

    public byte Jd() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.vG
    public String icD() {
        com.bytedance.sdk.component.sUS.pvs.pvs.NB r0 = so.yiw().Jd();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.icD();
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

    public int pvs() {
        int r0 = 0;
        Cursor r1 = null;
        r1 = com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(NB(), icD(), new String[]{"count(1)"}, null, null, null, null, null);     // Catch: Throwable -> L9 Exception -> L13
        if (r1 == null) goto L6;
        r1.moveToFirst();     // Catch: Throwable -> L9 Exception -> L13
        r0 = r1.getInt(0);     // Catch: Throwable -> L9 Exception -> L13
    L6:
        if (r1 != null) goto L20;
    L15:
        return r0;
    L20:
        r1.close();     // Catch: Exception -> L16
    L13:
        if (r1 == null) goto L15;
    L9:
        th = move-exception;
        if (r1 != null) goto L18;
    L12:
        throw th;
    L18:
        r1.close();     // Catch: Exception -> L17
        goto L12
    }

    public List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> pvs(int r18, String r19) {
        long r2 = com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs(r18, NB());
        icD();
        if (r2 > 0) goto L5;
        r2 = 1;
    L8:
        String r15 = r19 + " DESC limit " + r2;
        ArrayList r3 = new ArrayList();
        this.pvs.clear();
        long r4 = so.yiw().vA();
        if (r4 <= 0) goto L11;
        String[] r12 = {String.valueOf(System.currentTimeMillis() - r4)};
        String r11 = "gen_time>?";
    L13:
        if (com.bytedance.sdk.component.sUS.pvs.vG.pvs.Jd() == true) goto L15;
    L17:
        String r5 = "id";
        Cursor r0 = com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(NB(), icD(), new String[]{r5, "value", "encrypt"}, r11, r12, null, null, r15);
    L18:
        Cursor r8 = r0;
        if (r8 != null) goto L67;
    L61:
        icD();
        r3.size();
        return r3;
    L67:
        com.bytedance.sdk.component.sUS.pvs.NB r9 = so.yiw().mnm();     // Catch: Throwable -> L56
    L22:
        if (r8.moveToNext() == false) goto L73;
        String r1 = r8.getString(r8.getColumnIndex(r5));     // Catch: Throwable -> L48
        String r10 = r8.getString(r8.getColumnIndex("value"));     // Catch: Throwable -> L48
        int r13 = r8.getInt(r8.getColumnIndex("encrypt"));     // Catch: Throwable -> L48
        if (com.bytedance.sdk.component.sUS.pvs.vG.pvs.Jd() == true) goto L26;
    L29:
        int r14 = 0;
    L31:
        if (r13 != 1) goto L34;
        r10 = r9.pvs(r10);     // Catch: Throwable -> L46
    L46:
        th = th;
    L50:
        th.getMessage();     // Catch: Throwable -> L56
    L34:
        if (TextUtils.isEmpty(r10) == true) goto L35;
        if (r3.size() > 100) goto L73;
        JSONObject r16 = new JSONObject(r10);     // Catch: Throwable -> L46
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs.pvs r17 = new com.bytedance.sdk.component.sUS.pvs.Jd.pvs.pvs(r1, r16);     // Catch: Throwable -> L46
        r17.pvs(Jd());     // Catch: Throwable -> L46
        r17.icD(vG());     // Catch: Throwable -> L46
        if (com.bytedance.sdk.component.sUS.pvs.vG.pvs.Jd() == true) goto L42;
    L44:
        com.bytedance.sdk.component.sUS.pvs.vG.pvs.pvs(r16, r17);     // Catch: Throwable -> L46
        r3.add(r17);     // Catch: Throwable -> L46
        goto L22
    L42:
        if (Jd() != 3) goto L44;
        r17.pvs(r14);     // Catch: Throwable -> L46
        goto L44
    L35:
        this.pvs.add(r1);     // Catch: Throwable -> L46
        goto L22
    L26:
        if (Jd() != 3) goto L29;
        r14 = r8.getInt(r8.getColumnIndex("channel"));     // Catch: Throwable -> L48
    L48:
        th = th;
    L73:
        r8.close();     // Catch: Exception -> L63
        if (this.pvs.isEmpty() == true) goto L61;
        pvs(this.pvs);     // Catch: Exception -> L63
        this.pvs.clear();     // Catch: Exception -> L63
    L56:
        th = move-exception;
        r8.close();     // Catch: Exception -> L64
        if (this.pvs.isEmpty() == true) goto L60;
        pvs(this.pvs);     // Catch: Exception -> L64
        this.pvs.clear();     // Catch: Exception -> L64
    L60:
        throw th;
    L15:
        if (Jd() != 3) goto L17;
        r5 = "id";
        r0 = com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(NB(), icD(), new String[]{"id", "value", "encrypt", "channel"}, r11, r12, null, null, r15);
        goto L18
    L11:
        r11 = null;
        r12 = null;
        goto L13
    L5:
        if (r2 <= 100) goto L8;
        r2 = 100;
        goto L8
    }

    public List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> pvs(String r2) {
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r0 = this.Jd;
        if (r0 != null) goto L7;
        return new ArrayList();
    L7:
        return pvs(r0.icD(), r2);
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

    public boolean pvs(int r6) {
        if (this.Jd != null) goto L5;
        return false;
    L5:
        int r0 = pvs();
        int r2 = this.Jd.pvs();
        icD();
        if (com.bytedance.sdk.component.sUS.pvs.vG.pvs.vG() == false) goto L13;
        if (r6 != 1) goto L9;
    L10:
        if (r0 <= 0) goto L12;
        return true;
    L12:
        return false;
    L9:
        if (r6 == 2) goto L10;
    L13:
        if (r0 < r2) goto L15;
        return true;
    L15:
        return false;
    }

    public byte vG() {
        return 2;
    }
}
