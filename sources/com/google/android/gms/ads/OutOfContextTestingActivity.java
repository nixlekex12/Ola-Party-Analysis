package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzdj;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbrb;
import com.live.party.R;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class OutOfContextTestingActivity extends Activity {
    public OutOfContextTestingActivity() {
    }

    @Override // android.app.Activity
    protected final void onCreate(@Nullable Bundle r4) {
        super.onCreate(r4);
        zzdj r5 = zzay.zza().zzf(this, new zzbrb());
        if (r5 != null) goto L6;
        finish();
        return;
    L6:
        setContentView(R.layout.admob_empty_layout);
        LinearLayout r0 = (LinearLayout) findViewById(R.id.layout);
        Intent r1 = getIntent();
        if (r1 != null) goto L10;
        finish();
        return;
    L10:
        String r2 = r1.getStringExtra("adUnit");
        if (r2 != null) goto L18;
        finish();
        return;
    L18:
        r5.zze(r2, ObjectWrapper.wrap(this), ObjectWrapper.wrap(r0));     // Catch: RemoteException -> L16
        return;
    L16:
        finish();
    }
}
