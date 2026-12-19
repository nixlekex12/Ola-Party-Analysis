package com.yy.hiyo.gamelist.home.nativead;

import com.yy.base.logger.m;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.data.parse.j0;
import com.yy.hiyo.gamelist.home.data.t;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends com.yy.hiyo.gamelist.home.data.parse.a {
    public e(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @NotNull
    public AModuleData b(@NotNull Map<Long, t> r6, @NotNull TabStatic r7, @NotNull Tab r8) {
        Intrinsics.checkNotNullParameter(r6, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r7, "tabStatic");
        Intrinsics.checkNotNullParameter(r8, "tab");
        m.l("HomeGameTab.NativeAdModule", "parse: tid = " + r8.TID + ", uiType " + r7.UIType + ", ad_loc_id = " + r7.ad_loc_id, new Object[0]);
        AdLinearModuleData r9 = new AdLinearModuleData(false);
        d().b(r9, r7, r8);
        r9.marginRight = 0;
        r9.moduleMarginLeft = 0;
        NativeAdItemData r10 = new NativeAdItemData();
        r10.moduleData = r9;
        Long r0 = r7.UIType;
        long r1 = TabUIType.TabUIType_Advertising_High.getValue();
        if (r0 != null) goto L6;
    L8:
        float r2 = 0.33333334f;
    L9:
        r10.setRatio(r2);
        r10.setAdId((int) r7.ad_loc_id.longValue());
        r9.contentMargin.a();
        r9.itemList.add(r10);
        NativeAdCache.a.e(new b(r9.tabId, r10.getAdId()));
        return r9;
    L6:
        if (r0.longValue() != r1) goto L8;
        r2 = 0.5242424f;
        goto L9
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r5, @NotNull TabStatic r6) {
        Intrinsics.checkNotNullParameter(r5, "tab");
        Intrinsics.checkNotNullParameter(r6, "tabStatic");
        if (r6.TabType != TabTypeEnum.TabTypeAdvertising) goto L15;
        Long r7 = r6.UIType;
        long r0 = TabUIType.TabUIType_Advertising_Low.getValue();
        if (r7 != null) goto L8;
    L9:
        Long r8 = r6.UIType;
        long r1 = TabUIType.TabUIType_Advertising_High.getValue();
        if (r8 == null) goto L15;
        if (r8.longValue() != r1) goto L15;
    L14:
        return true;
    L8:
        if (r7.longValue() == r0) goto L14;
    L15:
        return false;
    }
}
