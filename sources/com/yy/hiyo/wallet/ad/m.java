package com.yy.hiyo.wallet.ad;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.d0;
import com.yy.hiyo.wallet.databinding.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class m extends com.yy.framework.core.ui.dialog.frame.b<w> {

    @SourceDebugExtension
    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<m, w> {

        @NotNull
        private final Context l;

        @NotNull
        private final b m;

        public a(@NotNull Context r2, @NotNull b r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "callback");
            super(r2);
            this.l = r2;
            this.m = r3;
        }

        public static /* synthetic */ void l(a r0, View r1) {
            p(r0, r1);
        }

        public static /* synthetic */ void m(a r0, View r1) {
            q(r0, r1);
        }

        private static final void p(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.m.a();
        }

        private static final void q(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.m.c();
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ m a() {
            return n();
        }

        @NotNull
        public m n() {
            m r0 = new m();
            f(a1.f().m() - w0.d(80));
            j(R.style.normal_yydialog);
            d(17);
            w r1 = w.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …null, false\n            )");
            o(r0, r1);
            return r0;
        }

        protected void o(@NotNull m r2, @NotNull w r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            r3.k.setOnClickListener(new k(this));
            r3.d.setOnClickListener(new l(this));
        }
    }

    public interface b {
        void a();

        void c();
    }

    public m() {
        super(d0.a.a());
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
