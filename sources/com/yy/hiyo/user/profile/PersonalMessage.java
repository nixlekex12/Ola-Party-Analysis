package com.yy.hiyo.user.profile;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.flexbox.FlexLine;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.user.profile.adapter.ProfileLabelAdapter;
import com.yy.hiyo.user.profile.widget.MaxLineFlexboxLayoutManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.uinfo.api.uinfo.SetLabelRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PersonalMessage extends YYLinearLayout {

    @Nullable
    private ProfileLabelAdapter a;

    @NotNull
    private final ArrayList<ProfileLabel> b;

    @Nullable
    private Long c;

    @NotNull
    private final androidx.lifecycle.t<Boolean> d;
    private int f;

    @Nullable
    private MaxLineFlexboxLayoutManager g;
    private final int h;

    @NotNull
    private ArrayList<ProfileLabel> i;

    @NotNull
    private ArrayList<ProfileLabel> j;

    @Nullable
    private com.yy.hiyo.user.profile.widget.j k;
    private boolean l;

    @NotNull
    private final com.yy.hiyo.user.databinding.i m;

    @NotNull
    private final List<View> n;

    @NotNull
    private final List<View> o;

    @NotNull
    private final List<View> p;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            if (com.yy.base.utils.e0.i() == false) goto L5;
            r2.left = CommonExtensionsKt.d(6).intValue();
        L6:
            r2.top = CommonExtensionsKt.d(10).intValue();
            return;
        L5:
            r2.right = CommonExtensionsKt.d(6).intValue();
            goto L6
        }
    }

    public static final class b implements com.yy.hiyo.user.profile.label.i.a {
        final /* synthetic */ PersonalMessage a;
        final /* synthetic */ long b;
        final /* synthetic */ List<Integer> c;

        b(PersonalMessage r1, long r2, List<Integer> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        public static /* synthetic */ void b(PersonalMessage r0) {
            c(r0);
        }

        private static final void c(PersonalMessage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            MaxLineFlexboxLayoutManager r0 = PersonalMessage.X(r1);
            if (r0 == null) goto L5;
            r0.requestLayout();
        L5:
            r1.l0();
        }

        @Override // com.yy.hiyo.user.profile.label.i.a
        public void a(@NotNull List<? extends ProfileLabel> r6, @Nullable Map<String, Integer> r7) {
            Intrinsics.checkNotNullParameter(r6, "dataList");
            PersonalMessage.V(this.a).clear();
            PersonalMessage.V(this.a).addAll(r6);
            if (com.yy.appbase.account.b.n() == this.b) goto L5;
        L12:
            PersonalMessage.U(this.a, this.b);
            ProfileLabelAdapter r8 = PersonalMessage.Y(this.a);
            if (r8 == null) goto L15;
            r8.setNewData(PersonalMessage.V(this.a));
        L15:
            final PersonalMessage r9 = this.a;
            r9.postDelayed(new d1(r9), 200);
            PersonalMessage.b0(this.a, r6, this.b);
            k2.f("lacle_show");
            return;
        L5:
            if ((!r6.isEmpty()) == false) goto L12;
            com.yy.hiyo.user.base.a r0 = (com.yy.hiyo.user.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.user.base.a.class);
            if (r0 == null) goto L9;
            r0.Ig(r6);
        L9:
            com.yy.hiyo.user.base.a r10 = (com.yy.hiyo.user.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.user.base.a.class);
            if (r10 == null) goto L12;
            List<Integer> r1 = this.c;
            Intrinsics.checkNotNullExpressionValue(r1, "listLabel");
            r10.P6(r1);
            goto L12
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<SetLabelRes> {
        final /* synthetic */ PersonalMessage g;

        c(PersonalMessage r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            ToastUtils.l(this.g.getContext(), R.string.login_save_profile_error);
        }
    }

    public PersonalMessage(@NotNull Context r6, @NotNull AttributeSet r7) {
        Intrinsics.checkNotNullParameter(r6, "mContext");
        Intrinsics.checkNotNullParameter(r7, "attr");
        super(r6, r7);
        this.b = new ArrayList();
        this.d = new androidx.lifecycle.t();
        this.h = 2;
        this.i = new ArrayList();
        this.j = new ArrayList();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r3 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.user.databinding.i r9 = com.yy.hiyo.user.databinding.i.c(r3, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…essageV2Binding::inflate)");
        this.m = r9;
        this.n = new ArrayList();
        ProfileLabelAdapter r0 = new ProfileLabelAdapter(this.b);
        this.a = r0;
        r9.r.setAdapter(r0);
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        MaxLineFlexboxLayoutManager r1 = new MaxLineFlexboxLayoutManager(r4);
        this.g = r1;
        r9.r.setLayoutManager(r1);
        r9.r.setNestedScrollingEnabled(false);
        r9.r.addItemDecoration(new a());
        r9.t.setOnClickListener(new r0(this));
        r9.u.setOnClickListener(new u0(this));
        ProfileLabelAdapter r2 = this.a;
        if (r2 == null) goto L10;
        r2.setOnItemClickListener(new v0(this));
    L10:
        r9.i.r(R.drawable.about_me_icon_id);
        r9.i.setOnClickListener(new w0(this));
        YYTextView r5 = r9.u;
        kotlin.jvm.internal.d0 r10 = kotlin.jvm.internal.d0.a;
        String r11 = String.format("+ %s", Arrays.copyOf(new Object[]{com.yy.base.utils.x0.k(R.string.tips_label_guide)}, 1));
        Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
        r5.setText(r11);
        r9.i.u();
        r9.n.setOnClickListener(new x0(this));
        r9.l.setOnClickListener(new y0(this));
        r9.y.setOnClickListener(new z0(this));
        YYRelativeLayout r12 = r9.v;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvPersonalSignature");
        YYLinearLayout r13 = r9.j;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.lpmBirthZodiacLayout");
        YYRelativeLayout r14 = r9.b;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.homeTownLayout");
        YYLinearLayout r15 = r9.d;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.labelLayout");
        this.o = kotlin.collections.r.r(new View[]{r12, r13, r14, r15});
        this.p = new ArrayList();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r16 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r9 = com.yy.hiyo.user.databinding.i.c(r16, this, true);
        goto L7
    }

    public static /* synthetic */ void A(PersonalMessage r0) {
        H0(r0);
    }

    private final void A0(View r3) {
        if (this.n.contains(r3) == false) goto L6;
        return;
    L6:
        if (Intrinsics.c(r3, this.m.v) == false) goto L10;
        int r0 = 1;
    L8:
        k2.j(r0, m0());
    L18:
        this.n.add(r3);
        return;
    L10:
        if (Intrinsics.c(r3, this.m.j) == false) goto L13;
        r0 = 2;
        goto L8
    L13:
        if (Intrinsics.c(r3, this.m.b) == false) goto L16;
        r0 = 3;
        goto L8
    L16:
        if (Intrinsics.c(r3, this.m.d) == false) goto L18;
        r0 = 4;
        goto L8
    }

    public static /* synthetic */ void B(PersonalMessage r0, View r1) {
        K(r0, r1);
    }

    private final void B0(List<? extends ProfileLabel> r10, long r11) {
        long r0 = com.yy.appbase.account.b.n();
        boolean r6 = true;
        YYLinearLayout r12 = this.m.d;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.labelLayout");
        if (r11 != r0) goto L41;
        com.yy.weight.extensions.k.Y(r12);
        YYRecyclerView r13 = this.m.r;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.rvLabel");
        if (r10 != null) goto L7;
    L10:
        boolean r14 = true;
    L12:
        if ((!r14) == false) goto L17;
        if (r13.getVisibility() == 0) goto L19;
        r13.setVisibility(0);
    L19:
        YYTextView r15 = this.m.u;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.tvLabelGuide");
        if (r10 != null) goto L22;
    L25:
        boolean r16 = true;
    L26:
        if (r16 == false) goto L31;
        if (r15.getVisibility() == 0) goto L33;
        r15.setVisibility(0);
    L33:
        if (r10 != null) goto L35;
    L38:
        boolean r17 = true;
    L39:
        if (r17 == false) goto L71;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_add_tab_show").p("profile_type", "5"));
    L71:
        YYLinearLayout r18 = this.m.d;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.labelLayout");
        if (r18.getVisibility() == 8) goto L75;
        r6 = false;
    L75:
        if (r6 == false) goto L77;
        this.p.remove(this.m.d);
    L78:
        e0();
        return;
    L77:
        YYLinearLayout r19 = this.m.d;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.labelLayout");
        A0(r19);
        goto L78
    L35:
        if (r10.isEmpty() == true) goto L38;
        r17 = false;
        goto L39
    L31:
        if (r15.getVisibility() == 8) goto L33;
        r15.setVisibility(8);
        goto L33
    L22:
        if (r10.isEmpty() == true) goto L25;
        r16 = false;
        goto L26
    L17:
        if (r13.getVisibility() == 8) goto L19;
        r13.setVisibility(8);
        goto L19
    L7:
        if (r10.isEmpty() == true) goto L10;
        r14 = false;
        goto L12
    L41:
        if (r10 != null) goto L43;
    L46:
        boolean r110 = true;
    L48:
        if ((!r110) == false) goto L53;
        if (r12.getVisibility() == 0) goto L55;
        r12.setVisibility(0);
    L55:
        YYRecyclerView r111 = this.m.r;
        Intrinsics.checkNotNullExpressionValue(r111, "binding.rvLabel");
        if (r10 != null) goto L58;
    L61:
        boolean r112 = true;
    L63:
        if ((!r112) == false) goto L68;
        if (r111.getVisibility() == 0) goto L70;
        r111.setVisibility(0);
    L70:
        YYTextView r113 = this.m.u;
        Intrinsics.checkNotNullExpressionValue(r113, "binding.tvLabelGuide");
        com.yy.weight.extensions.k.E(r113);
        goto L71
    L68:
        if (r111.getVisibility() == 8) goto L70;
        r111.setVisibility(8);
        goto L70
    L58:
        if (r10.isEmpty() == true) goto L61;
        r112 = false;
        goto L63
    L53:
        if (r12.getVisibility() == 8) goto L55;
        r12.setVisibility(8);
        goto L55
    L43:
        if (r10.isEmpty() == true) goto L46;
        r110 = false;
        goto L48
    }

    public static /* synthetic */ void C(PersonalMessage r0, View r1) {
        N(r0, r1);
    }

    private final void C0() {
        Message r0 = new Message();
        r0.what = com.yy.framework.core.d.MSG_SHOW_LOGIN_GUIDE_DIALOG;
        Bundle r1 = new Bundle();
        r1.putInt("type_from_key", 0);
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
    }

    public static /* synthetic */ void D(PersonalMessage r0, View r1) {
        O(r0, r1);
    }

    public static /* synthetic */ void E(PersonalMessage r0) {
        M0(r0);
    }

    public static /* synthetic */ void F(String r0, long r1, PersonalMessage r3) {
        j0(r0, r1, r3);
    }

    public static /* synthetic */ void H(PersonalMessage r0) {
        g0(r0);
    }

    private static final void H0(PersonalMessage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        MaxLineFlexboxLayoutManager r0 = r1.g;
        if (r0 == null) goto L5;
        r0.requestLayout();
    L5:
        r1.l0();
    }

    public static /* synthetic */ void J(long r0, PersonalMessage r2, List r3) {
        k0(r0, r2, r3);
    }

    private static final void K(PersonalMessage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.z0();
    }

    private static final void L(PersonalMessage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.z0();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_add_tab_click").p("profile_type", "5"));
    }

    private static final void M(PersonalMessage r2, BaseQuickAdapter r3, View r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        String r6 = r2.b.get(r5).getName();
        if (r6 == null) goto L27;
        int r0 = r6.hashCode();
        if (r0 == 43) goto L22;
        if (r0 == 45) goto L16;
        if (r0 != 40730380) goto L27;
        if (r6.equals("+ Add") == false) goto L27;
        r2.z0();
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20036879");
        String r8 = "profile_labels_add_tab_click";
    L28:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("function_id", r8));
        return;
    L16:
        if (r6.equals("-") == false) goto L27;
        r2.b.clear();
        r2.b.addAll(r2.j);
        ProfileLabelAdapter r9 = r2.a;
        if (r9 == null) goto L30;
    L26:
        r9.setNewData(r2.b);
        return;
    L30:
        return;
    L22:
        if (r6.equals("+") == false) goto L27;
        r2.b.clear();
        r2.b.addAll(r2.i);
        r9 = r2.a;
        if (r9 != null) goto L26;
        return;
    L27:
        r2.z0();
        r7 = com.yy.yylite.commonbase.hiido.a.o().d("20036879");
        r8 = "profile_labels_click";
        goto L28
    }

    private static final void M0(PersonalMessage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.e0();
    }

    private static final void N(PersonalMessage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Object r3 = com.yy.base.g.b.getSystemService("clipboard");
        Intrinsics.f(r3, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) r3).setPrimaryClip(ClipData.newPlainText("profile_id", r1.m.i.getText()));
        ToastUtils.q(com.yy.base.g.b, "copy success", 0);
    }

    private static final void O(PersonalMessage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.u0();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_add_tab_click").p("profile_type", "2"));
    }

    private static final void P(PersonalMessage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.d0() == false) goto L5;
        return;
    L5:
        Message r4 = new Message();
        r4.what = com.yy.hiyo.user.base.e.f;
        Bundle r5 = new Bundle();
        r5.putBoolean("showGender", true);
        r4.obj = r5;
        com.yy.framework.core.v.r().v(r4);
    }

    private static final void T(PersonalMessage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.l = true;
        Iterator<T> r0 = r2.p.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        View r1 = (View) r0.next();
        com.yy.weight.extensions.k.Y(r1);
        r2.A0(r1);
        goto L4
    L6:
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        com.yy.weight.extensions.k.E(r3);
        r2.p.clear();
        r2.m.x.setMaxLines(Integer.MAX_VALUE);
        k2.f("view_more_click");
    }

    public static final /* synthetic */ void U(PersonalMessage r0, long r1) {
        r0.c0(r1);
    }

    public static final /* synthetic */ ArrayList V(PersonalMessage r0) {
        return r0.b;
    }

    public static final /* synthetic */ MaxLineFlexboxLayoutManager X(PersonalMessage r0) {
        return r0.g;
    }

    public static final /* synthetic */ ProfileLabelAdapter Y(PersonalMessage r0) {
        return r0.a;
    }

    public static final /* synthetic */ void b0(PersonalMessage r0, List r1, long r2) {
        r0.B0(r1, r2);
    }

    private final void c0(long r5) {
        int r0 = this.b.size();
        boolean r1 = false;
        if (1 <= r0) goto L5;
    L7:
        if (r1 == true) goto L9;
        return;
    L9:
        if (r5 != com.yy.appbase.account.b.n()) goto L13;
        this.b.add(new ProfileLabel("+ Add"));
        return;
    L13:
        return;
    L5:
        if (r0 >= 10) goto L7;
        r1 = true;
        goto L7
    }

    private final boolean d0() {
        if (com.yy.appbase.account.b.r() == false) goto L6;
        C0();
        return true;
    L6:
        return false;
    }

    private final void e0() {
        if (this.l == true) goto L52;
        long r0 = com.yy.appbase.account.b.n();
        Long r2 = this.c;
        if (r2 != null) goto L8;
    L10:
        Iterator<T> r1 = this.p.iterator();
    L12:
        if (r1.hasNext() == false) goto L14;
        com.yy.weight.extensions.k.Y((View) r1.next());
        goto L12
    L14:
        this.p.clear();
        Iterator<T> r3 = this.o.iterator();
        boolean r4 = false;
        int r5 = 0;
        int r6 = 0;
    L15:
        boolean r7 = true;
        if (r3.hasNext() == false) goto L32;
        Object r8 = r3.next();
        int r9 = r5 + 1;
        if (r5 >= 0) goto L20;
        kotlin.collections.r.v();
    L20:
        View r10 = (View) r8;
        if (r10.getVisibility() == 0) goto L24;
        r7 = false;
    L24:
        if (r7 == false) goto L31;
        if (Intrinsics.c(r10, this.m.v) == false) goto L28;
        r6 = r6 + Math.min(2, this.m.x.getLineCount());
    L29:
        if (r6 <= 2) goto L31;
        com.yy.weight.extensions.k.E(r10);
        this.p.add(r10);
        goto L31
    L28:
        r6 = r6 + 1;
    L31:
        r5 = r9;
        goto L15
    L32:
        YYTextView r11 = this.m.y;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.viewMore");
        int r12 = 8;
        if (r11.getVisibility() != 8) goto L35;
        boolean r13 = true;
    L36:
        YYTextView r14 = this.m.y;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.viewMore");
        if ((!this.p.isEmpty()) == false) goto L39;
        r12 = 0;
    L39:
        r14.setVisibility(r12);
        if (r13 == false) goto L53;
        YYTextView r15 = this.m.y;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.viewMore");
        if (r15.getVisibility() != 0) goto L44;
        r4 = true;
    L44:
        if (r4 == false) goto L54;
        k2.f("view_more_show");
        return;
    L54:
        return;
    L53:
        return;
    L35:
        r13 = false;
        goto L36
    L8:
        if (r0 != r2.longValue()) goto L10;
        return;
    }

    private static final void g0(PersonalMessage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        MaxLineFlexboxLayoutManager r0 = r1.g;
        if (r0 == null) goto L5;
        r0.requestLayout();
    L5:
        r1.l0();
    }

    private final void h0(final long r2, final String r4) {
        com.yy.base.taskexecutor.u.q(new s0(r4, r2, this));
    }

    private static final void j0(String r1, final long r2, final PersonalMessage r4) {
        Intrinsics.checkNotNullParameter(r1, "$label");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        final List r3 = com.yy.base.utils.json.a.i(r1, Integer.TYPE);
        com.yy.base.taskexecutor.u.W(new t0(r2, r4, r3));
    }

    private static final void k0(long r5, PersonalMessage r7, List r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.hiyo.user.profile.label.i r0 = com.yy.hiyo.user.profile.label.i.a;
        if (com.yy.appbase.account.b.n() != r5) goto L5;
        boolean r1 = true;
    L6:
        int r2 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "listLabel");
        r0.e(r1, r2, r8, new b(r7, r5, r8));
        r7.d.q(Boolean.valueOf(!r8.isEmpty()));
        return;
    L5:
        r1 = false;
        goto L6
    }

    private final boolean m0() {
        long r0 = com.yy.appbase.account.b.n();
        Long r2 = this.c;
        if (r2 != null) goto L6;
    L8:
        return false;
    L6:
        if (r0 != r2.longValue()) goto L8;
        return true;
    }

    private final void o0(long r3, String r5) {
    L8:
        B0(null, r3);
        return;
    L4:
        if (TextUtils.isEmpty(r5) == true) goto L6;
        h0(r3, r5);     // Catch: Exception -> L8
    L10:
        return;
    L6:
        B0(null, r3);     // Catch: Exception -> L8
        goto L10
    }

    public static /* synthetic */ void r(PersonalMessage r0, BaseQuickAdapter r1, View r2, int r3) {
        M(r0, r1, r2, r3);
    }

    public static /* synthetic */ void s(PersonalMessage r0, View r1) {
        P(r0, r1);
    }

    public static /* synthetic */ void u(PersonalMessage r0, View r1) {
        L(r0, r1);
    }

    public static /* synthetic */ void z(PersonalMessage r0, View r1) {
        T(r0, r1);
    }

    private final void z0() {
        long r0 = com.yy.appbase.account.b.n();
        Long r2 = this.c;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r0 != r2.longValue()) goto L9;
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.C, -1, -1, Integer.valueOf(this.f));
        return;
    }

    public final void D0(@NotNull UserInfoKS r8) {
        Intrinsics.checkNotNullParameter(r8, "userInfo");
        if ((r8.flatBit & 1) == 1) goto L5;
    L7:
        this.m.n.setVisibility(8);
        String r9 = com.yy.base.utils.x0.k(o.fP(h0.ge(r8.birthday)));
        if (TextUtils.isEmpty(r9) == true) goto L10;
        this.m.g.setText(r9);
        this.m.g.setVisibility(0);
        return;
    L10:
        this.m.g.setVisibility(8);
        return;
    L5:
        if (com.yy.appbase.account.b.n() != r8.uid) goto L7;
        this.m.n.setVisibility(0);
        goto L10
    }

    public final void G0(@NotNull List<? extends ProfileLabel> r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "list");
        B0(r2, r3);
        this.b.clear();
        this.b.addAll(r2);
        c0(r3);
        ProfileLabelAdapter r4 = this.a;
        if (r4 == null) goto L5;
        r4.setNewData(this.b);
    L5:
        postDelayed(new a1(this), 200);
    }

    public final void J0(int r7) {
        this.f = r7;
        ArrayList<ProfileLabel> r8 = ((com.yy.hiyo.user.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.user.base.a.class)).Vt();
        if (this.c == null) goto L19;
        long r1 = com.yy.appbase.account.b.n();
        Long r3 = this.c;
        if (r3 != null) goto L8;
        return;
    L8:
        if (r1 == r3.longValue()) goto L10;
        return;
    L10:
        if ((!r8.isEmpty()) == false) goto L21;
        List<ProfileLabel> r9 = ((com.yy.hiyo.user.base.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.a.class)).f5(this.f);
        this.b.clear();
        this.b.addAll(r9);
        Long r2 = this.c;
        Intrinsics.e(r2);
        c0(r2.longValue());
        ProfileLabelAdapter r4 = this.a;
        if (r4 == null) goto L14;
        r4.notifyDataSetChanged();
    L14:
        MaxLineFlexboxLayoutManager r5 = this.g;
        if (r5 == null) goto L17;
        r5.requestLayout();
    L17:
        this.d.q(Boolean.valueOf(!r9.isEmpty()));
        Long r6 = this.c;
        Intrinsics.e(r6);
        B0(r9, r6.longValue());
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).Un(((com.yy.hiyo.user.base.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.a.class)).getIds(), new c(this));
        return;
    L21:
        return;
    }

    public final void K0(@Nullable String r7, long r8, @NotNull View.OnClickListener r10) {
        Intrinsics.checkNotNullParameter(r10, "listener");
        if (TextUtils.isEmpty(r7) == true) goto L13;
        this.m.q.setVisibility(8);
        this.m.x.setVisibility(0);
        YYTextView r11 = this.m.x;
        if (this.l == false) goto L7;
    L10:
        int r9 = Integer.MAX_VALUE;
    L11:
        r11.setMaxLines(r9);
        this.m.x.setText(r7);
    L15:
        YYRelativeLayout r12 = this.m.v;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvPersonalSignature");
        A0(r12);
    L17:
        post(new b1(this));
        return;
    L7:
        if (com.yy.appbase.account.b.n() == r8) goto L10;
        r9 = 2;
        goto L11
    L13:
        if (com.yy.appbase.account.b.n() != r8) goto L16;
        this.m.q.setOnClickListener(r10);
        this.m.q.setVisibility(0);
        this.m.x.setVisibility(8);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_add_tab_show").p("profile_type", "4"));
        goto L15
    L16:
        YYRelativeLayout r13 = this.m.v;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.tvPersonalSignature");
        com.yy.weight.extensions.k.E(r13);
        this.p.remove(this.m.v);
        goto L17
    }

    public final void N0(long r1) {
        this.c = Long.valueOf(r1);
    }

    public final void f0(long r5, int r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "label");
        this.c = Long.valueOf(r5);
        this.f = r7;
        ArrayList<ProfileLabel> r9 = ((com.yy.hiyo.user.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.user.base.a.class)).Vt();
        boolean r0 = ((com.yy.hiyo.user.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.user.base.a.class)).iw();
        if (com.yy.appbase.account.b.n() == r5) goto L5;
    L11:
        o0(r5, r8);
        return;
    L5:
        if ((!r9.isEmpty()) == true) goto L7;
        if (r0 == false) goto L11;
    L7:
        this.b.clear();
        this.b.addAll(r9);
        c0(r5);
        ProfileLabelAdapter r10 = this.a;
        if (r10 == null) goto L10;
        r10.setNewData(this.b);
    L10:
        postDelayed(new c1(this), 200);
        B0(r9, r5);
        k2.f("lacle_show");
        this.d.q(Boolean.valueOf(!r9.isEmpty()));
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> getLabelDone() {
        return this.d;
    }

    @Nullable
    public final com.yy.hiyo.user.profile.widget.j getRefreshAnimator() {
        return this.k;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void l0() {
        Long r0 = this.c;
        long r1 = com.yy.appbase.account.b.n();
        if (r0 != null) goto L6;
    L7:
        ArrayList<ProfileLabel> r2 = this.b;
        if (r2 != null) goto L10;
    L13:
        boolean r3 = true;
    L14:
        if (r3 == true) goto L55;
        MaxLineFlexboxLayoutManager r4 = this.g;
        if (r4 == null) goto L21;
        List<FlexLine> r5 = r4.getFlexLinesInternal();
        if (r5 == null) goto L21;
        int r6 = r5.size();
    L23:
        if (r6 <= this.h) goto L52;
        this.i.clear();
        this.i.addAll(this.b);
        this.i.add(new ProfileLabel("-"));
        MaxLineFlexboxLayoutManager r7 = this.g;
        if (r7 == null) goto L39;
        List<FlexLine> r8 = r7.getFlexLinesInternal();
        if (r8 == null) goto L39;
        ArrayList r9 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
        int r11 = 0;
        int r12 = 0;
    L30:
        if (r10.hasNext() == false) goto L40;
        Object r13 = r10.next();
        int r14 = r12 + 1;
        if (r12 >= 0) goto L34;
        kotlin.collections.r.v();
    L34:
        FlexLine r15 = (FlexLine) r13;
        if (r12 > (this.h - 1)) goto L38;
        r11 = r11 + r15.getItemCount();
    L38:
        r9.add(Unit.a);
        r12 = r14;
    L40:
        if (r11 <= 1) goto L53;
        ArrayList r16 = new ArrayList();
        int r17 = r11 - 1;
        if (r17 <= this.b.size()) goto L44;
        r17 = this.b.size();
    L44:
        List<ProfileLabel> r18 = this.b.subList(0, r17);
        Intrinsics.checkNotNullExpressionValue(r18, "mDataList.subList(0, to)");
        r16.addAll(r18);
        this.b.clear();
        this.b.addAll(r16);
        this.b.add(new ProfileLabel("+"));
        this.j.clear();
        this.j.addAll(this.b);
        ProfileLabelAdapter r19 = this.a;
        if (r19 == null) goto L54;
        r19.setNewData(this.b);
        return;
    L54:
        return;
    L53:
        return;
    L39:
        r11 = 0;
        goto L40
    L52:
        return;
    L21:
        r6 = 0;
        goto L23
    L55:
        return;
    L10:
        if (r2.isEmpty() == true) goto L13;
        r3 = false;
        goto L14
    L6:
        if (r0.longValue() != r1) goto L7;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void r0() {
        com.yy.hiyo.user.profile.widget.j r0 = this.k;
        if (r0 == null) goto L6;
        r0.i();
        return;
    }

    public final void s0(@NotNull UserInfoKS r8) {
        Intrinsics.checkNotNullParameter(r8, "userInfo");
        if ((r8.flatBit & 1) == 1) goto L5;
    L7:
        this.m.n.setVisibility(8);
        if (com.yy.appbase.extensions.f.l(r8, false, 1, null) == false) goto L10;
    L9:
        this.m.f.setVisibility(8);
    L11:
        YYLinearLayout r9 = this.m.j;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.lpmBirthZodiacLayout");
        A0(r9);
        return;
    L10:
        this.m.f.setVisibility(0);
        this.m.f.setText(com.yy.hiyo.user.base.d.c(r8.birthday));
        goto L11
    L5:
        if (com.yy.appbase.account.b.n() != r8.uid) goto L7;
        this.m.n.setVisibility(0);
        goto L9
    }

    public final void setRefreshAnimator(@Nullable com.yy.hiyo.user.profile.widget.j r1) {
        this.k = r1;
    }

    public final void u0() {
        if (d0() == false) goto L5;
        return;
    L5:
        Message r0 = new Message();
        r0.what = com.yy.hiyo.user.base.e.f;
        Bundle r1 = new Bundle();
        r1.putBoolean("showBirthday", true);
        r0.obj = r1;
        com.yy.framework.core.v.r().v(r0);
    }

    public final void v0(@NotNull UserInfoKS r9, @NotNull View.OnClickListener r10) {
        Intrinsics.checkNotNullParameter(r9, "userInfo");
        Intrinsics.checkNotNullParameter(r10, "listener");
        String r0 = r9.hometown;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L10:
        r1 = false;
    L12:
        if (r1 == false) goto L16;
        this.m.h.setVisibility(0);
        this.m.p.setVisibility(8);
        this.m.h.setText(r9.hometown);
        YYTextView r11 = this.m.h;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.linearTextHome");
        com.yy.weight.extensions.k.R(r11);
    L14:
        YYRelativeLayout r12 = this.m.b;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.homeTownLayout");
        A0(r12);
    L19:
        e0();
        return;
    L16:
        if (r9.uid != com.yy.appbase.account.b.n()) goto L18;
        this.m.h.setVisibility(8);
        this.m.p.setVisibility(0);
        this.m.p.setOnClickListener(r10);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_add_tab_show").p("profile_type", "3"));
        goto L14
    L18:
        YYRelativeLayout r13 = this.m.b;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.homeTownLayout");
        com.yy.weight.extensions.k.E(r13);
        this.p.remove(this.m.b);
        goto L19
    L5:
        if (r0.length() <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 != true) goto L10;
    L7:
        r2 = false;
        goto L8
    }

    public final void w0(@NotNull UserInfoKS r2) {
        Intrinsics.checkNotNullParameter(r2, "userInfo");
        this.m.k.setVisibility(8);
    }

    public final void y0(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "userInfo");
        this.m.i.r(R.drawable.about_me_icon_id).s(String.valueOf(r4.vid));
    }
}
