package com.yy.hiyo.gamelist.home.adapter.module.gamewithuser;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.gamewithuser.item.GameWithUserItemData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData;
import com.yy.hiyo.gamelist.home.data.parse.e;
import com.yy.hiyo.gamelist.home.data.parse.f;
import com.yy.hiyo.gamelist.home.data.parse.j0;
import com.yy.hiyo.gamelist.home.data.t;
import com.yy.hiyo.gamelist.home.ui.k;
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
import net.ihago.rec.srv.home.UITypeItemData;
import net.ihago.rec.srv.home.UITypeItemDataGameWithUserAvatar;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a extends e {
    public a(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, t> r9, @NotNull TabStatic r10, @NotNull Tab r11) {
        Intrinsics.checkNotNullParameter(r9, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r10, "tabStatic");
        Intrinsics.checkNotNullParameter(r11, "tab");
        GridModuleItemData r0 = new GridModuleItemData();
        d().b(r0, r10, r11);
        r0.column = 2;
        int r1 = (k.d() - CommonExtensionsKt.d(40).intValue()) / 2;
        int r12 = (r1 * 96) / 160;
        List<AItemData> r2 = r0.itemList;
        List<Item> r13 = r11.Items;
        if (r13 != null) goto L5;
        r13 = r.m();
    L5:
        ArrayList r3 = new ArrayList(r.w(r13, 10));
        Iterator<T> r14 = r13.iterator();
    L7:
        if (r14.hasNext() == false) goto L18;
        Item r4 = (Item) r14.next();
        GameWithUserItemData r5 = new GameWithUserItemData();
        r5.moduleData = r0;
        r5.itemId = r4.ItemID;
        r5.contentId = r4.ContentId;
        UITypeItemData r6 = r4.uITypeItemData;
        if (r6 == null) goto L16;
        UITypeItemDataGameWithUserAvatar r7 = r6.uITypeItemDataGameWithUserAvatar;
        if (r7 == null) goto L16;
        List<String> r8 = r7.playerAvatars;
        if (r8 == null) goto L15;
        r5.setUserIconList(r8);
    L15:
        String r15 = r4.uITypeItemData.uITypeItemDataGameWithUserAvatar.desc;
        Intrinsics.checkNotNullExpressionValue(r15, "item.uITypeItemData.uITy…taGameWithUserAvatar.desc");
        r5.setNewDesc(r15);
    L17:
        r5.setCoverWidth(r1);
        r5.setCoverHeight(r12);
        f.b(this, r5, r9.get(r4.Game.ID), r4.Game.Dynamic);
        r3.add(r5);
    L16:
        r5.setUserIconList(r.m());
        goto L17
    L18:
        r2.addAll(r3);
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r4, @NotNull TabStatic r5) {
        Intrinsics.checkNotNullParameter(r4, "tab");
        Intrinsics.checkNotNullParameter(r5, "tabStatic");
        Long r6 = r5.UIType;
        long r0 = TabUIType.TabUITypeGameWithUserAvatar.getValue();
        if (r6 != null) goto L6;
    L8:
        return false;
    L6:
        if (r6.longValue() != r0) goto L8;
        return true;
    }
}
