package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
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
import net.ihago.room.api.rrec.GameConveneStatus;
import net.ihago.room.api.rrec.GameStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LudoGroupVH extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.e0> implements com.yy.hiyo.channel.module.recommend.v6.viewholder.b {

    @NotNull
    public static final a m = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.h1 d;

    @NotNull
    private final ArrayList<RecycleImageView> f;

    @NotNull
    private final ArrayList<String> g;
    private int h;
    private int i;

    @Nullable
    private com.yy.base.taskexecutor.i j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final kotlin.j l;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.LudoGroupVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1452a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.e0, LudoGroupVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1452a(com.yy.appbase.common.event.c r1) {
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
            protected LudoGroupVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.h1 r8 = com.yy.hiyo.channel.module.recommend.databinding.h1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                LudoGroupVH r9 = new LudoGroupVH(r8);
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
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.e0, LudoGroupVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1452a(r2);
        }

        @Nullable
        public final String b(@NotNull com.yy.appbase.recommend.bean.c r3) {
            Intrinsics.checkNotNullParameter(r3, "room");
            if (r3.getGameStatus() != GameStatus.GAME_STATUS_PLAYING.getValue()) goto L8;
            int r4 = R.string.party_game_status_playing;
        L6:
            return com.yy.base.utils.x0.k(r4);
        L8:
            if (r3.getGameConveneStatus() != GameConveneStatus.GAME_CONVENE_STATUS_CONVENING.getValue()) goto L10;
            r4 = R.string.party_game_status_matching;
            goto L6
        L10:
            return null;
        }
    }

    public static final class b implements com.yy.base.taskexecutor.i.a {
        b() {
        }

        @Override // com.yy.base.taskexecutor.i.a
        public void a() {
            com.yy.base.logger.m.l("LudoGroupVH", "ani beforeExecute", new Object[0]);
        }

        @Override // com.yy.base.taskexecutor.i.a
        public void b(int r3) {
            com.yy.base.logger.m.l("LudoGroupVH", "ani onExecute:%d", new Object[]{Integer.valueOf(r3)});
        }

        @Override // com.yy.base.taskexecutor.i.a
        public void c(int r3) {
            com.yy.base.logger.m.l("LudoGroupVH", "onEnd:%d", new Object[]{Integer.valueOf(r3)});
        }

        @Override // com.yy.base.taskexecutor.i.a
        public void onPause() {
            com.yy.base.logger.m.l("LudoGroupVH", "ani onPause", new Object[0]);
        }

        @Override // com.yy.base.taskexecutor.i.a
        public void onResume() {
            com.yy.base.logger.m.l("LudoGroupVH", "ani onResume", new Object[0]);
        }
    }

    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ LudoGroupVH a;

        public static final class a extends AnimatorListenerAdapter {
            a() {
            }
        }

        c(LudoGroupVH r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            LudoGroupVH.y(this.a, false);
            if (this.a.I().l != null) goto L5;
            return;
        L5:
            this.a.I().l.animate().alpha(1.0f).setDuration(500).setListener(new a()).start();
        }
    }

    static {
        m = new a(null);
    }

    public LudoGroupVH(@NotNull com.yy.hiyo.channel.module.recommend.databinding.h1 r5) {
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYRelativeLayout r0 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r5;
        ArrayList<RecycleImageView> r1 = new ArrayList(8);
        this.f = r1;
        this.g = new ArrayList(8);
        this.itemView.setOnClickListener(new j1(this));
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
        this.k = kotlin.k.b(new LudoGroupVH$scrollRunnable$2(this));
        this.l = kotlin.k.b(new LudoGroupVH$preloadRunnable$2(this));
    }

    public static final /* synthetic */ int A(LudoGroupVH r0) {
        return r0.i;
    }

    public static final /* synthetic */ Runnable B(LudoGroupVH r0) {
        return r0.J();
    }

    public static final /* synthetic */ boolean C(LudoGroupVH r0) {
        return super.isViewHide();
    }

    public static final /* synthetic */ void D(LudoGroupVH r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void E(LudoGroupVH r0, int r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void F(LudoGroupVH r0) {
        r0.N();
    }

    private final void G(boolean r9) {
        int r0 = getData().a().size();
        int r1 = this.h;
        if (r1 < 0) goto L6;
        if (r1 >= r0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == true) goto L9;
        return;
    L9:
        if (this.d.r == null) goto L59;
        com.yy.appbase.recommend.bean.c r3 = getData().a().get(this.h);
        YYTextView r4 = this.d.r;
        if (r4 == null) goto L14;
        r4.setText(r3.getName());
    L14:
        YYTextView r5 = this.d.p;
        if (r5 == null) goto L18;
        r5.setText(r3.getOnGameSeatNum() + " / " + r3.getAllGameSeatNum());
    L18:
        this.g.clear();
        this.g.addAll(r3.getAvatarOnGameSeat());
        if (this.g.isEmpty() == false) goto L23;
        SmallGameEmptySeatView r6 = this.d.k;
        if (r6 == null) goto L26;
        com.yy.weight.extensions.k.Y(r6);
    L26:
        String r7 = m.b(r3);
        if (TextUtils.isEmpty(r7) == false) goto L31;
        YYTextView r8 = this.d.q;
        if (r8 == null) goto L38;
        com.yy.weight.extensions.k.E(r8);
    L38:
        Iterator<T> r10 = this.f.iterator();
        int r11 = 0;
    L40:
        if (r10.hasNext() == false) goto L52;
        Object r12 = r10.next();
        int r13 = r11 + 1;
        if (r11 >= 0) goto L44;
        kotlin.collections.r.v();
    L44:
        RecycleImageView r14 = (RecycleImageView) r12;
        String r15 = (String) kotlin.collections.r.k0(this.g, r11);
        if (com.yy.base.utils.p1.G(r15) == false) goto L50;
        r14.setVisibility(0);
        String r16 = r15 + com.yy.base.utils.x1.s(75);
        if (r9 == false) goto L49;
        com.yy.base.imageloader.g.S(r14, r16, R.drawable.icon_avatar_default_female, com.yy.appbase.ui.utils.b.a(0));
    L51:
        r11 = r13;
        goto L40
    L49:
        com.yy.base.imageloader.g.Q(r14, r16);
        goto L51
    L50:
        r14.setVisibility(8);
        goto L51
    L52:
        L(r3.getLabel());
        RoomTrack.INSTANCE.partyGameLudoItemShow(r3.getId(), this.i);
        return;
    L31:
        YYTextView r17 = this.d.q;
        if (r17 == null) goto L34;
        com.yy.weight.extensions.k.Y(r17);
    L34:
        YYTextView r18 = this.d.q;
        if (r18 == null) goto L38;
        r18.setText(r7);
        goto L38
    L23:
        SmallGameEmptySeatView r19 = this.d.k;
        if (r19 == null) goto L26;
        com.yy.weight.extensions.k.E(r19);
        goto L26
    L59:
        return;
    L6:
        r2 = false;
        goto L7
    }

    static /* synthetic */ void H(LudoGroupVH r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.G(r1);
    }

    private final Runnable J() {
        return (Runnable) this.l.getValue();
    }

    private final Runnable K() {
        return (Runnable) this.k.getValue();
    }

    private final void L(int r4) {
        String r0 = ChannelLabelBox.a.g(r4);
        com.yy.base.logger.m.l("LudoGroupVH", "loadLabel newLabel: " + r0 + ' ' + r4, new Object[0]);
        RecycleImageView r5 = this.d.n;
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        r1.append(com.yy.base.utils.x1.q(36, 36));
        com.yy.base.imageloader.g.R(r5, r1.toString(), -1);
    }

    private final void N() {
        YYRelativeLayout r0 = this.d.l;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.animate().alpha(0.1f).setDuration(500).setListener(new c(this)).start();
    }

    public static /* synthetic */ void w(LudoGroupVH r0, View r1) {
        x(r0, r1);
    }

    private static final void x(LudoGroupVH r3, View r4) {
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
        RoomTrack.INSTANCE.partyGameLudoItemClick(r3.getData().a().get(r3.h).getId(), r3.i);
        return;
    }

    public static final /* synthetic */ void y(LudoGroupVH r0, boolean r1) {
        r0.G(r1);
    }

    public static final /* synthetic */ int z(LudoGroupVH r0) {
        return r0.h;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.databinding.h1 I() {
        return this.d;
    }

    public void M(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.e0 r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.h = 0;
        this.i = 0;
        H(this, false, 1, null);
        if (TextUtils.isEmpty(r4.q()) == true) goto L5;
        com.yy.base.imageloader.g.Q(this.d.m, r4.q() + com.yy.base.utils.x1.s(75));
    L5:
        com.yy.base.taskexecutor.i r0 = this.j;
        if (r0 == null) goto L8;
        r0.stop();
    L8:
        com.yy.base.taskexecutor.i r1 = com.yy.base.taskexecutor.u.j(K(), AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, true);
        this.j = r1;
        if (r1 == null) goto L11;
        r1.setTag("LudoGroupVH" + r4.hashCode());
    L11:
        com.yy.base.taskexecutor.i r5 = this.j;
        if (r5 == null) goto L14;
        KeyEvent.Callback r2 = this.itemView;
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.IRecycleView");
        r5.c((com.yy.base.memoryrecycle.views.g) r2);
    L14:
        com.yy.base.taskexecutor.i r6 = this.j;
        if (r6 == null) goto L17;
        r6.d(new b());
    L17:
        com.yy.base.taskexecutor.i r7 = this.j;
        if (r7 == null) goto L21;
        r7.start();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.b
    public void f() {
        com.yy.base.logger.m.l("LudoGroupVH", "pauseAnimation %s", new Object[]{this});
        com.yy.base.taskexecutor.i r0 = this.j;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        YYRelativeLayout r1 = this.d.l;
        if (r1 == null) goto L10;
        ViewPropertyAnimator r2 = r1.animate();
        if (r2 == null) goto L10;
        r2.cancel();
    L10:
        YYRelativeLayout r3 = this.d.l;
        if (r3 == null) goto L15;
        r3.setAlpha(1.0f);
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.b
    public void j() {
        if (super.isViewHide() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("LudoGroupVH", "resumeAnimation %s", new Object[]{this});
        com.yy.base.taskexecutor.i r0 = this.j;
        if (r0 == null) goto L9;
        r0.start();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        M((com.yy.hiyo.channel.module.recommend.base.bean.e0) r1);
    }
}
