package com.yy.appbase.permission.checker;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.provider.CallLog;
import androidx.annotation.RequiresPermission;

/* JADX INFO: loaded from: classes5.dex */
class d implements k {
    private ContentResolver a;

    d(Context r1) {
        this.a = r1.getContentResolver();
    }

    @Override // com.yy.appbase.permission.checker.k
    @RequiresPermission
    public boolean a() throws Throwable {
        ContentValues r2 = new ContentValues();     // Catch: Throwable -> L10
        boolean r4 = true;
        r2.put("type", 1);     // Catch: Throwable -> L10
        r2.put("number", "1");     // Catch: Throwable -> L10
        r2.put("date", 20080808);     // Catch: Throwable -> L10
        r2.put("new", "0");     // Catch: Throwable -> L10
        if (ContentUris.parseId(this.a.insert(CallLog.Calls.CONTENT_URI, r2)) > 0) goto L8;
        r4 = false;
    L8:
        this.a.delete(CallLog.Calls.CONTENT_URI, "number=?", new String[]{"1"});
        return r4;
    L10:
        th = move-exception;
        this.a.delete(CallLog.Calls.CONTENT_URI, "number=?", new String[]{"1"});
        throw th;
    }
}
