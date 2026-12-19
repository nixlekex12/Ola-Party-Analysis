package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.coingradegame.CoinGradeItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.coingradegame.CoinGradeActivityItemData;
import com.yy.hiyo.gamelist.home.adapter.module.coingradegame.CoinGradeModuleData;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.GoldCoinGrade;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.ItemBanner;
import net.ihago.rec.srv.home.ItemType;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class s extends e {
    public s(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    public static /* synthetic */ void f(CoinGradeModuleData r0, com.yy.hiyo.coins.base.g r1) {
        g(r0, r1);
    }

    private static final void g(CoinGradeModuleData r1, com.yy.hiyo.coins.base.g r2) {
        Intrinsics.checkNotNullParameter(r1, "$moduleData");
        r2.O3(r1.getCoinGradeList());
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r9, @NotNull TabStatic r10, @NotNull Tab r11) {
        Intrinsics.checkNotNullParameter(r9, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r10, "tabStatic");
        Intrinsics.checkNotNullParameter(r11, "tab");
        final CoinGradeModuleData r0 = new CoinGradeModuleData();
        List<GoldCoinGrade> r1 = r11.goldCoinGrades;
        Intrinsics.checkNotNullExpressionValue(r1, "tab.goldCoinGrades");
        Iterator<T> r2 = r1.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        GoldCoinGrade r3 = (GoldCoinGrade) r2.next();
        List<CoinGradeInfo> r4 = r0.getCoinGradeList();
        CoinGradeInfo r5 = new CoinGradeInfo();
        Integer r6 = r3.gradeTypes;
        Intrinsics.checkNotNullExpressionValue(r6, "it.gradeTypes");
        r5.setGradType(r6.intValue());
        String r7 = r3.desc;
        Intrinsics.checkNotNullExpressionValue(r7, "it.desc");
        r5.setDesc(r7);
        Integer r8 = r3.originStake;
        Intrinsics.checkNotNullExpressionValue(r8, "it.originStake");
        r5.setInitialBet(r8.intValue());
        Integer r12 = r3.ticket;
        Intrinsics.checkNotNullExpressionValue(r12, "it.ticket");
        r5.setTicket(r12.intValue());
        Integer r13 = r3.threshold;
        Intrinsics.checkNotNullExpressionValue(r13, "it.threshold");
        r5.setThreshold(r13.intValue());
        List<Integer> r14 = r5.getMagnifications();
        List<Integer> r15 = r3.multiples;
        Intrinsics.checkNotNullExpressionValue(r15, "it.multiples");
        r14.addAll(r15);
        r4.add(r5);
        AModuleData.a r16 = r0.contentMargin;
        r16.a = 0;
        r16.c = 0;
        goto L4
    L6:
        com.yy.appbase.service.c0 r17 = ServiceManagerProxy.d();
        if (r17 == null) goto L9;
        r17.d(com.yy.hiyo.coins.base.g.class, new r(r0));
    L9:
        d().b(r0, r10, r11);
        List<Item> r18 = r11.Items;
        Intrinsics.checkNotNullExpressionValue(r18, "tab.Items");
        Iterator<T> r19 = r18.iterator();
    L11:
        if (r19.hasNext() == false) goto L19;
        Item r110 = (Item) r19.next();
        if (((int) r110.Type.longValue()) == ItemType.ItemTypeGame.getValue()) goto L14;
        if (((int) r110.Type.longValue()) != ItemType.ItemTypeBanner.getValue()) goto L11;
        CoinGradeActivityItemData r20 = new CoinGradeActivityItemData();
        r20.contentId = r110.ContentId;
        ItemBanner r111 = r110.Banner;
        r20.name = r111.Title;
        r20.bannerUrl = r111.URL;
        r20.gameUrl = r111.MainImg;
        r20.jumpUri = r111.JumpUri;
        r20.moduleData = r0;
        Object r21 = r20;
    L15:
        r0.itemList.add((AItemData) r21);
        goto L11
    L14:
        CoinGradeItemData r22 = new CoinGradeItemData();
        r22.moduleData = r0;
        r22.itemId = r110.ItemID;
        r22.contentId = r110.ContentId;
        f.b(this, r22, r9.get(r110.Game.ID), r110.Game.Dynamic);
        r21 = r22;
        goto L15
    L19:
        r0.supportSplit = false;
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType == TabTypeEnum.TabGoldcoin) goto L5;
    L7:
        return false;
    L5:
        if (((int) r3.UIType.longValue()) != TabUIType.TabUIType_GoidCoin_Grade.getValue()) goto L7;
        return true;
    }
}
