package com.yy.hiyo.gamelist.home.adapter.module.linear;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.friend.FriendsEntranceData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.ui.j;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.recyclerview.FocusTouchRecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class f extends com.yy.hiyo.gamelist.home.adapter.module.b<LinearModuleItemData> implements com.yy.hiyo.gamelist.home.adapter.module.e {
    private static final int q = 0;
    private static final int r = 0;
    private YYRelativeLayout g;
    private RoundImageView h;
    private RecyclerView i;
    private YYView j;
    private RelativeLayout.LayoutParams k;
    private boolean l;
    private com.yy.hiyo.gamelist.home.adapter.b m;
    private LinearLayoutManager n;
    private d o;
    private YYRelativeLayout p;

    class a implements View.OnClickListener {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            f r3 = this.a;
            f.N(r3, (LinearModuleItemData) r3.w());
            com.yy.hiyo.channel.base.hiido.a.a.j("6");
        }
    }

    class b extends LinearLayoutManager {
        final /* synthetic */ f a;

        b(f r1, Context r2, int r3, boolean r4) {
            this.a = r1;
            super(r2, r3, r4);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void setRecycleChildrenOnDetach(boolean r1) {
            super.setRecycleChildrenOnDetach(false);
        }
    }

    static {
        q = w0.d(120.0f);
        r = w0.d(140.0f);
    }

    public f(ModuleContainer r2) {
        this(r2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(ModuleContainer r7, boolean r8) {
        super(r7);
        this.l = r8;
        this.g = new YYRelativeLayout(r7.getContext());
        this.p = new YYRelativeLayout(r7.getContext());
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(q, r);
        r0.addRule(12);
        this.p.setId(R.id.home_linear_left_image);
        RoundImageView r2 = new RoundImageView(r7.getContext());
        this.h = r2;
        r2.setBorderRadius(w0.d(12.0f));
        this.h.r(false, false, true, false);
        this.h.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (e0.i() == false) goto L5;
        this.h.setRotationY(-180.0f);
    L5:
        this.h.setOnClickListener(new a(this));
        this.p.addView(this.h, r0);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-2, -1);
        r1.addRule(12);
        this.g.addView(this.p, r1);
        this.p.setVisibility(8);
        this.i = new FocusTouchRecyclerView(r7.getContext(), "LinearModuleViewHolder");
        new j().a(this.i);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        r3.addRule(17, this.p.getId());
        this.g.addView(this.i, r3);
        r7.setModuleContentView(this.g);
        com.yy.hiyo.gamelist.home.adapter.b r4 = new com.yy.hiyo.gamelist.home.adapter.b(this.i);
        this.m = r4;
        r4.setHasStableIds(P());
        this.i.setAdapter(this.m);
        if (w() != 0) goto L8;
        int r5 = 0;
    L9:
        RecyclerView r6 = this.i;
        if (r5 != 0) goto L12;
        boolean r9 = true;
    L13:
        r6.setNestedScrollingEnabled(r9);
        b r10 = new b(this, r7.getContext(), r5, false);
        this.n = r10;
        this.i.setLayoutManager(r10);
        d r11 = new d();
        this.o = r11;
        this.i.addItemDecoration(r11);
        this.i.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.a(true));
        RecyclerView r12 = this.i;
        r12.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.g(r12));
        if (r8 == false) goto L17;
        O(this.g);
        return;
    L17:
        return;
    L12:
        r9 = false;
        goto L13
    L8:
        r5 = ((LinearModuleItemData) w()).orientation;
        goto L9
    }

    static /* synthetic */ void N(f r0, AItemData r1) {
        r0.C(r1);
    }

    private void O(YYRelativeLayout r5) {
        this.j = new YYView(r5.getContext());
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(w0.d(100.0f), x0.d(R.dimen.home_bbs_more_height));
        this.k = r0;
        r0.addRule(21, -1);
        this.k.addRule(11, -1);
        this.k.addRule(15, -1);
        this.k.setMarginEnd(-w0.d(100.0f));
        RelativeLayout.LayoutParams r1 = this.k;
        r1.rightMargin = -w0.d(100.0f);
        this.j.setBackgroundColor(x0.b(R.color.color_black_15));
        this.j.setVisibility(8);
        r5.addView(this.j, this.k);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        Q((LinearModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void D(AItemData r1) {
        R((LinearModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        this.m.e(this.i);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r3) {
        super.G(r3);
        this.m.l(this.i, r3);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        Q((LinearModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    protected /* bridge */ /* synthetic */ void M(AModuleData r1) {
        R((LinearModuleItemData) r1);
    }

    protected boolean P() {
        return true;
    }

    public void Q(LinearModuleItemData r5) {
        super.L(r5);
        this.o.b(r5.itemDecoration);
        this.n.setInitialPrefetchItemCount(r5.prefetchItemCount);
        this.n.setOrientation(r5.orientation);
        RecyclerView r0 = this.i;
        if (r5.orientation != 0) goto L5;
        boolean r1 = true;
    L6:
        r0.setNestedScrollingEnabled(r1);
        this.o.d(r5.marginRight);
        this.p.setVisibility(8);
        if ((r5 instanceof FriendsEntranceData) == false) goto L12;
        if (((FriendsEntranceData) r5).startAnim == false) goto L12;
        LayoutAnimationController r2 = AnimationUtils.loadLayoutAnimation(this.itemView.getContext(), R.anim.layout_animation_from_right);
        this.i.setLayoutAnimation(r2);
    L12:
        if (r5.isContentFixedHeight == false) goto L14;
        ViewGroup.LayoutParams r3 = this.i.getLayoutParams();
        r3.height = r5.contentFixedHeight;
        this.i.requestLayout();
    L14:
        T(r5.itemList);
        YYView r6 = this.j;
        if (r6 != null) goto L17;
        return;
    L17:
        if (this.l == false) goto L19;
        r6.setVisibility(0);
        return;
    L19:
        r6.setVisibility(8);
        return;
    L5:
        r1 = false;
        goto L6
    }

    protected void R(LinearModuleItemData r1) {
        Q(r1);
        super.M(r1);
    }

    public void S(int r2) {
        this.m.remove(r2);
    }

    protected void T(List<AItemData> r2) {
        this.m.setData(r2);
    }

    public void U(boolean r2) {
        this.i.setClipChildren(r2);
        this.i.setClipToPadding(r2);
        this.g.setClipChildren(r2);
        this.g.setClipToPadding(r2);
        J().setClipChildren(r2);
        J().setClipToPadding(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* synthetic */ boolean b1(int r1) {
        return com.yy.hiyo.gamelist.home.adapter.module.d.a(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public RecyclerView getRecyclerView() {
        return this.i;
    }
}
