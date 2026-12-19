package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class AFa1eSDK extends AFb1nSDK<String> {
    AFa1eSDK(Context r3, AFb1bSDK r4) {
        super(r3, r4, "com.facebook.katana.provider.AttributionIdProvider", new String[]{"E3F9E1E0CF99D0E56A055BA65E241B3399F7CEA524326B0CDD6EC1327ED0FDC1"});
    }

    private String AFInAppEventParameterName() {
        ContentResolver r3 = this.values.getContentResolver();     // Catch: Throwable -> L15
        StringBuilder r2 = new StringBuilder("content://");     // Catch: Throwable -> L15
        r2.append(this.AFInAppEventType);     // Catch: Throwable -> L15
        Cursor r4 = r3.query(Uri.parse(r2.toString()), new String[]{"aid"}, null, null, null);     // Catch: Throwable -> L15
        if (r4 != null) goto L22;
    L12:
        if (r4 == null) goto L14;
        r4.close();
    L14:
        return null;
    L22:
    L10:
        Throwable th = th;
    L17:
        if (r4 == null) goto L19;
        r4.close();
    L19:
        throw th;
    L6:
        if (r4.moveToFirst() == false) goto L12;
        String r0 = r4.getString(r4.getColumnIndexOrThrow("aid"));     // Catch: Throwable -> L10
        r4.close();
        return r0;
    L15:
        th = move-exception;
        r4 = null;
        th = th;
        goto L17
    }

    @Nullable
    public final String AFKeystoreWrapper() {
        this.AFKeystoreWrapper.AFKeystoreWrapper().execute(this.valueOf);
        return (String) super.valueOf();
    }

    @Override // com.appsflyer.internal.AFb1nSDK
    @Nullable
    public final /* synthetic */ String valueOf() {
        this.AFKeystoreWrapper.AFKeystoreWrapper().execute(this.valueOf);
        return (String) super.valueOf();
    }

    @Override // com.appsflyer.internal.AFb1nSDK
    public final /* synthetic */ String values() {
        return AFInAppEventParameterName();
    }
}
