package com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.w;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c extends ThemeBaseDialog {
    static final /* synthetic */ l<Object>[] o = null;
    private final int j;

    @NotNull
    private final w k;

    @Nullable
    private Set<Long> l;
    private TextView m;
    private LinearLayout n;

    public static final class a implements com.yy.hiyo.channel.plugins.audiopk.widget.theme.f {
        final /* synthetic */ c a;

        a(c r1) {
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
            TextView r7 = c.p(this.a);
            if (r7 != null) goto L11;
            Intrinsics.x("confirmView");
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
        final /* synthetic */ CircleImageView a;

        b(CircleImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            com.yy.base.imageloader.g.S(this.a, "", R.drawable.icon_avatar_default_female, R.drawable.icon_avatar_default_female);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            CircleImageView r0 = this.a;
            UserInfoKS r4 = (UserInfoKS) r.j0(r3);
            if (r4 == null) goto L5;
            String r5 = r4.avatar;
        L6:
            com.yy.base.imageloader.g.S(r0, r5, R.drawable.icon_avatar_default_female, R.drawable.icon_avatar_default_female);
            return;
        L5:
            r5 = null;
            goto L6
        }
    }

    static {
        o = new l[]{z.i(new PropertyReference1Impl(c.class, "userService", "getUserService()Lcom/yy/appbase/service/IUserInfoService;", 0))};
    }

    public c(int r2) {
        this.j = r2;
        this.k = new w(g0.class);
    }

    public static /* synthetic */ void o(c r0, View r1) {
        r(r0, r1);
    }

    public static final /* synthetic */ TextView p(c r0) {
        return r0.m;
    }

    private final g0 q() {
        return (g0) this.k.a(this, o[0]);
    }

    private static final void r(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c();
    }

    private final void t() {
        LinearLayout r0 = this.n;
        if (r0 != null) goto L5;
        Intrinsics.x("noSurrenderContainer");
        r0 = null;
    L5:
        r0.removeAllViews();
        Set<Long> r1 = this.l;
        if (r1 == null) goto L21;
        Iterator<T> r2 = r1.iterator();
    L9:
        if (r2.hasNext() == false) goto L29;
        long r3 = ((Number) r2.next()).longValue();
        if (r3 <= 0) goto L9;
        TextView r6 = this.m;
        if (r6 != null) goto L15;
        Intrinsics.x("confirmView");
        r6 = null;
    L15:
        CircleImageView r5 = new CircleImageView(r6.getContext());
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(CommonExtensionsKt.d(45).intValue(), CommonExtensionsKt.d(45).intValue());
        r7.setMarginStart(CommonExtensionsKt.d(5).intValue());
        r7.setMarginEnd(CommonExtensionsKt.d(5).intValue());
        r5.setLayoutParams(r7);
        r5.setImageResource(R.drawable.icon_avatar_default_female);
        LinearLayout r8 = this.n;
        if (r8 != null) goto L18;
        Intrinsics.x("noSurrenderContainer");
        r8 = null;
    L18:
        r8.addView(r5);
        g0 r9 = q();
        if (r9 == null) goto L9;
        r9.EB(r3, new b(r5));
        goto L9
    L29:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    protected void f(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        View r0 = r3.findViewById(R.id.positiveBtn);
        Intrinsics.checkNotNullExpressionValue(r0, "view.findViewById(R.id.positiveBtn)");
        this.m = (TextView) r0;
        View r4 = r3.findViewById(R.id.noSurrenderContainer);
        Intrinsics.checkNotNullExpressionValue(r4, "view.findViewById(R.id.noSurrenderContainer)");
        this.n = (LinearLayout) r4;
        t();
        TextView r5 = this.m;
        if (r5 != null) goto L5;
        Intrinsics.x("confirmView");
        r5 = null;
    L5:
        r5.setOnClickListener(new com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.b(this));
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    @NotNull
    protected View g(@NotNull ViewGroup r4) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r5 = LayoutInflater.from(r4.getContext()).inflate(R.layout.dialog_audio_pk_no_surrender, r4, false);
        Intrinsics.checkNotNullExpressionValue(r5, "from(parent.context).inf…, parent, false\n        )");
        return r5;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    protected void h() {
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    protected void i(@NotNull Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    protected void j(int r2, int r3) {
        super.j(r2, r3);
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r4 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        r4.F(r4.g(), r2).d(this).a().a(new a(this));
    }

    public final void s(@Nullable Set<Long> r2) {
        this.l = r2;
        if (getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == false) goto L6;
        t();
        return;
    }
}
