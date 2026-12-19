package com.yy.appbase.permission.checker;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.VoicemailContract;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
class a implements k {
    private ContentResolver a;

    a(Context r1) {
        this.a = r1.getContentResolver();
    }

    @Override // com.yy.appbase.permission.checker.k
    @RequiresApi
    public boolean a() throws Throwable {
        Uri r3 = VoicemailContract.Voicemails.CONTENT_URI;     // Catch: Exception -> L8
        ContentValues r4 = new ContentValues();     // Catch: Exception -> L8
        r4.put("date", Long.valueOf(System.currentTimeMillis()));     // Catch: Exception -> L8
        r4.put("number", "1");     // Catch: Exception -> L8
        r4.put("duration", 1);     // Catch: Exception -> L8
        r4.put("source_package", "permission");     // Catch: Exception -> L8
        r4.put("source_data", "permission");     // Catch: Exception -> L8
        r4.put("is_read", 0);     // Catch: Exception -> L8
        if (this.a.delete(r3, "_id=?", new String[]{Long.toString(ContentUris.parseId(this.a.insert(r3, r4)))}) > 0) goto L16;
        return false;
    L16:
        return true;
    L8:
        e = move-exception;
        String r0 = e.getMessage();
        if (TextUtils.isEmpty(r0) == false) goto L12;
        return false;
    L12:
        return !r0.toLowerCase().contains("add_voicemail");
    }
}
