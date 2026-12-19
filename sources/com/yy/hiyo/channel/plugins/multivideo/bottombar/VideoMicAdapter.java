package com.yy.hiyo.channel.plugins.multivideo.bottombar;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class VideoMicAdapter extends BaseQuickAdapter<SeatItem, BaseViewHolder> {

    @NotNull
    private List<? extends SeatItem> i;

    @NotNull
    private List<Long> j;

    public VideoMicAdapter(@NotNull List<? extends SeatItem> r2, @NotNull List<Long> r3) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        Intrinsics.checkNotNullParameter(r3, "mutedList");
        super(R.layout.item_multi_video_mic_avatar, r2);
        this.i = r2;
        this.j = r3;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, SeatItem r2) {
        r(r1, r2);
    }

    protected void r(@NotNull BaseViewHolder r5, @Nullable SeatItem r6) {
        Intrinsics.checkNotNullParameter(r5, "helper");
        RoundImageView r0 = (RoundImageView) r5.getView(R.id.iv_avatar);
        YYTextView r1 = (YYTextView) r5.getView(R.id.tvNick);
        YYTextView r7 = (YYTextView) r5.getView(R.id.tvVideoBtn);
        if (r6 == null) goto L10;
        com.yy.base.imageloader.g.Q(r0, r6.userInfo.avatar + x1.s(75));
        r1.setText(r6.userInfo.nick);
        if (this.j.contains(Long.valueOf(r6.uid)) == false) goto L7;
        r7.setBackground(x0.e(R.drawable.bg_stroke_e2e5e8_3dp));
        r7.setText(x0.k(R.string.multi_video_mic_open_video));
        int r8 = R.color.color_191919;
    L8:
        r7.setTextColor(x0.b(r8));
        return;
    L7:
        r7.setBackground(x0.e(R.drawable.bg_ffc102_24dp));
        r7.setText(x0.k(R.string.multi_video_mic_close_video));
        r8 = R.color.white;
        goto L8
    }
}
