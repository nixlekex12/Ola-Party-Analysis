package com.yy.hiyo.channel.component.channellist.ui;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.component.channellist.DrawerContext;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PartyDataModule implements androidx.lifecycle.m {

    @NotNull
    private final DrawerContext a;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j b;

    @NotNull
    private final YYPlaceHolderView c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> f;
    private boolean g;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ PartyDataModule a;

        public a(PartyDataModule r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d1 r0 = PartyDataModule.c(this.a).t3();
            boolean r1 = false;
            if (r0 == null) goto L5;
            boolean r2 = r0.O(com.yy.appbase.account.b.n());
        L7:
            if (r2 == true) goto L17;
            d1 r3 = PartyDataModule.c(this.a).t3();
            if (r3 != null) goto L11;
        L13:
            boolean r4 = false;
        L14:
            if (r4 == true) goto L17;
            boolean r5 = false;
        L18:
            com.yy.appbase.safelivedata.a<Boolean> r6 = this.a.h();
            if (r5 == true) goto L21;
        L23:
            r6.q(Boolean.valueOf(r1));
            return;
        L21:
            if (PartyDataModule.c(this.a).R2().yf().isVideoMode() == true) goto L23;
            r1 = true;
            goto L23
        L11:
            if (r3.J() != true) goto L13;
            r4 = true;
        L17:
            r5 = true;
            goto L18
        L5:
            r2 = false;
            goto L7
        }
    }

    public PartyDataModule(@NotNull DrawerContext r2, @NotNull com.yy.hiyo.channel.base.service.j r3, @NotNull YYPlaceHolderView r4) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r4, "holder");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = kotlin.k.b(new PartyDataModule$roleListener$2(this));
        this.f = new com.yy.appbase.safelivedata.a();
    }

    public static /* synthetic */ void a(PartyDataModule r0, Boolean r1) {
        g(r0, r1);
    }

    public static final /* synthetic */ void b(PartyDataModule r0) {
        r0.d();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j c(PartyDataModule r0) {
        return r0.b;
    }

    private final void d() {
        com.yy.base.taskexecutor.u.X(new a(this), 0);
    }

    private final d1.m e() {
        return (d1.m) this.d.getValue();
    }

    private static final void g(PartyDataModule r6, Boolean r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.base.logger.m.l("FTVoiceRoom.Drawer.PartyData", "isPartyVisible " + r6.h().f(), new Object[0]);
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
        PartyDataLayout r9 = new PartyDataLayout(r1, null, 0, 6, null);
        r6.c.c(r9);
        r9.setViewModel((j0) r6.a.getPresenter(PartyDataVM.class));
    L7:
        View r10 = r6.c.getContentView();
        if (r10 == null) goto L14;
        com.yy.weight.extensions.k.Y(r10);
        return;
    }

    public final void f() {
        if (this.g == false) goto L5;
        return;
    L5:
        this.g = true;
        this.a.getLifecycle().a(this);
        h().j(this.a.G2(), new h0(this));
        this.b.t3().Na(e());
        d();
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Boolean> h() {
        return this.f;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.b.t3().n2(e());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        d();
    }
}
