package com.yy.hiyo.gamelist.home.adapter.item.big;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.data.parse.j0;
import com.yy.hiyo.gamelist.home.data.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class e extends com.yy.hiyo.gamelist.home.data.parse.a {
    public e(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, t> r7, @NotNull TabStatic r8, @NotNull Tab r9) {
        Intrinsics.checkNotNullParameter(r7, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r8, "tabStatic");
        Intrinsics.checkNotNullParameter(r9, "tab");
        BigCardModuleData r0 = new BigCardModuleData();
        d().b(r0, r8, r9);
        r0.setRow(1);
        r0.setColumn(r9.Items.size());
        r0.itemList.clear();
        List<AItemData> r10 = r0.itemList;
        List<Item> r11 = r9.Items;
        Intrinsics.checkNotNullExpressionValue(r11, "tab.Items");
        ArrayList r1 = new ArrayList(r.w(r11, 10));
        Iterator<T> r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L9;
        Item r2 = (Item) r12.next();
        GameItemData r3 = new GameItemData();
        r3.moduleData = r0;
        r3.setViewType(20038);
        t r4 = r7.get(r2.Game.ID);
        if (r4 == null) goto L8;
        t.q.c(r3, r4);
    L8:
        r3.contentId = r2.ContentId;
        r1.add(r3);
        goto L4
    L9:
        r10.addAll(r1);
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r3, @NotNull TabStatic r4) {
        Intrinsics.checkNotNullParameter(r3, "tab");
        Intrinsics.checkNotNullParameter(r4, "tabStatic");
        if (TabUIType.TabUITypeBigCardBannerGame.getValue() != ((int) r4.UIType.longValue())) goto L5;
        return true;
    L5:
        return false;
    }
}
