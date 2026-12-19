package com.yy.appbase.badger.impl;

import android.content.AsyncQueryHandler;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Looper;
import com.yy.appbase.badger.ShortcutBadgeException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class k implements com.yy.appbase.badger.a {
    private final Uri a;
    private AsyncQueryHandler b;

    class a extends AsyncQueryHandler {
        final /* synthetic */ k a;

        a(k r1, ContentResolver r2) {
            this.a = r1;
            super(r2);
        }
    }

    public k() {
        this.a = Uri.parse("content://com.sonymobile.home.resourceprovider/badge");
    }

    private ContentValues c(int r3, ComponentName r4) {
        ContentValues r0 = new ContentValues();
        r0.put("badge_count", Integer.valueOf(r3));
        r0.put("package_name", r4.getPackageName());
        r0.put("activity_name", r4.getClassName());
        return r0;
    }

    private static void d(Context r3, ComponentName r4, int r5) {
        Intent r0 = new Intent("com.sonyericsson.home.action.UPDATE_BADGE");
        r0.putExtra("com.sonyericsson.home.intent.extra.badge.PACKAGE_NAME", r4.getPackageName());
        r0.putExtra("com.sonyericsson.home.intent.extra.badge.ACTIVITY_NAME", r4.getClassName());
        r0.putExtra("com.sonyericsson.home.intent.extra.badge.MESSAGE", String.valueOf(r5));
        if (r5 <= 0) goto L5;
        boolean r6 = true;
    L6:
        r0.putExtra("com.sonyericsson.home.intent.extra.badge.SHOW_MESSAGE", r6);
        r3.sendBroadcast(r0);
        return;
    L5:
        r6 = false;
        goto L6
    }

    private void e(Context r2, ComponentName r3, int r4) {
        if (r4 >= 0) goto L4;
        return;
    L4:
        ContentValues r5 = c(r4, r3);
        if (Looper.myLooper() == Looper.getMainLooper()) goto L7;
        g(r2, r5);
        return;
    L7:
        if (this.b != null) goto L9;
        this.b = new a(this, r2.getApplicationContext().getContentResolver());
    L9:
        f(r5);
    }

    private void f(ContentValues r5) {
        this.b.startInsert(0, null, this.a, r5);
    }

    private void g(Context r2, ContentValues r3) {
        r2.getApplicationContext().getContentResolver().insert(this.a, r3);
    }

    private static boolean h(Context r2) {
        if (r2.getPackageManager().resolveContentProvider("com.sonymobile.home.resourceprovider", 0) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Arrays.asList(new String[]{"com.sonyericsson.home", "com.sonymobile.home"});
    }

    @Override // com.yy.appbase.badger.a
    public void b(Context r2, ComponentName r3, int r4) throws ShortcutBadgeException {
    L7:
        e = move-exception;
        com.yy.base.logger.m.e("SonyHomeBadger", e);
        return;
    L3:
        if (h(r2) == false) goto L5;
        e(r2, r3, r4);     // Catch: Exception -> L7
    L10:
        return;
    L5:
        d(r2, r3, r4);     // Catch: Exception -> L7
        goto L10
    }
}
