package com.yy.mobile.framework.revenuesdk.gift;

import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface n {
    @MainThread
    void a(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.g r1, @Nullable o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.d> r2, @Nullable o<String> r3, boolean r4);

    void b(int r1, @NotNull com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r2);

    @WorkerThread
    @Nullable
    com.yy.mobile.framework.revenuesdk.gift.callbackresult.e c(int r1, int r2, int r3, int r4, @NotNull String r5, @NotNull List<? extends GiftListFrom> r6);

    @WorkerThread
    @NotNull
    com.yy.mobile.framework.revenuesdk.gift.callbackresult.d d(int r1, int r2, int r3, @NotNull String r4, @NotNull List<? extends GiftListFrom> r5);

    void e(@NotNull Context r1, @NotNull com.yy.mobile.framework.revenuesdk.baseapi.data.c r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.config.a r3, int r4);

    @AnyThread
    void loadGiftFromIdList(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.i r1, @NotNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.f> r2);
}
