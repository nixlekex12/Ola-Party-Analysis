package com.yy.appbase.screenshot;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ Cursor a(ContentResolver r0, Uri r1, String[] r2, Bundle r3, CancellationSignal r4) {
        return r0.query(r1, r2, r3, r4);
    }
}
