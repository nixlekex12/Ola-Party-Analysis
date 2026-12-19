package com.yy.hiyo.channel.paidlive;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e extends YYLinearLayout implements com.yy.hiyo.channel.paidlive.b {

    @Nullable
    private a a;

    @NotNull
    private final List<com.yy.hiyo.channel.paidlive.a> b;

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.c c;

    @NotNull
    private final me.drakeet.multitype.f d;

    @Nullable
    private com.yy.framework.core.ui.l f;

    @Nullable
    private i g;

    public interface a {
        void a(int r1, boolean r2);
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PaidLiveConfigType.values().length];
            r0[PaidLiveConfigType.Price.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    public static final class c extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r1) {
            super.o9(r1);
            i r2 = e.C(this.a);
            if (r2 == null) goto L6;
            r2.dismiss();
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements i.b {
        final /* synthetic */ e a;

        d(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.paidlive.i.b
        public void a(int r11) {
            Iterator r0 = e.B(this.a).iterator();
            int r2 = 0;
        L3:
            int r5 = -1;
            if (r0.hasNext() == false) goto L9;
            if (Intrinsics.c(((com.yy.hiyo.channel.paidlive.a) r0.next()).a(), "custom") == true) goto L10;
            r2 = r2 + 1;
        L10:
            e r1 = this.a;
            if (r2 < 0) goto L32;
            Iterator r3 = e.B(r1).iterator();
            int r6 = 0;
        L14:
            if (r3.hasNext() == false) goto L24;
            com.yy.hiyo.channel.paidlive.a r7 = (com.yy.hiyo.channel.paidlive.a) r3.next();
            if (r7.c() == true) goto L18;
        L20:
            boolean r8 = false;
        L21:
            if (r8 == true) goto L22;
            r6 = r6 + 1;
            goto L14
        L22:
            r5 = r6;
            goto L24
        L18:
            if (Intrinsics.c(r7.a(), "custom") == true) goto L20;
            r8 = true;
        L24:
            e.B(r1).set(r2, new com.yy.hiyo.channel.paidlive.a(((com.yy.hiyo.channel.paidlive.a) e.B(r1).get(r2)).a(), r11, ((com.yy.hiyo.channel.paidlive.a) e.B(r1).get(r2)).d(), true));
            e.A(r1).notifyItemChanged(r2);
            if (r5 < 0) goto L33;
            ((com.yy.hiyo.channel.paidlive.a) e.B(r1).get(r5)).e(false);
            e.A(r1).notifyItemChanged(r5);
            return;
        L33:
            return;
        L32:
            return;
        L9:
            r2 = -1;
            goto L10
        }
    }

    public e(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8);
        this.b = new ArrayList();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r3 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.base.databinding.c r0 = com.yy.hiyo.channel.base.databinding.c.c(r3, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Dia…veConfigBinding::inflate)");
        this.c = r0;
        me.drakeet.multitype.f r4 = new me.drakeet.multitype.f(this.b);
        this.d = r4;
        r4.v(com.yy.hiyo.channel.paidlive.a.class).c(new me.drakeet.multitype.d[]{m.d.a(this), k.d.a(this)}).a(new com.yy.hiyo.channel.paidlive.c());
        r0.c.setAdapter(r4);
        r0.c.setLayoutManager(new LinearLayoutManager(r8, 0, false));
        float r5 = 15;
        r0.c.addItemDecoration(new com.yy.appbase.ui.widget.recycler.b(w0.d(10), w0.d(r5), w0.d(r5)));
        r0.b.setOnClickListener(new com.yy.hiyo.channel.paidlive.d(this));
        r0.c.setItemAnimator(null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r6 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");
        r0 = com.yy.hiyo.channel.base.databinding.c.c(r6, this, true);
        goto L7
    }

    public static final /* synthetic */ me.drakeet.multitype.f A(e r0) {
        return r0.d;
    }

    public static final /* synthetic */ List B(e r0) {
        return r0.b;
    }

    public static final /* synthetic */ i C(e r0) {
        return r0.g;
    }

    public static /* synthetic */ int r(int r0, com.yy.hiyo.channel.paidlive.a r1) {
        return u(r0, r1);
    }

    public static /* synthetic */ void s(e r0, View r1) {
        z(r0, r1);
    }

    private static final int u(int r0, com.yy.hiyo.channel.paidlive.a r1) {
        Intrinsics.checkNotNullParameter(r1, "t");
        PaidLiveConfigType r2 = r1.d();
        if (b.a[r2.ordinal()] != 1) goto L6;
        return 0;
    L6:
        return 1;
    }

    private static final void z(e r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Iterator<T> r4 = r2.b.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        Object r0 = r4.next();
        if (((com.yy.hiyo.channel.paidlive.a) r0).c() == false) goto L4;
    L9:
        com.yy.hiyo.channel.paidlive.a r1 = (com.yy.hiyo.channel.paidlive.a) r0;
        if (r1 == null) goto L18;
        a r5 = r2.a;
        if (r5 == null) goto L19;
        r5.a(r1.b(), Intrinsics.c(r1.a(), "custom"));
        return;
    L19:
        return;
    L18:
        return;
    L8:
        r0 = null;
        goto L9
    }

    @NotNull
    public final com.yy.framework.core.ui.l D(@NotNull String r2, @NotNull String r3, @NotNull List<com.yy.hiyo.channel.paidlive.a> r4) {
        Intrinsics.checkNotNullParameter(r2, "title");
        Intrinsics.checkNotNullParameter(r3, "subtitle");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.c.f.setText(r2);
        this.c.d.setText(r3);
        this.b.clear();
        this.b.addAll(r4);
        this.d.notifyDataSetChanged();
        if (this.f != null) goto L5;
        com.yy.framework.core.ui.l r5 = new com.yy.framework.core.ui.l(getContext());
        this.f = r5;
        Intrinsics.e(r5);
        com.yy.framework.core.ui.l r6 = this.f;
        Intrinsics.e(r6);
        r5.setShowAnim(r6.createBottomShowAnimation());
        com.yy.framework.core.ui.l r7 = this.f;
        Intrinsics.e(r7);
        com.yy.framework.core.ui.l r8 = this.f;
        Intrinsics.e(r8);
        r7.setHideAnim(r8.createBottomHideAnimation());
        com.yy.framework.core.ui.l r9 = this.f;
        Intrinsics.e(r9);
        r9.setListener(new c(this));
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(-1, -2);
        r10.addRule(12);
        com.yy.framework.core.ui.l r11 = this.f;
        Intrinsics.e(r11);
        r11.setContent(this, r10);
    L5:
        com.yy.framework.core.ui.l r12 = this.f;
        Intrinsics.e(r12);
        return r12;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.paidlive.b
    public void l(@NotNull com.yy.hiyo.channel.paidlive.a r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        if (Intrinsics.c(r9.a(), "custom") == true) goto L19;
        Iterator<T> r0 = this.b.iterator();
        int r3 = 0;
    L6:
        if (r0.hasNext() == false) goto L50;
        Object r4 = r0.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L10;
        r.v();
    L10:
        com.yy.hiyo.channel.paidlive.a r6 = (com.yy.hiyo.channel.paidlive.a) r4;
        boolean r7 = Intrinsics.c(r6.a(), r9.a());
        if (r7 == r6.c()) goto L13;
        boolean r8 = true;
    L14:
        r6.e(r7);
        if (r8 == false) goto L17;
        this.d.notifyItemChanged(r3);
    L17:
        r3 = r5;
        goto L6
    L13:
        r8 = false;
        goto L14
    L50:
        return;
    L19:
        if (r9.b() < 0) goto L37;
        if (r9.c() == true) goto L37;
        Iterator<T> r1 = this.b.iterator();
        int r10 = 0;
    L24:
        if (r1.hasNext() == false) goto L51;
        Object r11 = r1.next();
        int r12 = r10 + 1;
        if (r10 >= 0) goto L28;
        r.v();
    L28:
        com.yy.hiyo.channel.paidlive.a r13 = (com.yy.hiyo.channel.paidlive.a) r11;
        boolean r14 = Intrinsics.c(r13.a(), r9.a());
        if (r14 == r13.c()) goto L31;
        boolean r15 = true;
    L32:
        r13.e(r14);
        if (r15 == false) goto L35;
        this.d.notifyItemChanged(r10);
    L35:
        r10 = r12;
        goto L24
    L31:
        r15 = false;
        goto L32
    L51:
        return;
    L37:
        if (this.g != null) goto L39;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        i r16 = new i(r2);
        this.g = r16;
        r16.E(new d(this));
    L39:
        i r17 = this.g;
        if (r17 == null) goto L49;
        r17.F(r9.b());
        return;
    }

    public final void setCallback(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }
}
