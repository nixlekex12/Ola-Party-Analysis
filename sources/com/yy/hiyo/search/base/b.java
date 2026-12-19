package com.yy.hiyo.search.base;

import androidx.annotation.MainThread;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.search.base.data.NSearchModuleData;
import net.ihago.rec.srv.home.SearchGamesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b extends com.hgrouter.service.b {
    void De(@NotNull String r1, @Nullable k<SearchGamesRes> r2);

    void P5(@NotNull NSearchType r1, @Nullable k<?> r2);

    void QE(@Nullable k<SearchGamesRes> r1);

    @NotNull
    NSearchModuleData a();

    void jC(@NotNull NSearchType r1, @NotNull String r2, @Nullable k<?> r3);

    @MainThread
    void resetData();

    void rg(@NotNull NSearchType r1, @Nullable k<?> r2);
}
