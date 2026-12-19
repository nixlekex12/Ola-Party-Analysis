package com.bykv.vk.openvk.component.video.pvs.icD.icD;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.so.Mxy;
import com.yy.base.taskexecutor.hook.g;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private static volatile vG icD;
    private final Executor Jd;
    private volatile SQLiteStatement NB;
    private final SparseArray<Map<String, pvs>> pvs;
    private final Jd vG;

    private vG(Context r13) {
        SparseArray<Map<String, pvs>> r0 = new SparseArray(2);
        this.pvs = r0;
        this.Jd = new g(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingDeque(), new Mxy(5, "video_proxy_db"), "\u200bcom.bykv.vk.openvk.component.video.pvs.icD.icD.vG", "com.bykv.vk.openvk.component.video.pvs.icD.icD.vG#<init>");
        this.vG = new Jd(r13.getApplicationContext());
        r0.put(0, new ConcurrentHashMap());
        r0.put(1, new ConcurrentHashMap());
    }

    static /* synthetic */ Jd icD(vG r0) {
        return r0.vG;
    }

    private String icD(int r4) {
        if (r4 > 0) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder(r4 << 1);
        r0.append("?");
        int r1 = 1;
    L6:
        if (r1 >= r4) goto L9;
        r0.append(",?");
        r1 = r1 + 1;
        goto L6
    L9:
        return r0.toString();
    }

    static /* synthetic */ SQLiteStatement pvs(vG r0) {
        return r0.NB;
    }

    static /* synthetic */ SQLiteStatement pvs(vG r0, SQLiteStatement r1) {
        r0.NB = r1;
        return r1;
    }

    public static vG pvs(Context r2) {
        if (icD != null) goto L15;
        monitor-enter(vG.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        icD = new vG(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(vG.class);     // Catch: Throwable -> L11
    L15:
        return icD;
    }

    public pvs pvs(String r14, int r15) {
        if (TextUtils.isEmpty(r14) == false) goto L5;
        return null;
    L5:
        Map<String, pvs> r0 = this.pvs.get(r15);
        if (r0 != null) goto L8;
        pvs r2 = null;
    L9:
        if (r2 == null) goto L24;
        return r2;
    L24:
        Cursor r3 = this.vG.getReadableDatabase().query("video_http_header_t", null, "key=? AND flag=?", new String[]{r14, String.valueOf(r15)}, null, null, null, "1");     // Catch: Throwable -> L23
        if (r3 != null) goto L14;
    L19:
        if (r2 == null) goto L22;
        if (r0 == null) goto L22;
        r0.put(r14, r2);     // Catch: Throwable -> L23
    L22:
        return r2;
    L14:
        if (r3.getCount() > 0) goto L16;
    L18:
        r3.close();     // Catch: Throwable -> L23
        goto L19
    L16:
        if (r3.moveToNext() == false) goto L18;
        r2 = new pvs(r3.getString(r3.getColumnIndex("key")), r3.getString(r3.getColumnIndex("mime")), r3.getInt(r3.getColumnIndex("contentLength")), r15, r3.getString(r3.getColumnIndex("extra")));     // Catch: Throwable -> L23
    L23:
        return null;
    L8:
        r2 = r0.get(r14);
        goto L9
    }

    public void pvs(final int r3) {
        Map<String, pvs> r0 = this.pvs.get(r3);
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        this.Jd.execute(new AnonymousClass2(this, r3));
    }

    public void pvs(final pvs r3) {
        if (r3 == null) goto L8;
        Map<String, pvs> r0 = this.pvs.get(r3.Jd);
        if (r0 == null) goto L6;
        r0.put(r3.pvs, r3);
    L6:
        this.Jd.execute(new AnonymousClass1(this, r3));
        return;
    }

    public void pvs(Collection<String> r6, int r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.isEmpty() == true) goto L22;
        int r0 = r6.size() + 1;
        String[] r1 = new String[r0];
        int r2 = -1;
        Map<String, pvs> r3 = this.pvs.get(r7);
        Iterator<String> r8 = r6.iterator();
    L7:
        if (r8.hasNext() == false) goto L12;
        String r4 = r8.next();
        if (r3 == null) goto L11;
        r3.remove(r4);
    L11:
        r2 = r2 + 1;
        r1[r2] = r4;
        goto L7
    L12:
        r1[r2 + 1] = String.valueOf(r7);
        this.vG.getWritableDatabase().delete("video_http_header_t", "key IN(" + icD(r0) + ") AND flag=?", r1);     // Catch: Throwable -> L15
        return;
    L23:
        return;
    }
}
