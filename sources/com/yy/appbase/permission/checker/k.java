package com.yy.appbase.permission.checker;

import android.database.Cursor;

/* JADX INFO: loaded from: classes5.dex */
interface k {

    public static class a {
        public static void a(Cursor r3) {
            if (r3.getCount() <= 0) goto L10;
            r3.moveToFirst();
            int r1 = r3.getType(0);
            if (r1 != 0) goto L7;
            return;
        L7:
            if (r1 == 4) goto L12;
            r3.getString(0);
            return;
        L12:
            return;
        }
    }

    boolean a() throws Throwable;
}
