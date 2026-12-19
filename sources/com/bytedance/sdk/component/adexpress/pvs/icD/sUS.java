package com.bytedance.sdk.component.adexpress.pvs.icD;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.bytedance.sdk.component.utils.Ju;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class sUS {
    private static volatile sUS icD = null;
    public static int pvs = 20;
    private final Object Jd;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.component.adexpress.pvs.vG.vG> NB;
    private AtomicBoolean sUS;
    private Set<String> vG;
    private LruCache<String, com.bytedance.sdk.component.adexpress.pvs.vG.icD> yiw;

    static {
    }

    private sUS() {
        this.Jd = new Object();
        this.sUS = new AtomicBoolean(false);
        final int r1 = pvs;
        this.yiw = new AnonymousClass1(this, r1);
        this.vG = Collections.synchronizedSet(new HashSet());
    }

    private void Jd(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        LruCache<String, com.bytedance.sdk.component.adexpress.pvs.vG.icD> r0 = this.yiw;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.size() <= 0) goto L21;
        Object r1 = this.Jd;
        monitor-enter(r1);
        this.yiw.remove(r3);     // Catch: Throwable -> L15
        monitor-exit(r1);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public static sUS pvs() {
        if (icD != null) goto L15;
        monitor-enter(sUS.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        icD = new sUS();     // Catch: Throwable -> L11
    L9:
        monitor-exit(sUS.class);     // Catch: Throwable -> L11
    L15:
        return icD;
    }

    public static void pvs(int r0) {
        pvs = r0;
    }

    public static String vG() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)").toString();
    }

    List<com.bytedance.sdk.component.adexpress.pvs.vG.icD> icD() {
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().icD() != null) goto L6;
        return null;
    L6:
        boolean r0 = this.sUS.get();
        this.sUS.set(true);
        ArrayList r1 = new ArrayList();
        Cursor r3 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().icD().pvs("template_diff_new", null, null, null, null, null, null);
        if (r3 != null) goto L36;
    L35:
        return r1;
    L36:
    L29:
        th = move-exception;
        Ju.pvs("TmplDbHelper", "getTemplate error", th);     // Catch: Throwable -> L32
    L28:
        r3.close();
    L32:
        th = move-exception;
        r3.close();
        throw th;
    L9:
        if (r3.moveToNext() == false) goto L28;
        String r4 = r3.getString(r3.getColumnIndex("rit"));     // Catch: Throwable -> L29
        String r5 = r3.getString(r3.getColumnIndex("id"));     // Catch: Throwable -> L29
        String r6 = r3.getString(r3.getColumnIndex("md5"));     // Catch: Throwable -> L29
        String r7 = r3.getString(r3.getColumnIndex(RemoteMessageConst.Notification.URL));     // Catch: Throwable -> L29
        String r8 = r3.getString(r3.getColumnIndex(RemoteMessageConst.DATA));     // Catch: Throwable -> L29
        String r9 = r3.getString(r3.getColumnIndex("version"));     // Catch: Throwable -> L29
        Long r10 = Long.valueOf(r3.getLong(r3.getColumnIndex("update_time")));     // Catch: Throwable -> L29
        r1.add(new com.bytedance.sdk.component.adexpress.pvs.vG.icD().pvs(r4).icD(r5).vG(r6).Jd(r7).NB(r8).sUS(r9).pvs(r10));     // Catch: Throwable -> L29
        Object r11 = this.Jd;     // Catch: Throwable -> L29
        monitor-enter(r11);     // Catch: Throwable -> L29
        this.yiw.put(r5, (com.bytedance.sdk.component.adexpress.pvs.vG.icD) r1.get(r1.size() - 1));     // Catch: Throwable -> L25
        monitor-exit(r11);     // Catch: Throwable -> L25
        this.vG.add(r5);     // Catch: Throwable -> L29
        if (r0 == true) goto L36;
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().sUS() == null) goto L36;
        if (this.NB != null) goto L21;
        this.NB = new ConcurrentHashMap();     // Catch: Throwable -> L29
    L21:
        if (r5 == null) goto L36;
        if (this.NB.contains(r5) == true) goto L36;
        this.NB.put(r5, new com.bytedance.sdk.component.adexpress.pvs.vG.vG(r4, r5, r6));     // Catch: Throwable -> L29
        goto L36
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    }

    Set<String> icD(String r12) {
        if (TextUtils.isEmpty(r12) == false) goto L5;
    L23:
        return null;
    L5:
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().icD() == null) goto L23;
        HashSet r0 = new HashSet();
        Cursor r13 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().icD().pvs("template_diff_new", null, "rit=?", new String[]{r12}, null, null, null);
        if (r13 == null) goto L23;
    L18:
        e = move-exception;
        Log.e("TmplDbHelper", "", e);     // Catch: Throwable -> L16
    L15:
        r13.close();
        goto L23
    L10:
        if (r13.moveToFirst() == false) goto L15;
    L11:
        r0.add(r13.getString(r13.getColumnIndex("id")));     // Catch: Throwable -> L16 Exception -> L18
        if (r13.moveToNext() == true) goto L11;
        r13.close();
        return r0;
    L16:
        th = move-exception;
        r13.close();
        throw th;
    }

    com.bytedance.sdk.component.adexpress.pvs.vG.icD pvs(String r11) {
        if (TextUtils.isEmpty(r11) == false) goto L5;
    L39:
        return null;
    L5:
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().icD() == null) goto L39;
        Object r0 = this.Jd;
        monitor-enter(r0);
        com.bytedance.sdk.component.adexpress.pvs.vG.icD r2 = this.yiw.get(String.valueOf(r11));     // Catch: Throwable -> L36
        monitor-exit(r0);     // Catch: Throwable -> L36
        if (r2 == null) goto L13;
        return r2;
    L13:
        Cursor r12 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().icD().pvs("template_diff_new", null, "id=?", new String[]{r11}, null, null, null);
        if (r12 != null) goto L42;
    L35:
        return null;
    L42:
    L29:
        th = move-exception;
        Ju.pvs("TmplDbHelper", "getTemplate error", th);     // Catch: Throwable -> L32
    L28:
        r12.close();
    L32:
        th = move-exception;
        r12.close();
        throw th;
    L16:
        if (r12.moveToFirst() == false) goto L28;
    L17:
        String r1 = r12.getString(r12.getColumnIndex("rit"));     // Catch: Throwable -> L29
        String r3 = r12.getString(r12.getColumnIndex("id"));     // Catch: Throwable -> L29
        String r4 = r12.getString(r12.getColumnIndex("md5"));     // Catch: Throwable -> L29
        String r5 = r12.getString(r12.getColumnIndex(RemoteMessageConst.Notification.URL));     // Catch: Throwable -> L29
        String r6 = r12.getString(r12.getColumnIndex(RemoteMessageConst.DATA));     // Catch: Throwable -> L29
        String r7 = r12.getString(r12.getColumnIndex("version"));     // Catch: Throwable -> L29
        com.bytedance.sdk.component.adexpress.pvs.vG.icD r8 = new com.bytedance.sdk.component.adexpress.pvs.vG.icD().pvs(r1).icD(r3).vG(r4).Jd(r5).NB(r6).sUS(r7).pvs(Long.valueOf(r12.getLong(r12.getColumnIndex("update_time"))));     // Catch: Throwable -> L29
        Object r9 = this.Jd;     // Catch: Throwable -> L29
        monitor-enter(r9);     // Catch: Throwable -> L29
        this.yiw.put(r3, r8);     // Catch: Throwable -> L25
        monitor-exit(r9);     // Catch: Throwable -> L25
        this.vG.add(r3);     // Catch: Throwable -> L29
        if (r12.moveToNext() == true) goto L17;
        r12.close();
        return r8;
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L36:
        th = move-exception;
        throw th;
    }

    void pvs(com.bytedance.sdk.component.adexpress.pvs.vG.icD r11, boolean r12) {
        if (r11 != null) goto L4;
        return;
    L4:
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().icD() != null) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r11.icD()) == false) goto L9;
        return;
    L9:
        Cursor r1 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().icD().pvs("template_diff_new", null, "id=?", new String[]{r11.icD()}, null, null, null);
        if (r1 != null) goto L12;
    L14:
        boolean r2 = false;
    L15:
        String r3 = null;
        if (r1 != null) goto L53;
    L23:
        ContentValues r4 = new ContentValues();
        r4.put("rit", r11.pvs());
        r4.put("id", r11.icD());
        r4.put("md5", r11.vG());
        r4.put(RemoteMessageConst.Notification.URL, r11.Jd());
        r4.put(RemoteMessageConst.DATA, r11.NB());
        r4.put("version", r11.sUS());
        r4.put("update_time", r11.yiw());
        if (r2 == false) goto L26;
        com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().icD().pvs("template_diff_new", r4, "id=?", new String[]{r11.icD()});
    L27:
        Object r0 = this.Jd;
        monitor-enter(r0);
        this.yiw.put(r11.icD(), r11);     // Catch: Throwable -> L44
        monitor-exit(r0);     // Catch: Throwable -> L44
        this.vG.add(r11.icD());
        if (r12 == true) goto L55;
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().sUS() != null) goto L37;
        return;
    L37:
        if (this.NB != null) goto L39;
        this.NB = new ConcurrentHashMap();     // Catch: Throwable -> L48
    L39:
        com.bytedance.sdk.component.adexpress.pvs.vG.vG r13 = new com.bytedance.sdk.component.adexpress.pvs.vG.vG(r11.pvs(), r11.icD(), r11.vG());     // Catch: Throwable -> L48
        this.NB.put(r11.icD(), r13);     // Catch: Throwable -> L48
        if (r3 == null) goto L42;
        com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().sUS();     // Catch: Throwable -> L48
        r13.icD();     // Catch: Throwable -> L48
    L42:
        com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().sUS();     // Catch: Throwable -> L48
        r11.pvs();     // Catch: Throwable -> L48
        return;
    L57:
        return;
    L55:
        return;
    L44:
        th = move-exception;
        throw th;
    L26:
        com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().icD().pvs("template_diff_new", r4);
        goto L27
    L53:
        if (r1.moveToFirst() == false) goto L20;
        r3 = r1.getString(r1.getColumnIndex("rit"));     // Catch: Throwable -> L22
    L20:
        r1.close();     // Catch: Throwable -> L22
        goto L23
    L12:
        if (r1.getCount() <= 0) goto L14;
        r2 = true;
        goto L15
    }

    void pvs(Set<String> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.isEmpty() == false) goto L6;
        return;
    L6:
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().icD() == null) goto L18;
        String[] r8 = (String[]) r7.toArray(new String[r7.size()]);
        if (r8.length <= 0) goto L17;
        int r1 = 0;
    L12:
        if (r1 >= r8.length) goto L19;
        Jd(r8[r1]);
        com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().icD().pvs("template_diff_new", "id=?", new String[]{r8[r1]});
        vG(r8[r1]);
        r1 = r1 + 1;
        goto L12
    L19:
        return;
    L17:
        return;
    }

    void vG(String r2) {
        if (this.NB != null) goto L5;
        return;
    L5:
        if (this.NB.isEmpty() == true) goto L21;
        com.bytedance.sdk.component.adexpress.pvs.vG.vG r0 = this.NB.get(r2);     // Catch: Throwable -> L17
        if (r0 != null) goto L11;
        return;
    L11:
        if (TextUtils.isEmpty(r0.pvs()) == false) goto L13;
    L15:
        this.NB.remove(r2);     // Catch: Throwable -> L17
        return;
    L13:
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().sUS() == null) goto L15;
        com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().sUS();     // Catch: Throwable -> L17
        goto L15
    L21:
        return;
    }
}
