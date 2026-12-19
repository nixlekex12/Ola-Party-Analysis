package com.yy.appbase.badger.impl;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.yy.appbase.badger.ShortcutBadgeException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class j implements com.yy.appbase.badger.a {
    private static final String[] b = null;
    private d a;

    static {
        b = new String[]{"_id", "class"};
    }

    public j() {
        this.a = new d();
    }

    private ContentValues c(ComponentName r3, int r4, boolean r5) {
        ContentValues r0 = new ContentValues();
        if (r5 == false) goto L5;
        r0.put("package", r3.getPackageName());
        r0.put("class", r3.getClassName());
    L5:
        r0.put("badgecount", Integer.valueOf(r4));
        return r0;
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Arrays.asList(new String[]{"com.sec.android.app.launcher", "com.sec.android.app.twlauncher"});
    }

    @Override // com.yy.appbase.badger.a
    public void b(Context r11, ComponentName r12, int r13) throws ShortcutBadgeException {
        d r0 = this.a;
        if (r0 != null) goto L5;
    L28:
        Uri r1 = Uri.parse("content://com.sec.badge/apps?notify=true");     // Catch: Exception -> L23
        ContentResolver r14 = r11.getContentResolver();     // Catch: Exception -> L23
        Cursor r7 = null;
        r7 = r14.query(r1, b, "package=?", new String[]{r12.getPackageName()}, null);     // Catch: Throwable -> L20
        if (r7 == null) goto L19;
        String r2 = r12.getClassName();     // Catch: Throwable -> L20
        boolean r3 = false;
    L13:
        if (r7.moveToNext() == false) goto L17;
        int r4 = r7.getInt(0);     // Catch: Throwable -> L20
        r14.update(r1, c(r12, r13, false), "_id=?", new String[]{String.valueOf(r4)});     // Catch: Throwable -> L20
        if (r2.equals(r7.getString(r7.getColumnIndex("class"))) == false) goto L13;
        r3 = true;
        goto L13
    L17:
        if (r3 == true) goto L19;
        r14.insert(r1, c(r12, r13, true));     // Catch: Throwable -> L20
    L19:
        com.yy.appbase.badger.c.a(r7);     // Catch: Exception -> L23
        return;
    L20:
        th = move-exception;
        com.yy.appbase.badger.c.a(r7);     // Catch: Exception -> L23
        throw th;     // Catch: Exception -> L23
    L23:
        e = move-exception;
        com.yy.base.logger.m.e("SamsungHomeBadger", e);
        return;
    L5:
        if (r0.c(r11) == false) goto L28;
        this.a.b(r11, r12, r13);
    }
}
