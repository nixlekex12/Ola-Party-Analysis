package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.coinnew.CarouselData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.act.api.goldcoingame.ExchangeLog;
import net.ihago.rec.srv.home.GameItemDynamic;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class CoinParser extends com.yy.hiyo.gamelist.home.data.parse.a {

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ List b;

        public a(Function1 r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ CoinParser a;
        final /* synthetic */ CoinHorizonModuleData b;

        public b(CoinParser r1, CoinHorizonModuleData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            System.nanoTime();
            CoinParser r0 = this.a;
            final CoinHorizonModuleData r2 = this.b;
            CoinParser.f(r0, new CoinParser$parse$2$1(r2));
        }
    }

    public CoinParser(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    public static /* synthetic */ void e(Function1 r0, List r1) {
        h(r0, r1);
    }

    public static final /* synthetic */ void f(CoinParser r0, Function1 r1) {
        r0.g(r1);
    }

    private final void g(final Function1<? super List<? extends CarouselData>, Unit> r3) {
        com.yy.hiyo.gamelist.home.adapter.item.coingame.a.h().g(new t(r3));
    }

    private static final void h(Function1 r3, List r4) {
        Intrinsics.checkNotNullParameter(r3, "$next");
        ArrayList r0 = new ArrayList();
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(CarouselData.parseExchangeLog((ExchangeLog) r5.next()));
        goto L4
    L6:
        com.yy.base.taskexecutor.u.X(new a(r3, r0), 0);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r21, @NotNull TabStatic r22, @NotNull Tab r23) {
        Intrinsics.checkNotNullParameter(r21, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r22, "tabStatic");
        Intrinsics.checkNotNullParameter(r23, "tab");
        int r11 = 0;
        boolean r12 = true;
        if (((int) r22.UIType.longValue()) != TabUIType.TabUITypeList_3_n_slider.getValue()) goto L5;
        boolean r2 = true;
    L6:
        CoinHorizonModuleData r13 = new CoinHorizonModuleData();
        d().b(r13, r22, r23);
        r13.setColumn(Math.max(1, Math.min(r23.Items.size(), (int) r22.MaxColumn.longValue())));
        int r0 = 3;
        r13.setRow(Math.min(((Number) CommonExtensionsKt.y(r2, 3, 2)).intValue(), r23.Items.size() / r13.getColumn()));
        if (r23.Items.size() >= (r13.getColumn() * 2)) goto L10;
        r13.setRow(1);
    L10:
        if (r23.Items.size() <= r13.getRow()) goto L12;
        boolean r14 = true;
    L14:
        if (r23.Items.size() > 6) goto L16;
        boolean r15 = true;
    L17:
        List<AItemData> r9 = r13.itemList;
        List<Item> r1 = r23.Items;
        if (r1 != null) goto L20;
        r1 = kotlin.collections.r.m();
    L20:
        ArrayList r8 = new ArrayList(kotlin.collections.r.w(r1, 10));
        Iterator<T> r3 = r1.iterator();
    L22:
        if (r3.hasNext() == false) goto L32;
        Item r6 = (Item) r3.next();
        if (r2 == false) goto L27;
        AItemData r4 = new CoinSingleItemData(r14);
    L26:
        AItemData r7 = r4;
        r7.moduleData = r13;
        r7.contentId = r6.ContentId;
        r7.itemId = r6.ItemID;
        r7.moduleRow = r11;
        r7.moduleColumn = r11;
        r7.isGold = r12;
        j0 r5 = d();
        Long r10 = r6.Game.ID;
        Intrinsics.checkNotNullExpressionValue(r10, "it.Game.ID");
        long r16 = r10.longValue();
        GameItemDynamic r17 = r6.Game.Dynamic;
        Intrinsics.checkNotNullExpressionValue(r17, "it.Game.Dynamic");
        ArrayList r18 = r8;
        r5.j(r7, r21, r16, r17, r6);
        r18.add(r7);
        r8 = r18;
        r9 = r9;
        r0 = 3;
        r11 = 0;
        r12 = true;
        goto L22
    L27:
        CommonGameCardItemData r19 = new CommonGameCardItemData();
        if (r15 == false) goto L30;
        r19.setUiType(4);
        r4 = r19;
        goto L26
    L30:
        r19.setUiType(r0);
        r4 = r19;
        goto L26
    L32:
        List<AItemData> r110 = r9;
        r110.addAll(r8);
        com.yy.base.taskexecutor.u.X(new b(this, r13), 0);
        return r13;
    L16:
        r15 = false;
        goto L17
    L12:
        r14 = false;
        goto L14
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r3, @NotNull TabStatic r4) {
        Intrinsics.checkNotNullParameter(r3, "tab");
        Intrinsics.checkNotNullParameter(r4, "tabStatic");
        if (r4.TabType == TabTypeEnum.TabGoldcoin) goto L5;
    L9:
        return false;
    L5:
        if (((int) r4.UIType.longValue()) != TabUIType.TabUITypeList_3_n_slider.getValue()) goto L7;
    L8:
        return true;
    L7:
        if (((int) r4.UIType.longValue()) != TabUIType.TabUITypeGrid_2_n_slider.getValue()) goto L9;
        goto L8
    }
}
