package com.yy.hiyo.bbs.bussiness.tag.tagedit;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.dialog.m0;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.utils.a0;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.databinding.v2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagEditWindow extends LifecycleWindow {

    @NotNull
    private final com.yy.hiyo.mvp.base.h c;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.tagedit.a d;

    @NotNull
    private final v2 f;

    @NotNull
    private final TagEditVM g;
    private boolean h;

    public static abstract class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.tagedit.TagEditWindow$a$a, reason: collision with other inner class name */
        public static final class C1132a extends a {
            private final int a;

            public C1132a(int r2) {
                super(null);
                this.a = r2;
            }

            public final int a() {
                return this.a;
            }

            public boolean equals(@Nullable Object r4) {
                if (this != r4) goto L6;
                return true;
            L6:
                if ((r4 instanceof C1132a) == true) goto L9;
                return false;
            L9:
                if (this.a == ((C1132a) r4).a) goto L11;
                return false;
            L11:
                return true;
            }

            public int hashCode() {
                return this.a;
            }

            @NotNull
            public String toString() {
                return "Data(descLimit=" + this.a + ')';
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

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements TextWatcher {
        final /* synthetic */ TagEditWindow a;

        b(TagEditWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r2) {
            String r3 = String.valueOf(r2);
            if (Intrinsics.c(r3, TagEditWindow.Sc(this.a).bf().f()) == false) goto L5;
            return;
        L5:
            TagEditWindow.Sc(this.a).bf().q(r3);
            if (TagEditWindow.Oc(this.a) == true) goto L9;
            TagEditWindow.Tc(this.a, true);
            b1.a.G();
            return;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    public TagEditWindow(@NotNull com.yy.hiyo.mvp.base.h r6, @NotNull com.yy.hiyo.bbs.bussiness.tag.tagedit.a r7, @NotNull com.yy.hiyo.bbs.bussiness.tag.tagedit.b r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "controller");
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.PARAM);
        super(r6, r7, "TagEditWindow");
        this.c = r6;
        this.d = r7;
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r3 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r4 = true;
    L7:
        v2 r11 = v2.c(r3, r9, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…cTagEditBinding::inflate)");
        this.f = r11;
        TagEditVM r12 = (TagEditVM) this.c.getPresenter(TagEditVM.class);
        r12.ff(r8);
        this.g = r12;
        r11.h.setNavigationOnClickListener(new d(this));
        r12.af().q(r8.a());
        r12.bf().q(r8.b());
        r11.h.setTitle(this.c.getContext().getString(R.string.title_tag_flag_new, new Object[]{r8.d()}));
        r12.ef().j(this, new e(this));
        b1.a.Q1();
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r13 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        if (r9 == null) goto L13;
        boolean r0 = true;
    L14:
        r11 = v2.c(r13, r9, r0);
        goto L15
    L13:
        r0 = false;
        goto L14
    }

    public static /* synthetic */ void Ac(TagEditWindow r0, View r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void Bc(TagEditWindow r0, ColorDrawable r1, String r2) {
        ad(r0, r1, r2);
    }

    public static /* synthetic */ void Cc(TagEditWindow r0, a.C1132a r1, String r2) {
        ed(r0, r1, r2);
    }

    public static /* synthetic */ void Ec(TagEditWindow r0, Boolean r1) {
        Yc(r0, r1);
    }

    public static /* synthetic */ void Fc(TagEditWindow r0, View r1) {
        bd(r0, r1);
    }

    public static /* synthetic */ void Ic(TagEditWindow r0, String r1) {
        cd(r0, r1);
    }

    public static /* synthetic */ CharSequence Jc(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        return dd(r0, r1, r2, r3, r4, r5);
    }

    private static final void Kc(TagEditWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Activity r2 = com.yy.weight.extensions.k.n(r0);
        Intrinsics.e(r2);
        r2.onBackPressed();
    }

    private static final void Mc(TagEditWindow r1, a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if ((r2 instanceof a.C1132a) == false) goto L6;
        Intrinsics.checkNotNullExpressionValue(r2, "status");
        r1.Uc((a.C1132a) r2);
        return;
    L6:
        if (Intrinsics.c(r2, a.b.a) == false) goto L10;
        r1.showLoading();
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.mvp.base.h Nc(TagEditWindow r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean Oc(TagEditWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ TagEditVM Sc(TagEditWindow r0) {
        return r0.g;
    }

    public static final /* synthetic */ void Tc(TagEditWindow r0, boolean r1) {
        r0.h = r1;
    }

    private final void Uc(final a.C1132a r6) {
        final ColorDrawable r0 = new ColorDrawable(-1);
        this.g.af().j(this, new f(this, r0));
        this.f.b.setOnClickListener(new g(this));
        InputFilter r1 = new h();
        TagEditWindow$showDataLayout$lengthExcessToastFilter$1 r2 = new TagEditWindow$showDataLayout$lengthExcessToastFilter$1(this);
        this.g.bf().j(this, new i(this, r6));
        YYEditText r3 = this.f.f;
        String r4 = this.g.bf().f();
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r3.setText(r4);
        this.f.f.addTextChangedListener(new b(this));
        this.f.f.setFilters(new InputFilter[]{r1, r2.invoke(Integer.valueOf(r6.a()))});
        this.f.c.setVisibility(0);
        this.f.c.setOnClickListener(new j(this));
        this.g.cf().j(this, new k(this));
        this.f.d.showContent();
    }

    private static final void Vc(TagEditWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a0.a(com.yy.weight.extensions.k.n(r0));
        r0.g.gf();
        b1.a.D1();
    }

    private static final void Yc(TagEditWindow r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = Intrinsics.c(r2, Boolean.TRUE);
        com.yy.framework.core.ui.dialog.frame.h r4 = r1.getDialogLinkManager();
        if (r3 == false) goto L5;
        r4.x(new m0());
        return;
    L5:
        r4.a();
    }

    private static final void ad(TagEditWindow r1, ColorDrawable r2, String r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$placeHolder");
        RecycleImageView r4 = r1.f.b;
        if (r3 != null) goto L6;
        r4.setImageDrawable(r2);
        return;
    L6:
        com.yy.base.imageloader.g.U(r4, r3, r2);
    }

    private static final void bd(final TagEditWindow r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        ((com.yy.hiyo.camera.base.a) r6.d.getServiceManager().U(com.yy.hiyo.camera.base.a.class)).NI("BbsTagEdit", 9, 0, 1.7777778f, new l(r6));
        b1.a.H();
    }

    private static final void cd(TagEditWindow r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g.af().q(r2);
    }

    private static final CharSequence dd(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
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

    private static final void ed(TagEditWindow r4, a.C1132a r5, String r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$data");
        if (r6 == null) goto L5;
        int r7 = r6.length();
    L6:
        r4.f.g.setText(r4.getResources().getString(R.string.tip_tag_introduction_title, new Object[]{Integer.valueOf(r7), Integer.valueOf(r5.a())}));
        return;
    L5:
        r7 = 0;
        goto L6
    }

    private final void showLoading() {
        this.f.c.setVisibility(8);
        this.f.d.showLoadingWithBG(-1);
    }

    public static /* synthetic */ void wc(TagEditWindow r0, View r1) {
        Vc(r0, r1);
    }

    public static /* synthetic */ void xc(TagEditWindow r0, a r1) {
        Mc(r0, r1);
    }
}
