package com.android.billingclient.api;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzb;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class y0 {
    static x0 a(Bundle r7, String r8, String r9) {
        g r10 = g0.j;
        if (r7 != null) goto L6;
        zzb.zzj("BillingClient", String.format("%s got null owned items list", new Object[]{r9}));
        return new x0(r10, 54);
    L6:
        int r3 = zzb.zzb(r7, "BillingClient");
        String r4 = zzb.zzf(r7, "BillingClient");
        g.a r5 = g.c();
        r5.c(r3);
        r5.b(r4);
        g r6 = r5.a();
        if (r3 == 0) goto L11;
        zzb.zzj("BillingClient", String.format("%s failed. Response code: %s", new Object[]{r9, Integer.valueOf(r3)}));
        return new x0(r6, 23);
    L11:
        if (r7.containsKey("INAPP_PURCHASE_ITEM_LIST") == true) goto L13;
    L29:
        zzb.zzj("BillingClient", String.format("Bundle returned from %s doesn't contain required fields.", new Object[]{r9}));
        return new x0(r10, 55);
    L13:
        if (r7.containsKey("INAPP_PURCHASE_DATA_LIST") == false) goto L29;
        if (r7.containsKey("INAPP_DATA_SIGNATURE_LIST") == false) goto L29;
        ArrayList<String> r11 = r7.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
        ArrayList<String> r12 = r7.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> r13 = r7.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        if (r11 != null) goto L21;
        zzb.zzj("BillingClient", String.format("Bundle returned from %s contains null SKUs list.", new Object[]{r9}));
        return new x0(r10, 56);
    L21:
        if (r12 != null) goto L24;
        zzb.zzj("BillingClient", String.format("Bundle returned from %s contains null purchases list.", new Object[]{r9}));
        return new x0(r10, 57);
    L24:
        if (r13 != null) goto L28;
        zzb.zzj("BillingClient", String.format("Bundle returned from %s contains null signatures list.", new Object[]{r9}));
        return new x0(r10, 58);
    L28:
        return new x0(g0.l, 1);
    }
}
