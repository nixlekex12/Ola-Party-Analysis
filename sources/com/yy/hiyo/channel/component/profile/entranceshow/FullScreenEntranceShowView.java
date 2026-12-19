package com.yy.hiyo.channel.component.profile.entranceshow;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.duowan.hiyo.soloshow.base.SoloSceneType;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.WebPImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import com.yy.hiyo.channel.component.profile.entranceshow.data.EntranceShowConfigBean;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.inshow.InShowResourceUrl;
import net.ihago.money.api.inshow.ResourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FullScreenEntranceShowView extends YYConstraintLayout {

    @Nullable
    private Function0<Unit> d;

    @Nullable
    private Function1<? super Boolean, Unit> f;

    @Nullable
    private WebPImageView g;

    @NotNull
    private final VideoFlashView h;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.video.base.player.g {
        final /* synthetic */ FullScreenEntranceShowView a;
        final /* synthetic */ com.yy.hiyo.channel.component.profile.entranceshow.data.a b;
        final /* synthetic */ EntranceShowConfigBean c;
        final /* synthetic */ Ref$BooleanRef d;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.profile.entranceshow.FullScreenEntranceShowView$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1331a implements Runnable {
            final /* synthetic */ a a;
            final /* synthetic */ com.yy.hiyo.video.base.player.b b;

            public RunnableC1331a(a r1, com.yy.hiyo.video.base.player.b r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.k(this.a, this.b);
            }
        }

        a(FullScreenEntranceShowView r1, com.yy.hiyo.channel.component.profile.entranceshow.data.a r2, EntranceShowConfigBean r3, Ref$BooleanRef r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static final /* synthetic */ void k(a r0, com.yy.hiyo.video.base.player.b r1) {
            r0.l(r1);
        }

        private final void l(com.yy.hiyo.video.base.player.b r3) {
            r3.destroy();
            FullScreenEntranceShowView r4 = this.a;
            if (r4.getParent() != null) goto L5;
        L13:
            ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).nB("entrance_show");
            Function0<Unit> r5 = this.a.getOnFinished();
            if (r5 == null) goto L19;
            r5.invoke();
            return;
        L19:
            return;
        L5:
            if ((r4.getParent() instanceof ViewGroup) == false) goto L13;
            ViewParent r0 = r4.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r4);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            com.yy.base.logger.m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L13;
            throw e;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void c(@NotNull com.yy.hiyo.video.base.player.b r4) {
            Intrinsics.checkNotNullParameter(r4, "player");
            super.c(r4);
            FullScreenEntranceShowView.r3(this.a).gc();
            com.yy.base.taskexecutor.u.X(new RunnableC1331a(this, r4), 500);
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void f(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            super.f(r2, r3, r4);
            FullScreenEntranceShowView.r3(this.a).gc();
            l(r2);
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void h(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "player");
            super.h(r2, r3, r4, r5);
            FullScreenEntranceShowView.r3(this.a).lc(this.b, this.c.a());
            FullScreenEntranceShowView.r3(this.a).startAnim();
            Function1<Boolean, Unit> r6 = this.a.getOnStart();
            if (r6 == null) goto L6;
            r6.invoke(Boolean.valueOf(!this.d.element));
            return;
        }
    }

    @SourceDebugExtension
    public static final class b extends androidx.vectordrawable.graphics.drawable.b {
        final /* synthetic */ FullScreenEntranceShowView a;
        final /* synthetic */ com.yy.hiyo.channel.component.profile.entranceshow.data.a b;
        final /* synthetic */ EntranceShowConfigBean c;

        b(FullScreenEntranceShowView r1, com.yy.hiyo.channel.component.profile.entranceshow.data.a r2, EntranceShowConfigBean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(FullScreenEntranceShowView r0) {
            b(r0);
        }

        private static final void b(FullScreenEntranceShowView r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r2.getParent() != null) goto L5;
        L13:
            Function0<Unit> r0 = r2.getOnFinished();
            if (r0 == null) goto L16;
            r0.invoke();
        L16:
            FullScreenEntranceShowView.s3(r2, null);
            return;
        L5:
            if ((r2.getParent() instanceof ViewGroup) == false) goto L13;
            ViewParent r1 = r2.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r1).removeView(r2);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            com.yy.base.logger.m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L13;
            throw e;
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void onAnimationEnd(@Nullable Drawable r2) {
            super.onAnimationEnd(r2);
            FullScreenEntranceShowView.r3(this.a).gc();
            final FullScreenEntranceShowView r3 = this.a;
            r3.post(new z(r3));
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void onAnimationStart(@Nullable Drawable r3) {
            super.onAnimationStart(r3);
            FullScreenEntranceShowView.r3(this.a).lc(this.b, this.c.a());
            FullScreenEntranceShowView.r3(this.a).startAnim();
            Function1<Boolean, Unit> r4 = this.a.getOnStart();
            if (r4 == null) goto L6;
            r4.invoke(Boolean.TRUE);
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public FullScreenEntranceShowView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public FullScreenEntranceShowView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        View.inflate(r4, R.layout.entrance_show_full_screen, this);
        View r6 = findViewById(R.id.userInfoView);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.userInfoView)");
        VideoFlashView r7 = (VideoFlashView) r6;
        this.h = r7;
        ViewGroup.LayoutParams r0 = r7.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        r1.topMargin = ((int) ((w0.i() * 828.0f) / 720)) + (StatusBarManager.INSTANCE.getStatusBarHeightWithDefault(r4) / 2);
        r7.setLayoutParams(r1);
    }

    public /* synthetic */ FullScreenEntranceShowView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ VideoFlashView r3(FullScreenEntranceShowView r0) {
        return r0.h;
    }

    public static final /* synthetic */ void s3(FullScreenEntranceShowView r0, WebPImageView r1) {
        r0.g = r1;
    }

    private final void u3(ViewGroup r11, com.yy.hiyo.channel.component.profile.entranceshow.data.a r12, EntranceShowConfigBean r13, String r14) {
        ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).d5("entrance_show");
        AlphaVideoPlayer r1 = new AlphaVideoPlayer(null, 1, null);
        r1.O(true);
        Ref$BooleanRef r2 = new Ref$BooleanRef();
        if (ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class) != null) goto L5;
    L7:
        boolean r0 = false;
    L8:
        r2.element = r0;
        if (r12.a != com.yy.appbase.account.b.n()) goto L11;
        r2.element = true;
    L11:
        r1.P(!r2.element);
        r1.G(r11, r14, false, new a(this, r12, r13, r2));
        return;
    L5:
        if (((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).QL(SoloSceneType.PARTY_2D_VOICE) == false) goto L7;
        r0 = true;
        goto L8
    }

    private final void v3(ViewGroup r6, com.yy.hiyo.channel.component.profile.entranceshow.data.a r7, EntranceShowConfigBean r8, String r9) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        WebPImageView r0 = new WebPImageView(r1, null, 2, null);
        this.g = r0;
        r0.setLoopCount(1);
        WebPImageView r2 = this.g;
        if (r2 == null) goto L5;
        r2.setRecycleWhenDetach(false);
    L5:
        WebPImageView r3 = this.g;
        if (r3 == null) goto L8;
        r3.setCanRecycleWhenWindowInvisible(false);
    L8:
        WebPImageView r4 = this.g;
        if (r4 == null) goto L12;
        r4.setAutoStart(true);
    L12:
        WebPImageView r5 = this.g;
        if (r5 == null) goto L16;
        r5.setAnimationCallback(new b(this, r7, r8));
    L16:
        r6.addView(this.g, -1, -1);
        WebPImageView r10 = this.g;
        if (r10 != null) goto L19;
        return;
    L19:
        if (kotlin.text.h.U(r9, "?", false, 2, null) == false) goto L21;
        StringBuilder r11 = new StringBuilder();
        r11.append(r9);
        String r12 = "&anim=1";
    L22:
        r11.append(r12);
        com.yy.weight.extensions.k.s(r10, r11.toString());
        return;
    L21:
        r11 = new StringBuilder();
        r11.append(r9);
        r12 = "?anim=1";
        goto L22
    }

    @Nullable
    public final Function0<Unit> getOnFinished() {
        return this.d;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnStart() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        WebPImageView r0 = this.g;
        if (r0 == null) goto L8;
        com.hiyo.hgimage.webpanim.webpanim.decoder.k r1 = r0.getWebpDrawable();
        if (r1 == null) goto L9;
        r1.setVisible(true, true);
        return;
    L9:
        return;
    }

    public final void setOnFinished(@Nullable Function0<Unit> r1) {
        this.d = r1;
    }

    public final void setOnStart(@Nullable Function1<? super Boolean, Unit> r1) {
        this.f = r1;
    }

    public final void t3(@NotNull com.yy.hiyo.channel.component.profile.entranceshow.data.a r7, @NotNull EntranceShowConfigBean r8) {
        Intrinsics.checkNotNullParameter(r7, "notify");
        Intrinsics.checkNotNullParameter(r8, "bean");
        String r3 = null;
        if (com.yy.base.g.a() == 3) goto L5;
    L13:
        SparseArray<InShowResourceUrl> r0 = r8.c();
        ResourceType r4 = ResourceType.ResourceTypeWebp;
        InShowResourceUrl r1 = r0.get(r4.getValue());
        if (r1 == null) goto L17;
        r3 = r1.url;
    L17:
        if (CommonExtensionsKt.k(r3) == false) goto L19;
        View r2 = findViewById(R.id.animateContainer);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.animateContainer)");
        InShowResourceUrl r5 = r8.c().get(r4.getValue());
        Intrinsics.e(r5);
        String r6 = r5.url;
        Intrinsics.checkNotNullExpressionValue(r6, "bean.resourceUrls[Resour…urceTypeWebp.value]!!.url");
        v3((ViewGroup) r2, r7, r8, r6);
        return;
    L19:
        com.yy.weight.extensions.k.w(this, new FullScreenEntranceShowView$setData$1(this));
        return;
    L5:
        if (AlphaVideoPlayer.i.a() == false) goto L13;
        SparseArray<InShowResourceUrl> r9 = r8.c();
        ResourceType r10 = ResourceType.ResourceTypeMP4;
        InShowResourceUrl r11 = r9.get(r10.getValue());
        if (r11 == null) goto L9;
        String r12 = r11.url;
    L11:
        if (CommonExtensionsKt.k(r12) == false) goto L13;
        View r13 = findViewById(R.id.animateContainer);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.animateContainer)");
        InShowResourceUrl r14 = r8.c().get(r10.getValue());
        Intrinsics.e(r14);
        String r15 = r14.url;
        Intrinsics.checkNotNullExpressionValue(r15, "bean.resourceUrls[Resour…ourceTypeMP4.value]!!.url");
        u3((ViewGroup) r13, r7, r8, r15);
        return;
    L9:
        r12 = null;
        goto L11
    }
}
