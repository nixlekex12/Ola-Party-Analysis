package com.yy.hiyo.screenlive.base;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.mediaservice.d0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class AnchorLiveHandler extends c {

    @NotNull
    public static final a i = null;

    @Nullable
    private d c;

    @NotNull
    private final kotlin.j d;

    @Nullable
    private ScreenLivePluginData f;
    private boolean g;

    @NotNull
    private final AnchorLiveHandler$mScreenCapFailCallback$1 h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private final class b extends BroadcastReceiver {
        private boolean a;
        final /* synthetic */ AnchorLiveHandler b;

        public b(AnchorLiveHandler r1) {
            this.b = r1;
        }

        public final boolean a() {
            return this.a;
        }

        public final void b(boolean r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context r3, @NotNull Intent r4) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            Object[] r5 = new Object[1];
            com.yy.hiyo.channel.base.service.j r6 = this.b.c();
            if (r6 == null) goto L11;
            Activity r7 = r6.getContext();
            if (r7 == null) goto L11;
            WindowManager r8 = r7.getWindowManager();
            if (r8 == null) goto L11;
            Display r9 = r8.getDefaultDisplay();
            if (r9 == null) goto L11;
            Integer r10 = Integer.valueOf(r9.getRotation());
        L12:
            int r0 = 0;
            r5[0] = r10;
            com.yy.base.logger.m.l("AnchorLiveHandler", "onReceive ori:%s", r5);
            d0 r11 = (d0) ServiceManagerProxy.getService(d0.class);
            if (r11 == null) goto L25;
            com.yy.hiyo.channel.base.service.j r12 = this.b.c();
            if (r12 == null) goto L23;
            Activity r13 = r12.getContext();
            if (r13 == null) goto L23;
            WindowManager r14 = r13.getWindowManager();
            if (r14 == null) goto L23;
            Display r15 = r14.getDefaultDisplay();
            if (r15 == null) goto L23;
            r0 = r15.getRotation();
        L23:
            r11.W7(r0);
            return;
        L25:
            return;
        L11:
            r10 = null;
            goto L12
        }
    }

    static {
        i = new a(null);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.yy.hiyo.screenlive.base.AnchorLiveHandler$mScreenCapFailCallback$1] */
    public AnchorLiveHandler(@Nullable d r1) {
        this.c = r1;
        this.d = kotlin.k.b(new AnchorLiveHandler$oriListener$2(this));
        this.h = new AnchorLiveHandler$mScreenCapFailCallback$1(this);
    }

    public static final /* synthetic */ void e(AnchorLiveHandler r0) {
        r0.g();
    }

    private final b f() {
        return (b) this.d.getValue();
    }

    private final void g() {
        com.yy.base.logger.m.l("AnchorLiveHandler", "onCaptureFail mLiving:" + this.g, new Object[0]);
        if (this.g == true) goto L5;
        return;
    L5:
        this.g = false;
        ((d0) ServiceManagerProxy.getService(d0.class)).q1();
        i(false);
    }

    private final void h() {
        com.yy.base.logger.m.l("AnchorLiveHandler", "pauseLiveNow mLiving:" + this.g, new Object[0]);
        if (this.g == true) goto L5;
        return;
    L5:
        this.g = false;
        ((d0) ServiceManagerProxy.getService(d0.class)).q1();
        i(false);
    }

    private final void i(boolean r3) {
        if (r3 == false) goto L11;
        IntentFilter r4 = new IntentFilter();
        r4.addAction("android.intent.action.CONFIGURATION_CHANGED");
        if (f().a() == true) goto L18;
        f().b(true);
        com.yy.hiyo.channel.base.service.j r0 = c();
        if (r0 == null) goto L19;
        Activity r1 = r0.getContext();
        if (r1 == null) goto L20;
        r1.registerReceiver(f(), r4);
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L11:
        if (f().a() == false) goto L22;
        f().b(false);
        com.yy.hiyo.channel.base.service.j r5 = c();
        if (r5 == null) goto L23;
        Activity r6 = r5.getContext();
        if (r6 == null) goto L24;
        r6.unregisterReceiver(f());
        return;
    L24:
        return;
    L23:
        return;
    }

    private final void j() {
        com.yy.base.logger.m.l("AnchorLiveHandler", "startLiveNow mLiving:" + this.g, new Object[0]);
        if (this.g == false) goto L5;
        return;
    L5:
        this.g = true;
        com.yy.hiyo.channel.base.service.j r1 = c();
        String r2 = null;
        if (r1 == null) goto L8;
        Activity r3 = r1.getContext();
    L10:
        if ((r3 instanceof FragmentActivity) == false) goto L12;
        FragmentActivity r4 = (FragmentActivity) r3;
    L13:
        if (r4 == null) goto L15;
        d0 r5 = (d0) ServiceManagerProxy.getService(d0.class);
        com.yy.hiyo.channel.base.service.j r6 = c();
        Intrinsics.e(r6);
        String r7 = r6.e();
        Intrinsics.checkNotNullExpressionValue(r7, "channel!!.channelId");
        r5.qt(r7, r4, this.h);
    L15:
        i(true);
        i r0 = i.a;
        com.yy.hiyo.channel.base.service.j r8 = c();
        if (r8 == null) goto L18;
        r2 = r8.e();
    L18:
        r0.c(r2);
        return;
    L12:
        r4 = null;
        goto L13
    L8:
        r3 = null;
        goto L10
    }

    private final void k() {
        com.yy.base.logger.m.l("AnchorLiveHandler", "checkToStopLive mLiving:" + this.g, new Object[0]);
        if (this.g == true) goto L5;
        return;
    L5:
        ScreenLiveDataPresenter r0 = (ScreenLiveDataPresenter) d(ScreenLiveDataPresenter.class);
        if (r0 == null) goto L8;
        r0.Nf(null);
    L8:
        this.g = false;
        ((d0) ServiceManagerProxy.getService(d0.class)).q1();
        i(false);
    }

    @Override // com.yy.hiyo.screenlive.base.c, com.yy.hiyo.screenlive.base.f
    public void b(@NotNull com.yy.hiyo.channel.base.service.j r2, @Nullable ScreenLivePresenter r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r4, "holder");
        super.b(r2, r3, r4);
        d r5 = this.c;
        if (r5 == null) goto L5;
        r5.b(r2, r4);
    L5:
        ScreenLiveDataPresenter r6 = (ScreenLiveDataPresenter) d(ScreenLiveDataPresenter.class);
        if (r6 == null) goto L8;
        ScreenLivePluginData r7 = r6.vf();
    L9:
        if (r7 == null) goto L11;
        this.f = r7;
        com.yy.base.event.kvo.a.c(r7, this);
        return;
    L11:
        com.yy.base.logger.m.d("AnchorLiveHandler", "liveStatus null error!!!", new Object[0]);
        return;
    L8:
        r7 = null;
        goto L9
    }

    @KvoMethodAnnotation(name = "Kvo_anchor_action", sourceClass = ScreenLivePluginData.class)
    public final void onAnchorAction(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Integer r3 = (Integer) r2.n(0);
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.intValue() != 1) goto L9;
        j();
        return;
    }

    @Override // com.yy.hiyo.screenlive.base.f
    public void onDestroy() {
        com.yy.base.logger.m.l("AnchorLiveHandler", "onDestroy", new Object[0]);
        i(false);
        ScreenLivePluginData r0 = this.f;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        com.yy.base.event.kvo.a.e(r0, this);
    L5:
        k();
        d r1 = this.c;
        if (r1 == null) goto L9;
        r1.onDestroy();
        return;
    }

    @KvoMethodAnnotation(name = "Kvo_live_status", sourceClass = ScreenLivePluginData.class)
    public final void onLiveStatusChange(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Integer r0 = (Integer) r5.o();
        Integer r2 = 0;
        if (r0 != null) goto L5;
        r0 = r2;
    L5:
        int r1 = r0.intValue();
        Integer r6 = (Integer) r5.p();
        if (r6 == null) goto L9;
        r2 = r6;
    L9:
        int r7 = r2.intValue();
        com.yy.base.logger.m.l("AnchorLiveHandler", "onLiveStatusChange oldStatus: " + r7 + ", newStatus:" + r1, new Object[0]);
        d r3 = this.c;
        if (r3 == null) goto L13;
        r3.c(r1);
    L13:
        if (r1 != 0) goto L15;
    L19:
        if (r7 == 0) goto L24;
        if (r7 == 3) goto L25;
        k();
        return;
    L25:
        return;
    L24:
        return;
    L15:
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L19;
        return;
    L18:
        h();
    }

    @Override // com.yy.hiyo.screenlive.base.c, com.yy.hiyo.screenlive.base.f
    public void onResume() {
        super.onResume();
        d r0 = this.c;
        if (r0 == null) goto L6;
        r0.K0();
        return;
    }

    @Override // com.yy.hiyo.screenlive.base.c, com.yy.hiyo.screenlive.base.f, com.yy.hiyo.screenlive.base.g
    public void onStop() {
        super.onStop();
        d r0 = this.c;
        if (r0 == null) goto L6;
        r0.f();
        return;
    }
}
