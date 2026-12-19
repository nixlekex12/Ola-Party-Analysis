package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.base.utils.a1;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.game.srv.gameinfo.GameTab;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.ItemType;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class OperateGameModuleParser extends a {

    @NotNull
    private final kotlin.j b;
    private final int c;

    public OperateGameModuleParser(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
        this.b = kotlin.k.b(OperateGameModuleParser$mOperateGameModel$2.INSTANCE);
        this.c = (a1.f().m() * 15) / 360;
    }

    private final o0 e() {
        return (o0) this.b.getValue();
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r9, @NotNull TabStatic r10, @NotNull Tab r11) {
        Intrinsics.checkNotNullParameter(r9, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r10, "tabStatic");
        Intrinsics.checkNotNullParameter(r11, "tab");
        if (r11.Items.size() == 1) goto L5;
        return null;
    L5:
        List<Item> r12 = r11.Items;
        Intrinsics.checkNotNullExpressionValue(r12, "tab.Items");
        Item r13 = (Item) kotlin.collections.r.j0(r12);
        if (r13 == null) goto L13;
        Long r14 = r13.Type;
        long r4 = ItemType.ItemTypeGame.getValue();
        if (r14 == null) goto L13;
        if (r14.longValue() != r4) goto L13;
        boolean r15 = true;
    L14:
        if (r15 == true) goto L16;
        return null;
    L16:
        List<Item> r16 = r11.Items;
        Intrinsics.checkNotNullExpressionValue(r16, "tab.Items");
        Item r17 = (Item) kotlin.collections.r.j0(r16);
        if (r17 != null) goto L19;
        return null;
    L19:
        LinearModuleItemData r2 = new LinearModuleItemData();
        d().b(r2, r10, r11);
        r2.title = null;
        r2.desc = null;
        int r18 = this.c;
        r2.moduleMarginLeft = r18;
        r2.moduleMarginRight = r18;
        r2.orientation = 1;
        r2.serverItemList.add(r17);
        e().i(r2, kotlin.collections.r.e(new GameTab(Long.valueOf(r2.tabId), Collections.singletonList(r17.ItemID))), r17);
        r2.hasBottomDivider = false;
        return r2;
    L13:
        r15 = false;
        goto L14
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r4, @NotNull TabStatic r5) {
        Intrinsics.checkNotNullParameter(r4, "tab");
        Intrinsics.checkNotNullParameter(r5, "tabStatic");
        if (r5.TabType != TabTypeEnum.TabTypeGamePageRec) goto L10;
        Long r6 = r5.UIType;
        long r0 = TabUIType.TabUIType_Game_Itemx3.getValue();
        if (r6 == null) goto L10;
        if (r6.longValue() != r0) goto L10;
        return true;
    L10:
        return false;
    }
}
