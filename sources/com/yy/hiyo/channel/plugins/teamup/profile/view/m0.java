package com.yy.hiyo.channel.plugins.teamup.profile.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.google.android.flexbox.FlexboxLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.gc;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.q1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.a2;
import com.yy.hiyo.channel.base.bean.b2;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class m0 implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a t = null;

    @NotNull
    private final Context a;
    private boolean b;

    @Nullable
    private ITeamUpGameProfileService.e c;

    @Nullable
    private YYEditText d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYImageView g;

    @Nullable
    private YYConstraintLayout h;

    @Nullable
    private YYScrollView i;

    @Nullable
    private YYLinearLayout j;

    @Nullable
    private YYLinearLayout k;

    @Nullable
    private YYTextView l;

    @NotNull
    private final com.yy.base.event.kvo.helper.a m;
    private final int n;
    private final int o;

    @Nullable
    private View p;

    @Nullable
    private Dialog q;

    @NotNull
    private String r;

    @NotNull
    private InputFilter s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements TextWatcher {
        final /* synthetic */ a2 a;
        final /* synthetic */ m0 b;

        b(a2 r1, m0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r2) {
            this.a.f(kotlin.text.h.f1(String.valueOf(r2)).toString());
            m0.m(this.b);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    static {
        t = new a(null);
    }

    public m0(@NotNull Context r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = r3;
        this.m = new com.yy.base.event.kvo.helper.a(this);
        this.n = w0.d(10.0f);
        this.o = w0.d(20.0f);
        this.r = "";
        this.s = new d0();
    }

    private final YYTextView A(final FlexboxLayout r3, final List<b2> r4, final b2 r5) {
        YYTextView r0 = new YYTextView(this.a);
        R(r0, r5);
        r0.setOnClickListener(new f0(r5, r4, this, r3));
        return r0;
    }

    private static final void B(b2 r3, List r4, m0 r5, FlexboxLayout r6, View r7) {
        Intrinsics.checkNotNullParameter(r3, "$bean");
        Intrinsics.checkNotNullParameter(r4, "$list");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$parent");
        r3.f(!r3.a());
        if (r3.a() == false) goto L13;
        if (r3.c() == false) goto L13;
        Iterator r8 = r4.iterator();
    L8:
        if (r8.hasNext() == false) goto L13;
        b2 r1 = (b2) r8.next();
        if (Intrinsics.c(r1, r3) == true) goto L8;
        r1.f(false);
    L13:
        if (r3.a() == true) goto L15;
    L22:
        r5.Z(r6, r4);
        r5.z();
        return;
    L15:
        if (r3.c() == true) goto L22;
        Iterator r9 = r4.iterator();
    L18:
        if (r9.hasNext() == false) goto L22;
        b2 r10 = (b2) r9.next();
        if (r10.c() == false) goto L18;
        r10.f(false);
        goto L18
    }

    private final YYTextView C(final FlexboxLayout r3, final List<b2> r4, final b2 r5) {
        YYTextView r0 = new YYTextView(this.a);
        R(r0, r5);
        r0.setOnClickListener(new e0(r5, r4, this, r3));
        return r0;
    }

    private static final void D(b2 r2, List r3, m0 r4, FlexboxLayout r5, View r6) {
        Intrinsics.checkNotNullParameter(r2, "$bean");
        Intrinsics.checkNotNullParameter(r3, "$list");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$parent");
        r6.requestFocus();
        r2.f(!r2.a());
        Iterator r7 = r3.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        b2 r0 = (b2) r7.next();
        if (Intrinsics.c(r0, r2) == true) goto L4;
        r0.f(false);
        goto L4
    L8:
        r4.a0(r5, r3);
        r4.z();
    }

    private final List<a2> E(String r2) {
        return ((m1) ServiceManagerProxy.getService(m1.class)).a().getMatchConfigMap().get(r2);
    }

    private final String F(String r4) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        String r1 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L7;
        GameInfo r5 = r2.getGameInfoByGid(r4);
    L8:
        if (r5 == null) goto L10;
        r1 = r5.getGname();
    L10:
        if (r1 != null) goto L13;
        return "";
    L13:
        return r1;
    L7:
        r5 = null;
        goto L8
    }

    private final void G(View r3) {
        if (r3 == null) goto L4;
        r3.requestFocus();
        com.yy.base.utils.a0.b(r3.getContext(), r3);
    L4:
        if (r3 != null) goto L11;
        Context r4 = this.a;
        if ((r4 instanceof Activity) == false) goto L12;
        Intrinsics.f(r4, "null cannot be cast to non-null type android.app.Activity");
        if (((Activity) r4).getCurrentFocus() != null) goto L13;
        View r5 = new View(this.a);
        q1.i(this.a).hideSoftInputFromWindow(r5.getWindowToken(), 0);
        return;
    L13:
        return;
    L12:
        return;
    }

    private final void H(final Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        View r1 = r0.getDecorView();
    L6:
        if (r1 == null) goto L9;
        r1.setSystemUiVisibility(2050);
    L9:
        Window r2 = r3.getWindow();
        if (r2 == null) goto L15;
        View r4 = r2.getDecorView();
        if (r4 == null) goto L16;
        r4.setOnSystemUiVisibilityChangeListener(new c0(r3));
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void I(Dialog r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Window r2 = r0.getWindow();
        if (r2 == null) goto L5;
        View r3 = r2.getDecorView();
    L6:
        if (r3 == null) goto L10;
        r3.setSystemUiVisibility(4354);
        return;
    L10:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void J() {
        com.yy.base.logger.m.l("TeamUpMatchDialog", "hidePanel", new Object[0]);
        Y();
        G(null);
    }

    private static final void K(m0 r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.J();
    }

    private final void L() {
        com.yy.base.logger.m.l("TeamUpMatchDialog", "initData", new Object[0]);
        YYImageView r0 = this.g;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new h0(this));
    L5:
        YYTextView r1 = this.l;
        if (r1 == null) goto L8;
        r1.setOnClickListener(new i0(this));
    L8:
        YYConstraintLayout r2 = this.h;
        if (r2 == null) goto L11;
        r2.setOnClickListener(new j0(this));
    L11:
        YYScrollView r3 = this.i;
        if (r3 == null) goto L14;
        r3.setOnClickListener(new k0(this));
    L14:
        YYLinearLayout r4 = this.j;
        if (r4 == null) goto L18;
        r4.setOnClickListener(new l0(this));
        return;
    }

    private static final void M(m0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.G(r2);
    }

    private static final void N(m0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.q;
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    private static final void O(m0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d0();
    }

    private static final void P(m0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.G(r2);
    }

    private static final void Q(m0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.G(r2);
    }

    private final void R(YYTextView r5, b2 r6) {
        if (r6.a() == false) goto L5;
        r5.setBackgroundDrawable(x0.e(R.drawable.bg_teamup_text_match_select));
        r5.setTextColor(com.yy.base.utils.i.e("#FFC102"));
        Typeface r0 = Typeface.DEFAULT_BOLD;
    L6:
        r5.setTypeface(r0);
        r5.setTextSize(14.0f);
        r5.setPadding(CommonExtensionsKt.d(14).intValue(), CommonExtensionsKt.d(9).intValue(), CommonExtensionsKt.d(14).intValue(), CommonExtensionsKt.d(9).intValue());
        if (TextUtils.isEmpty(r6.d()) == false) goto L9;
        CharSequence r7 = r6.e();
    L10:
        r5.setText(r7);
        ViewGroup.MarginLayoutParams r8 = new ViewGroup.MarginLayoutParams(-2, -2);
        r8.setMarginEnd(CommonExtensionsKt.d(5).intValue());
        r8.bottomMargin = CommonExtensionsKt.d(10).intValue();
        r5.setLayoutParams(r8);
        return;
    L9:
        r7 = r6.d();
        goto L10
    L5:
        r5.setBackgroundDrawable(x0.e(R.drawable.bg_teamup_text_match_unselect));
        r5.setTextColor(com.yy.base.utils.i.e("#333333"));
        r0 = Typeface.DEFAULT;
        goto L6
    }

    private final void S() {
        com.yy.base.logger.m.l("TeamUpMatchDialog", "initView", new Object[0]);
        View r0 = this.p;
        YYTextView r1 = null;
        if (r0 == null) goto L5;
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.teamup_panel_title);
    L6:
        this.f = r2;
        View r3 = this.p;
        if (r3 == null) goto L9;
        YYImageView r4 = (YYImageView) r3.findViewById(R.id.iv_colsed);
    L10:
        this.g = r4;
        View r5 = this.p;
        if (r5 == null) goto L13;
        YYConstraintLayout r6 = (YYConstraintLayout) r5.findViewById(R.id.panel_bg);
    L14:
        this.h = r6;
        View r7 = this.p;
        if (r7 == null) goto L17;
        YYScrollView r8 = (YYScrollView) r7.findViewById(R.id.scroll_bg);
    L18:
        this.i = r8;
        View r9 = this.p;
        if (r9 == null) goto L21;
        YYLinearLayout r10 = (YYLinearLayout) r9.findViewById(R.id.scrollll_bg);
    L22:
        this.j = r10;
        View r11 = this.p;
        if (r11 == null) goto L25;
        YYLinearLayout r12 = (YYLinearLayout) r11.findViewById(R.id.type_view_container);
    L26:
        this.k = r12;
        View r13 = this.p;
        if (r13 == null) goto L29;
        r1 = (YYTextView) r13.findViewById(R.id.btn_confirm);
    L29:
        this.l = r1;
        return;
    L25:
        r12 = null;
        goto L26
    L21:
        r10 = null;
        goto L22
    L17:
        r8 = null;
        goto L18
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private final void T(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 80;
        r1.width = -1;
        Window r2 = r3.getWindow();
        Intrinsics.e(r2);
        r2.setAttributes(r1);
    L8:
        Window r4 = r3.getWindow();
        if (r4 == null) goto L11;
        r4.clearFlags(131072);
    L11:
        Window r5 = r3.getWindow();
        if (r5 == null) goto L15;
        r5.setSoftInputMode(4);
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final CharSequence U(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        if (r0.toString().contentEquals("\n") == false) goto L5;
        return "";
    L5:
        return null;
    }

    private final void V(View r2) {
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
        if ((r3 instanceof LinearLayout.LayoutParams) == false) goto L6;
        int r0 = this.n;
        ((LinearLayout.LayoutParams) r3).bottomMargin = r0;
        return;
    }

    private final void W(View r2) {
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
        if ((r3 instanceof LinearLayout.LayoutParams) == false) goto L6;
        int r0 = this.o;
        ((LinearLayout.LayoutParams) r3).bottomMargin = r0;
        return;
    }

    private final void Y() {
        com.yy.base.logger.m.l("TeamUpMatchDialog", "unBindObserver", new Object[0]);
        this.m.a();
    }

    private final void Z(FlexboxLayout r3, List<b2> r4) {
        r3.removeAllViews();
        Iterator<T> r0 = r4.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r3.addView(A(r3, r4, (b2) r0.next()));
        goto L4
    }

    public static /* synthetic */ CharSequence a(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        return U(r0, r1, r2, r3, r4, r5);
    }

    private final void a0(FlexboxLayout r3, List<b2> r4) {
        r3.removeAllViews();
        Iterator<T> r0 = r4.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r3.addView(C(r3, r4, (b2) r0.next()));
        goto L4
    }

    public static /* synthetic */ void b(b2 r0, List r1, m0 r2, FlexboxLayout r3, View r4) {
        B(r0, r1, r2, r3, r4);
    }

    private final void b0(boolean r1) {
    }

    public static /* synthetic */ void c(Dialog r0, int r1) {
        I(r0, r1);
    }

    private final void c0(String r5) {
        boolean r1 = false;
        com.yy.base.logger.m.l("TeamUpMatchDialog", "updateData gid:" + r5, new Object[0]);
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        YYTextView r0 = this.f;
        if (r0 == null) goto L9;
        r0.setText(F(r5));
    L9:
        List<a2> r2 = E(r5);
        YYLinearLayout r3 = this.k;
        if (r3 == null) goto L12;
        r3.removeAllViews();
    L12:
        t(r5);
        if (r2 != null) goto L15;
    L16:
        r1 = true;
    L17:
        if (r1 == true) goto L40;
        Iterator<T> r6 = r2.iterator();
    L20:
        if (r6.hasNext() == false) goto L58;
        a2 r4 = (a2) r6.next();
        String r7 = r4.e();
        int r8 = r7.hashCode();
        if (r8 != 3556653) goto L24;
        if (r7.equals("text") == false) goto L20;
        n(r4);
        goto L20
    L24:
        if (r8 != 1191572447) goto L26;
        if (r7.equals("selector") == false) goto L20;
        x(r4);
        goto L20
    L26:
        if (r8 != 1651384357) goto L20;
        if (r7.equals("multi_selector") == false) goto L20;
        r(r4);
        goto L20
    L58:
        return;
    L40:
        return;
    L15:
        if (r2.isEmpty() == false) goto L17;
        goto L16
    }

    public static /* synthetic */ void d(String r0, m0 r1, View r2) {
        v(r0, r1, r2);
    }

    private final void d0() {
        Dialog r0 = this.q;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        YYEditText r1 = this.d;
        if (r1 == null) goto L10;
        Editable r2 = r1.getText();
        if (r2 == null) goto L10;
        String r3 = r2.toString();
    L11:
        ITeamUpGameProfileService.e r4 = this.c;
        if (r4 == null) goto L15;
        r4.a(this.b, r3, this.r);
        return;
    L15:
        return;
    L10:
        r3 = null;
        goto L11
    }

    public static /* synthetic */ void e(m0 r0, View r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void f(b2 r0, List r1, m0 r2, FlexboxLayout r3, View r4) {
        D(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void g(m0 r0, DialogInterface r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void h(m0 r0, View r1) {
        N(r0, r1);
    }

    public static /* synthetic */ void i(m0 r0, View r1) {
        M(r0, r1);
    }

    public static /* synthetic */ void j(m0 r0, View r1) {
        Q(r0, r1);
    }

    public static /* synthetic */ void k(m0 r0, View r1) {
        P(r0, r1);
    }

    public static /* synthetic */ void l(m0 r0, View r1) {
        O(r0, r1);
    }

    public static final /* synthetic */ void m(m0 r0) {
        r0.z();
    }

    private final void n(a2 r4) {
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.team_up_match_edit_text_layout, null);
        if ((r0 instanceof YYEditText) == false) goto L13;
        YYEditText r1 = (YYEditText) r0;
        if (TextUtils.isEmpty(r4.d()) == false) goto L7;
        String r2 = r4.c();
    L8:
        r1.setHint(r2);
        r1.setText(r4.a());
        YYLinearLayout r3 = this.k;
        if (r3 == null) goto L11;
        r3.addView(r0);
    L11:
        W(r0);
        r1.addTextChangedListener(new b(r4, this));
        return;
    L7:
        r2 = r4.d();
        goto L8
    }

    private final FlexboxLayout o() {
        FlexboxLayout r0 = new FlexboxLayout(this.a);
        r0.setFlexDirection(0);
        r0.setJustifyContent(0);
        r0.setFlexWrap(1);
        YYLinearLayout r1 = this.k;
        if (r1 == null) goto L5;
        r1.addView(r0, -1, -2);
    L5:
        V(r0);
        r0.setOnClickListener(new a0(this));
        return r0;
    }

    private static final void p(m0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.G(r2);
    }

    private final void q(YYTextView r3) {
        if (r3 == null) goto L5;
        com.yy.weight.e.b(r3, x0.e(R.drawable.teamup_match_panel_title_left_icon), null, null, null);
        r3.setCompoundDrawablePadding(w0.d(6.0f));
        return;
    }

    private final void r(a2 r3) {
        if (r3.b().isEmpty() == false) goto L5;
        return;
    L5:
        w(r3.c(), r3.d());
        Z(o(), r3.b());
    }

    private final void s() {
        YYTextView r0 = new YYTextView(this.a);
        r0.setText(x0.k(R.string.team_up_match_dialog_room_title));
        r0.setTextSize(12.0f);
        r0.setTextColor(com.yy.base.utils.i.e("#999999"));
        q(r0);
        YYLinearLayout r1 = this.k;
        if (r1 == null) goto L5;
        r1.addView(r0, -1, -2);
    L5:
        W(r0);
    }

    private final void t(String r1) {
        s();
        u(r1);
    }

    private final void u(final String r7) {
        String r2 = null;
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.layout_team_up_match_edit_title, null);
        YYLinearLayout r1 = this.k;
        if (r1 == null) goto L5;
        r1.addView(r0, -1, -2);
    L5:
        this.d = (YYEditText) r0.findViewById(R.id.editRoomTitle);
        com.yy.hiyo.channel.base.l r3 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r3 == null) goto L16;
        com.yy.hiyo.channel.base.service.j r4 = r3.T0();
        if (r4 == null) goto L16;
        com.yy.hiyo.channel.base.service.y r5 = r4.x();
        if (r5 == null) goto L16;
        ChannelDetailInfo r6 = r5.a1();
        if (r6 == null) goto L16;
        ChannelInfo r8 = r6.baseInfo;
        if (r8 == null) goto L16;
        r2 = r8.name;
    L16:
        if (r2 != null) goto L18;
        r2 = "";
    L18:
        YYEditText r9 = this.d;
        if (r9 == null) goto L21;
        r9.setText(r2);
    L21:
        YYEditText r10 = this.d;
        if (r10 == null) goto L25;
        r10.setFilters(new InputFilter[]{new InputFilter.LengthFilter(30), this.s});
    L25:
        ((RecycleImageView) r0.findViewById(R.id.freshTitleBtn)).setOnClickListener(new g0(r7, this));
        Intrinsics.checkNotNullExpressionValue(r0, "editContainer");
        W(r0);
    }

    private static final void v(String r2, m0 r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "$gid");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("TeamUpMatchDialog", "freshBtn click", new Object[0]);
        String r5 = gc.b.a(r2);
        YYEditText r6 = r3.d;
        if (r6 == null) goto L6;
        r6.setText(r5);
        return;
    }

    private final void w(String r3, String r4) {
        YYTextView r0 = new YYTextView(this.a);
        if (TextUtils.isEmpty(r4) == true) goto L6;
        r3 = r4;
    L6:
        r0.setText(r3);
        r0.setTextSize(12.0f);
        r0.setTextColor(com.yy.base.utils.i.e("#999999"));
        q(r0);
        YYLinearLayout r5 = this.k;
        if (r5 == null) goto L9;
        r5.addView(r0, -1, -2);
    L9:
        W(r0);
    }

    private final void x(a2 r3) {
        if (r3.b().isEmpty() == false) goto L5;
        return;
    L5:
        w(r3.c(), r3.d());
        a0(o(), r3.b());
    }

    private final void y() {
        com.yy.base.logger.m.l("TeamUpMatchDialog", "bindObserver", new Object[0]);
        this.m.d(((m1) ServiceManagerProxy.getService(m1.class)).a());
    }

    private final void z() {
        List<a2> r0 = E(this.r);
        if (r0 == null) goto L44;
        Iterator<T> r3 = r0.iterator();
    L6:
        if (r3.hasNext() == false) goto L44;
        a2 r4 = (a2) r3.next();
        String r5 = r4.e();
        int r6 = r5.hashCode();
        if (r6 != 3556653) goto L10;
        if (r5.equals("text") == false) goto L6;
        if (TextUtils.isEmpty(r4.a()) == false) goto L6;
        b0(false);
        return;
    L10:
        if (r6 != 1191572447) goto L12;
        if (r5.equals("selector") == false) goto L6;
    L20:
        List<b2> r7 = r4.b();
        if (r7 != null) goto L23;
    L26:
        boolean r8 = true;
    L27:
        if (r8 == true) goto L6;
        Iterator<T> r9 = r4.b().iterator();
        boolean r10 = false;
    L30:
        if (r9.hasNext() == false) goto L34;
        if (((b2) r9.next()).a() == false) goto L30;
        r10 = true;
        goto L30
    L34:
        if (r10 == true) goto L6;
        b0(false);
        return;
    L23:
        if (r7.isEmpty() == true) goto L26;
        r8 = false;
        goto L27
    L12:
        if (r6 != 1651384357) goto L6;
        if (r5.equals("multi_selector") == true) goto L20;
    L44:
        if (r0 != null) goto L46;
    L49:
        boolean r1 = true;
    L50:
        if (r1 == false) goto L52;
        b0(false);
        return;
    L52:
        b0(true);
        return;
    L46:
        if (r0.isEmpty() == true) goto L49;
        r1 = false;
        goto L50
    }

    public final void X(@NotNull String r4, boolean r5, @Nullable ITeamUpGameProfileService.e r6) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        com.yy.base.logger.m.l("TeamUpMatchDialog", "showPanel gid:" + r4, new Object[0]);
        this.b = r5;
        this.c = r6;
        if (this.q == null) goto L5;
        this.r = r4;
        L();
        y();
        c0(r4);
        z();
    L5:
        Dialog r7 = this.q;
        if (r7 == null) goto L9;
        r7.show();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.M0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        this.q = r4;
        if (r4 == null) goto L6;
        T(r4);
        View r0 = LayoutInflater.from(r4.getContext()).inflate(R.layout.layout_teamup_match_dialog, null);
        this.p = r0;
        Intrinsics.e(r0);
        r4.setContentView(r0);
        S();
        r4.setOnDismissListener(new b0(this));
        H(r4);
        return;
    }
}
