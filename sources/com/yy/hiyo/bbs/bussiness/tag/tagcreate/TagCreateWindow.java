package com.yy.hiyo.bbs.bussiness.tag.tagcreate;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import com.live.party.R;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.databinding.u2;
import com.yy.hiyo.bbs.service.k0;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagCreateWindow extends LifecycleWindow {

    @NotNull
    private final com.yy.hiyo.mvp.base.h c;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.tagcreate.b d;

    @Nullable
    private final com.yy.hiyo.bbs.bussiness.tag.tagcreate.c f;

    @NotNull
    private final u2 g;

    @NotNull
    private final TagCreateVM h;

    @NotNull
    private final SharedPreferences i;
    private boolean j;
    private boolean k;

    @Nullable
    private Integer l;

    public static abstract class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.tagcreate.TagCreateWindow$a$a, reason: collision with other inner class name */
        public static final class C1128a extends a {

            @NotNull
            private final com.yy.hiyo.bbs.base.bean.b a;

            public C1128a(@NotNull com.yy.hiyo.bbs.base.bean.b r2) {
                Intrinsics.checkNotNullParameter(r2, "bbsConfig");
                super(null);
                this.a = r2;
            }

            @NotNull
            public final com.yy.hiyo.bbs.base.bean.b a() {
                return this.a;
            }
        }

        public static final class b extends a {

            @NotNull
            public static final b a = null;

            static {
                a = new b();
            }

            private b() {
                super(null);
            }
        }

        public static final class c extends a {

            @NotNull
            public static final c a = null;

            static {
                a = new c();
            }

            private c() {
                super(null);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements h0 {
        final /* synthetic */ TagCreateWindow a;

        b(TagCreateWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            Integer r0 = TagCreateWindow.gd(this.a);
            if (r0 == null) goto L6;
            int r1 = r0.intValue();
            b1.a.z1(r1);
            return;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            TagCreateWindow.kd(this.a).Ze();
            Integer r0 = TagCreateWindow.gd(this.a);
            if (r0 == null) goto L6;
            int r1 = r0.intValue();
            b1.a.B1(r1);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.appbase.callback.j {
        final /* synthetic */ TagCreateWindow a;

        c(TagCreateWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.j, android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r2) {
            TagCreateWindow.kd(this.a).gf().q(r2);
            if (TagCreateWindow.id(this.a) == true) goto L8;
            TagCreateWindow.pd(this.a, true);
            Integer r3 = TagCreateWindow.gd(this.a);
            if (r3 == null) goto L9;
            int r4 = r3.intValue();
            b1.a.y(r4);
            return;
        L9:
            return;
        }
    }

    @SourceDebugExtension
    public static final class d extends com.yy.appbase.callback.j {
        final /* synthetic */ TagCreateWindow a;

        d(TagCreateWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.j, android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r2) {
            TagCreateWindow.kd(this.a).ff().q(r2);
            if (TagCreateWindow.hd(this.a) == true) goto L8;
            TagCreateWindow.od(this.a, true);
            Integer r3 = TagCreateWindow.gd(this.a);
            if (r3 == null) goto L9;
            int r4 = r3.intValue();
            b1.a.x(r4);
            return;
        L9:
            return;
        }
    }

    public TagCreateWindow(@NotNull com.yy.hiyo.mvp.base.h r5, @NotNull com.yy.hiyo.bbs.bussiness.tag.tagcreate.b r6, @Nullable com.yy.hiyo.bbs.bussiness.tag.tagcreate.c r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "controller");
        super(r5, r6, "TagCreateWindow");
        this.c = r5;
        this.d = r6;
        this.f = r7;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r10 = true;
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r3 = true;
    L7:
        u2 r11 = u2.c(r2, r8, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…agCreateBinding::inflate)");
        this.g = r11;
        TagCreateVM r12 = (TagCreateVM) this.c.getPresenter(TagCreateVM.class);
        this.h = r12;
        SharedPreferences r13 = k0.a.a();
        this.i = r13;
        r11.m.setNavigationOnClickListener(new l(this));
        com.yy.hiyo.bbs.bussiness.tag.tagcreate.c r0 = this.f;
        if (r0 == null) goto L18;
        h r1 = r0.a();
    L19:
        r12.mf(r1);
        com.yy.hiyo.bbs.bussiness.tag.tagcreate.c r4 = this.f;
        if (r4 == null) goto L24;
        String r14 = r4.b();
        if (r14 == null) goto L24;
        r12.gf().q(new SpannableStringBuilder(r14));
        r12.ff().q(new SpannableStringBuilder());
    L28:
        r11.d.setRequestCallback(new v(this));
        r12.cf().j(this, new w(this));
        return;
    L24:
        r12.hf().q(r13.getString("key_tag_cover_ache", ""));
        if (new File(r12.hf().f()).exists() == true) goto L27;
        r12.hf().q("");
    L27:
        r12.gf().q(new SpannableStringBuilder(r13.getString("key_tag_title_cache", "")));
        r12.ff().q(new SpannableStringBuilder(r13.getString("key_tag_introduction_cache", "")));
        goto L28
    L18:
        r1 = null;
        goto L19
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r15 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        if (r8 != null) goto L14;
        r10 = false;
    L14:
        r11 = u2.c(r15, r8, r10);
        goto L15
    }

    public static /* synthetic */ void Ac(TagCreateWindow r0, ColorDrawable r1, String r2) {
        Pd(r0, r1, r2);
    }

    public static /* synthetic */ void Bc(TagCreateWindow r0, String r1) {
        Sd(r0, r1);
    }

    private static final void Bd(TagCreateWindow r6, int r7, CharSequence r8) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r8 == null) goto L5;
        int r9 = r8.length();
    L6:
        r6.g.i.setText(r6.getResources().getString(R.string.tip_tag_introduction_title, new Object[]{Integer.valueOf(r9), Integer.valueOf(r7)}));
        if (r9 != 0) goto L9;
        r6.Vd(false);
        return;
    L9:
        r6.Vd(r6.Ud());
        return;
    L5:
        r9 = 0;
        goto L6
    }

    public static /* synthetic */ void Cc(TagCreateWindow r0, TagBean r1, View r2) {
        Fd(r0, r1, r2);
    }

    private static final void Cd(TagCreateWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getDialogLinkManager().x(new j(1));
        b1.a.D(1);
    }

    private static final void Dd(final TagCreateWindow r9, final TagBean r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        g r0 = new g();
        com.yy.hiyo.bbs.bussiness.tag.tagcreate.c r1 = r9.f;
        if (r1 == null) goto L5;
        h r2 = r1.a();
    L7:
        if ((r2 instanceof h.b) == false) goto L9;
        String r3 = r9.c.getContext().getString(R.string.btn_use_tag, new Object[]{r9.h.gf().f()});
        Intrinsics.checkNotNullExpressionValue(r3, "context.context.getStrin…agCreateVM.tagName.value)");
        r0.h(r3);
        r0.g(new r(r9, r10));
        String r11 = r9.c.getContext().getString(R.string.btn_create_new_tag);
        Intrinsics.checkNotNullExpressionValue(r11, "context.context.getStrin…tring.btn_create_new_tag)");
        r0.j(r11);
        View.OnClickListener r12 = new s(r9);
    L10:
        r0.i(r12);
        r9.getDialogLinkManager().x(r0);
        Integer r13 = r9.l;
        if (r13 == null) goto L14;
        b1.a.X0(r13.intValue());
        return;
    L14:
        return;
    L9:
        String r4 = r9.c.getContext().getString(R.string.btn_lookup_tag, new Object[]{r9.h.gf().f()});
        Intrinsics.checkNotNullExpressionValue(r4, "context.context.getStrin…agCreateVM.tagName.value)");
        r0.h(r4);
        r0.g(new t(r9, r10));
        String r14 = r9.c.getContext().getString(R.string.btn_create_new_tag);
        Intrinsics.checkNotNullExpressionValue(r14, "context.context.getStrin…tring.btn_create_new_tag)");
        r0.j(r14);
        r12 = new u(r9);
        goto L10
    L5:
        r2 = null;
        goto L7
    }

    public static /* synthetic */ CharSequence Ec(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        return xd(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void Fc(TagCreateWindow r0, a r1) {
        dd(r0, r1);
    }

    private static final void Fd(TagCreateWindow r1, TagBean r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getDialogLinkManager().a();
        TagCreateVM r4 = r1.h;
        Intrinsics.checkNotNullExpressionValue(r2, "tagId");
        r4.m722if(r2);
        Integer r5 = r1.l;
        if (r5 == null) goto L6;
        int r6 = r5.intValue();
        b1.a.V0(r6);
        return;
    }

    private static final void Gd(TagCreateWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getDialogLinkManager().a();
        Integer r2 = r0.l;
        if (r2 == null) goto L6;
        int r3 = r2.intValue();
        b1.a.U0(r3);
        return;
    }

    public static /* synthetic */ void Ic(TagCreateWindow r0, View r1) {
        Od(r0, r1);
    }

    public static /* synthetic */ void Jc(TagCreateWindow r0, View r1) {
        bd(r0, r1);
    }

    public static /* synthetic */ void Kc(TagCreateWindow r0, View r1) {
        Gd(r0, r1);
    }

    private static final void Kd(TagCreateWindow r1, TagBean r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getDialogLinkManager().a();
        TagCreateVM r4 = r1.h;
        Intrinsics.checkNotNullExpressionValue(r2, "tagId");
        r4.m722if(r2);
        Integer r5 = r1.l;
        if (r5 == null) goto L6;
        int r6 = r5.intValue();
        b1.a.W0(r6);
        return;
    }

    private static final void Ld(TagCreateWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getDialogLinkManager().a();
        Integer r2 = r0.l;
        if (r2 == null) goto L6;
        int r3 = r2.intValue();
        b1.a.U0(r3);
        return;
    }

    public static /* synthetic */ void Mc(TagCreateWindow r0, Boolean r1) {
        Md(r0, r1);
    }

    private static final void Md(TagCreateWindow r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = Intrinsics.c(r2, Boolean.TRUE);
        com.yy.framework.core.ui.dialog.frame.h r4 = r1.getDialogLinkManager();
        if (r3 == false) goto L5;
        r4.x(new m0());
        return;
    L5:
        r4.a();
    }

    public static /* synthetic */ void Nc(TagCreateWindow r0, TagBean r1) {
        Dd(r0, r1);
    }

    public static /* synthetic */ void Oc(TagCreateWindow r0, View r1) {
        Cd(r0, r1);
    }

    private static final void Od(TagCreateWindow r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Boolean r1 = null;
        if ((r5 instanceof CheckedTextView) == false) goto L5;
        CheckedTextView r6 = (CheckedTextView) r5;
    L6:
        if (r6 == null) goto L9;
        r1 = Boolean.valueOf(r6.isChecked());
    L9:
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L11;
        Integer r7 = r4.l;
        if (r7 == null) goto L24;
        b1.a.C1(r7.intValue());
    L24:
        String r8 = r4.c.getContext().getString(R.string.summary_bbs_confirm_create_tag, new Object[]{r4.h.gf().f()});
        Intrinsics.checkNotNullExpressionValue(r8, "context.context.getStrin…gName.value\n            )");
        r4.getDialogLinkManager().x(com.yy.appbase.ui.dialog.f0.b().e(r8).d(new b(r4)).a());
        Integer r9 = r4.l;
        if (r9 == null) goto L29;
        b1.a.A1(r9.intValue());
        return;
    L29:
        return;
    L11:
        if (r4.rd() == true) goto L15;
        Context r10 = r4.c.getContext();
        int r11 = R.string.tip_bbs_please_input_name;
    L13:
        ToastUtils.l(r10, r11);
        return;
    L15:
        if (r4.qd() == true) goto L18;
        r10 = r4.c.getContext();
        r11 = R.string.tip_bbs_please_input_introduction;
        goto L13
    L18:
        if (r4.sd() == true) goto L28;
        r10 = r4.c.getContext();
        r11 = R.string.tip_bbs_please_upload_img;
        goto L13
    L28:
        return;
    L5:
        r6 = null;
        goto L6
    }

    private static final void Pd(TagCreateWindow r2, ColorDrawable r3, String r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$placeHolder");
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        com.yy.base.imageloader.g.U(r2.g.n, "", r3);
        r2.g.o.setVisibility(0);
    L12:
        r2.Vd(r2.Ud());
        return;
    L11:
        com.yy.base.imageloader.g.U(r2.g.n, r4, r3);
        r2.g.o.setVisibility(8);
        goto L12
    L5:
        if (r4.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    private static final void Qd(final TagCreateWindow r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        ((com.yy.hiyo.camera.base.a) r6.d.getServiceManager().U(com.yy.hiyo.camera.base.a.class)).NI("BbsTagCreate", 9, 0, 1.7777778f, new q(r6));
        Integer r8 = r6.l;
        if (r8 == null) goto L6;
        int r9 = r8.intValue();
        b1.a.C(r9);
        return;
    }

    public static /* synthetic */ CharSequence Sc(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        return wd(r0, r1, r2, r3, r4, r5);
    }

    private static final void Sd(TagCreateWindow r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h.hf().q(r2);
    }

    public static /* synthetic */ void Tc(TagCreateWindow r0, int r1) {
        cd(r0, r1);
    }

    public static /* synthetic */ void Uc(TagCreateWindow r0, View r1) {
        Ld(r0, r1);
    }

    private final boolean Ud() {
        if (rd() == true) goto L5;
    L9:
        return false;
    L5:
        if (qd() == false) goto L9;
        if (sd() == false) goto L9;
        return true;
    }

    public static /* synthetic */ void Vc(TagCreateWindow r0, View r1) {
        Qd(r0, r1);
    }

    private final void Vd(boolean r2) {
        this.g.b.setChecked(r2);
    }

    public static /* synthetic */ void Yc(YYEditText r0, View r1, boolean r2) {
        zd(r0, r1, r2);
    }

    public static /* synthetic */ void ad(TagCreateWindow r0, TagBean r1, View r2) {
        Kd(r0, r1, r2);
    }

    private static final void bd(TagCreateWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Activity r2 = com.yy.weight.extensions.k.n(r0);
        Intrinsics.e(r2);
        r2.onBackPressed();
    }

    private static final void cd(TagCreateWindow r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != 1) goto L6;
        r1.h.jf();
        return;
    }

    private static final void dd(TagCreateWindow r1, a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (Intrinsics.c(r2, a.c.a) == false) goto L6;
        r1.g.d.showLoadingWithBG(-1);
        return;
    L6:
        if ((r2 instanceof a.C1128a) == false) goto L9;
        r1.g.d.showContent();
        a.C1128a r3 = (a.C1128a) r2;
        r1.vd(r3.a().u(), r3.a().v());
        return;
    L9:
        if (Intrinsics.c(r2, a.b.a) == false) goto L14;
        r1.g.d.showError();
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.mvp.base.h ed(TagCreateWindow r0) {
        return r0.c;
    }

    public static final /* synthetic */ Integer gd(TagCreateWindow r0) {
        return r0.l;
    }

    public static final /* synthetic */ boolean hd(TagCreateWindow r0) {
        return r0.k;
    }

    public static final /* synthetic */ boolean id(TagCreateWindow r0) {
        return r0.j;
    }

    public static final /* synthetic */ TagCreateVM kd(TagCreateWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ void od(TagCreateWindow r0, boolean r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void pd(TagCreateWindow r0, boolean r1) {
        r0.j = r1;
    }

    private final boolean qd() {
        CharSequence r0 = this.h.ff().f();
        if (r0 != null) goto L5;
        return false;
    L5:
        if ((!kotlin.text.h.C(r0)) != true) goto L9;
        return true;
    L9:
        return false;
    }

    private final boolean rd() {
        CharSequence r0 = this.h.gf().f();
        if (r0 != null) goto L5;
        return false;
    L5:
        if ((!kotlin.text.h.C(r0)) != true) goto L9;
        return true;
    L9:
        return false;
    }

    private final boolean sd() {
        String r0 = this.h.hf().f();
        if (r0 != null) goto L5;
        return false;
    L5:
        if ((!kotlin.text.h.C(r0)) != true) goto L9;
        return true;
    L9:
        return false;
    }

    private final void vd(final int r8, final int r9) {
        com.yy.hiyo.bbs.bussiness.tag.tagcreate.c r0 = this.f;
        if (r0 == null) goto L5;
        h r1 = r0.a();
    L7:
        if (Intrinsics.c(r1, h.d.a) == false) goto L11;
        int r2 = 1;
    L9:
        this.l = r2;
    L20:
        Integer r3 = this.l;
        if (r3 == null) goto L23;
        b1.a.z(r3.intValue());
    L23:
        final ColorDrawable r4 = new ColorDrawable(com.yy.base.utils.i.e("#F4F4F4"));
        this.h.hf().j(this, new x(this, r4));
        this.g.n.setOnClickListener(new z(this));
        InputFilter r5 = new a0();
        InputFilter r6 = new b0();
        TagCreateWindow$initLayout$lengthExcessToastFilter$1 r7 = new TagCreateWindow$initLayout$lengthExcessToastFilter$1(this);
        this.h.gf().j(this, new c0(this, r8));
        final YYEditText r10 = this.g.j;
        r10.setOnFocusChangeListener(new d0(r10));
        r10.setFilters(new InputFilter[]{r5, r6, r7.invoke(Integer.valueOf(r8))});
        CharSequence r11 = this.h.gf().f();
        CharSequence r12 = "";
        if (r11 != null) goto L26;
        r11 = "";
    L26:
        r10.setText(r11);
        r10.addTextChangedListener(new c(this));
        this.h.ff().j(this, new m(this, r9));
        YYEditText r13 = this.g.f;
        r13.setFilters(new InputFilter[]{r5, r7.invoke(Integer.valueOf(r9))});
        CharSequence r14 = this.h.ff().f();
        if (r14 == null) goto L30;
        r12 = r14;
    L30:
        r13.setText(r12);
        r13.addTextChangedListener(new d(this));
        this.g.c.setOnClickListener(new n(this));
        if (d1.g("key_tag_create_guide", true) == false) goto L33;
        getDialogLinkManager().x(new j(1));
        d1.u("key_tag_create_guide", false);
    L33:
        this.h.ef().j(this, new o(this));
        this.h.df().j(this, new p(this));
        this.g.b.setOnClickListener(new y(this));
        Vd(Ud());
        return;
    L11:
        if ((r1 instanceof h.b) == false) goto L15;
        int r15 = 4;
    L13:
        r2 = Integer.valueOf(r15);
        goto L9
    L15:
        if (Intrinsics.c(r1, h.c.a) == false) goto L18;
        r15 = 5;
        goto L13
    L18:
        if (Intrinsics.c(r1, h.a.a) == false) goto L20;
        r2 = 3;
        goto L9
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void wc(TagCreateWindow r0, int r1, CharSequence r2) {
        yd(r0, r1, r2);
    }

    private static final CharSequence wd(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        if (r1 != 0) goto L6;
        if (r2 != 0) goto L6;
        return null;
    L6:
        if (r4 != 0) goto L10;
        if (r1 != 0) goto L11;
        Intrinsics.checkNotNullExpressionValue(r0, "source");
        return com.yy.hiyo.bbs.bussiness.tag.tagcreate.a.a(r0, r1, kotlin.text.h.i1(r0));
    L11:
        return null;
    L10:
        return null;
    }

    public static /* synthetic */ void xc(TagCreateWindow r0, int r1, CharSequence r2) {
        Bd(r0, r1, r2);
    }

    private static final CharSequence xd(CharSequence r1, int r2, int r3, Spanned r4, int r5, int r6) {
        if (r2 != 0) goto L6;
        if (r3 != 0) goto L6;
        return null;
    L6:
        Intrinsics.checkNotNullExpressionValue(r1, "source");
        StringBuilder r7 = new StringBuilder();
        int r8 = 0;
    L8:
        if (r8 >= r1.length()) goto L17;
        char r9 = r1.charAt(r8);
        if (r9 != '\n') goto L12;
        boolean r0 = true;
    L13:
        if (r0 == true) goto L15;
        r7.append(r9);
    L15:
        r8 = r8 + 1;
        goto L8
    L12:
        r0 = false;
        goto L13
    L17:
        return com.yy.hiyo.bbs.bussiness.tag.tagcreate.a.a(r1, r2, r7);
    }

    private static final void yd(TagCreateWindow r6, int r7, CharSequence r8) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r8 == null) goto L5;
        int r9 = r8.length();
    L6:
        r6.g.l.setText(r6.getResources().getString(R.string.tip_tag_name_title, new Object[]{Integer.valueOf(r9), Integer.valueOf(r7)}));
        if (r9 != 0) goto L9;
        r6.Vd(false);
        return;
    L9:
        r6.Vd(r6.Ud());
        return;
    L5:
        r9 = 0;
        goto L6
    }

    private static final void zd(YYEditText r2, View r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "$this_apply");
        if (r4 == false) goto L6;
        r2.getText().setSpan(new StyleSpan(1), r2.getSelectionStart(), r2.getSelectionEnd(), 18);
        return;
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        if (this.h.bf() == false) goto L18;
        SharedPreferences.Editor r0 = this.i.edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        CharSequence r4 = this.h.gf().f();
        String r5 = "";
        if (r4 == null) goto L8;
        String r6 = r4.toString();
        if (r6 == null) goto L8;
    L9:
        r0.putString("key_tag_title_cache", r6);
        CharSequence r3 = this.h.ff().f();
        if (r3 == null) goto L13;
        String r7 = r3.toString();
        if (r7 == null) goto L13;
    L14:
        r0.putString("key_tag_introduction_cache", r7);
        String r2 = this.h.hf().f();
        if (r2 == null) goto L17;
        r5 = r2;
    L17:
        r0.putString("key_tag_cover_ache", r5);
    L19:
        r0.apply();
        return;
    L13:
        r7 = "";
    L8:
        r6 = "";
        goto L9
    L18:
        r0 = this.i.edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.remove("key_tag_title_cache");
        r0.remove("key_tag_introduction_cache");
        r0.remove("key_tag_cover_ache");
        goto L19
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        setSoftInputMode(48);
    }
}
