package com.yy.hiyo.gamelist.home.topchart.page.trendingpage;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.e;
import com.yy.hiyo.gamelist.home.tag.m;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TrendingViewAdapter extends BaseQuickAdapter<com.yy.hiyo.gamelist.home.adapter.item.topchart.a, TrendingHolder> {

    @NotNull
    public static final a j = null;

    @NotNull
    private static final String k = null;

    @NotNull
    private List<? extends com.yy.hiyo.gamelist.home.adapter.item.topchart.a> i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
        String r0 = x1.v(CrashConfig.DEFAULT_MAX_NO_OF_LINES, CrashConfig.DEFAULT_MAX_NO_OF_LINES, true);
        Intrinsics.checkNotNullExpressionValue(r0, "getThumbnailPostfixPx(\n …          200, 200, true)");
        k = r0;
    }

    public TrendingViewAdapter(@NotNull List<? extends com.yy.hiyo.gamelist.home.adapter.item.topchart.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        super(R.layout.layout_home_top_chart_trending_tiem, r2);
        this.i = r2;
    }

    private final void s(BaseViewHolder r5, e r6) {
        YYTextView r0 = (YYTextView) r5.getView(R.id.tvTagFlagIcon);
        RecycleImageView r7 = (RecycleImageView) r5.getView(R.id.tvTagFlagLeftDrawable);
        r0.setVisibility(0);
        r7.setVisibility(0);
        com.yy.hiyo.gamelist.home.topchart.page.trendingpage.a r1 = new com.yy.hiyo.gamelist.home.topchart.page.trendingpage.a(r6.c());
        if (TextUtils.isEmpty(r1.c()) == true) goto L5;
        r0.setText(r1.c());
        r0.setBackground(x0.e(r1.a()));
        g.P(r7, r1.b());
        return;
    L5:
        r0.setVisibility(8);
        r7.setVisibility(8);
    }

    private final void t(BaseViewHolder r4, e r5, boolean r6) {
        RecycleImageView r0 = (RecycleImageView) r4.getView(R.id.ivGameIcon);
        r0.setVisibility(0);
        g.Q(r0, r5.b().squareCover + k);
        RecycleImageView r7 = (RecycleImageView) r4.getView(R.id.ivSurgeGameBg);
        r7.setVisibility(4);
        if (r6 == false) goto L5;
        r7.setVisibility(0);
        return;
    L5:
        r7.setVisibility(4);
    }

    private final void u(BaseViewHolder r5, e r6, boolean r7) {
        YYTextView r0 = (YYTextView) r5.getView(R.id.tvGameName);
        YYTextView r8 = (YYTextView) r5.getView(R.id.tvGameDesc);
        r0.setText(r6.b().title);
        if (r7 == false) goto L5;
        r0.setTypeface(Typeface.DEFAULT_BOLD);
        int r9 = R.color.top_chart_rank_up_color;
    L6:
        r0.setTextColor(x0.b(r9));
        if (TextUtils.isEmpty(r6.b().desc) == true) goto L9;
        r8.setText(r6.b().desc);
        return;
    L9:
        Map<String, m> r10 = r6.b().tag;
        int r1 = 0;
        if (r10 != null) goto L12;
    L15:
        boolean r11 = true;
    L16:
        String r2 = "";
        if (r11 == true) goto L33;
        Map<String, m> r12 = r6.b().tag;
        if (r12 == null) goto L42;
        Iterator<String> r13 = r12.keySet().iterator();
    L22:
        if (r13.hasNext() == false) goto L33;
        String r3 = r13.next();
        if (r1 >= 3) goto L33;
        m r4 = r12.get(r3);
        if (r4 == null) goto L22;
        if (TextUtils.isEmpty(r2) == true) goto L31;
        r2 = r2 + ',' + r4.b();
    L32:
        r1 = r1 + 1;
        goto L22
    L31:
        r2 = r4.b();
        goto L32
    L42:
        return;
    L33:
        r8.setText(r2);
        return;
    L12:
        if (r10.isEmpty() == true) goto L15;
        r11 = false;
        goto L16
    L5:
        r0.setTypeface(Typeface.DEFAULT);
        r9 = R.color.black;
        goto L6
    }

    private final void v(BaseViewHolder r9, e r10, boolean r11) {
        Group r0 = (Group) r9.getView(R.id.surgeGp);
        YYTextView r1 = (YYTextView) r9.getView(R.id.tvRank);
        int r2 = r9.getPosition() + 1;
        if (r11 == false) goto L9;
        r0.setVisibility(0);
        YYTextView r3 = (YYTextView) r9.getView(R.id.tvSurgeRanking);
        if (r2 <= 3) goto L7;
        String r7 = String.valueOf(r2);
    L8:
        r3.setText(r7);
        ((YYTextView) r9.getView(R.id.tvSurgeRankingChange)).setText(String.valueOf(r10.a()));
    L12:
        r1.setVisibility(4);
    L13:
        RecycleImageView r12 = (RecycleImageView) r9.getView(R.id.ivFocalRank);
        if (r2 >= 4) goto L31;
        r12.setVisibility(0);
        if (r2 != 1) goto L18;
        int r4 = R.drawable.medal_first;
    L24:
        g.P(r12, r4);
    L25:
        if (r11 == false) goto L27;
    L28:
        ViewGroup.LayoutParams r13 = r12.getLayoutParams();
        if ((r13 instanceof ConstraintLayout.LayoutParams) == false) goto L34;
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r13)).bottomMargin += 40;
        r12.setLayoutParams(r13);
        return;
    L34:
        return;
    L27:
        if (r10.a() != 0) goto L28;
        return;
    L18:
        if (r2 == 2) goto L22;
        if (r2 != 3) goto L25;
        r4 = R.drawable.medal_third;
        goto L24
    L22:
        r4 = R.drawable.medal_second;
        goto L24
    L31:
        r12.setVisibility(4);
        return;
    L7:
        r7 = "";
        goto L8
    L9:
        r0.setVisibility(8);
        if (r2 <= 3) goto L12;
        r1.setVisibility(0);
        r1.setText(String.valueOf(r2));
        goto L13
    }

    private final void w(BaseViewHolder r7, e r8, boolean r9) {
        YYTextView r0 = (YYTextView) r7.getView(R.id.tvRankUp);
        YYTextView r10 = (YYTextView) r7.getView(R.id.tvRankDown);
        if (r9 == false) goto L5;
    L11:
        r0.setVisibility(4);
        r10.setVisibility(4);
        return;
    L5:
        if (r8.a() == 0) goto L11;
        if (r8.a() <= 0) goto L10;
        r0.setVisibility(0);
        r10.setVisibility(4);
        r0.setText(String.valueOf(r8.a()));
        return;
    L10:
        r0.setVisibility(4);
        r10.setVisibility(0);
        r10.setText(h.J(String.valueOf(r8.a()), "-", "", false, 4, null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, com.yy.hiyo.gamelist.home.adapter.item.topchart.a r2) {
        r((TrendingHolder) r1, r2);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.i.size() <= 20) goto L6;
        return 20;
    L6:
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewDetachedFromWindow(RecyclerView.a0 r1) {
        x((TrendingHolder) r1);
    }

    protected void r(@NotNull TrendingHolder r3, @Nullable com.yy.hiyo.gamelist.home.adapter.item.topchart.a r4) {
        Intrinsics.checkNotNullParameter(r3, "helper");
        if (r4 != null) goto L5;
        return;
    L5:
        if ((r4 instanceof e) == false) goto L13;
        e r5 = (e) r4;
        r3.s(r5);
        boolean r1 = true;
        if (r5.e() == 1) goto L10;
        r1 = false;
    L10:
        v(r3, r5, r1);
        w(r3, r5, r1);
        t(r3, r5, r1);
        u(r3, r5, r1);
        s(r3, r5);
        return;
    }

    public void x(@NotNull TrendingHolder r2) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        super.onViewDetachedFromWindow(r2);
        r2.t();
    }
}
