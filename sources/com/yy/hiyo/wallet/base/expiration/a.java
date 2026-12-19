package com.yy.hiyo.wallet.base.expiration;

import android.view.View;
import android.view.ViewGroup;
import com.hgrouter.service.b;
import com.yy.hiyo.wallet.base.expiration.bean.ChangeFaceUserData;
import com.yy.hiyo.wallet.base.expiration.bean.RoomChangeFaceMuduleData;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends b {
    void NH(int r1);

    void as(@NotNull String r1, int r2, int r3);

    @NotNull
    ChangeFaceUserData bM(long r1);

    long cO();

    void fx(@NotNull List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r1);

    void g();

    @NotNull
    RoomChangeFaceMuduleData getData();

    void oD(@Nullable View r1, @Nullable ViewGroup r2);

    void onDestroy();

    void uB(@Nullable GiftItemInfo r1);
}
