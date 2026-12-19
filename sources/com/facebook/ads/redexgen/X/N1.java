package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class N1 implements View.OnClickListener {
    public static String[] A01;
    public final /* synthetic */ U5 A00;

    static {
        A01 = new String[]{"KnJgliGO", "VwHKKtvbMk7FPKbBmIqapgeuC2T6fwds", "wENtEeepoPFkxQkEwI5qJp4A5OxzxToD", "COqx4q9kDUbjFrhSKPpHQyyB6JO5bBDL", "v63", "lzTgDb46XsVjhse8XoOOStoy8Mg7tCsc", "1yL2I4AIQTHR8fVHiYQ7c9e8uwPzvL3", "TX4RO1m5K"};
    }

    public N1(U5 r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        this.A00.A0B.A8P();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        String[] r2 = A01;
        String r1 = r2[3];
        String r3 = r2[5];
        if (r1.charAt(11) != r3.charAt(11)) goto L12;
        A01[0] = "zPAJp5EfhF2KrfBUqv";
        KL.A00(th, this);
        return;
    L12:
        throw new RuntimeException();
    }
}
