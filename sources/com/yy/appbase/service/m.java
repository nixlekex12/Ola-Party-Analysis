package com.yy.appbase.service;

import java.util.List;
import net.ihago.im.srv.emoji.FavorItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface m {
    void onError(int r1, @NotNull String r2);

    void onSuccess(@NotNull List<FavorItem> r1);
}
