package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.partygame.PartyGameItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.partygame.PartyGameModuleData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import net.ihago.rec.srv.home.VideoEntConf;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class q0 extends e {

    @NotNull
    public static final a b = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public q0(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @NotNull
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r7, @NotNull TabStatic r8, @NotNull Tab r9) {
        Intrinsics.checkNotNullParameter(r7, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r8, "tabStatic");
        Intrinsics.checkNotNullParameter(r9, "tab");
        PartyGameModuleData r0 = new PartyGameModuleData();
        d().b(r0, r8, r9);
        r0.desc = "";
        List<AItemData> r10 = r0.itemList;
        List<Item> r11 = r9.Items;
        if (r11 != null) goto L5;
        r11 = kotlin.collections.r.m();
    L5:
        ArrayList r1 = new ArrayList();
        Iterator<T> r12 = r11.iterator();
    L7:
        if (r12.hasNext() == false) goto L13;
        Item r2 = (Item) r12.next();
        PartyGameItemData r3 = new PartyGameItemData();
        r3.moduleData = r0;
        r3.itemId = r2.ItemID;
        r3.contentId = r2.ContentId;
        f.b(this, r3, r7.get(r2.Game.ID), r2.Game.Dynamic);
        com.yy.hiyo.gamelist.home.data.t r4 = r7.get(r2.Game.ID);
        if (r4 == null) goto L11;
        VideoEntConf r5 = r4.o();
    L12:
        r3.setVideoEntConf(r5);
        r1.add(r3);
        goto L7
    L11:
        r5 = null;
        goto L12
    L13:
        r10.addAll(r1);
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType == TabTypeEnum.TabTypeGameTagChannels) goto L5;
    L7:
        return false;
    L5:
        if (((int) r3.UIType.longValue()) != TabUIType.TabUITypeGameTagChannels.getValue()) goto L7;
        return true;
    }
}
