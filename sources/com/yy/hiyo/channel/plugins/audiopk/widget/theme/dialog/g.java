package com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.w;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.audiopk.pk.AudioPkReportTrack;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends ThemeBaseDialog {
    static final /* synthetic */ l<Object>[] t = null;
    private final int j;

    @NotNull
    private final w k;
    private long l;

    @NotNull
    private final Handler m;
    private boolean n;
    private long o;

    @Nullable
    private Function1<? super Boolean, Unit> p;
    private CircleImageView q;
    private TextView r;
    private TextView s;

    public static final class a implements com.yy.hiyo.channel.plugins.audiopk.widget.theme.f {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.f
        public void a(int r1, boolean r2, @Nullable com.yy.hiyo.dyres.inner.d r3, @Nullable Integer r4) {
            if (r4 == null) goto L4;
            int r5 = r4.intValue();
        L5:
            Drawable r6 = x0.e(r5);
            if (r6 != null) goto L8;
            r6 = x0.e(R.drawable.dialog_audio_pk_positive_0784ed_to_f63738_btn);
        L8:
            TextView r7 = g.r(this.a);
            if (r7 != null) goto L11;
            Intrinsics.x("refuseSurrenderView");
            r7 = null;
        L11:
            if (r2 == false) goto L13;
            Intrinsics.checkNotNullExpressionValue(r6, "drawable");
            r6 = new com.yy.weight.drawable.c(r6);
        L13:
            r7.setBackground(r6);
            return;
        L4:
            r5 = 0;
            goto L5
        }
    }

    public static final class b implements t {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            CircleImageView r3 = g.s(this.a);
            if (r3 != null) goto L5;
            Intrinsics.x("surrenderImg");
            r3 = null;
        L5:
            com.yy.base.imageloader.g.S(r3, "", R.drawable.icon_avatar_default_female, R.drawable.icon_avatar_default_female);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            CircleImageView r0 = g.s(this.a);
            String r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("surrenderImg");
            r0 = null;
        L5:
            UserInfoKS r4 = (UserInfoKS) r.j0(r3);
            if (r4 == null) goto L8;
            r1 = r4.avatar;
        L8:
            if (r1 != null) goto L10;
            r1 = "";
        L10:
            com.yy.base.imageloader.g.S(r0, r1, R.drawable.icon_avatar_default_female, R.drawable.icon_avatar_default_female);
        }
    }

    static {
        t = new l[]{z.i(new PropertyReference1Impl(g.class, "userService", "getUserService()Lcom/yy/appbase/service/IUserInfoService;", 0))};
    }

    public g(int r2, long r3) {
        this.j = r2;
        this.k = new w(g0.class);
        this.l = r3;
        this.m = new Handler();
    }

    private final void C() {
        g0 r0 = w();
        if (r0 != null) goto L5;
        return;
    L5:
        long r1 = this.o;
        if (r1 > 0) goto L12;
        CircleImageView r2 = this.q;
        if (r2 != null) goto L10;
        Intrinsics.x("surrenderImg");
        r2 = null;
    L10:
        com.yy.base.imageloader.g.S(r2, "", R.drawable.icon_avatar_default_female, R.drawable.icon_avatar_default_female);
        return;
    L12:
        r0.EB(r1, new b(this));
    }

    public static /* synthetic */ void o(g r0) {
        v(r0);
    }

    public static /* synthetic */ void p(g r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void q(g r0, View r1) {
        y(r0, r1);
    }

    public static final /* synthetic */ TextView r(g r0) {
        return r0.s;
    }

    public static final /* synthetic */ CircleImageView s(g r0) {
        return r0.q;
    }

    private final void t(boolean r2) {
        if (this.n == false) goto L5;
        return;
    L5:
        this.n = true;
        Function1<? super Boolean, Unit> r0 = this.p;
        if (r0 == null) goto L9;
        r0.invoke(Boolean.valueOf(r2));
        return;
    }

    private final void u() {
        if (this.l > 0) goto L6;
        c();
        return;
    L6:
        StringBuilder r0 = new StringBuilder();
        r0.append(x0.k(R.string.tips_surrender_rejected));
        r0.append(' ');
        long r6 = 1000;
        r0.append(x0.l(R.string.tips_ktv_ending_coundown, new Object[]{String.valueOf((int) (this.l / r6))}));
        String r1 = r0.toString();
        TextView r2 = this.s;
        if (r2 != null) goto L9;
        Intrinsics.x("refuseSurrenderView");
        r2 = null;
    L9:
        r2.setText(r1);
        this.m.postDelayed(new d(this), 1000);
        this.l -= r6;
    }

    private static final void v(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.u();
    }

    private final g0 w() {
        return (g0) this.k.a(this, t[0]);
    }

    private final void x() {
        TextView r0 = this.r;
        TextView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("surrenderView");
        r0 = null;
    L5:
        r0.setOnClickListener(new e(this));
        TextView r2 = this.s;
        if (r2 != null) goto L8;
        Intrinsics.x("refuseSurrenderView");
    L9:
        r1.setOnClickListener(new f(this));
        return;
    L8:
        r1 = r2;
        goto L9
    }

    private static final void y(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c();
        r0.t(true);
        AudioPkReportTrack.a.f();
    }

    private static final void z(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c();
        r0.t(false);
    }

    public final void A(@Nullable Function1<? super Boolean, Unit> r2) {
        if (Intrinsics.c(r2, this.p) == false) goto L5;
        return;
    L5:
        this.p = r2;
    }

    public final void B(long r4) {
        if (this.o != r4) goto L5;
        return;
    L5:
        this.o = r4;
        if (getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == false) goto L9;
        C();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    protected void f(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        View r0 = r3.findViewById(R.id.negativeBtn);
        Intrinsics.checkNotNullExpressionValue(r0, "view.findViewById(R.id.negativeBtn)");
        this.r = (TextView) r0;
        View r1 = r3.findViewById(R.id.positiveBtn);
        Intrinsics.checkNotNullExpressionValue(r1, "view.findViewById(R.id.positiveBtn)");
        this.s = (TextView) r1;
        View r4 = r3.findViewById(R.id.surrenderImg);
        Intrinsics.checkNotNullExpressionValue(r4, "view.findViewById(R.id.surrenderImg)");
        this.q = (CircleImageView) r4;
        x();
        C();
        u();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    @NotNull
    protected View g(@NotNull ViewGroup r4) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r5 = LayoutInflater.from(r4.getContext()).inflate(R.layout.dialog_audio_pk_surrender, r4, false);
        Intrinsics.checkNotNullExpressionValue(r5, "from(parent.context).inf…, parent, false\n        )");
        return r5;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    protected void h() {
        this.m.removeCallbacksAndMessages(null);
        t(false);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    protected void i(@NotNull Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
        r2.setCanceledOnTouchOutside(false);
        r2.setCancelable(false);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    protected void j(int r2, int r3) {
        super.j(r2, r3);
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r4 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        r4.F(r4.g(), r2).d(this).a().a(new a(this));
    }
}
