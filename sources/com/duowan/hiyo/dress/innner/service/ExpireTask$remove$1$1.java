package com.duowan.hiyo.dress.innner.service;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class ExpireTask$remove$1$1 extends Lambda implements Function1<WardrobeItem, Boolean> {
    final /* synthetic */ c $id;

    ExpireTask$remove$1$1(c r1) {
        this.$id = r1;
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@NotNull WardrobeItem r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        return Boolean.valueOf(Intrinsics.c(r2.getKey(), this.$id));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(WardrobeItem r1) {
        return invoke2(r1);
    }
}
