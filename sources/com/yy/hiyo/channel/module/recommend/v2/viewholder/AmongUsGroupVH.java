package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.channel.base.widget.SmallGameEmptySeatView;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AmongUsGroupVH extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.b> implements com.yy.hiyo.channel.module.recommend.v6.viewholder.b {

    @NotNull
    public static final a l = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.h1 d;

    @NotNull
    private final ArrayList<RecycleImageView> f;

    @NotNull
    private final ArrayList<String> g;
    private int h;
    private int i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.AmongUsGroupVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1450a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.b, AmongUsGroupVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1450a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected AmongUsGroupVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.h1 r8 = com.yy.hiyo.channel.module.recommend.databinding.h1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                AmongUsGroupVH r9 = new AmongUsGroupVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.h1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.b, AmongUsGroupVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1450a(r2);
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ AmongUsGroupVH a;

        public static final class a extends AnimatorListenerAdapter {
            a() {
            }
        }

        b(AmongUsGroupVH r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            AmongUsGroupVH.y(this.a, false);
            this.a.J().l.animate().alpha(1.0f).setDuration(500).setListener(new a()).start();
        }
    }

    static {
        l = new a(null);
    }

    public AmongUsGroupVH(@NotNull com.yy.hiyo.channel.module.recommend.databinding.h1 r5) {
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYRelativeLayout r0 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r5;
        ArrayList<RecycleImageView> r1 = new ArrayList(8);
        this.f = r1;
        this.g = new ArrayList(8);
        this.itemView.setOnClickListener(new com.yy.hiyo.channel.module.recommend.v2.viewholder.a(this));
        YYTextView r2 = r5.p;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvOnSeat");
        com.yy.weight.extensions.k.H(r2);
        View r3 = this.itemView;
        com.yy.weight.press.d.b r4 = new com.yy.weight.press.d.b();
        r4.a = com.yy.hiyo.channel.module.recommend.base.a.a.a();
        Unit r6 = Unit.a;
        com.yy.weight.press.d.e(r3, true, r4);
        r1.add(r5.b);
        r1.add(r5.c);
        r1.add(r5.d);
        r1.add(r5.f);
        r1.add(r5.g);
        r1.add(r5.h);
        r1.add(r5.i);
        r1.add(r5.j);
        this.j = kotlin.k.b(new AmongUsGroupVH$scrollRunnable$2(this));
        this.k = kotlin.k.b(new AmongUsGroupVH$preloadRunnable$2(this));
    }

    public static final /* synthetic */ int A(AmongUsGroupVH r0) {
        return r0.i;
    }

    public static final /* synthetic */ Runnable B(AmongUsGroupVH r0) {
        return r0.K();
    }

    public static final /* synthetic */ Runnable C(AmongUsGroupVH r0) {
        return r0.L();
    }

    public static final /* synthetic */ boolean D(AmongUsGroupVH r0) {
        return super.isViewHide();
    }

    public static final /* synthetic */ void E(AmongUsGroupVH r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void F(AmongUsGroupVH r0, int r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void G(AmongUsGroupVH r0) {
        r0.O();
    }

    private final void H(boolean r9) {
        int r0 = getData().a().size();
        int r1 = this.h;
        if (r1 < 0) goto L6;
        if (r1 >= r0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L36;
        com.yy.appbase.recommend.bean.c r3 = getData().a().get(this.h);
        this.d.r.setText(r3.getName());
        this.d.p.setText(r3.getOnSeatNum() + " / " + r3.getTotalSeatNum());
        String r4 = LudoGroupVH.m.b(r3);
        if (TextUtils.isEmpty(r4) == false) goto L11;
        YYTextView r5 = this.d.q;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvOnSeatTip");
        com.yy.weight.extensions.k.E(r5);
    L12:
        this.g.clear();
        this.g.addAll(r3.getGirlsOnSeatAvatar());
        this.g.addAll(r3.getBoysOnSeatAvatar());
        if (this.g.isEmpty() == false) goto L15;
        SmallGameEmptySeatView r6 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.civEmpty");
        com.yy.weight.extensions.k.Y(r6);
    L16:
        Iterator<T> r7 = this.f.iterator();
        int r8 = 0;
    L18:
        if (r7.hasNext() == false) goto L30;
        Object r10 = r7.next();
        int r11 = r8 + 1;
        if (r8 >= 0) goto L22;
        kotlin.collections.r.v();
    L22:
        RecycleImageView r12 = (RecycleImageView) r10;
        String r13 = (String) kotlin.collections.r.k0(this.g, r8);
        if (com.yy.base.utils.p1.G(r13) == false) goto L28;
        r12.setVisibility(0);
        String r14 = r13 + com.yy.base.utils.x1.s(75);
        if (r9 == false) goto L27;
        com.yy.base.imageloader.g.S(r12, r14, R.drawable.icon_avatar_default_female, com.yy.appbase.ui.utils.b.a(0));
    L29:
        r8 = r11;
        goto L18
    L27:
        com.yy.base.imageloader.g.Q(r12, r14);
        goto L29
    L28:
        r12.setVisibility(8);
        goto L29
    L30:
        M(r3.getLabel());
        RoomTrack.INSTANCE.partyGameAmongUsItemShow(r3.getId(), this.i);
        return;
    L15:
        SmallGameEmptySeatView r15 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.civEmpty");
        com.yy.weight.extensions.k.E(r15);
        goto L16
    L11:
        YYTextView r16 = this.d.q;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.tvOnSeatTip");
        com.yy.weight.extensions.k.Y(r16);
        this.d.q.setText(r4);
        goto L12
    L36:
        return;
    L6:
        r2 = false;
        goto L7
    }

    static /* synthetic */ void I(AmongUsGroupVH r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.H(r1);
    }

    private final Runnable K() {
        return (Runnable) this.k.getValue();
    }

    private final Runnable L() {
        return (Runnable) this.j.getValue();
    }

    private final void M(int r4) {
        String r0 = ChannelLabelBox.a.g(r4);
        com.yy.base.logger.m.l("AmongUsGroupVH", "loadLabel newLabel: " + r0 + ' ' + r4, new Object[0]);
        RecycleImageView r5 = this.d.n;
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        r1.append(com.yy.base.utils.x1.q(36, 36));
        com.yy.base.imageloader.g.R(r5, r1.toString(), -1);
    }

    private final void O() {
        this.d.l.animate().alpha(0.1f).setDuration(500).setListener(new b(this)).start();
    }

    public static /* synthetic */ void w(AmongUsGroupVH r0, View r1) {
        x(r0, r1);
    }

    private static final void x(AmongUsGroupVH r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        int r5 = r3.getData().a().size();
        int r0 = r3.h;
        boolean r1 = false;
        if (r0 < 0) goto L6;
        if (r0 >= r5) goto L6;
        r1 = true;
    L6:
        if (r1 == false) goto L12;
        com.yy.appbase.common.event.b r6 = r3.t();
        if (r6 == null) goto L10;
        com.yy.appbase.common.event.b.a.a(r6, new com.yy.appbase.recommend.common.c(r3.getData().a().get(r3.h)), null, 2, null);
    L10:
        RoomTrack.INSTANCE.partyGameAmongUsItemClick(r3.getData().a().get(r3.h).getId(), r3.i);
        return;
    }

    public static final /* synthetic */ void y(AmongUsGroupVH r0, boolean r1) {
        r0.H(r1);
    }

    public static final /* synthetic */ int z(AmongUsGroupVH r0) {
        return r0.h;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.databinding.h1 J() {
        return this.d;
    }

    public void N(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.h = 0;
        this.i = 0;
        I(this, false, 1, null);
        if (TextUtils.isEmpty(r4.q()) == true) goto L6;
        com.yy.base.imageloader.g.Q(this.d.m, r4.q() + com.yy.base.utils.x1.s(75));
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.b
    public void f() {
        com.yy.base.logger.m.l("AmongUsGroupVH", "pauseAnimation", new Object[0]);
        com.yy.base.taskexecutor.u.Y(L());
        com.yy.base.taskexecutor.u.Y(K());
        this.d.l.animate().cancel();
        this.d.l.setAlpha(1.0f);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.b
    public void j() {
        if (super.isViewHide() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("AmongUsGroupVH", "resumeAnimation", new Object[0]);
        com.yy.base.taskexecutor.u.Y(L());
        com.yy.base.taskexecutor.u.Y(K());
        com.yy.base.taskexecutor.u.X(L(), 5000);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        f();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        j();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        N((com.yy.hiyo.channel.module.recommend.base.bean.b) r1);
    }
}
