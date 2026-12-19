package com.facebook.ads.internal.api;

import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@UiThread
public interface AdComponentViewParentApi extends AdComponentView {
    void bringChildToFront(View r1);

    void onAttachedToWindow();

    void onDetachedFromWindow();

    void onMeasure(int r1, int r2);

    void onVisibilityChanged(View r1, int r2);

    void setMeasuredDimension(int r1, int r2);
}
