package com.tradplus.ads.common;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public interface IExpressAdInteractionListener {
    void onAdClicked();

    void onAdClicked(View r1, int r2);

    void onAdShow(View r1, int r2);

    void onRenderFail(View r1, String r2, int r3);

    void onRenderSuccess(View r1, float r2, float r3);
}
