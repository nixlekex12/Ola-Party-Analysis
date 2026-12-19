package com.yy.hiyo.tools.revenue.cp;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.cp.base.bean.e;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class CpGiftInvitePanel extends l {

    @NotNull
    private final d a;

    @NotNull
    private final View b;
    private YYTextView c;
    private YYTextView d;
    private YYTextView f;
    private CircleImageView g;
    private CircleImageView h;
    private YYTextView i;
    private YYTextView j;

    @Nullable
    private e k;

    public CpGiftInvitePanel(@NotNull Context r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.a = r3;
        View r4 = View.inflate(r2, R.layout.panel_vs_cp_invite, null);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(context, R.layou…panel_vs_cp_invite, null)");
        this.b = r4;
        setContent(r4);
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r6 = (RelativeLayout.LayoutParams) r5;
        r6.width = -1;
        r6.height = w0.d(292.0f);
        r6.addRule(12);
        r4.setLayoutParams(r6);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        setCanHideOutside(false);
        initView();
    }

    public static final /* synthetic */ e U(CpGiftInvitePanel r0) {
        return r0.k;
    }

    public static final /* synthetic */ void V(CpGiftInvitePanel r0, boolean r1) {
        r0.hide(r1);
    }

    private final void initView() {
        View r0 = findViewById(R.id.cp_invite_tips_tv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.cp_invite_tips_tv)");
        this.c = (YYTextView) r0;
        View r1 = findViewById(R.id.cp_rebate_expire_tv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.cp_rebate_expire_tv)");
        this.d = (YYTextView) r1;
        View r2 = findViewById(R.id.cp_inviter_name_tv);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.cp_inviter_name_tv)");
        this.f = (YYTextView) r2;
        View r3 = findViewById(R.id.cp_inviter_avatar_iv);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.cp_inviter_avatar_iv)");
        this.g = (CircleImageView) r3;
        View r4 = findViewById(R.id.cp_invite_my_avatar_iv);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.cp_invite_my_avatar_iv)");
        this.h = (CircleImageView) r4;
        View r5 = findViewById(R.id.cp_invite_accept_btn);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.cp_invite_accept_btn)");
        this.i = (YYTextView) r5;
        View r6 = findViewById(R.id.cp_invite_reject_btn);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.cp_invite_reject_btn)");
        this.j = (YYTextView) r6;
        YYTextView r7 = this.i;
        if (r7 != null) goto L5;
        Intrinsics.x("mAcceptBtn");
        YYTextView r8 = null;
    L6:
        k.k(r8, 0, new AnonymousClass1(this), 1, null);
        YYTextView r9 = this.j;
        if (r9 != null) goto L9;
        Intrinsics.x("mIgnoreBtn");
        YYTextView r10 = null;
    L10:
        k.k(r10, 0, new AnonymousClass2(this), 1, null);
        return;
    L9:
        r10 = r9;
        goto L10
    L5:
        r8 = r7;
        goto L6
    }

    public final void W() {
        if (isShowing() == true) goto L5;
        return;
    L5:
        hide(true);
    }

    public final void X(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "layer");
        if (isShowing() == false) goto L5;
        return;
    L5:
        r2.xc(this, true);
    }

    @NotNull
    public final d getCallback() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull e r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        this.k = r9;
        YYTextView r0 = this.f;
        YYTextView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mInviterNameTv");
        r0 = null;
    L5:
        UserInfo r2 = r9.c();
        if (r2 == null) goto L10;
        String r3 = r2.nick;
        if (r3 == null) goto L10;
    L11:
        r0.setText(r3);
        CircleImageView r4 = this.g;
        if (r4 != null) goto L14;
        Intrinsics.x("mInviterAvatarIv");
        r4 = null;
    L14:
        StringBuilder r5 = new StringBuilder();
        UserInfo r6 = r9.c();
        if (r6 == null) goto L17;
        String r7 = r6.avatar;
    L18:
        r5.append(r7);
        r5.append(x1.s(40));
        g.R(r4, r5.toString(), R.drawable.icon_avatar_default_male);
        CircleImageView r8 = this.h;
        if (r8 != null) goto L21;
        Intrinsics.x("mMyAvatarIv");
        r8 = null;
    L21:
        StringBuilder r10 = new StringBuilder();
        UserInfo r11 = r9.d();
        if (r11 == null) goto L24;
        String r12 = r11.avatar;
    L25:
        r10.append(r12);
        r10.append(x1.s(40));
        g.R(r8, r10.toString(), R.drawable.icon_avatar_default_female);
        YYTextView r13 = this.d;
        if (r13 != null) goto L28;
        Intrinsics.x("mInviteExpireTv");
    L29:
        r1.setText(x0.l(R.string.tips_cp_gift_rebate_time, new Object[]{Long.valueOf(r9.a() / ((long) 60))}));
        return;
    L28:
        r1 = r13;
        goto L29
    L24:
        r12 = null;
        goto L25
    L17:
        r7 = null;
    L10:
        r3 = "";
        goto L11
    }
}
