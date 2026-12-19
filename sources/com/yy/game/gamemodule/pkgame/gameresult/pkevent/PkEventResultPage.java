package com.yy.game.gamemodule.pkgame.gameresult.pkevent;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.game.framework.bean.GameCooperationRank;
import com.yy.hiyo.game.framework.bean.GameResultMsgBean;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.api.pkgameactivity.CardInfo;
import net.ihago.ymicro.api.pkgameactivity.DanInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkEventResultPage extends FrameLayout implements com.yy.game.gamemodule.pkgame.gameresult.n {

    @NotNull
    private final PkEventResultService a;
    private final /* synthetic */ com.yy.game.gamemodule.pkgame.gameresult.pkevent.a b;

    @NotNull
    private final com.yy.game.databinding.g c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ PkEventResultPage a;

        public a(PkEventResultPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MediaPlayer r0 = MediaPlayer.create(this.a.getContext(), Uri.parse(com.yy.game.a.W.f()));
            r0.start();
            r0.setOnCompletionListener(new b(r0));
        }
    }

    static final class b implements MediaPlayer.OnCompletionListener {
        final /* synthetic */ MediaPlayer a;

        b(MediaPlayer r1) {
            this.a = r1;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public final void onCompletion(MediaPlayer r1) {
            this.a.release();
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ PkEventResultPage a;

        public c(PkEventResultPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MediaPlayer r0 = MediaPlayer.create(this.a.getContext(), Uri.parse(com.yy.game.a.Y.f()));
            r0.start();
            r0.setOnCompletionListener(new d(r0));
        }
    }

    static final class d implements MediaPlayer.OnCompletionListener {
        final /* synthetic */ MediaPlayer a;

        d(MediaPlayer r1) {
            this.a = r1;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public final void onCompletion(MediaPlayer r1) {
            this.a.release();
        }
    }

    @JvmOverloads
    public PkEventResultPage(@NotNull Context r8, @NotNull PkEventResultService r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "service");
        this(r8, r9, null, 4, null);
    }

    @JvmOverloads
    public PkEventResultPage(@NotNull Context r4, @NotNull PkEventResultService r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "service");
        super(r4, r6);
        this.a = r5;
        this.b = new com.yy.game.gamemodule.pkgame.gameresult.pkevent.a();
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.game.databinding.g r9 = com.yy.game.databinding.g.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, tru…tPkEventBinding::inflate)");
        this.c = r9;
        TextView r10 = r9.o;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.progressText");
        com.yy.weight.extensions.k.H(r10);
        YYTextView r11 = r9.b;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.addPointsText");
        com.yy.weight.extensions.k.H(r11);
        AppCompatTextView r12 = r9.i;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.levelName");
        com.yy.weight.extensions.k.I(r12);
        r9.c.setOnClickListener(new h());
        AppCompatTextView r13 = r9.d;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.changeGameBtn");
        com.yy.weight.extensions.k.O(r13, 0.0f, 1, null);
        AppCompatTextView r14 = r9.n;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.playAgainBtn");
        com.yy.weight.extensions.k.O(r14, 0.0f, 1, null);
        r9.l.setAlpha(0.0f);
        r9.o.setAlpha(0.0f);
        r9.k.setAlpha(0.0f);
        r9.d.setAlpha(0.0f);
        r9.n.setAlpha(0.0f);
        r9.b.setAlpha(0.0f);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r15 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r9 = com.yy.game.databinding.g.c(r15, this, true);
        goto L7
    }

    public /* synthetic */ PkEventResultPage(Context r1, PkEventResultService r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    private final void A(Function0<Unit> r5) {
        this.c.g.setAlpha(0.0f);
        ValueAnimator r1 = ValueAnimator.ofFloat(new float[]{0.5f, 1.0f});
        r1.setDuration(800);
        r1.setInterpolator(new BounceInterpolator());
        r1.addUpdateListener(new p(this));
        r1.start();
        ValueAnimator r0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r0.setDuration(500);
        r0.addUpdateListener(new q(this));
        Intrinsics.checkNotNullExpressionValue(r0, "startCommonAnim$lambda$11");
        r.a(r0, r5);
        r0.start();
    }

    private static final void B(PkEventResultPage r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        float r4 = ((Float) r3).floatValue();
        r1.c.l.setAlpha(r4);
        r1.c.o.setAlpha(r4);
        r1.c.k.setAlpha(r4);
        r1.c.d.setAlpha(r4);
        r1.c.n.setAlpha(r4);
        r1.c.b.setAlpha(r4);
    }

    private static final void C(PkEventResultPage r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        float r4 = ((Float) r3).floatValue();
        r1.c.g.setScaleX(r4);
        r1.c.g.setScaleY(r4);
        r1.c.g.setAlpha((r4 - 0.5f) / 0.5f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void D(boolean r5, DanInfo r6) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        PkEventLevelChangedPage r0 = new PkEventLevelChangedPage(r1, null, 2, 0 == true ? 1 : 0);
        this.c.b().addView(r0, -1, -1);
        r0.j(r5, r6);
    }

    private final void E(final Function0<Unit> r2) {
        A(new PkEventResultPage$startLoseAnim$1(r2));
        v();
    }

    private final void F(int r3, int r4, int r5, Function0<Unit> r6) {
        float r7 = r5;
        ValueAnimator r8 = ValueAnimator.ofFloat(new float[]{r3 / r7, r4 / r7});
        r8.setDuration(1000);
        r8.setInterpolator(new AccelerateDecelerateInterpolator());
        r8.addUpdateListener(new l(this));
        Intrinsics.checkNotNullExpressionValue(r8, "startProgressAnim$lambda$19");
        r.a(r8, r6);
        r8.setStartDelay(100);
        r8.start();
    }

    private static final void G(PkEventResultPage r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        PkEventResultProgressBar r3 = r1.c.k;
        Object r4 = r2.getAnimatedValue();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Float");
        r3.setProgress(((Float) r4).floatValue());
    }

    private final void H(boolean r3, final Function0<Unit> r4) {
        A(new PkEventResultPage$startWinAnim$1(this, r4));
        SVGAImageView r5 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.levelSvga");
        com.yy.hiyo.dyres.inner.d r0 = com.yy.game.a.X;
        Intrinsics.checkNotNullExpressionValue(r0, "pk_event_result_win");
        ViewExtensionsKt.k(r5, r0);
        if (r3 == false) goto L5;
        TextView r6 = this.c.r;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.winStreakText");
        com.yy.weight.extensions.k.Y(r6);
        ValueAnimator r7 = ValueAnimator.ofFloat(new float[]{0.5f, 1.0f});
        r7.setInterpolator(new BounceInterpolator());
        r7.addUpdateListener(new m(this));
        r7.start();
    L5:
        w();
    }

    private static final void I(PkEventResultPage r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        float r4 = ((Float) r3).floatValue();
        r1.c.r.setScaleX(r4);
        r1.c.r.setScaleY(r4);
        r1.c.r.setAlpha((r4 - 0.5f) / 0.5f);
    }

    private final void J(int r6) {
        YYTextView r0 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.addPointsText");
        com.yy.weight.extensions.k.Y(r0);
        YYTextView r1 = this.c.b;
        float r2 = 15;
        IChainSpan r3 = ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.pk_event_progress_icon, com.yy.weight.span.d.a((int) (w0.d(r2) * 1.0f), (int) (w0.d(r2) * 1.0f)), com.yy.weight.span.c.f()).d();
        if (r6 < 0) goto L5;
        StringBuilder r4 = new StringBuilder();
        r4.append('+');
        r4.append(r6);
        String r7 = r4.toString();
    L6:
        r1.setText(r3.append(r7).l());
        return;
    L5:
        r7 = String.valueOf(r6);
        goto L6
    }

    private final void K(CardInfo r5) {
        boolean r1 = false;
        com.yy.base.logger.m.l("PkEventResultPage", "updateCardInfo: " + r5.icon + ", " + r5.content, new Object[0]);
        String r0 = r5.icon;
        Intrinsics.checkNotNullExpressionValue(r0, "card.icon");
        if (r0.length() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L14;
        String r3 = r5.content;
        Intrinsics.checkNotNullExpressionValue(r3, "card.content");
        if (r3.length() != 0) goto L10;
        r1 = true;
    L10:
        if (r1 == true) goto L15;
        float r4 = 24;
        ChainSpan.b.c(ChainSpan.h, null, 1, null).r(r5.icon, w0.d(r4), w0.d(r4)).append(r5.content).h(new PkEventResultPage$updateCardInfo$1(this));
        return;
    L15:
        return;
    L14:
        return;
    L5:
        r2 = false;
        goto L6
    }

    private final void L(final f r12) {
        final boolean r0 = Intrinsics.c(r12.b(), com.yy.game.gamemodule.pkgame.gameresult.pkevent.b.c.a);
        final boolean r1 = r12.i();
        final int r8 = r12.f();
        BubbleTextView r2 = this.c.q;
        if (r0 == true) goto L7;
        if (r1 == true) goto L7;
        int r3 = 8;
    L8:
        r2.setVisibility(r3);
        this.c.p.setOnClickListener(new n(this, r12, r1, r0, r8));
        this.c.q.setOnClickListener(new o(this, r12, r1, r0, r8));
        return;
    L7:
        r3 = 0;
        goto L8
    }

    private static final void M(PkEventResultPage r7, f r8, boolean r9, boolean r10, int r11) {
        PkEventResultService r0 = r7.a;
        String r5 = r8.c().name;
        Intrinsics.checkNotNullExpressionValue(r5, "result.levelInfo.name");
        r0.j(r8, r9, r10, r11, r5, r8.e());
        com.yy.game.module.matchgame.service.a r12 = com.yy.game.module.matchgame.service.a.a;
        BubbleTextView r13 = r7.c.q;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.shareBubble");
        if (r13.getVisibility() != 0) goto L5;
        boolean r14 = true;
    L6:
        if (r14 == false) goto L8;
        String r15 = "1";
    L9:
        r12.b("pk_share_click", j0.e(kotlin.o.a("is_share_bubble", r15)));
        BubbleTextView r16 = r7.c.q;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.shareBubble");
        com.yy.weight.extensions.k.E(r16);
        return;
    L8:
        r15 = "0";
        goto L9
    L5:
        r14 = false;
        goto L6
    }

    private static final void N(PkEventResultPage r0, f r1, boolean r2, boolean r3, int r4, View r5) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$result");
        M(r0, r1, r2, r3, r4);
    }

    private static final void O(PkEventResultPage r0, f r1, boolean r2, boolean r3, int r4, View r5) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$result");
        M(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void a(PkEventResultPage r0) {
        setData$lambda$3(r0);
    }

    public static /* synthetic */ void b(PkEventResultPage r0, ValueAnimator r1) {
        G(r0, r1);
    }

    public static /* synthetic */ void c(ImageView r0, float r1, int r2, float r3, float r4, PkEventResultPage r5, ValueAnimator r6) {
        t(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void d(PkEventResultPage r0, ValueAnimator r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void e(View r0) {
        l(r0);
    }

    public static /* synthetic */ void f(PkEventResultPage r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void g(PkEventResultPage r0, f r1, boolean r2, boolean r3, int r4, View r5) {
        N(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void h(PkEventResultPage r0, ValueAnimator r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void i(PkEventResultPage r0, ValueAnimator r1) {
        I(r0, r1);
    }

    public static /* synthetic */ void j(PkEventResultPage r0, f r1, boolean r2, boolean r3, int r4, View r5) {
        O(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void k(PkEventResultPage r0, View r1) {
        x(r0, r1);
    }

    private static final void l(View r1) {
        ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().o(true);
    }

    public static final /* synthetic */ void m(PkEventResultPage r0, Function0 r1) {
        r0.r(r1);
    }

    public static final /* synthetic */ com.yy.game.databinding.g n(PkEventResultPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ void o(PkEventResultPage r0, f r1) {
        r0.setData(r1);
    }

    public static final /* synthetic */ void p(PkEventResultPage r0, boolean r1, DanInfo r2) {
        r0.D(r1, r2);
    }

    public static final /* synthetic */ void q(PkEventResultPage r0, int r1, int r2, int r3, Function0 r4) {
        r0.F(r1, r2, r3, r4);
    }

    private final void r(Function0<Unit> r10) {
        int r0 = 0;
    L4:
        if (r0 >= 4) goto L6;
        int r6 = r0;
        s(this, 500, 4, r10, r6, ((long) r0) * 100);
        r0 = r0 + 1;
        goto L4
    }

    private static final void s(final PkEventResultPage r12, long r13, final int r15, final Function0<Unit> r16, final int r17, long r18) {
        final ImageView r1 = new ImageView(r12.getContext());
        r1.setImageResource(R.drawable.pk_event_progress_icon);
        float r2 = 15;
        r12.c.b().addView(r1, w0.d(r2), w0.d(r2));
        final float r3 = r12.c.b.getPaddingStart() + r12.c.b.getX();
        final float r4 = (r12.c.b.getY() + (r12.c.b.getHeight() / 2)) - (w0.d(r2) / 2);
        final int r7 = r12.c.o.getRight() - w0.d(r2);
        final float r8 = (r12.c.o.getY() + (r12.c.o.getHeight() / 2)) - (w0.d(r2) / 2);
        ValueAnimator r9 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r9.setDuration(r13);
        r9.setStartDelay(r18);
        r9.setInterpolator(new AccelerateDecelerateInterpolator());
        r9.addUpdateListener(new g(r1, r3, r7, r4, r8, r12));
        Intrinsics.checkNotNullExpressionValue(r9, "flyPointsAnim$fly$lambda$13");
        r.a(r9, new PkEventResultPage$flyPointsAnim$fly$1$2(r17, r15, r16));
        r9.start();
    }

    private final void setData(final f r7) {
        if (r7.j() == false) goto L5;
        RecycleImageView r0 = this.c.l;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.pkResultIcon");
        com.yy.weight.extensions.k.r(r0, R.drawable.pk_event_victory);
        H(r7.i(), new AnonymousClass1(this, r7));
    L6:
        this.c.k.setProgress((r7.a() * 1.0f) / r7.d());
        TextView r1 = this.c.o;
        ChainSpan r2 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        StringBuilder r3 = new StringBuilder();
        r3.append(r7.g());
        r3.append('/');
        r3.append(r7.d());
        float r4 = 15;
        r1.setText(r2.append(r3.toString()).d().q(R.drawable.pk_event_progress_icon, com.yy.weight.span.d.a((int) (w0.d(r4) * 1.0f), (int) (w0.d(r4) * 1.0f)), com.yy.weight.span.c.f()).l());
        K(r7.h());
        L(r7);
        setMyLevel(r7.c());
        J(r7.g() - r7.a());
        this.c.d.setOnClickListener(new i(this));
        this.c.n.setOnClickListener(new j(this));
        postDelayed(new k(this), 1000);
        return;
    L5:
        RecycleImageView r5 = this.c.l;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.pkResultIcon");
        com.yy.weight.extensions.k.r(r5, R.drawable.pk_event_defeat);
        E(new AnonymousClass2(this, r7));
        goto L6
    }

    private static final void setData$lambda$3(PkEventResultPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.u();
    }

    private final void setMyLevel(DanInfo r10) {
        RecycleImageView r0 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.levelIcon");
        com.yy.weight.extensions.k.q(r0, r10.icon, CommonExtensionsKt.q(Integer.valueOf((int) ((w0.i() * 153) / 360.0f))).intValue(), CommonExtensionsKt.q(Integer.valueOf((int) ((w0.i() * 153) / 360.0f))).intValue());
        AppCompatTextView r1 = this.c.i;
        r1.setText(r10.name);
        r1.getPaint().setShader(new LinearGradient(0.0f, 0.0f, r1.getPaint().measureText(r1.getText().toString()), r1.getMeasuredHeight(), -410092, -1, Shader.TileMode.CLAMP));
        RecycleImageView r11 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.levelIconBg");
        float r3 = 360;
        com.yy.weight.extensions.k.q(r11, com.yy.game.a.S.f(), CommonExtensionsKt.q(Float.valueOf((w0.i() * 232.0f) / r3)).intValue(), CommonExtensionsKt.q(Float.valueOf((w0.i() * 232.0f) / r3)).intValue());
    }

    private static final void t(ImageView r1, float r2, int r3, float r4, float r5, PkEventResultPage r6, ValueAnimator r7) {
        Intrinsics.checkNotNullParameter(r1, "$iconView");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "it");
        Object r8 = r7.getAnimatedValue();
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.Float");
        float r9 = ((Float) r8).floatValue();
        r1.setX(r2 + ((r3 - r2) * r9));
        r1.setY(r4 + ((r5 - r4) * r9));
        if (r9 < 1.0f) goto L6;
        com.yy.weight.extensions.k.J(r1);
        r6.removeView(r1);
        return;
    }

    private final void u() {
        final View r0 = findViewById(R.id.pk_tools_holder);
        if ((r0 instanceof YYPlaceHolderView) == true) goto L6;
        com.yy.base.logger.m.d("GameResultPagerNew", "initPkToolsBar not support", new Object[0]);
        z();
        return;
    L6:
        ((com.yy.game.gamemodule.pkgame.tools.b) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.b.class)).AH((YYPlaceHolderView) r0, new PkEventResultPage$initPkToolsBar$1(r0, this));
    }

    private final void v() {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(this), 0, r0.a());
    }

    private final void w() {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new c(this), 0, r0.a());
    }

    private static final void x(PkEventResultPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.e();
        BubbleTextView r2 = r0.c.q;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.shareBubble");
        com.yy.weight.extensions.k.E(r2);
    }

    private static final void y(PkEventResultPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l("PkEventResultPage", "playAgainBtn click", new Object[0]);
        r2.a.g();
        BubbleTextView r4 = r2.c.q;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.shareBubble");
        com.yy.weight.extensions.k.E(r4);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void B1(String r2) {
        this.b.B1(r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ boolean C2() {
        return com.yy.game.gamemodule.pkgame.gameresult.m.d(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void D1(int r2) {
        this.b.D1(r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void E1() {
        this.b.E1();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void F1(UserInfoKS r2, UserInfoKS r3, UserInfoKS r4, UserInfoKS r5) {
        this.b.F1(r2, r3, r4, r5);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void G1(boolean r2) {
        this.b.G1(r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void J1(boolean r2) {
        this.b.J1(r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void K1() {
        this.b.K1();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void L1(String r2, com.yy.hiyo.game.coins.a r3) {
        this.b.L1(r2, r3);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void M1() {
        com.yy.game.gamemodule.pkgame.gameresult.m.a(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void M2(EmojiBean r2, int r3) {
        this.b.M2(r2, r3);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void R0(int r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.l(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void R1() {
        this.b.R1();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void R2(long r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.g(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void S0() {
        this.b.S0();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void U2() {
        this.b.U2();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void W0() {
        this.b.W0();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void X0(GameInfo r1, List r2) {
        com.yy.game.gamemodule.pkgame.gameresult.m.o(this, r1, r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void Y0(UserInfoKS r2, UserInfoKS r3) {
        this.b.Y0(r2, r3);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void Z0() {
        this.b.Z0();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void a3(UserInfoKS r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.m(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void c1(@NotNull ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "parentView");
        r2.addView(this, -1, -1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void c3(int r2) {
        this.b.c3(r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void d1() {
        this.b.d1();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void e1(int r2, int r3) {
        this.b.e1(r2, r3);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ boolean h2(String r1) {
        return com.yy.game.gamemodule.pkgame.gameresult.m.e(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void k1(boolean r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.i(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void l1(int r2) {
        this.b.l1(r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void m2(GameDef.PKGameInviteStatus r2) {
        this.b.m2(r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void n3(boolean r1, String r2, List r3) {
        com.yy.game.gamemodule.pkgame.gameresult.m.n(this, r1, r2, r3);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void o1() {
        com.yy.game.gamemodule.pkgame.gameresult.m.f(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void onHidden() {
        this.b.onHidden();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void onShow() {
        this.b.onShow();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void p1(LinkedList<GameResultMsgBean> r2) {
        this.b.p1(r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void r1(boolean r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.k(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public CharSequence s1(GameDef.PKGameInviteStatus r2, String r3) {
        return this.b.s1(r2, r3);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* bridge */ /* synthetic */ void setPlayAgainEnable(boolean r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.h(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void u2(int r1, int r2, int r3) {
        com.yy.game.gamemodule.pkgame.gameresult.m.b(this, r1, r2, r3);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void v1(BarrageInfo r2) {
        this.b.v1(r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void v2(GameCooperationRank r2) {
        this.b.v2(r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void w1(int r2) {
        this.b.w1(r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void x1(@NotNull GameDef.GameResult r1, boolean r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "result");
        this.a.h(r1, new PkEventResultPage$updateResultBG$1(this));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void y0(int r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.j(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ boolean y1() {
        return com.yy.game.gamemodule.pkgame.gameresult.m.c(this);
    }

    protected void z() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void z2(LinkedList<GameResultMsgBean> r2) {
        this.b.z2(r2);
    }
}
