package com.yy.base.bridge;

import com.yy.appbase.service.c0;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface d {

    public static final class a {
        public static boolean a(@NotNull d r0) {
            return false;
        }
    }

    int a();

    boolean b();

    @NotNull
    ExecutorService c();

    @NotNull
    com.yy.yylite.hiido.bridge.a d();

    @Nullable
    FrameworkBridge.b e();

    boolean f();

    boolean g();

    @Deprecated
    @Nullable
    c0 getServiceManager();
}
