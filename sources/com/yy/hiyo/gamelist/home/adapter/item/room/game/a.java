package com.yy.hiyo.gamelist.home.adapter.item.room.game;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.widget.GameLabelView;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.CustomViewFlipper;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.press.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.gamelist.home.adapter.item.c<ChannelGameItemData> {

    @NotNull
    public static final C1898a t = null;
    private static final int u = 0;

    @NotNull
    private static final String v = null;

    @NotNull
    private static final String w = null;

    @NotNull
    private static final String x = null;

    @NotNull
    private static final String y = null;

    @NotNull
    private final RoundImageView g;

    @NotNull
    private final RoundImageView h;

    @NotNull
    private final RoundImageView i;

    @NotNull
    private final CircleImageView j;

    @NotNull
    private final CircleImageView k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final YYTextView m;

    @NotNull
    private final CircleImageView[] n;

    @NotNull
    private final GameLabelView o;

    @Nullable
    private final CustomViewFlipper p;

    @NotNull
    private final TextView q;

    @NotNull
    private final com.yy.hiyo.gamelist.home.ui.widget.flipper.a r;

    @NotNull
    private final SVGAImageView s;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.room.game.a$a, reason: collision with other inner class name */
    public static final class C1898a {
        private C1898a() {
        }

        public /* synthetic */ C1898a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        t = new C1898a(null);
        int r0 = (int) (b.a() * 0.2f);
        u = r0;
        String r1 = x1.v(b.a(), (int) ((b.a() * 5.0f) / 8.0f), true);
        Intrinsics.checkNotNullExpressionValue(r1, "getThumbnailPostfixPx(IT…* 5f / 8f).toInt(), true)");
        v = r1;
        String r2 = x1.v(r0, r0, true);
        Intrinsics.checkNotNullExpressionValue(r2, "getThumbnailPostfixPx(BO…, BOTTOM_ICON_SIZE, true)");
        w = r2;
        String r3 = x1.v((int) (b.a() * 0.08f), (int) (b.a() * 0.08f), true);
        Intrinsics.checkNotNullExpressionValue(r3, "getThumbnailPostfixPx((I…H * 0.08f).toInt(), true)");
        x = r3;
        y = "voice_game_room.svga";
    }

    public a(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7);
        View r0 = r7.findViewById(R.id.icon_card_bg);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.icon_card_bg)");
        this.g = (RoundImageView) r0;
        View r1 = r7.findViewById(R.id.bottom_card_bg);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.bottom_card_bg)");
        this.h = (RoundImageView) r1;
        View r2 = r7.findViewById(R.id.icon_tag);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.icon_tag)");
        this.i = (RoundImageView) r2;
        View r3 = r7.findViewById(R.id.icon_circle_left);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.icon_circle_left)");
        CircleImageView r4 = (CircleImageView) r3;
        this.j = r4;
        View r5 = r7.findViewById(R.id.icon_circle_right);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.icon_circle_right)");
        CircleImageView r6 = (CircleImageView) r5;
        this.k = r6;
        View r8 = r7.findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.tv_name)");
        this.l = (YYTextView) r8;
        View r9 = r7.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.tv_desc)");
        this.m = (YYTextView) r9;
        this.n = new CircleImageView[]{r4, r6};
        View r10 = r7.findViewById(R.id.game_label);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.game_label)");
        this.o = (GameLabelView) r10;
        CustomViewFlipper r11 = (CustomViewFlipper) r7.findViewById(R.id.play_num_flipper);
        this.p = r11;
        View r12 = r7.findViewById(R.id.tv_play);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.tv_play)");
        this.q = (TextView) r12;
        View r13 = r7.findViewById(R.id.player_svga_anim);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.player_svga_anim)");
        this.s = (SVGAImageView) r13;
        com.yy.hiyo.gamelist.home.ui.widget.flipper.a r14 = new com.yy.hiyo.gamelist.home.ui.widget.flipper.a();
        this.r = r14;
        r14.d(x0.d(R.dimen.new_home_desc));
        r14.c(x0.b(R.color.white));
        Intrinsics.e(r11);
        r11.setAdapter(r14);
        r11.setFlipInterval(4000);
        r11.setRandOffset(1000);
        d.c(r7);
    }

    private final void L(ChannelGameItemData r4) {
        if (TextUtils.isEmpty(r4.desc) == true) goto L6;
        this.m.setVisibility(0);
        CustomViewFlipper r0 = this.p;
        Intrinsics.e(r0);
        r0.setVisibility(8);
        this.q.setVisibility(8);
        this.m.setText(r4.desc);
        return;
    L6:
        if (r4.player <= 0) goto L8;
        this.m.setVisibility(8);
        CustomViewFlipper r1 = this.p;
        Intrinsics.e(r1);
        r1.setVisibility(0);
        this.q.setVisibility(0);
        this.r.e(r4.player);
        return;
    L8:
        this.m.setVisibility(8);
        CustomViewFlipper r5 = this.p;
        Intrinsics.e(r5);
        r5.setVisibility(8);
        this.q.setVisibility(8);
    }

    private final void M() {
        CustomViewFlipper r0 = this.p;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVisibility() != 0) goto L9;
        this.p.s();
        return;
    }

    private final void N() {
        CustomViewFlipper r0 = this.p;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVisibility() != 0) goto L9;
        this.p.l();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        K((ChannelGameItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.c, com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        M();
        ViewExtensionsKt.m(this.s, y, false, 2, null);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r1) {
        super.G(r1);
        N();
        this.s.I();
    }

    public void K(@NotNull ChannelGameItemData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.A(r6);
        int r0 = i.c(r6.bgColor);
        this.g.setLoadingColor(r0);
        this.h.setLoadingColor(r0);
        g.Q(this.g, r6.rectangleCover + v);
        if (p1.G(r6.tagUrl) == false) goto L5;
        g.Q(this.i, r6.tagUrl + w);
        this.i.setVisibility(0);
    L6:
        this.l.setText(r6.title);
        L(r6);
        if (r6.gameLabel == null) goto L9;
        this.o.setVisibility(0);
        this.o.setGameLabel(r6.gameLabel);
        return;
    L9:
        this.o.setVisibility(8);
        return;
    L5:
        this.i.setVisibility(8);
        goto L6
    }
}
