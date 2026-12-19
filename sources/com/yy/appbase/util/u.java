package com.yy.appbase.util;

import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class u {

    @NotNull
    public static final u a = null;
    private static int b;
    private static int c;
    private static int d;
    private static int e;
    private static int f;

    public static final class a implements DefaultWindow.a {
        a() {
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            com.yy.framework.core.ui.q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            com.yy.framework.core.ui.q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            com.yy.framework.core.ui.q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void e(DefaultWindow r1) {
            com.yy.framework.core.ui.q.i(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            com.yy.framework.core.ui.q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            com.yy.framework.core.ui.q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            com.yy.framework.core.ui.q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            com.yy.framework.core.ui.q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void n(@Nullable DefaultWindow r8) {
            u r0 = u.a;
            if (u.d(r0) == false) goto L27;
            if (r8 != null) goto L6;
            return;
        L6:
            if (Intrinsics.c(r8.getName(), "ChannelWindow") == false) goto L8;
            return;
        L8:
            if (Intrinsics.c(r8.getName(), "Profile") == true) goto L30;
            String r1 = r8.getName();
            Intrinsics.checkNotNullExpressionValue(r1, "it.name");
            String r2 = r1.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            int r6 = 0;
            if (kotlin.text.h.U(r2, "game", false, 2, null) == false) goto L16;
            if (u.c(r0) == true) goto L16;
            return;
        L16:
            if (p1.G(r8.getName()) == true) goto L18;
        L21:
            int r3 = d1.l("window_release_delay_time", 500);
            if (r3 < 0) goto L25;
            r6 = r3;
        L25:
            String r4 = r8.getName();
            Intrinsics.checkNotNullExpressionValue(r4, "it.name");
            r0.y(r4, null, r8, true, r6);
            return;
        L18:
            if (com.yy.appbase.unifyconfig.config.opt.crash.a.k(r8.getName()) == false) goto L21;
            com.yy.base.logger.m.l("RemoveViewUtils", '[' + r8.getName() + "] detach, force not releasePage!", new Object[0]);
            return;
        L30:
            return;
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            com.yy.framework.core.ui.q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            com.yy.framework.core.ui.q.j(this, r1);
        }
    }

    public static final class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "v");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r6) {
            Intrinsics.checkNotNullParameter(r6, "v");
        L8:
            th = move-exception;
            com.yy.base.logger.m.c("RemoveViewUtils", "recycleView error", th, new Object[0]);
        L16:
            r6.destroyDrawingCache();     // Catch: Throwable -> L12
        L14:
            r6.removeOnAttachStateChangeListener(this);
            return;
        L12:
            th = move-exception;
            com.yy.base.logger.m.c("RemoveViewUtils", "recycleView error", th, new Object[0]);
            goto L14
        L4:
            if (r6.getBackground() == null) goto L6;
            r6.getBackground().setCallback(null);     // Catch: Throwable -> L8
        L6:
            r6.setBackground(null);     // Catch: Throwable -> L8
            goto L16
        }
    }

    static {
        a = new u();
        b = -1;
        c = -1;
        d = -1;
        e = -1;
        f = -1;
        DefaultWindow.addGlobalMonitor(new a());
    }

    private u() {
    }

    private final int A(ViewGroup r7, boolean r8) {
        int r0 = 0;
        if (r7 != null) goto L5;
        return 0;
    L5:
        Object r1 = r7.getTag(R.id.yy_not_auto_remove_all_views);
        if (r1 != null) goto L8;
    L12:
        Iterator<View> r2 = com.yy.weight.extensions.l.b(r7).iterator();
    L14:
        if (r2.hasNext() == false) goto L41;
        View r3 = r2.next();
        if ((r3 instanceof ViewGroup) == true) goto L17;
        r0 = r0 + 1;
        a.E(r3);
        r3.setTag(R.id.yy_be_removed_by_recycle, Boolean.TRUE);
        goto L14
    L17:
        if (r8 == true) goto L18;
        ((ViewGroup) r3).clearChildFocus(r3);     // Catch: Exception -> L21
    L23:
        ViewGroup r4 = (ViewGroup) r3;
        if (a.k() == true) goto L25;
        r4.removeAllViews();
        goto L14
    L25:
        r4.removeAllViewsInLayout();
    L21:
        e = move-exception;
        com.yy.base.logger.m.e("RemoveViewUtils", e);
        goto L23
    L18:
        r0 = r0 + a.A((ViewGroup) r3, true);
        goto L14
    L41:
    L36:
        th = move-exception;
        com.yy.base.logger.m.e("RemoveViewUtils", th);
    L38:
        return r0;
    L29:
        if ((r7 instanceof AdapterView) == true) goto L38;
        E(r7);     // Catch: Throwable -> L36
        if (k() == false) goto L33;
        r7.removeAllViewsInLayout();     // Catch: Throwable -> L36
    L34:
        r7.setTag(R.id.yy_be_removed_by_recycle, Boolean.TRUE);     // Catch: Throwable -> L36
        goto L38
    L33:
        r7.removeAllViews();     // Catch: Throwable -> L36
        goto L34
    L8:
        if ((r1 instanceof Boolean) == false) goto L12;
        if (((Boolean) r1).booleanValue() == false) goto L12;
        return 0;
    }

    private final int D(View r6, boolean r7, int r8) {
        int r1 = 0;
        if ((r6 instanceof ViewGroup) == true) goto L5;
        return 0;
    L5:
        Object r0 = r6.getTag(R.id.yy_not_auto_remove_all_views);
        if (r0 != null) goto L8;
    L12:
        ArrayList r2 = new ArrayList(5);
        ViewGroup r9 = (ViewGroup) r6;
        int r3 = r9.getChildCount();
        int r4 = 0;
    L13:
        if (r4 >= r3) goto L15;
        r2.add(r9.getChildAt(r4));
        r4 = r4 + 1;
        goto L13
    L15:
        Iterator r10 = r2.iterator();
    L17:
        if (r10.hasNext() == false) goto L23;
        View r5 = (View) r10.next();
        if ((r5 instanceof ViewGroup) == true) goto L20;
        r1 = r1 + 1;
        goto L17
    L20:
        if (r7 == false) goto L17;
        r1 = r1 + a.D(r5, true, r8);
        goto L17
    L23:
        return r1;
    L8:
        if ((r0 instanceof Boolean) == false) goto L12;
        if (((Boolean) r0).booleanValue() == false) goto L12;
        return 0;
    }

    private final void E(View r4) {
        if (l() == true) goto L9;
        if (r4 != null) goto L6;
        return;
    L6:
        if ((r4 instanceof RecyclerView) == false) goto L41;
        a.t((RecyclerView) r4, false);
        return;
    L41:
        return;
    L9:
        if (r4 != null) goto L11;
        return;
    L11:
        if (r4.getContext() != null) goto L13;
        return;
    L13:
        u r0 = a;
        r0.v(r4);
        if ((r4 instanceof ImageView) == false) goto L19;
        if ((r4 instanceof YYImageView) == true) goto L19;
        r0.p((ImageView) r4);
    L19:
        if ((r4 instanceof TextView) == false) goto L22;
        r0.u((TextView) r4);
    L22:
        if ((r4 instanceof ProgressBar) == false) goto L25;
        r0.s((ProgressBar) r4);
    L25:
        if ((r4 instanceof ListView) == false) goto L28;
        r0.r((ListView) r4);
    L28:
        if ((r4 instanceof RecyclerView) == false) goto L31;
        r0.t((RecyclerView) r4, true);
    L31:
        if ((r4 instanceof FrameLayout) == false) goto L34;
        r0.o((FrameLayout) r4);
    L34:
        if ((r4 instanceof LinearLayout) == false) goto L37;
        r0.q((LinearLayout) r4);
    L37:
        if ((r4 instanceof ConstraintLayout) == false) goto L43;
        r0.n((ConstraintLayout) r4);
        return;
    }

    public static /* synthetic */ void a(View r0) {
        w(r0);
    }

    public static /* synthetic */ void b(ArrayList r0, boolean r1, Ref$LongRef r2, String r3, Ref$IntRef r4, View r5) {
        z(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ boolean c(u r0) {
        return r0.e();
    }

    public static final /* synthetic */ boolean d(u r0) {
        return r0.m();
    }

    private final boolean e() {
        if (e != (-1)) goto L9;
        if (d1.l("game_window_recycle", 1) != 1) goto L7;
        e = 1;
        goto L9
    L7:
        e = 0;
    L9:
        if (e != 1) goto L12;
        return true;
    L12:
        return false;
    }

    private final boolean f() {
        if (f != (-1)) goto L6;
        f = d1.l("clearAnimWhenViewRecycle2", 0);
    L6:
        if (f != 1) goto L9;
        return true;
    L9:
        return false;
    }

    private final void g(TextView r4) {
        if (r4 != null) goto L11;
        return;
    L11:
        r4.setHint("");     // Catch: Throwable -> L8
        Field r0 = TextView.class.getDeclaredField("mListeners");     // Catch: Throwable -> L8
        r0.setAccessible(true);     // Catch: Throwable -> L8
        Object r5 = r0.get(r4);     // Catch: Throwable -> L8
        if ((r5 instanceof ArrayList) == false) goto L13;
        ((ArrayList) r5).clear();     // Catch: Throwable -> L8
        return;
    L13:
        return;
    L8:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "fixTextWatcherLeak error", th, new Object[0]);
    }

    private final ArrayList<ViewGroup> h(View r3, boolean r4) {
        ArrayList<ViewGroup> r0 = new ArrayList();
        if ((r3 instanceof ViewGroup) == true) goto L5;
        return r0;
    L5:
        i((ViewGroup) r3, r4, r0);
        return r0;
    }

    private final void i(ViewGroup r3, boolean r4, ArrayList<ViewGroup> r5) {
        Object r0 = r3.getTag(R.id.yy_not_auto_remove_all_views);
        if (r0 != null) goto L5;
    L9:
        r5.add(r3);
        Iterator<View> r6 = com.yy.weight.extensions.l.b(r3).iterator();
    L11:
        if (r6.hasNext() == false) goto L16;
        View r1 = r6.next();
        if ((r1 instanceof ViewGroup) == false) goto L11;
        if (r4 == false) goto L11;
        a.i((ViewGroup) r1, r4, r5);
        goto L11
    L16:
        return;
    L5:
        if ((r0 instanceof Boolean) == false) goto L9;
        if (((Boolean) r0).booleanValue() == false) goto L9;
    }

    @JvmStatic
    public static final boolean j(@Nullable View r2) {
        if (r2 != null) goto L5;
        return true;
    L5:
        Object r3 = r2.getTag(R.id.yy_be_removed_by_recycle);
        if ((r3 instanceof Boolean) == true) goto L8;
    L10:
        return false;
    L8:
        if (((Boolean) r3).booleanValue() == false) goto L10;
        return true;
    }

    private final boolean k() {
        if (d != (-1)) goto L9;
        if (d1.l("call_layout_remove_api", 1) != 1) goto L7;
        d = 1;
        goto L9
    L7:
        d = 0;
    L9:
        if (d != 1) goto L12;
        return true;
    L12:
        return false;
    }

    private final boolean l() {
        if (b != (-1)) goto L9;
        if (d1.l("unbind_layout", 1) != 1) goto L7;
        b = 1;
        goto L9
    L7:
        b = 0;
    L9:
        if (b != 1) goto L12;
        return true;
    L12:
        return false;
    }

    private final boolean m() {
        if (c != (-1)) goto L9;
        if (d1.l("window_recycle", 1) != 1) goto L7;
        c = 1;
        goto L9
    L7:
        c = 0;
    L9:
        if (c != 1) goto L12;
        return true;
    L12:
        return false;
    }

    private final void n(ConstraintLayout r4) {
        if (r4 != null) goto L9;
        return;
    L9:
        r4.setOnConstraintsChanged(null);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleConstraintLayout error", th, new Object[0]);
    }

    private final void o(FrameLayout r4) {
        if (r4 == null) goto L12;
        Drawable r0 = r4.getForeground();     // Catch: Throwable -> L7
        if (r0 == null) goto L13;
        r0.setCallback(null);     // Catch: Throwable -> L7
        r4.setForeground(null);     // Catch: Throwable -> L7
        return;
    L13:
        return;
    L7:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleFrameLayout error", th, new Object[0]);
        return;
    }

    private final void p(ImageView r4) {
        if (r4 == null) goto L13;
        Drawable r0 = r4.getDrawable();     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.setCallback(null);     // Catch: Throwable -> L8
    L6:
        r4.setImageDrawable(null);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleImageView error", th, new Object[0]);
        return;
    }

    private final void q(LinearLayout r4) {
        if (r4 == null) goto L12;
        Drawable r0 = r4.getDividerDrawable();     // Catch: Throwable -> L7
        if (r0 == null) goto L13;
        r0.setCallback(null);     // Catch: Throwable -> L7
        r4.setDividerDrawable(null);     // Catch: Throwable -> L7
        return;
    L13:
        return;
    L7:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleLinearLayout error", th, new Object[0]);
        return;
    }

    private final void r(ListView r7) {
        if (r7 != null) goto L38;
        return;
    L38:
        Drawable r4 = r7.getSelector();     // Catch: Throwable -> L9
        if (r4 == null) goto L36;
        r4.setCallback(null);     // Catch: Throwable -> L9
    L36:
    L15:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleListView error", th, new Object[0]);
    L44:
        r7.setOnScrollListener(null);     // Catch: Throwable -> L19
    L40:
        r7.setOnItemClickListener(null);     // Catch: Throwable -> L23
    L34:
        r7.setOnItemLongClickListener(null);     // Catch: Throwable -> L27
    L42:
        r7.setOnItemSelectedListener(null);     // Catch: Throwable -> L31
        return;
    L31:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleListView error", th, new Object[0]);
        return;
    L27:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleListView error", th, new Object[0]);
    L23:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleListView error", th, new Object[0]);
    L19:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleListView error", th, new Object[0]);
        goto L40
    L12:
        if (r7.getAdapter() == null) goto L44;
        r7.setAdapter(null);     // Catch: Throwable -> L15
    L9:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleListView error", th, new Object[0]);
        goto L36
    }

    private final void s(ProgressBar r7) {
        if (r7 != null) goto L18;
        return;
    L18:
        Drawable r4 = r7.getProgressDrawable();     // Catch: Throwable -> L9
        if (r4 == null) goto L20;
        r7.setProgressDrawable(null);     // Catch: Throwable -> L9
        r4.setCallback(null);     // Catch: Throwable -> L9
    L20:
        Drawable r5 = r7.getIndeterminateDrawable();     // Catch: Throwable -> L15
        if (r5 == null) goto L23;
        r7.setIndeterminateDrawable(null);     // Catch: Throwable -> L15
        r5.setCallback(null);     // Catch: Throwable -> L15
        return;
    L23:
        return;
    L15:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleProgressBar error", th, new Object[0]);
        return;
    L9:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleProgressBar error", th, new Object[0]);
        goto L20
    }

    private final void t(RecyclerView r7, boolean r8) {
        if (r7 != null) goto L33;
        return;
    L33:
    L9:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleRecyclerView error", th, new Object[0]);
    L31:
        r7.getRecycledViewPool().b();     // Catch: Throwable -> L13
    L15:
        if (r8 == false) goto L40;
        r7.setRecyclerListener(null);     // Catch: Throwable -> L18
    L35:
        r7.clearOnChildAttachStateChangeListeners();     // Catch: Throwable -> L22
    L29:
        r7.clearOnScrollListeners();     // Catch: Throwable -> L26
        return;
    L26:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleRecyclerView error", th, new Object[0]);
        return;
    L22:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleRecyclerView error", th, new Object[0]);
    L18:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleRecyclerView error", th, new Object[0]);
        goto L35
    L40:
        return;
    L13:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleRecyclerView error", th, new Object[0]);
        goto L15
    L6:
        if (r7.getAdapter() == null) goto L31;
        r7.setAdapter(null);     // Catch: Throwable -> L9
        goto L31
    }

    private final void u(TextView r7) {
        if (r7 != null) goto L18;
        return;
    L18:
        Drawable[] r1 = r7.getCompoundDrawables();     // Catch: Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r1, "it.compoundDrawables");     // Catch: Throwable -> L15
        int r2 = r1.length;     // Catch: Throwable -> L15
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L11;
        Drawable r5 = r1[r3];     // Catch: Throwable -> L15
        if (r5 == null) goto L10;
        r5.setCallback(null);     // Catch: Throwable -> L15
    L10:
        r3 = r3 + 1;     // Catch: Throwable -> L15
        goto L6
    L11:
        r7.setCompoundDrawables(null, null, null, null);     // Catch: Throwable -> L15
        r7.setOnEditorActionListener(null);     // Catch: Throwable -> L15
        r7.setKeyListener(null);     // Catch: Throwable -> L15
        r7.setMovementMethod(null);     // Catch: Throwable -> L15
        if ((r7 instanceof EditText) == false) goto L24;
        a.g(r7);     // Catch: Throwable -> L15
        return;
    L24:
        return;
    L15:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleTextView error", th, new Object[0]);
    }

    private final void v(final View r7) {
        if (r7 != null) goto L60;
        return;
    L60:
    L14:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleView error", th, new Object[0]);
    L53:
        r7.setOnClickListener(null);     // Catch: Throwable -> L19
    L64:
        r7.setOnCreateContextMenuListener(null);     // Catch: Throwable -> L23
    L57:
        r7.setOnFocusChangeListener(null);     // Catch: Throwable -> L27
    L51:
        r7.setOnKeyListener(null);     // Catch: Throwable -> L31
    L62:
        r7.setOnLongClickListener(null);     // Catch: Throwable -> L35
    L55:
        r7.setOnClickListener(null);     // Catch: Throwable -> L39
    L49:
        r7.setOnTouchListener(null);     // Catch: Throwable -> L43
    L46:
        if (r7.getBackground() == null) goto L67;
        r7.addOnAttachStateChangeListener(new b());
        return;
    L67:
        return;
    L43:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleView error", th, new Object[0]);
    L39:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleView error", th, new Object[0]);
    L35:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleView error", th, new Object[0]);
    L31:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleView error", th, new Object[0]);
    L27:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleView error", th, new Object[0]);
    L23:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleView error", th, new Object[0]);
    L19:
        th = move-exception;
        com.yy.base.logger.m.c("RemoveViewUtils", "recycleView error", th, new Object[0]);
        goto L64
    L6:
        if (a.f() == false) goto L11;
        if (r7.getAnimation() == null) goto L11;
        com.yy.base.taskexecutor.u.X(new t(r7), 0);     // Catch: Throwable -> L14
    L59:
    L11:
        if (r7.getAnimation() == null) goto L59;
        r7.clearAnimation();     // Catch: Throwable -> L14
        goto L59
    }

    private static final void w(View r1) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        r1.clearAnimation();
    }

    private static final void z(ArrayList r6, boolean r7, Ref$LongRef r8, String r9, Ref$IntRef r10, View r11) {
        Intrinsics.checkNotNullParameter(r6, "$viewGroups");
        Intrinsics.checkNotNullParameter(r8, "$consumeTimeByGet");
        Intrinsics.checkNotNullParameter(r9, "$tag");
        Intrinsics.checkNotNullParameter(r10, "$allNum");
        long r0 = SystemClock.uptimeMillis();
        int r12 = a.B(r6, r7);
        long r2 = (SystemClock.uptimeMillis() - r0) + r8.element;
        i.c("ReleasePage_" + r9, r12, r2);
        if (com.yy.base.utils.g.e() == false) goto L5;
        com.yy.base.logger.m.l("RemoveViewUtils", "%s remove views:%d, allViews:%d, from:%s! comsume time:%s", new Object[]{r9, Integer.valueOf(r12), Integer.valueOf(r10.element), r11, Long.valueOf(r2)});
        return;
    L5:
        com.yy.base.logger.m.l("RemoveViewUtils", "%s remove views:%d! comsume time:%s", new Object[]{r9, Integer.valueOf(r12), Long.valueOf(r2)});
    }

    public final int B(@Nullable ArrayList<ViewGroup> r7, boolean r8) {
        if (r7 != null) goto L5;
    L20:
        return 0;
    L5:
        if (r7.size() <= 0) goto L20;
        int r1 = r7.size();
        Iterator<T> r9 = r7.iterator();
        int r2 = 0;
        int r3 = 0;
    L9:
        if (r9.hasNext() == false) goto L17;
        ViewGroup r4 = (ViewGroup) r9.next();
        if (r4 == null) goto L13;
        Object r5 = r4.getTag(R.id.yy_be_removed_by_recycle);
    L14:
        if (r5 != null) goto L9;
        r3 = r3 + a.A(r4, r8);
        r2 = r2 + 1;
        goto L9
    L13:
        r5 = null;
        goto L14
    L17:
        if (com.yy.base.utils.g.e() == false) goto L19;
        com.yy.base.logger.m.l("RemoveViewUtils", "views:%d, calltimes:%d", new Object[]{Integer.valueOf(r1), Integer.valueOf(r2)});
    L19:
        return r3;
    }

    public final int C(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        return D(r2, r3, -1);
    }

    public final void x(@NotNull String r9, @Nullable Runnable r10, @Nullable View r11, boolean r12) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.TAG);
        int r0 = d1.l("page_release_delay_time", 500);
        if (r0 > 0) goto L5;
        r0 = 0;
    L5:
        y(r9, r10, r11, r12, r0);
    }

    public final void y(@NotNull final String r16, @Nullable Runnable r17, @Nullable final View r18, final boolean r19, long r20) {
        Intrinsics.checkNotNullParameter(r16, RemoteMessageConst.Notification.TAG);
        if (r18 != null) goto L5;
        return;
    L5:
        final Ref$IntRef r6 = new Ref$IntRef();
        if (com.yy.base.utils.g.e() == false) goto L9;
        r6.element = C(r18, r19);
    L9:
        if (com.yy.base.utils.g.e() == false) goto L11;
        long r1 = SystemClock.uptimeMillis();
    L12:
        final ArrayList<ViewGroup> r4 = h(r18, r19);
        final Ref$LongRef r12 = new Ref$LongRef();
        if (com.yy.base.utils.g.e() == false) goto L15;
        r12.element = SystemClock.uptimeMillis() - r1;
    L15:
        if (r17 == null) goto L17;
        r17.run();
    L17:
        Runnable r13 = new s(r4, r19, r12, r16, r6, r18);
        if (r20 <= 0) goto L20;
        com.yy.base.taskexecutor.u.X(r13, r20);
        return;
    L20:
        r13.run();
        return;
    L11:
        r1 = 0;
        goto L12
    }
}
