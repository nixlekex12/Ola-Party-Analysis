package com.yy.hiyo.login.service;

import com.yy.appbase.service.x;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends x<LoginModuleData> {
    void Dt(long r1);

    void gj(@NotNull AccountInfo r1, int r2, @Nullable Function1<? super n, Unit> r3, @Nullable Function1<? super Integer, Unit> r4);
}
