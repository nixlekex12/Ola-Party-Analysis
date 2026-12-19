package com.yy.hiyo.channel.plugins.chat.theme.panel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.cardview.widget.CardView;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.plugins.chat.theme.g;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.extensions.k;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import me.drakeet.multitype.f;
import net.ihago.channel.srv.themeroom.CoThemeInfo;
import net.ihago.channel.srv.themeroom.ThemeInfo;
import net.ihago.channel.srv.themeroom.ThemeLevel;
import net.ihago.channel.srv.themeroom.ThemeOpenTask;
import net.ihago.channel.srv.themeroom.ThemeType;
import net.ihago.channel.srv.themeroom.UpgradeData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ThemePanel extends l {
    private int A;
    private boolean B;
    private int C;

    @NotNull
    private final e0 a;

    @NotNull
    private final com.yy.hiyo.channel.service.themeroom.e b;

    @NotNull
    private final com.yy.hiyo.channel.plugins.chat.theme.panel.a c;

    @NotNull
    private final com.yy.hiyo.channel.plugins.chat.databinding.b d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYConstraintLayout h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final YYConstraintLayout l;

    @NotNull
    private final YYTextView m;

    @NotNull
    private final YYProgressBar n;

    @NotNull
    private final YYTextView o;

    @NotNull
    private final List<GiftItemInfo> p;

    @NotNull
    private final List<String> q;

    @NotNull
    private final j r;

    @NotNull
    private final j s;

    @NotNull
    private final com.yy.hiyo.channel.plugins.chat.theme.panel.tab.e t;

    @NotNull
    private final List<com.yy.hiyo.channel.plugins.chat.theme.data.a> u;

    @NotNull
    private final List<com.yy.hiyo.channel.plugins.chat.theme.data.a> v;

    @NotNull
    private final com.yy.appbase.ui.adapter.c w;
    private int x;
    private boolean y;
    private int z;

    public static final class a implements com.yy.appbase.callback.b<List<? extends GiftItemInfo>> {
        final /* synthetic */ ThemePanel a;
        final /* synthetic */ ThemeInfo b;
        final /* synthetic */ com.yy.hiyo.channel.service.themeroom.b c;
        final /* synthetic */ boolean d;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> f;

        a(ThemePanel r1, ThemeInfo r2, com.yy.hiyo.channel.service.themeroom.b r3, boolean r4, com.yy.appbase.callback.b<Boolean> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends GiftItemInfo> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r10, @Nullable String r11, @NotNull Object... r12) {
            Intrinsics.checkNotNullParameter(r12, "ext");
            List r0 = ThemePanel.f0(this.a);
            com.yy.hiyo.channel.plugins.chat.theme.panel.tab.e r2 = ThemePanel.g0(this.a);
            Context r3 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r3, "context");
            r0.add(r2.b(r3, this.b, this.c.n(), this.c.h(), r.m(), this.d));
            this.f.W8(r10, r11, new Object[]{r12});
        }

        public void a(@Nullable List<? extends GiftItemInfo> r9, @NotNull Object... r10) {
            Intrinsics.checkNotNullParameter(r10, "ext");
            List r11 = ThemePanel.f0(this.a);
            com.yy.hiyo.channel.plugins.chat.theme.panel.tab.e r1 = ThemePanel.g0(this.a);
            Context r2 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r2, "context");
            ThemeInfo r3 = this.b;
            List<ThemeLevel> r4 = this.c.n();
            SparseArray<Long> r5 = this.c.h();
            if (r9 != null) goto L5;
            r9 = r.m();
        L5:
            r11.add(r1.b(r2, r3, r4, r5, r9, this.d));
            this.f.O1(Boolean.TRUE, new Object[0]);
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ ThemePanel a;
        final /* synthetic */ List<com.yy.appbase.callback.b<Boolean>> b;
        final /* synthetic */ boolean c;

        b(ThemePanel r1, List<com.yy.appbase.callback.b<Boolean>> r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ThemePanel.o0(this.a, this, this.b, this.c);
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ThemePanel.o0(this.a, this, this.b, this.c);
        }
    }

    public static final class c implements ViewPager.OnPageChangeListener {
        final /* synthetic */ ThemePanel a;

        c(ThemePanel r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            if (r2 < ThemePanel.h0(this.a).c().size()) goto L5;
            return;
        L5:
            if (r2 == ThemePanel.b0(this.a)) goto L9;
            ThemePanel.p0(this.a, r2);
            ThemePanel.n0(this.a, r2);
            return;
        }
    }

    public static final class d implements com.yy.appbase.callback.b<List<? extends GiftItemInfo>> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.chat.theme.data.a a;
        final /* synthetic */ com.yy.hiyo.channel.plugins.chat.theme.panel.tab.d b;
        final /* synthetic */ List<String> c;
        final /* synthetic */ ThemePanel d;

        d(com.yy.hiyo.channel.plugins.chat.theme.data.a r1, com.yy.hiyo.channel.plugins.chat.theme.panel.tab.d r2, List<String> r3, ThemePanel r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends GiftItemInfo> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r7, @Nullable String r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            ThemeInfo r10 = this.a.e();
            if (r10 == null) goto L10;
            com.yy.hiyo.channel.plugins.chat.theme.panel.tab.d r0 = this.b;
            List<String> r1 = this.c;
            ThemePanel r11 = this.d;
            String r2 = r10.name;
            Intrinsics.checkNotNullExpressionValue(r2, "name");
            List<? extends GiftItemInfo> r3 = r.m();
            List<String> r4 = r10.emoji_imgs;
            Intrinsics.checkNotNullExpressionValue(r4, "emoji_imgs");
            if (ThemePanel.V(r11) != 3) goto L7;
            boolean r5 = true;
        L8:
            r0.w3(r1, r2, r3, r4, r5);
            return;
        L7:
            r5 = false;
            goto L8
        }

        public void a(@Nullable List<? extends GiftItemInfo> r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            ThemeInfo r9 = this.a.e();
            if (r9 == null) goto L13;
            com.yy.hiyo.channel.plugins.chat.theme.panel.tab.d r0 = this.b;
            List<String> r1 = this.c;
            ThemePanel r2 = this.d;
            String r3 = r9.name;
            Intrinsics.checkNotNullExpressionValue(r3, "name");
            if (r7 != null) goto L7;
            r7 = r.m();
        L7:
            List<String> r4 = r9.emoji_imgs;
            Intrinsics.checkNotNullExpressionValue(r4, "emoji_imgs");
            if (ThemePanel.V(r2) != 3) goto L10;
            boolean r5 = true;
        L11:
            r0.w3(r1, r3, r7, r4, r5);
            return;
        L10:
            r5 = false;
            goto L11
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.appbase.callback.b<List<? extends GiftItemInfo>> {
        final /* synthetic */ ThemePanel a;
        final /* synthetic */ boolean b;

        e(ThemePanel r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends GiftItemInfo> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable List<? extends GiftItemInfo> r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (r4 != null) goto L5;
        L8:
            boolean r0 = true;
        L10:
            if (r0 == false) goto L12;
            CardView r6 = ThemePanel.U(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.listGiftLy");
            k.E(r6);
            return;
        L12:
            CardView r1 = ThemePanel.U(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r1, "binding.listGiftLy");
            k.Y(r1);
            ThemePanel r2 = this.a;
            Intrinsics.e(r4);
            if (ThemePanel.k0(r2, r4, ThemePanel.Z(this.a)) == true) goto L30;
            ViewGroup.LayoutParams r3 = ThemePanel.U(this.a).f.getLayoutParams();
            if ((r3 instanceof LinearLayout.LayoutParams) == false) goto L17;
            LinearLayout.LayoutParams r7 = (LinearLayout.LayoutParams) r3;
        L18:
            if (r7 == null) goto L24;
            boolean r8 = this.b;
            ThemePanel r9 = this.a;
            if (r8 == false) goto L22;
            float r10 = 12.0f;
        L23:
            r7.topMargin = w0.d(r10);
            ThemePanel.U(r9).f.setLayoutParams(r7);
            goto L24
        L22:
            r10 = 15.0f;
        L24:
            ThemePanel.Z(this.a).clear();
            if ((true ^ r4.isEmpty()) == false) goto L27;
            ThemePanel.Z(this.a).addAll(r4);
        L27:
            ThemePanel.Y(this.a).notifyDataSetChanged();
            return;
        L17:
            r7 = null;
            goto L18
        L30:
            return;
        L5:
            if (r4.isEmpty() == true) goto L8;
            r0 = false;
            goto L10
        }
    }

    public ThemePanel(@NotNull Context r4, @NotNull e0 r5, @NotNull com.yy.hiyo.channel.service.themeroom.e r6, @NotNull com.yy.hiyo.channel.plugins.chat.theme.panel.a r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "panelLayer");
        Intrinsics.checkNotNullParameter(r6, "themeService");
        Intrinsics.checkNotNullParameter(r7, "listener");
        super(r4);
        this.a = r5;
        this.b = r6;
        this.c = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.chat.databinding.b r10 = com.yy.hiyo.channel.plugins.chat.databinding.b.c(r9, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(null, Pan…SelecterBinding::inflate)");
        this.d = r10;
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = kotlin.k.b(new ThemePanel$mGiftConfigAdapter$2(this));
        this.s = kotlin.k.b(new ThemePanel$mBigFaceConfigAdapter$2(this));
        this.t = new com.yy.hiyo.channel.plugins.chat.theme.panel.tab.e();
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.w = new com.yy.appbase.ui.adapter.c();
        this.x = -1;
        setContent(r10.b());
        ViewGroup.LayoutParams r11 = r10.b().getLayoutParams();
        Intrinsics.f(r11, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r12 = (RelativeLayout.LayoutParams) r11;
        r12.width = -1;
        r12.height = w0.d(440.0f);
        r12.addRule(12);
        r12.addRule(14);
        r10.b().setLayoutParams(r12);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        View r13 = r10.b().findViewById(R.id.theme_room_panel_open_btn);
        Intrinsics.checkNotNullExpressionValue(r13, "binding.root.findViewByI…heme_room_panel_open_btn)");
        this.f = (YYTextView) r13;
        View r14 = r10.b().findViewById(R.id.theme_room_panel_valid_time_tv);
        Intrinsics.checkNotNullExpressionValue(r14, "binding.root.findViewByI…room_panel_valid_time_tv)");
        YYTextView r15 = (YYTextView) r14;
        this.g = r15;
        k.H(r15);
        View r16 = r10.b().findViewById(R.id.theme_room_panel_opened_ly);
        Intrinsics.checkNotNullExpressionValue(r16, "binding.root.findViewByI…eme_room_panel_opened_ly)");
        this.h = (YYConstraintLayout) r16;
        View r17 = r10.b().findViewById(R.id.theme_room_panel_send_gift_btn);
        Intrinsics.checkNotNullExpressionValue(r17, "binding.root.findViewByI…room_panel_send_gift_btn)");
        this.i = (YYTextView) r17;
        View r18 = r10.b().findViewById(R.id.theme_room_panel_timer_tv);
        Intrinsics.checkNotNullExpressionValue(r18, "binding.root.findViewByI…heme_room_panel_timer_tv)");
        this.j = (YYTextView) r18;
        View r19 = r10.b().findViewById(R.id.theme_room_panel_time_title_tv);
        Intrinsics.checkNotNullExpressionValue(r19, "binding.root.findViewByI…room_panel_time_title_tv)");
        this.k = (YYTextView) r19;
        View r20 = r10.b().findViewById(R.id.theme_room_panel_act_playing_ly);
        Intrinsics.checkNotNullExpressionValue(r20, "binding.root.findViewByI…oom_panel_act_playing_ly)");
        this.l = (YYConstraintLayout) r20;
        View r21 = r10.b().findViewById(R.id.theme_room_panel_act_playing_tips_tv);
        Intrinsics.checkNotNullExpressionValue(r21, "binding.root.findViewByI…anel_act_playing_tips_tv)");
        YYTextView r22 = (YYTextView) r21;
        this.m = r22;
        View r23 = r10.b().findViewById(R.id.theme_room_panel_act_playing_progress_bar);
        Intrinsics.checkNotNullExpressionValue(r23, "binding.root.findViewByI…act_playing_progress_bar)");
        YYProgressBar r24 = (YYProgressBar) r23;
        this.n = r24;
        View r25 = r10.b().findViewById(R.id.theme_room_panel_act_playing_progress_tv);
        Intrinsics.checkNotNullExpressionValue(r25, "binding.root.findViewByI…_act_playing_progress_tv)");
        YYTextView r26 = (YYTextView) r25;
        this.o = r26;
        k.H(r22);
        k.H(r26);
        r24.setMax(100);
        z0();
        A0();
        x0();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r27 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r27, "from(context)");
        r10 = com.yy.hiyo.channel.plugins.chat.databinding.b.c(r27, null, false);
        goto L7
    }

    private final void A0() {
        YYViewPager r0 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.themeRoomPanelViewpager");
        r0.setAdapter(this.w);
        r0.setOffscreenPageLimit(3);
        r0.addOnPageChangeListener(new c(this));
        r0.setPageTransformer(false, new com.yy.hiyo.channel.plugins.chat.theme.panel.tab.transformer.a(0.7f, w0.d(140.0f)));
    }

    private final boolean B0(List<String> r5, List<String> r6) {
        if (r5.size() == r6.size()) goto L5;
        return false;
    L5:
        Iterator<T> r7 = r5.iterator();
        int r0 = 0;
    L7:
        if (r7.hasNext() == false) goto L15;
        Object r1 = r7.next();
        int r3 = r0 + 1;
        if (r0 >= 0) goto L11;
        r.v();
    L11:
        String r2 = r6.get(r0);
        if (Intrinsics.c(r2, (String) r1) == false) goto L13;
        r0 = r3;
        goto L7
    L13:
        return false;
    L15:
        return true;
    }

    private final boolean E0(List<? extends GiftItemInfo> r5, List<? extends GiftItemInfo> r6) {
        if (r5.size() == r6.size()) goto L5;
        return false;
    L5:
        Iterator<T> r7 = r5.iterator();
        int r0 = 0;
    L7:
        if (r7.hasNext() == false) goto L15;
        Object r1 = r7.next();
        int r3 = r0 + 1;
        if (r0 >= 0) goto L12;
        r.v();
    L12:
        if (r6.get(r0).getPropsId() != ((GiftItemInfo) r1).getPropsId()) goto L13;
        r0 = r3;
        goto L7
    L13:
        return false;
    L15:
        return true;
    }

    private final void G0(int r13) {
        boolean r3 = false;
        if (this.z != 2) goto L44;
        if (r13 < this.v.size()) goto L7;
        return;
    L7:
        ThemeLevel r14 = this.v.get(r13).d();
        if (r14 == null) goto L36;
        com.yy.hiyo.channel.plugins.chat.theme.panel.tab.e r0 = this.t;
        Integer r4 = r14.lv;
        Intrinsics.checkNotNullExpressionValue(r4, "lv");
        com.yy.hiyo.channel.plugins.chat.theme.panel.tab.c r1 = r0.k(r4.intValue());
        if (r1 == null) goto L36;
        UpgradeData r5 = this.b.Th().getChatThemeData();
        if (r5 == null) goto L14;
        Integer r6 = r5.cur_lv;
    L15:
        if (r6 != null) goto L17;
        int r7 = 0;
    L18:
        Integer r8 = r14.lv;
        if (r8 != null) goto L22;
    L34:
        Integer r9 = r14.lv;
        Intrinsics.checkNotNullExpressionValue(r9, "lv");
        int r10 = r9.intValue();
        Long r11 = r14.end_val;
        Intrinsics.checkNotNullExpressionValue(r11, "end_val");
        r1.t3(r10, r7, r11.longValue());
    L35:
        String r12 = r14.preview_url;
        Intrinsics.checkNotNullExpressionValue(r12, "preview_url");
        Integer r15 = r14.lv;
        Intrinsics.checkNotNullExpressionValue(r15, "lv");
        r1.r3(r12, r15.intValue(), (int) r14.end_val.longValue());
        goto L36
    L22:
        if (r8.intValue() != r7) goto L34;
        UpgradeData r16 = this.b.Th().getChatThemeData();
        if (r16 == null) goto L28;
        Long r17 = r16.cur_val;
        if (r17 == null) goto L28;
        int r18 = (int) r17.longValue();
    L29:
        int r19 = (int) r14.end_val.longValue();
        if (this.v.size() <= 1) goto L32;
        boolean r20 = true;
    L33:
        Long r21 = r14.adder_time;
        Intrinsics.checkNotNullExpressionValue(r21, "adder_time");
        r1.s3(r18, r19, r20, r21.longValue());
        goto L35
    L32:
        r20 = false;
    L28:
        r18 = 0;
        goto L29
    L17:
        Intrinsics.checkNotNullExpressionValue(r6, "themeService.data().chatThemeData?.cur_lv ?: 0");
        r7 = r6.intValue();
        goto L18
    L14:
        r6 = null;
    L36:
        ThemeInfo r110 = this.b.hi(this.A);
        if (r110 == null) goto L40;
        this.d.g.setText(r110.open_tip);
        this.d.j.setText(r110.name);
    L40:
        if (this.v.size() >= 2) goto L42;
        r3 = true;
    L42:
        O0(true, r3);
        return;
    L44:
        if (r13 < this.u.size()) goto L46;
        return;
    L46:
        com.yy.hiyo.channel.plugins.chat.theme.data.a r111 = this.u.get(r13);
        ThemeInfo r2 = r111.e();
        if (r2 == null) goto L55;
        Integer r22 = r2.theme_id;
        Intrinsics.checkNotNullExpressionValue(r22, "theme_id");
        int r23 = r22.intValue();
        this.A = r23;
        com.yy.hiyo.channel.plugins.chat.theme.panel.tab.d r24 = this.t.j(r23);
        if (r24 == null) goto L54;
        r24.z();
        this.t.l(r24);
        List<String> r25 = r111.f();
        if (r25 == null) goto L53;
        this.b.oi(0, new d(r111, r24, r25, this));
    L53:
        com.yy.hiyo.channel.plugins.chat.theme.panel.tab.e r112 = this.t;
        Integer r26 = r2.theme_id;
        Intrinsics.checkNotNullExpressionValue(r26, "theme_id");
        r24.y3(r112.i(r26.intValue(), this.b.Zh().h()));
    L54:
        this.d.g.setText(r2.no_open_tip);
    L55:
        this.d.j.setText(x0.k(R.string.chat_room_theme_panel_title));
        if (this.z != 3) goto L58;
        U0();
        K0(this.A);
    L59:
        O0(false, false);
        return;
    L58:
        Q1(true);
        goto L59
    }

    private final void H1(boolean r5) {
        if (r5 == false) goto L7;
        ThemeOpenTask r6 = this.b.Zh().q(this.A);
        if (r6 != null) goto L6;
        return;
    L6:
        Long r0 = r6.remain_secs;
        Intrinsics.checkNotNullExpressionValue(r0, "themeOpenTask.remain_secs");
        long r1 = r0.longValue();
        Long r7 = r6.target_val;
        Intrinsics.checkNotNullExpressionValue(r7, "themeOpenTask.target_val");
        n1(r1, r7.longValue());
        return;
    L7:
        V0();
    }

    private final void I0(com.yy.appbase.callback.b<Boolean> r1, List<com.yy.appbase.callback.b<Boolean>> r2, boolean r3) {
        r2.remove(r1);
        if ((!r2.isEmpty()) == false) goto L6;
        return;
    L6:
        if (this.u.isEmpty() == false) goto L9;
        if (r3 == false) goto L9;
        L0();
    L9:
        this.w.d(this.u);
        this.w.notifyDataSetChanged();
        setCurrentTab(getTargetTagPosition());
    }

    private final void K0(int r9) {
        if (this.z == 3) goto L5;
        return;
    L5:
        g.a.p(this.b.Wh(), r9, this.b.si(r9), this.C, this.b.Th().isActPlaying(r9));
    }

    private final void L0() {
        k.E(this.f);
        k.E(this.g);
        k.E(this.h);
        k.E(this.l);
        CardView r0 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.listGiftLy");
        k.E(r0);
        CardView r1 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.listBigfaceLy");
        k.E(r1);
        setEmptyViewVisible(true);
    }

    private final void M0() {
        k.Y(this.f);
        k.Y(this.g);
        k.E(this.h);
        k.E(this.l);
        setEmptyViewVisible(false);
    }

    private final void N0() {
        k.E(this.f);
        k.E(this.g);
        k.E(this.h);
        k.Y(this.l);
        setEmptyViewVisible(false);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void O0(boolean r7, boolean r8) {
        if (r7 == false) goto L33;
        boolean r3 = false;
        this.b.oi(0, new e(this, r8));
        LinearLayout.LayoutParams r4 = null;
        ThemeInfo r9 = com.yy.hiyo.channel.service.themeroom.e.ki(this.b, 0, 1, null);
        if (r9 == null) goto L7;
        List<String> r10 = r9.emoji_imgs;
    L8:
        if (r10 != null) goto L10;
    L13:
        boolean r5 = true;
    L14:
        if (r5 == true) goto L34;
        CardView r6 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.listBigfaceLy");
        k.Y(r6);
        Intrinsics.e(r10);
        if (B0(r10, this.q) == true) goto L36;
        ViewGroup.LayoutParams r1 = this.d.c.getLayoutParams();
        if ((r1 instanceof LinearLayout.LayoutParams) == false) goto L20;
        r4 = (LinearLayout.LayoutParams) r1;
    L20:
        if (r4 == null) goto L29;
        if (r8 == false) goto L27;
        CardView r11 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.listGiftLy");
        if (r11.getVisibility() != 8) goto L25;
        r3 = true;
    L25:
        if (r3 == false) goto L27;
        float r12 = 12.0f;
    L28:
        r4.topMargin = w0.d(r12);
        this.d.c.setLayoutParams(r4);
    L27:
        r12 = 15.0f;
    L29:
        this.q.clear();
        if ((!r10.isEmpty()) == false) goto L32;
        this.q.addAll(r10);
    L32:
        getMBigFaceConfigAdapter().notifyDataSetChanged();
        return;
    L36:
        return;
    L34:
        CardView r13 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.listBigfaceLy");
        k.E(r13);
        return;
    L10:
        if (r10.isEmpty() == true) goto L13;
        r5 = false;
        goto L14
    L7:
        r10 = null;
        goto L8
    L33:
        CardView r14 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.listGiftLy");
        k.E(r14);
        goto L34
    }

    private final void O1(com.yy.hiyo.channel.service.themeroom.b r11, int r12, boolean r13) {
        if (this.z == 2) goto L29;
        if (this.u.isEmpty() == false) goto L7;
    L8:
        t0();
        r0();
        ArrayList r0 = new ArrayList();
        if (r13 == false) goto L19;
        this.A = r12;
        Iterator<T> r14 = r11.j().iterator();
    L12:
        if (r14.hasNext() == false) goto L76;
        CoThemeInfo r15 = (CoThemeInfo) r14.next();
        Integer r1 = r15.theme_info.theme_type;
        int r3 = ThemeType.ThemeType_CoCreate.getValue();
        if (r1 == null) goto L12;
        if (r1.intValue() != r3) goto L12;
        ThemeInfo r16 = r15.theme_info;
        Intrinsics.checkNotNullExpressionValue(r16, "it.theme_info");
        q0(r16, r11, true, u0(r0, true));
        goto L12
    L76:
        return;
    L19:
        this.A = 0;
        Iterator<T> r17 = r11.p().iterator();
    L21:
        if (r17.hasNext() == false) goto L77;
        ThemeInfo r18 = (ThemeInfo) r17.next();
        Integer r2 = r18.theme_type;
        int r4 = ThemeType.ThemeType_Normal.getValue();
        if (r2 == null) goto L21;
        if (r2.intValue() != r4) goto L21;
        q0(r18, r11, false, u0(r0, false));
        goto L21
    L77:
        return;
    L7:
        if (this.A != r12) goto L8;
    L29:
        if (this.z == 2) goto L31;
        return;
    L31:
        if (this.v.isEmpty() == false) goto L33;
    L34:
        t0();
        this.A = r12;
        List<ThemeLevel> r19 = r11.o(r12);
        if (r19 == null) goto L37;
        int r110 = r19.size();
    L38:
        Iterator<T> r111 = r11.n().iterator();
    L40:
        if (r111.hasNext() == false) goto L51;
        ThemeLevel r7 = (ThemeLevel) r111.next();
        Integer r5 = r7.theme_id;
        if (r5 == null) goto L40;
        if (r5.intValue() != r12) goto L40;
        List<com.yy.hiyo.channel.plugins.chat.theme.data.a> r6 = this.v;
        com.yy.hiyo.channel.plugins.chat.theme.panel.tab.e r8 = this.t;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        UpgradeData r10 = this.b.Th().getChatThemeData();
        if (r110 <= 1) goto L49;
        boolean r20 = true;
    L50:
        r6.add(r8.a(r9, r12, r7, r10, r20));
        goto L40
    L49:
        r20 = false;
        goto L50
    L51:
        this.w.d(this.v);
        this.w.notifyDataSetChanged();
        setCurrentTab(getTargetTagPosition());
        return;
    L37:
        r110 = 0;
        goto L38
    L33:
        if (this.A != r12) goto L34;
    }

    private final void P0() {
        if (this.y == false) goto L5;
        k.Y(this.f);
        k.Y(this.g);
    L6:
        k.E(this.h);
        k.E(this.l);
        setEmptyViewVisible(false);
        return;
    L5:
        k.E(this.f);
        k.E(this.g);
        goto L6
    }

    static /* synthetic */ void P1(ThemePanel r0, com.yy.hiyo.channel.service.themeroom.b r1, int r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        r0.O1(r1, r2, r3);
    }

    private final void Q0(int r3, boolean r4) {
        k.E(this.f);
        k.E(this.g);
        k.Y(this.h);
        k.E(this.l);
        boolean r0 = false;
        setEmptyViewVisible(false);
        if (this.y == false) goto L17;
        YYTextView r5 = this.i;
        r5.setText(x0.k(R.string.float_item_close));
        r5.setTextColor(x0.b(R.color.color_ffc102));
        r5.setBackgroundResource(R.drawable.bg_close_theme_20dp);
        if (r4 == false) goto L16;
        UpgradeData r6 = this.b.Th().getChatThemeData();
        if (r6 == null) goto L14;
        Integer r7 = r6.theme_type;
        int r1 = ThemeType.ThemeType_CoCreate.getValue();
        if (r7 == null) goto L14;
        if (r7.intValue() != r1) goto L14;
        r0 = true;
    L14:
        if (r0 == false) goto L16;
        k.J(r5);
        return;
    L16:
        k.Y(r5);
        return;
    L17:
        YYTextView r8 = this.i;
        k.Y(r8);
        r8.setText(x0.k(R.string.chat_room_theme_send_gift));
        r8.setTextColor(x0.b(R.color.white));
        r8.setBackgroundResource(R.drawable.bg_ffc102_20dp);
        g.a.u(this.b.Wh(), r3, this.b.si(r3));
    }

    private final void Q1(boolean r12) {
        if (this.f.getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        return;
    L8:
        Long r1 = this.b.Zh().h().get(this.A);
        if (r1 != null) goto L11;
    L18:
        YYTextView r2 = this.f;
        ThemeInfo r3 = this.b.hi(this.A);
        if (r3 != null) goto L21;
    L27:
        r2.setTag(3);
    L28:
        this.g.setText("");
        return;
    L21:
        if (TextUtils.isEmpty(r3.add_cnt_act_url) == true) goto L25;
        if (r12 == false) goto L24;
        g.a.m(this.b.Wh(), this.A, this.b.si(this.A));
    L24:
        r2.setBackgroundResource(R.drawable.bg_ffef16_5dp);
        r2.setTextColor(x0.b(R.color.black));
        int r13 = R.string.chat_room_theme_activity_text;
    L26:
        r2.setText(x0.k(r13));
        goto L27
    L25:
        r2.setBackgroundResource(R.drawable.bg_3d3e4a_5dp);
        r2.setTextColor(x0.b(R.color.color_999999));
        r13 = R.string.chat_room_theme_panel_unable_open_btn;
        goto L26
    L11:
        if (r1.longValue() <= 0) goto L18;
        YYTextView r4 = this.f;
        if (r12 == false) goto L15;
        g.a.n(this.b.Wh(), this.A, this.b.si(this.A));
    L15:
        r4.setText(x0.k(R.string.chat_room_theme_panel_open_btn));
        r4.setTag(1);
        r4.setBackgroundResource(R.drawable.bg_ffef16_5dp);
        r4.setTextColor(x0.b(R.color.black));
        Long r14 = this.b.Zh().i().get(this.A);
        Intrinsics.checkNotNullExpressionValue(r14, "validTime");
        if (r14.longValue() <= 0) goto L28;
        this.g.setText(x0.l(R.string.chat_room_theme_cnt_valid_time, new Object[]{com.yy.base.utils.d.a.e(r14.longValue(), "yyyyMMdd HHmm")}));
        return;
    L5:
        r0 = false;
        goto L6
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.chat.databinding.b U(ThemePanel r0) {
        return r0.d;
    }

    private final void U0() {
        boolean r0 = this.b.Th().isActPlaying(this.A);
        if (this.b.Th().havePlayingAct() == false) goto L5;
    L8:
        if (r0 == false) goto L10;
        N0();
        t1();
    L12:
        H1(r0);
        return;
    L10:
        M0();
        YYTextView r1 = this.f;
        r1.setTag(2);
        r1.setText(x0.k(R.string.chat_room_theme_panel_open_btn));
        r1.setBackgroundResource(R.drawable.bg_3d3e4a_5dp);
        int r2 = R.color.color_999999;
    L11:
        r1.setTextColor(x0.b(r2));
        goto L12
    L5:
        if (this.b.Th().isOpenedActThemeRoom() == true) goto L8;
        r1 = this.f;
        r1.setTag(2);
        r1.setText(x0.k(R.string.chat_room_theme_panel_open_btn));
        r1.setBackgroundResource(R.drawable.bg_ffef16_5dp);
        r2 = R.color.black;
        goto L11
    }

    public static final /* synthetic */ int V(ThemePanel r0) {
        return r0.z;
    }

    private final void V0() {
        ThemeOpenTask r0 = this.b.Zh().q(this.A);
        if (r0 != null) goto L5;
        return;
    L5:
        String r1 = x0.l(R.string.chat_room_theme_act_diamond, new Object[]{r0.target_val});
        String r2 = (r0.remain_secs.longValue() / ((long) 60)) + x0.k(R.string.tip_wemeet_minutes);
        SpannableStringBuilder r3 = new SpannableStringBuilder();
        String r4 = x0.l(R.string.chat_room_theme_act_normal_tips, new Object[]{r2, r1});
        r3.append(r4);
        Intrinsics.checkNotNullExpressionValue(r4, "text");
        Intrinsics.checkNotNullExpressionValue(r1, "configGiftValue");
        int r5 = h.h0(r4, r1, 0, false, 6, null);
        int r6 = r1.length();
        int r7 = h.h0(r4, r2, 0, false, 6, null);
        int r8 = r2.length();
        int r9 = r6 + r5;
        r3.setSpan(new ForegroundColorSpan(Color.parseColor("#FFFFFF")), r5, r9, 17);
        r3.setSpan(new StyleSpan(1), r5, r9, 17);
        int r10 = r8 + r7;
        r3.setSpan(new ForegroundColorSpan(Color.parseColor("#FFFFFF")), r7, r10, 17);
        r3.setSpan(new StyleSpan(1), r7, r10, 17);
        this.g.setText(r3);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.chat.theme.panel.a W(ThemePanel r0) {
        return r0.c;
    }

    public static final /* synthetic */ List X(ThemePanel r0) {
        return r0.q;
    }

    public static final /* synthetic */ f Y(ThemePanel r0) {
        return r0.getMGiftConfigAdapter();
    }

    public static final /* synthetic */ List Z(ThemePanel r0) {
        return r0.p;
    }

    public static final /* synthetic */ int b0(ThemePanel r0) {
        return r0.x;
    }

    public static final /* synthetic */ YYTextView c0(ThemePanel r0) {
        return r0.f;
    }

    public static final /* synthetic */ int d0(ThemePanel r0) {
        return r0.A;
    }

    public static final /* synthetic */ List f0(ThemePanel r0) {
        return r0.u;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.chat.theme.panel.tab.e g0(ThemePanel r0) {
        return r0.t;
    }

    private final f getMBigFaceConfigAdapter() {
        return (f) this.s.getValue();
    }

    private final f getMGiftConfigAdapter() {
        return (f) this.r.getValue();
    }

    private final int getTargetTagPosition() {
        if (this.z != 2) goto L29;
        UpgradeData r0 = this.b.Th().getChatThemeData();
        if (r0 == null) goto L7;
        Integer r1 = r0.cur_lv;
    L8:
        if (r1 != null) goto L10;
        int r2 = -1;
    L11:
        Iterator<T> r3 = this.v.iterator();
        int r4 = 0;
    L13:
        if (r3.hasNext() == false) goto L29;
        Object r5 = r3.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L17;
        r.v();
    L17:
        ThemeLevel r7 = ((com.yy.hiyo.channel.plugins.chat.theme.data.a) r5).d();
        if (r7 == null) goto L25;
        Integer r8 = r7.lv;
        if (r8 == null) goto L25;
        if (r2 != r8.intValue()) goto L25;
        boolean r9 = true;
    L26:
        if (r9 == true) goto L27;
        r4 = r6;
        goto L13
    L27:
        return r4;
    L25:
        r9 = false;
        goto L26
    L10:
        r2 = r1.intValue();
        goto L11
    L7:
        r1 = null;
    L29:
        return 0;
    }

    public static final /* synthetic */ com.yy.appbase.ui.adapter.c h0(ThemePanel r0) {
        return r0.w;
    }

    public static final /* synthetic */ e0 i0(ThemePanel r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.service.themeroom.e j0(ThemePanel r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean k0(ThemePanel r0, List r1, List r2) {
        return r0.E0(r1, r2);
    }

    public static final /* synthetic */ boolean m0(ThemePanel r0) {
        return r0.y;
    }

    public static final /* synthetic */ void n0(ThemePanel r0, int r1) {
        r0.G0(r1);
    }

    private final void n1(long r9, long r11) {
        String r12 = x0.l(R.string.chat_room_theme_act_diamond, new Object[]{Long.valueOf(r11)});
        String r10 = s1.c(r9);
        SpannableStringBuilder r13 = new SpannableStringBuilder();
        String r1 = x0.l(R.string.chat_room_theme_act_playing_tips, new Object[]{r10, r12});
        r13.append(r1);
        Intrinsics.checkNotNullExpressionValue(r1, "text");
        Intrinsics.checkNotNullExpressionValue(r12, "configGiftValue");
        int r14 = h.h0(r1, r12, 0, false, 6, null);
        int r15 = r12.length();
        Intrinsics.checkNotNullExpressionValue(r10, "configTimeLength");
        int r2 = h.h0(r1, r10, 0, false, 6, null);
        int r16 = r10.length();
        int r17 = r15 + r14;
        r13.setSpan(new ForegroundColorSpan(Color.parseColor("#FFFFFF")), r14, r17, 17);
        r13.setSpan(new StyleSpan(1), r14, r17, 17);
        int r18 = r16 + r2;
        r13.setSpan(new ForegroundColorSpan(Color.parseColor("#FFFFFF")), r2, r18, 17);
        r13.setSpan(new StyleSpan(1), r2, r18, 17);
        this.m.setText(r13);
    }

    public static final /* synthetic */ void o0(ThemePanel r0, com.yy.appbase.callback.b r1, List r2, boolean r3) {
        r0.I0(r1, r2, r3);
    }

    public static final /* synthetic */ void p0(ThemePanel r0, int r1) {
        r0.x = r1;
    }

    private final void q0(ThemeInfo r10, com.yy.hiyo.channel.service.themeroom.b r11, boolean r12, com.yy.appbase.callback.b<Boolean> r13) {
        com.yy.hiyo.channel.service.themeroom.e r0 = this.b;
        Integer r1 = r10.theme_id;
        Intrinsics.checkNotNullExpressionValue(r1, "themeInfo.theme_id");
        r0.oi(r1.intValue(), new a(this, r10, r11, r12, r13));
    }

    private final void r0() {
        this.x = -1;
        this.u.clear();
        this.t.e();
    }

    private final void setCurrentTab(int r4) {
        if (r4 >= this.w.c().size()) goto L8;
        m.l("ThemePanel", "setCurrentTab " + r4, new Object[0]);
        this.d.k.setCurrentItem(r4, true);
        if (r4 == this.x) goto L9;
        this.x = r4;
        G0(r4);
        return;
    L9:
        return;
    }

    private final void setEmptyViewVisible(boolean r4) {
        if (r4 == false) goto L5;
        this.d.g.setText("");
        YYViewPager r5 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.themeRoomPanelViewpager");
        k.E(r5);
        YYTextView r6 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.themeRoomPanelEmptyV");
        k.Y(r6);
        return;
    L5:
        YYViewPager r7 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.themeRoomPanelViewpager");
        k.Y(r7);
        YYTextView r8 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.themeRoomPanelEmptyV");
        k.E(r8);
    }

    private final void t0() {
        this.x = -1;
        this.v.clear();
        this.t.d();
    }

    @SuppressLint({"SetTextI18n"})
    private final void t1() {
        ThemeOpenTask r0 = this.b.Th().getChatThemeActData();
        Long r1 = null;
        if (r0 == null) goto L5;
        Long r2 = r0.cur_val;
    L6:
        long r3 = 0;
        if (r2 != null) goto L9;
        long r4 = 0;
    L10:
        ThemeOpenTask r5 = this.b.Th().getChatThemeActData();
        if (r5 == null) goto L13;
        r1 = r5.target_val;
    L13:
        if (r1 == null) goto L16;
        r3 = r1.longValue();
    L16:
        int r6 = 100;
        int r7 = (int) ((r4 / r3) * 100);
        if (r7 > 100) goto L29;
        boolean r8 = true;
        if (1 > r7) goto L23;
        if (r7 >= 5) goto L23;
    L24:
        if (r8 == false) goto L26;
        r6 = 5;
        goto L29
    L26:
        if (r7 >= 0) goto L28;
        r6 = 0;
        goto L29
    L28:
        r6 = r7;
    L23:
        r8 = false;
    L29:
        YYTextView r9 = this.o;
        StringBuilder r10 = new StringBuilder();
        r10.append(r4);
        r10.append('/');
        r10.append(r3);
        r9.setText(r10.toString());
        this.n.setProgress(r6);
        return;
    L9:
        r4 = r2.longValue();
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private final com.yy.appbase.callback.b<Boolean> u0(List<com.yy.appbase.callback.b<Boolean>> r2, boolean r3) {
        b r0 = new b(this, r2, r3);
        r2.add(r0);
        return r0;
    }

    private final int v0(int r8) {
        if (this.z != 3) goto L32;
        Iterator<T> r0 = this.u.iterator();
        int r2 = 0;
    L6:
        if (r0.hasNext() == false) goto L32;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L10;
        r.v();
    L10:
        com.yy.hiyo.channel.plugins.chat.theme.data.a r5 = (com.yy.hiyo.channel.plugins.chat.theme.data.a) r3;
        ThemeInfo r6 = r5.e();
        boolean r7 = true;
        if (r6 == null) goto L18;
        Integer r9 = r6.theme_id;
        if (r9 == null) goto L18;
        if (r8 != r9.intValue()) goto L18;
        boolean r10 = true;
    L19:
        if (r10 == false) goto L31;
        ThemeInfo r11 = r5.e();
        if (r11 == null) goto L28;
        Integer r12 = r11.theme_type;
        int r13 = ThemeType.ThemeType_CoCreate.getValue();
        if (r12 == null) goto L28;
        if (r12.intValue() != r13) goto L28;
    L29:
        if (r7 == false) goto L31;
        return r2;
    L28:
        r7 = false;
    L31:
        r2 = r4;
    L18:
        r10 = false;
    L32:
        return 0;
    }

    private final void x0() {
        f r0 = getMGiftConfigAdapter();
        com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.b.a r2 = com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.b.g;
        YYRecyclerView r3 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.listGiftLv");
        r0.w(GiftItemInfo.class, r2.a(r3));
        this.d.d.setAdapter(getMGiftConfigAdapter());
        f r1 = getMBigFaceConfigAdapter();
        com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.a.C1566a r4 = com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.a.g;
        YYRecyclerView r5 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.listBigfaceLv");
        r1.w(String.class, r4.a(r5));
        this.d.b.setAdapter(getMBigFaceConfigAdapter());
    }

    private final void z0() {
        k.k(this.f, 0, new ThemePanel$initListener$1(this), 1, null);
        k.k(this.i, 0, new ThemePanel$initListener$2(this), 1, null);
        k.k(this.d.i, 0, new ThemePanel$initListener$3(this), 1, null);
    }

    public final void C1(long r3) {
        ThemeOpenTask r0 = this.b.Zh().q(this.A);
        if (r0 != null) goto L5;
        return;
    L5:
        Long r1 = r0.target_val;
        Intrinsics.checkNotNullExpressionValue(r1, "themeOpenTask.target_val");
        n1(r3, r1.longValue());
    }

    public final void F0() {
        if (this.z == 3) goto L5;
        return;
    L5:
        t1();
    }

    public final void H0() {
        if (this.z == 2) goto L5;
        return;
    L5:
        if (this.x >= this.v.size()) goto L41;
        ThemeLevel r0 = this.v.get(this.x).d();
        if (r0 == null) goto L39;
        com.yy.hiyo.channel.plugins.chat.theme.panel.tab.e r1 = this.t;
        Integer r2 = r0.lv;
        Intrinsics.checkNotNullExpressionValue(r2, "lv");
        com.yy.hiyo.channel.plugins.chat.theme.panel.tab.c r3 = r1.k(r2.intValue());
        if (r3 == null) goto L40;
        UpgradeData r4 = this.b.Th().getChatThemeData();
        if (r4 == null) goto L14;
        Integer r5 = r4.cur_lv;
    L16:
        if (r5 != null) goto L18;
        int r6 = 0;
    L19:
        Integer r7 = r0.lv;
        if (r7 != null) goto L23;
    L35:
        Integer r8 = r0.lv;
        Intrinsics.checkNotNullExpressionValue(r8, "lv");
        int r9 = r8.intValue();
        Long r10 = r0.end_val;
        Intrinsics.checkNotNullExpressionValue(r10, "end_val");
        r3.t3(r9, r6, r10.longValue());
    L36:
        String r11 = r0.preview_url;
        Intrinsics.checkNotNullExpressionValue(r11, "preview_url");
        Integer r12 = r0.lv;
        Intrinsics.checkNotNullExpressionValue(r12, "lv");
        r3.r3(r11, r12.intValue(), (int) r0.end_val.longValue());
        return;
    L23:
        if (r7.intValue() != r6) goto L35;
        UpgradeData r13 = this.b.Th().getChatThemeData();
        if (r13 == null) goto L29;
        Long r14 = r13.cur_val;
        if (r14 == null) goto L29;
        int r15 = (int) r14.longValue();
    L30:
        int r16 = (int) r0.end_val.longValue();
        boolean r17 = true;
        if (this.v.size() > 1) goto L34;
        r17 = false;
    L34:
        Long r18 = r0.adder_time;
        Intrinsics.checkNotNullExpressionValue(r18, "adder_time");
        r3.s3(r15, r16, r17, r18.longValue());
    L29:
        r15 = 0;
        goto L30
    L18:
        Intrinsics.checkNotNullExpressionValue(r5, "themeService.data().chatThemeData?.cur_lv ?: 0");
        r6 = r5.intValue();
        goto L19
    L14:
        r5 = null;
        goto L16
    L40:
        return;
    L39:
        return;
    }

    public final void J0() {
        if (this.z == 1) goto L5;
        return;
    L5:
        if (this.A > 0) goto L7;
        return;
    L7:
        if (this.x >= this.u.size()) goto L18;
        ThemeInfo r0 = this.u.get(this.x).e();
        if (r0 == null) goto L14;
        com.yy.hiyo.channel.plugins.chat.theme.panel.tab.d r1 = this.t.j(this.A);
        if (r1 == null) goto L14;
        com.yy.hiyo.channel.plugins.chat.theme.panel.tab.e r2 = this.t;
        Integer r3 = r0.theme_id;
        Intrinsics.checkNotNullExpressionValue(r3, "theme_id");
        r1.y3(r2.i(r3.intValue(), this.b.Zh().h()));
    L14:
        Q1(false);
        return;
    }

    public final void S1(boolean r1, boolean r2, boolean r3, int r4, int r5) {
        this.y = r1;
        this.C = r5;
        if (r3 == false) goto L6;
        int r6 = 3;
    L9:
        this.z = r6;
        if (r6 != 2) goto L12;
        int r7 = this.b.fi();
        Q0(r7, r2);
        O1(this.b.Zh(), r7, r3);
        return;
    L12:
        if (r3 == false) goto L20;
        int r8 = this.b.bi();
        if (this.b.Th().isActPlaying(r8) == false) goto L16;
        N0();
    L17:
        O1(this.b.Zh(), r8, r3);
        if (r4 <= 0) goto L23;
        setCurrentTab(v0(r4));
        return;
    L23:
        return;
    L16:
        M0();
        goto L17
    L20:
        P0();
        O1(this.b.Zh(), 0, r3);
        return;
    L6:
        if (this.b.fi() <= 0) goto L8;
        r6 = 2;
        goto L9
    L8:
        r6 = 1;
        goto L9
    }

    public final void U1() {
        if (this.z != 1) goto L5;
        return;
    L5:
        this.z = 1;
        P0();
        P1(this, this.b.Zh(), 0, false, 4, null);
    }

    public final void Z1(long r4) {
        if (this.j.getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
    L10:
        this.j.setText(com.yy.hiyo.channel.plugins.chat.theme.k.a.a(r4));
        return;
    L8:
        if (r4 <= 0) goto L10;
        k.Y(this.k);
        k.Y(this.j);
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    public final void destroy() {
        this.B = true;
        this.t.c();
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        if (this.z != 2) goto L5;
        return;
    L5:
        if (this.B == true) goto L9;
        com.yy.hiyo.channel.plugins.chat.theme.panel.tab.e.m(this.t, null, 1, null);
        return;
    }

    public final void w0() {
        k.E(this.k);
        k.E(this.j);
    }
}
