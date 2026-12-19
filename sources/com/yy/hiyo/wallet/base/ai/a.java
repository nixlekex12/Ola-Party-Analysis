package com.yy.hiyo.wallet.base.ai;

import com.hgrouter.service.b;
import com.yy.hiyo.wallet.base.ai.data.AiCimModuleInfo;
import net.ihago.money.api.aipack.GetUserAIDetailRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends b {
    void KM();

    void Kv(@Nullable com.yy.appbase.callback.b<GetUserAIDetailRes> r1);

    void P3(int r1);

    void We(@NotNull String r1, long r2);

    @NotNull
    AiCimModuleInfo getData();

    void i4(long r1);

    void uE(@NotNull AiCimModuleInfo r1, long r2, @NotNull String r4);
}
