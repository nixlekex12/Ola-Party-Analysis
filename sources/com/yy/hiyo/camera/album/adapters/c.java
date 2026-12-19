package com.yy.hiyo.camera.album.adapters;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import androidx.viewbinding.a;
import com.live.party.R;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.views.FastScroller;
import com.yy.hiyo.camera.album.views.MyRecyclerView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class c<V extends androidx.viewbinding.a> extends RecyclerView.Adapter<c<V>.b> {

    @NotNull
    private final BaseSimpleActivity i;

    @NotNull
    private final MyRecyclerView j;

    @Nullable
    private final FastScroller k;

    @NotNull
    private final Function1<Object, Unit> l;

    @NotNull
    private final com.yy.hiyo.camera.album.helpers.c m;

    @NotNull
    private final Resources n;

    @NotNull
    private final LayoutInflater o;
    private int p;
    private int q;
    private int r;

    @NotNull
    private com.yy.hiyo.camera.album.interfaces.b s;

    @NotNull
    private LinkedHashSet<Integer> t;
    private int u;

    @Nullable
    private androidx.appcompat.view.b v;

    @Nullable
    private TextView w;
    private int x;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.camera.album.interfaces.b {
        final /* synthetic */ c<V> b;

        a(c<V> r1) {
            this.b = r1;
        }

        public static /* synthetic */ void g(c r0, View r1) {
            h(r0, r1);
        }

        private static final void h(c r1, View r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (r1.L() != r1.M().size()) goto L5;
            r1.B();
            return;
        L5:
            r1.Q();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(@NotNull androidx.appcompat.view.b r5, @Nullable Menu r6) {
            Intrinsics.checkNotNullParameter(r5, "actionMode");
            f(true);
            c.u(this.b, r5);
            c<V> r7 = this.b;
            View r1 = r7.J().inflate(R.layout.actionbar_title, null);
            Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.TextView");
            c.t(r7, (TextView) r1);
            TextView r8 = c.r(this.b);
            Intrinsics.e(r8);
            r8.setLayoutParams(new ActionBar.LayoutParams(-2, -1));
            androidx.appcompat.view.b r9 = c.s(this.b);
            Intrinsics.e(r9);
            r9.k(c.r(this.b));
            TextView r10 = c.r(this.b);
            Intrinsics.e(r10);
            final c<V> r2 = this.b;
            r10.setOnClickListener(new com.yy.hiyo.camera.album.adapters.b(r2));
            this.b.E().getMenuInflater().inflate(this.b.D(), r6);
            return true;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(@NotNull androidx.appcompat.view.b r2, @NotNull MenuItem r3) {
            Intrinsics.checkNotNullParameter(r2, "mode");
            Intrinsics.checkNotNullParameter(r3, "item");
            this.b.x(r3.getItemId());
            return true;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(@NotNull androidx.appcompat.view.b r2, @NotNull Menu r3) {
            Intrinsics.checkNotNullParameter(r2, "actionMode");
            Intrinsics.checkNotNullParameter(r3, "menu");
            this.b.P(r3);
            return true;
        }

        @Override // androidx.appcompat.view.b.a
        public void d(@NotNull androidx.appcompat.view.b r5) {
            Intrinsics.checkNotNullParameter(r5, "actionMode");
            f(false);
            Object r0 = this.b.M().clone();
            Intrinsics.f(r0, "null cannot be cast to non-null type java.util.HashSet<kotlin.Int>{ kotlin.collections.TypeAliasesKt.HashSet<kotlin.Int> }");
            c<V> r1 = this.b;
            Iterator r2 = ((HashSet) r0).iterator();
        L4:
            if (r2.hasNext() == false) goto L8;
            int r3 = r1.H(((Number) r2.next()).intValue());
            if (r3 == (-1)) goto L4;
            r1.R(false, r3, false);
            goto L4
        L8:
            c.w(this.b);
            this.b.M().clear();
            TextView r6 = c.r(this.b);
            if (r6 == null) goto L12;
            r6.setText("");
        L12:
            c.u(this.b, null);
            c.v(this.b, -1);
        }
    }

    public class b extends RecyclerView.a0 {

        @NotNull
        private final V b;
        final /* synthetic */ c<V> c;

        public b(@NotNull c r2, V r3) {
            Intrinsics.checkNotNullParameter(r3, "binding");
            this.c = r2;
            super(r3.getRoot());
            this.b = r3;
        }

        public static /* synthetic */ boolean s(boolean r0, b r1, Object r2, View r3) {
            return w(r0, r1, r2, r3);
        }

        public static /* synthetic */ void t(b r0, Object r1, View r2) {
            v(r0, r1, r2);
        }

        private static final void v(b r0, Object r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$any");
            r0.y(r1);
        }

        private static final boolean w(boolean r0, b r1, Object r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$any");
            if (r0 == false) goto L5;
            r1.z();
            return true;
        L5:
            r1.y(r2);
            return true;
        }

        private final void y(Object r4) {
            if (this.c.C().e() == false) goto L5;
            int r5 = getAdapterPosition() - this.c.K();
            this.c.R(!r.Y(this.c.M(), this.c.I(r5)), r5, true);
        L6:
            c.v(this.c, -1);
            return;
        L5:
            this.c.G().invoke(r4);
            goto L6
        }

        private final void z() {
            int r0 = getAdapterPosition() - this.c.K();
            if (this.c.C().e() == true) goto L5;
            this.c.E().startSupportActionMode(this.c.C());
        L5:
            this.c.R(true, r0, true);
            this.c.O(r0);
        }

        @NotNull
        public final View u(@NotNull final Object r3, boolean r4, final boolean r5, @NotNull Function2<? super View, ? super Integer, Unit> r6) {
            Intrinsics.checkNotNullParameter(r3, "any");
            Intrinsics.checkNotNullParameter(r6, "callback");
            View r0 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(r0, "itemView");
            r6.invoke(r0, Integer.valueOf(getAdapterPosition()));
            if (r4 == false) goto L5;
            r0.setOnClickListener(new d(this, r3));
            r0.setOnLongClickListener(new e(r5, this, r3));
        L6:
            return r0;
        L5:
            r0.setOnClickListener(null);
            r0.setOnLongClickListener(null);
            goto L6
        }

        @NotNull
        public final V x() {
            return this.b;
        }
    }

    public c(@NotNull BaseSimpleActivity r2, @NotNull MyRecyclerView r3, @Nullable FastScroller r4, @NotNull Function1<Object, Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "recyclerView");
        Intrinsics.checkNotNullParameter(r5, "itemClick");
        this.i = r2;
        this.j = r3;
        this.k = r4;
        this.l = r5;
        com.yy.hiyo.camera.album.helpers.c r6 = ContextKt.l(r2);
        this.m = r6;
        Resources r7 = r2.getResources();
        Intrinsics.e(r7);
        this.n = r7;
        LayoutInflater r8 = r2.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(r8, "activity.layoutInflater");
        this.o = r8;
        this.p = r6.p();
        this.q = r6.v();
        this.r = r6.b();
        this.t = new LinkedHashSet();
        this.x = -1;
        if (r4 == null) goto L5;
        r4.cd();
    L5:
        this.s = new a(this);
    }

    private final void S() {
        int r0 = L();
        int r1 = Math.min(this.t.size(), r0);
        TextView r2 = this.w;
        if (r2 == null) goto L5;
        CharSequence r3 = r2.getText();
    L6:
        String r4 = r1 + " / " + r0;
        if (Intrinsics.c(r3, r4) == true) goto L16;
        TextView r5 = this.w;
        if (r5 == null) goto L12;
        r5.setText(r4);
    L12:
        androidx.appcompat.view.b r6 = this.v;
        if (r6 == null) goto L17;
        r6.i();
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r3 = null;
        goto L6
    }

    public static final /* synthetic */ TextView r(c r0) {
        return r0.w;
    }

    public static final /* synthetic */ androidx.appcompat.view.b s(c r0) {
        return r0.v;
    }

    public static final /* synthetic */ void t(c r0, TextView r1) {
        r0.w = r1;
    }

    public static final /* synthetic */ void u(c r0, androidx.appcompat.view.b r1) {
        r0.v = r1;
    }

    public static final /* synthetic */ void v(c r0, int r1) {
        r0.x = r1;
    }

    public static final /* synthetic */ void w(c r0) {
        r0.S();
    }

    @NotNull
    protected final c<V>.b A(@NotNull V r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        return new b(this, r2);
    }

    public final void B() {
        androidx.appcompat.view.b r0 = this.v;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @NotNull
    protected final com.yy.hiyo.camera.album.interfaces.b C() {
        return this.s;
    }

    public abstract int D();

    @NotNull
    public final BaseSimpleActivity E() {
        return this.i;
    }

    public abstract boolean F(int r1);

    @NotNull
    public final Function1<Object, Unit> G() {
        return this.l;
    }

    public abstract int H(int r1);

    @Nullable
    public abstract Integer I(int r1);

    @NotNull
    protected final LayoutInflater J() {
        return this.o;
    }

    protected final int K() {
        return this.u;
    }

    public abstract int L();

    @NotNull
    protected final LinkedHashSet<Integer> M() {
        return this.t;
    }

    protected final int N() {
        return this.q;
    }

    public final void O(int r5) {
        this.j.setDragSelectActive(r5);
        int r0 = this.x;
        if (r0 == (-1)) goto L11;
        int r1 = Math.min(r0, r5);
        int r2 = Math.max(this.x, r5);
        if (r1 > r2) goto L10;
    L7:
        R(true, r1, false);
        if (r1 == r2) goto L10;
        r1 = r1 + 1;
    L10:
        S();
    L11:
        this.x = r5;
    }

    public abstract void P(@NotNull Menu r1);

    protected final void Q() {
        int r0 = getItemCount() - this.u;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        R(true, r2, false);
        r2 = r2 + 1;
        goto L3
    L5:
        this.x = -1;
        S();
    }

    protected final void R(boolean r4, int r5, boolean r6) {
        if (r4 == true) goto L4;
    L6:
        Integer r0 = I(r5);
        if (r0 == null) goto L27;
        int r1 = r0.intValue();
        if (r4 == true) goto L11;
    L12:
        if (r4 == false) goto L14;
    L16:
        if (r4 == false) goto L18;
        this.t.add(Integer.valueOf(r1));
    L19:
        notifyItemChanged(r5 + this.u);
        if (r6 == false) goto L23;
        S();
    L23:
        if (this.t.isEmpty() == false) goto L28;
        B();
        return;
    L28:
        return;
    L18:
        this.t.remove(Integer.valueOf(r1));
        goto L19
    L14:
        if (this.t.contains(Integer.valueOf(r1)) == true) goto L16;
        return;
    L11:
        if (this.t.contains(Integer.valueOf(r1)) == false) goto L12;
        return;
    L27:
        return;
    L4:
        if (F(r5) == true) goto L6;
    }

    public abstract void x(int r1);

    public final void y(boolean r3) {
        if (this.j.getItemDecorationCount() <= 0) goto L5;
        this.j.removeItemDecorationAt(0);
    L5:
        if (r3 == false) goto L8;
        i r4 = new i(this.i, 1);
        r4.setDrawable(this.n.getDrawable(R.drawable.divider));
        this.j.addItemDecoration(r4);
        return;
    }

    protected final void z(@NotNull c<V>.b r2) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        r2.itemView.setTag(r2);
    }
}
