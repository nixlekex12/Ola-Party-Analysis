package com.yy.report.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class z extends com.yy.framework.core.ui.dialog.frame.b<com.yy.report.databinding.c> {

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<z, com.yy.report.databinding.c> {

        @NotNull
        private final Context l;
        private final long m;

        @Nullable
        private final com.yy.hiyo.report.base.j n;
        private final int o;

        @NotNull
        private final com.yy.report.ui.callback.b p;

        @NotNull
        private final me.drakeet.multitype.f q;

        /* JADX INFO: renamed from: com.yy.report.ui.dialog.z$a$a, reason: collision with other inner class name */
        public final class C2689a extends BaseItemBinder<String, l> {
            final /* synthetic */ a b;

            public C2689a(a r1) {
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

        @SourceDebugExtension
        public static final class b extends ClickableSpan {
            final /* synthetic */ a a;
            final /* synthetic */ com.yy.hiyo.report.base.j b;

            b(a r1, com.yy.hiyo.report.base.j r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(@NotNull View r2) {
                Intrinsics.checkNotNullParameter(r2, "widget");
                this.a.q().a();
                com.yy.appbase.service.i0 r3 = (com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class);
                com.yy.hiyo.report.base.j r0 = this.b;
                if (r0 == null) goto L8;
                com.yy.hiyo.report.base.k r1 = r0.b();
                if (r1 == null) goto L8;
                String r4 = r1.c();
                if (r4 == null) goto L8;
            L9:
                r3.nO(r4);
                return;
            L8:
                r4 = "";
                goto L9
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NotNull TextPaint r2) {
                Intrinsics.checkNotNullParameter(r2, "ds");
                super.updateDrawState(r2);
                r2.setUnderlineText(true);
                r2.setColor(com.yy.base.utils.i.e("#ff7800"));
            }
        }

        public a(@NotNull Context r2, long r3, @Nullable com.yy.hiyo.report.base.j r5, int r6, @NotNull com.yy.report.ui.callback.b r7) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r7, "callback");
            super(r2);
            this.l = r2;
            this.m = r3;
            this.n = r5;
            this.o = r6;
            this.p = r7;
            this.q = new me.drakeet.multitype.f();
        }

        public static /* synthetic */ void l(a r0, View r1) {
            v(r0, r1);
        }

        public static /* synthetic */ void m(DialogInterface r0) {
            s(r0);
        }

        public static /* synthetic */ Class n(a r0, int r1, String r2) {
            return t(r0, r1, r2);
        }

        public static /* synthetic */ void o(a r0, View r1) {
            u(r0, r1);
        }

        private static final void s(DialogInterface r0) {
        }

        private static final Class t(a r0, int r1, String r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r2, "t");
            new C2689a(r0);
            return C2689a.class;
        }

        private static final void u(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.p.a();
        }

        private static final void v(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.p.c();
        }

        private final void w(com.yy.report.databinding.c r10, com.yy.hiyo.report.base.j r11) {
            String r0 = x0.k(R.string.tips_report_success_rules);
            SpannableStringBuilder r7 = new SpannableStringBuilder(x0.l(R.string.tips_report_success_btn, new Object[]{r0}));
            b r8 = new b(this, r11);
            String r1 = r7.toString();
            Intrinsics.checkNotNullExpressionValue(r1, "stringBuilder.toString()");
            Intrinsics.checkNotNullExpressionValue(r0, "jumpBtn");
            int r12 = kotlin.text.h.h0(r1, r0, 0, false, 6, null);
            if (r12 >= 0) goto L5;
            r10.b.setText(r7);
        L5:
            r7.setSpan(r8, r12, r0.length() + r12, 17);
            r10.b.setText(r7);
            r10.b.setMovementMethod(LinkMovementMethod.getInstance());
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ z a() {
            return p();
        }

        @NotNull
        public z p() {
            z r0 = new z();
            f(a1.f().m());
            d(80);
            com.yy.report.databinding.c r1 = com.yy.report.databinding.c.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …null, false\n            )");
            r(r0, r1);
            return r0;
        }

        @NotNull
        public final com.yy.report.ui.callback.b q() {
            return this.p;
        }

        protected void r(@NotNull z r6, @NotNull com.yy.report.databinding.c r7) {
            Intrinsics.checkNotNullParameter(r6, "dialog");
            Intrinsics.checkNotNullParameter(r7, "layout");
            super.b(r6, r7);
            r6.p(new v());
            if (this.o != 2) goto L5;
            int r8 = R.string.btn_block_person;
        L6:
            r7.f.setText(x0.k(r8));
            long r0 = this.m;
            YYTextView r1 = r7.f;
            if (r0 <= 0) goto L9;
            r1.setVisibility(0);
        L10:
            this.q.v(String.class).c(new me.drakeet.multitype.d[]{new C2689a(this)}).b(new w(this));
            YYTextView r9 = r7.i;
            com.yy.hiyo.report.base.j r2 = this.n;
            String r3 = "";
            if (r2 == null) goto L17;
            com.yy.hiyo.report.base.k r4 = r2.b();
            if (r4 == null) goto L17;
            String r5 = r4.d();
            if (r5 == null) goto L17;
        L18:
            r9.setText(r5);
            YYTextView r10 = r7.g;
            com.yy.hiyo.report.base.j r11 = this.n;
            if (r11 == null) goto L25;
            com.yy.hiyo.report.base.k r12 = r11.b();
            if (r12 == null) goto L25;
            String r13 = r12.a();
            if (r13 == null) goto L25;
        L26:
            r10.setText(r13);
            YYTextView r14 = r7.c;
            com.yy.hiyo.report.base.j r15 = this.n;
            if (r15 == null) goto L33;
            com.yy.hiyo.report.base.k r16 = r15.b();
            if (r16 == null) goto L33;
            String r17 = r16.b();
            if (r17 == null) goto L33;
            r3 = r17;
        L33:
            r14.setText(r3);
            w(r7, this.n);
            r7.h.setOnClickListener(new x(this));
            r7.f.setOnClickListener(new y(this));
            return;
        L25:
            r13 = "";
        L17:
            r5 = "";
            goto L18
        L9:
            r1.setVisibility(8);
            goto L10
        L5:
            r8 = R.string.btn_block_room;
            goto L6
        }
    }

    public z() {
        super(com.yy.framework.core.ui.dialog.frame.g.i2);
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
    }
}
