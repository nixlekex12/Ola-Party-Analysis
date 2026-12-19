package com.yy.hiyo.channel.base.service;

import com.yy.appbase.data.ThemeHistoryDbBean;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface r extends com.hgrouter.service.b {
    void ng(@NotNull List<String> r1);

    void tu(@NotNull String r1);

    void u4(@Nullable com.yy.base.callback.a<List<ThemeHistoryDbBean>> r1);
}
