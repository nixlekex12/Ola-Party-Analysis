package com.yy.game.gamemodule.pkgame.gameresult.ui.rank;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class RankGameRecGroupViewCoin extends RankGameRecGroupView {
    @JvmOverloads
    public RankGameRecGroupViewCoin(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public RankGameRecGroupViewCoin(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
    }

    public /* synthetic */ RankGameRecGroupViewCoin(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.rank.RankGameRecGroupView
    public int getLayoutId() {
        return R.layout.layout_rank_game_rec_group;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.rank.RankGameRecGroupView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
