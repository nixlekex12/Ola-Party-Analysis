package com.yy.hiyo.service;

import com.yy.framework.core.m;
import com.yy.hiyo.home.base.d;
import com.yy.webservice.event.JsEvent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements d {
    public a(@Nullable m r1) {
    }

    @Override // com.yy.hiyo.home.base.d
    @NotNull
    public JsEvent[] qC(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        return new com.yy.hiyo.web.a(r2).tO();
    }
}
