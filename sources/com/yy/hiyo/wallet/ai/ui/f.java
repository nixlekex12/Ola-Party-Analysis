package com.yy.hiyo.wallet.ai.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.ai.data.AiDetail;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f extends com.yy.framework.core.ui.dialog.frame.b<com.yy.hiyo.wallet.databinding.e> {
    private final long n;

    @NotNull
    private final com.yy.base.event.kvo.helper.a o;

    @SourceDebugExtension
    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<f, com.yy.hiyo.wallet.databinding.e> {

        @NotNull
        private final Context l;
        private final long m;

        public a(@NotNull Context r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
            this.m = r3;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ f a() {
            return l();
        }

        @NotNull
        public f l() {
            f r0 = new f(this.m);
            f(a1.f().m() - w0.d(50));
            j(R.style.normal_yydialog);
            d(17);
            com.yy.hiyo.wallet.databinding.e r1 = com.yy.hiyo.wallet.databinding.e.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …null, false\n            )");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull f r5, @NotNull com.yy.hiyo.wallet.databinding.e r6) {
            Intrinsics.checkNotNullParameter(r5, "dialog");
            Intrinsics.checkNotNullParameter(r6, "layout");
            super.b(r5, r6);
            UserInfoKS r7 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
            Intrinsics.checkNotNullExpressionValue(r7, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
            float r2 = 70;
            com.yy.base.imageloader.g.C(r6.f, r7.avatar, w0.d(r2), w0.d(r2));
            r6.m.setText(r7.nick);
        }
    }

    public f(long r2) {
        super(com.yy.framework.core.ui.dialog.frame.g.q2);
        this.n = r2;
        this.o = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void w(f r0, Dialog r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(f r2, Dialog r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.wallet.ai.a.a.e(String.valueOf(r2.n));
        r3.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r3) {
        super.init(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        r3.setCanceledOnTouchOutside(false);
        r3.setCancelable(false);
        com.yy.hiyo.wallet.databinding.e r0 = h();
        if (r0 == null) goto L10;
        YYImageView r1 = r0.c;
        if (r1 == null) goto L10;
        r1.setOnClickListener(new e(this, r3));
    L10:
        this.o.d(((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData().getAiDetail());
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
        this.o.a();
    }

    @KvoMethodAnnotation(name = "kvo_ai_cim_end_time", sourceClass = AiDetail.class)
    public final void updateRemainTime(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        Long r6 = (Long) r5.o();
        if (r6 != null) goto L5;
        r6 = 0L;
    L5:
        long r2 = r6.longValue();
        if (r2 <= 0) goto L15;
        String r7 = com.yy.base.utils.d.a.a(r2 * ((long) 1000), "yyyyMMdd");
        com.yy.hiyo.wallet.databinding.e r0 = h();
        if (r0 == null) goto L10;
        YYTextView r1 = r0.n;
    L11:
        if (r1 == null) goto L16;
        r1.setText(x0.l(R.string.tips_upgrade_ai_time, new Object[]{r7}));
        return;
    L16:
        return;
    L10:
        r1 = null;
        goto L11
    }
}
