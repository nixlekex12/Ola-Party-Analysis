package com.yy.hiyo.channel.plugins.family.service;

import android.content.Context;
import com.yy.hiyo.channel.plugins.family.base.e;
import com.yy.hiyo.channel.plugins.family.base.m;
import com.yy.hiyo.channel.plugins.family.base.o;
import com.yy.hiyo.channel.plugins.family.guide.FamilyLevelFeatureGuideView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements o {

    @NotNull
    private final e a;

    public a() {
        this.a = new e();
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.o
    public /* bridge */ /* synthetic */ m a(Context r1) {
        return c(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.o
    @NotNull
    public e b() {
        return this.a;
    }

    @NotNull
    public FamilyLevelFeatureGuideView c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new FamilyLevelFeatureGuideView(r2);
    }
}
