package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class JJ implements View.OnTouchListener {
    public static String[] A01;
    public final /* synthetic */ VE A00;

    static {
        A01 = new String[]{"Jj6DPCpvRav0Dl4Hzko1ZYQ46cJHU9e3", "aRIYRX895b825x5MQHViVQuTPsX5EcgU", "WsB7SnaDyHBw", "ElhXrOblYWeIXKV5fK", "0U38eQ8bNMWMKT3qwHCBhGirZFomfBRA", "KG5ePHom1Hb0a65hRE12sPtgaad7Jk0V", "yn6apVjnupr8JkU7fdbub5PEYmvdUytV", "Qv1reMq3fGwFA"};
    }

    public JJ(VE r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r6, MotionEvent r7) {
        if (VE.A04(this.A00) == null) goto L9;
        int r3 = r7.getAction();
        if (A01[6].charAt(0) == 'l') goto L11;
        String[] r2 = A01;
        r2[1] = "gh2YpB8N5DvGnIVUwjzoCnzlhXQ6xZpi";
        r2[4] = "c0aZKZ8jQy4nragOlR5MHbPn3w24MGfh";
        if (r3 != 1) goto L9;
        VE.A04(this.A00).A0n();
        goto L9
    L11:
        throw new RuntimeException();
    L9:
        return true;
    }
}
