package com.yy.hiyo.newhome.homgdialog.ad;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.k1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.hiyo.newhome.v5.HomeData;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.NaviItemV5;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.RelativePos;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import kotlinx.coroutines.g0;
import net.ihago.money.api.adsleaderboard.GetEntryAndScoreTipsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class HomeAdRankService implements com.hgrouter.service.b, t {

    @NotNull
    public static final a m = null;

    @Nullable
    private RecycleImageView a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;
    private boolean d;

    @Nullable
    private GetEntryAndScoreTipsRes f;

    @NotNull
    private HomeNaviType g;

    @NotNull
    private String h;
    private boolean i;

    @Nullable
    private com.yy.hiyo.newhome.v5.dialog.b j;

    @Nullable
    private com.yy.weight.bubble.g k;

    @NotNull
    private final kotlin.j l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[HomeNaviType.values().length];
            r0[HomeNaviType.CHANNEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    public static final class c implements com.yy.hiyo.newhome.v5.dialog.b {
        final /* synthetic */ com.yy.hiyo.newhome.v5.dialog.a a;
        final /* synthetic */ Function0<Unit> b;
        final /* synthetic */ HomeAdRankService c;

        c(com.yy.hiyo.newhome.v5.dialog.a r1, Function0<Unit> r2, HomeAdRankService r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.newhome.v5.dialog.b
        public void dismiss() {
            HomeAdRankService.n(this.c, null);
        }

        @Override // com.yy.hiyo.newhome.v5.dialog.b
        @NotNull
        public com.yy.hiyo.newhome.v5.dialog.a getPriority() {
            return this.a;
        }

        @Override // com.yy.hiyo.newhome.v5.dialog.b
        public void show() {
            this.b.invoke();
        }
    }

    static {
        m = new a(null);
    }

    private final void A(View r4, Function1<? super View, ? extends Pair<? extends View, ? extends BubbleStyle>> r5) {
        com.yy.weight.bubble.g r0 = this.k;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        Pair<? extends View, ? extends BubbleStyle> r6 = r5.invoke(r4);
        com.yy.weight.bubble.g r7 = new com.yy.weight.bubble.g(r6.getFirst(), r6.getSecond());
        r7.k(6000);
        r7.setOnDismissListener(new i(this));
        this.k = r7;
        return;
    L5:
        if (r0.isShowing() != true) goto L7;
        goto L7
    }

    private static final void C(HomeAdRankService r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.k = null;
        com.yy.hiyo.newhome.v5.dialog.c.a.a((com.yy.hiyo.newhome.v5.dialog.c) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.dialog.c.class), r4.j, false, 2, null);
    }

    private final void D() {
        long r0 = com.yy.appbase.account.b.n();
        if (r0 > 0) goto L5;
    L9:
        com.yy.base.logger.m.l("HomeAdRankService", "uid = " + r0 + ", isRequesting = " + this.d + ", return", new Object[0]);
        return;
    L5:
        if (this.d == true) goto L9;
        this.d = true;
        kotlinx.coroutines.g.d(z(), null, null, new HomeAdRankService$loadAdRankEntryInfo$1(this, null), 3, null);
    }

    private final void E() {
        if (this.g == HomeNaviType.CHANNEL) goto L5;
        return;
    L5:
        RecycleImageView r0 = this.a;
        boolean r1 = true;
        if (r0 != null) goto L8;
    L13:
        r1 = false;
    L14:
        if (r1 == false) goto L16;
        R("ad_ranking_show");
    L16:
        u.Z(y());
        u.X(y(), 1000);
        return;
    L8:
        if (r0.getVisibility() != 0) goto L10;
        boolean r2 = true;
    L11:
        if (r2 != true) goto L13;
    L10:
        r2 = false;
        goto L11
    }

    private final Pair<View, BubbleStyle> H(View r4) {
        Context r5 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "anchor.context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.newhome.databinding.d r6 = com.yy.hiyo.newhome.databinding.d.c(r1);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(anchor.co…lineTipsBinding::inflate)");
        return o.a(r6.b(), r6.b());
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.newhome.databinding.d.c(r7);
        goto L7
    }

    private final Pair<View, BubbleStyle> J(View r11) {
        Context r12 = r11.getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "anchor.context");
        LayoutInflater r1 = LayoutInflater.from(r12);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.newhome.databinding.e r13 = com.yy.hiyo.newhome.databinding.e.c(r1);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(anchor.co…coreTipsBinding::inflate)");
        Object[] r2 = new Object[1];
        GetEntryAndScoreTipsRes r3 = this.f;
        if (r3 == null) goto L10;
        Long r4 = r3.last_week_score;
    L11:
        if (r4 != null) goto L13;
        long r5 = 0;
    L14:
        r2[0] = Long.valueOf(r5);
        String r0 = x0.l(R.string.tips_rank_week_score, r2);
        Intrinsics.checkNotNullExpressionValue(r0, "str");
        int r6 = kotlin.text.h.h0(r0, "{icon}", 0, false, 6, null);
        Drawable r7 = x0.e(R.drawable.ic_rank_online_tips);
        float r8 = 16;
        r7.setBounds(0, 0, w0.d(r8), w0.d(r8));
        k1.a r9 = new k1.a(r7);
        SpannableString r10 = new SpannableString(r0);
        r10.setSpan(r9, r6, r6 + 6, 18);
        r13.b().setText(r10);
        return o.a(r13.b(), r13.b());
    L13:
        r5 = r4.longValue();
        goto L14
    L10:
        r4 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r12, e);
        LayoutInflater r14 = LayoutInflater.from(r12);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r13 = com.yy.hiyo.newhome.databinding.e.c(r14);
        goto L7
    }

    private final void K(final View r4, Function1<? super View, ? extends Pair<? extends View, ? extends BubbleStyle>> r5, final Function0<Unit> r6) {
        A(r4, r5);
        final com.yy.weight.bubble.g r7 = this.k;
        if (r7 == null) goto L6;
        com.yy.base.logger.m.l("HomeAdRankService", "show bubble", new Object[0]);
        r4.post(new h(r7, r4, this, r6));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void N(HomeAdRankService r0, View r1, Function1 r2, Function0 r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.K(r1, r2, r3);
    }

    private static final void O(com.yy.weight.bubble.g r3, View r4, HomeAdRankService r5, Function0 r6) {
        Intrinsics.checkNotNullParameter(r3, "$it");
        Intrinsics.checkNotNullParameter(r4, "$anchor");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        r3.s(r4, new RelativePos(0, 2), 0, 0);
        r5.i = true;
        if (r6 == null) goto L6;
        r6.invoke();
        return;
    }

    private final void R(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o();
        if (r0 == null) goto L6;
        r0.d("20028437");
        r0.e(r3);
        com.yy.appbase.extensions.e.b(r0);
        return;
    }

    private final void S(GetEntryAndScoreTipsRes r5) {
        this.f = r5;
        RecycleImageView r0 = this.a;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r5 == null) goto L8;
        boolean r2 = Intrinsics.c(r5.visible_entry, Boolean.TRUE);
    L9:
        if (r2 == true) goto L16;
        r0.setVisibility(8);
        StringBuilder r1 = new StringBuilder();
        r1.append("visibleEntry = ");
        if (r5 == null) goto L13;
        Boolean r6 = r5.visible_entry;
    L14:
        r1.append(r6);
        r1.append(", return");
        com.yy.base.logger.m.l("HomeAdRankService", r1.toString(), new Object[0]);
        return;
    L13:
        r6 = null;
        goto L14
    L16:
        r0.setVisibility(0);
        E();
        return;
    L8:
        r2 = false;
        goto L9
    }

    private final void T() {
        if (com.yy.appbase.account.a.a().getBoolean("key_bubble_rank_online_tips_show", false) == false) goto L6;
        com.yy.base.logger.m.l("HomeAdRankService", "had show rank online tips", new Object[0]);
        W();
        return;
    L6:
        final RecycleImageView r0 = this.a;
        if (r0 != null) goto L10;
        return;
    L10:
        if (t(r0) == true) goto L12;
        return;
    L12:
        u(com.yy.hiyo.newhome.v5.dialog.a.C2204a.b, new HomeAdRankService$tryShowRankOnlineTips$1(this, r0));
    }

    private final void W() {
        final RecycleImageView r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        GetEntryAndScoreTipsRes r1 = this.f;
        if (r1 != null) goto L9;
        return;
    L9:
        if (t(r0) == true) goto L12;
        return;
    L12:
        if (Intrinsics.c(r1.has_score_tips, Boolean.TRUE) == true) goto L15;
        com.yy.base.logger.m.l("HomeAdRankService", "no score tips, return", new Object[0]);
        return;
    L15:
        u(com.yy.hiyo.newhome.v5.dialog.a.b.b, new HomeAdRankService$tryShowRankScoreTips$1(this, r0));
    }

    private final void Xq() {
        this.f = null;
        RecycleImageView r0 = this.a;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        v();
    }

    public static /* synthetic */ void b(com.yy.weight.bubble.g r0, View r1, HomeAdRankService r2, Function0 r3) {
        O(r0, r1, r2, r3);
    }

    public static /* synthetic */ void c(HomeAdRankService r0) {
        C(r0);
    }

    public static final /* synthetic */ GetEntryAndScoreTipsRes d(HomeAdRankService r0) {
        return r0.f;
    }

    public static final /* synthetic */ net.ihago.money.api.adsleaderboard.a e(HomeAdRankService r0) {
        return r0.x();
    }

    public static final /* synthetic */ Pair f(HomeAdRankService r0, View r1) {
        return r0.H(r1);
    }

    public static final /* synthetic */ Pair h(HomeAdRankService r0, View r1) {
        return r0.J(r1);
    }

    public static final /* synthetic */ void i(HomeAdRankService r0, View r1, Function1 r2, Function0 r3) {
        r0.K(r1, r2, r3);
    }

    public static final /* synthetic */ void l(HomeAdRankService r0, String r1) {
        r0.R(r1);
    }

    public static final /* synthetic */ void n(HomeAdRankService r0, com.yy.hiyo.newhome.v5.dialog.b r1) {
        r0.j = r1;
    }

    @KvoMethodAnnotation(name = "selectedItem", sourceClass = HomeData.class, thread = 1)
    private final void onTabSelected(com.yy.base.event.kvo.b r2) {
        NaviItemV5 r3 = (NaviItemV5) r2.o();
        if (r3 == null) goto L12;
        HomeNaviType r4 = r3.getType();
        if (r4 == null) goto L14;
        this.g = r4;
        u.Z(y());
        HomeNaviType r5 = this.g;
        if (b.a[r5.ordinal()] != 1) goto L10;
        E();
        return;
    L10:
        v();
        return;
    L14:
        return;
    }

    public static final /* synthetic */ void p(HomeAdRankService r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void q(HomeAdRankService r0, GetEntryAndScoreTipsRes r1) {
        r0.S(r1);
    }

    public static final /* synthetic */ void s(HomeAdRankService r0) {
        r0.T();
    }

    private final boolean t(View r6) {
        Object r0 = v.r().i(com.yy.framework.core.d.IS_SHOW_MESSAGE_TOAST);
        if ((r0 instanceof Boolean) == false) goto L5;
        Boolean r1 = (Boolean) r0;
    L6:
        Boolean r2 = Boolean.TRUE;
        if (Intrinsics.c(r1, r2) == false) goto L11;
        com.yy.base.logger.m.l("HomeAdRankService", "isShowBubble return! message toast is showing", new Object[0]);
        return false;
    L11:
        if (Intrinsics.c(this.h, "HomePageNew") == true) goto L13;
    L42:
        com.yy.base.logger.m.l("HomeAdRankService", "not at channel tab, do not show rank tips", new Object[0]);
        return false;
    L13:
        if (this.g != HomeNaviType.CHANNEL) goto L42;
        if (r6.getVisibility() != 0) goto L18;
        boolean r7 = true;
    L19:
        if (r7 == false) goto L40;
        GetEntryAndScoreTipsRes r8 = this.f;
        if (r8 == null) goto L23;
        boolean r9 = Intrinsics.c(r8.visible_entry, r2);
    L24:
        if (r9 == false) goto L40;
        com.yy.weight.bubble.g r10 = this.k;
        if (r10 != null) goto L29;
    L31:
        boolean r11 = false;
    L32:
        if (r11 == false) goto L36;
        com.yy.base.logger.m.l("HomeAdRankService", "bubble is showing, do not show rank tips", new Object[0]);
        return false;
    L36:
        if (this.i == false) goto L39;
        com.yy.base.logger.m.l("HomeAdRankService", "had show tips", new Object[0]);
        return false;
    L39:
        return true;
    L29:
        if (r10.isShowing() != true) goto L31;
        r11 = true;
        goto L32
    L23:
        r9 = false;
    L40:
        com.yy.base.logger.m.l("HomeAdRankService", "ranking entry is not visible, do not show rank tips", new Object[0]);
        return false;
    L18:
        r7 = false;
        goto L19
    L5:
        r1 = null;
        goto L6
    }

    private final void u(com.yy.hiyo.newhome.v5.dialog.a r2, Function0<Unit> r3) {
        this.j = new c(r2, r3, this);
        ((com.yy.hiyo.newhome.v5.dialog.c) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.dialog.c.class)).xA(this.j);
    }

    private final void v() {
        u.Z(y());
        com.yy.weight.bubble.g r0 = this.k;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    private final net.ihago.money.api.adsleaderboard.a x() {
        return (net.ihago.money.api.adsleaderboard.a) this.c.getValue();
    }

    private final Runnable y() {
        return (Runnable) this.l.getValue();
    }

    private final g0 z() {
        return (g0) this.b.getValue();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        if (r5 == null) goto L4;
        Integer r0 = Integer.valueOf(r5.a);
    L5:
        int r1 = com.yy.framework.core.e.i;
        boolean r2 = true;
        if (r0 != null) goto L9;
    L11:
        int r3 = com.yy.framework.core.e.s;
        if (r0 != null) goto L15;
    L17:
        r2 = false;
    L18:
        if (r2 == true) goto L20;
        Xq();
        v();
        return;
    L20:
        if (r5.a != com.yy.framework.core.e.s) goto L22;
        Xq();
    L22:
        D();
        return;
    L15:
        if (r0.intValue() != r3) goto L17;
    L9:
        if (r0.intValue() != r1) goto L11;
    L4:
        r0 = null;
        goto L5
    }
}
