package com.yy.hiyo.plugintools.voter.ui.creator;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.plugintools.databinding.y;
import com.yy.hiyo.plugintools.voter.data.VoterData;
import com.yy.hiyo.plugintools.voter.ui.creator.vh.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class VoteCreatorSelectUserView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.plugintools.voter.ui.creator.b d;

    @NotNull
    private final y f;

    @NotNull
    private final List<s> g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;
    private final boolean j;

    @NotNull
    private final List<Long> k;

    @NotNull
    private List<Long> l;
    private boolean m;

    public static final class a implements com.yy.hiyo.plugintools.voter.ui.creator.vh.b {
        final /* synthetic */ VoteCreatorSelectUserView a;

        a(VoteCreatorSelectUserView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.vh.b
        public void a(@NotNull s r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r3, "user");
            long r0 = r3.b().a().uid;
            List r5 = VoteCreatorSelectUserView.K3(this.a);
            if (r4 == false) goto L8;
            if (r5.contains(Long.valueOf(r0)) == true) goto L10;
            VoteCreatorSelectUserView.K3(this.a).add(Long.valueOf(r0));
        L10:
            VoteCreatorSelectUserView.N3(this.a);
            return;
        L8:
            if (r5.contains(Long.valueOf(r0)) == false) goto L10;
            VoteCreatorSelectUserView.K3(this.a).remove(Long.valueOf(r0));
            goto L10
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.vh.b
        public boolean b(long r2) {
            return VoteCreatorSelectUserView.K3(this.a).contains(Long.valueOf(r2));
        }
    }

    @SourceDebugExtension
    public static final class b implements t {
        final /* synthetic */ List<m1> a;
        final /* synthetic */ Function1<List<s>, Unit> b;
        final /* synthetic */ VoteCreatorSelectUserView c;

        /* JADX WARN: Multi-variable type inference failed */
        b(List<? extends m1> r1, Function1<? super List<s>, Unit> r2, VoteCreatorSelectUserView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            this.b.invoke(null);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r14) {
            Intrinsics.checkNotNullParameter(r14, "userInfo");
            if ((!r14.isEmpty()) == false) goto L21;
            ArrayList r0 = new ArrayList();
            List<m1> r3 = this.a;
            VoteCreatorSelectUserView r4 = this.c;
            Iterator<T> r5 = r3.iterator();
        L6:
            if (r5.hasNext() == false) goto L20;
            m1 r6 = (m1) r5.next();
            Iterator<T> r7 = r14.iterator();
        L9:
            if (r7.hasNext() == false) goto L16;
            Object r8 = r7.next();
            if (((UserInfoKS) r8).uid != r6.b) goto L13;
            boolean r9 = true;
        L14:
            if (r9 == false) goto L9;
        L17:
            UserInfoKS r10 = (UserInfoKS) r8;
            if (r10 == null) goto L6;
            r0.add(new s(new com.yy.hiyo.plugintools.voter.data.a(r10, null, 2, null), VoteCreatorSelectUserView.M3(r4), r6.a));
            goto L6
        L13:
            r9 = false;
            goto L14
        L16:
            r8 = null;
            goto L17
        L20:
            this.b.invoke(r0);
            return;
        L21:
            this.b.invoke(null);
        }
    }

    @JvmOverloads
    public VoteCreatorSelectUserView(@NotNull Context r7, @NotNull com.yy.hiyo.plugintools.voter.ui.creator.b r8, @NotNull final com.yy.hiyo.plugintools.voter.ui.creator.a r9, @Nullable AttributeSet r10) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "callback");
        Intrinsics.checkNotNullParameter(r9, "panelCallback");
        super(r7, r10);
        this.d = r8;
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r12 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        y r13 = y.b(r12, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(this, Lay…ctPeopleBinding::inflate)");
        this.f = r13;
        this.g = new ArrayList();
        this.h = kotlin.k.b(new VoteCreatorSelectUserView$adapter$2(this));
        this.i = kotlin.k.b(new VoteCreatorSelectUserView$mBinder$2(this));
        this.j = this.d.a();
        this.k = new ArrayList();
        this.l = new ArrayList();
        setBackgroundResource(R.drawable.bg_1e2027_10_top);
        setClickable(true);
        com.yy.weight.extensions.k.k(r13.b, 0, new AnonymousClass1(this), 1, null);
        r13.l.R(new i(this));
        r13.l.T(new j(this));
        com.yy.weight.extensions.k.k(r13.g, 0, new AnonymousClass4(this, r9), 1, null);
        r13.i.setOnClickListener(new k(this, r9));
        r13.h.setOnClickListener(new l(this));
        com.yy.weight.extensions.k.k(r13.f, 0, new AnonymousClass7(this), 1, null);
        getAdapter().w(s.class, com.yy.hiyo.plugintools.voter.ui.creator.vh.n.a.e(new a(this)));
        r13.k.setAdapter(getAdapter());
        getMBinder().a();
        getMBinder().d(this.d.b());
        if (this.d.a() == false) goto L10;
        YYImageView r14 = r13.i;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.searchSelectMicUserIv");
        com.yy.weight.extensions.k.E(r14);
        YYTextView r15 = r13.h;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.searchSelectMicTipsTv");
        com.yy.weight.extensions.k.E(r15);
        return;
    L10:
        YYImageView r16 = r13.i;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.searchSelectMicUserIv");
        com.yy.weight.extensions.k.Y(r16);
        YYTextView r17 = r13.h;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.searchSelectMicTipsTv");
        com.yy.weight.extensions.k.Y(r17);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r18 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r18, "from(context)");
        r13 = y.b(r18, this);
        goto L7
    }

    public /* synthetic */ VoteCreatorSelectUserView(Context r1, com.yy.hiyo.plugintools.voter.ui.creator.b r2, com.yy.hiyo.plugintools.voter.ui.creator.a r3, AttributeSet r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        this(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void B3(VoteCreatorSelectUserView r0, List r1) {
        r0.P3(r1);
    }

    public static final /* synthetic */ me.drakeet.multitype.f C3(VoteCreatorSelectUserView r0) {
        return r0.getAdapter();
    }

    public static final /* synthetic */ y D3(VoteCreatorSelectUserView r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.voter.ui.creator.b H3(VoteCreatorSelectUserView r0) {
        return r0.d;
    }

    public static final /* synthetic */ List J3(VoteCreatorSelectUserView r0) {
        return r0.g;
    }

    public static final /* synthetic */ List K3(VoteCreatorSelectUserView r0) {
        return r0.k;
    }

    public static final /* synthetic */ void L3(VoteCreatorSelectUserView r0) {
        r0.S3();
    }

    public static final /* synthetic */ boolean M3(VoteCreatorSelectUserView r0) {
        return r0.j;
    }

    public static final /* synthetic */ void N3(VoteCreatorSelectUserView r0) {
        r0.Y3();
    }

    private final void P3(List<s> r9) {
        Iterator<T> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L18;
        s r0 = (s) r10.next();
        Iterator<T> r1 = this.g.iterator();
    L7:
        if (r1.hasNext() == false) goto L14;
        Object r2 = r1.next();
        if (((s) r2).b().a().uid != r0.b().a().uid) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L7;
    L16:
        if (((s) r2) != null) goto L4;
        this.g.add(r0);
        goto L4
    L11:
        r3 = false;
        goto L12
    L14:
        r2 = null;
        goto L16
    }

    private final void R3(List<? extends m1> r5, Function1<? super List<s>, Unit> r6) {
        if (r5.isEmpty() == false) goto L6;
        r6.invoke(null);
        return;
    L6:
        ArrayList r0 = new ArrayList(r.w(r5, 10));
        Iterator<T> r1 = r5.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r0.add(Long.valueOf(((m1) r1.next()).b));
        goto L8
    L10:
        ((g0) ServiceManagerProxy.c().U(g0.class)).O6(r0, new b(r5, r6, this));
    }

    private final void S3() {
        this.f.l.r();
        this.f.l.w();
    }

    public static /* synthetic */ void V3(VoteCreatorSelectUserView r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.T3(r1);
    }

    private final void W3() {
        Iterator<T> r0 = this.l.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        long r1 = ((Number) r0.next()).longValue();
        if (this.k.contains(Long.valueOf(r1)) == false) goto L4;
        this.k.remove(Long.valueOf(r1));
        goto L4
    L8:
        this.l.clear();
        this.d.m(this.k);
    }

    private final void Y3() {
        if (this.k.isEmpty() == false) goto L5;
        YYTextView r0 = this.f.g;
        String r1 = x0.k(R.string.btn_ok);
    L6:
        r0.setText(r1);
        return;
    L5:
        r0 = this.f.g;
        r1 = x0.l(R.string.tips_voter_entrance_panel_number_ok, new Object[]{Integer.valueOf(this.k.size())});
        goto L6
    }

    private final me.drakeet.multitype.f getAdapter() {
        return (me.drakeet.multitype.f) this.h.getValue();
    }

    private final com.yy.base.event.kvo.helper.a getMBinder() {
        return (com.yy.base.event.kvo.helper.a) this.i.getValue();
    }

    public static /* synthetic */ void r3(VoteCreatorSelectUserView r0, com.yy.hiyo.plugintools.voter.ui.creator.a r1, View r2) {
        y3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(VoteCreatorSelectUserView r0, com.scwang.smartrefresh.layout.api.i r1) {
        w3(r0, r1);
    }

    private final void setSelectedAll(boolean r11) {
        YYImageView r0 = this.f.i;
        if (r11 == false) goto L5;
        int r1 = R.drawable.button_selected;
    L6:
        r0.setImageResource(r1);
        Iterator<T> r2 = this.d.d().iterator();
    L8:
        if (r2.hasNext() == false) goto L31;
        m1 r3 = (m1) r2.next();
        if (r11 == true) goto L12;
    L14:
        if (r11 == false) goto L16;
    L18:
        Iterator<s> r4 = this.g.iterator();
        int r5 = 0;
    L20:
        if (r4.hasNext() == false) goto L28;
        if (r4.next().b().a().uid != r3.b) goto L24;
        boolean r6 = true;
    L25:
        if (r6 == true) goto L29;
        r5 = r5 + 1;
    L29:
        if (r5 < 0) goto L8;
        getAdapter().notifyItemChanged(r5);
        goto L8
    L24:
        r6 = false;
        goto L25
    L28:
        r5 = -1;
        goto L29
    L16:
        if (this.k.contains(Long.valueOf(r3.b)) == false) goto L18;
        this.k.remove(Long.valueOf(r3.b));
        goto L18
    L12:
        if (this.k.contains(Long.valueOf(r3.b)) == true) goto L14;
        this.k.add(Long.valueOf(r3.b));
        goto L18
    L31:
        Y3();
        return;
    L5:
        r1 = R.drawable.icon_vote_un_select;
        goto L6
    }

    public static /* synthetic */ void t3(VoteCreatorSelectUserView r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void u3(VoteCreatorSelectUserView r0, com.scwang.smartrefresh.layout.api.i r1) {
        v3(r0, r1);
    }

    private static final void v3(VoteCreatorSelectUserView r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.T3(false);
    }

    private static final void w3(VoteCreatorSelectUserView r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        V3(r2, false, 1, null);
    }

    private static final void y3(VoteCreatorSelectUserView r0, com.yy.hiyo.plugintools.voter.ui.creator.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$panelCallback");
        boolean r3 = !r0.m;
        r0.m = r3;
        r0.setSelectedAll(r3);
        com.yy.hiyo.plugintools.voter.c.a.i(r1.c());
    }

    private static final void z3(VoteCreatorSelectUserView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.i.performClick();
    }

    public final void O3(@NotNull s r10) {
        Intrinsics.checkNotNullParameter(r10, "newUser");
        long r0 = r10.b().a().uid;
        if (this.k.contains(Long.valueOf(r0)) == true) goto L5;
        this.k.add(Long.valueOf(r0));
    L5:
        Iterator<T> r1 = this.g.iterator();
    L6:
        int r2 = 0;
        if (r1.hasNext() == false) goto L14;
        Object r3 = r1.next();
        if (((s) r3).b().a().uid != r10.b().a().uid) goto L11;
        boolean r4 = true;
    L12:
        if (r4 == false) goto L6;
    L16:
        if (((s) r3) != null) goto L18;
        this.g.add(r10);
        getAdapter().notifyItemInserted(this.g.size() - 1);
    L27:
        Y3();
        return;
    L18:
        int r5 = -1;
        Iterator<s> r6 = this.g.iterator();
    L20:
        if (r6.hasNext() == false) goto L25;
        if (r6.next().b().a().uid == r10.b().a().uid) goto L23;
        r2 = r2 + 1;
        goto L20
    L23:
        r5 = r2;
    L25:
        if (r5 < 0) goto L27;
        getAdapter().notifyItemChanged(r5);
        goto L27
    L11:
        r4 = false;
        goto L12
    L14:
        r3 = null;
        goto L16
    }

    @NotNull
    public final List<s> Q3(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "vid");
        List<s> r0 = this.g;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if (kotlin.text.h.U(String.valueOf(((s) r3).b().a().vid), r8, false, 2, null) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        return r1;
    }

    public final void T3(boolean r3) {
        if (com.yy.base.utils.network.g.N(getContext()) == true) goto L7;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        this.f.l.r();
        return;
    L7:
        if (r3 == false) goto L9;
        this.f.l.K(true);
    L9:
        this.d.j(r3);
        if (r3 == true) goto L12;
        return;
    L12:
        if ((!this.l.isEmpty()) == false) goto L16;
        W3();
        Y3();
        return;
    }

    public final void X3(long r3, boolean r5) {
        if (this.k.contains(Long.valueOf(r3)) == false) goto L13;
        if (r5 == false) goto L6;
    L8:
        if (r5 == true) goto L10;
        return;
    L10:
        if (this.l.contains(Long.valueOf(r3)) == false) goto L16;
        this.l.remove(Long.valueOf(r3));
        return;
    L16:
        return;
    L6:
        if (this.l.contains(Long.valueOf(r3)) == true) goto L8;
        this.l.add(Long.valueOf(r3));
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "key_online_users", sourceClass = VoterData.class)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void onOnLinePageChanged(@NotNull com.yy.base.event.kvo.b r10) {
        Intrinsics.checkNotNullParameter(r10, "eventIntent");
        com.yy.hiyo.plugintools.voter.data.b r11 = (com.yy.hiyo.plugintools.voter.data.b) r10.o();
        if (r11 == null) goto L18;
        List<com.yy.hiyo.plugintools.voter.data.a> r0 = r11.b();
        final ArrayList r1 = new ArrayList(r.w(r0, 10));
        Iterator<T> r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L9;
        r1.add(new s((com.yy.hiyo.plugintools.voter.data.a) r2.next(), this.d.a(), 0, 4, null));
        goto L6
    L9:
        if (r11.d() == false) goto L11;
        R3(this.d.d(), new VoteCreatorSelectUserView$onOnLinePageChanged$1$1(this, r1));
    L15:
        this.f.l.K(r11.a());
        return;
    L11:
        int r3 = this.g.size();
        if ((!r1.isEmpty()) == false) goto L14;
        P3(r1);
        getAdapter().notifyItemRangeChanged(r3, r1.size());
    L14:
        S3();
        goto L15
    }

    public final void setCurrentSelectedUser(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.k.clear();
        this.k.addAll(r2);
        this.m = false;
        this.f.i.setImageResource(R.drawable.icon_vote_un_select);
        Y3();
    }
}
