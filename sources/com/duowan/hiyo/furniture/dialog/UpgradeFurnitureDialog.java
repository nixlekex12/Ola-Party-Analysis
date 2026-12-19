package com.duowan.hiyo.furniture.dialog;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.duowan.hiyo.dress.base.bean.FLevelInfo;
import com.duowan.hiyo.dress.base.bean.FurnitureInfo;
import com.duowan.hiyo.furniture.base.model.FurnitureModuleData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.weight.LoadingView;
import com.yy.weight.extensions.k;
import com.yy.weight.viewpager.ViewPagerFixed;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.money.api.theme3d.FurnitureStatus;
import net.ihago.money.api.theme3d.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class UpgradeFurnitureDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    public static final a k = null;
    private final long a;

    @NotNull
    private final com.duowan.hiyo.furniture.databinding.c b;
    private final com.duowan.hiyo.furniture.base.c c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;
    private boolean f;

    @NotNull
    private final List<FurnitureInfo> g;

    @Nullable
    private YYRecyclerView h;

    @Nullable
    private FurnitureInfo i;
    private int j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b extends BaseItemBinder.ViewHolder<FLevelInfo> {

        @NotNull
        private final com.duowan.hiyo.furniture.databinding.d b;
        final /* synthetic */ UpgradeFurnitureDialog c;

        public b(@NotNull UpgradeFurnitureDialog r2, com.duowan.hiyo.furniture.databinding.d r3) {
            Intrinsics.checkNotNullParameter(r3, "binding");
            this.c = r2;
            super(r3.b());
            this.b = r3;
        }

        public static /* synthetic */ void s(UpgradeFurnitureDialog r0, FLevelInfo r1, View r2) {
            u(r0, r1, r2);
        }

        private static final void u(UpgradeFurnitureDialog r6, FLevelInfo r7, View r8) {
            Intrinsics.checkNotNullParameter(r6, "this$0");
            Intrinsics.checkNotNullParameter(r7, "$data");
            UpgradeFurnitureDialog.E(r6, UpgradeFurnitureDialog.s(r6), r7);
            com.duowan.hiyo.furniture.base.common.a r0 = com.duowan.hiyo.furniture.base.common.a.a;
            String r1 = UpgradeFurnitureDialog.B(r6).b3();
            long r2 = r7.getFurId();
            FurnitureInfo r9 = UpgradeFurnitureDialog.s(r6);
            if (r9 == null) goto L7;
            FLevelInfo r10 = r9.getCur();
            if (r10 == null) goto L7;
            int r4 = r10.getLevel();
        L8:
            r0.s(r1, r2, r4, r7.getLevel());
            return;
        L7:
            r4 = 0;
            goto L8
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public /* bridge */ /* synthetic */ void setData(FLevelInfo r1) {
            t(r1);
        }

        public void t(@NotNull final FLevelInfo r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            super.setData(r6);
            UpgradeFurnitureDialog r0 = this.c;
            com.yy.base.imageloader.g.D(this.b.c, r6.getIcon(), 58, 58, R.drawable.icon_item_furniture_default);
            this.b.d.setText("LV" + r6.getLevel());
            FurnitureInfo r1 = UpgradeFurnitureDialog.B(r0).ex(r6.getFurId(), UpgradeFurnitureDialog.B(r0).b3());
            YYConstraintLayout r2 = this.b.b();
            boolean r3 = false;
            if (r1 == null) goto L9;
            FLevelInfo r4 = r1.getPreview();
            if (r4 == null) goto L9;
            if (r6.getLevel() != r4.getLevel()) goto L9;
            r3 = true;
        L9:
            r2.setSelected(r3);
            int r5 = r6.getStatus();
            if (r5 != FurnitureStatus.FURNITURE_STATUS_FINISH.getValue()) goto L13;
        L11:
            YYImageView r7 = this.b.b;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.ivStatus");
            k.E(r7);
        L19:
            YYConstraintLayout r8 = this.b.b();
            final UpgradeFurnitureDialog r9 = this.c;
            r8.setOnClickListener(new i(r9, r6));
            return;
        L13:
            if (r5 != FurnitureStatus.FURNITURE_STATUS_DOING.getValue()) goto L17;
            YYImageView r10 = this.b.b;
            Intrinsics.checkNotNullExpressionValue(r10, "binding.ivStatus");
            k.Y(r10);
            YYImageView r11 = this.b.b;
            int r12 = R.drawable.icon_furniture_upgrading;
        L15:
            r11.setImageResource(r12);
            goto L19
        L17:
            if (r5 != FurnitureStatus.FURNITURE_STATUS_NOT_START.getValue()) goto L11;
            YYImageView r13 = this.b.b;
            Intrinsics.checkNotNullExpressionValue(r13, "binding.ivStatus");
            k.Y(r13);
            r11 = this.b.b;
            r12 = R.drawable.icon_furniture_lock;
            goto L15
        }
    }

    @SourceDebugExtension
    public static final class c extends BaseItemBinder<FLevelInfo, b> {
        final /* synthetic */ UpgradeFurnitureDialog b;

        c(UpgradeFurnitureDialog r1) {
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
        protected b q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r7 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            com.duowan.hiyo.furniture.databinding.d r8 = com.duowan.hiyo.furniture.databinding.d.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…ureLevelBinding::inflate)");
            return new b(this.b, r8);
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r9 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
            r8 = com.duowan.hiyo.furniture.databinding.d.c(r9, r6, false);
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class d extends RecyclerView.l {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r3, @NotNull View r4, @NotNull RecyclerView r5, @NotNull RecyclerView.x r6) {
            Intrinsics.checkNotNullParameter(r3, "outRect");
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "parent");
            Intrinsics.checkNotNullParameter(r6, "state");
            super.getItemOffsets(r3, r4, r5, r6);
            r3.top = w0.d(21);
            int r7 = r5.getChildAdapterPosition(r4);
            if (r7 == 0) goto L5;
            float r8 = 7;
        L9:
            r3.left = w0.d(r8);
        L10:
            RecyclerView.Adapter r9 = r5.getAdapter();
            Intrinsics.e(r9);
            if (r7 == (r9.getItemCount() - 1)) goto L13;
            return;
        L13:
            if (e0.f() == false) goto L15;
            r3.right = w0.d((float) 13.5d);
            return;
        L15:
            r3.left = w0.d((float) 13.5d);
            return;
        L5:
            if (e0.f() == false) goto L7;
            r8 = (float) 13.5d;
            goto L9
        L7:
            r3.right = w0.d((float) 13.5d);
            goto L10
        }
    }

    @SourceDebugExtension
    public static final class e extends PagerAdapter {
        final /* synthetic */ UpgradeFurnitureDialog h;

        e(UpgradeFurnitureDialog r1) {
            this.h = r1;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r1, "container");
            Intrinsics.checkNotNullParameter(r3, "object");
            r1.removeView((View) r3);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return UpgradeFurnitureDialog.z(this.h).size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int r2) {
            if (r2 < UpgradeFurnitureDialog.z(this.h).size()) goto L7;
            return "";
        L7:
            return ((FurnitureInfo) UpgradeFurnitureDialog.z(this.h).get(r2)).getName();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r6, int r7) {
            Intrinsics.checkNotNullParameter(r6, "container");
            Context r1 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r1, "container.context");
            LayoutInflater r3 = LayoutInflater.from(r1);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
            com.duowan.hiyo.furniture.databinding.f r8 = com.duowan.hiyo.furniture.databinding.f.c(r3, r6, true);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(container…urnitureBinding::inflate)");
            UpgradeFurnitureDialog r0 = this.h;
            YYRecyclerView r2 = r8.b();
            Intrinsics.checkNotNullExpressionValue(r2, "pagerBinding.root");
            UpgradeFurnitureDialog.C(r0, r2, r7);
            YYRecyclerView r9 = r8.b();
            Intrinsics.checkNotNullExpressionValue(r9, "pagerBinding.root");
            return r9;
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r1, e);
            LayoutInflater r4 = LayoutInflater.from(r1);
            Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
            r8 = com.duowan.hiyo.furniture.databinding.f.c(r4, r6, true);
            goto L7
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "object");
            return Intrinsics.c(r2, r3);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r1, "container");
            Intrinsics.checkNotNullParameter(r3, "object");
            YYRecyclerView r4 = (YYRecyclerView) r3;
            if (UpgradeFurnitureDialog.v(this.h) == r4) goto L10;
            UpgradeFurnitureDialog.F(this.h, r4);
            YYRecyclerView r5 = UpgradeFurnitureDialog.v(this.h);
            if (r5 == null) goto L11;
            RecyclerView.Adapter r6 = r5.getAdapter();
            if (r6 == null) goto L12;
            r6.notifyDataSetChanged();
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    public static final class f implements ViewPager.OnPageChangeListener {
        final /* synthetic */ UpgradeFurnitureDialog a;

        f(UpgradeFurnitureDialog r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r5) {
            FurnitureInfo r6 = (FurnitureInfo) UpgradeFurnitureDialog.z(this.a).get(r5);
            UpgradeFurnitureDialog.X(this.a, r6, null, 2, null);
            com.duowan.hiyo.furniture.base.common.a.a.y(UpgradeFurnitureDialog.B(this.a).b3(), r6.getId());
        }
    }

    static {
        k = new a(null);
    }

    public UpgradeFurnitureDialog(@NotNull Context r9, long r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        super(r9);
        this.a = r10;
        LayoutInflater r11 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");     // Catch: Exception -> L5
        com.duowan.hiyo.furniture.databinding.c r12 = com.duowan.hiyo.furniture.databinding.c.c(r11);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(context, …urnitureBinding::inflate)");
        this.b = r12;
        com.duowan.hiyo.furniture.base.c r13 = (com.duowan.hiyo.furniture.base.c) ServiceManagerProxy.c().U(com.duowan.hiyo.furniture.base.c.class);
        this.c = r13;
        com.yy.base.event.kvo.helper.a r14 = new com.yy.base.event.kvo.helper.a(this);
        this.d = r14;
        ArrayList r0 = new ArrayList();
        this.g = r0;
        this.i = r13.ex(this.a, r13.b3());
        setContentView(r12.b());
        k.k(r12.h, 0, new AnonymousClass1(this), 1, null);
        r12.b.setOnClickListener(new h(this));
        r0.addAll(r13.M().getFurnitureList());
        S();
        r13.jg(new AnonymousClass3(this));
        r14.d(r13.M());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r15 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r12 = com.duowan.hiyo.furniture.databinding.c.c(r15);
        goto L7
    }

    public static final /* synthetic */ com.duowan.hiyo.furniture.base.c B(UpgradeFurnitureDialog r0) {
        return r0.c;
    }

    public static final /* synthetic */ void C(UpgradeFurnitureDialog r0, YYRecyclerView r1, int r2) {
        r0.R(r1, r2);
    }

    public static final /* synthetic */ void D(UpgradeFurnitureDialog r0, com.duowan.hiyo.furniture.base.model.bean.a r1) {
        r0.T(r1);
    }

    public static final /* synthetic */ void E(UpgradeFurnitureDialog r0, FurnitureInfo r1, FLevelInfo r2) {
        r0.W(r1, r2);
    }

    public static final /* synthetic */ void F(UpgradeFurnitureDialog r0, YYRecyclerView r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void H(UpgradeFurnitureDialog r0) {
        r0.Z();
    }

    private final void I() {
        FurnitureInfo r0 = this.i;
        if (r0 == null) goto L141;
        StringBuilder r1 = new StringBuilder();
        r1.append("checkButtonStatus preview ");
        int r4 = 1;
        if (r0.getPreview() != null) goto L7;
        boolean r2 = true;
    L8:
        r1.append(r2);
        r1.append(", preview ");
        if (r0.getPreview() != null) goto L11;
        boolean r3 = true;
    L12:
        r1.append(r3);
        r1.append(" , cur ");
        if (r0.getCur() != null) goto L15;
        boolean r5 = true;
    L16:
        r1.append(r5);
        r1.append(" , show ");
        if (r0.getShow() != null) goto L19;
        boolean r6 = true;
    L20:
        r1.append(r6);
        m.l("UpgradeFurnitureDialog", r1.toString(), new Object[0]);
        int r7 = r0.getStatus();
        Integer r8 = null;
        if (r7 != FurnitureStatus.FURNITURE_STATUS_DOING.getValue()) goto L74;
        if (r0.getPreview() != null) goto L25;
    L71:
        r4 = 5;
    L72:
        this.j = r4;
        return;
    L25:
        if (r0.getCur() == null) goto L71;
        if (r0.getShow() == null) goto L71;
        FLevelInfo r9 = r0.getPreview();
        if (r9 == null) goto L32;
        Integer r10 = Integer.valueOf(r9.getLevel());
    L33:
        Intrinsics.e(r10);
        int r11 = r10.intValue();
        FLevelInfo r12 = r0.getCur();
        if (r12 == null) goto L36;
        Integer r13 = Integer.valueOf(r12.getLevel());
    L37:
        Intrinsics.e(r13);
        if (r11 > r13.intValue()) goto L50;
        FLevelInfo r14 = r0.getPreview();
        if (r14 == null) goto L42;
        Integer r15 = Integer.valueOf(r14.getLevel());
    L43:
        Intrinsics.e(r15);
        int r16 = r15.intValue();
        FLevelInfo r17 = r0.getShow();
        if (r17 == null) goto L46;
        Integer r18 = Integer.valueOf(r17.getLevel());
    L47:
        Intrinsics.e(r18);
        if (r16 == r18.intValue()) goto L50;
    L49:
        r4 = 3;
        goto L72
    L46:
        r18 = null;
        goto L47
    L42:
        r15 = null;
    L50:
        FLevelInfo r19 = r0.getPreview();
        if (r19 == null) goto L53;
        Integer r20 = Integer.valueOf(r19.getLevel());
    L54:
        Intrinsics.e(r20);
        int r21 = r20.intValue();
        FLevelInfo r22 = r0.getShow();
        if (r22 == null) goto L57;
        Integer r23 = Integer.valueOf(r22.getLevel());
    L58:
        Intrinsics.e(r23);
        if (r21 == r23.intValue()) goto L72;
        FLevelInfo r24 = r0.getPreview();
        if (r24 == null) goto L64;
        Integer r25 = Integer.valueOf(r24.getLevel());
    L65:
        Intrinsics.e(r25);
        int r26 = r25.intValue();
        FLevelInfo r27 = r0.getNext();
        if (r27 == null) goto L68;
        r8 = Integer.valueOf(r27.getLevel());
    L68:
        Intrinsics.e(r8);
        if (r26 != r8.intValue()) goto L71;
        r4 = 2;
        goto L72
    L64:
        r25 = null;
        goto L65
    L57:
        r23 = null;
        goto L58
    L53:
        r20 = null;
        goto L54
    L36:
        r13 = null;
        goto L37
    L32:
        r10 = null;
        goto L33
    L74:
        if (r7 != FurnitureStatus.FURNITURE_STATUS_NOT_START.getValue()) goto L125;
        if (r0.getPreview() == null) goto L71;
        if (r0.getCur() == null) goto L71;
        if (r0.getShow() == null) goto L71;
        FLevelInfo r28 = r0.getPreview();
        if (r28 == null) goto L85;
        Integer r29 = Integer.valueOf(r28.getLevel());
    L86:
        Intrinsics.e(r29);
        int r30 = r29.intValue();
        FLevelInfo r31 = r0.getCur();
        if (r31 == null) goto L89;
        Integer r32 = Integer.valueOf(r31.getLevel());
    L90:
        Intrinsics.e(r32);
        if (r30 > r32.intValue()) goto L103;
        FLevelInfo r33 = r0.getPreview();
        if (r33 == null) goto L95;
        Integer r34 = Integer.valueOf(r33.getLevel());
    L96:
        Intrinsics.e(r34);
        int r35 = r34.intValue();
        FLevelInfo r36 = r0.getShow();
        if (r36 == null) goto L99;
        Integer r37 = Integer.valueOf(r36.getLevel());
    L100:
        Intrinsics.e(r37);
        if (r35 == r37.intValue()) goto L103;
    L99:
        r37 = null;
        goto L100
    L95:
        r34 = null;
    L103:
        FLevelInfo r38 = r0.getPreview();
        if (r38 == null) goto L106;
        Integer r39 = Integer.valueOf(r38.getLevel());
    L107:
        Intrinsics.e(r39);
        int r40 = r39.intValue();
        FLevelInfo r41 = r0.getShow();
        if (r41 == null) goto L110;
        Integer r42 = Integer.valueOf(r41.getLevel());
    L111:
        Intrinsics.e(r42);
        if (r40 == r42.intValue()) goto L72;
        FLevelInfo r43 = r0.getPreview();
        if (r43 == null) goto L117;
        Integer r44 = Integer.valueOf(r43.getLevel());
    L118:
        Intrinsics.e(r44);
        int r45 = r44.intValue();
        FLevelInfo r46 = r0.getNext();
        if (r46 == null) goto L121;
        r8 = Integer.valueOf(r46.getLevel());
    L121:
        Intrinsics.e(r8);
        if (r45 != r8.intValue()) goto L71;
        r4 = 4;
        goto L72
    L117:
        r44 = null;
        goto L118
    L110:
        r42 = null;
        goto L111
    L106:
        r39 = null;
        goto L107
    L89:
        r32 = null;
        goto L90
    L85:
        r29 = null;
        goto L86
    L125:
        if (r7 == FurnitureStatus.FURNITURE_STATUS_FINISH.getValue()) goto L127;
        return;
    L127:
        if (r0.getPreview() == null) goto L49;
        if (r0.getShow() == null) goto L49;
        FLevelInfo r47 = r0.getPreview();
        if (r47 == null) goto L134;
        Integer r48 = Integer.valueOf(r47.getLevel());
    L135:
        Intrinsics.e(r48);
        int r49 = r48.intValue();
        FLevelInfo r50 = r0.getShow();
        if (r50 == null) goto L138;
        r8 = Integer.valueOf(r50.getLevel());
    L138:
        Intrinsics.e(r8);
        if (r49 != r8.intValue()) goto L49;
    L134:
        r48 = null;
        goto L135
    L19:
        r6 = false;
        goto L20
    L15:
        r5 = false;
        goto L16
    L11:
        r3 = false;
        goto L12
    L7:
        r2 = false;
        goto L8
    }

    private final void K() {
        int r1 = this.j;
        long r3 = 0;
        if (r1 != 1) goto L5;
        com.duowan.hiyo.furniture.base.common.a r12 = com.duowan.hiyo.furniture.base.common.a.a;
        String r13 = this.c.b3();
        FurnitureInfo r2 = this.i;
        if (r2 == null) goto L98;
        r3 = r2.getId();
    L98:
        long r14 = r3;
        FurnitureInfo r4 = this.i;
        if (r4 == null) goto L103;
        FLevelInfo r5 = r4.getCur();
        if (r5 == null) goto L103;
        int r16 = r5.getLevel();
    L104:
        FurnitureInfo r6 = this.i;
        if (r6 == null) goto L109;
        FLevelInfo r7 = r6.getPreview();
        if (r7 == null) goto L109;
        int r17 = r7.getLevel();
    L110:
        r12.x(r13, r14, r16, r17);
        return;
    L109:
        r17 = 0;
    L103:
        r16 = 0;
        goto L104
    L5:
        if (r1 != 2) goto L7;
        com.duowan.hiyo.furniture.base.c r15 = this.c;
        FurnitureInfo r8 = this.i;
        if (r8 == null) goto L78;
        long r18 = r8.getId();
    L79:
        r15.e4(r18, this.c.b3(), false, new UpgradeFurnitureDialog$clickButton$2(this), new UpgradeFurnitureDialog$clickButton$3(this));
        com.duowan.hiyo.furniture.base.common.a r9 = com.duowan.hiyo.furniture.base.common.a.a;
        String r10 = this.c.b3();
        FurnitureInfo r11 = this.i;
        if (r11 == null) goto L82;
        r3 = r11.getId();
    L82:
        long r19 = r3;
        FurnitureInfo r20 = this.i;
        if (r20 == null) goto L87;
        FLevelInfo r21 = r20.getCur();
        if (r21 == null) goto L87;
        int r110 = r21.getLevel();
    L88:
        FurnitureInfo r22 = this.i;
        if (r22 == null) goto L93;
        FLevelInfo r23 = r22.getPreview();
        if (r23 == null) goto L93;
        int r111 = r23.getLevel();
    L94:
        r9.t(r10, r19, r110, r111);
        return;
    L93:
        r111 = 0;
    L87:
        r110 = 0;
        goto L88
    L78:
        r18 = 0;
        goto L79
    L7:
        if (r1 != 3) goto L9;
        com.duowan.hiyo.furniture.base.c r112 = this.c;
        Intrinsics.checkNotNullExpressionValue(r112, "service");
        String r113 = this.c.b3();
        FurnitureInfo r24 = this.i;
        if (r24 == null) goto L52;
        long r114 = r24.getId();
    L53:
        FurnitureInfo r25 = this.i;
        if (r25 == null) goto L58;
        FLevelInfo r26 = r25.getPreview();
        if (r26 == null) goto L58;
        int r115 = r26.getLevel();
    L59:
        com.duowan.hiyo.furniture.base.c.a.a(r112, r113, r114, r115, null, null, 24, null);
        com.duowan.hiyo.furniture.base.common.a r27 = com.duowan.hiyo.furniture.base.common.a.a;
        String r28 = this.c.b3();
        FurnitureInfo r29 = this.i;
        if (r29 == null) goto L62;
        r3 = r29.getId();
    L62:
        long r30 = r3;
        FurnitureInfo r31 = this.i;
        if (r31 == null) goto L67;
        FLevelInfo r32 = r31.getCur();
        if (r32 == null) goto L67;
        int r116 = r32.getLevel();
    L68:
        FurnitureInfo r33 = this.i;
        if (r33 == null) goto L73;
        FLevelInfo r34 = r33.getPreview();
        if (r34 == null) goto L73;
        int r117 = r34.getLevel();
    L74:
        r27.w(r28, r30, r116, r117);
        return;
    L73:
        r117 = 0;
    L67:
        r116 = 0;
    L58:
        r115 = 0;
        goto L59
    L52:
        r114 = 0;
        goto L53
    L9:
        if (r1 != 4) goto L11;
        com.duowan.hiyo.furniture.base.c r118 = this.c;
        Intrinsics.checkNotNullExpressionValue(r118, "service");
        FurnitureInfo r35 = this.i;
        if (r35 == null) goto L32;
        long r119 = r35.getId();
    L33:
        com.duowan.hiyo.furniture.base.c.a.b(r118, r119, this.c.b3(), null, new UpgradeFurnitureDialog$clickButton$1(this), 4, null);
        com.duowan.hiyo.furniture.base.common.a r36 = com.duowan.hiyo.furniture.base.common.a.a;
        String r37 = this.c.b3();
        FurnitureInfo r38 = this.i;
        if (r38 == null) goto L36;
        r3 = r38.getId();
    L36:
        long r39 = r3;
        FurnitureInfo r40 = this.i;
        if (r40 == null) goto L41;
        FLevelInfo r41 = r40.getCur();
        if (r41 == null) goto L41;
        int r120 = r41.getLevel();
    L42:
        FurnitureInfo r42 = this.i;
        if (r42 == null) goto L47;
        FLevelInfo r43 = r42.getPreview();
        if (r43 == null) goto L47;
        int r121 = r43.getLevel();
    L48:
        r36.v(r37, r39, r120, r121);
        return;
    L47:
        r121 = 0;
    L41:
        r120 = 0;
        goto L42
    L32:
        r119 = 0;
        goto L33
    L11:
        if (r1 != 5) goto L116;
        com.duowan.hiyo.furniture.base.common.a r44 = com.duowan.hiyo.furniture.base.common.a.a;
        String r45 = this.c.b3();
        FurnitureInfo r46 = this.i;
        if (r46 == null) goto L16;
        r3 = r46.getId();
    L16:
        long r47 = r3;
        FurnitureInfo r48 = this.i;
        if (r48 == null) goto L21;
        FLevelInfo r49 = r48.getCur();
        if (r49 == null) goto L21;
        int r122 = r49.getLevel();
    L22:
        FurnitureInfo r50 = this.i;
        if (r50 == null) goto L27;
        FLevelInfo r51 = r50.getPreview();
        if (r51 == null) goto L27;
        int r123 = r51.getLevel();
    L28:
        r44.u(r45, r47, r122, r123);
        return;
    L27:
        r123 = 0;
    L21:
        r122 = 0;
        goto L22
    }

    private final SpannableStringBuilder L(String r11, long r12) {
        d0 r0 = d0.a;
        StringBuilder r2 = new StringBuilder();
        r2.append('+');
        r2.append(r12);
        String r13 = String.format(r11, Arrays.copyOf(new Object[]{r2.toString()}, 1));
        Intrinsics.checkNotNullExpressionValue(r13, "format(format, *args)");
        StringBuilder r1 = new StringBuilder();
        r1.append('+');
        r1.append(r12);
        int r3 = kotlin.text.h.h0(r13, r1.toString(), 0, false, 6, null);
        StringBuilder r4 = new StringBuilder();
        r4.append('+');
        r4.append(r12);
        int r14 = r4.toString().length() + r3;
        SpannableStringBuilder r15 = new SpannableStringBuilder(r13);
        ForegroundColorSpan r16 = new ForegroundColorSpan(x0.b(R.color.black));
        AbsoluteSizeSpan r5 = new AbsoluteSizeSpan(12, true);
        StyleSpan r6 = new StyleSpan(1);
        r15.setSpan(r16, r3, r14, 33);
        r15.setSpan(r5, r3, r14, 33);
        r15.setSpan(r6, r3, r14, 33);
        return r15;
    }

    private final SpannableStringBuilder N(String r8, int r9, long r10) {
        d0 r0 = d0.a;
        String r11 = String.format(r8, Arrays.copyOf(new Object[]{Long.valueOf(r10)}, 1));
        Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
        int r12 = kotlin.text.h.h0(r11, "[image]", 0, false, 6, null);
        int r1 = r12 + 7;
        SpannableStringBuilder r2 = new SpannableStringBuilder(r11);
        Drawable r13 = x0.e(r9);
        if (r9 != R.drawable.icon_me_crystal) goto L7;
        int r14 = w0.d(16);
        int r3 = 18;
    L5:
        r13.setBounds(0, 0, r14, w0.d(r3));
    L9:
        r2.setSpan(new com.yy.weight.span.h(r13, 2, 0.0f), r12, r1, 1);
        return r2;
    L7:
        if (r9 != R.drawable.icon_furniture_ticket_single) goto L9;
        r14 = w0.d(16);
        r3 = 20;
        goto L5
    }

    private final void P() {
        LoadingView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.lvLoading");
        k.E(r0);
        SlidingTabLayout r1 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.stlFurName");
        k.Y(r1);
        View r2 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.viewDivider");
        k.Y(r2);
        ViewPagerFixed r3 = this.b.k;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.vpFurLevels");
        k.Y(r3);
        YYLinearLayout r4 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.llButton");
        k.Y(r4);
    }

    private final void R(YYRecyclerView r4, int r5) {
        r4.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        r0.w(FLevelInfo.class, new c(this));
        r0.y(this.g.get(r5).getLevelList());
        r4.setAdapter(r0);
        r4.addItemDecoration(new d());
    }

    private final void S() {
        this.b.k.setAdapter(new e(this));
        this.b.k.addOnPageChangeListener(new f(this));
        com.duowan.hiyo.furniture.databinding.c r0 = this.b;
        r0.d.setViewPager(r0.k);
        c0();
    }

    private final void T(com.duowan.hiyo.furniture.base.model.bean.a r10) {
        Iterator<T> r0 = r10.a().iterator();
    L3:
        FLevelInfo r2 = null;
        if (r0.hasNext() == false) goto L12;
        Object r1 = r0.next();
        FurnitureInfo r3 = (FurnitureInfo) r1;
        FurnitureInfo r4 = this.i;
        boolean r5 = false;
        if (r4 == null) goto L10;
        if (r3.getId() != r4.getId()) goto L10;
        r5 = true;
    L10:
        if (r5 == false) goto L3;
    L13:
        FurnitureInfo r6 = (FurnitureInfo) r1;
        if (r6 != null) goto L16;
        v.r().e(com.duowan.hiyo.furniture.base.a.a.b(), r10);
        return;
    L16:
        if (r10.c() != Uri.URI_UPGRADE_END.getValue()) goto L32;
        int r11 = r6.getStatus();
        if (r11 != FurnitureStatus.FURNITURE_STATUS_NOT_START.getValue()) goto L26;
        FurnitureInfo r12 = this.i;
        if (r12 == null) goto L32;
        if (r12 == null) goto L24;
        r2 = r12.getNext();
    L24:
        r12.setPreview(r2);
        goto L32
    L26:
        if (r11 != FurnitureStatus.FURNITURE_STATUS_FINISH.getValue()) goto L32;
        r12 = this.i;
        if (r12 == null) goto L32;
        if (r12 == null) goto L24;
        r2 = r12.getCur();
    L32:
        U();
        return;
    L12:
        r1 = null;
        goto L13
    }

    private final void U() {
        YYRecyclerView r0 = this.h;
        if (r0 == null) goto L7;
        RecyclerView.Adapter r1 = r0.getAdapter();
        if (r1 == null) goto L7;
        r1.notifyDataSetChanged();
    L7:
        I();
        Y();
        FurnitureInfo r2 = this.i;
        if (r2 == null) goto L11;
        v.r().e(com.duowan.hiyo.furniture.base.a.a.b(), new com.duowan.hiyo.furniture.base.model.bean.a(0, r.r(new FurnitureInfo[]{r2}), this.c.b3(), 1, null));
        return;
    }

    private final void V() {
        this.g.clear();
        this.g.addAll(this.c.M().getFurnitureList());
        PagerAdapter r0 = this.b.k.getAdapter();
        if (r0 == null) goto L5;
        r0.notifyDataSetChanged();
    L5:
        this.b.d.r();
    }

    private final void W(FurnitureInfo r11, FLevelInfo r12) {
        if (r12 == null) goto L8;
        r11 = this.i;
        if (r11 == null) goto L28;
    L6:
        r11.setPreview(r12);
    L28:
        U();
        return;
    L8:
        if (this.i != null) goto L10;
    L17:
        this.i = r11;
        if (r11 == null) goto L28;
        int r13 = r11.getStatus();
        if (r13 != FurnitureStatus.FURNITURE_STATUS_NOT_START.getValue()) goto L23;
    L21:
        r12 = r11.getNext();
        goto L6
    L23:
        if (r13 == FurnitureStatus.FURNITURE_STATUS_DOING.getValue()) goto L21;
        if (r13 != FurnitureStatus.FURNITURE_STATUS_FINISH.getValue()) goto L28;
        r12 = r11.getShow();
        goto L6
    L10:
        if (r11 == null) goto L14;
        long r1 = r11.getId();
        FurnitureInfo r3 = this.i;
        Intrinsics.e(r3);
        if (r1 != r3.getId()) goto L14;
        boolean r2 = true;
    L15:
        if (r2 == true) goto L17;
        FurnitureInfo r4 = this.i;
        Intrinsics.e(r4);
        r4.setPreview(null);
        v r5 = v.r();
        int r6 = com.duowan.hiyo.furniture.base.a.a.b();
        FurnitureInfo r7 = this.i;
        Intrinsics.e(r7);
        r5.e(r6, new com.duowan.hiyo.furniture.base.model.bean.a(0, r.r(new FurnitureInfo[]{r7}), this.c.b3(), 1, null));
    L14:
        r2 = false;
        goto L15
    }

    static /* synthetic */ void X(UpgradeFurnitureDialog r0, FurnitureInfo r1, FLevelInfo r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.W(r1, r2);
    }

    private final void Y() {
        int r0 = this.j;
        if (r0 == 1) goto L39;
        long r5 = 0;
        if (r0 != 2) goto L7;
        this.b.b.setSelected(true);
        this.b.g.setEnabled(true);
        YYTextView r1 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvButtonTop");
        k.Y(r1);
        YYTextView r2 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvButtonBottom");
        k.E(r2);
        d0 r3 = d0.a;
        String r4 = x0.k(R.string.button_speed_up_upgrade);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.button_speed_up_upgrade)");
        Object[] r8 = new Object[1];
        FurnitureInfo r9 = this.i;
        if (r9 == null) goto L32;
        FLevelInfo r10 = r9.getPreview();
        if (r10 == null) goto L32;
        Long r11 = Long.valueOf(r10.getCrystal());
    L33:
        r8[0] = r11;
        String r6 = String.format(r4, Arrays.copyOf(r8, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "format(format, *args)");
        int r12 = kotlin.text.h.h0(r6, "[image]", 0, false, 6, null);
        SpannableStringBuilder r13 = new SpannableStringBuilder(r6);
        Drawable r14 = x0.e(R.drawable.icon_me_crystal);
        r14.setBounds(0, 0, w0.d(16), w0.d(18));
        r13.setSpan(new com.yy.weight.span.h(r14, 2, 0.0f), r12, r12 + 7, 1);
        YYTextView r7 = this.b.g;
        String r15 = x0.k(R.string.button_speed_up_upgrade);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.button_speed_up_upgrade)");
        FurnitureInfo r16 = this.i;
        if (r16 == null) goto L38;
        FLevelInfo r17 = r16.getPreview();
        if (r17 == null) goto L38;
        r5 = r17.getCrystal();
    L38:
        r7.setText(N(r15, R.drawable.icon_me_crystal, r5));
        return;
    L32:
        r11 = null;
        goto L33
    L7:
        if (r0 != 3) goto L9;
        this.b.b.setSelected(true);
        this.b.g.setEnabled(true);
        YYTextView r18 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.tvButtonTop");
        k.Y(r18);
        YYTextView r19 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.tvButtonBottom");
        k.E(r19);
        YYTextView r20 = this.b.g;
        int r21 = R.string.button_can_use;
    L40:
        CharSequence r22 = x0.k(r21);
    L41:
        r20.setText(r22);
        return;
    L9:
        if (r0 != 4) goto L11;
        this.b.b.setSelected(true);
        this.b.g.setEnabled(true);
        YYTextView r23 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r23, "binding.tvButtonTop");
        k.Y(r23);
        YYTextView r24 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r24, "binding.tvButtonBottom");
        k.Y(r24);
        YYTextView r25 = this.b.g;
        String r26 = x0.k(R.string.button_upgrade_furniture);
        Intrinsics.checkNotNullExpressionValue(r26, "getString(R.string.button_upgrade_furniture)");
        FurnitureInfo r27 = this.i;
        if (r27 == null) goto L19;
        FLevelInfo r28 = r27.getPreview();
        if (r28 == null) goto L19;
        long r29 = r28.getTicket();
    L20:
        r25.setText(N(r26, R.drawable.icon_furniture_ticket_single, r29));
        r20 = this.b.f;
        String r30 = x0.k(R.string.button_space_exp_add);
        Intrinsics.checkNotNullExpressionValue(r30, "getString(R.string.button_space_exp_add)");
        FurnitureInfo r31 = this.i;
        if (r31 == null) goto L25;
        FLevelInfo r32 = r31.getPreview();
        if (r32 == null) goto L25;
        r5 = r32.getScore();
    L25:
        r22 = L(r30, r5);
    L19:
        r29 = 0;
        goto L20
    L11:
        if (r0 != 5) goto L44;
        this.b.b.setSelected(false);
        this.b.g.setEnabled(false);
        YYTextView r33 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r33, "binding.tvButtonTop");
        k.Y(r33);
        YYTextView r34 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r34, "binding.tvButtonBottom");
        k.E(r34);
        r20 = this.b.g;
        r21 = R.string.button_furniture_locked;
        goto L40
    L44:
        return;
    L39:
        this.b.b.setSelected(true);
        this.b.g.setEnabled(true);
        YYTextView r35 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r35, "binding.tvButtonTop");
        k.Y(r35);
        YYTextView r36 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r36, "binding.tvButtonBottom");
        k.E(r36);
        r20 = this.b.g;
        r21 = R.string.button_is_using;
        goto L40
    }

    private final void Z() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        new g(r1).show();
    }

    private final void b0() {
        LoadingView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.lvLoading");
        k.Y(r0);
        SlidingTabLayout r1 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.stlFurName");
        k.J(r1);
        View r2 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.viewDivider");
        k.J(r2);
        ViewPagerFixed r3 = this.b.k;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.vpFurLevels");
        k.J(r3);
        YYLinearLayout r4 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.llButton");
        k.J(r4);
    }

    private final void c0() {
        if (this.g.isEmpty() == false) goto L5;
        return;
    L5:
        FurnitureInfo r0 = this.i;
        if (r0 != null) goto L20;
        Iterator<T> r1 = this.g.iterator();
        int r2 = 0;
    L9:
        if (r1.hasNext() == false) goto L17;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L13;
        r.v();
    L13:
        FurnitureInfo r5 = (FurnitureInfo) r3;
        if (r5.getStatus() != FurnitureStatus.FURNITURE_STATUS_FINISH.getValue()) goto L15;
        r2 = r4;
        goto L9
    L15:
        this.i = r5;
        boolean r6 = false;
    L18:
        if (r6 == false) goto L21;
        this.i = this.g.get(0);
    L21:
        if (r2 < 0) goto L26;
        this.b.k.setCurrentItem(r2);
        return;
    L26:
        return;
    L17:
        r6 = true;
        r2 = 0;
        goto L18
    L20:
        r2 = r.m0(this.g, r0);
        goto L21
    }

    public static /* synthetic */ void p(UpgradeFurnitureDialog r0, View r1) {
        r(r0, r1);
    }

    private static final void r(UpgradeFurnitureDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.K();
    }

    public static final /* synthetic */ FurnitureInfo s(UpgradeFurnitureDialog r0) {
        return r0.i;
    }

    public static final /* synthetic */ YYRecyclerView v(UpgradeFurnitureDialog r0) {
        return r0.h;
    }

    public static final /* synthetic */ List z(UpgradeFurnitureDialog r0) {
        return r0.g;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.d.a();
        FurnitureInfo r0 = this.i;
        if (r0 == null) goto L6;
        r0.setPreview(null);
    L6:
        FurnitureInfo r1 = this.i;
        if (r1 == null) goto L10;
        v.r().e(com.duowan.hiyo.furniture.base.a.a.b(), new com.duowan.hiyo.furniture.base.model.bean.a(0, r.r(new FurnitureInfo[]{r1}), this.c.b3(), 1, null));
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        Window r0 = getWindow();
        Intrinsics.e(r0);
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.gravity = 80;
        r1.width = -1;
        r1.height = -2;
        Window r2 = getWindow();
        if (r2 == null) goto L7;
        View r3 = r2.getDecorView();
        if (r3 == null) goto L7;
        r3.setPadding(0, 0, 0, 0);
    L7:
        Window r4 = getWindow();
        if (r4 == null) goto L10;
        r4.setDimAmount(0.0f);
    L10:
        Window r5 = getWindow();
        if (r5 == null) goto L14;
        r5.setAttributes(r1);
    L14:
        com.duowan.hiyo.furniture.base.common.a.a.q();
        X(this, this.i, null, 2, null);
    }

    @KvoMethodAnnotation(name = "kvo_furniture_info_list", sourceClass = FurnitureModuleData.class)
    public final void updateListChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        if (r4.i() == true) goto L10;
        if (this.f == true) goto L14;
        this.f = true;
        P();
        if ((!this.c.M().getFurnitureList().isEmpty()) == false) goto L15;
        V();
        com.duowan.hiyo.furniture.base.c r5 = this.c;
        this.i = r5.ex(this.a, r5.b3());
        c0();
        X(this, this.i, null, 2, null);
        return;
    L15:
        return;
    L14:
        return;
    L10:
        if (this.g.isEmpty() == false) goto L12;
        this.f = false;
        b0();
        return;
    L12:
        this.f = true;
    }
}
