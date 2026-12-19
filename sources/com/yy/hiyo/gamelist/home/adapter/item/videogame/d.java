package com.yy.hiyo.gamelist.home.adapter.item.videogame;

import com.yy.base.logger.m;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.videogame.VideoGameModuleData;
import com.yy.hiyo.gamelist.home.data.parse.f;
import com.yy.hiyo.gamelist.home.data.parse.j0;
import com.yy.hiyo.gamelist.home.data.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.ItemAdvertising;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.VideoEntConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends com.yy.hiyo.gamelist.home.data.parse.e {

    @NotNull
    private static final a b = null;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public d(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, t> r11, @NotNull TabStatic r12, @NotNull Tab r13) {
        Intrinsics.checkNotNullParameter(r11, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r12, "tabStatic");
        Intrinsics.checkNotNullParameter(r13, "tab");
        VideoGameModuleData r0 = new VideoGameModuleData();
        d().b(r0, r12, r13);
        List<AItemData> r14 = r0.itemList;
        List<Item> r1 = r13.Items;
        if (r1 != null) goto L5;
        r1 = r.m();
    L5:
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r1.iterator();
    L6:
        VideoGameItemData r6 = null;
        if (r3.hasNext() == false) goto L18;
        Item r4 = (Item) r3.next();
        VideoGameItemData r7 = new VideoGameItemData();
        r7.moduleData = r0;
        r7.itemId = r4.ItemID;
        r7.contentId = r4.ContentId;
        f.b(this, r7, r11.get(r4.Game.ID), r4.Game.Dynamic);
        t r5 = r11.get(r4.Game.ID);
        if (r5 == null) goto L11;
        VideoEntConf r8 = r5.r();
    L12:
        r7.setVideoEntConf(r8);
        if (r7.isValid() == false) goto L15;
        r6 = r7;
    L16:
        if (r6 == null) goto L6;
        r2.add(r6);
        goto L6
    L15:
        m.l("VideoGameParser", "video item is invalid " + r7.getGid(), new Object[0]);
        goto L16
    L11:
        r8 = null;
        goto L12
    L18:
        r14.addAll(r2);
        ItemAdvertising r15 = r13.client_replace_item.advertising;
        Integer r16 = r15.ad_loc_id;
        Intrinsics.checkNotNullExpressionValue(r16, "ad.ad_loc_id");
        if (r16.intValue() <= 0) goto L26;
        m.l("VideoGameParser", "video ad, loc_id " + r15.ad_loc_id + ", pos " + r15.replace_pos, new Object[0]);
        List<AItemData> r17 = r0.itemList;
        Intrinsics.checkNotNullExpressionValue(r17, "moduleData.itemList");
        Object r18 = r.k0(r17, r15.replace_pos.intValue() + (-1));
        if ((r18 instanceof VideoGameItemData) == false) goto L23;
        r6 = (VideoGameItemData) r18;
    L23:
        if (r6 == null) goto L26;
        r6.setAd(r15);
    L26:
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType != TabTypeEnum.TabGameVideo) goto L5;
        return true;
    L5:
        return false;
    }
}
