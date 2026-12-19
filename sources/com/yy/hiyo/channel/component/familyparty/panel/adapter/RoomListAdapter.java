package com.yy.hiyo.channel.component.familyparty.panel.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class RoomListAdapter extends BaseQuickAdapter<MyJoinChannelItem, BaseViewHolder> {
    private int i;

    public RoomListAdapter() {
        super(R.layout.family_party_activity_configure_room_adapter);
        this.i = -1;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, MyJoinChannelItem r2) {
        r(r1, r2);
    }

    protected void r(@NotNull BaseViewHolder r4, @Nullable MyJoinChannelItem r5) {
        Intrinsics.checkNotNullParameter(r4, "helper");
        if (r5 == null) goto L13;
        g.Q((ImageView) r4.getView(R.id.mIvChannelIcon), r5.channelAvatar);
        ((YYTextView) r4.getView(R.id.mTvChannelName)).setText(r5.name);
        ((YYTextView) r4.getView(R.id.mTvChannelId)).setText(r5.cvid);
        YYImageView r6 = (YYImageView) r4.getView(R.id.mIvCheck);
        if (r4.getAdapterPosition() != this.i) goto L7;
        int r0 = R.drawable.family_party_activity_configure_notify_all_switch_c;
    L8:
        r6.setImageResource(r0);
        if (r4.getAdapterPosition() != (getItemCount() - 1)) goto L11;
        r4.setGone(R.id.mDivider, false);
        return;
    L11:
        r4.setGone(R.id.mDivider, true);
        return;
    L7:
        r0 = R.drawable.family_party_activity_configure_room_sel_tag_n;
        goto L8
    }

    public final void s(int r1) {
        this.i = r1;
        notifyDataSetChanged();
    }
}
