package com.yy.hiyo.plugintools.voter.ui.creator;

import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.plugintools.voter.ui.creator.vh.s;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface c {
    boolean a();

    boolean b(long r1);

    void c(@NotNull s r1);

    @NotNull
    List<m1> d();

    @NotNull
    List<s> e(@NotNull String r1);

    void q(long r1, @NotNull Function1<? super com.yy.hiyo.plugintools.voter.data.a, Unit> r3);
}
