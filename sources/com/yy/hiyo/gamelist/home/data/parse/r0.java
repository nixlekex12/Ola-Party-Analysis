package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.a1;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.rubygame.RubyGameItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.rubygame.RubyGameModuleData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.ItemType;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class r0 extends e {
    public r0(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    private final com.yy.hiyo.gamelist.home.adapter.item.rubygame.c f(int r4) {
        int r0 = a1.f().m();
        if (r4 <= 3) goto L6;
        int r1 = (r0 - CommonExtensionsKt.d(90).intValue()) / 3;
        int r5 = r1 - CommonExtensionsKt.d(8).intValue();
        return new com.yy.hiyo.gamelist.home.adapter.item.rubygame.c(r1, CommonExtensionsKt.d(38).intValue() + r5, r5);
    L6:
        return new com.yy.hiyo.gamelist.home.adapter.item.rubygame.c(CommonExtensionsKt.d(90).intValue(), CommonExtensionsKt.d(120).intValue(), CommonExtensionsKt.d(82).intValue());
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r9, @NotNull TabStatic r10, @NotNull Tab r11) {
        Intrinsics.checkNotNullParameter(r9, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r10, "tabStatic");
        Intrinsics.checkNotNullParameter(r11, "tab");
        RubyGameModuleData r0 = new RubyGameModuleData();
        d().b(r0, r10, r11);
        List<Item> r1 = r11.Items;
        if (r1 == null) goto L5;
        int r2 = r1.size();
    L6:
        com.yy.hiyo.gamelist.home.adapter.item.rubygame.c r3 = f(r2);
        r0.setListBgHeight(r3.b() + CommonExtensionsKt.d(36).intValue());
        List<AItemData> r4 = r0.itemList;
        List<Item> r12 = r11.Items;
        if (r12 != null) goto L9;
        r12 = kotlin.collections.r.m();
    L9:
        ArrayList r5 = new ArrayList(kotlin.collections.r.w(r12, 10));
        Iterator<T> r13 = r12.iterator();
    L11:
        if (r13.hasNext() == false) goto L19;
        Item r6 = (Item) r13.next();
        RubyGameItemData r7 = new RubyGameItemData(r3);
        r7.moduleData = r0;
        r7.itemId = r6.ItemID;
        r7.contentId = r6.ContentId;
        int r8 = (int) r6.Type.longValue();
        if (r8 != ItemType.ItemTypeGame.getValue()) goto L16;
        f.b(this, r7, r9.get(r6.Game.ID), r6.Game.Dynamic);
    L18:
        r5.add(r7);
        goto L11
    L16:
        if (r8 != ItemType.ItemTypeBanner.getValue()) goto L18;
        e(r7, r10, r6.Banner);
        goto L18
    L19:
        r4.addAll(r5);
        return r0;
    L5:
        r2 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType != TabTypeEnum.TabRedGemStoneEnt) goto L5;
        return true;
    L5:
        return false;
    }
}
