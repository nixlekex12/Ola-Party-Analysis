package com.yy.hiyo.wallet.base.weight;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends com.yy.framework.core.ui.dialog.frame.b<com.yy.hiyo.wallet.base.databinding.a> {

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<f, com.yy.hiyo.wallet.base.databinding.a> {

        @NotNull
        private final Context l;

        @NotNull
        private final String m;

        @NotNull
        private final String n;

        @NotNull
        private final List<String> o;

        @NotNull
        private final b p;

        @NotNull
        private final me.drakeet.multitype.f q;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.weight.f$a$a, reason: collision with other inner class name */
        public final class C2471a extends BaseItemBinder<String, g> {
            final /* synthetic */ a b;

            public C2471a(a r1) {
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

            /* JADX WARN: Multi-variable type inference failed */
            @NotNull
            protected g q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                return new g(r4, null, 2, 0 == true ? 1 : 0);
            }
        }

        public a(@NotNull Context r2, @NotNull String r3, @NotNull String r4, @NotNull List<String> r5, @NotNull b r6) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "title");
            Intrinsics.checkNotNullParameter(r4, "btn");
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r6, "callback");
            super(r2);
            this.l = r2;
            this.m = r3;
            this.n = r4;
            this.o = r5;
            this.p = r6;
            this.q = new me.drakeet.multitype.f();
        }

        public static /* synthetic */ void l(a r0, View r1) {
            s(r0, r1);
        }

        public static /* synthetic */ void m(a r0, View r1) {
            r(r0, r1);
        }

        public static /* synthetic */ Class n(a r0, int r1, String r2) {
            return q(r0, r1, r2);
        }

        private static final Class q(a r0, int r1, String r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r2, "t");
            new C2471a(r0);
            return C2471a.class;
        }

        private static final void r(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.p.d();
        }

        private static final void s(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.p.c();
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ f a() {
            return o();
        }

        @NotNull
        public f o() {
            f r0 = new f();
            f(CommonExtensionsKt.d(310).intValue());
            e(CommonExtensionsKt.d(456).intValue());
            j(R.style.normal_yydialog);
            d(17);
            com.yy.hiyo.wallet.base.databinding.a r1 = com.yy.hiyo.wallet.base.databinding.a.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …null, false\n            )");
            p(r0, r1);
            return r0;
        }

        protected void p(@NotNull f r5, @NotNull com.yy.hiyo.wallet.base.databinding.a r6) {
            Intrinsics.checkNotNullParameter(r5, "dialog");
            Intrinsics.checkNotNullParameter(r6, "layout");
            super.b(r5, r6);
            this.q.v(String.class).c(new me.drakeet.multitype.d[]{new C2471a(this)}).b(new c(this));
            r6.f.setText(this.m);
            r6.c.setText(this.n);
            YYTextView r7 = r6.f;
            Intrinsics.checkNotNullExpressionValue(r7, "layout.titleTv");
            k.D(r7, FontUtils.FontType.ROBOTO_BOLD);
            r6.d.setLayoutManager(new LinearLayoutManager(r6.b().getContext(), 1, false));
            r6.d.setAdapter(this.q);
            this.q.y(this.o);
            r6.c.setOnClickListener(new d(this));
            r6.b.setOnClickListener(new e(this));
        }
    }

    public interface b {
        void c();

        void d();
    }

    public f() {
        super(com.yy.framework.core.ui.dialog.frame.g.P1);
    }

    public static /* synthetic */ void w(Dialog r0, View r1) {
        x(r0, r1);
    }

    private static final void x(Dialog r0, View r1) {
        r0.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r3) {
        super.init(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.wallet.base.databinding.a r0 = h();
        if (r0 == null) goto L8;
        r0.b.setOnClickListener(new com.yy.hiyo.wallet.base.weight.b(r3));
    L8:
        r3.setCanceledOnTouchOutside(false);
        r3.setCancelable(false);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
