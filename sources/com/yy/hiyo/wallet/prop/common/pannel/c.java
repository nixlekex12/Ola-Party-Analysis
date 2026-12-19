package com.yy.hiyo.wallet.prop.common.pannel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface c extends com.yy.appbase.basecontract.b<b> {
    void C1();

    void H5(@Nullable List<ActivityAction> r1, String r2);

    void Ha(int r1);

    void I0(com.yy.hiyo.wallet.prop.gift.data.bean.b r1);

    boolean Q1();

    boolean V0();

    void X7(String r1, String r2, ShowGiftPanelParam r3);

    View getCurrencyView();

    Context getDialogContext();

    @Nullable
    View getFirstReceiverView();

    ViewGroup getGiftPanelButtonContainer();

    com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b getGiftPanelButtonView();

    @Nullable
    ViewGroup getPanelContainer();

    View getSendPropView();

    void h1();

    void hide();

    void hideLoading();

    boolean isAnimating();

    void setGiftDecsCallback(x r1);

    void showLoading();

    com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e v9(int r1);

    void x8(String r1);
}
