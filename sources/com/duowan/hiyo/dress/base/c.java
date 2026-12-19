package com.duowan.hiyo.dress.base;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.money.api.dressup.DressItem;
import net.ihago.money.api.dressup.WishInfo;
import net.ihago.money.api.dressup.WishItem;
import net.ihago.money.api.dressup.WishList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public interface c extends com.hgrouter.service.b {
    void Ae(@NotNull List<DressItem> r1, @NotNull Function1<? super Long, Unit> r2);

    void B7(@NotNull List<DressItem> r1, @NotNull Function1<? super List<WishInfo>, Unit> r2);

    void Bb(@NotNull e r1);

    void C5(@NotNull List<DressItem> r1, @NotNull Function1<? super Long, Unit> r2);

    void Dl(long r1);

    void Ux();

    void cs();

    void e3(long r1, @NotNull List<Integer> r3, @NotNull Function1<? super List<WishList>, Unit> r4);

    void mp(long r1);

    void n8(@NotNull e r1);

    void ws(long r1, @NotNull Function1<? super List<WishItem>, Unit> r3);
}
