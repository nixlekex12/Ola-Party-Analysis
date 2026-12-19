package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class N9 implements View.OnClickListener {
    public static String[] A02;
    public final /* synthetic */ C3477Ms A00;
    public final /* synthetic */ U4 A01;

    static {
        A02 = new String[]{"TIunxDtIhaUNWzp4pt", "P9jotymXcalp6QY0mceKgA2PKmpL9MmY", "D7hcdAR4gL6eiDwh3neEemk2oNa5HBXr", "yvexzu4B1k7dNWe8D7Or2RByN379E6p0", "Pqli68R1jGGut3mXcbdL9aII4ZRM", "ATTETBfRTuy9XX9zcQNEfkNPOGv1roB9", "U61xFgZvYwebvbfIgBzckGL9tuihnAsk", "Y5vLZmHyGlb7iKoGDQtiStGzi5AFA8c4"};
    }

    public N9(U4 r1, C3477Ms r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r4) {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        this.A00.A01();     // Catch: Throwable -> L8
        this.A01.A0B.ACI(C2U.A05);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
        String[] r2 = A02;
        String r1 = r2[3];
        String r3 = r2[7];
        if (r1.charAt(16) != r3.charAt(16)) goto L12;
        String[] r5 = A02;
        r5[5] = "30YalsquWEYpd1gcKbt6iXjPGudeG4qT";
        r5[1] = "9GHMqcINuHB0R6Mj0oiZfCiPilEGiYS9";
        return;
    L12:
        throw new RuntimeException();
    }
}
