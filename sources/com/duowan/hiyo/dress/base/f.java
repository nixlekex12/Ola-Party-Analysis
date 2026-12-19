package com.duowan.hiyo.dress.base;

import biz.UserInfo;
import com.duowan.hiyo.dress.base.bean.h;
import java.util.List;
import net.ihago.money.api.dressup.EUri;
import net.ihago.money.api.dressup.NotifyUserDressing;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public interface f {
    void a(@NotNull EUri r1, @NotNull NotifyUserDressing r2);

    void b(@NotNull UserInfo r1, @NotNull UserInfo r2, @NotNull List<h> r3, boolean r4);
}
