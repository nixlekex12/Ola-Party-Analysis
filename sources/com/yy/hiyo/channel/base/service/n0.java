package com.yy.hiyo.channel.base.service;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface n0 extends com.hgrouter.service.b {

    public interface a {
        @NotNull
        List<Long> a();
    }

    @Nullable
    com.yy.hiyo.channel.base.bean.e0 G5(long r1, long r3);

    void Nn(@NotNull List<Long> r1);

    void hr(@NotNull Function1<? super com.yy.hiyo.channel.base.bean.g0, Unit> r1);

    void onDestroy();

    void yK(@NotNull a r1);
}
