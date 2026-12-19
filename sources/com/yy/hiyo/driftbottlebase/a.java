package com.yy.hiyo.driftbottlebase;

import com.hgrouter.service.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface a extends b {
    void CJ(@NotNull String r1, int r2, @Nullable Function2<? super Long, ? super String, Unit> r3);

    void KG();

    @NotNull
    DriftData getData();
}
