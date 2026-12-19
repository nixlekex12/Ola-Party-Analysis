package com.yy.im.cim;

import android.content.Context;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a {
    @Nullable
    <Service extends com.yy.im.cim.service.a> Service U(@NotNull Class<Service> r1);

    void a(long r1, @NotNull String r3, @Nullable Set<String> r4, @Nullable CIMProxy.e r5);

    void b(@Nullable CIMProxy.e r1);

    void c(@NotNull CIMProxy.f0 r1);

    void d(@NotNull Context r1, long r2);

    @Nullable
    CIMProxy.g0 e();

    void f(@NotNull CIMProxy.f0 r1);

    void g(@NotNull com.yy.im.cim.service.b r1);

    @NotNull
    CIMProxy.State getState();

    @NotNull
    String h();
}
