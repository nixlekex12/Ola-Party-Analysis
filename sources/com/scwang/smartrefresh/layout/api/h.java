package com.scwang.smartrefresh.layout.api;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* JADX INFO: loaded from: classes4.dex */
public interface h {
    ValueAnimator a(int r1);

    @NonNull
    i b();

    h c(g r1, int r2);

    h d(@NonNull RefreshState r1);

    h e();

    h f(int r1);

    h g(boolean r1);

    h h(int r1, boolean r2);

    h i(@NonNull g r1, boolean r2);
}
