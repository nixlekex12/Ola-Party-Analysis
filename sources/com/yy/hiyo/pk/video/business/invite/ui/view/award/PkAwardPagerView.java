package com.yy.hiyo.pk.video.business.invite.ui.view.award;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.hiyo.channel.pk.e;
import com.yy.hiyo.pk.databinding.q;
import com.yy.hiyo.pk.video.data.entity.d;
import com.yy.hiyo.pk.video.data.entity.n;
import com.yy.weight.extensions.k;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.pksys.StageLv;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkAwardPagerView extends YYConstraintLayout {

    @NotNull
    private final String d;

    @NotNull
    private final q f;

    @Nullable
    private View.OnClickListener g;

    @Nullable
    private View.OnClickListener h;

    @NotNull
    private final c i;

    @NotNull
    private final b j;

    @NotNull
    private final com.yy.hiyo.pk.video.business.invite.ui.view.award.b k;

    @NotNull
    private final com.yy.hiyo.channel.pk.b l;

    @Nullable
    private d m;
    private boolean n;

    public static final class a implements e {
        final /* synthetic */ PkAwardPagerView a;

        a(PkAwardPagerView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.pk.e
        public void a(long r6) {
            if (r6 < 0) goto L6;
            PkAwardPagerView.r3(this.a).g.setText(x0.l(R.string.videopk_level_next_countdown_tips, new Object[]{com.yy.hiyo.pk.video.business.e.a.a(r6)}));
            return;
        }
    }

    public static final class b implements Function1<Integer, Unit> {
        final /* synthetic */ PkAwardPagerView a;

        b(PkAwardPagerView r1) {
            this.a = r1;
        }

        public void a(int r2) {
            PkAwardPagerView.u3(this.a).e(r2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1) {
            a(r1.intValue());
            return Unit.a;
        }
    }

    @JvmOverloads
    public PkAwardPagerView(@NotNull Context r18, @NotNull List<WeakReference<CommonEffectsPlayer>> r19, @Nullable AttributeSet r20) {
        Intrinsics.checkNotNullParameter(r18, "context");
        Intrinsics.checkNotNullParameter(r19, "cacheViews");
        super(r18, r20);
        this.d = "PkAwardPagerView";
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r0 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L5
        q r1 = q.b(r0, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r1, "bindingInflate(this, Lay…agerViewBinding::inflate)");
        this.f = r1;
        c r4 = new c(r18, r19);
        this.i = r4;
        b r2 = new b(this);
        this.j = r2;
        com.yy.hiyo.pk.video.business.invite.ui.view.award.b r3 = new com.yy.hiyo.pk.video.business.invite.ui.view.award.b(r2);
        this.k = r3;
        this.l = new com.yy.hiyo.channel.pk.b(new a(this));
        setBackgroundColor(x0.b(R.color.color_272735));
        k.k(r1.c, 0, new AnonymousClass1(this), 1, null);
        k.k(r1.d, 0, new AnonymousClass2(this), 1, null);
        r1.k.setAdapter(r4);
        AdaptiveSlidingTabLayout r6 = r1.h;
        YYViewPager r7 = r1.k;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.levelAwardVpList");
        r6.setupViewPager(r7);
        r1.h.setTabAdapter(r3);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r1 = q.b(r8, this);
        goto L7
    }

    public /* synthetic */ PkAwardPagerView(Context r1, List r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    private final int getMyStagePos() {
        Iterator<T> r0 = this.i.c().iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L22;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        r.v();
    L8:
        n r5 = (n) r3;
        d r6 = this.m;
        if (r6 == null) goto L18;
        StageLv r7 = r6.b();
        if (r7 == null) goto L18;
        long r8 = r5.b();
        Long r9 = r7.stage;
        if (r9 == null) goto L18;
        if (r8 != r9.longValue()) goto L18;
        boolean r10 = true;
    L19:
        if (r10 == true) goto L20;
        r2 = r4;
        goto L4
    L20:
        return r2;
    L18:
        r10 = false;
        goto L19
    L22:
        return -1;
    }

    public static final /* synthetic */ q r3(PkAwardPagerView r0) {
        return r0.f;
    }

    public static final /* synthetic */ View.OnClickListener s3(PkAwardPagerView r0) {
        return r0.g;
    }

    public static final /* synthetic */ View.OnClickListener t3(PkAwardPagerView r0) {
        return r0.h;
    }

    public static final /* synthetic */ c u3(PkAwardPagerView r0) {
        return r0.i;
    }

    private final void v3() {
        int r0 = getMyStagePos();
        if (r0 >= 0) goto L5;
        r0 = 0;
    L5:
        this.f.h.setCurrentTab(r0);
        m.l(this.d, "setCurrentStageTab: " + r0, new Object[0]);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.l.b() <= 0) goto L6;
        this.l.f();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.l.e();
    }

    public final void setNavBackVisible(boolean r2) {
        if (r2 == false) goto L5;
        YYImageView r3 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.levelAwardNavBackIv");
        k.Y(r3);
        return;
    L5:
        YYImageView r4 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.levelAwardNavBackIv");
        k.E(r4);
    }

    public final void setOnBackListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g = r2;
    }

    public final void setOnRuleClickListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.h = r2;
    }

    public final void setPkLevelInfo(@NotNull d r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        this.m = r6;
        this.f.j.r3(r6.a(), r6.b(), r6.e(), r6.k());
        if ((r6.g() - SystemClock.elapsedRealtime()) <= 1000) goto L5;
        this.l.h(r6.g());
    L6:
        this.i.g(r6);
        if (this.n == true) goto L18;
        List<n> r7 = this.i.c();
        if (r7 != null) goto L11;
    L14:
        boolean r8 = true;
    L15:
        if (r8 == true) goto L19;
        this.n = true;
        v3();
        return;
    L19:
        return;
    L11:
        if (r7.isEmpty() == true) goto L14;
        r8 = false;
        goto L15
    L18:
        return;
    L5:
        this.f.g.setText(x0.k(R.string.videopk_level_season_stop));
        goto L6
    }

    public final void setTabList(@NotNull List<n> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        this.k.d(r4);
        this.i.f(r4);
        AdaptiveSlidingTabLayout r5 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.levelAwardTab");
        AdaptiveSlidingTabLayout.g(r5, false, 1, null);
        if (this.m == null) goto L5;
        this.n = true;
        v3();
        return;
    L5:
        this.n = false;
    }
}
