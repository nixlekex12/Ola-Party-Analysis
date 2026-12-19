package com.duowan.hiyo.dress.innner.service;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class MallTab extends TopMallTab {
    public MallTab(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        super(r2, null);
    }

    @Override // com.duowan.hiyo.dress.innner.service.TopMallTab
    @NotNull
    public String toString() {
        return "MallTab-" + super.toString();
    }
}
