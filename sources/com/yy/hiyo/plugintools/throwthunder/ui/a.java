package com.yy.hiyo.plugintools.throwthunder.ui;

import com.yy.hiyo.plugintools.throwthunder.data.ThrowThunderData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.money.api.throwthunder.GetPgInfoRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface a {
    void d(long r1);

    void e(@NotNull Function1<? super GetPgInfoRes, Unit> r1);

    @NotNull
    ThrowThunderData getData();

    boolean isGaming();

    boolean isPlaying();

    boolean t1();

    void u1();

    long v1();

    void w1(long r1);

    void x1();
}
