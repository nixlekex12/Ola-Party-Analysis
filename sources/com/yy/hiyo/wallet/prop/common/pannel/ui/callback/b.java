package com.yy.hiyo.wallet.prop.common.pannel.ui.callback;

import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.wallet.prop.common.pannel.ui.bottom.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b extends a {
    boolean getActivityViewVisible();

    @NotNull
    View getCurrencyView();

    @NotNull
    View getSendView();

    @NotNull
    View getView();

    void i8();

    void setGiftLayer(@Nullable ViewGroup r1);

    void setMIsConsumeGuideShown(boolean r1);

    void setOnSendClickInterceptor(@Nullable j r1);
}
