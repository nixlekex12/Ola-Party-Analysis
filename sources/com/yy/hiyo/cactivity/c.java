package com.yy.hiyo.cactivity;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import java.util.Calendar;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    public static final c a = null;
    private static final String b = null;
    private static final String c = null;
    private static final String d = null;

    static {
        a = new c();
        String r0 = x0.k(R.string.hago_app_name);
        b = r0;
        c = r0;
        d = r0;
    }

    private c() {
    }

    private final long a(Context r10) {
        TimeZone r0 = TimeZone.getDefault();
        Intrinsics.checkNotNullExpressionValue(r0, "getDefault()");
        ContentValues r1 = new ContentValues();
        r1.put("name", "boohee");
        String r2 = b;
        r1.put("account_name", r2);
        String r4 = c;
        r1.put("account_type", r4);
        r1.put("calendar_displayName", d);
        r1.put("visible", 1);
        r1.put("calendar_color", -16776961);
        r1.put("calendar_access_level", 700);
        r1.put("sync_events", 1);
        r1.put("calendar_timezone", r0.getID());
        r1.put("ownerAccount", r2);
        r1.put("canOrganizerRespond", 0);
        Uri r6 = Uri.parse("content://com.android.calendar/calendars");
        Intrinsics.checkNotNullExpressionValue(r6, "parse(CALENDER_URL)");
        Uri r3 = r6.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", r2).appendQueryParameter("account_type", r4).build();
        Intrinsics.checkNotNullExpressionValue(r3, "calendarUri.buildUpon()\n…   )\n            .build()");
        Uri r11 = r10.getContentResolver().insert(r3, r1);     // Catch: Exception -> L8
        if (r11 == null) goto L13;
        return ContentUris.parseId(r11);
    L13:
        return -1;
    L8:
        e = move-exception;
        m.c("CalendarReminderUtils", "addCalendarAccount", e, new Object[0]);
        return -1;
    }

    private final int c(Context r6) {
        int r0 = d(r6);
        if (r0 < 0) goto L6;
        return r0;
    L6:
        if (a(r6) >= 0) goto L10;
        return -1;
    L10:
        return d(r6);
    }

    private final int d(Context r7) {
        Cursor r8 = r7.getContentResolver().query(Uri.parse("content://com.android.calendar/calendars"), null, null, null, null);
        int r0 = -1;
        if (r8 != null) goto L18;
        kotlin.io.b.a(r8, null);
        return -1;
    L18:
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        kotlin.io.b.a(r8, th);
        throw th;
    L7:
        if (r8.getCount() <= 0) goto L11;
        r8.moveToFirst();     // Catch: Throwable -> L13
        int r2 = r8.getColumnIndex("_id");     // Catch: Throwable -> L13
        if (r2 == (-1)) goto L11;
        r0 = r8.getInt(r2);     // Catch: Throwable -> L13
    L11:
        kotlin.io.b.a(r8, null);
        return r0;
    }

    @Nullable
    public final Uri b(@NotNull Context r5, @Nullable String r6, @Nullable String r7, long r8, long r10, int r12) {
        Intrinsics.checkNotNullParameter(r5, "context");
        int r0 = c(r5);
        if (r0 >= 0) goto L5;
        return null;
    L5:
        Calendar r2 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "getInstance()");
        r2.setTimeInMillis(r8);
        long r9 = r2.getTime().getTime();
        r2.setTimeInMillis(r10);
        long r11 = r2.getTime().getTime();
        ContentValues r3 = new ContentValues();
        r3.put("title", r6);
        r3.put("description", r7);
        r3.put("calendar_id", Integer.valueOf(r0));
        r3.put("dtstart", Long.valueOf(r9));
        r3.put("dtend", Long.valueOf(r11));
        r3.put("hasAlarm", 1);
        r3.put("eventTimezone", TimeZone.getDefault().getDisplayName());
        Uri r13 = r5.getContentResolver().insert(Uri.parse("content://com.android.calendar/events"), r3);
        if (r13 != null) goto L8;
        return null;
    L8:
        ContentValues r14 = new ContentValues();
        r14.put("event_id", Long.valueOf(ContentUris.parseId(r13)));
        r14.put("minutes", Integer.valueOf(r12));
        r14.put("method", 1);
        return r5.getContentResolver().insert(Uri.parse("content://com.android.calendar/reminders"), r14);
    }
}
