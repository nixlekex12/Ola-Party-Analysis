package com.yy.hiyo.channel.plugins.audiopk.pk.contribution;

import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    void B(boolean r1, boolean r2, int r3);

    void F();

    void G();

    void e(@NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r1, @NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2);

    void f(@NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r1, @NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2);

    @Nullable
    YYTextView getJoinButtonTV();

    void m();

    void s(@NotNull List<com.yy.hiyo.pk.base.audio.bean.a> r1);

    void setOnItemListener(@NotNull Function2<? super com.yy.hiyo.pk.base.audio.bean.a, ? super Boolean, Unit> r1);

    void setOtherJoinScore(long r1);

    void setOwnJoinScore(long r1);

    void w(int r1);

    void z(@NotNull List<com.yy.hiyo.pk.base.audio.bean.a> r1);
}
