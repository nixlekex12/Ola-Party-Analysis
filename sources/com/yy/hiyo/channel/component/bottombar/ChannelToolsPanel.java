package com.yy.hiyo.channel.component.bottombar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.databinding.x5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelToolsPanel extends YYConstraintLayout {

    @NotNull
    public static final a q = null;

    @NotNull
    private final Context d;
    private final int f;
    private final boolean g;

    @NotNull
    private final com.yy.hiyo.channel.base.service.e0 h;

    @NotNull
    private final x5 i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private ArrayList<com.yy.hiyo.channel.base.bean.i0> k;

    @NotNull
    private final kotlin.j l;

    @Nullable
    private AnimatorSet m;

    @Nullable
    private AbsChannelWindow n;

    @Nullable
    private GridLayoutManager o;
    private final int p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends GridLayoutManager.b {
        final /* synthetic */ ChannelToolsPanel a;
        final /* synthetic */ int b;

        b(ChannelToolsPanel r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r2) {
            if ((ChannelToolsPanel.r3(this.a).get(r2) instanceof com.yy.hiyo.channel.base.bean.f) == true) goto L5;
            return 1;
        L5:
            return this.b;
        }
    }

    static {
        q = new a(null);
    }

    public ChannelToolsPanel(@NotNull Context r3, int r4, boolean r5, @NotNull com.yy.hiyo.channel.base.service.e0 r6) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r6, "channel");
        super(r3);
        this.d = r3;
        this.f = r4;
        this.g = r5;
        this.h = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        x5 r9 = x5.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Voi…yRecycleBinding::inflate)");
        this.i = r9;
        this.j = kotlin.k.b(new ChannelToolsPanel$mPanel$2(this));
        this.k = new ArrayList();
        this.l = kotlin.k.b(new ChannelToolsPanel$mAdapter$2(this));
        if (this.f != 1) goto L10;
        int r10 = 0;
    L11:
        this.p = r10;
        s3();
        return;
    L10:
        r10 = com.yy.appbase.f.k;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = x5.b(r11, this);
        goto L7
    }

    private final me.drakeet.multitype.f getMAdapter() {
        return (me.drakeet.multitype.f) this.l.getValue();
    }

    private final com.yy.framework.core.ui.l getMPanel() {
        return (com.yy.framework.core.ui.l) this.j.getValue();
    }

    public static final /* synthetic */ ArrayList r3(ChannelToolsPanel r0) {
        return r0.k;
    }

    private final void s3() {
        int r0 = this.f;
        if (r0 != 1) goto L5;
    L12:
        if (r0 != 1) goto L14;
        setBackground(x0.e(R.drawable.bg_ffffffff_20top));
    L15:
        int r1 = 4;
    L16:
        getMAdapter().w(com.yy.hiyo.channel.base.bean.e.class, AddVH.m.a(this.h, this.f));
        getMAdapter().w(com.yy.hiyo.channel.base.bean.f.class, com.yy.hiyo.channel.component.bottombar.toolsItem.d.f.a(this.f, this.g));
        this.i.b.setAdapter(getMAdapter());
        GridLayoutManager r2 = new GridLayoutManager(this.d, r1);
        r2.t(new b(this, r1));
        this.o = r2;
        this.i.b.setLayoutManager(r2);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, com.yy.base.utils.w0.d(220.0f) + this.p);
        r3.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r3);
        return;
    L14:
        setBackgroundColor(x0.b(R.color.color_f105272735));
        goto L15
    L5:
        if (r0 == 15) goto L12;
        if (this.g == false) goto L10;
        int r4 = R.drawable.bg_fc_1e1e26_10;
    L11:
        setBackground(x0.e(r4));
        r1 = 5;
        goto L16
    L10:
        r4 = R.drawable.bg_f105272735_10top;
        goto L11
    }

    public final void a0(@Nullable AbsChannelWindow r4) {
        com.yy.framework.core.ui.l r0 = getMPanel();
        if (r0.getParent() != null) goto L5;
    L13:
        getMPanel().setVisibility(4);
        ViewGroup.LayoutParams r1 = getLayoutParams();
        r1.height = com.yy.base.utils.w0.d(220.0f) + this.p;
        setLayoutParams(r1);
        this.n = r4;
        if (r4 == null) goto L21;
        com.yy.framework.core.ui.e0 r5 = r4.getPanelLayer();
        if (r5 == null) goto L22;
        r5.xc(getMPanel(), true);
        return;
    L22:
        return;
    L21:
        return;
    L5:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r2 = r0.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r2).removeView(r0);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    @NotNull
    public final com.yy.hiyo.channel.base.service.e0 getChannel() {
        return this.h;
    }

    @NotNull
    public final Context getMContext() {
        return this.d;
    }

    public final int getMode() {
        return this.f;
    }

    @NotNull
    public final View getPanel() {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        r0.height = com.yy.base.utils.w0.d(430.0f);
        setLayoutParams(r0);
        return getMPanel();
    }

    public final boolean getUseNewUi() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void n7(@Nullable AbsChannelWindow r3) {
        AnimatorSet r0 = this.m;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        if (r3 == null) goto L10;
        com.yy.framework.core.ui.e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L11;
        r4.jc(getMPanel(), true);
        return;
    L11:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet r0 = this.m;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.m = null;
    }

    public final int t3(int r5) {
        Iterator<T> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        Object r1 = r0.next();
        com.yy.hiyo.channel.base.bean.i0 r2 = (com.yy.hiyo.channel.base.bean.i0) r1;
        if ((r2 instanceof com.yy.hiyo.channel.base.bean.e) == true) goto L8;
    L10:
        boolean r3 = false;
    L11:
        if (r3 == false) goto L4;
    L14:
        com.yy.hiyo.channel.base.bean.i0 r4 = (com.yy.hiyo.channel.base.bean.i0) r1;
        if (r4 != null) goto L17;
        return -1;
    L17:
        return this.k.indexOf(r4);
    L8:
        if (((com.yy.hiyo.channel.base.bean.e) r2).f().getId() != r5) goto L10;
        r3 = true;
        goto L11
    L13:
        r1 = null;
        goto L14
    }

    public final void u3(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == false) goto L10;
        this.i.b.smoothScrollToPosition(r3);
        return;
    L10:
        return;
    L5:
        if (r3 >= this.k.size()) goto L7;
        r0 = true;
        goto L7
    }

    public final void v3(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == false) goto L15;
        RecyclerView.a0 r4 = this.i.b.findViewHolderForAdapterPosition(r3);
        if ((r4 instanceof AddVH) == false) goto L11;
        AddVH r5 = (AddVH) r4;
    L12:
        if (r5 == null) goto L16;
        new FingerGuideView(this.d).d(r5.t());
        return;
    L16:
        return;
    L11:
        r5 = null;
        goto L12
    L15:
        return;
    L5:
        if (r3 >= this.k.size()) goto L7;
        r0 = true;
        goto L7
    }

    public final void w3(int r11) {
        if (r11 >= 0) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L19;
        RecyclerView.a0 r12 = this.i.b.findViewHolderForAdapterPosition(r11);
        if ((r12 instanceof AddVH) == false) goto L12;
        AddVH r13 = (AddVH) r12;
    L13:
        if (r13 == null) goto L20;
        AnimatorSet r3 = this.m;
        if (r3 == null) goto L17;
        r3.cancel();
    L17:
        AnimatorSet r4 = com.yy.base.ani.f.a();
        ObjectAnimator r5 = com.yy.base.ani.g.b(r13.u(), "scaleX", new float[]{1.0f, 0.9f, 1.0f, 1.2f, 1.0f});
        r5.setDuration(450);
        r5.setRepeatCount(-1);
        Unit r9 = Unit.a;
        ObjectAnimator r14 = com.yy.base.ani.g.b(r13.u(), "scaleY", new float[]{1.0f, 0.9f, 1.0f, 1.2f, 1.0f});
        r14.setDuration(450);
        r14.setRepeatCount(-1);
        r4.playTogether(new Animator[]{r5, r14});
        this.m = r4;
        r4.start();
        com.yy.base.ani.a.c(this.m, this, "");
        return;
    L20:
        return;
    L12:
        r13 = null;
        goto L13
    L19:
        return;
    L5:
        if (r11 >= this.k.size()) goto L7;
        r2 = true;
        goto L8
    }

    public final void y3(@Nullable List<com.yy.hiyo.channel.base.bean.e> r8) {
        this.k.clear();
        if (r8 == null) goto L54;
        ViewGroup.LayoutParams r0 = getLayoutParams();
        int r1 = this.f;
        if (r1 == 1) goto L9;
        if (r1 == 15) goto L9;
    L17:
        this.k.addAll(r8);
        if (this.f == 1) goto L48;
        Iterator<com.yy.hiyo.channel.base.bean.i0> r9 = this.k.iterator();
        int r2 = 0;
    L20:
        int r4 = -1;
        if (r9.hasNext() == false) goto L31;
        com.yy.hiyo.channel.base.bean.i0 r3 = r9.next();
        if ((r3 instanceof com.yy.hiyo.channel.base.bean.e) == true) goto L25;
    L27:
        boolean r5 = false;
    L28:
        if (r5 == true) goto L32;
        r2 = r2 + 1;
    L32:
        if (r2 < 0) goto L34;
        ArrayList<com.yy.hiyo.channel.base.bean.i0> r10 = this.k;
        String r6 = x0.k(R.string.tips_play_center_title);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_play_center_title)");
        r10.add(r2, new com.yy.hiyo.channel.base.bean.f(r6));
    L34:
        Iterator<com.yy.hiyo.channel.base.bean.i0> r11 = this.k.iterator();
        int r7 = 0;
    L36:
        if (r11.hasNext() == false) goto L46;
        com.yy.hiyo.channel.base.bean.i0 r12 = r11.next();
        if ((r12 instanceof com.yy.hiyo.channel.base.bean.e) == true) goto L40;
    L42:
        boolean r13 = false;
    L43:
        if (r13 == true) goto L44;
        r7 = r7 + 1;
        goto L36
    L44:
        r4 = r7;
        goto L46
    L40:
        if (((com.yy.hiyo.channel.base.bean.e) r12).m() == true) goto L42;
        r13 = true;
    L46:
        if (r4 < 0) goto L48;
        ArrayList<com.yy.hiyo.channel.base.bean.i0> r14 = this.k;
        String r15 = x0.k(R.string.voice_tools);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.voice_tools)");
        r14.add(r4, new com.yy.hiyo.channel.base.bean.f(r15));
        goto L48
    L25:
        if (((com.yy.hiyo.channel.base.bean.e) r3).m() == false) goto L27;
        r5 = true;
        goto L28
    L31:
        r2 = -1;
    L48:
        getMAdapter().notifyDataSetChanged();
        return;
    L9:
        if (r8.size() <= 8) goto L13;
        float r16 = 220.0f;
    L11:
        r0.height = com.yy.base.utils.w0.d(r16) + this.p;
        setLayoutParams(r0);
        goto L17
    L13:
        if (r8.size() <= 4) goto L15;
        r16 = 180.0f;
        goto L11
    L15:
        r16 = 90.0f;
        goto L11
    }
}
