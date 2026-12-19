package com.yy.hiyo.record.common.music;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.record.common.mtv.presenter.MtvMusiclPresenter;
import com.yy.hiyo.record.data.MusicInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.MusicTypeInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class t extends YYConstraintLayout implements com.yy.hiyo.record.common.music.b, com.yy.hiyo.record.common.mtv.musiclib.a {

    @NotNull
    public static final a n = null;

    @NotNull
    private final Context d;

    @NotNull
    private final MusicPanelPresenter f;

    @NotNull
    private final List<i> g;

    @Nullable
    private j h;

    @Nullable
    private com.yy.framework.core.ui.l i;

    @Nullable
    private m0 j;

    @Nullable
    private DefaultWindow k;

    @Nullable
    private com.yy.hiyo.record.common.mtv.musiclib.widget.c l;

    @NotNull
    private final com.yy.hiyo.videorecord.databinding.i m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ t a;

        b(t r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            com.yy.base.logger.m.l("MusicPanel", "viewpageSelectId " + r4, new Object[0]);
            t.y3(this.a);
            com.yy.hiyo.videorecord.utils.a r0 = com.yy.hiyo.videorecord.utils.a.a;
            String r5 = ((i) t.z3(this.a).get(r4)).getMusicType().name;
            Intrinsics.checkNotNullExpressionValue(r5, "mPageList[position].musicType.name");
            r0.e(r5);
        }
    }

    public static final class c extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ t a;

        c(t r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r2) {
            super.o9(r2);
            b0 r3 = b0.a;
            r3.C();
            r3.F(this.a);
        }
    }

    static {
        n = new a(null);
    }

    public t(@NotNull Context r3, @NotNull MusicPanelPresenter r4) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "mPresenter");
        super(r3);
        this.d = r3;
        this.f = r4;
        this.g = new ArrayList();
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.videorecord.databinding.i r7 = com.yy.hiyo.videorecord.databinding.i.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…raryPageBinding::inflate)");
        this.m = r7;
        J3();
        K3();
        b0.a.w(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.videorecord.databinding.i.b(r8, this);
        goto L7
    }

    private final void B3() {
        DefaultWindow r0 = this.k;
        if (r0 == null) goto L5;
        com.yy.framework.core.ui.dialog.frame.h r1 = r0.getDialogLinkManager();
    L6:
        if (r1 == null) goto L8;
        r1.a();
    L8:
        this.j = null;
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void C3() {
        b0.a.C();
        Iterator<T> r0 = this.g.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((i) r0.next()).xa();
        goto L4
    }

    private final void H3(List<MusicTypeInfo> r8) {
        com.yy.base.logger.m.l("MusicPanel", "initPage  " + r8, new Object[0]);
        this.g.clear();
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        this.g.add(new i(this.d, this.f, (MusicTypeInfo) r9.next()));
        goto L4
    L6:
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        this.h = new j(r0, this.g);
        this.m.k.setOffscreenPageLimit(this.g.size());
        this.m.k.setAdapter(this.h);
        com.yy.hiyo.videorecord.databinding.i r10 = this.m;
        r10.i.setViewPager(r10.k);
        j r11 = this.h;
        Intrinsics.e(r11);
        r11.notifyDataSetChanged();
        com.yy.base.logger.m.l("MusicPanel", "initPage  END AND NOTIFY", new Object[0]);
    }

    private final void J3() {
        setBackgroundColor(x0.b(R.color.transparent));
    }

    private final void K3() {
        com.yy.appbase.safelivedata.a<List<MusicTypeInfo>> r0 = this.f.af();
        com.yy.hiyo.mvp.base.x.a r1 = com.yy.hiyo.mvp.base.x.c;
        r0.j(r1.a(this), new n(this));
        this.f.cf().j(r1.a(this), new o(this));
        this.m.k.addOnPageChangeListener(new b(this));
        this.m.b.showLoading();
        List<MusicTypeInfo> r2 = this.f.af().f();
        if (r2 == null) goto L5;
        int r3 = r2.size();
    L6:
        if (r3 <= 0) goto L8;
        this.f.df();
        this.m.b.hideAllStatus();
        List<MusicTypeInfo> r4 = this.f.af().f();
        Intrinsics.e(r4);
        H3(r4);
    L9:
        this.m.h.setOnClickListener(new p());
        this.m.g.setOnClickListener(new q(this));
        this.m.d.setOnClickListener(new r());
        this.m.c.setOnClickListener(new s(this));
        return;
    L8:
        this.f.gf();
        goto L9
    L5:
        r3 = 0;
        goto L6
    }

    private static final void L3(t r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L5;
        int r0 = r3.size();
    L6:
        if (r0 <= 0) goto L8;
        r2.m.b.hideAllStatus();
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r2.H3(r3);
        return;
    L8:
        r2.m.b.showNoData(R.drawable.icon_default_no_data, x0.k(R.string.short_tips_no_song), null);
        return;
    L5:
        r0 = 0;
        goto L6
    }

    private static final void M3(t r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        if (r3.booleanValue() == false) goto L5;
        r2.S3(0);
        com.yy.base.logger.m.l("MusicPanel", "showDialog", new Object[0]);
        return;
    L5:
        com.yy.base.logger.m.l("MusicPanel", "notify dismissDialog", new Object[0]);
        r2.B3();
    }

    private static final void N3(View r2) {
        com.yy.base.logger.m.l("MusicPanel", "onclick searchHeader", new Object[0]);
    }

    private static final void O3(t r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.record.common.mtv.musiclib.data.a r5 = ((MtvMusiclPresenter) r3.f.getMvpContext().getPresenter(MtvMusiclPresenter.class)).nf();
        Intrinsics.e(r5);
        com.yy.hiyo.record.common.mtv.musiclib.search.j r0 = new com.yy.hiyo.record.common.mtv.musiclib.search.j(r5, r3, 4);
        com.yy.framework.core.v.r().e(com.yy.appbase.a.L, r0);
        com.yy.hiyo.videorecord.utils.a.a.p("1");
    }

    private static final void P3(View r1) {
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.OPEN_UPLOAD_SONG_WINDOW);
    }

    private static final void Q3(t r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.R3();
    }

    private final void R3() {
        if (this.l != null) goto L5;
        this.l = new com.yy.hiyo.record.common.mtv.musiclib.widget.c();
    L5:
        DefaultWindow r0 = this.k;
        if (r0 == null) goto L11;
        com.yy.framework.core.ui.dialog.frame.h r1 = r0.getDialogLinkManager();
        if (r1 == null) goto L12;
        r1.x(this.l);
        return;
    L12:
        return;
    }

    private final void S3(int r5) {
        DefaultWindow r0 = this.k;
        if (r0 == null) goto L25;
        if (r0 == null) goto L6;
        com.yy.framework.core.ui.dialog.frame.h r1 = r0.getDialogLinkManager();
    L7:
        if (r1 == null) goto L19;
        m0 r2 = this.j;
        boolean r3 = false;
        if (r2 != null) goto L11;
    L13:
        if (r3 == false) goto L19;
        m0 r4 = this.j;
        if (r4 == null) goto L24;
        r4.j(r5);
        return;
    L24:
        return;
    L11:
        if (r1.j() != r2.getId()) goto L13;
        r3 = true;
    L19:
        if (this.j != null) goto L26;
        m0 r6 = new m0();
        this.j = r6;
        if (r1 == null) goto L27;
        Intrinsics.e(r6);
        r1.x(r6);
        return;
    L27:
        return;
    L26:
        return;
    L6:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void r3(View r0) {
        P3(r0);
    }

    public static /* synthetic */ void s3(t r0, View r1) {
        Q3(r0, r1);
    }

    public static /* synthetic */ void t3(t r0, Boolean r1) {
        M3(r0, r1);
    }

    public static /* synthetic */ void u3(View r0) {
        N3(r0);
    }

    public static /* synthetic */ void v3(t r0, List r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void w3(t r0, View r1) {
        O3(r0, r1);
    }

    public static final /* synthetic */ void y3(t r0) {
        r0.C3();
    }

    public static final /* synthetic */ List z3(t r0) {
        return r0.g;
    }

    public final void D3() {
        DefaultWindow r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.i == null) goto L9;
        Intrinsics.e(r0);
        r0.getPanelLayer().jc(this.i, false);
        this.i = null;
        return;
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void I7() {
        int r0 = this.m.k.getCurrentItem();
        if (this.g.size() <= r0) goto L6;
        this.g.get(r0).I7();
        return;
    }

    @NotNull
    public final Context getMContext() {
        return this.d;
    }

    @NotNull
    public final MusicPanelPresenter getMPresenter() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void k3() {
        int r0 = this.m.k.getCurrentItem();
        if (this.g.size() <= r0) goto L6;
        this.g.get(r0).k3();
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.a
    public void l(@NotNull MusicInfo r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "song");
        com.yy.base.logger.m.l("MusicPanel", "slect music==== " + r3, new Object[0]);
        this.f.kf(r3);
        D3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g.clear();
        B3();
        this.j = null;
        this.i = null;
        this.k = null;
        this.l = null;
    }

    public final void x(@NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        com.yy.base.logger.m.l("MusicPanel", "showMUSICPANAL", new Object[0]);
        this.k = r4;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        r0.addRule(12);
        if (this.i != null) goto L5;
        com.yy.framework.core.ui.l r1 = new com.yy.framework.core.ui.l(getContext());
        this.i = r1;
        Intrinsics.e(r1);
        com.yy.framework.core.ui.l r2 = this.i;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        com.yy.framework.core.ui.l r3 = this.i;
        Intrinsics.e(r3);
        com.yy.framework.core.ui.l r5 = this.i;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        com.yy.framework.core.ui.l r6 = this.i;
        Intrinsics.e(r6);
        r6.setListener(new c(this));
    L5:
        com.yy.framework.core.ui.l r7 = this.i;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        r4.getPanelLayer().xc(this.i, true);
        com.yy.hiyo.videorecord.utils.a.a.l("music_pg_show");
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void xa() {
        int r0 = this.m.k.getCurrentItem();
        if (this.g.size() <= r0) goto L6;
        this.g.get(r0).xa();
        return;
    }
}
