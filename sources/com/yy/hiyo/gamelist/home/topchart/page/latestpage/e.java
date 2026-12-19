package com.yy.hiyo.gamelist.home.topchart.page.latestpage;

import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.databinding.b0;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.TopChartGameItemData;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.CustomViewFlipper;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.RankType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends BaseVH<com.yy.hiyo.gamelist.home.adapter.item.topchart.d> {
    private static final int A = 0;
    private static final int B = 0;

    @NotNull
    private static final String C = null;

    @NotNull
    private static final String D = null;

    @NotNull
    public static final a z = null;

    @NotNull
    private final b0 d;

    @NotNull
    private final String f;

    @NotNull
    private final RoundImageView g;

    @NotNull
    private final CircleImageView h;

    @NotNull
    private final CircleImageView i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final CircleImageView[] m;

    @NotNull
    private final CustomViewFlipper n;

    @NotNull
    private final TextView o;

    @NotNull
    private final com.yy.hiyo.gamelist.home.ui.widget.flipper.a p;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.item.bisect.a q;
    private final RoundImageView r;

    @NotNull
    private final YYTextView s;

    @NotNull
    private final RecycleImageView t;

    @Nullable
    private String u;
    private int v;

    @Nullable
    private final com.yy.hiyo.gamelist.home.adapter.item.base.b w;
    private final int x;

    @NotNull
    private TopChartGameItemData y;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.topchart.page.latestpage.e$a$a, reason: collision with other inner class name */
        public static final class C1927a extends BaseItemBinder<com.yy.hiyo.gamelist.home.adapter.item.topchart.d, e> {
            final /* synthetic */ String b;

            C1927a(String r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected e q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                b0 r5 = b0.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new e(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.gamelist.home.adapter.item.topchart.d, e> a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "topEntranceGid");
            return new C1927a(r2);
        }
    }

    static {
        z = new a(null);
        int r0 = w0.j(com.yy.base.g.b) / 2;
        A = r0;
        int r1 = (int) (r0 * 0.2f);
        B = r1;
        String r2 = x1.v(r1, r1, true);
        Intrinsics.checkNotNullExpressionValue(r2, "getThumbnailPostfixPx(\n …  BOTTOM_ICON_SIZE, true)");
        C = r2;
        String r3 = x1.v(r0, (int) ((r0 * 5.0f) / 8.0f), true);
        Intrinsics.checkNotNullExpressionValue(r3, "getThumbnailPostfixPx(\n …* 5f / 8f).toInt(), true)");
        D = r3;
    }

    public e(@NotNull b0 r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r11, "binding");
        Intrinsics.checkNotNullParameter(r12, "topEntranceGid");
        YYConstraintLayout r0 = r11.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r11;
        this.f = r12;
        View r13 = this.itemView.findViewById(R.id.icon_tag);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.icon_tag)");
        this.g = (RoundImageView) r13;
        View r14 = this.itemView.findViewById(R.id.icon_circle_left);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.icon_circle_left)");
        CircleImageView r15 = (CircleImageView) r14;
        this.h = r15;
        View r1 = this.itemView.findViewById(R.id.icon_circle_right);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.icon_circle_right)");
        CircleImageView r2 = (CircleImageView) r1;
        this.i = r2;
        View r3 = this.itemView.findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tv_name)");
        this.j = (YYTextView) r3;
        View r4 = this.itemView.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_desc)");
        this.k = (YYTextView) r4;
        View r5 = this.itemView.findViewById(R.id.tv_key_note_desc);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tv_key_note_desc)");
        this.l = (YYTextView) r5;
        this.m = new CircleImageView[]{r15, r2};
        View r6 = this.itemView.findViewById(R.id.play_num_flipper);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.play_num_flipper)");
        CustomViewFlipper r7 = (CustomViewFlipper) r6;
        this.n = r7;
        View r8 = this.itemView.findViewById(R.id.tv_play);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.tv_play)");
        this.o = (TextView) r8;
        this.r = (RoundImageView) this.itemView.findViewById(R.id.icon_card_bg);
        View r9 = this.itemView.findViewById(R.id.tvTagFlagIcon);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.tvTagFlagIcon)");
        this.s = (YYTextView) r9;
        View r10 = this.itemView.findViewById(R.id.tvTagFlagLeftDrawable);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.tvTagFlagLeftDrawable)");
        this.t = (RecycleImageView) r10;
        YYPlaceHolderView r16 = r11.d;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.gameDownloadViewHolder");
        this.w = new com.yy.hiyo.gamelist.home.adapter.item.base.b(r16, false, false, 6, null);
        this.x = CommonExtensionsKt.d(Float.valueOf(50.0f)).intValue();
        this.y = new TopChartGameItemData();
        com.yy.hiyo.gamelist.home.ui.widget.flipper.a r17 = new com.yy.hiyo.gamelist.home.ui.widget.flipper.a();
        this.p = r17;
        r17.d(x0.d(R.dimen.new_home_desc));
        r17.c(x0.b(R.color.top_chart_latest_item_desc_color));
        r7.setAdapter(r17);
        r7.setFlipInterval(4000);
        r7.setRandOffset(1000);
        View r18 = this.itemView.findViewById(R.id.svga_bg);
        Intrinsics.checkNotNullExpressionValue(r18, "itemView.findViewById(R.id.svga_bg)");
        this.q = new com.yy.hiyo.gamelist.home.adapter.item.bisect.a((YYPlaceHolderView) r18);
        com.yy.weight.press.d.c(this.itemView);
        this.itemView.setOnClickListener(new d(this));
    }

    private final void A(TopChartGameItemData r4) {
        if (TextUtils.isEmpty(r4.desc) == true) goto L10;
        if (r4.keyNoteDesc == false) goto L7;
        this.l.setVisibility(0);
        this.k.setVisibility(8);
        YYTextView r0 = this.l;
    L8:
        r0.setText(r4.desc);
    L13:
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        return;
    L7:
        this.l.setVisibility(8);
        this.k.setVisibility(0);
        r0 = this.k;
        goto L8
    L10:
        if (r4.player <= 0) goto L12;
        this.k.setVisibility(8);
        this.n.setVisibility(0);
        this.o.setVisibility(0);
        this.p.e(r4.player);
        return;
    L12:
        this.k.setVisibility(8);
        goto L13
    }

    private final void B(TopChartGameItemData r3) {
        TopChartGameItemData r0 = this.y;
        r0.itemId = r3.getGid();
        TopChartGameItemData r1 = this.y;
        r1.bgColor = r3.bgColor;
        com.yy.hiyo.gamelist.home.adapter.item.base.b r4 = this.w;
        if (r4 == null) goto L6;
        r4.p(this.x);
    L6:
        com.yy.hiyo.gamelist.home.adapter.item.base.b r5 = this.w;
        if (r5 == null) goto L9;
        r5.i(this.y);
    L9:
        com.yy.hiyo.gamelist.home.adapter.item.base.b r6 = this.w;
        if (r6 == null) goto L13;
        r6.q();
        return;
    }

    private final void C(long r3) {
        this.s.setVisibility(0);
        this.t.setVisibility(0);
        com.yy.hiyo.gamelist.home.topchart.page.latestpage.a r0 = new com.yy.hiyo.gamelist.home.topchart.page.latestpage.a(r3);
        if (TextUtils.isEmpty(r0.c()) == true) goto L5;
        this.s.setText(r0.c());
        this.s.setBackground(x0.e(r0.a()));
        com.yy.base.imageloader.g.P(this.t, r0.b());
        return;
    L5:
        this.s.setVisibility(8);
        this.t.setVisibility(8);
    }

    private final void D() {
        if (this.n.getVisibility() != 0) goto L6;
        this.n.s();
        return;
    }

    private final void E() {
        if (this.n.getVisibility() != 0) goto L6;
        this.n.l();
        return;
    }

    public static /* synthetic */ void w(e r0, View r1) {
        x(r0, r1);
    }

    private static final void x(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.y();
    }

    private final void y() {
        String r0 = this.u;
        if (r0 == null) goto L23;
        i r1 = (i) ServiceManagerProxy.getService(i.class);
        if (r1 == null) goto L7;
        GameInfo r2 = r1.getGameInfoByGid(getData().b().getGid());
    L8:
        boolean r3 = true;
        if (r2 == null) goto L15;
        GameDownloadInfo r4 = r2.downloadInfo;
        if (r4 == null) goto L15;
        if (r4.isDownloading() != true) goto L15;
    L16:
        if (r3 == false) goto L18;
        r2.downloadInfo.pause();
        return;
    L18:
        Message r5 = Message.obtain();
        r5.obj = r0;
        com.yy.hiyo.gamelist.base.service.a r6 = (com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class);
        if (r6 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue(r5, CrashHianalyticsData.MESSAGE);
        r6.vL(r5);
    L21:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_click").p("topentrance_gid", this.f).p("topchart_tab_id", String.valueOf(RankType.RankType_Latest.getValue())).p("gid", this.u).p("row_id", String.valueOf(this.v)));
        return;
    L15:
        r3 = false;
        goto L16
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        com.yy.hiyo.gamelist.home.adapter.item.base.b r0 = this.w;
        if (r0 == null) goto L5;
        r0.r();
    L5:
        E();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.hiyo.gamelist.home.adapter.item.topchart.d) r1);
    }

    public void z(@NotNull com.yy.hiyo.gamelist.home.adapter.item.topchart.d r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.v = r5.d();
        TopChartGameItemData r0 = r5.f();
        B(r0);
        D();
        this.u = r0.getGid();
        if (p1.G(r0.tagUrl) == false) goto L5;
        com.yy.base.imageloader.g.Q(this.g, r0.tagUrl + C);
        RoundImageView r1 = this.g;
        int r2 = 0;
    L6:
        r1.setVisibility(r2);
        this.j.setText(r0.title);
        A(r0);
        com.yy.base.imageloader.g.Q(this.r, r0.rectangleCover + D);
        C(r5.g());
        return;
    L5:
        r1 = this.g;
        r2 = 8;
        goto L6
    }
}
