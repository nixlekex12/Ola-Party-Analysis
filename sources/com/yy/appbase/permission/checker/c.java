package com.yy.appbase.permission.checker;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.CalendarContract;
import androidx.annotation.RequiresApi;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
class c implements k {
    private ContentResolver a;

    c(Context r1) {
        this.a = r1.getContentResolver();
    }

    @Override // com.yy.appbase.permission.checker.k
    @RequiresApi
    public boolean a() throws Throwable {
        TimeZone r6 = TimeZone.getDefault();     // Catch: Throwable -> L10
        ContentValues r7 = new ContentValues();     // Catch: Throwable -> L10
        r7.put("name", "PERMISSION");     // Catch: Throwable -> L10
        r7.put("account_name", "permission@gmail.com");     // Catch: Throwable -> L10
        r7.put("account_type", "LOCAL");     // Catch: Throwable -> L10
        r7.put("calendar_displayName", "PERMISSION");     // Catch: Throwable -> L10
        boolean r9 = true;
        r7.put("visible", 1);     // Catch: Throwable -> L10
        r7.put("calendar_color", -16776961);     // Catch: Throwable -> L10
        r7.put("calendar_access_level", 700);     // Catch: Throwable -> L10
        r7.put("sync_events", 1);     // Catch: Throwable -> L10
        r7.put("calendar_timezone", r6.getID());     // Catch: Throwable -> L10
        r7.put("ownerAccount", "PERMISSION");     // Catch: Throwable -> L10
        r7.put("canOrganizerRespond", 0);     // Catch: Throwable -> L10
        Uri r0 = CalendarContract.Calendars.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", "PERMISSION").appendQueryParameter("account_type", "LOCAL").build();     // Catch: Throwable -> L10
        if (ContentUris.parseId(this.a.insert(r0, r7)) > 0) goto L8;
        r9 = false;
    L8:
        Uri r1 = CalendarContract.Calendars.CONTENT_URI.buildUpon().build();
        this.a.delete(r1, "account_name=?", new String[]{"permission@gmail.com"});
        return r9;
    L10:
        th = move-exception;
        Uri r2 = CalendarContract.Calendars.CONTENT_URI.buildUpon().build();
        this.a.delete(r2, "account_name=?", new String[]{"permission@gmail.com"});
        throw th;
    }
}
