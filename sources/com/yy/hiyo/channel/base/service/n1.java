package com.yy.hiyo.channel.base.service;

import com.yy.hiyo.channel.base.FirstEntType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.room.api.relationchainrrec.GetGroups4NewUserRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface n1 extends com.hgrouter.service.b {
    void Ho(@NotNull String r1, @NotNull FirstEntType r2, @NotNull String r3, @NotNull String r4, @NotNull Function1<? super Boolean, Unit> r5);

    void bI(boolean r1, @NotNull com.yy.appbase.common.f<GetGroups4NewUserRes> r2);
}
