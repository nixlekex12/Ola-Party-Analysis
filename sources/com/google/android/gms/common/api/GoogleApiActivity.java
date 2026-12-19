package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.huawei.hms.adapter.internal.CommonCode;

/* JADX INFO: loaded from: classes2.dex */
@KeepName
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {

    @VisibleForTesting
    protected int zaa;

    public GoogleApiActivity() {
    }

    @NonNull
    public static Intent zaa(@NonNull Context r2, @NonNull PendingIntent r3, int r4, boolean r5) {
        Intent r1 = new Intent(r2, GoogleApiActivity.class);
        r1.putExtra("pending_intent", r3);
        r1.putExtra("failing_client_id", r4);
        r1.putExtra("notify_manager", r5);
        return r1;
    }

    private final void zab() {
        Bundle r0 = getIntent().getExtras();
        if (r0 != null) goto L6;
        Log.e("GoogleApiActivity", "Activity started without extras");
        finish();
        return;
    L6:
        PendingIntent r2 = (PendingIntent) r0.get("pending_intent");
        Integer r3 = (Integer) r0.get("error_code");
        if (r2 != null) goto L13;
        if (r3 != null) goto L13;
        Log.e("GoogleApiActivity", "Activity started without resolution");
        finish();
        return;
    L13:
        if (r2 != null) goto L31;
        GoogleApiAvailability.getInstance().showErrorDialogFragment(this, ((Integer) Preconditions.checkNotNull(r3)).intValue(), 2, this);
        this.zaa = 1;
        return;
    L31:
        startIntentSenderForResult(r2.getIntentSender(), 1, null, 0, 0, 0);     // Catch: IntentSender.SendIntentException -> L16 ActivityNotFoundException -> L19
        this.zaa = 1;     // Catch: IntentSender.SendIntentException -> L16 ActivityNotFoundException -> L19
        return;
    L19:
        e = move-exception;
        if (r0.getBoolean("notify_manager", true) == false) goto L23;
        GoogleApiManager.zak(this).zax(new ConnectionResult(22, null), getIntent().getIntExtra("failing_client_id", -1));
    L27:
        this.zaa = 1;
        finish();
        return;
    L23:
        String r1 = "Activity not found while launching " + r2.toString() + ".";
        if (Build.FINGERPRINT.contains("generic") == false) goto L26;
        r1 = r1.concat(" This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.");
    L26:
        Log.e("GoogleApiActivity", r1, e);
    L16:
        e = move-exception;
        Log.e("GoogleApiActivity", "Failed to launch pendingIntent", e);
        finish();
    }

    @Override // android.app.Activity
    protected final void onActivityResult(int r4, int r5, @NonNull Intent r6) {
        super.onActivityResult(r4, r5, r6);
        if (r4 != 1) goto L13;
        boolean r7 = getIntent().getBooleanExtra("notify_manager", true);
        this.zaa = 0;
        setResult(r5, r6);
        if (r7 == false) goto L15;
        GoogleApiManager r8 = GoogleApiManager.zak(this);
        if (r5 == (-1)) goto L11;
        if (r5 != 0) goto L15;
        r8.zax(new ConnectionResult(13, null), getIntent().getIntExtra("failing_client_id", -1));
        goto L15
    L11:
        r8.zay();
    L15:
        finish();
        return;
    L13:
        if (r4 != 2) goto L15;
        this.zaa = 0;
        setResult(r5, r6);
        goto L15
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface r1) {
        this.zaa = 0;
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    protected final void onCreate(@Nullable Bundle r2) {
        super.onCreate(r2);
        if (r2 == null) goto L6;
        this.zaa = r2.getInt(CommonCode.MapKey.HAS_RESOLUTION);
    L6:
        if (this.zaa == 1) goto L9;
        zab();
        return;
    }

    @Override // android.app.Activity
    protected final void onSaveInstanceState(@NonNull Bundle r3) {
        r3.putInt(CommonCode.MapKey.HAS_RESOLUTION, this.zaa);
        super.onSaveInstanceState(r3);
    }
}
