package com.yy.report.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class k extends com.yy.framework.core.ui.dialog.frame.b<com.yy.report.databinding.b> {
    private int n;

    @NotNull
    private final Runnable o;

    @SourceDebugExtension
    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<k, com.yy.report.databinding.b> {

        @NotNull
        private final Context l;

        @NotNull
        private final String m;

        @NotNull
        private final String n;

        @NotNull
        private final String o;
        private final int p;

        @NotNull
        private final com.yy.report.ui.callback.b q;

        @NotNull
        private final me.drakeet.multitype.f r;

        /* JADX INFO: renamed from: com.yy.report.ui.dialog.k$a$a, reason: collision with other inner class name */
        public final class C2687a extends BaseItemBinder<String, l> {
            final /* synthetic */ a b;

            public C2687a(a r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected l q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                return new l(r4, null, 2, null);
            }
        }

        public a(@NotNull Context r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, int r6, @NotNull com.yy.report.ui.callback.b r7) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "title");
            Intrinsics.checkNotNullParameter(r4, "btn");
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r7, "callback");
            super(r2);
            this.l = r2;
            this.m = r3;
            this.n = r4;
            this.o = r5;
            this.p = r6;
            this.q = r7;
            this.r = new me.drakeet.multitype.f();
        }

        public static /* synthetic */ Class l(a r0, int r1, String r2) {
            return p(r0, r1, r2);
        }

        public static /* synthetic */ void m(a r0, View r1) {
            q(r0, r1);
        }

        private static final Class p(a r0, int r1, String r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r2, "t");
            new C2687a(r0);
            return C2687a.class;
        }

        private static final void q(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.q.a();
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ k a() {
            return n();
        }

        @NotNull
        public k n() {
            k r0 = new k();
            f(a1.f().m() - w0.d(50));
            j(R.style.normal_yydialog);
            d(17);
            com.yy.report.databinding.b r1 = com.yy.report.databinding.b.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …null, false\n            )");
            o(r0, r1);
            return r0;
        }

        protected void o(@NotNull k r5, @NotNull com.yy.report.databinding.b r6) {
            Intrinsics.checkNotNullParameter(r5, "dialog");
            Intrinsics.checkNotNullParameter(r6, "layout");
            super.b(r5, r6);
            this.r.v(String.class).c(new me.drakeet.multitype.d[]{new C2687a(this)}).b(new i(this));
            k.x(r5, this.p);
            r6.d.setText(this.m);
            r6.b.setText(this.n);
            YYTextView r7 = r6.d;
            Intrinsics.checkNotNullExpressionValue(r7, "layout.titleTv");
            com.yy.weight.extensions.k.D(r7, FontUtils.FontType.ROBOTO_BOLD);
            r6.c.setText(this.o);
            r6.b.setOnClickListener(new j(this));
        }
    }

    public k() {
        super(com.yy.framework.core.ui.dialog.frame.g.j2);
        this.o = new h(this);
    }

    public static /* synthetic */ void w(k r0) {
        z(r0);
    }

    public static final /* synthetic */ void x(k r0, int r1) {
        r0.n = r1;
    }

    private final void y() {
        com.yy.report.databinding.b r0 = h();
        YYTextView r3 = null;
        if (this.n <= 0) goto L25;
        com.yy.base.taskexecutor.u.X(this.o, 990);
        if (r0 == null) goto L7;
        YYTextView r1 = r0.b;
    L9:
        if (r1 == null) goto L12;
        r1.setClickable(false);
    L12:
        if (r0 == null) goto L16;
        YYTextView r2 = r0.b;
        if (r2 == null) goto L16;
        r2.setTextColor(com.yy.base.utils.i.e("#999999"));
    L16:
        if (r0 == null) goto L18;
        r3 = r0.b;
    L18:
        if (r3 == null) goto L21;
        r3.setText(x0.l(R.string.tips_banned_finish_count_down_btn, new Object[]{Integer.valueOf(this.n)}));
    L21:
        if (r0 == null) goto L45;
        YYTextView r4 = r0.b;
        if (r4 == null) goto L46;
        r4.setBackgroundResource(R.drawable.shape_5dp_f3f4f7);
        return;
    L46:
        return;
    L45:
        return;
    L7:
        r1 = null;
        goto L9
    L25:
        if (r0 == null) goto L29;
        YYTextView r5 = r0.b;
        if (r5 == null) goto L29;
        r5.setBackgroundResource(R.drawable.bg_new_dialog_ok);
    L29:
        if (r0 == null) goto L31;
        YYTextView r6 = r0.b;
    L32:
        if (r6 == null) goto L35;
        r6.setClickable(true);
    L35:
        if (r0 == null) goto L39;
        YYTextView r7 = r0.b;
        if (r7 == null) goto L39;
        r7.setTextColor(com.yy.base.utils.i.e("#000000"));
    L39:
        if (r0 == null) goto L41;
        r3 = r0.b;
    L41:
        if (r3 == null) goto L48;
        r3.setText(x0.k(R.string.tips_banned_finish_btn));
        return;
    L48:
        return;
    L31:
        r6 = null;
        goto L32
    }

    private static final void z(k r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n--;
        r1.y();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void beforeShow(@Nullable Dialog r1) {
        super.beforeShow(r1);
        com.yy.base.taskexecutor.u.Z(this.o);
        if (h() == null) goto L6;
        y();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r2) {
        super.init(r2);
        if (r2 != null) goto L5;
        return;
    L5:
        r2.setCanceledOnTouchOutside(false);
        r2.setCancelable(false);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
        com.yy.base.taskexecutor.u.Z(this.o);
    }
}
