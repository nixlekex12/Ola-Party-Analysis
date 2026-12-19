package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WX implements EK {
    public static String[] A06;
    public final C3335Gy A00;
    public final HK A01;
    public final C3702Vk A02;
    public final HP A03;
    public final I3 A04;
    public final AtomicBoolean A05;

    static {
        A06 = new String[]{"z6XOcFfUlZLiYF0seOLnv3ze9s0DdTB", "", "kOUqzIhQkth8unrmunVXM7OloxceXCp", "vNZflObtCpyDQVnjonlKme7G1XHf5P9t", "ltwdc1Rff3GtcYqOYiouDHeI", "qE08X0G6Jnym0xvk75ZNBZoUEwP5MAza", "Z6LnFft16t74Gtd3ASLNWwB", "zHF"};
    }

    public WX(Uri r9, String r10, EL r11) {
        this.A00 = new C3335Gy(r9, 0, -1, r10, 0);
        this.A01 = r11.A02();
        this.A02 = r11.A03(false);
        this.A04 = r11.A04();
        this.A03 = new HP();
        this.A05 = new AtomicBoolean();
    }

    @Override // com.facebook.ads.redexgen.X.EK
    public final void A5D() throws InterruptedException, IOException {
        this.A04.A00(-1000);
        HQ.A03(this.A00, this.A01, this.A02, new byte[131072], this.A04, -1000, this.A03, this.A05, true);     // Catch: Throwable -> L6
        this.A04.A03(-1000);
        return;
    L6:
        th = move-exception;
        this.A04.A03(-1000);
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.EK
    public final float A6o() {
        long r3 = this.A03.A01;
        if (r3 != (-1)) goto L6;
        return -1.0f;
    L6:
        long contentLength = this.A03.A00();
        float r5 = contentLength * 100.0f;
        if (A06[3].charAt(18) != 'l') goto L9;
        A06[5] = "hhB6jfIM7FzfpB2Im4JpX4ZUe2epnCaG";
        return r5 / r3;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.EK
    public final long A6p() {
        return this.A03.A00();
    }

    @Override // com.facebook.ads.redexgen.X.EK
    public final void cancel() {
        this.A05.set(true);
    }

    @Override // com.facebook.ads.redexgen.X.EK
    public final void remove() {
        HQ.A05(this.A01, HQ.A02(this.A00));
    }
}
