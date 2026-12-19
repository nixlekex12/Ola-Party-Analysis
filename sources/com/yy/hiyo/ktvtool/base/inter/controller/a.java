package com.yy.hiyo.ktvtool.base.inter.controller;

import android.view.View;
import com.yy.framework.core.ui.e0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    @NotNull
    View a(@NotNull e0 r1);

    void c(@Nullable Function0<Unit> r1);

    void e();

    @NotNull
    com.yy.hiyo.ktvtool.base.service.b f();

    void onDestroy();
}
