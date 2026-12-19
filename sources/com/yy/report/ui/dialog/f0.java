package com.yy.report.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.pushsvc.BuildConfig;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f0 extends com.yy.framework.core.ui.dialog.frame.b<com.yy.report.databinding.e> {
    private int n;

    @NotNull
    private final Runnable o;

    @SourceDebugExtension
    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<f0, com.yy.report.databinding.e> {

        @NotNull
        private final Context l;

        @NotNull
        private final String m;

        @NotNull
        private final com.yy.report.ui.callback.b n;

        public a(@NotNull Context r2, @NotNull String r3, @NotNull com.yy.report.ui.callback.b r4) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r4, "callback");
            super(r2);
            this.l = r2;
            this.m = r3;
            this.n = r4;
        }

        public static /* synthetic */ void l(a r0, View r1) {
            r(r0, r1);
        }

        public static /* synthetic */ void m(DialogInterface r0) {
            q(r0);
        }

        public static /* synthetic */ void n(a r0, View r1) {
            s(r0, r1);
        }

        private static final void q(DialogInterface r0) {
        }

        private static final void r(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.n.c();
        }

        private static final void s(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.n.a();
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ f0 a() {
            return o();
        }

        @NotNull
        public f0 o() {
            f0 r0 = new f0();
            f(a1.f().m() - w0.d(50));
            j(R.style.normal_yydialog);
            d(17);
            com.yy.report.databinding.e r1 = com.yy.report.databinding.e.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …null, false\n            )");
            p(r0, r1);
            return r0;
        }

        protected void p(@NotNull f0 r2, @NotNull com.yy.report.databinding.e r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            r2.p(new c0());
            r3.b.setText(this.m);
            r3.d.setOnClickListener(new d0(this));
            r3.f.setOnClickListener(new e0(this));
        }
    }

    public f0() {
        super(com.yy.framework.core.ui.dialog.frame.g.e2);
        this.o = new b0(this);
    }

    public static /* synthetic */ void w(f0 r0) {
        y(r0);
    }

    private final void x() {
        int r0 = this.n;
        if (r0 <= 3600) goto L5;
        int r1 = r0 / BuildConfig.VERSION_CODE;
        kotlin.jvm.internal.d0 r3 = kotlin.jvm.internal.d0.a;
        String r2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r1)}, 1));
        Intrinsics.checkNotNullExpressionValue(r2, "format(format, *args)");
    L6:
        int r4 = this.n;
        int r6 = (r4 % BuildConfig.VERSION_CODE) / 60;
        StringBuilder r7 = new StringBuilder();
        r7.append(r2);
        r7.append("h ");
        kotlin.jvm.internal.d0 r5 = kotlin.jvm.internal.d0.a;
        String r8 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r6)}, 1));
        Intrinsics.checkNotNullExpressionValue(r8, "format(format, *args)");
        r7.append(r8);
        r7.append("min ");
        String r9 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r4 % 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(r9, "format(format, *args)");
        r7.append(r9);
        r7.append('s');
        String r10 = r7.toString();
        com.yy.report.databinding.e r11 = h();
        if (r11 == null) goto L14;
        SpannableStringBuilder r12 = new SpannableStringBuilder(x0.l(R.string.tips_seat_banned_content, new Object[]{r10}));
        String r13 = r12.toString();
        Intrinsics.checkNotNullExpressionValue(r13, "stringBuilder.toString()");
        int r14 = kotlin.text.h.h0(r13, r10, 0, false, 6, null);
        if (r14 < 0) goto L12;
        r12.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#ff7800")), r14, r10.length() + r14, 17);
    L12:
        r11.b.setText(r12);
    L14:
        if (this.n <= 0) goto L17;
        com.yy.base.taskexecutor.u.X(this.o, 990);
        return;
    L17:
        return;
    L5:
        r2 = "00";
        goto L6
    }

    private static final void y(f0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n--;
        r1.x();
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
