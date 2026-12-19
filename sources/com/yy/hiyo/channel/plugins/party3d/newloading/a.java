package com.yy.hiyo.channel.plugins.party3d.newloading;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnticipateInterpolator;
import com.duowan.hiyo.virtualscene.base.VirtualSceneModuleData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.callback.f;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.pc;
import com.yy.base.ani.g;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.event.fw.FWEventAnnotation;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.o;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.plugins.party3d.databinding.y;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.l;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends YYConstraintLayout {

    @NotNull
    public static final b l = null;

    @NotNull
    private final j d;

    @NotNull
    private final y f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final List<String> h;
    private int i;

    @NotNull
    private final c j;

    @NotNull
    private final d k;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.party3d.newloading.a$a, reason: collision with other inner class name */
    public static final class C1610a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;
        final /* synthetic */ GameInfo b;

        C1610a(a r1, GameInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            m.d("New3dLoadingView", "loading game progress bar fail!!!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r5) {
            Intrinsics.checkNotNullParameter(r5, "svgaVideoEntity");
            a.r3(this.a).i.A();
            GameInfo r6 = this.b;
            if (r6 == null) goto L6;
            List r0 = a.t3(this.a);
            pc.a r1 = pc.b;
            String r2 = r6.gid;
            Intrinsics.checkNotNullExpressionValue(r2, "it.gid");
            String r7 = r6.getModulerVer();
            Intrinsics.checkNotNullExpressionValue(r7, "it.modulerVer");
            r0.addAll(r1.a(r2, r7));
        L6:
            if (a.t3(this.a).isEmpty() == false) goto L8;
            a.r3(this.a).c.setText(x0.k(R.string.newloading_tips_default_game_brief));
        L9:
            a.r3(this.a).c.setVisibility(0);
            return;
        L8:
            a.r3(this.a).c.setText((CharSequence) a.t3(this.a).get(a.s3(this.a)));
            a.v3(this.a);
            goto L9
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements Runnable {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.party3d.newloading.a$c$a, reason: collision with other inner class name */
        public static final class C1611a extends f {
            final /* synthetic */ a a;

            C1611a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator r3) {
                Intrinsics.checkNotNullParameter(r3, "animation");
                a r4 = this.a;
                a.u3(r4, a.s3(r4) + 1);
                if (a.s3(this.a) < a.t3(this.a).size()) goto L5;
                a.u3(this.a, 0);
            L5:
                a.r3(this.a).c.setText((CharSequence) a.t3(this.a).get(a.s3(this.a)));
            }
        }

        public static final class b extends f {
            final /* synthetic */ a a;
            final /* synthetic */ c b;

            b(a r1, c r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator r3) {
                Intrinsics.checkNotNullParameter(r3, "animation");
                if (this.a.isAttachToWindow() == true) goto L6;
                u.X(this.b, 4000);
                return;
            }
        }

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ObjectAnimator r0 = g.b(a.r3(this.a).c, "alpha", new float[]{1.0f, 0.0f});
            r0.setInterpolator(new AnticipateInterpolator());
            r0.setDuration(300);
            r0.addListener(new C1611a(this.a));
            ObjectAnimator r1 = g.b(a.r3(this.a).c, "alpha", new float[]{0.0f, 1.0f});
            r1.setInterpolator(new AnticipateInterpolator());
            r1.setDuration(300);
            AnimatorSet r2 = com.yy.base.ani.f.a();
            r2.play(r1).after(r0);
            r2.addListener(new b(this.a, this));
            r2.start();
        }
    }

    public static final class d implements Runnable {
        private long a;
        final /* synthetic */ a b;

        d(a r1) {
            this.b = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.isAttachToWindow() == true) goto L5;
            return;
        L5:
            long r0 = this.a + ((((long) l.l(new IntRange(0, 10), Random.Default)) * 100) + 1000);
            this.a = r0;
            int r1 = (int) ((Math.atan(r0 / 3000.0d) / 1.5707963267948966d) * ((double) 100));
            a.r3(this.b).d.setProgress(r1);
            YYTextView r2 = a.r3(this.b).f;
            StringBuilder r8 = new StringBuilder();
            r8.append(r1);
            r8.append('%');
            r2.setText(x0.l(R.string.downloading_progress, new Object[]{r8.toString()}));
            com.yy.base.thread.c.f(1, this, 1000);
        }
    }

    static {
        l = new b(null);
    }

    public a(@NotNull Context r5, @NotNull j r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "mChannel");
        super(r5);
        this.d = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        y r8 = y.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…dLoadingBinding::inflate)");
        this.f = r8;
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.g = r0;
        this.h = new ArrayList();
        this.j = new c(this);
        this.k = new d(this);
        GameInfo r2 = ((i) ServiceManagerProxy.getService(i.class)).get3DSceneGameInfoByGid(getGid());
        if (r2 == null) goto L10;
        String r3 = r2.getBgPicUrl();
    L12:
        if (TextUtils.isEmpty(r3) == false) goto L14;
        r8.g.setImageResource(R.drawable.bg_3d_party);
    L15:
        DyResLoader r9 = DyResLoader.a;
        YYSvgaImageView r10 = r8.i;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.channel.plugins.party3d.a.k;
        Intrinsics.checkNotNullExpressionValue(r4, "newloading_party_3d_download_loading");
        r9.k(r10, r4, new C1610a(this, r2));
        r0.d(((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).a());
        r0.d(this.d.M2().a());
        com.yy.base.event.fw.b.b(this);
        return;
    L14:
        com.yy.base.imageloader.g.s0(r8.g, r3).w(true).y(o.i(), o.h()).m();
        goto L15
    L10:
        r3 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = y.c(r11, this, true);
        goto L7
    }

    private final void B3() {
        com.yy.base.thread.c.g(1, this.k, null);
    }

    private final String getGid() {
        String r0 = this.d.R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r0, "mChannel.pluginService.curPluginData.pluginId");
        String r1 = r0.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (h.U(r1, "cafe", false, 2, null) == false) goto L7;
        return "cafe_unity_3d";
    L7:
        if (h.U(r1, "camp", false, 2, null) == false) goto L11;
        return "camp_unity_3d";
    L11:
        if (h.U(r1, "ktv", false, 2, null) == false) goto L15;
        return "ktv_unity_3d";
    L15:
        if (h.U(r1, "puasa", false, 2, null) == false) goto L18;
        return "puasa_unity_3d";
    L18:
        String r2 = this.d.R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r2, "mChannel.pluginService.curPluginData.pluginId");
        return r2;
    }

    public static final /* synthetic */ y r3(a r0) {
        return r0.f;
    }

    public static final /* synthetic */ int s3(a r0) {
        return r0.i;
    }

    public static final /* synthetic */ List t3(a r0) {
        return r0.h;
    }

    public static final /* synthetic */ void u3(a r0, int r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void v3(a r0) {
        r0.w3();
    }

    private final void w3() {
        z3();
        com.yy.base.thread.c.f(1, this.j, 4000);
    }

    private final void y3() {
        B3();
        com.yy.base.thread.c.e(1, this.k);
    }

    private final void z3() {
        com.yy.base.thread.c.g(1, this.j, null);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class, thread = 1)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.caseNewValue(false)");
        if (((Boolean) r3).booleanValue() == false) goto L8;
        setVisibility(8);
        if (getParent() == null) goto L9;
        ViewParent r4 = getParent();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r4).removeView(this);
        return;
    L9:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m.l("New3dLoadingView", "onDetachedFromWindow", new Object[0]);
        super.onDetachedFromWindow();
        B3();
        z3();
        this.f.i.J(true);
        this.g.a();
        com.yy.base.event.fw.b.c(this);
    }

    @KvoMethodAnnotation(name = "party3dLoadTips", sourceClass = VirtualSceneModuleData.class, thread = 1)
    public final void onLoadTips(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.f.j.setText((CharSequence) r3.n(""));
    }

    @FWEventAnnotation(name = FWEventActionKey.FWAction_On_New3DDownloadDialogOK, thread = 1)
    public final void onNew3DDialogOk(@NotNull com.yy.base.event.core.d r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        this.f.d.setVisibility(0);
        y3();
    }
}
