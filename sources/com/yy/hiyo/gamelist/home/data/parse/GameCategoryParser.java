package com.yy.hiyo.gamelist.home.data.parse;

import android.annotation.SuppressLint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import com.live.party.R;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment"})
public final class GameCategoryParser extends a {

    @NotNull
    private final List<Long> b;

    public GameCategoryParser(@NotNull j0 r4) {
        Intrinsics.checkNotNullParameter(r4, "mainParser");
        super(r4);
        this.b = kotlin.collections.r.p(new Long[]{4294965205L, 4293519359L, 4292473599L, 4293519359L, 4294960609L, 4290690750L});
    }

    public static final /* synthetic */ Drawable e(GameCategoryParser r0, int r1) {
        return r0.f(r1);
    }

    private final Drawable f(int r3) {
        List<Long> r0 = this.b;
        int r4 = (int) r0.get(r3 % r0.size()).longValue();
        Drawable r1 = com.yy.base.utils.x0.e(R.drawable.home_item_round_10dp).mutate();
        Intrinsics.checkNotNullExpressionValue(r1, "getDrawable(R.drawable.h…item_round_10dp).mutate()");
        r1.setColorFilter(r4, PorterDuff.Mode.SRC_IN);
        return r1;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r10, @NotNull TabStatic r11, @NotNull Tab r12) {
        Intrinsics.checkNotNullParameter(r10, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r11, "tabStatic");
        Intrinsics.checkNotNullParameter(r12, "tab");
        GridModuleItemData r0 = new GridModuleItemData();
        r0.column = 3;
        Long r1 = r11.MaxRow;
        Intrinsics.checkNotNullExpressionValue(r1, "tabStatic.MaxRow");
        if (r1.longValue() <= 0) goto L6;
        r0.row = Math.min((int) r11.MaxRow.longValue(), (int) Math.ceil(((double) r12.Items.size()) / 3.0d));
    L6:
        if (r0.row >= 0) goto L8;
        r0.row = 1;
    L8:
        d().d(r0, r10, r11, r12, r0.column, r0.row, new GameCategoryParser$parse$1(this));
        r0.hasMore = false;
        r0.moreList.clear();
        r0.supportSplit = false;
        r0.contentMargin.d = 0;
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r3, @NotNull TabStatic r4) {
        Intrinsics.checkNotNullParameter(r3, "tab");
        Intrinsics.checkNotNullParameter(r4, "tabStatic");
        int r5 = (int) r4.UIType.longValue();
        if (r4.TabType == TabTypeEnum.TabTags) goto L5;
    L9:
        return false;
    L5:
        if (r5 != TabUIType.TabUITypeTagGrid_n_3.getValue()) goto L7;
    L8:
        return true;
    L7:
        if (r5 != TabUIType.TabUITypeGrid_n_3.getValue()) goto L9;
        goto L8
    }
}
