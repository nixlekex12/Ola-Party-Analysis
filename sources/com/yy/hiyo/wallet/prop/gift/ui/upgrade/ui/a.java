package com.yy.hiyo.wallet.prop.gift.ui.upgrade.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import com.yy.hiyo.video.base.player.g;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.databinding.t0;
import com.yy.weight.utils.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a extends YYConstraintLayout {

    @NotNull
    public static final C2537a k = null;

    @NotNull
    private final com.yy.hiyo.wallet.prop.gift.ui.upgrade.a d;

    @NotNull
    private final t0 f;

    @NotNull
    private final List<UpgradeSvgaView> g;

    @Nullable
    private AlphaVideoPlayer h;
    private int i;
    private int j;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.upgrade.ui.a$a, reason: collision with other inner class name */
    public static final class C2537a {
        private C2537a() {
        }

        public /* synthetic */ C2537a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends g {
        final /* synthetic */ a a;
        final /* synthetic */ String b;

        b(a r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void k(a r0, String r1) {
            l(r0, r1);
        }

        private static final void l(a r1, String r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$url");
            a.t3(r1, a.s3(r1) - 1);
            if (a.s3(r1) <= 0) goto L5;
            a.u3(r1, r2);
            return;
        L5:
            r1.y3();
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void a(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, long r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            super.a(r2, r3, r4);
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void b(@NotNull com.yy.hiyo.video.base.player.b r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "player");
            super.b(r2, r3);
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void c(@NotNull com.yy.hiyo.video.base.player.b r5) {
            Intrinsics.checkNotNullParameter(r5, "player");
            m.l("UpgradeGiftContainer", "onPlayComplete " + com.yy.base.g.a(), new Object[0]);
            int r6 = com.yy.base.g.a();
            if (r6 != 2) goto L5;
            long r0 = 100;
        L9:
            final a r7 = this.a;
            final String r2 = this.b;
            u.X(new com.yy.hiyo.wallet.prop.gift.ui.upgrade.ui.b(r7, r2), r0);
            return;
        L5:
            if (r6 == 3) goto L7;
            r0 = 150;
            goto L9
        L7:
            r0 = 10;
            goto L9
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void f(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            m.l("UpgradeGiftContainer", "onPlayerError what: %d, extra: %d", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4)});
            this.a.y3();
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void h(@NotNull com.yy.hiyo.video.base.player.b r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "player");
            m.l("UpgradeGiftContainer", "onPlayFirstFrameShow ", new Object[0]);
            a.r3(this.a).d.setVisibility(0);
            a.r3(this.a).c.setVisibility(8);
        }
    }

    static {
        k = new C2537a(null);
    }

    public a(@NotNull Context r4, @NotNull com.yy.hiyo.wallet.prop.gift.ui.upgrade.a r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        t0 r7 = t0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ontainerBinding::inflate)");
        this.f = r7;
        this.g = new ArrayList();
        this.j = -1;
        r7.c.setVisibility(8);
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = t0.c(r8, this, true);
        goto L7
    }

    private final void C3(String r5) {
        m.l("UpgradeGiftContainer", "showVideo videoLoop " + this.i + " visibility " + this.f.d.getVisibility(), new Object[0]);
        if (this.h == null) goto L7;
        m.l("UpgradeGiftContainer", "showVideo last play is not finish?", new Object[0]);
        AlphaVideoPlayer r0 = this.h;
        if (r0 == null) goto L7;
        r0.destroy();
    L7:
        this.f.d.removeAllViews();
        AlphaVideoPlayer r1 = new AlphaVideoPlayer(null, 1, null);
        this.h = r1;
        r1.O(true);
        this.f.d.setVisibility(0);
        this.f.c.setVisibility(8);
        AlphaVideoPlayer r2 = this.h;
        if (r2 == null) goto L11;
        YYFrameLayout r3 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.videoView");
        r2.G(r3, r5, false, new b(this, r5));
        return;
    }

    public static final /* synthetic */ t0 r3(a r0) {
        return r0.f;
    }

    public static final /* synthetic */ int s3(a r0) {
        return r0.i;
    }

    public static final /* synthetic */ void t3(a r0, int r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void u3(a r0, String r1) {
        r0.C3(r1);
    }

    private final UpgradeSvgaView w3(String r4) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        UpgradeSvgaView r0 = new UpgradeSvgaView(r1, r4, this.d);
        this.g.add(r0);
        return r0;
    }

    private final UpgradeSvgaView z3(String r4) {
        Iterator<T> r0 = this.g.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(r4, ((UpgradeSvgaView) r1).getSvgaUrl()) == false) goto L4;
    L9:
        UpgradeSvgaView r2 = (UpgradeSvgaView) r1;
        if (r2 == null) goto L12;
        return r2;
    L12:
        return w3(r4);
    L8:
        r1 = null;
        goto L9
    }

    public final void B3(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "svgaUrl");
        UpgradeSvgaView r4 = z3(r3);
        if (r4.getParent() == null) goto L14;
        if ((r4.getParent() instanceof ViewGroup) == false) goto L14;
        ViewParent r0 = r4.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r4);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L14;
        throw e;
    L14:
        if (this.f.b.getChildCount() > 0) goto L19;
        y3();
        return;
    }

    public final void D3(@NotNull com.yy.hiyo.wallet.prop.gift.ui.upgrade.b r18, int r19) {
        Intrinsics.checkNotNullParameter(r18, "info");
        GiftItemInfo r1 = r18.a().p();
        if (r1 == null) goto L7;
        com.yy.hiyo.wallet.base.revenue.gift.bean.b r2 = r1.getAmbienceInfo();
        if (r2 == null) goto L7;
        long r5 = r2.a();
    L8:
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r3 = r18.a().e();
        if (r3 == null) goto L11;
        int r4 = r3.Q;
    L13:
        if (r5 > 0) goto L15;
        return;
    L15:
        int r8 = this.j;
        if (r8 < 0) goto L18;
        if (r8 > r4) goto L18;
    L19:
        long r9 = r4;
        int r11 = (int) ((r9 / r5) - (((long) this.j) / r5));
        if (CommonExtensionsKt.k(r18.e()) == false) goto L26;
        if (r4 <= 0) goto L26;
        if (r11 <= 0) goto L26;
        this.i += r11;
        if (this.h != null) goto L26;
        C3(r18.e());
    L26:
        this.j = r4;
        long r6 = r5 - (r9 % r5);
        if (r6 <= 0) goto L32;
        SpannableStringBuilder r7 = new SpannableStringBuilder(x0.l(R.string.gift_upgrade_count, new Object[]{"{[num]}"}));
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        Resources r12 = this.f.c.getResources();
        Intrinsics.checkNotNullExpressionValue(r12, "binding.progressTv.resources");
        f.s(new f(r10, r12), "{[num]}", String.valueOf(r6), r7, null, 30, 0, 40, null);
        this.f.c.setText(r7);
        if (this.h != null) goto L32;
        this.f.c.setVisibility(0);
        return;
    L32:
        this.f.c.setVisibility(8);
        return;
    L18:
        this.j = Math.max(r4 - r19, 0);
        goto L19
    L11:
        r4 = 0;
    L7:
        r5 = 0;
        goto L8
    }

    @NotNull
    public final com.yy.hiyo.wallet.prop.gift.ui.upgrade.a getCallback() {
        return this.d;
    }

    public final int getSvgaCount() {
        List<UpgradeSvgaView> r0 = this.g;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L12;
        Object r3 = r2.next();
        if (((UpgradeSvgaView) r3).getRemainLoop() <= 0) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        r4 = false;
        goto L9
    L12:
        return r1.size();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        y3();
    }

    public final void v3(@NotNull com.yy.hiyo.wallet.prop.gift.ui.upgrade.b r1, @NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "info");
        Intrinsics.checkNotNullParameter(r2, "svgaUrl");
        UpgradeSvgaView r4 = z3(r2);
        if (r4.getParent() != null) goto L6;
        this.f.b.addView(r4);
    L6:
        if (r4.getDrawable() == null) goto L9;
        r4.W();
        return;
    L9:
        r4.X(r1);
    }

    public final void y3() {
        StringBuilder r0 = new StringBuilder();
        r0.append("destroyPlayer videoLoop ");
        r0.append(this.i);
        r0.append(" mVideoPlayer is null: ");
        if (this.h != null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        m.l("UpgradeGiftContainer", r0.toString(), new Object[0]);
        this.i = 0;
        this.f.d.removeAllViews();
        AlphaVideoPlayer r2 = this.h;
        if (r2 == null) goto L9;
        r2.destroy();
    L9:
        this.f.d.setVisibility(8);
        if (this.f.b.getChildCount() > 0) goto L12;
        this.f.c.setVisibility(8);
    L13:
        this.h = null;
        return;
    L12:
        this.f.c.setVisibility(0);
        goto L13
    L5:
        r1 = false;
        goto L6
    }
}
