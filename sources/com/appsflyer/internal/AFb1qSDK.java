package com.appsflyer.internal;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1qSDK {
    public final String AFInAppEventParameterName;
    public final long valueOf;
    private final boolean values;

    public AFb1qSDK() {
    }

    public AFb1qSDK(String r1, long r2, boolean r4) {
        this.AFInAppEventParameterName = r1;
        this.valueOf = r2;
        this.values = r4;
    }

    @Nullable
    public static Uri AFInAppEventType(Activity r2) {
        if (Build.VERSION.SDK_INT >= 22) goto L5;
        Intent r3 = r2.getIntent();
        Uri r0 = (Uri) r3.getParcelableExtra("android.intent.extra.REFERRER");
        if (r0 == null) goto L9;
        return r0;
    L9:
        String r4 = r3.getStringExtra("android.intent.extra.REFERRER_NAME");
        if (r4 != null) goto L12;
        return null;
    L12:
        return Uri.parse(r4);
    L5:
        return j.a(r2);
    }

    public final boolean AFInAppEventType() {
        return this.values;
    }
}
