package com.bytedance.sdk.component.adexpress.pvs.pvs;

import android.content.ContentValues;
import android.database.Cursor;

/* JADX INFO: loaded from: classes.dex */
public interface icD {
    int pvs(String r1, ContentValues r2, String r3, String[] r4);

    int pvs(String r1, String r2, String[] r3);

    Cursor pvs(String r1, String[] r2, String r3, String[] r4, String r5, String r6, String r7);

    void pvs(String r1, ContentValues r2);
}
