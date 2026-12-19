package com.yy.hiyo.channel.plugins.radio.lunmic.service;

import com.yy.hiyo.channel.plugins.radio.lunmic.data.AnchorScheduleInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    void a(@NotNull String r1, long r2, @NotNull List<com.yy.hiyo.channel.plugins.radio.lunmic.data.e> r4, @NotNull Function1<? super Boolean, Unit> r5);

    void b(@NotNull String r1);

    void c(@NotNull String r1, @NotNull AnchorScheduleInfo r2, @NotNull List<com.yy.hiyo.channel.plugins.radio.lunmic.data.e> r3, @NotNull Function1<? super Boolean, Unit> r4);

    void d(@NotNull String r1);

    void e(@NotNull String r1, @NotNull AnchorScheduleInfo r2, @NotNull Function1<? super Boolean, Unit> r3);
}
