package com.yy.hiyo.gamelist.home.adapter;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h;
import com.yy.appbase.wake.AppWakeStat;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class f extends RecyclerView.q implements RecyclerView.n {

    @NotNull
    private final RecyclerView a;
    private final boolean b;

    @NotNull
    private final androidx.collection.b<d> c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ f a;

        public a(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (AppWakeStat.a.s() == true) goto L6;
            f.e(this.a);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ f a;

        public b(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f r0 = this.a;
            f.f(r0, f.d(r0));
        }
    }

    public f(@NotNull RecyclerView r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "mRecyclerView");
        this.a = r2;
        this.b = r3;
        r2.addOnScrollListener(this);
        r2.addOnChildAttachStateChangeListener(this);
        this.c = new androidx.collection.b();
    }

    public static final /* synthetic */ RecyclerView d(f r0) {
        return r0.a;
    }

    public static final /* synthetic */ void e(f r0) {
        h(r0);
    }

    public static final /* synthetic */ void f(f r0, RecyclerView r1) {
        r0.j(r1);
    }

    private static final void h(f r2) {
        Iterator<d> r0 = r2.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().e();
        goto L4
    L6:
        r2.c.clear();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void j(RecyclerView r6) {
        RecyclerView.m r0 = r6.getLayoutManager();
        if ((r0 instanceof LinearLayoutManager) == false) goto L5;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
    L6:
        if (r1 != null) goto L9;
        return;
    L9:
        if (this.b == false) goto L11;
        int r2 = r1.findFirstVisibleItemPosition();
    L13:
        if (this.b == false) goto L15;
        int r3 = r1.findLastVisibleItemPosition();
    L16:
        m.l("ViewHolderStateHelper", "updateShowingState isMainList " + this.b + ", firstItemPosition=" + r2 + ", lastItemPosition=" + r3, new Object[0]);
        if (r2 < 0) goto L53;
        if (r3 < 0) goto L54;
        if (r2 > r3) goto L55;
        androidx.collection.b r4 = new androidx.collection.b();
        if (r2 > r3) goto L28;
    L23:
        Object r5 = r6.findViewHolderForAdapterPosition(r2);
        if ((r5 instanceof d) == false) goto L26;
        r4.add((d) r5);
    L26:
        if (r2 == r3) goto L28;
        r2 = r2 + 1;
    L28:
        Iterator<d> r7 = this.c.iterator();
        Intrinsics.checkNotNullExpressionValue(r7, "mVisibleHolders.iterator()");
    L30:
        if (r7.hasNext() == false) goto L34;
        d r8 = r7.next();
        if (r4.contains(r8) == true) goto L30;
        r7.remove();
        r8.e();
        goto L30
    L34:
        Iterator r9 = r4.iterator();
    L36:
        if (r9.hasNext() == false) goto L40;
        d r10 = (d) r9.next();
        if (this.c.contains(r10) == true) goto L36;
        r10.h();
        goto L36
    L40:
        this.c.clear();
        this.c.addAll(r4);
        return;
    L55:
        return;
    L54:
        return;
    L53:
        return;
    L15:
        r3 = r1.findLastCompletelyVisibleItemPosition();
        goto L16
    L11:
        r2 = r1.findFirstCompletelyVisibleItemPosition();
        goto L13
    L5:
        r1 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void a(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "view");
        Iterator<d> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L17;
        d r1 = r0.next();
        if ((r1 instanceof RecyclerView.a0) == false) goto L4;
        if (Intrinsics.c(((RecyclerView.a0) r1).itemView, r4) == false) goto L4;
        r1.e();
        this.c.remove(r1);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void c(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
    }

    public final void g() {
        if (Intrinsics.c(((h) ServiceManagerProxy.getService(h.class)).mN().k2().f().getName(), "HomePageNew") == true) goto L5;
        h(this);
        return;
    L5:
        u.X(new a(this), 500);
    }

    public final void i() {
        if (this.a.getChildCount() > 0) goto L5;
    L8:
        long r0 = 2000;
    L9:
        u.X(new b(this), r0);
        return;
    L5:
        if (this.a.isComputingLayout() == true) goto L8;
        r0 = 500;
        goto L9
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        super.onScrollStateChanged(r2, r3);
        if (r3 != 0) goto L6;
        j(r2);
        return;
    }
}
