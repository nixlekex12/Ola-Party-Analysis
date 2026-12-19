package com.yy.hiyo.plugintools.voter.ui.creator;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.a1;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.plugintools.voter.data.VoterData;
import com.yy.hiyo.plugintools.voter.ui.creator.vh.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.vote.EVoteMode;
import net.ihago.money.api.vote.EVoteStatWay;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class VoteCreatorPanel extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.plugintools.voter.ui.creator.a a;

    @NotNull
    private final kotlin.j b;
    private int c;

    @NotNull
    private EVoteStatWay d;
    private boolean f;
    private int g;

    @NotNull
    private String h;

    @NotNull
    private List<Long> i;

    @NotNull
    private final List<m1> j;

    @NotNull
    private final b k;

    @Nullable
    private AbsChannelWindow l;

    @NotNull
    private VoteCreatorMainView m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final kotlin.j q;

    public static final class a extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ VoteCreatorPanel a;

        a(VoteCreatorPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
            super.N8(r1, r2);
            VoteCreatorPanel.Bc(this.a).g();
        }
    }

    public static final class b implements com.yy.hiyo.plugintools.voter.ui.creator.b {
        final /* synthetic */ VoteCreatorPanel a;

        b(VoteCreatorPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public boolean a() {
            return VoteCreatorPanel.Bc(this.a).getChannel().R2().yf().isVideoMode();
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        @NotNull
        public VoterData b() {
            return VoteCreatorPanel.Bc(this.a).a().getData();
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public void c() {
            com.yy.hiyo.plugintools.voter.c.a.b(VoteCreatorPanel.Bc(this.a).c());
            VoteCreatorPanel.Mc(this.a);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        @NotNull
        public List<m1> d() {
            return VoteCreatorPanel.uc(this.a);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public int e() {
            return VoteCreatorPanel.Bc(this.a).a().getData().getMaxTextOptionSize();
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public boolean f() {
            if (VoteCreatorPanel.wc(this.a) != EVoteStatWay.STAT_FREE) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public void g() {
            if (VoteCreatorPanel.qc(this.a) != EVoteMode.MODE_USER.getValue()) goto L5;
            com.yy.hiyo.plugintools.voter.c r0 = com.yy.hiyo.plugintools.voter.c.a;
            String r1 = VoteCreatorPanel.Bc(this.a).c();
            int r2 = 1;
        L6:
            r0.m(r1, r2);
            VoteCreatorPanel.Fc(this.a);
            return;
        L5:
            r0 = com.yy.hiyo.plugintools.voter.c.a;
            r1 = VoteCreatorPanel.Bc(this.a).c();
            r2 = 2;
            goto L6
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public void h() {
            VoteCreatorPanel.lc(this.a, EVoteStatWay.STAT_FREE);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public void i() {
            com.yy.hiyo.plugintools.voter.c.a.r(VoteCreatorPanel.Bc(this.a).c());
            VoteCreatorPanel.Jc(this.a);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public void j(boolean r2) {
            VoteCreatorPanel.Bc(this.a).a().p4(r2);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public void k() {
            VoteCreatorPanel.pc(this.a);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public void l(boolean r2) {
            VoteCreatorPanel.hc(this.a, r2);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public void m(@NotNull List<Long> r2) {
            Intrinsics.checkNotNullParameter(r2, "uid");
            VoteCreatorPanel.mc(this.a, r2);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public void n() {
            com.yy.hiyo.plugintools.voter.c.a.p(VoteCreatorPanel.Bc(this.a).c());
            VoteCreatorPanel.Kc(this.a);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public void o(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "text");
            VoteCreatorPanel.Ec(this.a, r2);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public boolean p() {
            if (VoteCreatorPanel.wc(this.a) != EVoteStatWay.STAT_GIFT) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.b
        public void q() {
            VoteCreatorPanel.Ic(this.a);
        }
    }

    public static final class c implements com.yy.hiyo.plugintools.voter.ui.creator.c {
        final /* synthetic */ VoteCreatorPanel a;

        c(VoteCreatorPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.c
        public boolean a() {
            return VoteCreatorPanel.xc(this.a).a();
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.c
        public boolean b(long r2) {
            return VoteCreatorPanel.Cc(this.a).contains(Long.valueOf(r2));
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.c
        public void c(@NotNull s r2) {
            Intrinsics.checkNotNullParameter(r2, "user");
            VoteCreatorPanel.Ac(this.a).O3(r2);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.c
        @NotNull
        public List<m1> d() {
            return VoteCreatorPanel.uc(this.a);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.c
        @NotNull
        public List<s> e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "vid");
            return VoteCreatorPanel.Ac(this.a).Q3(r2);
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.c
        public void q(long r2, @NotNull Function1<? super com.yy.hiyo.plugintools.voter.data.a, Unit> r4) {
            Intrinsics.checkNotNullParameter(r4, "callback");
            VoteCreatorPanel.Bc(this.a).a().q(r2, r4);
        }
    }

    @JvmOverloads
    public VoteCreatorPanel(@NotNull final Context r8, @NotNull com.yy.hiyo.plugintools.voter.ui.creator.a r9, @Nullable AttributeSet r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "panelCallback");
        super(r8, r10);
        this.a = r9;
        this.b = kotlin.k.b(new VoteCreatorPanel$mPanel$2(r8));
        this.c = EVoteMode.MODE_USER.getValue();
        this.d = EVoteStatWay.STAT_FREE;
        this.h = "";
        this.i = new ArrayList();
        this.j = new ArrayList();
        b r2 = new b(this);
        this.k = r2;
        this.m = new VoteCreatorMainView(r8, r2, r9, null, 8, null);
        this.n = kotlin.k.b(new VoteCreatorPanel$mModeView$2(r8, this));
        this.o = kotlin.k.b(new VoteCreatorPanel$mTypeView$2(r8, this));
        this.p = kotlin.k.b(new VoteCreatorPanel$mTimerView$2(r8, this));
        this.q = kotlin.k.b(new VoteCreatorPanel$mUserView$2(r8, this));
        ad();
        bd(this.m);
    }

    public /* synthetic */ VoteCreatorPanel(Context r1, com.yy.hiyo.plugintools.voter.ui.creator.a r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ VoteCreatorSelectUserView Ac(VoteCreatorPanel r0) {
        return r0.getMUserView();
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.voter.ui.creator.a Bc(VoteCreatorPanel r0) {
        return r0.a;
    }

    public static final /* synthetic */ List Cc(VoteCreatorPanel r0) {
        return r0.i;
    }

    public static final /* synthetic */ void Ec(VoteCreatorPanel r0, String r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void Fc(VoteCreatorPanel r0) {
        r0.cd();
    }

    public static final /* synthetic */ void Ic(VoteCreatorPanel r0) {
        r0.dd();
    }

    public static final /* synthetic */ void Jc(VoteCreatorPanel r0) {
        r0.ed();
    }

    public static final /* synthetic */ void Kc(VoteCreatorPanel r0) {
        r0.gd();
    }

    public static final /* synthetic */ void Mc(VoteCreatorPanel r0) {
        r0.hd();
    }

    private final void Nc(boolean r3) {
        if (r3 == false) goto L4;
        EVoteMode r0 = EVoteMode.MODE_USER;
    L5:
        int r1 = r0.getValue();
        if (r1 == this.c) goto L9;
        this.c = r1;
        this.m.C3(!r3);
        return;
    L9:
        return;
    L4:
        r0 = EVoteMode.MODE_TEXT;
        goto L5
    }

    private final void Oc(boolean r2) {
        this.f = r2;
        if (r2 == false) goto L6;
        com.yy.hiyo.plugintools.voter.c.a.h(this.a.c());
        return;
    }

    private final void Sc(int r2) {
        if (this.g == r2) goto L6;
        this.g = r2;
        this.m.S3(r2);
        return;
    }

    private final void Tc(EVoteStatWay r2) {
        if (this.d == r2) goto L10;
        this.d = r2;
        this.m.T3(r2);
        if (r2 != EVoteStatWay.STAT_FREE) goto L7;
        VoteCreatorMainView r3 = this.m;
        boolean r0 = true;
    L8:
        r3.Q3(r0);
        return;
    L7:
        r3 = this.m;
        r0 = false;
        goto L8
    }

    private final void Uc(List<Long> r2) {
        this.i.clear();
        this.i.addAll(r2);
        this.m.R3(this.i.size());
    }

    private final boolean Vc() {
        Iterator<T> r0 = this.i.iterator();
        boolean r2 = false;
    L4:
        if (r0.hasNext() == false) goto L18;
        long r3 = ((Number) r0.next()).longValue();
        Iterator<T> r5 = this.j.iterator();
    L7:
        if (r5.hasNext() == false) goto L14;
        Object r6 = r5.next();
        if (((m1) r6).b != r3) goto L11;
        boolean r8 = true;
    L12:
        if (r8 == false) goto L7;
    L16:
        if (((m1) r6) == null) goto L4;
        r2 = true;
        goto L4
    L11:
        r8 = false;
        goto L12
    L14:
        r6 = null;
        goto L16
    L18:
        return r2;
    }

    private final void Yc() {
        if (this.c != EVoteMode.MODE_TEXT.getValue()) goto L5;
        List<String> r0 = this.m.getTextOptionsList();
    L6:
        this.a.b(this.c, this.d.getValue(), this.f, this.g, this.h, this.i, r0);
        return;
    L5:
        r0 = null;
        goto L6
    }

    private final void ad() {
        setBackgroundResource(R.drawable.bg_1e2027_10_top);
        getMPanel().setListener(new a(this));
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, (int) (((double) a1.f().m()) * this.a.Q()));
        r0.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r0);
    }

    private final void bd(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getParent() != null) goto L6;
        addView(r3, new ViewGroup.LayoutParams(-1, -1));
    L6:
        com.yy.weight.extensions.k.Y(r3);
    }

    private final void cd() {
        bd(getMModeView());
        com.yy.hiyo.plugintools.voter.c.a.u(this.a.c());
    }

    private final void dd() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        new VoteCreatorSearchDialog(r1, new c(this)).show();
    }

    private final void ed() {
        bd(getMUserView());
        getMUserView().setCurrentSelectedUser(this.i);
        VoteCreatorSelectUserView.V3(getMUserView(), false, 1, null);
        com.yy.hiyo.plugintools.voter.c.a.x(this.a.c());
    }

    public static final /* synthetic */ void gc(VoteCreatorPanel r0, boolean r1) {
        r0.Nc(r1);
    }

    private final void gd() {
        bd(getMTimerView());
        com.yy.hiyo.plugintools.voter.c.a.w(this.a.c());
    }

    private final VoteCreatorModeView getMModeView() {
        return (VoteCreatorModeView) this.n.getValue();
    }

    private final com.yy.framework.core.ui.l getMPanel() {
        return (com.yy.framework.core.ui.l) this.b.getValue();
    }

    private final VoteCreatorSelectTimeView getMTimerView() {
        return (VoteCreatorSelectTimeView) this.p.getValue();
    }

    private final VoteCreatorTypeView getMTypeView() {
        return (VoteCreatorTypeView) this.o.getValue();
    }

    private final VoteCreatorSelectUserView getMUserView() {
        return (VoteCreatorSelectUserView) this.q.getValue();
    }

    public static final /* synthetic */ void hc(VoteCreatorPanel r0, boolean r1) {
        r0.Oc(r1);
    }

    private final void hd() {
        VoteCreatorTypeView r0 = getMTypeView();
        if (this.c == EVoteMode.MODE_USER.getValue()) goto L5;
    L7:
        boolean r1 = false;
    L8:
        r0.C3(r1, this.d);
        bd(getMTypeView());
        com.yy.hiyo.plugintools.voter.c.a.t(this.a.c());
        return;
    L5:
        if (Vc() == false) goto L7;
        r1 = true;
        goto L8
    }

    public static final /* synthetic */ void jc(VoteCreatorPanel r0, int r1) {
        r0.Sc(r1);
    }

    public static final /* synthetic */ void lc(VoteCreatorPanel r0, EVoteStatWay r1) {
        r0.Tc(r1);
    }

    public static final /* synthetic */ void mc(VoteCreatorPanel r0, List r1) {
        r0.Uc(r1);
    }

    public static final /* synthetic */ void pc(VoteCreatorPanel r0) {
        r0.Yc();
    }

    public static final /* synthetic */ int qc(VoteCreatorPanel r0) {
        return r0.c;
    }

    public static final /* synthetic */ List uc(VoteCreatorPanel r0) {
        return r0.j;
    }

    public static final /* synthetic */ EVoteStatWay wc(VoteCreatorPanel r0) {
        return r0.d;
    }

    public static final /* synthetic */ b xc(VoteCreatorPanel r0) {
        return r0.k;
    }

    public final void a0(@Nullable AbsChannelWindow r3) {
        this.l = r3;
        if (r3 == null) goto L8;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L9;
        r4.xc(getMPanel(), true);
        return;
    L9:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void id(long r2, boolean r4) {
        getMUserView().X3(r2, r4);
    }

    public final void j() {
        AbsChannelWindow r0 = this.l;
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(getMPanel(), true);
    L7:
        this.l = null;
    }

    public final void kd(@NotNull List<? extends m1> r9) {
        Intrinsics.checkNotNullParameter(r9, "users");
        this.j.clear();
        ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L3:
        boolean r2 = true;
        if (r10.hasNext() == false) goto L12;
        Object r1 = r10.next();
        if (((m1) r1).b > 0) goto L9;
        r2 = false;
    L9:
        if (r2 == false) goto L3;
        r0.add(r1);
        goto L3
    L12:
        if ((!r0.isEmpty()) == false) goto L20;
        this.j.addAll(r0);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }
}
