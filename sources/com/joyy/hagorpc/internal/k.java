package com.joyy.hagorpc.internal;

import com.joyy.hagorpc.INetworkClient;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface k extends com.hago.kmmbase.g {
    @NotNull
    String A();

    @NotNull
    com.joyy.hagorpc.i.c B(@Nullable Integer r1);

    @NotNull
    String c();

    int d();

    @Nullable
    INetworkClient e();

    boolean g();

    @NotNull
    String getDeviceId();

    @NotNull
    String getLanguage();

    @NotNull
    String getToken();

    @NotNull
    String getUid();

    boolean i(@NotNull String r1);

    @NotNull
    com.joyy.hagorpc.h j();

    boolean k(@NotNull String r1);

    @Nullable
    com.joyy.hagorpc.i.b l(@NotNull com.joyy.hagorpc.i.a r1);

    int m();

    @NotNull
    com.joyy.hagorpc.m n();

    @NotNull
    com.joyy.hagorpc.j o();

    @NotNull
    String p();

    boolean r(@NotNull String r1, int r2);

    @NotNull
    Map<String, String> u(@NotNull String r1, boolean r2);

    @NotNull
    com.joyy.hagorpc.l x();

    @NotNull
    Pair<Boolean, Long> y();

    boolean z(@NotNull String r1);
}
