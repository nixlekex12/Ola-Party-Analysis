package com.yy.appbase.badger;

import android.database.Cursor;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    public static void a(Cursor r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.isClosed() == true) goto L8;
        r1.close();
        return;
    }
}
