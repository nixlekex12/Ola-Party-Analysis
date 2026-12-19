package com.yy.hiyo.tools.revenue.giftact;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.UiThread;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.tools.revenue.report.ReportTrack;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PrivilegeGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a j = null;

    @Nullable
    private RecycleImageView h;

    @Nullable
    private Runnable i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public PrivilegeGuidePresenter() {
    }

    public static /* synthetic */ void jf(PrivilegeGuidePresenter r0, String r1, View r2) {
        pf(r0, r1, r2);
    }

    public static /* synthetic */ void kf(PrivilegeGuidePresenter r0) {
        qf(r0);
    }

    public static /* synthetic */ void lf(PrivilegeGuidePresenter r0) {
        mf(r0);
    }

    private static final void mf(PrivilegeGuidePresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        String r0 = com.yy.appbase.account.a.a().getString("key_benefits_guide_url", "");
        if (CommonExtensionsKt.k(r0) == false) goto L6;
        Intrinsics.e(r0);
        r4.nf(r0);
        com.yy.appbase.account.a.a().putString("key_benefits_guide_url", "");
        return;
    }

    @UiThread
    private final void nf(final String r4) {
        RecycleImageView r0 = this.h;
        if (r0 != null) goto L5;
        RecycleImageView r1 = new RecycleImageView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.h = r1;
        Intrinsics.e(r1);
        r1.setBackgroundColor(-16777216);
        RecycleImageView r2 = this.h;
        Intrinsics.e(r2);
        r2.setOnClickListener(new g(this, r4));
        RecycleImageView r3 = this.h;
        Intrinsics.e(r3);
        r3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    L17:
        com.yy.base.imageloader.g.C(this.h, r4, a1.f().m(), a1.f().e());
        ef().getExtLayer().addView(this.h);
        if (this.i != null) goto L20;
        this.i = new h(this);
    L20:
        ReportTrack.a.o(r4);
        u.Z(this.i);
        u.X(this.i, 5000);
        return;
    L5:
        if (r0 == null) goto L17;
        if (r0.getParent() == null) goto L17;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L17;
        ViewParent r5 = r0.getParent();     // Catch: Exception -> L12
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L12
        ((ViewGroup) r5).removeView(r0);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L17;
        throw e;
    }

    private static final void pf(PrivilegeGuidePresenter r1, String r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$url");
        u.Z(r1.i);
        RecycleImageView r4 = r1.h;
        if (r4 != null) goto L5;
    L15:
        ReportTrack.a.n(r2);
        return;
    L5:
        if (r4.getParent() == null) goto L15;
        if ((r4.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r5 = r4.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r5).removeView(r4);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    }

    private static final void qf(PrivilegeGuidePresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        RecycleImageView r3 = r2.h;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.getParent() != null) goto L7;
        return;
    L7:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r0 = r3.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r0).removeView(r3);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L21;
        throw e;
    L21:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        if (r4 == true) goto L6;
        u.X(new f(this), 1000);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        u.Z(this.i);
        RecycleImageView r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getParent() != null) goto L7;
        return;
    L7:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L21;
        throw e;
    L21:
        return;
    }
}
