package com.yy.hiyo.gamelist.home.data.parse;

import android.text.TextUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.banner.BannerItemData;
import com.yy.hiyo.gamelist.home.adapter.module.banner.BannerModuleItemData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.BannerShowType;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.ItemBanner;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c extends a {
    public c(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    public static /* synthetic */ void e(BannerModuleItemData r0, com.yy.hiyo.game.service.i r1) {
        g(r0, r1);
    }

    private final BannerModuleItemData f(Map<Long, com.yy.hiyo.gamelist.home.data.t> r16, TabStatic r17, Tab r18) {
        final BannerModuleItemData r8 = new BannerModuleItemData();
        d().b(r8, r17, r18);
        if (TextUtils.isEmpty(r8.emojIcon) == true) goto L5;
    L10:
        r8.contentMargin.b = 0;
    L12:
        if (com.yy.base.utils.r.f(r18.Items) == true) goto L35;
        Iterator<Item> r12 = r18.Items.iterator();
        int r13 = 0;
    L15:
        if (r12.hasNext() == false) goto L31;
        Item r14 = r12.next();
        j0 r0 = d();
        Intrinsics.checkNotNullExpressionValue(r14, "item");
        AItemData r1 = r0.c(r16, r18, r17, r14, r8, 0);
        if (r1 == null) goto L19;
        r1.moduleData = r8;
        r8.itemList.add(r1);
        r1.moduleColumn = r13;
        r1.moduleRow = 0;
        r1.contentId = r14.ContentId;
        r1.itemId = r14.ItemID;
    L21:
        if (r8.getHighQuality() == true) goto L30;
        ItemBanner r2 = r14.Banner;
        if (r2 == null) goto L30;
        Long r3 = r2.ShowType;
        long r4 = BannerShowType.BannerShowTypeHigh.getValue();
        if (r3 == null) goto L30;
        if (r3.longValue() != r4) goto L30;
        r8.setHighQuality(true);
    L30:
        r13 = r13 + 1;
        goto L15
    L19:
        com.yy.base.logger.m.d("HomeUiParse.Banner", "parseBanner home item failed, item: %s", new Object[]{r14.Type});
        goto L21
    L31:
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L34;
        r5.d(com.yy.hiyo.game.service.i.class, new b(r8));
    L34:
        return r8;
    L35:
        com.yy.base.logger.m.d("HomeUiParse.Banner", "parseBanner banner item list is empty", new Object[0]);
        return null;
    L5:
        if (TextUtils.isEmpty(r8.title) == false) goto L10;
        if (TextUtils.isEmpty(r8.desc) == false) goto L10;
        r8.contentMargin.b = com.yy.base.utils.w0.d(10.0f);
        goto L12
    }

    private static final void g(BannerModuleItemData r3, com.yy.hiyo.game.service.i r4) {
        Intrinsics.checkNotNullParameter(r3, "$moduleData");
        List<AItemData> r5 = r3.itemList;
        Intrinsics.checkNotNullExpressionValue(r5, "moduleData.itemList");
        ArrayList r0 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L11;
        AItemData r1 = (AItemData) r6.next();
        if ((r1 instanceof BannerItemData) == false) goto L8;
        GameInfo r2 = ((BannerItemData) r1).buildGameInfo();
    L9:
        if (r2 == null) goto L4;
        r0.add(r2);
        goto L4
    L8:
        r2 = null;
        goto L9
    L11:
        r4.addOrUpdateNoneModeGameInfo(r0);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r2, @NotNull TabStatic r3, @NotNull Tab r4) {
        Intrinsics.checkNotNullParameter(r2, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        Intrinsics.checkNotNullParameter(r4, "tab");
        return f(r2, r3, r4);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r4, @NotNull TabStatic r5) {
        Intrinsics.checkNotNullParameter(r4, "tab");
        Intrinsics.checkNotNullParameter(r5, "tabStatic");
        Long r6 = r5.UIType;
        long r0 = TabUIType.TabUITypeBanner.getValue();
        if (r6 != null) goto L6;
    L8:
        return false;
    L6:
        if (r6.longValue() != r0) goto L8;
        return true;
    }
}
