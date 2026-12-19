package com.yy.hiyo.pk.base.audio;

import net.ihago.channel.srv.roompk.AcceptSurrenderNotify;
import net.ihago.channel.srv.roompk.RejectSurrenderNotify;
import net.ihago.channel.srv.roompk.SurrenderNotify;
import net.ihago.channel.srv.roompk.TeamsNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface f {
    void a(@NotNull TeamsNotify r1);

    void b(@NotNull AcceptSurrenderNotify r1);

    void c(@NotNull RejectSurrenderNotify r1);

    void d(@NotNull SurrenderNotify r1);
}
