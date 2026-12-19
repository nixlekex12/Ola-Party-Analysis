package com.yy.hiyo.channel.plugins.multivideo.mask;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends YYFrameLayout implements com.yy.hiyo.channel.cbase.module.radio.mask.c {

    @Nullable
    private l a;

    @Nullable
    private MultiVideoMaskPanelView b;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.mask.b c;

    @Nullable
    private AbsChannelWindow d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.multivideo.mask.a$a, reason: collision with other inner class name */
    public static final class C1604a implements MultiVideoMaskPanelView.a {
        final /* synthetic */ a a;

        C1604a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.mask.MultiVideoMaskPanelView.a
        public void a(@NotNull com.yy.hiyo.videoeffect.orangefilter.data.b r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
            com.yy.hiyo.channel.cbase.module.radio.mask.b r0 = a.gc(this.a);
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.mask.MultiVideoMaskPanelView.a
        public void b() {
            a r0 = this.a;
            r0.n7(a.hc(r0));
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.mask.MultiVideoMaskPanelView.a
        public void c() {
            com.yy.hiyo.channel.cbase.module.radio.mask.b r0 = a.gc(this.a);
            if (r0 == null) goto L6;
            r0.b();
            return;
        }
    }

    public static final class b extends l.f {
        final /* synthetic */ l.f a;

        b(l.f r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r2, boolean r3) {
            super.N8(r2, r3);
            l.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.N8(r2, r3);
            return;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void Yd(@Nullable l r2, boolean r3) {
            super.Yd(r2, r3);
            l.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.Yd(r2, r3);
            return;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r2) {
            super.o9(r2);
            l.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.o9(r2);
            return;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void t3(@Nullable l r2) {
            super.t3(r2);
            l.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.t3(r2);
            return;
        }
    }

    public a(@Nullable Context r1) {
        super(r1);
        jc();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.module.radio.mask.b gc(a r0) {
        return r0.c;
    }

    public static final /* synthetic */ AbsChannelWindow hc(a r0) {
        return r0.d;
    }

    private final void jc() {
        if (this.b != null) goto L5;
        MultiVideoMaskPanelView r0 = new MultiVideoMaskPanelView(getContext());
        this.b = r0;
        Intrinsics.e(r0);
        r0.setMItemClickListener(new C1604a(this));
    L5:
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, w0.d(130.0f));
        addView(this.b, r1);
        setBackgroundResource(R.drawable.bg_000000_0_to_50);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc(@Nullable AbsChannelWindow r4, @Nullable l.f r5) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.a != null) goto L5;
        l r1 = new l(getContext());
        this.a = r1;
        Intrinsics.e(r1);
        l r2 = this.a;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.a;
        Intrinsics.e(r3);
        l r6 = this.a;
        Intrinsics.e(r6);
        r3.setHideAnim(r6.createBottomHideAnimation());
        l r7 = this.a;
        Intrinsics.e(r7);
        r7.setListener(new b(r5));
    L5:
        l r8 = this.a;
        Intrinsics.e(r8);
        r8.setContent(this, r0);
        if (r4 == null) goto L10;
        e0 r9 = r4.getPanelLayer();
        if (r9 == null) goto L10;
        r9.xc(this.a, true);
    L10:
        this.d = r4;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.mask.c
    public void n4(@NotNull List<Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "mutableList");
        MultiVideoMaskPanelView r0 = this.b;
        if (r0 == null) goto L6;
        r0.setMaskList(r2);
        return;
    }

    public final void n7(@Nullable AbsChannelWindow r4) {
        if (this.a == null) goto L9;
        if (r4 == null) goto L8;
        e0 r5 = r4.getPanelLayer();
        if (r5 == null) goto L8;
        r5.jc(this.a, true);
    L8:
        this.a = null;
    L9:
        this.d = null;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.mask.c
    public void setPresenter(@NotNull com.yy.hiyo.channel.cbase.module.radio.mask.e r2) {
        Intrinsics.checkNotNullParameter(r2, "maskPanelPresenter");
        this.c = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.mask.c
    public void u2(int r2) {
        MultiVideoMaskPanelView r0 = this.b;
        if (r0 == null) goto L6;
        r0.u2(r2);
        return;
    }
}
