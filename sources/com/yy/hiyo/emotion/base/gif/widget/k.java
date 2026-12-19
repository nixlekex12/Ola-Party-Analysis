package com.yy.hiyo.emotion.base.gif.widget;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.emotion.base.gif.GifEventHandler;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends PopupWindow {

    @NotNull
    public static final b n = null;

    @NotNull
    private final Context a;

    @NotNull
    private final com.yy.hiyo.emotion.base.gif.a b;

    @Nullable
    private com.yy.hiyo.emotion.base.gif.bean.a c;

    @NotNull
    private final View d;

    @NotNull
    private final ImageView e;

    @NotNull
    private final EditText f;

    @NotNull
    private final View g;

    @NotNull
    private String h;

    @NotNull
    private com.yy.hiyo.emotion.base.gif.widget.c<com.yy.hiyo.emotion.base.gif.presenter.b> i;

    @Nullable
    private q j;

    @Nullable
    private q k;
    private boolean l;

    @NotNull
    private final Runnable m;

    public static final class a extends com.yy.hiyo.emotion.base.gif.widget.c<com.yy.hiyo.emotion.base.gif.presenter.b> {

        @NotNull
        private final com.yy.hiyo.emotion.base.gif.presenter.b k;

        a(Context r1, com.yy.hiyo.emotion.base.gif.a r2) {
            super(r1, r2);
            this.k = new com.yy.hiyo.emotion.base.gif.presenter.b(getGifConfig().b(), this);
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.c
        public /* bridge */ /* synthetic */ com.yy.hiyo.emotion.base.gif.b getPresenter() {
            return getPresenter();
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.c
        @NotNull
        public com.yy.hiyo.emotion.base.gif.presenter.b getPresenter() {
            return this.k;
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.c, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
        public /* bridge */ /* synthetic */ String getWindowName() {
            return com.yy.base.memoryrecycle.views.e.b(this);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements GifRecyclerView.c {
        final /* synthetic */ k a;

        c(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.GifRecyclerView.c
        public void h() {
            if (p1.G(k.i(this.a)) == false) goto L6;
            ((com.yy.hiyo.emotion.base.gif.presenter.b) k.h(this.a).getPresenter()).n(k.i(this.a), false);
            return;
        }
    }

    public static final class d implements com.yy.hiyo.emotion.base.gif.widget.e.a {
        final /* synthetic */ k a;

        d(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.e.a
        public void a(@NotNull View r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "v");
            if (com.yy.hiyo.emotion.base.utils.a.a.a() == false) goto L5;
            return;
        L5:
            com.yy.hiyo.emotion.base.gif.d r4 = this.a.n().c();
            if (r4 == null) goto L8;
            GifSet r5 = k.h(this.a).getGifGridAdapter$emotion_base_release().s().get(r3);
            Intrinsics.checkNotNullExpressionValue(r5, "gridGifView.gifGridAdapter.gifs[position]");
            r4.b(r5);
        L8:
            this.a.dismiss();
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.e.a
        public void b(@NotNull View r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "v");
        }
    }

    public static final class e implements TextWatcher {
        final /* synthetic */ k a;

        e(k r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable r2) {
            Intrinsics.checkNotNullParameter(r2, "s");
            k.k(this.a, kotlin.text.h.f1(r2.toString()).toString());
            int r0 = 0;
            if (k.i(this.a).length() <= 0) goto L5;
            boolean r3 = true;
        L6:
            if (r3 == false) goto L8;
            View r4 = k.g(this.a);
        L9:
            r4.setVisibility(r0);
            k.j(this.a);
            return;
        L8:
            r4 = k.g(this.a);
            r0 = 8;
            goto L9
        L5:
            r3 = false;
            goto L6
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }
    }

    public static final class f extends RecyclerView.q {
        final /* synthetic */ k a;

        f(k r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r1, int r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "recyclerView");
            k.f(this.a, r3);
        }
    }

    public static final class g extends RecyclerView.q {
        final /* synthetic */ k a;

        g(k r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r1, int r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "recyclerView");
            k.f(this.a, r3);
        }
    }

    static {
        n = new b(null);
    }

    public k(@NotNull Context r6, @NotNull com.yy.hiyo.emotion.base.gif.a r7, @Nullable com.yy.hiyo.emotion.base.gif.bean.a r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "gifConfig");
        super(r6);
        this.a = r6;
        this.b = r7;
        this.c = r8;
        this.h = "";
        YYLinearLayout r9 = new YYLinearLayout(r6);
        r9.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        r9.setOrientation(1);
        View r2 = LayoutInflater.from(r6).inflate(R.layout.layout_emoticon_gif_search_bar, null);
        Intrinsics.checkNotNullExpressionValue(r2, "from(context).inflate(R.…con_gif_search_bar, null)");
        this.d = r2;
        r9.addView(r2);
        r2.setLayoutParams(new LinearLayout.LayoutParams(-1, w0.d(45.0f)));
        a r3 = new a(r6, r7);
        this.i = r3;
        r3.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.i.setVisibility(8);
        r9.addView(this.i);
        if (this.c == null) goto L5;
        q r4 = new q(r6, r7);
        this.k = r4;
        Intrinsics.e(r4);
        r4.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        q r10 = this.k;
        Intrinsics.e(r10);
        r10.setAttachedWindowToLoadData(false);
        r9.addView(this.k);
        q r11 = this.k;
        Intrinsics.e(r11);
        r11.p0(this.c, false);
        q r12 = this.k;
        Intrinsics.e(r12);
        r12.setAttachSearchGifPopupWindow$emotion_base_release(this);
    L5:
        setContentView(r9);
        setWidth(a1.f().m());
        setHeight(a1.f().e());
        setAnimationStyle(R.style.EmoticonGifSearchPopupAnimation);
        setFocusable(true);
        setOutsideTouchable(true);
        setInputMethodMode(1);
        setSoftInputMode(32);
        update();
        setBackgroundDrawable(new ColorDrawable(x0.b(R.color.white)));
        this.i.getSearchFab$emotion_base_release().setVisibility(8);
        View r13 = r2.findViewById(R.id.iv_back);
        Intrinsics.checkNotNullExpressionValue(r13, "searchBar.findViewById(R.id.iv_back)");
        ImageView r14 = (ImageView) r13;
        this.e = r14;
        if (e0.i() == false) goto L8;
        r14.setRotation(180.0f);
    L8:
        View r15 = r2.findViewById(R.id.et_search);
        Intrinsics.checkNotNullExpressionValue(r15, "searchBar.findViewById(R.id.et_search)");
        this.f = (EditText) r15;
        View r16 = r2.findViewById(R.id.iv_del);
        Intrinsics.checkNotNullExpressionValue(r16, "searchBar.findViewById(R.id.iv_del)");
        this.g = r16;
        q();
        this.m = new com.yy.hiyo.emotion.base.gif.widget.f(this);
    }

    public static /* synthetic */ void a(q r0, k r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void b(k r0, View r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void c(k r0, View r1) {
        t(r0, r1);
    }

    public static /* synthetic */ void d(k r0) {
        p(r0);
    }

    public static /* synthetic */ void e(k r0, View r1) {
        s(r0, r1);
    }

    public static final /* synthetic */ void f(k r0, int r1) {
        r0.m(r1);
    }

    public static final /* synthetic */ View g(k r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.emotion.base.gif.widget.c h(k r0) {
        return r0.i;
    }

    public static final /* synthetic */ String i(k r0) {
        return r0.h;
    }

    public static final /* synthetic */ void j(k r0) {
        r0.o();
    }

    public static final /* synthetic */ void k(k r0, String r1) {
        r0.h = r1;
    }

    private final void m(int r2) {
        int r0 = ViewConfiguration.get(this.a).getScaledTouchSlop();
        if (r2 > 0) goto L5;
        return;
    L5:
        if (Math.abs(r2) <= r0) goto L9;
        a0.b(this.a, this.f);
        return;
    }

    private final void o() {
        u.Y(this.m);
        u.X(this.m, 500);
    }

    private static final void p(k r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (p1.G(r2.h) == false) goto L6;
        r2.x();
        r2.i.getGridView$emotion_base_release().h();
        ((com.yy.hiyo.emotion.base.gif.presenter.b) r2.i.getPresenter()).n(r2.h, true);
        return;
    }

    private final void q() {
        this.i.getGridView$emotion_base_release().setOnLoadMoreListener(new c(this));
        this.i.getGridView$emotion_base_release().setOnItemClickListener(new d(this));
        this.i.getErrorView$emotion_base_release().setOnClickListener(new h(this));
        this.e.setOnClickListener(new i(this));
        this.g.setOnClickListener(new j(this));
        this.f.addTextChangedListener(new e(this));
        this.i.getGridView$emotion_base_release().addOnScrollListener(new f(this));
        q r0 = this.k;
        if (r0 == null) goto L8;
        GifRecyclerView r1 = r0.getGridView$emotion_base_release();
        if (r1 == null) goto L9;
        r1.addOnScrollListener(new g(this));
        return;
    L9:
        return;
    }

    private static final void r(k r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (p1.G(r1.h) == false) goto L6;
        r1.i.getGridView$emotion_base_release().h();
        r1.i.getErrorView$emotion_base_release().setVisibility(8);
        ((com.yy.hiyo.emotion.base.gif.presenter.b) r1.i.getPresenter()).n(r1.h, true);
        return;
    }

    private static final void s(k r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        GifEventHandler r3 = r1.b.a();
        if (r3 == null) goto L5;
        r3.e(1);
    L5:
        r1.dismiss();
    }

    private static final void t(k r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f.setText("");
        GifEventHandler r3 = r1.b.a();
        if (r3 == null) goto L6;
        r3.e(2);
        return;
    }

    private static final void v(q r1, k r2) {
        Intrinsics.checkNotNullParameter(r1, "$rootView");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        a0.d(r1.getContext(), r2.f);
    }

    private final void w() {
        if (this.i.getVisibility() != 8) goto L6;
        View r0 = getContentView();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r0).removeView(this.k);
        this.i.setVisibility(0);
        return;
    }

    private final void x() {
        if (this.l == true) goto L20;
        q r0 = this.k;
        if (r0 == null) goto L21;
        this.l = true;
        com.yy.hiyo.emotion.base.gif.bean.a r1 = this.c;
        if (r1 == null) goto L10;
        Intrinsics.e(r0);
        r1.d(r0.getPresenter().a());
    L10:
        com.yy.hiyo.emotion.base.gif.bean.a r2 = this.c;
        if (r2 == null) goto L14;
        q r3 = this.k;
        Intrinsics.e(r3);
        r2.e(r3.getPresenter().e());
    L14:
        com.yy.hiyo.emotion.base.gif.bean.a r4 = this.c;
        if (r4 == null) goto L18;
        q r5 = this.k;
        Intrinsics.e(r5);
        r4.c(r5.getGridView$emotion_base_release().g());
    L18:
        w();
        return;
    L21:
        return;
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        com.yy.hiyo.emotion.base.gif.d r0 = this.b.c();
        if (r0 == null) goto L5;
        r0.a(false);
    L5:
        q r1 = this.j;
        if (r1 == null) goto L8;
        r1.p0(this.c, true);
    L8:
        a0.b(getContentView().getContext(), this.f);
        super.dismiss();
    }

    @TargetApi(17)
    public final boolean l() {
        Context r0 = this.a;
        if ((r0 instanceof Activity) == true) goto L5;
    L8:
        Context r1 = this.a;
        if ((r1 instanceof Activity) == true) goto L11;
        return true;
    L11:
        if (((Activity) r1).isDestroyed() == false) goto L16;
        com.yy.base.logger.m.w("SearchGifPopupWindow", "activity is isDestroyed", new Object[0]);
        return false;
    L16:
        return true;
    L5:
        if (((Activity) r0).isFinishing() == false) goto L8;
        com.yy.base.logger.m.w("SearchGifPopupWindow", "activity is finishing", new Object[0]);
        return false;
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.gif.a n() {
        return this.b;
    }

    public final void u(@NotNull final q r5) {
        Intrinsics.checkNotNullParameter(r5, "rootView");
        if (isShowing() == false) goto L6;
        return;
    L6:
        if (l() == false) goto L18;
        this.j = r5;
        showAtLocation(r5, 80, 0, 0);     // Catch: Exception -> L13
        com.yy.hiyo.emotion.base.gif.d r0 = this.b.c();     // Catch: Exception -> L13
        if (r0 == null) goto L11;
        r0.a(true);     // Catch: Exception -> L13
    L11:
        this.f.requestFocus();     // Catch: Exception -> L13
        this.f.post(new com.yy.hiyo.emotion.base.gif.widget.g(r5, this));     // Catch: Exception -> L13
        ((com.yy.hiyo.emotion.base.gif.presenter.b) this.i.getPresenter()).k();     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.w("SearchGifPopupWindow", "SearchGifPopupWindow showAtLocation fail", new Object[]{e});
        return;
    }
}
