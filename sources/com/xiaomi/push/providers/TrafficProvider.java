package com.xiaomi.push.providers;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import com.xiaomi.push.cx;

/* JADX INFO: loaded from: classes4.dex */
public class TrafficProvider extends ContentProvider {
    private static final UriMatcher a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final Uri f610a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SQLiteOpenHelper f611a;

    static {
        f610a = Uri.parse("content://com.xiaomi.push.providers.TrafficProvider/traffic");
        UriMatcher r0 = new UriMatcher(-1);
        a = r0;
        r0.addURI("com.xiaomi.push.providers.TrafficProvider", "traffic", 1);
        r0.addURI("com.xiaomi.push.providers.TrafficProvider", "update_imsi", 2);
    }

    public TrafficProvider() {
    }

    @Override // android.content.ContentProvider
    public int bulkInsert(Uri r1, ContentValues[] r2) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri r1, String r2, String[] r3) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri r4) {
        if (a.match(r4) != 1) goto L7;
        return "vnd.android.cursor.dir/vnd.xiaomi.push.traffic";
    L7:
        throw new IllegalArgumentException("Unknown URI " + r4);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri r1, ContentValues r2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.f611a = new a(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri r10, String[] r11, String r12, String[] r13, String r14) {
        Object r0 = a.f612a;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (a.match(r10) != 1) goto L10;
        Cursor r15 = this.f611a.getReadableDatabase().query("traffic", r11, r12, r13, null, null, r14);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r15;
    L10:
        throw new IllegalArgumentException("Unknown URI " + r10);     // Catch: Throwable -> L11
    }

    @Override // android.content.ContentProvider
    public int update(Uri r1, ContentValues r2, String r3, String[] r4) {
        if (a.match(r1) != 2) goto L13;
        if (r2 != null) goto L7;
        return 0;
    L7:
        if (r2.containsKey("imsi") == false) goto L12;
        cx.m444a(r2.getAsString("imsi"));
        return 0;
    L12:
        return 0;
    L13:
        return 0;
    }
}
