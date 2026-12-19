package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.base.utils.x1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class AvatarAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public AvatarAdapter(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "urls");
        super(R.layout.item_party_game_avatar, r2);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, String r2) {
        r(r1, r2);
    }

    protected void r(@NotNull BaseViewHolder r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "helper");
        Intrinsics.checkNotNullParameter(r3, "item");
        com.yy.base.imageloader.g.R((ImageView) r2.getView(R.id.avatarIv), r3 + x1.s(75), R.drawable.icon_avatar_default_male);
    }
}
