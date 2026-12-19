package com.google.android.gms.internal.play_billing;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import com.android.billingclient.api.InAppMessageResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzb {
    public static final int zza = 0;

    static {
        zza = Runtime.getRuntime().availableProcessors();
    }

    public static int zza(Intent r0, String r1) {
        if (r0 != null) goto L7;
        zzj("ProxyBillingActivity", "Got null intent!");
        return 0;
    L7:
        return zzl(r0.getExtras(), "ProxyBillingActivity");
    }

    public static int zzb(Bundle r2, String r3) {
        if (r2 != null) goto L7;
        String r4 = "Unexpected null bundle received!";
    L5:
        zzj(r3, r4);
        return 6;
    L7:
        Object r5 = r2.get("RESPONSE_CODE");
        if (r5 != null) goto L12;
        zzi(r3, "getResponseCodeFromBundle() got null response code, assuming OK");
        return 0;
    L12:
        if ((r5 instanceof Integer) == true) goto L14;
        r4 = "Unexpected type for bundle response code: ".concat(r5.getClass().getName());
        goto L5
    L14:
        return ((Integer) r5).intValue();
    }

    public static Bundle zzc(boolean r0, boolean r1, boolean r2, boolean r3, String r4) {
        Bundle r5 = new Bundle();
        r5.putString("playBillingLibraryVersion", r4);
        if (r0 == false) goto L5;
        r5.putBoolean("enablePendingPurchases", true);
    L5:
        return r5;
    }

    public static g zzd(Intent r2, String r3) {
        if (r2 != null) goto L5;
        zzj("BillingHelper", "Got null intent!");
        g.a r4 = g.c();
        r4.c(6);
        r4.b("An internal error occurred.");
        return r4.a();
    L5:
        g.a r0 = g.c();
        r0.c(zzb(r2.getExtras(), r3));
        r0.b(zzf(r2.getExtras(), r3));
        return r0.a();
    }

    public static InAppMessageResult zze(Bundle r2, String r3) {
        if (r2 != null) goto L6;
        return new InAppMessageResult(0, null);
    L6:
        return new InAppMessageResult(zzl(r2, "BillingClient"), r2.getString("IN_APP_MESSAGE_PURCHASE_TOKEN"));
    }

    public static String zzf(Bundle r2, String r3) {
        if (r2 != null) goto L6;
        zzj(r3, "Unexpected null bundle received!");
        return "";
    L6:
        Object r4 = r2.get("DEBUG_MESSAGE");
        if (r4 != null) goto L11;
        zzi(r3, "getDebugMessageFromBundle() got null response code, assuming OK");
        return "";
    L11:
        if ((r4 instanceof String) == true) goto L13;
        zzj(r3, "Unexpected type for debug message: ".concat(r4.getClass().getName()));
        return "";
    L13:
        return (String) r4;
    }

    public static String zzg(int r0) {
        return zza.zza(r0).toString();
    }

    @Nullable
    public static List zzh(Bundle r6) {
        ArrayList<String> r0 = r6.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> r1 = r6.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList r2 = new ArrayList();
        if (r0 == null) goto L15;
        if (r1 == null) goto L15;
        zzi("BillingHelper", "Found purchase list of " + r0.size() + " items");
        int r7 = 0;
    L8:
        if (r7 >= r0.size()) goto L20;
        if (r7 >= r1.size()) goto L20;
        Purchase r3 = zzm(r0.get(r7), r1.get(r7));
        if (r3 == null) goto L14;
        r2.add(r3);
    L14:
        r7 = r7 + 1;
    L20:
        return r2;
    L15:
        Purchase r8 = zzm(r6.getString("INAPP_PURCHASE_DATA"), r6.getString("INAPP_DATA_SIGNATURE"));
        if (r8 != null) goto L19;
        zzi("BillingHelper", "Couldn't find single purchase data as well.");
        return null;
    L19:
        r2.add(r8);
        goto L20
    }

    public static void zzi(String r2, String r3) {
        if (Log.isLoggable(r2, 2) == true) goto L5;
        return;
    L5:
        if (r3.isEmpty() == true) goto L14;
        int r4 = 40000;
    L8:
        if (r3.isEmpty() == true) goto L15;
        if (r4 <= 0) goto L16;
        int r0 = Math.min(r3.length(), Math.min(4000, r4));
        r3 = r3.substring(r0);
        r4 = r4 - r0;
        goto L8
    L16:
        return;
    L15:
        return;
    }

    public static void zzj(String r1, String r2) {
        if (Log.isLoggable(r1, 5) == false) goto L6;
        Log.w(r1, r2);
        return;
    }

    public static void zzk(String r1, String r2, Throwable r3) {
        if (Log.isLoggable(r1, 5) == false) goto L6;
        Log.w(r1, r2, r3);
        return;
    }

    private static int zzl(Bundle r1, String r2) {
        if (r1 != null) goto L7;
        zzj(r2, "Unexpected null bundle received!");
        return 0;
    L7:
        return r1.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
    }

    @Nullable
    private static Purchase zzm(String r3, String r4) {
        if (r3 == null) goto L11;
        if (r4 == null) goto L11;
        return new Purchase(r3, r4);
    L8:
        e = move-exception;
        zzj("BillingHelper", "Got JSONException while parsing purchase data: ".concat(e.toString()));
        return null;
    L11:
        zzi("BillingHelper", "Received a null purchase data.");
        return null;
    }
}
