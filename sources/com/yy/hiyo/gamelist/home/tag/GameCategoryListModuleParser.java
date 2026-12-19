package com.yy.hiyo.gamelist.home.tag;

import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameCategoryListModuleParser extends com.yy.hiyo.gamelist.home.data.parse.a {

    @NotNull
    private final kotlin.j b;

    public GameCategoryListModuleParser(@NotNull com.yy.hiyo.gamelist.home.data.parse.j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
        this.b = kotlin.k.b(GameCategoryListModuleParser$mModuleData$2.INSTANCE);
    }

    private final GameCategoryListModuleData e() {
        return (GameCategoryListModuleData) this.b.getValue();
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r3, @NotNull TabStatic r4, @NotNull Tab r5) {
        Intrinsics.checkNotNullParameter(r3, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r4, "tabStatic");
        Intrinsics.checkNotNullParameter(r5, "tab");
        int r6 = (int) r4.MaxRow.longValue();
        if (r6 > 0) goto L5;
        r6 = 5;
    L5:
        e().setShowLimit(r6 * 2);
        d().b(e(), r4, r5);
        return e();
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType == TabTypeEnum.TabTags) goto L5;
    L7:
        return false;
    L5:
        if (((int) r3.UIType.longValue()) != TabUIType.TabUITypeTagsGameList.getValue()) goto L7;
        return true;
    }
}
