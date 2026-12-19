package com.yy.hiyo.emotion.base.gif.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.annotation.UiThread;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import com.yy.hiyo.emotion.base.gif.provider.GifProviderManager;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends PopupWindow {

    @NotNull
    public static final a x = null;

    @NotNull
    private final Context a;

    @Nullable
    private EditText b;

    @Nullable
    private View c;

    @NotNull
    private final com.yy.hiyo.emotion.base.gif.d d;

    @NotNull
    private String e;

    @NotNull
    private String f;

    @Nullable
    private RecyclerView g;

    @Nullable
    private LinearLayout h;

    @Nullable
    private com.yy.hiyo.emotion.base.gif.adapter.a i;

    @NotNull
    private final com.yy.hiyo.emotion.base.gif.provider.a j;
    private boolean k;
    private final int l;
    private final int m;
    private final int n;
    private final int o;
    private final int p;
    private int q;
    private boolean r;

    @Nullable
    private Integer s;
    private boolean t;

    @Nullable
    private InterfaceC1814b u;

    @NotNull
    private final h v;

    @NotNull
    private final Runnable w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.emotion.base.gif.widget.b$b, reason: collision with other inner class name */
    public interface InterfaceC1814b {
        void a();

        void b();

        void onShow();
    }

    public static final class c implements View.OnAttachStateChangeListener {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "v");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "v");
            if (this.a.isShowing() == false) goto L6;
            this.a.dismiss();
            return;
        }
    }

    public static final class d implements com.yy.hiyo.emotion.base.gif.provider.b<List<? extends GifSet>> {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.gif.provider.b
        public /* bridge */ /* synthetic */ void a(List<? extends GifSet> r1, String r2) {
            b(r1, r2);
        }

        public void b(@Nullable List<GifSet> r2, @Nullable String r3) {
            if (Intrinsics.c(b.g(this.a), b.f(this.a)) == true) goto L5;
            return;
        L5:
            b.j(this.a, r2);
        }

        @Override // com.yy.hiyo.emotion.base.gif.provider.b
        @UiThread
        public void onFailed(int r1, @Nullable String r2) {
            com.yy.hiyo.emotion.base.gif.provider.b.a.a(this, r1, r2);
        }
    }

    public static final class e extends RecyclerView.l {
        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            if (r4.getChildAdapterPosition(r3) < 1) goto L5;
            r2.set(w0.d(4.0f), 0, 0, 0);
            return;
        L5:
            r2.set(0, 0, 0, 0);
        }
    }

    public static final class f implements com.yy.hiyo.emotion.base.gif.widget.e.a {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.e.a
        public void a(@NotNull View r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "v");
            com.yy.hiyo.emotion.base.gif.adapter.a r4 = b.e(this.a);
            Intrinsics.e(r4);
            GifSet r5 = r4.s().get(r3);
            Intrinsics.checkNotNullExpressionValue(r5, "fastSearchGifGridAdapter!!.gifs[position]");
            com.yy.hiyo.emotion.base.gif.d r6 = b.d(this.a);
            r6.b(r5);
            InterfaceC1814b r7 = this.a.m();
            if (r7 == null) goto L5;
            r7.a();
        L5:
            EditText r8 = b.b(this.a);
            if (r8 == null) goto L10;
            Editable r9 = r8.getText();
            if (r9 == null) goto L10;
            r9.clear();
        L10:
            this.a.dismiss();
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.e.a
        public void b(@NotNull View r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "v");
        }
    }

    public static final class g extends RecyclerView.q {
        final /* synthetic */ b a;

        g(b r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrolled(r2, r3, r4);
            int r5 = Math.abs(r3);
            RecyclerView r6 = b.c(this.a);
            Intrinsics.e(r6);
            if (r5 <= ViewConfiguration.get(r6.getContext()).getScaledTouchSlop()) goto L8;
            InterfaceC1814b r7 = this.a.m();
            if (r7 == null) goto L9;
            r7.b();
            return;
        L9:
            return;
        }
    }

    public static final class h implements TextWatcher {
        final /* synthetic */ b a;

        h(b r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable r5) {
            Intrinsics.checkNotNullParameter(r5, "s");
            b.i(this.a, kotlin.text.h.f1(r5.toString()).toString());
            if (p1.G(b.f(this.a)) == false) goto L17;
            boolean r6 = false;
            boolean r1 = com.yy.hiyo.emotion.base.utils.c.a.a(b.f(this.a), "[🀀-🏿]|[🐀-\u1f7ff]|[☀-⟿]|[🤀-🧿]|/[^/]+/");     // Catch: Exception -> L7
        L8:
            if (r1 == false) goto L21;
        L9:
            this.a.dismiss();
            return;
        L21:
            r6 = com.yy.hiyo.emotion.base.utils.c.a.a(b.f(this.a), "[\\p{P}\\p{S}\\p{Z}]");     // Catch: Exception -> L13
        L14:
            if (r6 == true) goto L9;
            b.h(this.a);
            return;
        L13:
            com.yy.base.logger.m.d("FastSearchGifPopupWindow", "matcher punctuation fail", new Object[0]);
        L7:
            com.yy.base.logger.m.d("FastSearchGifPopupWindow", "matcher emoji fail", new Object[0]);
            r1 = false;
            goto L8
        L17:
            this.a.dismiss();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
            b r5 = this.a;
            EditText r6 = b.b(r5);
            if (r6 == null) goto L5;
            Integer r7 = Integer.valueOf(r6.getLineCount());
        L6:
            r5.s(r7);
            return;
        L5:
            r7 = null;
            goto L6
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
            EditText r5 = b.b(this.a);
            if (r5 == null) goto L5;
            Integer r6 = Integer.valueOf(r5.getLineCount());
        L7:
            if (Intrinsics.c(r6, this.a.l()) == true) goto L10;
            this.a.s(r6);
            this.a.r(true);
            this.a.dismiss();
            return;
        L10:
            return;
        L5:
            r6 = null;
            goto L7
        }
    }

    static {
        x = new a(null);
    }

    public b(@NotNull Context r2, @Nullable EditText r3, @Nullable View r4, @NotNull com.yy.hiyo.emotion.base.gif.d r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r5, "delegate");
        super(r2);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = "";
        this.f = "";
        this.j = GifProviderManager.a.a(1);
        this.l = w0.d(72.0f);
        this.m = w0.d(212.0f);
        this.n = w0.d(114.0f);
        this.o = w0.d(6.0f);
        this.p = w0.d(10.0f);
        this.s = 0;
        h r6 = new h(this);
        this.v = r6;
        EditText r7 = this.b;
        if (r7 == null) goto L5;
        r7.addTextChangedListener(r6);
    L5:
        this.w = new com.yy.hiyo.emotion.base.gif.widget.a(this);
    }

    public static /* synthetic */ void a(b r0) {
        q(r0);
    }

    public static final /* synthetic */ EditText b(b r0) {
        return r0.b;
    }

    public static final /* synthetic */ RecyclerView c(b r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.emotion.base.gif.d d(b r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.hiyo.emotion.base.gif.adapter.a e(b r0) {
        return r0.i;
    }

    public static final /* synthetic */ String f(b r0) {
        return r0.e;
    }

    public static final /* synthetic */ String g(b r0) {
        return r0.f;
    }

    public static final /* synthetic */ void h(b r0) {
        r0.p();
    }

    public static final /* synthetic */ void i(b r0, String r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void j(b r0, List r1) {
        r0.w(r1);
    }

    private final void n() {
        if (this.k == false) goto L5;
        return;
    L5:
        this.k = true;
        View r0 = this.c;
        if (r0 == null) goto L9;
        r0.addOnAttachStateChangeListener(new c(this));
    L9:
        if (Build.VERSION.SDK_INT < 22) goto L11;
        setAttachedInDecor(false);
    L11:
        setAnimationStyle(R.style.Animation_PopUpMenu_Right);
        setBackgroundDrawable(new ColorDrawable(x0.b(R.color.white)));
    }

    private final void p() {
        u.Y(this.w);
        u.X(this.w, 500);
    }

    private static final void q(b r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (p1.G(r4.e) == false) goto L5;
        String r0 = r4.e;
        r4.f = r0;
        r4.j.a(20, "0", r0, new d(r4));
        return;
    L5:
        r4.dismiss();
    }

    private final void u() {
        YYLinearLayout r0 = new YYLinearLayout(this.a);
        this.h = r0;
        Intrinsics.e(r0);
        r0.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        LinearLayout r1 = this.h;
        Intrinsics.e(r1);
        r1.setOrientation(1);
        setContentView(this.h);
        this.g = new YYRecyclerView(this.a, "FastSearchGifPopupWindow");
        LinearLayout r2 = this.h;
        Intrinsics.e(r2);
        r2.addView(this.g);
        RecyclerView r3 = this.g;
        Intrinsics.e(r3);
        r3.setLayoutManager(new LinearLayoutManager(this.a, 0, false));
        this.i = new com.yy.hiyo.emotion.base.gif.adapter.a();
        RecyclerView r4 = this.g;
        Intrinsics.e(r4);
        r4.setAdapter(this.i);
        RecyclerView r5 = this.g;
        Intrinsics.e(r5);
        r5.setLayoutParams(new LinearLayout.LayoutParams(-2, this.l));
        RecyclerView r6 = this.g;
        Intrinsics.e(r6);
        int r7 = this.p;
        int r8 = this.o;
        r6.setPadding(r7, r8, r7, r8);
        RecyclerView r9 = this.g;
        Intrinsics.e(r9);
        r9.addItemDecoration(new e());
        RecyclerView r10 = this.g;
        Intrinsics.e(r10);
        r10.addOnItemTouchListener(new com.yy.hiyo.emotion.base.gif.widget.e(this.a, new f(this)));
        RecyclerView r11 = this.g;
        Intrinsics.e(r11);
        r11.addOnScrollListener(new g(this));
    }

    private final void v(List<GifSet> r11) {
        View r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.h != null) goto L8;
        u();
    L8:
        if (r11.size() < 2) goto L10;
        int r1 = this.m;
    L11:
        setWidth(r1);
        setHeight(this.l);
        if (this.q != getWidth()) goto L16;
        if (this.t == true) goto L16;
    L18:
        showAsDropDown(this.c, r0.getWidth() - getWidth(), (-r0.getHeight()) - getHeight());
        update();
    L19:
        com.yy.hiyo.emotion.base.gif.adapter.a r2 = this.i;
        Intrinsics.e(r2);
        r2.v(r11, true);
        RecyclerView r12 = this.g;
        Intrinsics.e(r12);
        r12.scrollToPosition(0);
        InterfaceC1814b r13 = this.u;
        if (r13 == null) goto L24;
        r13.onShow();
        return;
    L24:
        return;
    L16:
        if (isShowing() == false) goto L18;
        this.q = getWidth();
        this.t = false;
        update(this.c, r0.getWidth() - getWidth(), (-r0.getHeight()) - getHeight(), getWidth(), getHeight());
        goto L19
    L10:
        r1 = this.n;
        goto L11
    }

    private final void w(List<GifSet> r2) {
        View r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (ViewCompat.a0(r0) == true) goto L7;
        return;
    L7:
        if (r2 != null) goto L9;
    L11:
        dismiss();
        return;
    L9:
        if ((!r2.isEmpty()) == false) goto L11;
        n();
        v(r2);
    }

    public final void k() {
        if (this.r == false) goto L8;
        this.r = false;
        EditText r0 = this.b;
        if (r0 == null) goto L9;
        r0.addTextChangedListener(this.v);
        return;
    L9:
        return;
    }

    @Nullable
    public final Integer l() {
        return this.s;
    }

    @Nullable
    public final InterfaceC1814b m() {
        return this.u;
    }

    public final void o() {
        this.r = true;
        EditText r0 = this.b;
        if (r0 == null) goto L6;
        r0.removeTextChangedListener(this.v);
        return;
    }

    public final void r(boolean r1) {
        this.t = r1;
    }

    public final void s(@Nullable Integer r1) {
        this.s = r1;
    }

    public final void t(@Nullable InterfaceC1814b r1) {
        this.u = r1;
    }
}
