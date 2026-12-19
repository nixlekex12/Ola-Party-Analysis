package com.yy.hiyo.channel.plugins.voiceroom.plugin.bocaigame.game.prepare;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.IntRange;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.callback.f;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.config.na;
import com.yy.base.ani.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.seat.h;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.p;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.DR;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.loading.PokerGameDownloadingView;
import com.yy.hiyo.mvp.base.x;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class BocaiGamePrepareView extends YYConstraintLayout implements p {

    @NotNull
    private final com.yy.hiyo.channel.plugins.game.databinding.a d;

    @Nullable
    private h f;

    @NotNull
    private final x g;

    @Nullable
    private GameInfo h;

    @Nullable
    private Boolean i;

    @Nullable
    private Pair<Boolean, String> j;
    private boolean k;

    @Nullable
    private AnimatorSet l;

    public static final class a implements h0 {
        final /* synthetic */ BocaiGamePrepareView a;

        a(BocaiGamePrepareView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            m.l("BocaiGamePrepareView", "取消 关闭游戏", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            m.l("BocaiGamePrepareView", "确认 关闭游戏", new Object[0]);
            h r1 = BocaiGamePrepareView.y3(this.a);
            if (r1 == null) goto L5;
            Boolean r2 = Boolean.valueOf(r1.X6());
        L7:
            if (com.yy.appbase.extension.a.a(r2) == false) goto L11;
            h r0 = BocaiGamePrepareView.y3(this.a);
            if (r0 == null) goto L13;
            r0.G9();
            return;
        L13:
            return;
        L11:
            m.l("BocaiGamePrepareView", "关闭游戏失败", new Object[0]);
            return;
        L5:
            r2 = null;
            goto L7
        }
    }

    public static final class b implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ BocaiGamePrepareView a;

        b(BocaiGamePrepareView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "filePath");
            BocaiGamePrepareView.z3(this.a).c.qc(r2);
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }
    }

    public static final class c extends f {
        final /* synthetic */ BocaiGamePrepareView a;

        c(BocaiGamePrepareView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            BocaiGamePrepareView.B3(this.a);
        }
    }

    @JvmOverloads
    public BocaiGamePrepareView(@NotNull Context r9, @Nullable AttributeSet r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        super(r9, r10);
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r12 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.game.databinding.a r13 = com.yy.hiyo.channel.plugins.game.databinding.a.b(r12, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(this, Boc…eLoadingBinding::inflate)");
        this.d = r13;
        x r14 = new x(null, 1, null);
        this.g = r14;
        k.k(r13.b, 0, new AnonymousClass1(this), 1, null);
        r13.c.setImageScaleType(ImageView.ScaleType.FIT_CENTER);
        r14.E0(Lifecycle.Event.ON_START);
        r14.E0(Lifecycle.Event.ON_RESUME);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r15 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r13 = com.yy.hiyo.channel.plugins.game.databinding.a.b(r15, this);
        goto L7
    }

    public /* synthetic */ BocaiGamePrepareView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ void B3(BocaiGamePrepareView r0) {
        r0.L3();
    }

    public static final /* synthetic */ void C3(BocaiGamePrepareView r0, GameInfo r1, int r2, int r3) {
        r0.N3(r1, r2, r3);
    }

    public static final /* synthetic */ void D3(BocaiGamePrepareView r0, int r1) {
        r0.setProgress(r1);
    }

    public static final /* synthetic */ void H3(BocaiGamePrepareView r0, boolean r1, Pair r2) {
        r0.S3(r1, r2);
    }

    public static final /* synthetic */ void J3(BocaiGamePrepareView r0) {
        r0.T3();
    }

    private final void K3() {
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).x(new f0.e().c(true).e(x0.k(R.string.short_tips_close_prepare)).d(new a(this)).a());
    }

    private final void L3() {
        GameInfo r0 = this.h;
        if (r0 == null) goto L7;
        String r1 = r0.gid;
        if (r1 == null) goto L7;
        String r2 = na.b.b(r1);
    L8:
        m.l("BocaiGamePrepareView", "loadResource:" + r2, new Object[0]);
        if (TextUtils.isEmpty(r2) == true) goto L11;
        this.d.c.setEffectUrl(r2);
        return;
    L11:
        DyResLoader r3 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r4 = DR.icon_dezhoupoker_logo;
        Intrinsics.checkNotNullExpressionValue(r4, "icon_dezhoupoker_logo");
        r3.c(r4, new b(this));
        return;
    L7:
        r2 = "";
        goto L8
    }

    private final void M3() {
        AnimatorSet r0 = this.l;
        if (r0 == null) goto L5;
        r0.cancel();
        r0.removeAllListeners();
    L5:
        this.d.c.destroy();
    }

    private final void N3(GameInfo r2, int r3, int r4) {
        m.l("BocaiGamePrepareView", "setData %s, count %d", new Object[]{r2, Integer.valueOf(r3)});
        if (r2 == null) goto L10;
        this.h = r2;
        Boolean r5 = this.i;
        if (r5 != null) goto L7;
        return;
    L7:
        if (this.j == null) goto L12;
        Intrinsics.e(r5);
        boolean r6 = r5.booleanValue();
        Pair<Boolean, String> r7 = this.j;
        Intrinsics.e(r7);
        S3(r6, r7);
        this.i = null;
        this.j = null;
        return;
    L12:
        return;
    }

    private static final void O3(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void P3(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void Q3(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void R3(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private final void S3(boolean r4, Pair<Boolean, String> r5) {
        m.l("BocaiGamePrepareView", "setState isManager %b, state的第一个值%s, 第二个值:%s", new Object[]{Boolean.valueOf(r4), r5.first, r5.second});
        if (this.h != null) goto L5;
        this.i = Boolean.valueOf(r4);
        this.j = r5;
    L5:
        if (r4 == false) goto L7;
        setOwnerShowState(r5);
        return;
    L7:
        setGuestShowState(r5);
    }

    private final void T3() {
        AnimatorSet r0 = this.l;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isRunning());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L9;
        return;
    L9:
        ObjectAnimator r2 = g.a(this.d.c, View.SCALE_X, new float[]{0.0f, 1.1f, 1.0f});
        ObjectAnimator r3 = g.a(this.d.c, View.SCALE_Y, new float[]{0.0f, 1.1f, 1.0f});
        AnimatorSet r4 = com.yy.base.ani.f.a();
        this.l = r4;
        Intrinsics.e(r4);
        r4.setDuration(1000);
        r4.playTogether(new Animator[]{r2, r3});
        r4.addListener(new c(this));
        r4.start();
        return;
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void r3(Function1 r0, Object r1) {
        Q3(r0, r1);
    }

    public static /* synthetic */ void s3(Function1 r0, Object r1) {
        P3(r0, r1);
    }

    private final void setGuestShowState(Pair<Boolean, String> r2) {
        if (Intrinsics.c((String) r2.second, "LOADING") == false) goto L5;
        PokerGameDownloadingView r3 = this.d.f;
        int r0 = 0;
    L6:
        r3.setVisibility(r0);
        return;
    L5:
        r3 = this.d.f;
        r0 = 8;
        goto L6
    }

    private final void setOwnerShowState(Pair<Boolean, String> r2) {
        if (Intrinsics.c((String) r2.second, "LOADING") == false) goto L5;
        PokerGameDownloadingView r3 = this.d.f;
        int r0 = 0;
    L6:
        r3.setVisibility(r0);
        return;
    L5:
        r3 = this.d.f;
        r0 = 8;
        goto L6
    }

    private final void setProgress(@IntRange int r6) {
        boolean r0 = true;
        m.l("BocaiGamePrepareView", "setProgress %s", new Object[]{Integer.valueOf(r6)});
        if (r6 >= 0) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == false) goto L10;
        this.d.f.setVisibility(0);
        this.d.f.setProgress(r6);
        return;
    L10:
        this.d.f.setVisibility(8);
        return;
    L5:
        if (r6 >= 100) goto L7;
        goto L7
    }

    public static /* synthetic */ void t3(Function1 r0, Object r1) {
        R3(r0, r1);
    }

    public static /* synthetic */ void u3(Function1 r0, Object r1) {
        O3(r0, r1);
    }

    public static final /* synthetic */ void v3(BocaiGamePrepareView r0) {
        r0.K3();
    }

    public static final /* synthetic */ x w3(BocaiGamePrepareView r0) {
        return r0.g;
    }

    public static final /* synthetic */ h y3(BocaiGamePrepareView r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.game.databinding.a z3(BocaiGamePrepareView r0) {
        return r0.d;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.p
    public void destroy() {
        this.k = true;
        this.d.f.destroy();
        M3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        M3();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.p
    public void setPresenter(@NotNull final h r5) {
        Intrinsics.checkNotNullParameter(r5, "presenter");
        this.f = r5;
        LiveData<GameInfo> r0 = r5.V();
        x r1 = this.g;
        final Function1<GameInfo, Unit> r2 = new C40251(this);
        r0.j(r1, new com.yy.hiyo.channel.plugins.voiceroom.plugin.bocaigame.game.prepare.a(r2));
        LiveData<Pair<Boolean, String>> r3 = r5.md();
        x r4 = this.g;
        final Function1<Pair<Boolean, String>, Unit> r6 = new AnonymousClass2(this, r5);
        r3.j(r4, new com.yy.hiyo.channel.plugins.voiceroom.plugin.bocaigame.game.prepare.b(r6));
        LiveData<Integer> r7 = r5.Ya();
        x r8 = this.g;
        final Function1<Integer, Unit> r9 = new AnonymousClass3(this);
        r7.j(r8, new com.yy.hiyo.channel.plugins.voiceroom.plugin.bocaigame.game.prepare.c(r9));
        LiveData<Boolean> r10 = r5.S9();
        x r11 = this.g;
        final Function1<Boolean, Unit> r12 = new AnonymousClass4(this);
        r10.j(r11, new d(r12));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.View
    public void setVisibility(int r3) {
        int r0 = getVisibility();
        super.setVisibility(r3);
        if (this.k == true) goto L10;
        if (r3 == 0) goto L6;
        M3();
        return;
    L6:
        if (r0 == r3) goto L12;
        if (r3 != 0) goto L13;
        T3();
        return;
    L13:
        return;
    L12:
        return;
    }
}
