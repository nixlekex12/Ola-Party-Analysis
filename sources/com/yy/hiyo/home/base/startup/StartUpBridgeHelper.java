package com.yy.hiyo.home.base.startup;

import com.yy.hiyo.moduleloader.startup.StartUpBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class StartUpBridgeHelper {

    @NotNull
    public static final StartUpBridgeHelper a = null;

    @NotNull
    private static final kotlin.j b = null;

    static {
        a = new StartUpBridgeHelper();
        b = kotlin.k.b(StartUpBridgeHelper$startUpBridge$2.INSTANCE);
    }

    private StartUpBridgeHelper() {
    }

    public static final /* synthetic */ com.yy.hiyo.main.base.startup.a a(StartUpBridgeHelper r0) {
        return r0.c();
    }

    private final com.yy.hiyo.main.base.startup.a c() {
        return new StartUpBridge();
    }

    @NotNull
    public final com.yy.hiyo.main.base.startup.a b() {
        return (com.yy.hiyo.main.base.startup.a) b.getValue();
    }
}
