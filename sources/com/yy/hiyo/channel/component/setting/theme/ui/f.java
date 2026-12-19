package com.yy.hiyo.channel.component.setting.theme.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.component.theme.IThemeAvatarView;
import com.yy.hiyo.channel.component.theme.ThemeAvatarViewKt;
import com.yy.hiyo.channel.databinding.w4;
import com.yy.hiyo.channel.theme.bean.BackgroundGoodsInfo;
import com.yy.hiyo.channel.theme.bean.ThemeModuleData;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.Background;
import net.ihago.channel.srv.mgr.BackgroundExpand;
import net.ihago.channel.srv.mgr.BackgroundExpandType;
import net.ihago.money.api.privilegemall.ECurrencyType;
import net.ihago.money.api.privilegemall.Price;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f extends BaseItemBinder.ViewHolder<BackgroundGoodsInfo> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.theme.callback.a b;

    @NotNull
    private final w4 c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public f(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.channel.component.setting.theme.callback.a r3, @NotNull w4 r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "binding");
        super(r4.b());
        this.b = r3;
        this.c = r4;
        this.d = new com.yy.base.event.kvo.helper.a(this);
        r4.k.setOnClickListener(new c(this));
        r4.f.setOnClickListener(new d(this));
        r4.c.setOnClickListener(new e(this));
    }

    public /* synthetic */ f(ViewGroup r1, com.yy.hiyo.channel.component.setting.theme.callback.a r2, w4 r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = w4.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…ext), parent, false\n    )");
    L5:
        this(r1, r2, r3);
    }

    private final void A(Background r6) {
        IThemeAvatarView r0 = null;
        if (r6 == null) goto L5;
        BackgroundExpand r1 = r6.expand;
    L6:
        YYPlaceHolderView r2 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.avatarHolder");
        if (ThemeAvatarViewKt.h(r6) == true) goto L9;
        com.yy.weight.extensions.k.E(r2);
        return;
    L9:
        com.yy.weight.extensions.k.Y(r2);
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
        if (r3 == null) goto L26;
        ConstraintLayout.LayoutParams r4 = (ConstraintLayout.LayoutParams) r3;
        Intrinsics.e(r1);
        Integer r5 = r1.type;
        int r7 = BackgroundExpandType.BET_OVERLAY_ATTR_INFO.getValue();
        if (r5 != null) goto L15;
    L17:
        int r8 = w0.d(10);
    L18:
        ((ViewGroup.MarginLayoutParams) r4).bottomMargin = r8;
        r2.setLayoutParams(r4);
        View r9 = r2.getContentView();
        if ((r9 instanceof IThemeAvatarView) == false) goto L21;
        r0 = (IThemeAvatarView) r9;
    L21:
        if (r0 != null) goto L23;
        Context r10 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.context");
        Intrinsics.e(r6);
        r0 = ThemeAvatarViewKt.c(r10, r6);
    L23:
        r2.c(r0);
        com.yy.hiyo.channel.component.theme.f.b r11 = com.yy.hiyo.channel.component.theme.f.b.a;
        Intrinsics.e(r6);
        r0.a(r11, r6, 10.0f);
        return;
    L15:
        if (r5.intValue() != r7) goto L17;
        r8 = 0;
        goto L18
    L26:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L5:
        r1 = null;
        goto L6
    }

    private final void B(BackgroundGoodsInfo r8) {
        if (CommonExtensionsKt.k(r8.getGoodsId()) == false) goto L5;
        this.c.j.setText(x0.k(R.string.tips_btn_free));
        YYTextView r0 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvPrice");
        com.yy.weight.extensions.k.Y(r0);
    L5:
        List<Price> r1 = r8.getPrice();
        if (r1 == null) goto L8;
        Price r2 = (Price) r.j0(r1);
    L9:
        if (r2 == null) goto L34;
        this.c.j.setText(x0.k(R.string.tips_btn_free));
        YYTextView r3 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tvPrice");
        com.yy.weight.extensions.k.Y(r3);
        Integer r4 = r2.real_price;
        Intrinsics.checkNotNullExpressionValue(r4, "price.real_price");
        if (r4.intValue() <= 0) goto L35;
        String r5 = "";
        List<Reward> r9 = r8.getRewards();
        if (r9 == null) goto L19;
        Reward r10 = (Reward) r.j0(r9);
        if (r10 == null) goto L19;
        Long r11 = r10.amount;
        Intrinsics.checkNotNullExpressionValue(r11, "expireTime");
        if (r11.longValue() <= 0) goto L19;
        r5 = '/' + CommonExtensionsKt.g(r11);
    L19:
        this.c.j.setText(r2.real_price + r5);
        Integer r12 = r2.type;
        ECurrencyType r6 = ECurrencyType.ECurrencyTypeDiamond;
        int r7 = r6.getValue();
        if (r12 != null) goto L23;
    L26:
        Integer r13 = r2.type;
        int r14 = r6.getValue();
        if (r13 != null) goto L30;
    L32:
        RecycleImageView r15 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.diamondImg");
        com.yy.weight.extensions.k.Y(r15);
        return;
    L30:
        if (r13.intValue() != r14) goto L32;
        RecycleImageView r16 = this.c.d;
        int r17 = R.drawable.icon_crystal;
    L25:
        r16.setImageResource(r17);
        goto L32
    L23:
        if (r12.intValue() != r7) goto L26;
        r16 = this.c.d;
        r17 = R.drawable.icon_diamond;
        goto L25
    L35:
        return;
    L34:
        return;
    L8:
        r2 = null;
        goto L9
    }

    private final void C(BackgroundGoodsInfo r9) {
        this.d.d(((com.yy.hiyo.channel.theme.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.theme.a.class)).getData());
        this.d.d(r9);
        com.yy.base.imageloader.g.s0(this.c.c, r9.getProto()).y((int) (((double) a1.f().m()) * 0.5d), (int) ((((double) a1.f().m()) * 0.5d) * ((double) 1.683f))).p(R.drawable.ic_default_live_cover).m();
        long r1 = r9.getAvailableExpire();
        YYTextView r2 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvExpire");
        if (r1 <= 0) goto L5;
        com.yy.weight.extensions.k.Y(r2);
        this.c.h.setText(y(r9.getId(), r9.getAvailableExpire()));
    L6:
        RecycleImageView r3 = this.c.g;
        ThemeItemBean r4 = r9.getDetailsInfo();
        if (r4 != null) goto L9;
    L11:
        boolean r5 = false;
    L12:
        if (r5 == false) goto L14;
    L17:
        int r6 = 0;
    L18:
        r3.setVisibility(r6);
        RecycleImageView r7 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.diamondImg");
        com.yy.weight.extensions.k.E(r7);
        YYTextView r8 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvPrice");
        com.yy.weight.extensions.k.E(r8);
        if (r9.isAvailable() == true) goto L21;
        this.c.k.setSelected(true);
        YYTextView r0 = this.c.k;
        int r10 = R.string.tips_btn_purchase;
    L25:
        r0.setText(x0.k(r10));
    L26:
        B(r9);
        this.c.i.setText(r9.getName());
        return;
    L21:
        if (((com.yy.hiyo.channel.theme.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.theme.a.class)).getData().getCurThemeId() != r9.getId()) goto L23;
        this.c.k.setText(x0.k(R.string.tips_btn_using));
        this.c.k.setSelected(false);
        goto L26
    L23:
        this.c.k.setSelected(true);
        r0 = this.c.k;
        r10 = R.string.tips_btn_use;
        goto L25
    L14:
        if (r9.isDynamic() == true) goto L17;
        r6 = 8;
        goto L18
    L9:
        if (r4.isDynamic() != true) goto L11;
        r5 = true;
        goto L12
    L5:
        com.yy.weight.extensions.k.E(r2);
        goto L6
    }

    @KvoMethodAnnotation(name = "kvp_theme_background_available", sourceClass = BackgroundGoodsInfo.class)
    private final void onAvailableChanged(com.yy.base.event.kvo.b r2) {
        BackgroundGoodsInfo r3 = getData();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        C(r3);
    }

    @KvoMethodAnnotation(name = "kvp_current_theme_id", sourceClass = ThemeModuleData.class)
    private final void onCurThemeIdChanged(com.yy.base.event.kvo.b r2) {
        BackgroundGoodsInfo r3 = getData();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        C(r3);
    }

    public static /* synthetic */ void s(f r0, View r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void t(f r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void u(f r0, View r1) {
        w(r0, r1);
    }

    private static final void v(f r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.c.k.isSelected() == false) goto L6;
        com.yy.hiyo.channel.component.setting.theme.callback.a r3 = r1.b;
        BackgroundGoodsInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.bD(r4, "1");
        return;
    }

    private static final void w(f r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.component.setting.theme.callback.a r3 = r1.b;
        BackgroundGoodsInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.Qn(r4);
    }

    private static final void x(f r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.component.setting.theme.callback.a r3 = r1.b;
        BackgroundGoodsInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.Qn(r4);
    }

    private final String y(int r8, long r9) {
        long r0 = s1.k() / ((long) 1000);
        if (r9 <= 0) goto L6;
        com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "themeId:%s, expireTime:%s, realTime:%s", new Object[]{Integer.valueOf(r8), Long.valueOf(r9), Long.valueOf(r0)});
    L6:
        if (r9 >= r0) goto L9;
        String r10 = x0.k(R.string.short_tips_theme_today_expire);
        String r11 = "{\n            ResourceUt…e_today_expire)\n        }";
    L8:
        Intrinsics.checkNotNullExpressionValue(r10, r11);
        return r10;
    L9:
        int r12 = (int) ((r9 - r0) / ((long) 86400));
        if (r12 > 0) goto L12;
        r10 = x0.k(R.string.short_tips_theme_today_expire);
    L13:
        r11 = "{\n            val divide…)\n            }\n        }";
        goto L8
    L12:
        r10 = x0.l(R.string.short_tips_theme_expire, new Object[]{Integer.valueOf(r12)});
        goto L13
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(BackgroundGoodsInfo r1) {
        z(r1);
    }

    public void z(@NotNull BackgroundGoodsInfo r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        C(r2);
        ThemeItemBean r3 = r2.getDetailsInfo();
        if (r3 == null) goto L5;
        Background r4 = r3.background;
    L6:
        A(r4);
        return;
    L5:
        r4 = null;
        goto L6
    }
}
