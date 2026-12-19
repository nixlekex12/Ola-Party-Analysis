package com.yy.hiyo.wallet.prop.common.pannel.ui.receiver;

import android.view.View;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.prop.common.pannel.a0;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface e {

    public static final class a {
        @Nullable
        public static View a(@NotNull e r0) {
            return null;
        }

        public static void b(@NotNull e r0) {
        }
    }

    void D0();

    void P2(@Nullable List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r1);

    @Nullable
    View getFirstReceiverView();

    void o(@NotNull GiftItemInfo r1);

    void setPresenter(@NotNull a0 r1);
}
