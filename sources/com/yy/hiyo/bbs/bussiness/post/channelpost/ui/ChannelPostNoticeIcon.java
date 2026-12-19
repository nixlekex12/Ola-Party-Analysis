package com.yy.hiyo.bbs.bussiness.post.channelpost.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.hiyo.game.base.widget.SimpleAnimationListener;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelPostNoticeIcon extends YYFrameLayout implements com.yy.hiyo.mvp.base.g, androidx.lifecycle.m, com.yy.base.memoryrecycle.views.g.a {

    @NotNull
    private String a;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.o b;

    public static final class a extends SimpleAnimationListener {
        final /* synthetic */ ChannelPostNoticeIcon a;

        a(ChannelPostNoticeIcon r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r2) {
            ChannelPostNoticeIcon.mc(this.a, r2);
        }
    }

    @JvmOverloads
    public ChannelPostNoticeIcon(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ChannelPostNoticeIcon(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.a = "";
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.bbs.databinding.o r8 = com.yy.hiyo.bbs.databinding.o.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Cha…geNoticeBinding::inflate)");
        this.b = r8;
        addListener(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.bbs.databinding.o.b(r9, this);
        goto L7
    }

    public /* synthetic */ ChannelPostNoticeIcon(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void Ac(ChannelPostNoticeIcon r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.getAnimation() == null) goto L5;
        return;
    L5:
        YYTextView r0 = r3.b.b;
        if (r0 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.channelPostRedDotText");
        if (r0.getVisibility() != 0) goto L10;
        boolean r1 = true;
    L11:
        if (r1 == true) goto L14;
        r3.stopAnim();
        return;
    L10:
        r1 = false;
    L14:
        Animation r2 = AnimationUtils.loadAnimation(r3.getContext(), R.anim.hago_shake);
        r3.setTag(R.anim.hago_shake, Boolean.TRUE);
        r2.setAnimationListener(new a(r3));
        r3.startAnimation(r2);
    }

    public static /* synthetic */ void gc(ChannelPostNoticeIcon r0, n r1, View r2) {
        xc(r0, r1, r2);
    }

    public static /* synthetic */ void hc(ChannelPostNoticeIcon r0, Integer r1) {
        wc(r0, r1);
    }

    public static /* synthetic */ void jc(ChannelPostNoticeIcon r0) {
        Ac(r0);
    }

    public static /* synthetic */ void lc(ChannelPostNoticeIcon r0) {
        qc(r0);
    }

    public static final /* synthetic */ void mc(ChannelPostNoticeIcon r0, Animation r1) {
        r0.pc(r1);
    }

    private final void pc(Animation r3) {
        u.X(new m(this), 4000);
    }

    private static final void qc(ChannelPostNoticeIcon r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (Intrinsics.c(Boolean.TRUE, r2.getTag(R.anim.hago_shake)) == true) goto L5;
        return;
    L5:
        if (r2.isAttachToWindow() == true) goto L7;
        return;
    L7:
        if (r2.isWindowInVisible() == true) goto L12;
        r2.startAnim();
        return;
    }

    private static final void wc(ChannelPostNoticeIcon r6, Integer r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r7 != null) goto L5;
    L20:
        YYTextView r8 = r6.b.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.channelPostRedDotText");
        com.yy.weight.extensions.k.E(r8);
        r6.stopAnim();
        return;
    L5:
        if (r7.intValue() < 0) goto L20;
        YYTextView r1 = r6.b.b;
        r1.setBackgroundResource(R.drawable.channel_post_red_dot);
        if (r7.intValue() != 0) goto L12;
        r1.setText("");
        ViewGroup.LayoutParams r9 = r1.getLayoutParams();
        float r2 = 12.0f;
    L9:
        r9.width = w0.d(r2);
        ViewGroup.LayoutParams r10 = r1.getLayoutParams();
        r10.height = w0.d(r2);
        r1.setPadding(0, 0, 0, 0);
    L10:
        r1.requestLayout();
        YYTextView r11 = r6.b.b;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.channelPostRedDotText");
        com.yy.weight.extensions.k.Y(r11);
        r6.startAnim();
        return;
    L12:
        if (r7.intValue() >= 100) goto L14;
        String r3 = String.valueOf(r7);
    L15:
        r1.setText(r3);
        if (r7.intValue() >= 10) goto L18;
        r9 = r1.getLayoutParams();
        r2 = 18.0f;
        goto L9
    L18:
        r1.getLayoutParams().width = -2;
        r1.getLayoutParams().height = -2;
        int r12 = w0.d(4.0f);
        int r4 = (int) (((double) r12) * 1.5d);
        r1.setPadding(r4, r12, r4, r12);
        goto L10
    L14:
        r3 = "99+";
        goto L15
    }

    private static final void xc(ChannelPostNoticeIcon r1, n r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$presenter");
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r4 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        if (r1.uc() == false) goto L5;
        String r0 = "1";
    L6:
        r4.a(r0, r1.a);
        r2.Y0();
        return;
    L5:
        r0 = "0";
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public void onViewInvisible(@Nullable com.yy.base.memoryrecycle.views.g r3) {
        com.yy.base.logger.m.l("ChannelPostNoticeIcon", "onViewInvisible", new Object[0]);
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public void onViewVisible(@Nullable com.yy.base.memoryrecycle.views.g r3) {
        com.yy.base.logger.m.l("ChannelPostNoticeIcon", "onViewVisible", new Object[0]);
        if (Intrinsics.c(Boolean.TRUE, getTag(R.anim.hago_shake)) == false) goto L6;
        startAnim();
        return;
    }

    public final void setChannelId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        this.a = r2;
    }

    public void setPresenter(@NotNull final n r4) {
        Intrinsics.checkNotNullParameter(r4, "presenter");
        r4.mo770getLifeCycleOwner().getLifecycle().a(this);
        r4.r1().j(r4.mo770getLifeCycleOwner(), new j(this));
        setOnClickListener(new k(this, r4));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((n) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void startAnim() {
        postDelayed(new l(this), 500);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void stopAnim() {
        setTag(R.anim.hago_shake, Boolean.FALSE);
        clearAnimation();
    }

    public final boolean uc() {
        if (this.b.b.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }
}
