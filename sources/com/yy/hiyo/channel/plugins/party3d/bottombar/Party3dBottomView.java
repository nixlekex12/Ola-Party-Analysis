package com.yy.hiyo.channel.plugins.party3d.bottombar;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.c3;
import com.yy.appbase.unifyconfig.config.d3;
import com.yy.appbase.unifyconfig.config.o3;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.d;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.component.bottombar.virtual.n;
import com.yy.hiyo.channel.databinding.t1;
import com.yy.hiyo.mvp.base.f;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import net.ihago.money.api.dressup.EGender;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Party3dBottomView extends n implements t {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ Party3dBottomView a;

        b(Party3dBottomView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            CircleImageView r3 = Party3dBottomView.c4(this.a).k;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.ivVirtualPersonReceiveGuide");
            k.Y(r3);
        }
    }

    static {
        k = new a(null);
    }

    public Party3dBottomView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.j = new com.yy.base.event.kvo.helper.a(this);
    }

    public static final /* synthetic */ t1 c4(Party3dBottomView r0) {
        return r0.getBinding();
    }

    private final void d4(UserInfoKS r14, Integer r15) {
        StringBuilder r0 = new StringBuilder();
        r0.append("handleAvatar avatar3d: ");
        r0.append(r14.avatar3d);
        r0.append(", dressGender: ");
        if (r15 == null) goto L6;
        String r1 = r15.toString();
        if (r1 == null) goto L6;
    L7:
        r0.append(r1);
        boolean r2 = false;
        m.l("Party3dBottomView", r0.toString(), new Object[0]);
        if (CommonExtensionsKt.k(r14.avatar3d) == false) goto L11;
        g.D(getBinding().j, r14.avatar3d, 35, 35, R.drawable.bottom_party_3d_virtual_btn);
        return;
    L11:
        com.yy.appbase.unifyconfig.config.a r16 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEFAULT_GENDER_DRESS);
        final d3 r5 = null;
        if ((r16 instanceof c3) == false) goto L14;
        c3 r17 = (c3) r16;
    L15:
        if (r17 == null) goto L17;
        r5 = r17.a();
    L17:
        if (r5 != null) goto L19;
        m.d("Party3dBottomView", "handleAvatar config is null", new Object[0]);
        RoundImageView r18 = getBinding().j;
    L39:
        g.Z(R.drawable.bottom_party_3d_virtual_btn, r18, d.a());
        return;
    L19:
        if (r15 == null) goto L37;
        int r19 = r15.intValue();
        if (r19 != EGender.GENDER_MAN.getValue()) goto L25;
        o3 r110 = r5.b();
    L23:
        String r111 = r110.a();
        m.l("Party3dBottomView", "handleAvatar url: " + r111, new Object[0]);
        if (r111 != null) goto L31;
    L32:
        r2 = true;
    L33:
        r18 = getBinding().j;
        if (r2 == true) goto L39;
        g.D(r18, r111, 35, 35, R.drawable.bottom_party_3d_virtual_btn);
        return;
    L31:
        if (h.C(r111) == false) goto L33;
    L25:
        if (r19 != EGender.GENDER_WOMEN.getValue()) goto L27;
        r110 = r5.a();
        goto L23
    L27:
        r110 = r5.c();
        goto L23
    L37:
        com.hgrouter.service.b r112 = ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
        Intrinsics.checkNotNullExpressionValue(r112, "getService(IDressApiService::class.java)");
        com.duowan.hiyo.dress.base.b.a.a((com.duowan.hiyo.dress.base.b) r112, "", r.r(new Long[]{Long.valueOf(com.yy.appbase.account.b.n())}), false, new Party3dBottomView$handleAvatar$1(this, r5), 4, null);
        return;
    L14:
        r17 = null;
    L6:
        r1 = "null";
        goto L7
    }

    static /* synthetic */ void e4(Party3dBottomView r0, UserInfoKS r1, Integer r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.d4(r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.virtual.n
    public void C3() {
        super.C3();
        setClipChildren(false);
        this.j.d(((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()));
        z.i().p(com.yy.appbase.notify.a.a1, this);
    }

    public final void f4() {
        CircleImageView r0 = getBinding().k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivVirtualPersonReceiveGuide");
        k.E(r0);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.virtual.n, com.yy.hiyo.channel.component.bottombar.f
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.virtual.n, com.yy.hiyo.channel.component.bottombar.f
    @NotNull
    public Integer getViewType() {
        return 4;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.virtual.n, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void i4(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "avatar");
        ObjectAnimator r0 = com.yy.base.ani.g.d(getBinding().k, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{w0.d(20.0f)}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.5f, 1.0f})}).setDuration(1000);
        Intrinsics.checkNotNullExpressionValue(r0, "ofPropertyValuesHolder(\n…      ).setDuration(1000)");
        g.C(getBinding().k, r9, 20, 20);
        r0.addListener(new b(this));
        r0.start();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r6) {
        if (r6 != null) goto L10;
        return;
    L10:
        m.l("Party3dBottomView", "notify id: " + r6.a + ", gender: " + r6.b, new Object[0]);     // Catch: Exception -> L7
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");     // Catch: Exception -> L7
        Object r7 = r6.b;     // Catch: Exception -> L7
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L7
        d4(r2, (Integer) r7);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        m.d("Party3dBottomView", "notify error: " + Log.getStackTraceString(e), new Object[0]);
    }

    @KvoMethodAnnotation(name = "avatar3d", sourceClass = UserInfoKS.class, thread = 1)
    public final void onAvatar3d(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "eventIntent.source()");
        e4(this, (UserInfoKS) r4, null, 2, null);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z.i().p(com.yy.appbase.notify.a.a1, this);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.virtual.n
    public void setPresenter(@NotNull com.yy.hiyo.channel.component.bottombar.e r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        super.setPresenter(r2);
        setMPresenter((Party3dBottomPresenter) r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.virtual.n, com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.component.bottombar.e) r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.virtual.n, com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        f.b(this, r1);
    }
}
