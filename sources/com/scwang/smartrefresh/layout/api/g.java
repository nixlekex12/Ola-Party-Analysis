package com.scwang.smartrefresh.layout.api;

import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public interface g extends com.scwang.smartrefresh.layout.listener.f {
    void b(@NonNull h r1, int r2, int r3);

    void c(float r1, int r2, int r3);

    boolean e();

    void g(@NonNull i r1, int r2, int r3);

    @NonNull
    SpinnerStyle getSpinnerStyle();

    @NonNull
    View getView();

    int h(@NonNull i r1, boolean r2);

    void j(@NonNull i r1, int r2, int r3);

    void k(boolean r1, float r2, int r3, int r4, int r5);

    void setPrimaryColors(@ColorInt int... r1);
}
