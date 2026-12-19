package com.duowan.hiyo.dress.innner.business.autopay;

import com.hgrouter.service.b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public interface a extends b {
    void aj(@NotNull Reward r1, @NotNull Function1<? super Boolean, Unit> r2);

    void le(@NotNull Function1<? super List<com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a>, Unit> r1);

    void nN(@NotNull Reward r1, @NotNull Function1<? super Boolean, Unit> r2);
}
