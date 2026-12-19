package com.yy.hiyo.bbs.bussiness.tag.square.v3.guide;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.bbs.databinding.l1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e extends l {
    private View a;

    @Nullable
    private a b;

    public interface a {
        void c();

        void g();

        void h();

        void i();
    }

    public e(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        X();
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    public static /* synthetic */ void U(View r0) {
        Y(r0);
    }

    public static /* synthetic */ void V(e r0, View r1) {
        b0(r0, r1);
    }

    public static /* synthetic */ void W(e r0, View r1) {
        Z(r0, r1);
    }

    private final void X() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        l1 r0 = l1.c(r2);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(LayoutPos…ishGuideBinding::inflate)");
        YYConstraintLayout r3 = r0.b();
        Intrinsics.checkNotNullExpressionValue(r3, "binding.root");
        this.a = r3;
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -2);
        r4.addRule(12);
        View r5 = this.a;
        View r6 = null;
        if (r5 != null) goto L10;
        Intrinsics.x("contentView");
        r5 = null;
    L10:
        setContent(r5, r4);
        UserInfoKS r7 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r7, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        if (r7.ver <= 0) goto L13;
        r0.g.setText(x0.l(R.string.title_post_publish_hi, new Object[]{r7.nick}));
    L13:
        View r8 = this.a;
        if (r8 != null) goto L16;
        Intrinsics.x("contentView");
    L17:
        r6.setOnClickListener(new b());
        r0.b.setOnClickListener(new c(this));
        r0.d.setOnClickListener(new d(this));
        return;
    L16:
        r6 = r8;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r9 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r0 = l1.c(r9);
        goto L7
    }

    private static final void Y(View r0) {
    }

    private static final void Z(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.b;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    private static final void b0(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.b;
        if (r2 == null) goto L6;
        r2.i();
        return;
    }

    @Nullable
    public final a getStatusListener() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        a r0 = this.b;
        if (r0 == null) goto L6;
        r0.g();
        return;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        a r0 = this.b;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }

    public final void setStatusListener(@Nullable a r1) {
        this.b = r1;
    }
}
