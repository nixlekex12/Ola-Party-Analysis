package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.zzb;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("PlatformActivityProxy")
@zze
public class ProxyBillingActivity extends Activity {

    @Nullable
    private ResultReceiver a;

    @Nullable
    private ResultReceiver b;
    private boolean c;
    private boolean d;

    public ProxyBillingActivity() {
    }

    private Intent a(String r3) {
        Intent r0 = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        r0.setPackage(getApplicationContext().getPackageName());
        r0.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", r3);
        return r0;
    }

    private Intent b() {
        Intent r0 = new Intent("com.android.vending.billing.PURCHASES_UPDATED");
        r0.setPackage(getApplicationContext().getPackageName());
        return r0;
    }

    @Override // android.app.Activity
    @zze
    protected void onActivityResult(int r9, int r10, @Nullable Intent r11) {
        super.onActivityResult(r9, r10, r11);
        Bundle r0 = null;
        if (r9 == 100) goto L15;
        if (r9 == 110) goto L15;
        if (r9 != 101) goto L14;
        int r12 = zzb.zza(r11, "ProxyBillingActivity");
        ResultReceiver r13 = this.b;
        if (r13 == null) goto L40;
        if (r11 == null) goto L13;
        r0 = r11.getExtras();
    L13:
        r13.send(r12, r0);
    L40:
        this.c = false;
        finish();
        return;
    L14:
        zzb.zzj("ProxyBillingActivity", "Got onActivityResult with wrong requestCode: " + r9 + "; skipping...");
    L15:
        int r4 = zzb.zzd(r11, "ProxyBillingActivity").b();
        if (r10 != (-1)) goto L20;
        if (r4 == 0) goto L19;
        r10 = -1;
        goto L20
    L19:
        r4 = 0;
    L21:
        ResultReceiver r14 = this.a;
        if (r14 == null) goto L27;
        if (r11 == null) goto L26;
        r0 = r11.getExtras();
    L26:
        r14.send(r4, r0);
        goto L40
    L27:
        if (r11 != null) goto L29;
        Intent r15 = b();
    L37:
        if (r9 != 110) goto L39;
        r15.putExtra("IS_FIRST_PARTY_PURCHASE", true);
    L39:
        sendBroadcast(r15);
        goto L40
    L29:
        if (r11.getExtras() == null) goto L34;
        String r16 = r11.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
        if (r16 == null) goto L33;
        r15 = a(r16);
    L35:
        r15.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        goto L37
    L33:
        r15 = b();
        r15.putExtras(r11.getExtras());
        goto L35
    L34:
        r15 = b();
        zzb.zzj("ProxyBillingActivity", "Got null bundle!");
        r15.putExtra("RESPONSE_CODE", 6);
        r15.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        g.a r7 = g.c();
        r7.c(6);
        r7.b("An internal error occurred.");
        r15.putExtra("FAILURE_LOGGING_PAYLOAD", d0.a(22, 2, r7.a()).zzc());
    L20:
        zzb.zzj("ProxyBillingActivity", "Activity finished with resultCode " + r10 + " and billing's responseCode: " + r4);
        goto L21
    }

    @Override // android.app.Activity
    @zze
    protected void onCreate(@Nullable Bundle r13) {
        super.onCreate(r13);
        if (r13 != null) goto L34;
        zzb.zzi("ProxyBillingActivity", "Launching Play Store billing flow");
        if (getIntent().hasExtra("BUY_INTENT") == false) goto L12;
        PendingIntent r0 = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
        if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") == true) goto L9;
    L14:
        int r3 = 100;
    L42:
        this.c = true;     // Catch: IntentSender.SendIntentException -> L21
        startIntentSenderForResult(r0.getIntentSender(), r3, new Intent(), 0, 0, 0);     // Catch: IntentSender.SendIntentException -> L21
        return;
    L21:
        e = move-exception;
        zzb.zzk("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e);
        ResultReceiver r1 = this.a;
        if (r1 == null) goto L25;
        r1.send(6, null);
    L32:
        this.c = false;
        finish();
        return;
    L25:
        ResultReceiver r2 = this.b;
        if (r2 == null) goto L28;
        r2.send(0, null);
        goto L32
    L28:
        Intent r4 = b();
        if (this.d == false) goto L31;
        r4.putExtra("IS_FIRST_PARTY_PURCHASE", true);
    L31:
        r4.putExtra("RESPONSE_CODE", 6);
        r4.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        sendBroadcast(r4);
        goto L32
    L9:
        if (getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false) == false) goto L14;
        this.d = true;
        r3 = 110;
        goto L42
    L12:
        if (getIntent().hasExtra("SUBS_MANAGEMENT_INTENT") == false) goto L16;
        r0 = (PendingIntent) getIntent().getParcelableExtra("SUBS_MANAGEMENT_INTENT");
        this.a = (ResultReceiver) getIntent().getParcelableExtra("result_receiver");
        goto L14
    L16:
        if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT") == false) goto L18;
        r0 = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
        this.b = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
        r3 = 101;
        goto L42
    L18:
        r0 = null;
        goto L14
    L34:
        zzb.zzi("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
        this.c = r13.getBoolean("send_cancelled_broadcast_if_finished", false);
        if (r13.containsKey("result_receiver") == false) goto L38;
        this.a = (ResultReceiver) r13.getParcelable("result_receiver");
    L40:
        this.d = r13.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
        return;
    L38:
        if (r13.containsKey("in_app_message_result_receiver") == false) goto L40;
        this.b = (ResultReceiver) r13.getParcelable("in_app_message_result_receiver");
        goto L40
    }

    @Override // android.app.Activity
    @zze
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing() == true) goto L6;
        return;
    L6:
        if (this.c == true) goto L8;
        return;
    L8:
        Intent r0 = b();
        r0.putExtra("RESPONSE_CODE", 1);
        r0.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
        sendBroadcast(r0);
    }

    @Override // android.app.Activity
    @zze
    protected void onSaveInstanceState(@NonNull Bundle r3) {
        ResultReceiver r0 = this.a;
        if (r0 == null) goto L5;
        r3.putParcelable("result_receiver", r0);
    L5:
        ResultReceiver r1 = this.b;
        if (r1 == null) goto L8;
        r3.putParcelable("in_app_message_result_receiver", r1);
    L8:
        r3.putBoolean("send_cancelled_broadcast_if_finished", this.c);
        r3.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.d);
    }
}
