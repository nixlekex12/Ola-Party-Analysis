package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: assets/audience_network.dex */
public interface MD {
    void A9Q(Intent r1, Bundle r2, C5V r3);

    void ACW(boolean r1);

    void ACu(boolean r1);

    void AFT(Bundle r1);

    String getCurrentClientToken();

    boolean onActivityResult(int r1, int r2, Intent r3);

    void onDestroy();
}
