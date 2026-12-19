package com.bytedance.sdk.openadsdk.core.ugen.pvs;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private static volatile vG icD = null;
    public static int pvs = 20;
    private final LruCache<String, pvs> Jd;
    private final Object vG;

    static {
    }

    private vG() {
        this.vG = new Object();
        final int r1 = pvs;
        this.Jd = new AnonymousClass1(this, r1);
    }

    public static String Jd() {
        return "ALTER TABLE ugen_template ADD COLUMN rit TEXT ";
    }

    private void icD(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (this.Jd.size() > 0) goto L8;
        return;
    L8:
        Object r0 = this.vG;
        monitor-enter(r0);
        this.Jd.remove(r3);     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public static vG pvs() {
        if (icD != null) goto L15;
        monitor-enter(vG.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        icD = new vG();     // Catch: Throwable -> L11
    L9:
        monitor-exit(vG.class);     // Catch: Throwable -> L11
    L15:
        return icD;
    }

    public static String vG() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS ugen_template (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , rit TEXT , update_time TEXT)").toString();
    }

    List<pvs> icD() {
        ArrayList r0 = new ArrayList();
        com.bytedance.sdk.openadsdk.multipro.aidl.vG r1 = new com.bytedance.sdk.openadsdk.multipro.aidl.vG(com.bytedance.sdk.openadsdk.multipro.pvs.pvs.pvs(mnm.pvs(), "ugen_template", null, null, null, null, null, null));
    L25:
        th = move-exception;
        Ju.pvs("UGTmplDbHelper", "getUgenTemplate error", th);     // Catch: Throwable -> L29
    L24:
        r1.close();
        return r0;
    L29:
        th = move-exception;
        r1.close();
        throw th;
    L4:
        if (r1.moveToFirst() == false) goto L24;
    L5:
        int r2 = r1.getColumnIndex("id");     // Catch: Throwable -> L25
        int r3 = r1.getColumnIndex("md5");     // Catch: Throwable -> L25
        int r4 = r1.getColumnIndex(RemoteMessageConst.Notification.URL);     // Catch: Throwable -> L25
        int r5 = r1.getColumnIndex(RemoteMessageConst.DATA);     // Catch: Throwable -> L25
        int r6 = r1.getColumnIndex("update_time");     // Catch: Throwable -> L25
        if (r2 == (-1)) goto L23;
        if (r3 == (-1)) goto L23;
        if (r4 == (-1)) goto L23;
        if (r6 == (-1)) goto L23;
        if (r5 == (-1)) goto L23;
        int r8 = r1.getColumnIndex("rit");     // Catch: Throwable -> L25
        String r9 = null;
        if (r8 == (-1)) goto L14;
        r9 = r1.getString(r8);     // Catch: Throwable -> L25
    L14:
        String r7 = r1.getString(r2);     // Catch: Throwable -> L25
        String r10 = r1.getString(r3);     // Catch: Throwable -> L25
        String r11 = r1.getString(r4);     // Catch: Throwable -> L25
        String r12 = r1.getString(r5);     // Catch: Throwable -> L25
        Long r13 = Long.valueOf(r1.getLong(r6));     // Catch: Throwable -> L25
        pvs r14 = new pvs().pvs(r7).icD(r10).vG(r11).Jd(r12).NB(r9).pvs(r13);     // Catch: Throwable -> L25
        r0.add(r14);     // Catch: Throwable -> L25
        Object r15 = this.vG;     // Catch: Throwable -> L25
        monitor-enter(r15);     // Catch: Throwable -> L25
        this.Jd.put(r7, r14);     // Catch: Throwable -> L19
        monitor-exit(r15);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L23:
        if (r1.moveToNext() == true) goto L5;
        goto L24
    }

    pvs pvs(String r11, String r12) {
        if (TextUtils.isEmpty(r11) == false) goto L5;
        return null;
    L5:
        Object r0 = this.vG;
        monitor-enter(r0);
        pvs r2 = this.Jd.get(r11);     // Catch: Throwable -> L53
        monitor-exit(r0);     // Catch: Throwable -> L53
        if (r2 != null) goto L11;
        com.bytedance.sdk.openadsdk.multipro.aidl.vG r1 = new com.bytedance.sdk.openadsdk.multipro.aidl.vG(com.bytedance.sdk.openadsdk.multipro.pvs.pvs.pvs(mnm.pvs(), "ugen_template", null, "id=? AND md5=?", new String[]{r11, r12}, null, null, null));
    L46:
        th = move-exception;
        Ju.pvs("UGTmplDbHelper", "getGgenTemplate error", th);     // Catch: Throwable -> L50
    L45:
        r1.close();
        return null;
    L50:
        th = move-exception;
        r1.close();
        throw th;
    L17:
        if (r1.moveToFirst() == false) goto L45;
    L18:
        int r13 = r1.getColumnIndex("id");     // Catch: Throwable -> L46
        int r14 = r1.getColumnIndex("md5");     // Catch: Throwable -> L46
        int r3 = r1.getColumnIndex(RemoteMessageConst.Notification.URL);     // Catch: Throwable -> L46
        int r4 = r1.getColumnIndex(RemoteMessageConst.DATA);     // Catch: Throwable -> L46
        int r5 = r1.getColumnIndex("update_time");     // Catch: Throwable -> L46
        if (r13 == (-1)) goto L43;
        if (r14 == (-1)) goto L43;
        if (r3 == (-1)) goto L43;
        if (r5 == (-1)) goto L43;
        if (r4 == (-1)) goto L43;
        int r6 = r1.getColumnIndex("rit");     // Catch: Throwable -> L46
        String r15 = r1.getString(r13);     // Catch: Throwable -> L46
        String r16 = r1.getString(r14);     // Catch: Throwable -> L46
        String r7 = r1.getString(r3);     // Catch: Throwable -> L46
        String r8 = r1.getString(r4);     // Catch: Throwable -> L46
        if (TextUtils.isEmpty(r8) == true) goto L27;
        if (r6 == (-1)) goto L31;
        String r9 = r1.getString(r6);     // Catch: Throwable -> L46
    L32:
        pvs r17 = new pvs().pvs(r15).icD(r16).Jd(r8).vG(r7).NB(r9).pvs(Long.valueOf(r1.getLong(r5)));     // Catch: Throwable -> L46
        Object r10 = this.vG;     // Catch: Throwable -> L46
        monitor-enter(r10);     // Catch: Throwable -> L46
        this.Jd.put(r15, r17);     // Catch: Throwable -> L40
        monitor-exit(r10);     // Catch: Throwable -> L40
    L37:
        if (r1.moveToNext() == true) goto L18;
        r1.close();
        return r17;
    L40:
        th = move-exception;
        throw th;     // Catch: Throwable -> L46
    L31:
        r9 = null;
        goto L32
    L27:
        r1.close();
        return null;
    L43:
        r1.close();
        return null;
    L11:
        if (TextUtils.equals(r12, r2.icD()) == true) goto L14;
        icD(r12);
        return null;
    L14:
        return r2;
    L53:
        th = move-exception;
        throw th;
    }

    Set<pvs> pvs(String r11) {
        if (TextUtils.isEmpty(r11) == false) goto L6;
        return null;
    L6:
        HashSet r0 = new HashSet();
        com.bytedance.sdk.openadsdk.multipro.aidl.vG r1 = new com.bytedance.sdk.openadsdk.multipro.aidl.vG(com.bytedance.sdk.openadsdk.multipro.pvs.pvs.pvs(mnm.pvs(), "ugen_template", null, "rit=?", new String[]{r11}, null, null, null));
    L44:
        th = move-exception;
        Ju.pvs("UGTmplDbHelper", "getUgenTemplateFormRit error", th);     // Catch: Throwable -> L48
    L43:
        r1.close();
        return r0;
    L48:
        th = move-exception;
        r1.close();
        throw th;
    L8:
        if (r1.moveToFirst() == false) goto L43;
    L9:
        int r2 = r1.getColumnIndex("id");     // Catch: Throwable -> L44
        if (r2 == (-1)) goto L42;
        String r3 = r1.getString(r2);     // Catch: Throwable -> L44
        if (TextUtils.isEmpty(r3) == true) goto L42;
        Object r4 = this.vG;     // Catch: Throwable -> L44
        monitor-enter(r4);     // Catch: Throwable -> L44
        pvs r5 = this.Jd.get(r3);     // Catch: Throwable -> L38
        monitor-exit(r4);     // Catch: Throwable -> L38
        if (r5 == null) goto L19;
        r0.add(r5);     // Catch: Throwable -> L44
        goto L42
    L19:
        pvs r6 = new pvs();     // Catch: Throwable -> L44
        int r7 = r1.getColumnIndex(RemoteMessageConst.DATA);     // Catch: Throwable -> L44
        if (r7 == (-1)) goto L42;
        String r8 = r1.getString(r7);     // Catch: Throwable -> L44
        if (TextUtils.isEmpty(r8) == true) goto L42;
        r6.Jd(r8);     // Catch: Throwable -> L44
        r6.pvs(r3);     // Catch: Throwable -> L44
        r6.NB(r11);     // Catch: Throwable -> L44
        int r9 = r1.getColumnIndex("md5");     // Catch: Throwable -> L44
        int r10 = r1.getColumnIndex(RemoteMessageConst.Notification.URL);     // Catch: Throwable -> L44
        int r12 = r1.getColumnIndex("update_time");     // Catch: Throwable -> L44
        if (r9 == (-1)) goto L26;
        r6.icD(r1.getString(r9));     // Catch: Throwable -> L44
    L26:
        if (r10 == (-1)) goto L28;
        r6.vG(r1.getString(r10));     // Catch: Throwable -> L44
    L28:
        if (r12 == (-1)) goto L30;
        r6.pvs(Long.valueOf(r1.getLong(r12)));     // Catch: Throwable -> L44
    L30:
        r0.add(r6);     // Catch: Throwable -> L44
        Object r13 = this.vG;     // Catch: Throwable -> L44
        monitor-enter(r13);     // Catch: Throwable -> L44
        this.Jd.put(r3, r6);     // Catch: Throwable -> L35
        monitor-exit(r13);     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        throw th;     // Catch: Throwable -> L44
    L38:
        th = move-exception;
        throw th;     // Catch: Throwable -> L44
    L42:
        if (r1.moveToNext() == true) goto L9;
        goto L43
    }

    void pvs(pvs r12) {
        if (r12 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r12.pvs()) == false) goto L7;
        return;
    L7:
        com.bytedance.sdk.openadsdk.multipro.aidl.vG r0 = new com.bytedance.sdk.openadsdk.multipro.aidl.vG(com.bytedance.sdk.openadsdk.multipro.pvs.pvs.pvs(mnm.pvs(), "ugen_template", null, "id=?", new String[]{r12.pvs()}, null, null, null));
        if (r0.getCount() <= 0) goto L10;
        boolean r1 = true;
    L28:
        r0.close();     // Catch: Throwable -> L13
    L14:
        ContentValues r2 = new ContentValues();
        r2.put("id", r12.pvs());
        r2.put("md5", r12.icD());
        r2.put(RemoteMessageConst.Notification.URL, r12.vG());
        r2.put(RemoteMessageConst.DATA, r12.NB());
        r2.put("rit", r12.sUS());
        r2.put("update_time", r12.Jd());
        if (r1 == false) goto L17;
        com.bytedance.sdk.openadsdk.multipro.pvs.pvs.pvs(mnm.pvs(), "ugen_template", r2, "id=?", new String[]{r12.pvs()});
    L18:
        Object r3 = this.vG;
        monitor-enter(r3);
        this.Jd.put(r12.pvs(), r12);     // Catch: Throwable -> L23
        monitor-exit(r3);     // Catch: Throwable -> L23
        return;
    L23:
        th = move-exception;
        throw th;
    L17:
        com.bytedance.sdk.openadsdk.multipro.pvs.pvs.pvs(mnm.pvs(), "ugen_template", r2);
        goto L18
    L10:
        r1 = false;
        goto L28
    }

    void pvs(Set<String> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.isEmpty() == true) goto L14;
        String[] r9 = (String[]) r8.toArray(new String[r8.size()]);
        if (r9.length <= 0) goto L13;
        int r0 = r9.length;
        int r2 = 0;
    L9:
        if (r2 >= r0) goto L15;
        String r3 = r9[r2];
        icD(r3);
        com.bytedance.sdk.openadsdk.multipro.pvs.pvs.pvs(mnm.pvs(), "ugen_template", "id=?", new String[]{r3});
        r2 = r2 + 1;
        goto L9
    L15:
        return;
    L13:
        return;
    }
}
