package com.yy.hiyo.plugintools.voter.ui.creator;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.plugintools.databinding.w;
import com.yy.hiyo.plugintools.voter.ui.creator.vh.PanelItemType;
import com.yy.hiyo.plugintools.voter.ui.creator.vh.p;
import com.yy.hiyo.plugintools.voter.ui.creator.vh.q;
import com.yy.hiyo.plugintools.voter.ui.creator.vh.r;
import com.yy.hiyo.plugintools.voter.ui.creator.vh.t;
import com.yy.hiyo.plugintools.voter.ui.creator.vh.u;
import com.yy.hiyo.plugintools.voter.ui.creator.vh.v;
import com.yy.pushsvc.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.money.api.vote.EVoteStatWay;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class VoteCreatorMainView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.plugintools.voter.ui.creator.b d;

    @NotNull
    private final com.yy.hiyo.plugintools.voter.ui.creator.a f;

    @NotNull
    private final w g;

    @NotNull
    private final List<p> h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final com.yy.hiyo.plugintools.common.ui.b j;

    @Nullable
    private com.yy.hiyo.pk.base.ui.dialog.c k;
    private boolean l;

    @NotNull
    private final v m;

    @NotNull
    private final t n;

    @NotNull
    private final v o;

    @NotNull
    private final q p;

    @NotNull
    private final v q;

    @NotNull
    private final r r;

    @NotNull
    private final com.yy.hiyo.plugintools.voter.ui.creator.vh.o s;

    @NotNull
    private final List<u> t;

    public static final class a implements com.yy.hiyo.plugintools.voter.ui.creator.vh.a {
        final /* synthetic */ VoteCreatorMainView a;

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.voter.ui.creator.VoteCreatorMainView$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C2247a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[PanelItemType.values().length];
                r0[PanelItemType.MODE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
            L11:
                r0[PanelItemType.TYPE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
            L15:
                r0[PanelItemType.TIMER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
            L6:
                a = r0;
            }
        }

        a(VoteCreatorMainView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.vh.a
        public void a(@NotNull View r1, @NotNull p r2, int r3, @Nullable PanelItemType r4) {
            Intrinsics.checkNotNullParameter(r1, "view");
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            if (r4 != null) goto L5;
            int r5 = -1;
        L7:
            if (r5 != 1) goto L9;
            this.a.getCallback().g();
            return;
        L9:
            if (r5 != 2) goto L11;
            this.a.getCallback().c();
            return;
        L11:
            if (r5 != 3) goto L19;
            this.a.getCallback().n();
            return;
        L19:
            return;
        L5:
            r5 = C2247a.a[r4.ordinal()];
            goto L7
        }
    }

    public static final class b implements com.yy.hiyo.plugintools.voter.ui.creator.vh.a {
        final /* synthetic */ VoteCreatorMainView a;

        b(VoteCreatorMainView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.vh.a
        public void a(@NotNull View r1, @NotNull p r2, int r3, @Nullable PanelItemType r4) {
            Intrinsics.checkNotNullParameter(r1, "view");
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            this.a.getCallback().i();
        }
    }

    public static final class c implements com.yy.hiyo.plugintools.voter.ui.creator.vh.a {
        final /* synthetic */ VoteCreatorMainView a;

        c(VoteCreatorMainView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.vh.a
        public void a(@NotNull View r1, @NotNull p r2, int r3, @Nullable PanelItemType r4) {
            Intrinsics.checkNotNullParameter(r1, "view");
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            if ((r2 instanceof u) == false) goto L5;
            u r5 = (u) r2;
        L6:
            if (r5 == null) goto L9;
            VoteCreatorMainView.z3(this.a, r5, r3);
            return;
        L9:
            return;
        L5:
            r5 = null;
            goto L6
        }
    }

    public static final class d implements com.yy.hiyo.plugintools.voter.ui.creator.vh.a {
        final /* synthetic */ VoteCreatorMainView a;

        d(VoteCreatorMainView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.vh.a
        public void a(@NotNull View r1, @NotNull p r2, int r3, @Nullable PanelItemType r4) {
            Intrinsics.checkNotNullParameter(r1, "view");
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            VoteCreatorMainView.u3(this.a, r2, r3);
        }
    }

    public static final class e implements com.yy.hiyo.plugintools.voter.ui.creator.vh.a {
        final /* synthetic */ VoteCreatorMainView a;

        e(VoteCreatorMainView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.vh.a
        public void a(@NotNull View r1, @NotNull p r2, int r3, @Nullable PanelItemType r4) {
            Intrinsics.checkNotNullParameter(r1, "view");
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            if (r3 < 0) goto L6;
            VoteCreatorMainView.t3(this.a, r3);
            return;
        }
    }

    public /* synthetic */ class f {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[EVoteStatWay.values().length];
            r0[EVoteStatWay.STAT_FREE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[EVoteStatWay.STAT_PAID.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public static final class g implements com.yy.hiyo.pk.base.ui.dialog.a {
        final /* synthetic */ VoteCreatorMainView a;
        final /* synthetic */ Function1<String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        g(VoteCreatorMainView r1, Function1<? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.pk.base.ui.dialog.a
        public void a(@NotNull String r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.MessageBody.MSG);
            com.yy.hiyo.pk.base.ui.dialog.c r3 = VoteCreatorMainView.y3(this.a);
            if (r3 == null) goto L5;
            r3.dismiss();
        L5:
            this.b.invoke(r1);
        }
    }

    @JvmOverloads
    public VoteCreatorMainView(@NotNull Context r7, @NotNull com.yy.hiyo.plugintools.voter.ui.creator.b r8, @NotNull com.yy.hiyo.plugintools.voter.ui.creator.a r9, @Nullable AttributeSet r10) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "callback");
        Intrinsics.checkNotNullParameter(r9, "panelCallback");
        super(r7, r10);
        this.d = r8;
        this.f = r9;
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r12 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        w r13 = w.b(r12, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(this, Lay…ntroMainBinding::inflate)");
        this.g = r13;
        this.h = new ArrayList();
        this.i = kotlin.k.b(new VoteCreatorMainView$mAdapter$2(this));
        com.yy.hiyo.plugintools.common.ui.b r14 = new com.yy.hiyo.plugintools.common.ui.b();
        this.j = r14;
        String r15 = x0.k(R.string.tips_voter_entrance_panel_mode);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.tips_voter_entrance_panel_mode)");
        String r0 = x0.k(R.string.tips_voter_entrance_panel_mode_people);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tips_…trance_panel_mode_people)");
        this.m = new v(r15, r0, PanelItemType.MODE);
        this.n = new t("", 50);
        String r16 = x0.k(R.string.tips_voter_entrance_panel_time);
        Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.tips_voter_entrance_panel_time)");
        this.o = new v(r16, "", PanelItemType.TIMER);
        this.p = new q(false);
        String r1 = x0.k(R.string.tips_voter_entrance_panel_type);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_voter_entrance_panel_type)");
        String r2 = x0.k(R.string.tips_voter_entrance_panel_type_free);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_…entrance_panel_type_free)");
        this.q = new v(r1, r2, PanelItemType.TYPE);
        this.r = new r(0);
        this.s = new com.yy.hiyo.plugintools.voter.ui.creator.vh.o(1);
        this.t = new ArrayList();
        me.drakeet.multitype.f r17 = getMAdapter();
        com.yy.hiyo.plugintools.voter.ui.creator.vh.n r3 = com.yy.hiyo.plugintools.voter.ui.creator.vh.n.a;
        r17.w(v.class, r3.b(new a(this)));
        getMAdapter().w(r.class, r3.d(new b(this)));
        getMAdapter().w(t.class, r3.a(new com.yy.hiyo.plugintools.voter.ui.creator.e(this)));
        getMAdapter().w(q.class, r3.c(new AnonymousClass4(this)));
        getMAdapter().w(u.class, r3.g(new c(this), new d(this)));
        getMAdapter().w(com.yy.hiyo.plugintools.voter.ui.creator.vh.o.class, r3.f(new e(this)));
        L3();
        r13.d.setAdapter(getMAdapter());
        r13.d.addItemDecoration(r14);
        com.yy.weight.extensions.k.k(r13.c, 0, new AnonymousClass8(this), 1, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r18 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r18, "from(context)");
        r13 = w.b(r18, this);
        goto L7
    }

    public /* synthetic */ VoteCreatorMainView(Context r1, com.yy.hiyo.plugintools.voter.ui.creator.b r2, com.yy.hiyo.plugintools.voter.ui.creator.a r3, AttributeSet r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        this(r1, r2, r3, r4);
    }

    private final void B3(int r7) {
        Iterator<p> r0 = this.h.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L8;
        if ((r0.next() instanceof u) == false) goto L4;
        r2 = r2 + 1;
        goto L4
    L8:
        this.h.add(r7, new u("", true, false));
        M3(r7);
        if ((r2 + 1) != this.d.e()) goto L11;
        int r8 = r7 + 1;
        this.h.remove(r8);
        notifyItemRemoved(r8);
    L11:
        com.yy.hiyo.plugintools.voter.c.a.a(this.f.c());
    }

    private final void D3() {
        Iterator r0 = v3(this).iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if ((((p) r0.next()) instanceof com.yy.hiyo.plugintools.voter.ui.creator.vh.o) == true) goto L10;
        r1 = r1 + 1;
    L10:
        if (r1 != (-1)) goto L17;
        int r2 = getLastTextOptionPos();
        if (r2 < 0) goto L18;
        this.h.add(r2 + 1, this.s);
        M3(r2);
        return;
    L18:
        return;
    L17:
        return;
    L9:
        r1 = -1;
        goto L10
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void F4() {
        this.j.b(this.h.size());
        getMAdapter().notifyDataSetChanged();
    }

    private final void H3(p r2, int r3) {
        this.h.remove(r2);
        notifyItemRemoved(r3);
        D3();
        com.yy.hiyo.plugintools.voter.c.a.d(this.f.c());
    }

    private final String J3(int r9) {
        if (r9 >= 1) goto L6;
        return "00:00";
    L6:
        int r1 = r9 / BuildConfig.VERSION_CODE;
        int r10 = r9 % BuildConfig.VERSION_CODE;
        int r2 = r10 / 60;
        int r11 = r10 % 60;
        if (r1 > 0) goto L9;
        d0 r3 = d0.a;
        String r12 = String.format("0:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r2), Integer.valueOf(r11)}, 2));
    L10:
        Intrinsics.checkNotNullExpressionValue(r12, "format(format, *args)");
        return r12;
    L9:
        d0 r6 = d0.a;
        r12 = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r1), Integer.valueOf(r2), Integer.valueOf(r11)}, 3));
        goto L10
    }

    private final void K3() {
        this.h.clear();
        v r0 = this.m;
        String r1 = x0.k(R.string.tips_voter_entrance_panel_mode_text);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…entrance_panel_mode_text)");
        r0.d(r1);
        this.h.add(this.m);
        this.h.add(this.n);
        if (this.t.isEmpty() == false) goto L5;
        this.t.add(new u("", false, true));
        this.t.add(new u("", false, false));
    L5:
        this.h.addAll(this.t);
        if (this.t.size() >= this.d.e()) goto L8;
        this.h.add(this.s);
    L8:
        this.h.add(this.o);
        if (this.d.f() == false) goto L11;
        this.h.add(this.p);
    L11:
        this.h.add(this.q);
        this.j.b(this.h.size());
        if (this.d.p() == false) goto L15;
        this.d.h();
        return;
    }

    private final void L3() {
        this.h.clear();
        v r0 = this.m;
        String r1 = x0.k(R.string.tips_voter_entrance_panel_mode_people);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…trance_panel_mode_people)");
        r0.d(r1);
        this.h.add(this.m);
        this.h.add(this.n);
        this.h.add(this.r);
        this.h.add(this.o);
        if (this.d.f() == false) goto L5;
        this.h.add(this.p);
    L5:
        this.h.add(this.q);
        this.j.b(this.h.size());
    }

    private final void M3(int r3) {
        this.j.b(this.h.size());
        getMAdapter().notifyItemInserted(r3);
    }

    private final void N3(String r4, Function1<? super String, Unit> r5) {
        Activity r0 = com.yy.weight.extensions.k.n(this);
        if (r0 == null) goto L7;
        Window r1 = r0.getWindow();
        if (r1 == null) goto L7;
        r1.setSoftInputMode(48);
    L7:
        g r2 = new g(this, r5);
        if (this.k != null) goto L10;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        com.yy.hiyo.pk.base.ui.dialog.c r6 = new com.yy.hiyo.pk.base.ui.dialog.c(r3, r2);
        this.k = r6;
        Intrinsics.e(r6);
        r6.H(131072);
        r6.C(50);
    L10:
        com.yy.hiyo.pk.base.ui.dialog.c r7 = this.k;
        if (r7 == null) goto L14;
        r7.z(r2);
        r7.B(r4);
        r7.show();
        return;
    }

    private final void O3(final u r3, final int r4) {
        N3(r3.c(), new VoteCreatorMainView$showTextOptionInput$1(r3, this, r4));
    }

    private final void P3() {
        Iterator r0 = v3(this).iterator();
        final int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if ((((p) r0.next()) instanceof t) == true) goto L10;
        r1 = r1 + 1;
    L10:
        if (r1 < 0) goto L21;
        p r2 = this.h.get(r1);
        if ((r2 instanceof t) == false) goto L14;
        final t r3 = (t) r2;
    L15:
        if (r3 != null) goto L17;
        return;
    L17:
        N3(r3.b(), new VoteCreatorMainView$showThemeInput$1(r3, this, r1));
        return;
    L14:
        r3 = null;
        goto L15
    L21:
        return;
    L9:
        r1 = -1;
        goto L10
    }

    private final int getLastTextOptionPos() {
        Iterator<p> r0 = this.h.iterator();
        int r1 = -1;
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        int r3 = r2 + 1;
        if ((r0.next() instanceof u) == false) goto L8;
        r1 = r2;
    L8:
        r2 = r3;
        goto L4
    L9:
        return r1;
    }

    private final me.drakeet.multitype.f getMAdapter() {
        return (me.drakeet.multitype.f) this.i.getValue();
    }

    private final void notifyItemRemoved(int r3) {
        this.j.b(this.h.size());
        getMAdapter().notifyItemRemoved(r3);
    }

    public static /* synthetic */ void r3(VoteCreatorMainView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(VoteCreatorMainView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P3();
    }

    public static final /* synthetic */ void t3(VoteCreatorMainView r0, int r1) {
        r0.B3(r1);
    }

    public static final /* synthetic */ void u3(VoteCreatorMainView r0, p r1, int r2) {
        r0.H3(r1, r2);
    }

    public static final /* synthetic */ List v3(VoteCreatorMainView r0) {
        return r0.h;
    }

    public static final /* synthetic */ me.drakeet.multitype.f w3(VoteCreatorMainView r0) {
        return r0.getMAdapter();
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.ui.dialog.c y3(VoteCreatorMainView r0) {
        return r0.k;
    }

    public static final /* synthetic */ void z3(VoteCreatorMainView r0, u r1, int r2) {
        r0.O3(r1, r2);
    }

    public final void C3(boolean r3) {
        if (this.l != r3) goto L5;
        return;
    L5:
        this.l = r3;
        if (r3 == false) goto L8;
        K3();
    L15:
        F4();
        return;
    L8:
        this.t.clear();
        Iterator<T> r4 = this.h.iterator();
    L10:
        if (r4.hasNext() == false) goto L14;
        p r0 = (p) r4.next();
        if ((r0 instanceof u) == false) goto L10;
        this.t.add((u) r0);
        goto L10
    L14:
        L3();
        goto L15
    }

    public final void Q3(boolean r6) {
        Iterator r0 = v3(this).iterator();
        int r1 = 0;
        int r2 = 0;
    L3:
        int r4 = -1;
        if (r0.hasNext() == false) goto L9;
        if ((((p) r0.next()) instanceof q) == true) goto L10;
        r2 = r2 + 1;
    L10:
        if (r6 == true) goto L13;
        if (r2 < 0) goto L13;
        this.h.remove(r2);
        notifyItemRemoved(r2);
        return;
    L13:
        if (r6 == false) goto L41;
        if (r2 >= 0) goto L42;
        PanelItemType r7 = PanelItemType.TIMER;
        Iterator r3 = v3(this).iterator();
    L17:
        if (r3.hasNext() == false) goto L29;
        p r5 = (p) r3.next();
        if (r7 == null) goto L26;
        if ((r5 instanceof v) == false) goto L28;
        if (((v) r5).c() != r7) goto L28;
    L27:
        r4 = r1;
    L28:
        r1 = r1 + 1;
        goto L17
    L26:
        if ((r5 instanceof v) == false) goto L28;
    L29:
        if (r4 <= 0) goto L43;
        int r8 = r4 + 1;
        this.h.add(r8, this.p);
        M3(r8);
        return;
    L43:
        return;
    L42:
        return;
    L41:
        return;
    L9:
        r2 = -1;
        goto L10
    }

    public final void R3(int r4) {
        Iterator r0 = v3(this).iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if ((((p) r0.next()) instanceof r) == true) goto L10;
        r1 = r1 + 1;
    L10:
        if (r1 < 0) goto L22;
        p r2 = this.h.get(r1);
        if ((r2 instanceof r) == false) goto L14;
        r r3 = (r) r2;
    L15:
        if (r3 == null) goto L18;
        r3.b(r4);
    L18:
        getMAdapter().notifyItemChanged(r1);
        return;
    L14:
        r3 = null;
        goto L15
    L22:
        return;
    L9:
        r1 = -1;
        goto L10
    }

    public final void S3(int r6) {
        PanelItemType r0 = PanelItemType.TIMER;
        Iterator r1 = v3(this).iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L16;
        p r3 = (p) r1.next();
        if (r0 == null) goto L13;
        if ((r3 instanceof v) == false) goto L15;
        if (((v) r3).c() != r0) goto L15;
    L17:
        if (r2 < 0) goto L33;
        p r4 = this.h.get(r2);
        if ((r4 instanceof v) == false) goto L21;
        v r5 = (v) r4;
    L22:
        if (r5 == null) goto L25;
        r5.d(J3(r6));
    L25:
        getMAdapter().notifyItemChanged(r2);
        return;
    L21:
        r5 = null;
        goto L22
    L33:
        return;
    L15:
        r2 = r2 + 1;
        goto L4
    L13:
        if ((r3 instanceof v) == false) goto L15;
    L16:
        r2 = -1;
        goto L17
    }

    public final void T3(@NotNull EVoteStatWay r6) {
        Intrinsics.checkNotNullParameter(r6, "type");
        PanelItemType r0 = PanelItemType.TYPE;
        Iterator r1 = v3(this).iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L16;
        p r3 = (p) r1.next();
        if (r0 == null) goto L13;
        if ((r3 instanceof v) == false) goto L15;
        if (((v) r3).c() != r0) goto L15;
    L17:
        if (r2 < 0) goto L40;
        p r4 = this.h.get(r2);
        if ((r4 instanceof v) == false) goto L21;
        v r5 = (v) r4;
    L22:
        if (r5 == null) goto L32;
        int r7 = f.a[r6.ordinal()];
        if (r7 != 1) goto L27;
        String r8 = x0.k(R.string.tips_voter_entrance_panel_type_free);
        String r9 = "{\n                    Re…e_free)\n                }";
    L31:
        Intrinsics.checkNotNullExpressionValue(r8, r9);
        r5.d(r8);
        goto L32
    L27:
        if (r7 == 2) goto L29;
        r8 = x0.k(R.string.tips_voter_entrance_panel_type_gift);
        r9 = "{\n                    Re…e_gift)\n                }";
        goto L31
    L29:
        r8 = x0.k(R.string.tips_voter_entrance_panel_type_diamond);
        r9 = "{\n                    Re…iamond)\n                }";
    L32:
        getMAdapter().notifyItemChanged(r2);
        return;
    L21:
        r5 = null;
        goto L22
    L40:
        return;
    L15:
        r2 = r2 + 1;
        goto L4
    L13:
        if ((r3 instanceof v) == false) goto L15;
    L16:
        r2 = -1;
        goto L17
    }

    @NotNull
    public final com.yy.hiyo.plugintools.voter.ui.creator.b getCallback() {
        return this.d;
    }

    @NotNull
    public final List<String> getTextOptionsList() {
        List<p> r0 = this.h;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof u) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        ArrayList r4 = new ArrayList(kotlin.collections.r.w(r1, 10));
        Iterator r5 = r1.iterator();
    L10:
        if (r5.hasNext() == false) goto L12;
        r4.add(((u) r5.next()).c());
        goto L10
    L12:
        return r4;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
