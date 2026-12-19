package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.match.memberlist;

import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.teamBattle.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends BaseItemProvider<UserInfo, BaseViewHolder> {
    public b() {
    }

    public void a(@NotNull BaseViewHolder r1, @Nullable UserInfo r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "helper");
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, UserInfo r2, int r3) {
        a(r1, r2, r3);
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return R.layout.item_game_lobby_match_vs;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    }
}
