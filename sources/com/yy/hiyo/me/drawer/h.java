package com.yy.hiyo.me.drawer;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.home.base.widget.DrawerDividerOptionView;
import com.yy.hiyo.home.base.widget.DrawerOptionView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    @NotNull
    public static final a f = null;

    @NotNull
    private final o a;

    @NotNull
    private final View.OnClickListener b;

    @NotNull
    private final Context c;

    @NotNull
    private final ArrayList<Integer> d;

    @NotNull
    private final Map<Integer, e> e;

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

    public h(@NotNull View.OnClickListener r2, @NotNull o r3, @NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r2, "clickListener");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "context");
        this.a = r3;
        this.b = r2;
        this.c = r4;
        this.d = kotlin.collections.r.g(new Integer[]{Integer.valueOf(R.id.drawer_my_divider1), Integer.valueOf(R.id.drawer_share_gift), Integer.valueOf(R.id.drawer_integral_task), Integer.valueOf(R.id.drawer_wallet), Integer.valueOf(R.id.drawer_vip), Integer.valueOf(R.id.drawer_ad_remove), Integer.valueOf(R.id.drawer_noble), Integer.valueOf(R.id.drawer_privilege_mall), Integer.valueOf(R.id.drawer_privilege), Integer.valueOf(R.id.drawer_family), Integer.valueOf(R.id.drawer_fans_group), Integer.valueOf(R.id.drawer_fans_club), Integer.valueOf(R.id.drawer_user_lv), Integer.valueOf(R.id.drawer_my_friend), Integer.valueOf(R.id.drawer_my_divider2), Integer.valueOf(R.id.drawer_web_diamond), Integer.valueOf(R.id.drawer_invite_friend), Integer.valueOf(R.id.drawer_setting), Integer.valueOf(R.id.drawer_feedback), Integer.valueOf(R.id.drawer_customer_service), Integer.valueOf(R.id.drawer_data_center), Integer.valueOf(R.id.drawer_rules), Integer.valueOf(R.id.drawer_report_bug), Integer.valueOf(R.id.drawer_env_setting), Integer.valueOf(R.id.drawer_remote_debug), Integer.valueOf(R.id.drawer_quick_game), Integer.valueOf(R.id.drawer_my_divider3)});
        this.e = new LinkedHashMap();
    }

    public static /* synthetic */ void a(m r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void b(m r0, View r1) {
        g(r0, r1);
    }

    private final DrawerOptionView e() {
        return new DrawerDividerOptionView(this.c);
    }

    private final DrawerOptionView f(int r11, final m r12) {
        int r3 = 0;
        boolean r4 = true;
        if (r11 != R.id.drawer_wallet) goto L8;
        String r13 = x0.k(R.string.short_tips_recharge);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.short_tips_recharge)");
        DrawerOptionView r14 = j(R.drawable.icon_drawer_wallet, r13, R.drawable.icon_drawer_more);
        LinearLayout.LayoutParams r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 == null) goto L189;
    L94:
        r14.setLayoutParams(r15);
    L189:
        if (r3 != 0) goto L192;
        if (r14 == null) goto L192;
        r14.setOnClickListener(this.b);
    L192:
        return r14;
    L8:
        if (r11 != R.id.drawer_fans_group) goto L11;
    L9:
        boolean r7 = true;
    L14:
        if (r7 == false) goto L17;
    L15:
        boolean r8 = true;
    L20:
        if (r8 == false) goto L23;
    L21:
        boolean r9 = true;
    L26:
        if (r9 == false) goto L29;
    L27:
        boolean r10 = true;
    L32:
        if (r10 == false) goto L51;
        if ((r12 instanceof m.a) == false) goto L188;
        DrawerOptionView r16 = new DrawerOptionView(this.c, true);
        m.a r17 = (m.a) r12;
        j r18 = r17.c();
        r16.setLeftIcon(r17.a());
        r16.setDesc(r17.d());
        r16.J3(r17.d(), 1);
        r16.setRightActPic(r18.k());
        r16.q = r18.c();
        String r19 = x0.k(R.string.short_tips_recharge);
        Intrinsics.checkNotNullExpressionValue(r19, "getString(R.string.short_tips_recharge)");
        r14 = j(R.drawable.icon_drawer_wallet, r19, R.drawable.icon_drawer_more);
        LinearLayout.LayoutParams r0 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 == null) goto L39;
        r14.setLayoutParams(r0);
    L39:
        if (r14 == null) goto L42;
        r14.setOnClickListener(new f(r12));
    L42:
        if (CommonExtensionsKt.k(r18.l()) == false) goto L46;
        if (r14 == null) goto L46;
        r14.setRightClickListener(new g(r12));
    L46:
        if (r18.j() == false) goto L49;
        if (r14 == null) goto L49;
    L48:
        r14.setRedPointVisible(r3);
    L49:
        r3 = 1;
    L188:
        r14 = null;
        goto L189
    L51:
        if (r11 != R.id.drawer_fans_club) goto L56;
        String r110 = x0.k(R.string.title_drawer_fans_club);
        Intrinsics.checkNotNullExpressionValue(r110, "getString(R.string.title_drawer_fans_club)");
        r14 = j(R.drawable.icon_me_tab_fans_club_entry, r110, R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L56:
        if (r11 != R.id.drawer_ad_remove) goto L61;
        String r111 = x0.k(R.string.tips_ad_entrance);
        Intrinsics.checkNotNullExpressionValue(r111, "getString(R.string.tips_ad_entrance)");
        r14 = j(R.drawable.icon_ad_remove, r111, R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L61:
        if (r11 != R.id.drawer_family) goto L77;
        String r112 = com.yy.appbase.account.b.w();
        if (TextUtils.isEmpty(r112) == false) goto L65;
        c0 r113 = ServiceManagerProxy.d();
        Intrinsics.e(r113);
        UserInfoKS r114 = ((g0) r113.U(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r114, "getServiceManager()!!.ge…nfo(AccountUtil.getUid())");
        r112 = r114.region;
    L65:
        long r1 = com.yy.appbase.account.b.n();
        com.yy.base.logger.m.l("DrawerListSequenceManager", "region: " + r112 + ", uid: " + r1, new Object[0]);
        if (TextUtils.isEmpty(r112) == true) goto L188;
        if (r1 <= 0) goto L188;
        Intrinsics.checkNotNullExpressionValue(r112, "region");
        String r115 = r112.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(r115, "this as java.lang.String).toUpperCase()");
        if ("US".equals(r115) == true) goto L188;
        if ("RU".equals(r115) == true) goto L188;
        String r116 = x0.k(R.string.home_drawer_page_family);
        Intrinsics.checkNotNullExpressionValue(r116, "getString(R.string.home_drawer_page_family)");
        r14 = j(R.drawable.icon_drawer_family, r116, R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L77:
        if (r11 != R.id.drawer_user_lv) goto L82;
        String r117 = x0.k(R.string.user_level_entrance);
        Intrinsics.checkNotNullExpressionValue(r117, "getString(R.string.user_level_entrance)");
        r14 = j(R.drawable.icon_drawer_user_level, r117, R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L82:
        if (r11 != R.id.drawer_web_diamond) goto L86;
        String r118 = x0.k(R.string.tips_drawer_get_diamond);
        Intrinsics.checkNotNullExpressionValue(r118, "getString(R.string.tips_drawer_get_diamond)");
        r14 = j(R.drawable.icon_drawer_diamond, r118, R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L86:
        int r2 = 8;
        if (r11 != R.id.drawer_privilege_mall) goto L96;
        if ((r12 instanceof m.b) == false) goto L188;
        r14 = new DrawerOptionView(this.c, true);
        m.b r119 = (m.b) r12;
        if (r119.b() == false) goto L93;
        r2 = 0;
    L93:
        r14.setRedPointVisible(r2);
        r14.setRightIcon(R.drawable.icon_drawer_more);
        r14.setLeftIcon(r119.a());
        r14.setDesc(r119.d());
        r14.setTag(r119.getTag());
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        goto L94
    L96:
        if (r11 != R.id.drawer_privilege) goto L101;
        String r120 = x0.k(R.string.drawer_privilege);
        Intrinsics.checkNotNullExpressionValue(r120, "getString(R.string.drawer_privilege)");
        r14 = j(R.drawable.icon_drawer_bag, r120, R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L101:
        if (r11 != R.id.drawer_my_friend) goto L106;
        String r121 = x0.k(R.string.btn_my_friends);
        Intrinsics.checkNotNullExpressionValue(r121, "getString(R.string.btn_my_friends)");
        r14 = j(R.drawable.icon_contacts_nor_btn, r121, R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L106:
        if (r11 != R.id.drawer_invite_friend) goto L114;
        String r122 = x0.k(R.string.drawer_invite_friend);
        Intrinsics.checkNotNullExpressionValue(r122, "getString(R.string.drawer_invite_friend)");
        r14 = j(R.drawable.icon_drawer_invite_friend, r122, R.drawable.icon_drawer_more);
        if (r14 == null) goto L110;
        r14.r3();
    L110:
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L114:
        if (r11 != R.id.drawer_coinsmall) goto L119;
        String r123 = x0.k(R.string.title_coinsshop);
        Intrinsics.checkNotNullExpressionValue(r123, "getString(R.string.title_coinsshop)");
        r14 = j(R.drawable.icon_drawer_coinsmall, r123, R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L119:
        if (r11 != R.id.drawer_setting) goto L124;
        String r124 = x0.k(R.string.drawer_setting);
        Intrinsics.checkNotNullExpressionValue(r124, "getString(R.string.drawer_setting)");
        r14 = j(R.drawable.icon_drawer_setting_new, r124, R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L124:
        if (r11 != R.id.drawer_feedback) goto L129;
        String r125 = x0.k(R.string.drawer_feedback);
        Intrinsics.checkNotNullExpressionValue(r125, "getString(R.string.drawer_feedback)");
        r14 = j(R.drawable.icon_drawer_feedback, r125, R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L129:
        if (r11 != R.id.drawer_customer_service) goto L134;
        String r126 = x0.k(R.string.title_customer_service);
        Intrinsics.checkNotNullExpressionValue(r126, "getString(R.string.title_customer_service)");
        r14 = j(R.drawable.icon_drawer_help, r126, R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L134:
        if (r11 != R.id.drawer_data_center) goto L145;
        String r127 = x0.k(R.string.title_home_drawer_data_center);
        Intrinsics.checkNotNullExpressionValue(r127, "getString(R.string.title_home_drawer_data_center)");
        r14 = j(R.drawable.icon_data_center_new, r127, R.drawable.icon_drawer_more);
        LinearLayout.LayoutParams r128 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 == null) goto L139;
        r14.setLayoutParams(r128);
    L139:
        boolean r129 = com.yy.appbase.account.a.a().getBoolean("key_data_center_red_point_show", false);
        if (r14 == null) goto L49;
        if (r129 == true) goto L48;
        r3 = 8;
        goto L48
    L145:
        if (r11 != R.id.drawer_rules) goto L150;
        String r130 = x0.k(R.string.short_tips_rules_and_policies);
        Intrinsics.checkNotNullExpressionValue(r130, "title");
        r14 = j(R.drawable.icon_drawer_rules_policies, r130, R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L150:
        if (r11 != R.id.drawer_report_bug) goto L155;
        r14 = j(R.drawable.icon_drawer_feedback, "内测报bug", R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L155:
        if (r11 != R.id.drawer_env_setting) goto L160;
        r14 = j(R.drawable.icon_drawer_invite_friend, "环境设置" + com.yy.appbase.account.b.n(), R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L160:
        if (r11 != R.id.drawer_remote_debug) goto L165;
        r14 = j(R.drawable.icon_drawer_invite_friend, "RemoteDebug", R.drawable.icon_drawer_more);
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L165:
        if (r11 != R.id.drawer_quick_game) goto L174;
        r14 = j(R.drawable.icon_drawer_invite_friend, "Quick Game", R.drawable.icon_drawer_more);
        if (r14 == null) goto L170;
        r14.setContentDescription("button_quick_game");
    L170:
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        if (r14 != null) goto L94;
    L174:
        if (r11 != R.id.drawer_my_divider1) goto L177;
    L175:
        boolean r131 = true;
    L180:
        if (r131 == false) goto L183;
    L186:
        if (r4 == false) goto L188;
        r14 = e();
        r15 = i(x0.d(R.dimen.drawer_option_margin_top));
        r15.height = w0.d(10.0f);
        goto L94
    L183:
        if (r11 == R.id.drawer_my_divider3) goto L186;
        r4 = false;
        goto L186
    L177:
        if (r11 == R.id.drawer_my_divider2) goto L175;
        r131 = false;
        goto L180
    L29:
        if (r11 == R.id.drawer_integral_task) goto L27;
        r10 = false;
        goto L32
    L23:
        if (r11 == R.id.drawer_share_gift) goto L21;
        r9 = false;
        goto L26
    L17:
        if (r11 == R.id.drawer_noble) goto L15;
        r8 = false;
        goto L20
    L11:
        if (r11 == R.id.drawer_vip) goto L9;
        r7 = false;
        goto L14
    }

    private static final void g(m r0, View r1) {
        ((m.a) r0).onClick();
    }

    private static final void h(m r0, View r1) {
        ((m.a) r0).Y2();
    }

    private final LinearLayout.LayoutParams i(int r4) {
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(-1, -2);
        r0.topMargin = r4;
        return r0;
    }

    private final DrawerOptionView j(@DrawableRes int r4, String r5, @DrawableRes int r6) {
        DrawerOptionView r0 = new DrawerOptionView(this.c, true);
        r0.setLeftIcon(r4);
        r0.setDesc(r5);
        r0.setRightIcon(r6);
        return r0;
    }

    private final DrawerOptionView l(int r6) {
        int r7 = this.d.indexOf(Integer.valueOf(r6));
        int r0 = r7;
    L4:
        if ((-1) >= r0) goto L14;
        if (r0 == r7) goto L13;
        Integer r2 = this.d.get(r0);
        Intrinsics.checkNotNullExpressionValue(r2, "drawerSequenceList[i]");
        int r3 = r2.intValue();
        if (this.e.containsKey(Integer.valueOf(r3)) == false) goto L13;
        e r8 = this.e.get(Integer.valueOf(r3));
        if (r8 != null) goto L12;
        return null;
    L12:
        return r8.a();
    L13:
        r0 = r0 - 1;
        goto L4
    L14:
        return null;
    }

    public final void c(int r2) {
        d(r2, null);
    }

    public final void d(int r5, @Nullable m r6) {
        if (this.d.contains(Integer.valueOf(r5)) == true) goto L7;
        com.yy.base.logger.m.l("DrawerListSequenceManager", "addItemView please register to  drawerSequenceList " + r5, new Object[0]);
        return;
    L7:
        if (this.e.containsKey(Integer.valueOf(r5)) == true) goto L13;
        DrawerOptionView r7 = f(r5, r6);
        if (r7 != null) goto L12;
        com.yy.base.logger.m.l("DrawerListSequenceManager", "addItemView not find id " + r5, new Object[0]);
        return;
    L12:
        r7.setId(r5);
        this.a.T4(r7, l(r5));
        this.e.put(Integer.valueOf(r5), new e(r7, 0));
        return;
    L13:
        com.yy.base.logger.m.l("DrawerListSequenceManager", "addItemView already has id " + r5, new Object[0]);
    }

    @NotNull
    public final Map<Integer, e> k() {
        return this.e;
    }

    public final void m(int r4) {
        if (this.e.containsKey(Integer.valueOf(r4)) == false) goto L9;
        o r0 = this.a;
        e r1 = this.e.get(Integer.valueOf(r4));
        if (r1 == null) goto L7;
        DrawerOptionView r2 = r1.a();
    L8:
        r0.Q(r2);
        this.e.remove(Integer.valueOf(r4));
        return;
    L7:
        r2 = null;
        goto L8
    L9:
        com.yy.base.logger.m.l("DrawerListSequenceManager", "removeItemView not containsKey id " + r4, new Object[0]);
    }
}
