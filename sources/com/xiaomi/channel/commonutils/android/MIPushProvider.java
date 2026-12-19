package com.xiaomi.channel.commonutils.android;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public class MIPushProvider extends ContentProvider {
    public MIPushProvider() {
    }

    public static Uri a(Context r2) {
        return Uri.parse("content://" + r2.getPackageName() + ".mipush.sdk.data");
    }

    private void a() {
        getContext().getSharedPreferences("mipush_region", 0).edit().putBoolean("req_hosts", false).apply();
    }

    private void a(Bundle r6) {
        SharedPreferences r0 = getContext().getSharedPreferences("mipush_region", 0);
        String r3 = r0.getString("user_region", "");
        boolean r1 = r0.getBoolean("req_hosts", false);
        r6.putString("user_region", r3);
        r6.putBoolean("req_hosts", r1);
    }

    @Override // android.content.ContentProvider
    public Bundle call(String r1, String r2, Bundle r3) {
        Bundle r4 = new Bundle();
        if ("getUserRegion".equals(r1) == false) goto L6;
        a(r4);
    L8:
        return r4;
    L6:
        if ("reset_req_hosts".equals(r1) == false) goto L8;
        a();
        goto L8
    }

    @Override // android.content.ContentProvider
    public int delete(Uri r1, String r2, String[] r3) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri r1) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri r1, ContentValues r2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri r1, String[] r2, String r3, String[] r4, String r5) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri r1, ContentValues r2, String r3, String[] r4) {
        return 0;
    }
}
