package com.yy.hiyo.login.hw;

import android.content.Intent;
import com.yy.framework.core.m;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.b;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.e;
import com.yy.hiyo.login.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends b {
    public a(@NotNull m r2, @NotNull e r3, @NotNull JLoginTypeInfo r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        Intrinsics.checkNotNullParameter(r4, "loginTypeInfo");
        super(r2, r3, r4, 12);
    }

    @Override // com.yy.hiyo.login.b
    public void AO(@Nullable AccountInfo r1, @Nullable g r2) {
    }

    @Override // com.yy.hiyo.login.b
    public void DO() {
    }

    public final void HO() {
    }

    public final void IO(int r1, int r2, @Nullable Intent r3) {
    }
}
