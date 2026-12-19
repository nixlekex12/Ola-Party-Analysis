package com.yy.appbase.permission.checker;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;

/* JADX INFO: loaded from: classes5.dex */
class b implements k {
    private ContentResolver a;

    b(Context r1) {
        this.a = r1.getContentResolver();
    }

    @Override // com.yy.appbase.permission.checker.k
    @RequiresPermission
    @RequiresApi
    public boolean a() throws Throwable {
        ContentResolver r2 = this.a;
        Uri r3 = CalendarContract.Calendars.CONTENT_URI;
        Cursor r0 = r2.query(r3, new String[]{"_id", "name"}, null, null, null);
        if (r0 != null) goto L12;
        return false;
    L12:
        k.a.a(r0);     // Catch: Throwable -> L7
        r0.close();
        return true;
    L7:
        th = move-exception;
        r0.close();
        throw th;
    }
}
