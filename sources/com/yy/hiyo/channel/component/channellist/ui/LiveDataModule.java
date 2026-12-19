package com.yy.hiyo.channel.component.channellist.ui;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.component.channellist.ChannelDrawerContext;
import com.yy.hiyo.channel.component.channellist.content.viewmodel.LiveDataViewModel;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class LiveDataModule implements androidx.lifecycle.m {

    @NotNull
    private final ChannelDrawerContext a;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j b;

    @NotNull
    private final YYPlaceHolderView c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final LiveDataViewModel f;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> g;
    private boolean h;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ LiveDataModule a;

        public a(LiveDataModule r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveDataModule.c(this.a).q(Boolean.valueOf(LiveDataModule.d(this.a)));
        }
    }

    public LiveDataModule(@NotNull ChannelDrawerContext r2, @NotNull com.yy.hiyo.channel.base.service.j r3, @NotNull YYPlaceHolderView r4) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r4, "holder");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = kotlin.k.b(new LiveDataModule$roleListener$2(this));
        this.f = (LiveDataViewModel) r2.getViewModel(LiveDataViewModel.class);
        this.g = new com.yy.appbase.safelivedata.a();
    }

    public static /* synthetic */ void a(LiveDataModule r0, Boolean r1) {
        h(r0, r1);
    }

    public static final /* synthetic */ void b(LiveDataModule r0) {
        r0.e();
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a c(LiveDataModule r0) {
        return r0.g;
    }

    public static final /* synthetic */ boolean d(LiveDataModule r0) {
        return r0.j();
    }

    private final void e() {
        com.yy.base.taskexecutor.u.X(new a(this), 0);
    }

    private final d1.m f() {
        return (d1.m) this.d.getValue();
    }

    private static final void h(LiveDataModule r6, Boolean r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.base.logger.m.l("LiveDataLayoutV2", "isLiveVisible " + r6.g.f(), new Object[0]);
        if (com.yy.appbase.extension.a.a(r7) == true) goto L5;
        View r8 = r6.c.getContentView();
        if (r8 == null) goto L16;
        com.yy.weight.extensions.k.E(r8);
        return;
    L16:
        return;
    L5:
        if (r6.c.f() == true) goto L7;
        Context r1 = r6.c.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "holder.context");
        LiveDataLayoutV2 r9 = new LiveDataLayoutV2(r1, null, 0, 6, null);
        r6.c.c(r9);
        r9.setViewModel((j0) r6.a.i().getViewModel(PartyDataVM.class));
        r9.setPresenter((v) r6.a.getViewModel(LiveDataLayoutV2VM.class));
    L7:
        View r10 = r6.c.getContentView();
        if (r10 == null) goto L14;
        com.yy.weight.extensions.k.Y(r10);
        return;
    }

    private final boolean i(ChannelInfo r3) {
        Boolean r0 = null;
        if (r3 == null) goto L5;
        Boolean r4 = Boolean.valueOf(r3.isLoopMicRoom());
    L7:
        if (com.yy.appbase.extension.a.a(r4) == false) goto L18;
        com.yy.hiyo.channel.base.service.j r5 = this.b;
        if (r5 == null) goto L16;
        h1 r6 = r5.T2();
        if (r6 == null) goto L16;
        SeatData r7 = r6.g6();
        if (r7 == null) goto L16;
        r0 = Boolean.valueOf(r7.isInFirstSeat(com.yy.appbase.account.b.n()));
    L16:
        if (com.yy.appbase.extension.a.a(r0) == false) goto L18;
        return true;
    L18:
        return false;
    L5:
        r4 = null;
        goto L7
    }

    private final boolean j() {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L11;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L11;
        if (r2.isVideoMode() != true) goto L11;
        boolean r3 = true;
    L12:
        com.yy.hiyo.channel.base.service.j r4 = this.b;
        ChannelInfo r5 = null;
        if (r4 == null) goto L19;
        com.yy.hiyo.channel.base.service.y r6 = r4.x();
        if (r6 == null) goto L19;
        ChannelDetailInfo r7 = r6.U5(null);
        if (r7 == null) goto L19;
        r5 = r7.baseInfo;
    L19:
        if (r5 != null) goto L21;
    L23:
        boolean r8 = false;
    L24:
        if (r8 == false) goto L42;
        if (r3 == false) goto L63;
        if (r5 != null) goto L28;
    L30:
        boolean r9 = false;
    L31:
        if (r9 == false) goto L63;
        com.yy.hiyo.channel.base.service.j r10 = this.b;
        if (r10 == null) goto L39;
        d1 r11 = r10.t3();
        if (r11 == null) goto L39;
        if (r11.S1() != true) goto L39;
        boolean r12 = true;
    L40:
        if (r12 == false) goto L63;
        return true;
    L39:
        r12 = false;
        goto L40
    L28:
        if (r5.version != 1) goto L30;
        r9 = true;
    L63:
        return false;
    L42:
        if (r3 == false) goto L63;
        if (r5 != null) goto L45;
    L47:
        boolean r13 = false;
    L48:
        if (r13 == false) goto L63;
        com.yy.hiyo.channel.base.service.j r14 = this.b;
        if (r14 == null) goto L56;
        d1 r15 = r14.t3();
        if (r15 == null) goto L56;
        if (r15.S1() != true) goto L56;
        boolean r16 = true;
    L57:
        if (r16 == false) goto L61;
        if (r5.isLoopMicRoom() == true) goto L61;
        return true;
    L61:
        if (i(r5) == false) goto L63;
        return true;
    L56:
        r16 = false;
        goto L57
    L45:
        if (r5.version != 1) goto L47;
        r13 = true;
        goto L48
    L21:
        if (r5.isGroupParty() != true) goto L23;
        r8 = true;
    L11:
        r3 = false;
        goto L12
    }

    public final void g() {
        if (this.h == false) goto L5;
        return;
    L5:
        this.h = true;
        this.a.i().getLifecycle().a(this);
        this.g.j(this.a.i().G2(), new y(this));
        this.b.t3().Na(f());
        e();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.b.t3().n2(f());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        com.yy.base.logger.m.l("LiveDataLayoutV2", "onResume " + this, new Object[0]);
        e();
        LiveDataViewModel r0 = this.f;
        String r1 = this.b.e();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
        r0.bf(r1);
    }
}
