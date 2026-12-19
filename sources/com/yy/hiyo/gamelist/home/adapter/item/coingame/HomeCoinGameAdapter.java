package com.yy.hiyo.gamelist.home.adapter.item.coingame;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.widget.GameLabelView;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.CustomViewFlipper;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class HomeCoinGameAdapter extends BaseQuickAdapter<CoinGameItemData, BaseViewHolder> {

    @NotNull
    public static final a l = null;
    private static final int m = 0;
    private static final int n = 0;

    @NotNull
    private static final String o = null;

    @NotNull
    private static final String p = null;

    @NotNull
    private static final String q = null;

    @NotNull
    private List<CoinGameItemData> i;
    private final int j;

    @NotNull
    private final com.yy.hiyo.gamelist.home.ui.widget.flipper.a k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
        int r0 = w0.j(g.b) / 2;
        m = r0;
        int r1 = (int) (r0 * 0.2f);
        n = r1;
        String r2 = x1.v(r0, (int) ((r0 * 5.0f) / 8.0f), true);
        Intrinsics.checkNotNullExpressionValue(r2, "getThumbnailPostfixPx(\n …* 5f / 8f).toInt(), true)");
        o = r2;
        String r3 = x1.v(r1, r1, true);
        Intrinsics.checkNotNullExpressionValue(r3, "getThumbnailPostfixPx(\n …  BOTTOM_ICON_SIZE, true)");
        p = r3;
        String r4 = x1.v((int) (r0 * 0.08f), (int) (r0 * 0.08f), true);
        Intrinsics.checkNotNullExpressionValue(r4, "getThumbnailPostfixPx(\n …H * 0.08f).toInt(), true)");
        q = r4;
    }

    public HomeCoinGameAdapter(@NotNull List<CoinGameItemData> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        super(R.layout.layout_coin_game_item, r2);
        this.i = r2;
        this.j = CommonExtensionsKt.d(Float.valueOf(50.0f)).intValue();
        com.yy.hiyo.gamelist.home.ui.widget.flipper.a r3 = new com.yy.hiyo.gamelist.home.ui.widget.flipper.a();
        this.k = r3;
        r3.d(x0.d(R.dimen.new_home_desc));
        r3.c(x0.b(R.color.white));
    }

    private final void t(BaseViewHolder r6, CoinGameItemData r7) {
        View r0 = r6.getView(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r0, "helper.getView(R.id.tv_desc)");
        YYTextView r1 = (YYTextView) r0;
        View r2 = r6.getView(R.id.play_num_flipper);
        Intrinsics.checkNotNullExpressionValue(r2, "helper.getView(R.id.play_num_flipper)");
        CustomViewFlipper r3 = (CustomViewFlipper) r2;
        View r8 = r6.getView(R.id.tv_play);
        Intrinsics.checkNotNullExpressionValue(r8, "helper.getView(R.id.tv_play)");
        TextView r9 = (TextView) r8;
        r3.setAdapter(this.k);
        r3.setFlipInterval(4000);
        r3.setRandOffset(1000);
        if (TextUtils.isEmpty(r7.desc) == true) goto L5;
        r1.setVisibility(0);
        r3.setVisibility(8);
        r9.setVisibility(8);
        r1.setText(r7.desc);
        return;
    L5:
        int r4 = r7.player;
        r1.setVisibility(8);
        if (r4 <= 0) goto L8;
        r3.setVisibility(0);
        r9.setVisibility(0);
        this.k.e(r7.player);
        return;
    L8:
        r3.setVisibility(8);
        r9.setVisibility(8);
    }

    private final void u(BaseViewHolder r8, CoinGameItemData r9) {
        YYPlaceHolderView r10 = (YYPlaceHolderView) r8.getView(R.id.game_download_view_holder);
        if (r10.getTag() != null) goto L5;
        Intrinsics.checkNotNullExpressionValue(r10, "view");
        com.yy.hiyo.gamelist.home.adapter.item.base.b r6 = new com.yy.hiyo.gamelist.home.adapter.item.base.b(r10, false, false, 6, null);
        r10.setTag(r6);
    L6:
        r6.p(this.j);
        r6.i(r9);
        return;
    L5:
        Object r11 = r10.getTag();
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.item.base.GameDownloadWrapper");
        r6 = (com.yy.hiyo.gamelist.home.adapter.item.base.b) r11;
        goto L6
    }

    private final void v(BaseViewHolder r1, CoinGameItemData r2) {
        View r3 = r1.getView(R.id.play_num_flipper);
        Intrinsics.checkNotNullExpressionValue(r3, "helper.getView(R.id.play_num_flipper)");
        CustomViewFlipper r4 = (CustomViewFlipper) r3;
        if (r4.getVisibility() != 0) goto L6;
        r4.s();
        return;
    }

    private final void w(BaseViewHolder r2) {
        View r3 = r2.getView(R.id.play_num_flipper);
        Intrinsics.checkNotNullExpressionValue(r3, "helper.getView(R.id.play_num_flipper)");
        CustomViewFlipper r4 = (CustomViewFlipper) r3;
        if (r4.getVisibility() != 0) goto L6;
        r4.l();
        return;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, CoinGameItemData r2) {
        r(r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewDetachedFromWindow(RecyclerView.a0 r1) {
        s((BaseViewHolder) r1);
    }

    protected void r(@NotNull BaseViewHolder r12, @Nullable CoinGameItemData r13) {
        Intrinsics.checkNotNullParameter(r12, "helper");
        com.yy.weight.press.d.c(r12.itemView);
        View r0 = r12.getView(R.id.icon_tag);
        Intrinsics.checkNotNullExpressionValue(r0, "helper.getView(R.id.icon_tag)");
        RoundImageView r1 = (RoundImageView) r0;
        View r2 = r12.getView(R.id.icon_circle_left);
        Intrinsics.checkNotNullExpressionValue(r2, "helper.getView(R.id.icon_circle_left)");
        View r3 = r12.getView(R.id.icon_circle_right);
        Intrinsics.checkNotNullExpressionValue(r3, "helper.getView(R.id.icon_circle_right)");
        View r4 = r12.getView(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r4, "helper.getView(R.id.tv_name)");
        YYTextView r5 = (YYTextView) r4;
        View r6 = r12.getView(R.id.game_label);
        Intrinsics.checkNotNullExpressionValue(r6, "helper.getView(R.id.game_label)");
        GameLabelView r7 = (GameLabelView) r6;
        CircleImageView[] r8 = {(CircleImageView) r2, (CircleImageView) r3};
        View r9 = r12.getView(R.id.icon_card_bg);
        Intrinsics.checkNotNullExpressionValue(r9, "helper.getView(R.id.icon_card_bg)");
        RoundImageView r10 = (RoundImageView) r9;
        if (r13 == null) goto L22;
        u(r12, r13);
        com.yy.base.imageloader.g.Q(r10, r13.rectangleCover + o);
        if (p1.G(r13.tagUrl) == false) goto L7;
        com.yy.base.imageloader.g.Q(r1, r13.tagUrl + p);
        r1.setVisibility(0);
    L8:
        List<String> r11 = r13.getFriends();
        if (r11 != null) goto L11;
    L15:
        r5.setText(r13.title);
        t(r12, r13);
        if (r13.gameLabel == null) goto L18;
        r7.setVisibility(0);
        r7.setGameLabel(r13.gameLabel);
    L19:
        v(r12, r13);
        return;
    L18:
        r7.setVisibility(8);
        goto L19
    L11:
        if (r11.isEmpty() == true) goto L15;
        int r14 = Math.min(r11.size(), 2);
        int r15 = 0;
    L13:
        if (r15 >= r14) goto L15;
        com.yy.base.imageloader.g.Q(r8[r15], r11.get(r15) + q);
        r15 = r15 + 1;
        goto L13
    L7:
        r1.setVisibility(8);
        goto L8
    }

    public void s(@NotNull BaseViewHolder r2) {
        Intrinsics.checkNotNullParameter(r2, "helper");
        super.onViewDetachedFromWindow(r2);
        w(r2);
    }
}
