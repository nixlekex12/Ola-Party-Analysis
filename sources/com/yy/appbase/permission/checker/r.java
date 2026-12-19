package com.yy.appbase.permission.checker;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Telephony;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
class r implements k {
    private ContentResolver a;

    r(Context r1) {
        this.a = r1.getContentResolver();
    }

    @Override // com.yy.appbase.permission.checker.k
    @RequiresApi
    public boolean a() throws Throwable {
        ContentResolver r4 = this.a;
        Uri r5 = Telephony.Sms.CONTENT_URI;
        Cursor r0 = r4.query(r5, new String[]{"_id", "address", "person", "body"}, null, null, null);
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
