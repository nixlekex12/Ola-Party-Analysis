package com.yy.hiyo.channel.plugins.cp.room.panel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CpApplyPanel extends l {

    @NotNull
    private final d a;

    @NotNull
    private final View b;
    private YYTextView c;
    private YYTextView d;
    private CircleImageView f;
    private RecycleImageView g;
    private YYImageView h;
    private CircleImageView i;
    private YYTextView j;
    private YYTextView k;

    @Nullable
    private com.yy.hiyo.cp.base.bean.c l;

    public CpApplyPanel(@NotNull Context r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.a = r3;
        View r4 = View.inflate(r2, R.layout.panel_cp_apply, null);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(context, R.layout.panel_cp_apply, null)");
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

    public static /* synthetic */ void U(CpApplyPanel r0, View r1) {
        Y(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.cp.base.bean.c V(CpApplyPanel r0) {
        return r0.l;
    }

    public static final /* synthetic */ void W(CpApplyPanel r0, boolean r1) {
        r0.hide(r1);
    }

    private static final void Y(CpApplyPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hide(true);
        r0.a.a(r0.l);
    }

    private final void initView() {
        View r0 = findViewById(R.id.cp_invite_tips_tv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.cp_invite_tips_tv)");
        this.c = (YYTextView) r0;
        View r1 = findViewById(R.id.cp_inviter_name_tv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.cp_inviter_name_tv)");
        this.d = (YYTextView) r1;
        View r2 = findViewById(R.id.cp_inviter_avatar_iv);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.cp_inviter_avatar_iv)");
        this.f = (CircleImageView) r2;
        View r3 = findViewById(R.id.cp_invite_my_avatar_iv);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.cp_invite_my_avatar_iv)");
        this.i = (CircleImageView) r3;
        View r4 = findViewById(R.id.cp_invite_accept_btn);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.cp_invite_accept_btn)");
        this.j = (YYTextView) r4;
        View r5 = findViewById(R.id.giftImg);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.giftImg)");
        this.g = (RecycleImageView) r5;
        View r6 = findViewById(R.id.closeImg);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.closeImg)");
        this.h = (YYImageView) r6;
        View r7 = findViewById(R.id.cp_invite_reject_btn);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.cp_invite_reject_btn)");
        this.k = (YYTextView) r7;
        YYTextView r8 = this.j;
        if (r8 != null) goto L5;
        Intrinsics.x("mAcceptBtn");
        YYTextView r9 = null;
    L6:
        k.k(r9, 0, new AnonymousClass1(this), 1, null);
        YYImageView r10 = this.h;
        if (r10 != null) goto L9;
        Intrinsics.x("closeImg");
        r10 = null;
    L9:
        r10.setOnClickListener(new a(this));
        YYTextView r11 = this.k;
        if (r11 != null) goto L12;
        Intrinsics.x("mIgnoreBtn");
        YYTextView r12 = null;
    L13:
        k.k(r12, 0, new AnonymousClass3(this), 1, null);
        return;
    L12:
        r12 = r11;
        goto L13
    L5:
        r9 = r8;
        goto L6
    }

    public final void X() {
        if (isShowing() == true) goto L5;
        return;
    L5:
        hide(true);
    }

    public final void Z(@NotNull e0 r2) {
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

    public final void setData(@NotNull com.yy.hiyo.cp.base.bean.c r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        this.l = r9;
        YYTextView r0 = this.d;
        YYTextView r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mInviterNameTv");
        r0 = null;
    L5:
        UserInfo r3 = r9.f();
        if (r3 == null) goto L10;
        String r4 = r3.nick;
        if (r4 == null) goto L10;
    L11:
        r0.setText(r4);
        CircleImageView r1 = this.f;
        if (r1 != null) goto L14;
        Intrinsics.x("mInviterAvatarIv");
        r1 = null;
    L14:
        UserInfo r5 = r9.f();
        if (r5 == null) goto L17;
        String r6 = r5.avatar;
    L18:
        float r7 = 40;
        g.D(r1, r6, w0.d(r7), w0.d(r7), R.drawable.icon_avatar_default_male);
        CircleImageView r8 = this.i;
        if (r8 != null) goto L21;
        Intrinsics.x("mMyAvatarIv");
        r8 = null;
    L21:
        UserInfo r10 = r9.g();
        if (r10 == null) goto L24;
        String r11 = r10.avatar;
    L25:
        g.D(r8, r11, w0.d(r7), w0.d(r7), R.drawable.icon_avatar_default_female);
        RecycleImageView r12 = this.g;
        if (r12 != null) goto L28;
        Intrinsics.x("giftImg");
        r12 = null;
    L28:
        float r13 = 60;
        g.C(r12, r9.d(), w0.d(r13), w0.d(r13));
        YYTextView r14 = this.c;
        if (r14 != null) goto L31;
        Intrinsics.x("mTipsTv");
        r14 = null;
    L31:
        r14.setText(r9.b());
        YYTextView r15 = this.d;
        if (r15 != null) goto L34;
        Intrinsics.x("mInviterNameTv");
        r15 = null;
    L34:
        r15.setText(r9.h());
        YYTextView r16 = this.j;
        if (r16 != null) goto L37;
        Intrinsics.x("mAcceptBtn");
        r16 = null;
    L37:
        r16.setText(r9.a());
        YYTextView r17 = this.k;
        if (r17 != null) goto L40;
        Intrinsics.x("mIgnoreBtn");
    L41:
        r2.setText(r9.e());
        return;
    L40:
        r2 = r17;
        goto L41
    L24:
        r11 = null;
        goto L25
    L17:
        r6 = null;
    L10:
        r4 = "";
        goto L11
    }
}
