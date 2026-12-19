package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.horizon.GridHorizonWithMoreModuleData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomGameMatchParser extends a {
    public RoomGameMatchParser(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r4, @NotNull TabStatic r5, @NotNull Tab r6) {
        Intrinsics.checkNotNullParameter(r4, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r5, "tabStatic");
        Intrinsics.checkNotNullParameter(r6, "tab");
        int r7 = (int) r5.UIType.longValue();
        final int r2 = 3;
        if (r7 != TabUIType.TabUITypeList_3_n_slider.getValue()) goto L6;
    L11:
        GridHorizonWithMoreModuleData r8 = new RoomGameMatchParser$parse$gridWithMoreData$1(r2);
        r8.hasMore = true;
        d().b(r8, r5, r6);
        return r8;
    L6:
        if (r7 != TabUIType.TabUITypeGrid_2_n_slider.getValue()) goto L9;
        r2 = 2;
        goto L11
    L9:
        if (r7 != TabUIType.TabUITypeGrid_1_n_slider.getValue()) goto L11;
        r2 = 1;
        goto L11
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r3, @NotNull TabStatic r4) {
        Intrinsics.checkNotNullParameter(r3, "tab");
        Intrinsics.checkNotNullParameter(r4, "tabStatic");
        if (r4.TabType == TabTypeEnum.TabFindPlayedUsers) goto L5;
    L11:
        return false;
    L5:
        if (((int) r4.UIType.longValue()) != TabUIType.TabUITypeList_3_n_slider.getValue()) goto L7;
    L10:
        return true;
    L7:
        if (((int) r4.UIType.longValue()) == TabUIType.TabUITypeGrid_2_n_slider.getValue()) goto L10;
        if (((int) r4.UIType.longValue()) != TabUIType.TabUITypeGrid_1_n_slider.getValue()) goto L11;
        goto L10
    }
}
