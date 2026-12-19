package com.yy.appbase.service;

import androidx.annotation.NonNull;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface c0 extends com.hgrouter.service.a {

    @FunctionalInterface
    public interface a<T> {
        T a(com.yy.framework.core.m r1, c0 r2);
    }

    @Deprecated
    <T extends com.hgrouter.service.b> void a(@NonNull Class<T> r1, @NonNull a<T> r2);

    boolean b(Class<? extends com.hgrouter.service.b> r1);

    <T extends com.hgrouter.service.b> void c(kotlin.reflect.c<T> r1, Function0<T> r2);

    <T extends com.hgrouter.service.b> void d(@NonNull Class<T> r1, @NonNull com.yy.base.callback.a<T> r2);
}
