package com.yy.hiyo.tools.revenue.point;

import androidx.lifecycle.LiveData;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface e {
    @NotNull
    LiveData<Pair<PkLuckBag, c>> X0();

    @NotNull
    LiveData<String> a8();

    @NotNull
    LiveData<PkPointStatus> getStatus();
}
