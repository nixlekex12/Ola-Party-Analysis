package com.duowan.hiyo.dress.innner.business.collect.service;

import android.content.Context;
import com.duowan.hiyo.dress.base.c;
import com.duowan.hiyo.dress.base.e;
import com.duowan.hiyo.dress.innner.business.collect.DressCollectViewController;
import com.yy.framework.core.m;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import commodity.CommodityType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.AddWishItemsReq;
import net.ihago.money.api.dressup.BatchGetWishInfoReq;
import net.ihago.money.api.dressup.DressItem;
import net.ihago.money.api.dressup.ListWishItemReq;
import net.ihago.money.api.dressup.RemWishItemsReq;
import net.ihago.money.api.dressup.WishInfo;
import net.ihago.money.api.dressup.WishItem;
import net.ihago.money.api.dressup.WishList;
import net.ihago.money.api.dressup.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCollectService implements c {

    @NotNull
    private final m a;

    @NotNull
    private final a b;

    @NotNull
    private final List<e> c;

    @Nullable
    private DressCollectViewController d;

    public DressCollectService(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        p0.a r3 = p0.a;
        Object r4 = a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r4, "T::class.java.newInstance()");
        this.b = (a) ((l) r4);
        this.c = new ArrayList();
    }

    public static final /* synthetic */ DressCollectViewController b(DressCollectService r0) {
        return r0.d;
    }

    public static final /* synthetic */ m c(DressCollectService r0) {
        return r0.a;
    }

    public static final /* synthetic */ List d(DressCollectService r0) {
        return r0.c;
    }

    public static final /* synthetic */ void e(DressCollectService r0, DressCollectViewController r1) {
        r0.d = r1;
    }

    @Override // com.duowan.hiyo.dress.base.c
    public void Ae(@NotNull final List<DressItem> r4, @NotNull final Function1<? super Long, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "list");
        Intrinsics.checkNotNullParameter(r5, "callback");
        a r0 = this.b;
        AddWishItemsReq r1 = new AddWishItemsReq.Builder().list(r4).build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().list(list).build()");
        r0.a(r1).a().a(new DressCollectService$collect$1(this, r5, r4)).a(new DressCollectService$collect$2(this, r5));
    }

    @Override // com.duowan.hiyo.dress.base.c
    public void B7(@NotNull List<DressItem> r3, @NotNull final Function1<? super List<WishInfo>, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "list");
        Intrinsics.checkNotNullParameter(r4, "callback");
        a r0 = this.b;
        BatchGetWishInfoReq r5 = new BatchGetWishInfoReq.Builder().items(r3).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder().items(list).build()");
        r0.c(r5).a().a(new DressCollectService$reqCollectInfos$1(r4)).a(DressCollectService$reqCollectInfos$2.INSTANCE);
    }

    @Override // com.duowan.hiyo.dress.base.c
    public void Bb(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.c.add(r2);
    }

    @Override // com.duowan.hiyo.dress.base.c
    public void C5(@NotNull final List<DressItem> r4, @NotNull final Function1<? super Long, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "list");
        Intrinsics.checkNotNullParameter(r5, "callback");
        a r0 = this.b;
        RemWishItemsReq r1 = new RemWishItemsReq.Builder().list(r4).build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().list(list).build()");
        r0.r(r1).a().a(new DressCollectService$uncollect$1(this, r5, r4)).a(new DressCollectService$uncollect$2(r5));
    }

    @Override // com.duowan.hiyo.dress.base.c
    public void Dl(final long r3) {
        ArrayList r0 = new ArrayList();
        r0.add(Integer.valueOf(CommodityType.CommodityTypePersonalDecorate.getValue()));
        r0.add(Integer.valueOf(CommodityType.CommodityTypeMakeUp.getValue()));
        r0.add(Integer.valueOf(CommodityType.CommodityTypeMount.getValue()));
        e3(r3, r0, new DressCollectService$checkShowCollectWishHalfDialog$1(this, r3));
    }

    @Override // com.duowan.hiyo.dress.base.c
    public void Ux() {
        com.yy.base.logger.m.l("FTDress.DressCollectService", "onGameDestroy clear", new Object[0]);
        DressCollectViewController r0 = this.d;
        if (r0 == null) goto L5;
        r0.n();
    L5:
        this.d = null;
    }

    @Override // com.duowan.hiyo.dress.base.c
    public void cs() {
    }

    @Override // com.duowan.hiyo.dress.base.c
    public void e3(long r3, @NotNull List<Integer> r5, @NotNull final Function1<? super List<WishList>, Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "categories");
        Intrinsics.checkNotNullParameter(r6, "callback");
        a r0 = this.b;
        ListWishItemReq r4 = new ListWishItemReq.Builder().uid(Long.valueOf(r3)).categories(r5).build();
        Intrinsics.checkNotNullExpressionValue(r4, "Builder().uid(uid).categories(categories).build()");
        r0.p(r4).a().a(new DressCollectService$reqCollections$1(r6)).a(DressCollectService$reqCollections$2.INSTANCE);
    }

    @Override // com.duowan.hiyo.dress.base.c
    public void mp(long r4) {
        Context r1 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "env.context");
        DressCollectViewController r0 = new DressCollectViewController(r1);
        this.d = r0;
        final com.duowan.hiyo.dress.innner.business.collect.dialog.c r2 = r0.q(r4);
        ArrayList r3 = new ArrayList();
        r3.add(Integer.valueOf(CommodityType.CommodityTypePersonalDecorate.getValue()));
        r3.add(Integer.valueOf(CommodityType.CommodityTypeMakeUp.getValue()));
        r3.add(Integer.valueOf(CommodityType.CommodityTypeMount.getValue()));
        e3(r4, r3, new DressCollectService$showCollectWishFullDialog$1(r2, this));
    }

    @Override // com.duowan.hiyo.dress.base.c
    public void n8(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.c.remove(r2);
    }

    @Override // com.duowan.hiyo.dress.base.c
    public void ws(long r4, @NotNull final Function1<? super List<WishItem>, Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        a r0 = this.b;
        ListWishItemReq r5 = new ListWishItemReq.Builder().uid(Long.valueOf(r4)).latest(3L).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder().uid(uid).latest(3).build()");
        r0.p(r5).a().a(new DressCollectService$reqCollectionsForProfileCard$1(r6)).a(DressCollectService$reqCollectionsForProfileCard$2.INSTANCE);
    }
}
