package com.yy.hiyo.tools.revenue.cp.privilege.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.tools.revenue.databinding.q;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends com.yy.framework.core.ui.dialog.frame.b<q> {

    @SourceDebugExtension
    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<c, q> {

        @NotNull
        private final Context l;

        @Nullable
        private final List<com.yy.hiyo.cp.base.bean.cpmicprivilege.c> m;

        @Nullable
        private final List<GiftItemInfo> n;

        @NotNull
        private final b o;

        public a(@NotNull Context r2, @Nullable List<com.yy.hiyo.cp.base.bean.cpmicprivilege.c> r3, @Nullable List<GiftItemInfo> r4, @NotNull b r5) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r5, "callback");
            super(r2);
            this.l = r2;
            this.m = r3;
            this.n = r4;
            this.o = r5;
        }

        public static /* synthetic */ void l(a r0, View r1) {
            q(r0, r1);
        }

        public static /* synthetic */ void m(DialogInterface r0) {
            p(r0);
        }

        private static final void p(DialogInterface r0) {
        }

        private static final void q(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.o.a();
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ c a() {
            return n();
        }

        @NotNull
        public c n() {
            c r0 = new c();
            f(a1.f().m() - w0.d(60));
            j(R.style.normal_yydialog);
            d(17);
            q r1 = q.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …null, false\n            )");
            o(r0, r1);
            return r0;
        }

        protected void o(@NotNull c r7, @NotNull q r8) {
            Intrinsics.checkNotNullParameter(r7, "dialog");
            Intrinsics.checkNotNullParameter(r8, "layout");
            super.b(r7, r8);
            DyResLoader r0 = DyResLoader.a;
            RecycleImageView r1 = r8.b;
            com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.tools.revenue.a.j;
            Intrinsics.checkNotNullExpressionValue(r2, "icon_cp_mic_effect_dialog_bg");
            r0.f(r1, r2);
            List<GiftItemInfo> r3 = this.n;
            if (r3 == null) goto L22;
            int r4 = 0;
            Iterator<T> r5 = r3.iterator();
        L6:
            if (r5.hasNext() == false) goto L22;
            Object r6 = r5.next();
            int r9 = r4 + 1;
            if (r4 >= 0) goto L10;
            r.v();
        L10:
            GiftItemInfo r10 = (GiftItemInfo) r6;
            if (r4 != 0) goto L13;
            RecycleImageView r11 = r8.d;
        L20:
            float r12 = 40;
            g.C(r11, r10.getStaticIcon(), w0.d(r12), w0.d(r12));
        L21:
            r4 = r9;
            goto L6
        L13:
            if (r4 != 1) goto L15;
            r11 = r8.f;
            goto L20
        L15:
            if (r4 != 2) goto L21;
            r11 = r8.g;
        L22:
            r8.j.setData(this.m);
            r7.p(new com.yy.hiyo.tools.revenue.cp.privilege.ui.a());
            r8.i.setOnClickListener(new com.yy.hiyo.tools.revenue.cp.privilege.ui.b(this));
        }
    }

    public interface b {
        void a();
    }

    public c() {
        super(com.yy.framework.core.ui.dialog.frame.g.d2);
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
