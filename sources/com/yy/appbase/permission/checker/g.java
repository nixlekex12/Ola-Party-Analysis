package com.yy.appbase.permission.checker;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.provider.ContactsContract;

/* JADX INFO: loaded from: classes5.dex */
class g implements k {
    private ContentResolver a;

    g(ContentResolver r1) {
        this.a = r1;
    }

    private boolean b() {
        ContentValues r0 = new ContentValues();
        r0.put("raw_contact_id", Long.valueOf(ContentUris.parseId(this.a.insert(ContactsContract.RawContacts.CONTENT_URI, r0))));
        r0.put("data1", "PERMISSION");
        r0.put("data2", "PERMISSION");
        r0.put("mimetype", "vnd.android.cursor.item/name");
        if (ContentUris.parseId(this.a.insert(ContactsContract.Data.CONTENT_URI, r0)) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean c(long r4) {
        ContentValues r0 = new ContentValues();
        r0.put("raw_contact_id", Long.valueOf(r4));
        r0.put("data1", "PERMISSION");
        r0.put("data2", "PERMISSION");
        r0.put("mimetype", "vnd.android.cursor.item/name");
        if (ContentUris.parseId(this.a.insert(ContactsContract.Data.CONTENT_URI, r0)) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.appbase.permission.checker.k
    public boolean a() throws Throwable {
        Cursor r0 = this.a.query(ContactsContract.Data.CONTENT_URI, new String[]{"raw_contact_id"}, "mimetype=? and data1=?", new String[]{"vnd.android.cursor.item/name", "PERMISSION"}, null);
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.moveToFirst() == false) goto L8;
        long r1 = r0.getLong(0);
        r0.close();
        return c(r1);
    L8:
        r0.close();
        return b();
    }
}
