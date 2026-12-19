package com.facebook.ads.internal.api;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@UiThread
public interface AdComponentView {
    void addView(View r1);

    void addView(View r1, int r2);

    void addView(View r1, int r2, int r3);

    void addView(View r1, int r2, ViewGroup.LayoutParams r3);

    void addView(View r1, ViewGroup.LayoutParams r2);

    void onWindowFocusChanged(boolean r1);

    void setLayoutParams(ViewGroup.LayoutParams r1);
}
