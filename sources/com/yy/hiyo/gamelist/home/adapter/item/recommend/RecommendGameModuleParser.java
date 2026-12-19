package com.yy.hiyo.gamelist.home.adapter.item.recommend;

import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData;
import com.yy.hiyo.gamelist.home.data.parse.j0;
import com.yy.hiyo.gamelist.home.data.t;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class RecommendGameModuleParser extends com.yy.hiyo.gamelist.home.data.parse.a {

    @NotNull
    private final kotlin.j b;

    public RecommendGameModuleParser(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
        this.b = kotlin.k.b(RecommendGameModuleParser$mRecommendDataCenter$2.INSTANCE);
    }

    private final RecommendGameDataCenter e() {
        return (RecommendGameDataCenter) this.b.getValue();
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, t> r10, @NotNull TabStatic r11, @NotNull Tab r12) {
        Intrinsics.checkNotNullParameter(r10, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r11, "tabStatic");
        Intrinsics.checkNotNullParameter(r12, "tab");
        GridModuleItemData r0 = new GridModuleItemData();
        d().d(r0, r10, r11, r12, Math.max((int) r11.MaxColumn.longValue(), (int) r11.ItemPerRow.longValue()), (int) r11.MaxRow.longValue(), null);
        e().Q(r0);
        r0.supportSplit = false;
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType != TabTypeEnum.TabRecommand_3_37) goto L5;
        return true;
    L5:
        return false;
    }
}
