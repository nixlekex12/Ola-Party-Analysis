package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3484Mz implements View.OnClickListener {
    public static String[] A02;
    public final /* synthetic */ C3477Ms A00;
    public final /* synthetic */ U5 A01;

    static {
        A02 = new String[]{"Oq", "EvGClE7if1wWI664DgGuGJMVxIj5MmF8", "WEj5b", "ZnP49bXAxkKFgNqp8", "Y2wBPaH57L9Gttlp", "AMrJJ9So27w7KiYttAq3AFMsZzT3RVfH", "8te6O8WI5P7ERWBX", "5xXH0hCktOzz8vKUWRcLVJoUpm5lTBxe"};
    }

    public ViewOnClickListenerC3484Mz(U5 r1, C3477Ms r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        this.A00.A01();     // Catch: Throwable -> L8
        this.A01.A0B.ACI(C2U.A05);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        if (A02[5].charAt(20) == 'D') goto L14;
        A02[2] = "snOHg";
        KL.A00(th, this);
        return;
    L14:
        throw new RuntimeException();
    }
}
