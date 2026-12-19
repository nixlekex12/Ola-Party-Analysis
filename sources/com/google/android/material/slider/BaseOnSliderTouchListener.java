package com.google.android.material.slider;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public interface BaseOnSliderTouchListener<S> {
    void onStartTrackingTouch(@NonNull S r1);

    void onStopTrackingTouch(@NonNull S r1);
}
