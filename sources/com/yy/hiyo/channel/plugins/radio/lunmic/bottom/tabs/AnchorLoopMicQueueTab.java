package com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.radio.lunmic.utils.LoopMicReportTrack;
import com.yy.weight.FlowLayout;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AnchorLoopMicQueueTab extends YYConstraintLayout {

    @NotNull
    private final YYTextView A;

    @NotNull
    private final List<com.yy.hiyo.channel.plugins.radio.lunmic.data.c> B;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.lunmic.data.c C;

    @Nullable
    private me.drakeet.multitype.f D;
    private boolean E;

    @NotNull
    private List<Long> F;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h G;

    @Nullable
    private androidx.recyclerview.widget.l H;

    @NotNull
    private final Context d;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final View h;

    @NotNull
    private final View i;

    @NotNull
    private final YYImageView j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final RoundImageView l;

    @NotNull
    private final YYTextView m;

    @NotNull
    private final YYImageView n;

    @NotNull
    private final YYLinearLayout o;

    @NotNull
    private final YYTextView p;

    @NotNull
    private final FlowLayout q;

    @NotNull
    private final YYImageView r;

    @NotNull
    private final YYTextView s;

    @NotNull
    private final View t;

    @NotNull
    private final YYRecyclerView u;

    @NotNull
    private final View v;

    @NotNull
    private final View w;

    @NotNull
    private final View x;

    @NotNull
    private final View y;

    @NotNull
    private final YYTextView z;

    public static final class a extends androidx.recyclerview.widget.l.h {
        final /* synthetic */ AnchorLoopMicQueueTab c;
        final /* synthetic */ Function0<Unit> d;

        a(AnchorLoopMicQueueTab r1, Function0<Unit> r2) {
            this.c = r1;
            this.d = r2;
            super(3, 0);
        }

        @Override // androidx.recyclerview.widget.l.e
        public boolean onMove(@NotNull RecyclerView r5, @NotNull RecyclerView.a0 r6, @NotNull RecyclerView.a0 r7) {
            Intrinsics.checkNotNullParameter(r5, "recyclerView");
            Intrinsics.checkNotNullParameter(r6, "viewHolder");
            Intrinsics.checkNotNullParameter(r7, "target");
            if (AnchorLoopMicQueueTab.O3(this.c) == false) goto L24;
            int r8 = r6.getAdapterPosition();
            int r9 = r7.getAdapterPosition();
            if (AnchorLoopMicQueueTab.M3(this.c).size() > 2) goto L7;
        L9:
            if (r8 >= r9) goto L13;
            int r10 = r8;
        L11:
            if (r10 >= r9) goto L19;
            int r1 = r10 + 1;
            Collections.swap(AnchorLoopMicQueueTab.M3(this.c), r10, r1);
            r10 = r1;
        L19:
            me.drakeet.multitype.f r11 = AnchorLoopMicQueueTab.K3(this.c);
            if (r11 == null) goto L22;
            r11.notifyItemMoved(r8, r9);
        L22:
            this.d.invoke();
            return true;
        L13:
            int r12 = r9 + 1;
            if (r12 > r8) goto L19;
            int r0 = r8;
        L16:
            Collections.swap(AnchorLoopMicQueueTab.M3(this.c), r0, r0 - 1);
            if (r0 == r12) goto L19;
            r0 = r0 - 1;
            goto L16
        L7:
            if (r9 != (AnchorLoopMicQueueTab.M3(this.c).size() - 1)) goto L9;
            return false;
        L24:
            return false;
        }

        @Override // androidx.recyclerview.widget.l.e
        public void onSwiped(@NotNull RecyclerView.a0 r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "viewHolder");
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ Function0<Unit> a;

        b(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.a.invoke();
        }
    }

    public AnchorLoopMicQueueTab(@NotNull Context r8, @NotNull com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e r9) {
        Intrinsics.checkNotNullParameter(r8, "mContext");
        Intrinsics.checkNotNullParameter(r9, "presenter");
        super(r8);
        this.d = r8;
        this.f = r9;
        this.B = new ArrayList();
        this.F = new ArrayList();
        View.inflate(r8, R.layout.layout_loop_mic_item_queue_tab, this);
        this.G = new com.yy.framework.core.ui.dialog.frame.h(r8);
        View r10 = findViewById(R.id.loopMicQueueRv);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.loopMicQueueRv)");
        this.u = (YYRecyclerView) r10;
        View r11 = findViewById(R.id.loopMicQueueEmptyV);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.loopMicQueueEmptyV)");
        this.g = (YYTextView) r11;
        View r12 = findViewById(R.id.loopMicTopTitleTv);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.loopMicTopTitleTv)");
        this.h = r12;
        View r0 = findViewById(R.id.loopMicTopLy);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.loopMicTopLy)");
        this.i = r0;
        View r1 = findViewById(R.id.headerLogoIv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.headerLogoIv)");
        YYImageView r2 = (YYImageView) r1;
        this.j = r2;
        View r3 = findViewById(R.id.headerLogoTv);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.headerLogoTv)");
        YYTextView r4 = (YYTextView) r3;
        this.k = r4;
        View r5 = findViewById(R.id.headerIcon);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.headerIcon)");
        this.l = (RoundImageView) r5;
        View r6 = findViewById(R.id.nickname);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.nickname)");
        this.m = (YYTextView) r6;
        View r7 = findViewById(R.id.ageTv);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.ageTv)");
        this.p = (YYTextView) r7;
        View r13 = findViewById(R.id.genderIv);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.genderIv)");
        this.n = (YYImageView) r13;
        View r14 = findViewById(R.id.genderAndAgeLy);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.genderAndAgeLy)");
        this.o = (YYLinearLayout) r14;
        View r15 = findViewById(R.id.medalsFlowLayout);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.medalsFlowLayout)");
        this.q = (FlowLayout) r15;
        View r16 = findViewById(R.id.iconOperationIv);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.iconOperationIv)");
        YYImageView r17 = (YYImageView) r16;
        this.r = r17;
        View r18 = findViewById(R.id.loopMicSecondTitleTv);
        Intrinsics.checkNotNullExpressionValue(r18, "findViewById(R.id.loopMicSecondTitleTv)");
        this.s = (YYTextView) r18;
        View r19 = findViewById(R.id.loopMicEditTv);
        Intrinsics.checkNotNullExpressionValue(r19, "findViewById(R.id.loopMicEditTv)");
        YYTextView r20 = (YYTextView) r19;
        this.A = r20;
        View r21 = findViewById(R.id.micOperationIv);
        Intrinsics.checkNotNullExpressionValue(r21, "findViewById(R.id.micOperationIv)");
        this.y = r21;
        View r22 = findViewById(R.id.micOperationTv);
        Intrinsics.checkNotNullExpressionValue(r22, "findViewById(R.id.micOperationTv)");
        this.z = (YYTextView) r22;
        View r23 = findViewById(R.id.loopMicSecondTitleLy);
        Intrinsics.checkNotNullExpressionValue(r23, "findViewById(R.id.loopMicSecondTitleLy)");
        this.t = r23;
        com.yy.weight.extensions.k.Y(r2);
        com.yy.weight.extensions.k.E(r4);
        if (r9.e0() == false) goto L5;
        com.yy.weight.extensions.k.Y(r17);
        com.yy.weight.extensions.k.Y(r20);
    L6:
        com.yy.weight.extensions.k.E(r12);
        com.yy.weight.extensions.k.E(r0);
        View r24 = findViewById(R.id.tryPlayBtn);
        Intrinsics.checkNotNullExpressionValue(r24, "findViewById(R.id.tryPlayBtn)");
        this.w = r24;
        View r25 = findViewById(R.id.quitQueueBtn);
        Intrinsics.checkNotNullExpressionValue(r25, "findViewById(R.id.quitQueueBtn)");
        this.v = r25;
        View r26 = findViewById(R.id.micOperationBtn);
        Intrinsics.checkNotNullExpressionValue(r26, "findViewById(R.id.micOperationBtn)");
        this.x = r26;
        r25.setOnClickListener(new e(this));
        r24.setOnClickListener(new f(this));
        r26.setOnClickListener(new g(this));
        r20.setOnClickListener(new h(this));
        r17.setOnClickListener(new i(this));
        r9.e8().j(r9.getLifeCycleOwner(), new j(this));
        r9.V6().j(r9.getLifeCycleOwner(), new k(this));
        return;
    L5:
        com.yy.weight.extensions.k.E(r17);
        com.yy.weight.extensions.k.E(r20);
        goto L6
    }

    private static final void B3(final AnchorLoopMicQueueTab r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r5 = x0.k(R.string.radio_room_loop_mic_tips_quit);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.radio_room_loop_mic_tips_quit)");
        String r0 = x0.k(R.string.radio_room_loop_mic_tips_quit_ok);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.radio…om_loop_mic_tips_quit_ok)");
        String r1 = x0.k(R.string.cancel);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.cancel)");
        r3.V3(r5, r0, r1, new AnchorLoopMicQueueTab$1$1(r3));
    }

    private static final void C3(AnchorLoopMicQueueTab r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.K9();
    }

    private static final void D3(AnchorLoopMicQueueTab r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Integer r3 = r1.f.e8().f();
        if (r3 != null) goto L6;
    L8:
        r1.f.E2();
        return;
    L6:
        if (r3.intValue() != 3) goto L8;
        r1.f.stopLive();
    }

    private static final void H3(AnchorLoopMicQueueTab r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = !r1.E;
        r1.a4(r3);
        if (r3 == false) goto L5;
        return;
    L5:
        if ((!r1.F.isEmpty()) == false) goto L9;
        r1.f.f5(r1.F);
        r1.F.clear();
        return;
    }

    private static final void J3(final AnchorLoopMicQueueTab r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        final com.yy.hiyo.channel.plugins.radio.lunmic.data.c r6 = r4.C;
        if (r6 == null) goto L6;
        String r0 = x0.k(R.string.radio_room_loop_mic_tips_remove);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.radio…oom_loop_mic_tips_remove)");
        String r1 = x0.k(R.string.ok);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.ok)");
        String r2 = x0.k(R.string.cancel);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.cancel)");
        r4.V3(r0, r1, r2, new AnchorLoopMicQueueTab$5$1$1(r4, r6));
        return;
    }

    public static final /* synthetic */ me.drakeet.multitype.f K3(AnchorLoopMicQueueTab r0) {
        return r0.D;
    }

    public static final /* synthetic */ List L3(AnchorLoopMicQueueTab r0) {
        return r0.F;
    }

    public static final /* synthetic */ List M3(AnchorLoopMicQueueTab r0) {
        return r0.B;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.bottom.e N3(AnchorLoopMicQueueTab r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean O3(AnchorLoopMicQueueTab r0) {
        return r0.E;
    }

    public static final /* synthetic */ void P3(AnchorLoopMicQueueTab r0, String r1, String r2, String r3, Function0 r4) {
        r0.V3(r1, r2, r3, r4);
    }

    private final void Q3(Function0<Unit> r4) {
        if (this.f.e0() == true) goto L5;
        return;
    L5:
        this.H = new androidx.recyclerview.widget.l(new a(this, r4));
        LinearLayoutManager r5 = new LinearLayoutManager(this.d, 1, false);
        this.u.setLayoutManager(r5);
    }

    private static final void R3(AnchorLoopMicQueueTab r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.Y3(r2.intValue());
    }

    private static final void S3(AnchorLoopMicQueueTab r1, com.yy.hiyo.channel.plugins.radio.lunmic.data.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2.a() != null) goto L13;
        List<com.yy.hiyo.channel.plugins.radio.lunmic.data.c> r0 = r2.b();
        if (r0 != null) goto L7;
    L10:
        boolean r3 = true;
    L11:
        if (r3 == false) goto L13;
        r1.T3();
        return;
    L7:
        if (r0.isEmpty() == true) goto L10;
        r3 = false;
    L13:
        com.yy.weight.extensions.k.E(r1.g);
        r1.c4(r2.b());
        r1.X3(r2.a());
    }

    private final void T3() {
        com.yy.weight.extensions.k.Y(this.y);
        com.yy.weight.extensions.k.Y(this.g);
        com.yy.weight.extensions.k.Y(this.x);
        com.yy.weight.extensions.k.E(this.h);
        com.yy.weight.extensions.k.E(this.i);
        com.yy.weight.extensions.k.E(this.t);
        com.yy.weight.extensions.k.E(this.u);
    }

    private final void V3(String r8, String r9, String r10, Function0<Unit> r11) {
        f0 r6 = new f0(r8, r9, r10, true, new b(r11));
        this.G.x(r6);
    }

    private final void W3() {
        Iterator<T> r0 = this.B.iterator();
        int r1 = -1;
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L16;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        Long r5 = ((com.yy.hiyo.channel.plugins.radio.lunmic.data.c) r3).b().uid;
        long r6 = com.yy.appbase.account.b.n();
        if (r5 == null) goto L14;
        if (r5.longValue() != r6) goto L14;
        r1 = r2;
    L14:
        r2 = r4;
        goto L4
    L16:
        if (this.B.size() > 2) goto L18;
    L20:
        if (r1 >= 0) goto L22;
        return;
    L22:
        if (r1 >= this.B.size()) goto L30;
        this.u.scrollToPosition(r1);
        return;
    L30:
        return;
    L18:
        if (r1 >= this.B.size()) goto L20;
        r1 = r1 + 1;
        goto L20
    }

    private final void X3(com.yy.hiyo.channel.plugins.radio.lunmic.data.c r6) {
        this.C = r6;
        if (r6 != null) goto L6;
        com.yy.weight.extensions.k.E(this.h);
        com.yy.weight.extensions.k.E(this.i);
        return;
    L6:
        com.yy.weight.extensions.k.Y(this.h);
        com.yy.weight.extensions.k.Y(this.i);
        com.yy.base.imageloader.g.Q(this.l, r6.b().avatar);
        this.m.setText(r6.b().nick);
        Long r0 = r6.b().sex;
        if (r0 != null) goto L10;
    L12:
        this.n.setImageResource(R.drawable.icon_round_male);
        YYLinearLayout r1 = this.o;
        int r2 = R.drawable.bg_channel_online_age_and_sex_male;
    L13:
        r1.setBackgroundResource(r2);
        int r3 = com.yy.base.utils.m.e(r6.b().birthday);
        this.p.setText(String.valueOf(r3));
        com.yy.hiyo.channel.plugins.radio.lunmic.bottom.d.a.c(r6, this.q);
        return;
    L10:
        if (r0.longValue() != 0) goto L12;
        this.n.setImageResource(R.drawable.icon_round_female);
        r1 = this.o;
        r2 = R.drawable.bg_channel_online_age_and_sex_female;
        goto L13
    }

    private final void Y3(int r2) {
        if (r2 != 1) goto L5;
        com.yy.weight.extensions.k.E(this.v);
        com.yy.weight.extensions.k.E(this.w);
        com.yy.weight.extensions.k.Y(this.x);
        com.yy.weight.extensions.k.Y(this.y);
        YYTextView r3 = this.z;
        int r0 = R.string.radio_room_loop_mic_queue_join;
    L13:
        r3.setText(x0.k(r0));
        return;
    L5:
        if (r2 != 2) goto L7;
        com.yy.weight.extensions.k.Y(this.v);
        com.yy.weight.extensions.k.Y(this.w);
    L11:
        com.yy.weight.extensions.k.E(this.x);
        return;
    L7:
        if (r2 == 3) goto L9;
        com.yy.weight.extensions.k.E(this.v);
        com.yy.weight.extensions.k.E(this.w);
        goto L11
    L9:
        com.yy.weight.extensions.k.E(this.v);
        com.yy.weight.extensions.k.E(this.w);
        com.yy.weight.extensions.k.Y(this.x);
        com.yy.weight.extensions.k.E(this.y);
        r3 = this.z;
        r0 = R.string.radio_room_loop_mic_cancel_live;
        goto L13
    }

    private final void a4(boolean r4) {
        YYTextView r0 = this.A;
        if (r4 == false) goto L15;
        r0.setText(x0.k(R.string.radio_room_loop_mic_sorting));
        com.yy.weight.extensions.k.E(this.r);
        Iterator<T> r1 = this.B.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        ((com.yy.hiyo.channel.plugins.radio.lunmic.data.c) r1.next()).e(true);
        goto L6
    L8:
        me.drakeet.multitype.f r2 = this.D;
        if (r2 == null) goto L11;
        r2.notifyDataSetChanged();
    L11:
        LoopMicReportTrack.a.D(this.f.getChannel());
        androidx.recyclerview.widget.l r3 = this.H;
        if (r3 == null) goto L29;
        YYRecyclerView r5 = this.u;
    L14:
        r3.d(r5);
    L29:
        this.E = r4;
        return;
    L15:
        r0.setText(x0.k(R.string.radio_room_loop_mic_sort));
        if (this.f.e0() == false) goto L18;
        com.yy.weight.extensions.k.Y(this.r);
    L19:
        Iterator<T> r6 = this.B.iterator();
    L21:
        if (r6.hasNext() == false) goto L23;
        ((com.yy.hiyo.channel.plugins.radio.lunmic.data.c) r6.next()).e(false);
        goto L21
    L23:
        me.drakeet.multitype.f r7 = this.D;
        if (r7 == null) goto L26;
        r7.notifyDataSetChanged();
    L26:
        LoopMicReportTrack.a.E(this.f.getChannel());
        r3 = this.H;
        if (r3 == null) goto L29;
        r5 = null;
        goto L14
    L18:
        com.yy.weight.extensions.k.E(this.r);
        goto L19
    }

    private final void c4(List<com.yy.hiyo.channel.plugins.radio.lunmic.data.c> r7) {
        this.B.clear();
        if (r7 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L14;
        com.yy.weight.extensions.k.E(this.t);
        com.yy.weight.extensions.k.E(this.u);
        me.drakeet.multitype.f r8 = this.D;
        if (r8 == null) goto L25;
        r8.notifyDataSetChanged();
        return;
    L25:
        return;
    L14:
        com.yy.weight.extensions.k.Y(this.t);
        com.yy.weight.extensions.k.Y(this.u);
        this.s.setText(p1.o(x0.k(R.string.radio_room_loop_mic_queue_anchor), new Object[]{Integer.valueOf(r7.size())}));
        this.B.addAll(r7);
        if (r7.size() <= 2) goto L18;
        List<com.yy.hiyo.channel.plugins.radio.lunmic.data.c> r9 = this.B;
        UserInfo r4 = new UserInfo.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r4, "Builder().build()");
        r9.add(new com.yy.hiyo.channel.plugins.radio.lunmic.data.c(r4, null, false, false));
    L18:
        if (this.D != null) goto L20;
        me.drakeet.multitype.f r10 = new me.drakeet.multitype.f(this.B);
        this.D = r10;
        Intrinsics.e(r10);
        r10.v(com.yy.hiyo.channel.plugins.radio.lunmic.data.c.class).c(new me.drakeet.multitype.d[]{o.d.a(this.f.e0(), new AnchorLoopMicQueueTab$updateWaitingAnchorList$1(this)), p.b.a()}).a(new l());
        this.u.setAdapter(this.D);
        Q3(new AnchorLoopMicQueueTab$updateWaitingAnchorList$3(this));
    L20:
        me.drakeet.multitype.f r11 = this.D;
        if (r11 == null) goto L23;
        r11.notifyDataSetChanged();
    L23:
        W3();
        return;
    L5:
        if (r7.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    private static final int d4(int r0, com.yy.hiyo.channel.plugins.radio.lunmic.data.c r1) {
        Intrinsics.checkNotNullParameter(r1, "t");
        return !r1.c() ? 1 : 0;
    }

    public static /* synthetic */ void r3(AnchorLoopMicQueueTab r0, com.yy.hiyo.channel.plugins.radio.lunmic.data.b r1) {
        S3(r0, r1);
    }

    public static /* synthetic */ int s3(int r0, com.yy.hiyo.channel.plugins.radio.lunmic.data.c r1) {
        return d4(r0, r1);
    }

    public static /* synthetic */ void t3(AnchorLoopMicQueueTab r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void u3(AnchorLoopMicQueueTab r0, Integer r1) {
        R3(r0, r1);
    }

    public static /* synthetic */ void v3(AnchorLoopMicQueueTab r0, View r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void w3(AnchorLoopMicQueueTab r0, View r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void y3(AnchorLoopMicQueueTab r0, View r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void z3(AnchorLoopMicQueueTab r0, View r1) {
        C3(r0, r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
