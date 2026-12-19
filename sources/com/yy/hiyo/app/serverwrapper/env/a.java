package com.yy.hiyo.app.serverwrapper.env;

import com.yy.appbase.service.h;
import com.yy.hiyo.app.ServiceManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements h {
    public a() {
    }

    @Override // com.yy.appbase.service.h
    @NotNull
    public com.yy.framework.service.h mN() {
        com.yy.framework.service.h r0 = ServiceManager.v().u();
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance().baseEnv");
        return r0;
    }
}
