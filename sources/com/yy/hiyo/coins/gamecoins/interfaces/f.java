package com.yy.hiyo.coins.gamecoins.interfaces;

import com.yy.appbase.data.GameHistoryBean;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface f {
    void a(@NotNull Map<Long, ? extends GameHistoryBean> r1);

    void onError(int r1, @NotNull String r2);
}
