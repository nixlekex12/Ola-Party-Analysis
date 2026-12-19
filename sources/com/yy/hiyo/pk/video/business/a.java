package com.yy.hiyo.pk.video.business;

import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import com.yy.base.g;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.data.PkDataManager;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements f0.b {

    @NotNull
    private final PkDataManager a;

    @NotNull
    private final VideoPkCreateParam b;

    @NotNull
    private final IHandlerCallback c;

    public a(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Override // androidx.lifecycle.f0.b
    @NotNull
    public <T extends d0> T create(@NotNull Class<T> r7) {
        Intrinsics.checkNotNullParameter(r7, "modelClass");
        boolean r0 = g.a;     // Catch: Exception -> L8
        Constructor<T> r1 = r7.getDeclaredConstructor(new Class[]{PkDataManager.class, VideoPkCreateParam.class, IHandlerCallback.class});     // Catch: Exception -> L8
        if (r1.isAccessible() == true) goto L6;
        r1.setAccessible(true);     // Catch: Exception -> L8
    L6:
        T r2 = r1.newInstance(new Object[]{this.a, this.b, this.c});     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r2, "constructor.newInstance(…r, createParam, callback)");     // Catch: Exception -> L8
        return r2;
    L8:
        e = move-exception;
        throw new RuntimeException("PresenterProvider 创建 presenter异常，class " + r7, e);
    }
}
