package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.challenge.winstreak;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class WinStreakListAdapter extends BaseQuickAdapter<Boolean, BaseViewHolder> {

    @NotNull
    private List<Boolean> i;

    public WinStreakListAdapter(@NotNull List<Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        super(R.layout.item_game_lobby_challenge_medal, r2);
        this.i = r2;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, Boolean r2) {
        r(r1, r2);
    }

    protected void r(@NotNull BaseViewHolder r3, @Nullable Boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "helper");
        if (r4 == null) goto L17;
        boolean r5 = r4.booleanValue();
        if (getData().size() < 7) goto L8;
        int r0 = R.drawable.icon_7_win_streak;
    L12:
        if (r5 == true) goto L15;
        r0 = R.drawable.icon_3_streak_default;
    L15:
        r3.setImageResource(R.id.riv_medal, r0);
        return;
    L8:
        if (getData().size() < 5) goto L10;
        r0 = R.drawable.icon_5_win_streak;
        goto L12
    L10:
        r0 = R.drawable.icon_3_win_streak;
        goto L12
    }
}
