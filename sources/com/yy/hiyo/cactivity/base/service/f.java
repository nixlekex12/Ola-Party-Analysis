package com.yy.hiyo.cactivity.base.service;

import java.util.List;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.AwardConfig;
import net.ihago.channel.srv.callact.CreateRes;
import net.ihago.channel.srv.callact.ModifyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface f {
    void a(@NotNull com.yy.hiyo.cactivity.base.param.a r1);

    void b(@NotNull ActInfo r1, @NotNull ActInfo r2, @Nullable com.yy.appbase.callback.b<ModifyRes> r3);

    void c(@NotNull String r1, @Nullable com.yy.appbase.callback.b<String> r2);

    @NotNull
    a d();

    void e(@NotNull com.yy.hiyo.cactivity.base.param.b r1);

    void f(@NotNull String r1, @NotNull String r2, @NotNull String r3, @Nullable String r4, long r5, long r7, boolean r9, @NotNull String r10, @NotNull List<AwardConfig> r11, @Nullable com.yy.appbase.callback.b<CreateRes> r12);
}
