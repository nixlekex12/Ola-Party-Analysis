package com.yy.hiyo.channel.pk;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.widget.LoopMicLabelView;
import com.yy.weight.image.CircleImageView;
import java.util.Arrays;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PkBeInvitedPanel extends l {

    @NotNull
    private final View a;
    private YYTextView b;
    private YYTextView c;
    private View d;
    private CircleImageView f;
    private CircleImageView g;
    private YYTextView h;

    @Nullable
    private com.yy.appbase.floatnotice.a i;
    private LoopMicLabelView j;

    @NotNull
    private final j k;

    public PkBeInvitedPanel(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        View r4 = View.inflate(r3, R.layout.panel_vs_pk_invite, null);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(context, R.layou…panel_vs_pk_invite, null)");
        this.a = r4;
        this.k = k.b(new PkBeInvitedPanel$mCountDownTimer$2(this));
        setContent(r4);
        ViewGroup.LayoutParams r0 = r4.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.width = -1;
        r1.height = w0.d(292.0f);
        r1.addRule(12);
        r4.setLayoutParams(r1);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        setCanHideOutside(false);
        initView();
    }

    public static final /* synthetic */ b U(PkBeInvitedPanel r0) {
        return r0.getMCountDownTimer();
    }

    public static final /* synthetic */ com.yy.appbase.floatnotice.a V(PkBeInvitedPanel r0) {
        return r0.i;
    }

    public static final /* synthetic */ void W(PkBeInvitedPanel r0, boolean r1) {
        r0.hide(r1);
    }

    public static final /* synthetic */ void X(PkBeInvitedPanel r0, long r1) {
        r0.c0(r1);
    }

    private final void c0(long r5) {
        SpannableStringBuilder r0 = new SpannableStringBuilder(x0.k(R.string.accept));
        d0 r2 = d0.a;
        String r6 = String.format("(%1ss)", Arrays.copyOf(new Object[]{Long.valueOf(r5)}, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "format(format, *args)");
        SpannableStringBuilder r1 = new SpannableStringBuilder(r6);
        r1.setSpan(com.yy.weight.span.f.d().e(11).c(x0.b(R.color.white)).b(), 0, r1.length(), 17);
        r0.append(r1);
        YYTextView r7 = this.h;
        if (r7 != null) goto L5;
        Intrinsics.x("mAcceptBtn");
        r7 = null;
    L5:
        r7.setText(r0);
    }

    private final b getMCountDownTimer() {
        return (b) this.k.getValue();
    }

    private final void initView() {
        View r0 = findViewById(R.id.pk_invite_tips_tv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.pk_invite_tips_tv)");
        this.b = (YYTextView) r0;
        View r1 = findViewById(R.id.pk_inviter_name_tv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.pk_inviter_name_tv)");
        this.c = (YYTextView) r1;
        View r2 = findViewById(R.id.pk_inviter_relation_flag);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.pk_inviter_relation_flag)");
        this.d = r2;
        View r3 = findViewById(R.id.pk_inviter_avatar_iv);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.pk_inviter_avatar_iv)");
        this.f = (CircleImageView) r3;
        View r4 = findViewById(R.id.pk_invite_my_avatar_iv);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.pk_invite_my_avatar_iv)");
        this.g = (CircleImageView) r4;
        View r5 = findViewById(R.id.pk_invite_accept_btn);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.pk_invite_accept_btn)");
        this.h = (YYTextView) r5;
        View r6 = findViewById(R.id.carousel_flag_view);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.carousel_flag_view)");
        this.j = (LoopMicLabelView) r6;
        YYTextView r7 = this.h;
        if (r7 != null) goto L5;
        Intrinsics.x("mAcceptBtn");
        r7 = null;
    L5:
        com.yy.weight.extensions.k.k(r7, 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(findViewById(R.id.pk_invite_reject_btn), 0, new AnonymousClass2(this), 1, null);
    }

    public final void Y() {
        if (isShowing() == true) goto L5;
        return;
    L5:
        hide(true);
        getMCountDownTimer().i();
    }

    public final void Z(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "layer");
        if (isShowing() == false) goto L5;
        return;
    L5:
        r2.xc(this, true);
    }

    public final void b0(@NotNull com.yy.appbase.floatnotice.a r6) {
        Intrinsics.checkNotNullParameter(r6, "notice");
        this.i = r6;
        YYTextView r0 = this.b;
        CharSequence r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mTipsTv");
        r0 = null;
    L5:
        com.yy.appbase.floatnotice.d r2 = r6.k();
        if (r2 == null) goto L8;
        CharSequence r3 = r2.a();
    L9:
        r0.setText(r3);
        YYTextView r4 = this.c;
        if (r4 != null) goto L12;
        Intrinsics.x("mInviterNameTv");
        r4 = null;
    L12:
        com.yy.appbase.floatnotice.d r5 = r6.s();
        if (r5 == null) goto L15;
        r1 = r5.a();
    L15:
        r4.setText(r1);
        if (r6.l() <= 0) goto L19;
        getMCountDownTimer().g(r6.l());
        return;
    L19:
        return;
    L8:
        r3 = null;
        goto L9
    }

    public final void destroy() {
        Y();
        getMCountDownTimer().i();
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCarouselFlag(int r2) {
        LoopMicLabelView r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x("loopMicLabelView");
        r0 = null;
    L5:
        r0.setCarouselFlag(r2);
    }

    public final void setFriendFlagVisible(boolean r3) {
        View r0 = null;
        if (r3 == false) goto L9;
        View r4 = this.d;
        if (r4 != null) goto L7;
        Intrinsics.x("mInviterRelationFlag");
    L8:
        com.yy.weight.extensions.k.Y(r0);
        return;
    L7:
        r0 = r4;
        goto L8
    L9:
        View r5 = this.d;
        if (r5 != null) goto L12;
        Intrinsics.x("mInviterRelationFlag");
    L13:
        com.yy.weight.extensions.k.E(r0);
        return;
    L12:
        r0 = r5;
        goto L13
    }

    public final void setInviterAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "inviterAvatarUrl");
        CircleImageView r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("mInviterAvatarIv");
        r0 = null;
    L5:
        g.Q(r0, r2);
    }

    public final void setOwnerAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        CircleImageView r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("mMyAvatarIv");
        r0 = null;
    L5:
        g.Q(r0, r2);
    }
}
