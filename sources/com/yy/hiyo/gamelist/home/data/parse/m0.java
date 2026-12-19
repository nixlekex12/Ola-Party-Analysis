package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.minirank.MiniRankGameData;
import com.yy.hiyo.gamelist.home.adapter.item.minirank.MiniRankItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.minirank.MiniRankModuleData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.GameMiniRankItem;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.ItemGameRankMini;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class m0 extends e {
    public m0(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r17, @NotNull TabStatic r18, @NotNull Tab r19) {
        Intrinsics.checkNotNullParameter(r17, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r18, "tabStatic");
        Intrinsics.checkNotNullParameter(r19, "tab");
        MiniRankModuleData r3 = new MiniRankModuleData();
        d().b(r3, r18, r19);
        List<AItemData> r1 = r3.itemList;
        List<Item> r2 = r19.Items;
        if (r2 != null) goto L5;
        r2 = kotlin.collections.r.m();
    L5:
        ArrayList r4 = new ArrayList();
        Iterator<T> r5 = r2.iterator();
    L7:
        if (r5.hasNext() == false) goto L23;
        Item r6 = (Item) r5.next();
        ItemGameRankMini r7 = r6.item_game_rank_mini;
        boolean r8 = false;
        if (r7 == null) goto L15;
        List<GameMiniRankItem> r9 = r7.game_rank_items;
        if (r9 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue(r9, "game_rank_items");
        if ((!r9.isEmpty()) != true) goto L15;
        r8 = true;
    L15:
        if (r8 == false) goto L16;
        ItemGameRankMini r10 = r6.item_game_rank_mini;
        MiniRankItemData r11 = new MiniRankItemData(r10.rank_name, r10.rank_bg_img);
        r11.moduleData = r3;
        r11.itemId = r6.ItemID;
        r11.contentId = r6.ContentId;
        List<GameMiniRankItem> r12 = r6.item_game_rank_mini.game_rank_items;
        Intrinsics.checkNotNullExpressionValue(r12, "rankItem.item_game_rank_mini.game_rank_items");
        Iterator<T> r13 = r12.iterator();
    L20:
        if (r13.hasNext() == false) goto L22;
        GameMiniRankItem r14 = (GameMiniRankItem) r13.next();
        MiniRankGameData r15 = new MiniRankGameData(r14.score);
        r15.moduleData = r3;
        r15.itemId = r6.ItemID;
        r15.contentId = r6.ContentId;
        f.c(this, r15, r17.get(r14.id), null, 4, null);
        r11.addGameData(r15);
        goto L20
    L22:
        r4.add(r11);
        goto L7
    L16:
        return null;
    L23:
        r1.addAll(r4);
        return r3;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r6, @NotNull TabStatic r7) {
        Intrinsics.checkNotNullParameter(r6, "tab");
        Intrinsics.checkNotNullParameter(r7, "tabStatic");
        TabTypeEnum r8 = r7.TabType;
        TabTypeEnum r0 = TabTypeEnum.TabGameRankMini;
        if (r8 != r0) goto L5;
        boolean r9 = true;
    L6:
        com.yy.base.logger.m.b("MiniRankModuleParser", String.valueOf(r9), new Object[0]);
        if (r7.TabType == r0) goto L11;
        return false;
    L11:
        return true;
    L5:
        r9 = false;
        goto L6
    }
}
