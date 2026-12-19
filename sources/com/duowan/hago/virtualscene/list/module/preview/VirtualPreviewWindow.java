package com.duowan.hago.virtualscene.list.module.preview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.duowan.hago.virtualscene.list.module.ScenePurchaseUtils;
import com.duowan.hago.virtualscenelist.base.bean.ThemeInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.data.VirtualSceneListData;
import com.hiyo.hgimage.HgImageLoader;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.weight.extensions.k;
import com.yy.weight.utils.f;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.Resource;
import net.ihago.money.api.theme3d.ThemeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class VirtualPreviewWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @Nullable
    private final a a;

    @NotNull
    private ThemeInfo b;
    private final int c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @NotNull
    private final com.duowan.hago.virtualscene.list.databinding.d f;

    @Nullable
    private b g;

    public interface a extends g0 {
        void Kp(@NotNull String r1, @NotNull Function0<Unit> r2);

        void onBack();
    }

    @SourceDebugExtension
    public final class b extends PagerAdapter {

        @NotNull
        private List<Resource> h;
        final /* synthetic */ VirtualPreviewWindow i;

        public b(VirtualPreviewWindow r1) {
            this.i = r1;
            this.h = r.m();
        }

        public final void b(@NotNull List<Resource> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.h = r2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r1, "container");
            Intrinsics.checkNotNullParameter(r3, "object");
            r1.removeView((View) r3);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.h.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "container");
            RecycleImageView r0 = new RecycleImageView(r4.getContext());
            r0.setScaleType(ImageView.ScaleType.CENTER_CROP);
            r4.addView(r0, new ViewGroup.LayoutParams(-1, -1));
            String r6 = this.h.get(r5).res_url;
            Intrinsics.checkNotNullExpressionValue(r6, "postImg");
            int r7 = o.i();
            int r1 = o.h();
            ImageData.Builder<Drawable> r8 = HgImageLoader.t(r0).l(r6).y(r7, r1);
            r8.t(true);
            r8.m();
            return r0;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "object");
            if (r2 != r3) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static final class c implements ViewPager.OnPageChangeListener {
        final /* synthetic */ VirtualPreviewWindow a;

        c(VirtualPreviewWindow r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
            VirtualPreviewWindow.Bc(this.a).h.S(r1, r2);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r1) {
        }
    }

    public VirtualPreviewWindow(@NotNull Context r3, @Nullable a r4, @NotNull ThemeInfo r5, int r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r5, "theme");
        super(r3, r4, "VirtualPreviewWindow");
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.d = new com.yy.base.event.kvo.helper.a(this);
        LayoutInflater r7 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.duowan.hago.virtualscene.list.databinding.d r8 = com.duowan.hago.virtualscene.list.databinding.d.c(r7);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inding::inflate\n        )");
        this.f = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r9 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.duowan.hago.virtualscene.list.databinding.d.c(r9);
        goto L7
    }

    public static final /* synthetic */ void Ac(VirtualPreviewWindow r0) {
        r0.getBalance();
    }

    public static final /* synthetic */ com.duowan.hago.virtualscene.list.databinding.d Bc(VirtualPreviewWindow r0) {
        return r0.f;
    }

    private static final void Cc(final VirtualPreviewWindow r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.b.getCrystal_value() <= 0) goto L12;
        if (r5.b.getValid() == true) goto L12;
        i.O(com.duowan.hago.virtualscene.list.module.c.a.a("scene_preview_buy_click", r5.b.getTheme_id(), Integer.valueOf(r5.c)));
        if (g.N(r5.getContext()) == true) goto L10;
        ToastUtils.q(r5.getContext(), x0.k(R.string.network_error), 0);
        return;
    L10:
        Context r0 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        ScenePurchaseUtils.a.d(new com.duowan.hago.virtualscenelist.base.bean.b.a(r0, r5.b).d(r5.getDialogLinkManager()).e(r5.c).b(new VirtualPreviewWindow$initView$2$options$1(r5)).a());
        return;
    L12:
        if (r5.b.getTheme_type() == ThemeType.THEME_MANAGE.getValue()) goto L14;
    L18:
        i.O(com.duowan.hago.virtualscene.list.module.c.a.a("scene_preview_use_click", r5.b.getTheme_id(), Integer.valueOf(r5.c)));
        a r7 = r5.a;
        if (r7 == null) goto L24;
        r7.Kp(r5.b.getTheme_id(), new VirtualPreviewWindow$initView$2$1(r5));
        return;
    L24:
        return;
    L14:
        if (r5.b.getThresholdLevel() <= 0) goto L18;
        if (r5.b.getAcquireTime() != 0) goto L18;
        ToastUtils.n(r5.getContext(), x0.l(R.string.tips_when_scene_lock, new Object[]{Integer.valueOf(r5.b.getThresholdLevel())}));
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "scene_preview_unlock_click").p("game_id ", r5.b.getTheme_id()).p("source", String.valueOf(r5.c)));
    }

    private static final void Ec(VirtualPreviewWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.onBack();
        return;
    }

    private static final void Fc(VirtualPreviewWindow r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.duowan.hago.virtualscene.list.module.c.a r6 = com.duowan.hago.virtualscene.list.module.c.a;
        String r0 = r4.b.getTheme_id();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        i.O(r6.a("scene_preview_charge_click", r0, Integer.valueOf(r4.c)));
        r4.Ic(r4.b.getTheme_id(), "");
    }

    private final void Ic(String r5, String r6) {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putString("gid", r5);
        r1.putString("gameId", r5);
        if (TextUtils.isEmpty(r6) == true) goto L12;
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L9;
        l r8 = (l) r7.U(l.class);
        if (r8 == null) goto L9;
        j r9 = r8.tm(r6);
    L10:
        if (r9 == null) goto L12;
        r1.putInt("plugin_type", r9.R2().yf().mode);
        r1.putBoolean("is_on_seat", r9.T2().W8());
    L9:
        r9 = null;
    L12:
        r1.putString("roomId", r6);
        r1.putInt("fromType", 1012);
        r1.putInt("recharge_dialog_act_type", 2);
        r1.putBoolean("crystal_tab", true);
        r1.putBoolean("hasActivity", false);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.a;
        v.r().v(r0);
    }

    private final void Jc(ThemeInfo r12) {
        if (r12.getTheme_type() != ThemeType.THEME_ACTIVITY.getValue()) goto L7;
        if (r12.getValid() == false) goto L7;
    L12:
        boolean r0 = true;
    L15:
        if (r0 == false) goto L18;
        YYTextView r13 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.tvBtn");
        k.Y(r13);
        YYTextView r14 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.tvBtn");
        k.S(r14);
        this.f.j.setText(x0.k(R.string.preview_buy_btn));
        return;
    L18:
        if (r12.getCrystal_value() <= 0) goto L21;
        YYTextView r2 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvBtn");
        k.Y(r2);
        i.O(com.duowan.hago.virtualscene.list.module.c.a.a("scene_preview_buy_show", r12.getTheme_id(), Integer.valueOf(this.c)));
        SpannableStringBuilder r1 = new SpannableStringBuilder(x0.l(R.string.dialog_purchase_scene_btn_content, new Object[]{Long.valueOf(r12.getCrystal_value())}));
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        Resources r4 = getContext().getResources();
        Intrinsics.checkNotNullExpressionValue(r4, "context.resources");
        f r15 = new f(r3, r4);
        r15.u(com.yy.appbase.f.q);
        r15.l("{picture}", r1, R.drawable.icon_diamond_3d);
        this.f.j.setText(r1);
        this.f.j.setBackgroundResource(R.drawable.bg_new_dialog_ok);
        return;
    L21:
        if (r12.getTheme_type() == ThemeType.THEME_MANAGE.getValue()) goto L23;
    L25:
        YYTextView r16 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.tvBtn");
        k.E(r16);
        return;
    L23:
        if (r12.getThresholdLevel() <= 0) goto L25;
        YYTextView r5 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvBtn");
        k.Y(r5);
        SpannableStringBuilder r6 = new SpannableStringBuilder(x0.k(R.string.unlock_scene_btn_content));
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        Resources r8 = getContext().getResources();
        Intrinsics.checkNotNullExpressionValue(r8, "context.resources");
        f r9 = new f(r7, r8);
        r9.u(com.yy.appbase.f.q);
        r9.l("{picture}", r6, R.drawable.icon_scene_unlock);
        this.f.j.setText(r6);
        this.f.j.setBackgroundResource(R.drawable.drawable_scene_lock);
        YYTextView r10 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.tvBtn");
        k.Y(r10);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "scene_review_unlock_show").p("game_id ", r12.getTheme_id()).p("source", String.valueOf(this.c)));
        return;
    L7:
        if (r12.getTheme_type() == ThemeType.THEME_MANAGE.getValue()) goto L9;
    L13:
        r0 = false;
        goto L15
    L9:
        if (r12.getThresholdLevel() == 0) goto L12;
        if (r12.getAcquireTime() <= 0) goto L13;
        goto L12
    }

    private final void getBalance() {
        ((m) ServiceManagerProxy.getService(m.class)).Sf().forceReq();
    }

    private final void initView() {
        this.d.d(((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).a());
        this.d.d(((m) ServiceManagerProxy.getService(m.class)).Sf());
        YYTextView r0 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvBtn");
        k.H(r0);
        YYTextView r1 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.balance");
        k.H(r1);
        b r2 = new b(this);
        this.g = r2;
        r2.b(this.b.getPre_ress());
        this.f.l.setAdapter(this.g);
        this.f.h.setSpotHorizontalPadding(10);
        this.f.h.T(this.b.getPre_ress().size(), 0);
        Jc(this.b);
        this.f.h.setSmoothSpotSelectRes(R.drawable.drawable_preview_select);
        this.f.h.setSmoothSpotNormalRes(R.drawable.drawable_preview_unselect);
        this.f.l.addOnPageChangeListener(new c(this));
        this.f.j.setOnClickListener(new com.duowan.hago.virtualscene.list.module.preview.b(this));
        this.f.b.setOnClickListener(new com.duowan.hago.virtualscene.list.module.preview.c(this));
        this.f.d.setOnClickListener(new d(this));
    }

    public static /* synthetic */ void uc(VirtualPreviewWindow r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void wc(VirtualPreviewWindow r0, View r1) {
        Fc(r0, r1);
    }

    public static /* synthetic */ void xc(VirtualPreviewWindow r0, View r1) {
        Ec(r0, r1);
    }

    @Nullable
    public final a getCallBacks() {
        return this.a;
    }

    public final int getFromSource() {
        return this.c;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        YYImageView r0 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.back");
        return r0;
    }

    @NotNull
    public final ThemeInfo getTheme() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.O(com.duowan.hago.virtualscene.list.module.c.a.a("scene_preview_page_show", this.b.getTheme_id(), Integer.valueOf(this.c)));
        getBaseLayer().addView(this.f.b());
        Unit r0 = Unit.a;
        initView();
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.d.a();
    }

    @KvoMethodAnnotation(name = "kvo_itemList", sourceClass = VirtualSceneListData.class, thread = 1)
    public final void onDressListChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        List r5 = (List) r4.o();
        if (r5 == null) goto L14;
        Iterator r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L10;
        Object r0 = r6.next();
        if (Intrinsics.c(((VirtualSceneListItemInfo) r0).getThemeInfo().getTheme_id(), this.b.getTheme_id()) == false) goto L6;
    L11:
        VirtualSceneListItemInfo r1 = (VirtualSceneListItemInfo) r0;
        if (r1 == null) goto L14;
        this.b = r1.getThemeInfo();
        goto L14
    L10:
        r0 = null;
    L14:
        Jc(this.b);
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        PagerAdapter r0 = this.f.l.getAdapter();
        if (r0 == null) goto L5;
        r0.notifyDataSetChanged();
    L5:
        getBalance();
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void setTheme(@NotNull ThemeInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    @KvoMethodAnnotation(name = "kvo_crystal_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateBalance(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        e r7 = r6.t();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo");
        long r0 = ((BalanceKvoInfo) r7).getCrystalAmount();
        YYTextView r8 = this.f.c;
        if (r0 >= 0) goto L5;
        String r1 = "--";
    L6:
        r8.setText(r1);
        return;
    L5:
        r1 = String.valueOf(r0);
        goto L6
    }
}
