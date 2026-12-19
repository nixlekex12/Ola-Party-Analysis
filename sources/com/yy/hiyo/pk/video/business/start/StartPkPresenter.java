package com.yy.hiyo.pk.video.business.start;

import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.callback.g;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.i;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.d;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.span.f;
import java.util.Arrays;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.k;
import net.ihago.show.api.pk.PkPhaseInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class StartPkPresenter extends PkBasePresenter {

    @NotNull
    public static final a Companion = null;
    private static final long ONE_SECOND_TIME = 990;

    @NotNull
    private static final String TAG = "FTPKStart";
    private boolean hadPreload;
    private int mCountDown;

    @Nullable
    private YYTextView mReadyTimerView;

    @NotNull
    private final j mTimeRunnable$delegate;

    @Nullable
    private SVGAImageView startSvgaView;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends g {
        final /* synthetic */ StartPkPresenter a;

        b(StartPkPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            m.l(StartPkPresenter.TAG, "play start svga finish", new Object[0]);
            StartPkPresenter.access$stopSvga(this.a);
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        c() {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r4) {
            m.c(StartPkPresenter.TAG, "startPk load svga fail", r4, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            m.l(StartPkPresenter.TAG, "startPk load svga finish", new Object[0]);
        }
    }

    static {
        Companion = new a(null);
    }

    public StartPkPresenter(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        preloadStartSvga();
        this.mTimeRunnable$delegate = k.b(new StartPkPresenter$mTimeRunnable$2(this));
    }

    public static final /* synthetic */ int access$getMCountDown$p(StartPkPresenter r0) {
        return r0.mCountDown;
    }

    public static final /* synthetic */ YYTextView access$getMReadyTimerView$p(StartPkPresenter r0) {
        return r0.mReadyTimerView;
    }

    public static final /* synthetic */ void access$setMCountDown$p(StartPkPresenter r0, int r1) {
        r0.mCountDown = r1;
    }

    public static final /* synthetic */ void access$stopSvga(StartPkPresenter r0) {
        r0.stopSvga();
    }

    public static final /* synthetic */ void access$updateTimeText(StartPkPresenter r0, int r1) {
        r0.updateTimeText(r1);
    }

    private final StartPkPresenter$mTimeRunnable$2.a getMTimeRunnable() {
        return (StartPkPresenter$mTimeRunnable$2.a) this.mTimeRunnable$delegate.getValue();
    }

    private final void showTimer(String r5, ViewGroup r6) {
        if (this.mReadyTimerView != null) goto L5;
        this.mReadyTimerView = new YYTextView(r6.getContext());
        ConstraintLayout.LayoutParams r0 = new ConstraintLayout.LayoutParams(-1, w0.d(40.0f));
        r0.k = 0;
        r0.q = 0;
        r0.s = 0;
        ((ViewGroup.MarginLayoutParams) r0).bottomMargin = CommonExtensionsKt.d(14).intValue();
        YYTextView r2 = this.mReadyTimerView;
        Intrinsics.e(r2);
        r2.setLayoutParams(r0);
        YYTextView r1 = this.mReadyTimerView;
        Intrinsics.e(r1);
        r1.setBackgroundColor(x0.b(R.color.color_4d000000));
        YYTextView r3 = this.mReadyTimerView;
        Intrinsics.e(r3);
        r3.setTextSize(12.0f);
        YYTextView r4 = this.mReadyTimerView;
        Intrinsics.e(r4);
        r4.setTextColor(x0.b(R.color.white));
        YYTextView r7 = this.mReadyTimerView;
        Intrinsics.e(r7);
        r7.setGravity(17);
        YYTextView r8 = this.mReadyTimerView;
        Intrinsics.e(r8);
        r6.addView(r8);
    L5:
        this.mCountDown = 0;
        PkPhaseInfo r9 = getDataManager().p(r5).b().r().f();
        if (r9 == null) goto L13;
        YYTextView r10 = this.mReadyTimerView;
        if (r10 == null) goto L11;
        r10.setVisibility(0);
    L11:
        this.mCountDown = (int) r9.count_down.longValue();
    L13:
        if (this.mCountDown <= 0) goto L16;
        u.Z(getMTimeRunnable());
        updateTimeText(this.mCountDown);
        u.X(getMTimeRunnable(), 990);
        return;
    }

    private final void startPk(String r7) {
        d r0 = getCallback().getPage();
        Intrinsics.e(r0);
        if (this.startSvgaView != null) goto L9;
        YYSvgaImageView r1 = new YYSvgaImageView(r0.getContext());
        this.startSvgaView = r1;
        Intrinsics.e(r1);
        r1.setLoops(1);
        YYPlaceHolderView r2 = com.yy.weight.extensions.k.m(r0, R.id.startSvgaContainer);
        if (r2 == null) goto L9;
        if (r2.f() == true) goto L9;
        SVGAImageView r3 = this.startSvgaView;
        Intrinsics.e(r3);
        r3.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        SVGAImageView r4 = this.startSvgaView;
        Intrinsics.e(r4);
        r2.c(r4);
    L9:
        SVGAImageView r5 = this.startSvgaView;
        Intrinsics.e(r5);
        r5.setVisibility(0);
        SVGAImageView r6 = this.startSvgaView;
        Intrinsics.e(r6);
        r6.setCallback(new b(this));
        DyResLoader r8 = DyResLoader.a;
        SVGAImageView r9 = this.startSvgaView;
        Intrinsics.e(r9);
        com.yy.hiyo.dyres.inner.d r10 = com.yy.hiyo.pk.a.n;
        Intrinsics.checkNotNullExpressionValue(r10, "start_2s_v2");
        r8.l(r9, r10, new c(), true);
        showTimer(r7, r0);
    }

    private final void stopSvga() {
        SVGAImageView r0 = this.startSvgaView;
        if (r0 == null) goto L6;
        r0.I();
        r0.setVisibility(8);
        r0.setCallback(null);
        return;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void updateTimeText(int r6) {
        SpannableStringBuilder r0 = new SpannableStringBuilder(x0.k(R.string.tips_pk_ready_count_down));
        d0 r2 = d0.a;
        String r7 = String.format("  %1ss", Arrays.copyOf(new Object[]{Integer.valueOf(r6)}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        SpannableStringBuilder r1 = new SpannableStringBuilder(r7);
        r1.setSpan(f.d().e(12).c(x0.b(R.color.color_ffb717)).b(), 0, r1.length(), 17);
        r0.append(r1);
        YYTextView r8 = this.mReadyTimerView;
        if (r8 == null) goto L7;
        r8.setText(r0);
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    /* JADX INFO: renamed from: getLifeCycleOwner */
    public /* bridge */ /* synthetic */ i mo770getLifeCycleOwner() {
        return com.yy.hiyo.mvp.base.d.a(this);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getPresenter(Class r1) {
        return com.yy.hiyo.mvp.base.d.b(this, r1);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e
    public /* bridge */ /* synthetic */ h getPresenterContext() {
        return com.yy.hiyo.mvp.base.d.c(this);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return com.yy.hiyo.mvp.base.d.d(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        stopSvga();
        u.Z(getMTimeRunnable());
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkStart(r2);
        startPk(r2);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPking(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPking(r2);
        YYTextView r3 = this.mReadyTimerView;
        if (r3 == null) goto L7;
        r3.setVisibility(8);
        return;
    }

    public final void preloadStartSvga() {
        if (this.hadPreload == false) goto L5;
        return;
    L5:
        this.hadPreload = true;
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.pk.a.n;
        Intrinsics.checkNotNullExpressionValue(r1, "start_2s_v2");
        r0.c(r1, null);
    }
}
