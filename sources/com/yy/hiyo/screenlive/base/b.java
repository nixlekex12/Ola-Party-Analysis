package com.yy.hiyo.screenlive.base;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class b extends c {

    @NotNull
    public static final a j = null;

    @Nullable
    private e c;

    @Nullable
    private ScreenLivePluginData d;

    @Nullable
    private ScreenLivePlayHandler f;
    private boolean g;
    private boolean h;

    @NotNull
    private final t i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public b(@Nullable e r1) {
        this.c = r1;
        this.g = true;
        this.i = new com.yy.hiyo.screenlive.base.a(this);
    }

    public static /* synthetic */ void e(b r0, y r1) {
        j(r0, r1);
    }

    private static final void j(b r4, y r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5.a != com.yy.framework.core.e.d) goto L37;
        com.yy.hiyo.channel.base.service.j r6 = r4.c();
        if (r6 == null) goto L13;
        Activity r7 = r6.getContext();
        if (r7 == null) goto L13;
        Resources r8 = r7.getResources();
        if (r8 == null) goto L13;
        Configuration r9 = r8.getConfiguration();
        if (r9 == null) goto L13;
        Integer r10 = Integer.valueOf(r9.orientation);
    L14:
        com.yy.base.logger.m.l("AudienceLiveHandler", "on orientation change:" + r10, new Object[0]);
        if (r10 == null) goto L29;
        if (r10.intValue() != 1) goto L29;
        r4.g = true;
        e r11 = r4.c;
        if (r11 == null) goto L22;
        r11.d(true);
    L22:
        ScreenLivePlayHandler r12 = r4.f;
        if (r12 == null) goto L26;
        r12.l();
    L26:
        if (r4.h == false) goto L38;
        r4.onDestroy();
        return;
    L38:
        return;
    L29:
        if (r10 != null) goto L32;
        return;
    L32:
        if (r10.intValue() != 2) goto L40;
        r4.g = false;
        e r13 = r4.c;
        if (r13 == null) goto L41;
        r13.d(false);
        return;
    L41:
        return;
    L40:
        return;
    L13:
        r10 = null;
        goto L14
    }

    @Override // com.yy.hiyo.screenlive.base.c, com.yy.hiyo.screenlive.base.f
    public boolean a() {
        com.yy.base.logger.m.l("AudienceLiveHandler", "handleBack " + this.g, new Object[0]);
        if (this.g == true) goto L9;
        e r0 = this.c;
        if (r0 == null) goto L10;
        r0.a();
        return true;
    L10:
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.screenlive.base.c, com.yy.hiyo.screenlive.base.f
    public void b(@NotNull com.yy.hiyo.channel.base.service.j r2, @Nullable ScreenLivePresenter r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r4, "holder");
        super.b(r2, r3, r4);
        ScreenLivePlayHandler r5 = new ScreenLivePlayHandler(r2);
        this.f = r5;
        r5.j();
        e r6 = this.c;
        if (r6 == null) goto L5;
        r6.b(r2, r4);
    L5:
        ScreenLivePlayHandler r7 = this.f;
        ScreenLivePluginData r8 = null;
        if (r7 == null) goto L13;
        e r9 = this.c;
        if (r9 == null) goto L11;
        g r10 = r9.getView();
    L12:
        r7.o(r10);
        goto L13
    L11:
        r10 = null;
    L13:
        ScreenLiveDataPresenter r11 = (ScreenLiveDataPresenter) d(ScreenLiveDataPresenter.class);
        if (r11 == null) goto L16;
        r8 = r11.vf();
    L16:
        this.d = r8;
        if (r8 == null) goto L19;
        Intrinsics.e(r8);
        com.yy.base.event.kvo.a.c(r8, this);
    L19:
        z.i().p(com.yy.framework.core.e.d, this.i);
    }

    @Nullable
    public final e f() {
        return this.c;
    }

    @Nullable
    protected final ScreenLivePluginData g() {
        return this.d;
    }

    @Nullable
    protected final ScreenLivePlayHandler h() {
        return this.f;
    }

    public void i() {
        ScreenLivePluginData r0 = this.d;
        if (r0 == null) goto L7;
        e r1 = this.c;
        if (r1 == null) goto L7;
        r1.c(r0.getLiveStatus());
    L7:
        ScreenLivePluginData r2 = this.d;
        if (r2 == null) goto L10;
        Integer r3 = Integer.valueOf(r2.getLiveStatus());
    L11:
        boolean r4 = false;
        if (r3 == null) goto L18;
        if (r3.intValue() != 2) goto L18;
    L16:
        boolean r5 = true;
    L24:
        if (r5 == false) goto L26;
    L25:
        boolean r6 = true;
    L32:
        if (r6 == false) goto L44;
        ScreenLivePluginData r7 = this.d;
        if (r7 != null) goto L36;
    L38:
        ScreenLivePlayHandler r8 = this.f;
        if (r4 == false) goto L42;
        if (r8 == null) goto L48;
        r8.m();
        return;
    L48:
        return;
    L42:
        if (r8 == null) goto L50;
        r8.r();
        return;
    L50:
        return;
    L36:
        if (r7.getLiveStatus() != 2) goto L38;
        r4 = true;
        goto L38
    L44:
        ScreenLivePlayHandler r9 = this.f;
        if (r9 == null) goto L52;
        r9.p();
        return;
    L52:
        return;
    L26:
        if (r3 != null) goto L29;
    L31:
        r6 = false;
        goto L32
    L29:
        if (r3.intValue() != 0) goto L31;
    L18:
        if (r3 != null) goto L21;
    L23:
        r5 = false;
        goto L24
    L21:
        if (r3.intValue() != 3) goto L23;
    L10:
        r3 = null;
        goto L11
    }

    @Override // com.yy.hiyo.screenlive.base.f
    public void onDestroy() {
        com.yy.base.logger.m.l("AudienceLiveHandler", "onDestroy", new Object[0]);
        if (this.g == true) goto L9;
        e r0 = this.c;
        if (r0 == null) goto L7;
        r0.a();
    L7:
        this.h = true;
        return;
    L9:
        e r1 = this.c;
        if (r1 == null) goto L12;
        r1.onDestroy();
    L12:
        z.i().t(com.yy.framework.core.e.d, this.i);
        ScreenLivePluginData r2 = this.d;
        if (r2 == null) goto L15;
        Intrinsics.e(r2);
        com.yy.base.event.kvo.a.e(r2, this);
    L15:
        ScreenLivePlayHandler r3 = this.f;
        if (r3 == null) goto L18;
        r3.n();
    L18:
        this.f = null;
        this.d = null;
    }

    @KvoMethodAnnotation(name = "Kvo_live_status", sourceClass = ScreenLivePluginData.class)
    public final void onLiveStatusChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        StringBuilder r4 = new StringBuilder();
        r4.append("onLiveStatusChange change:");
        ScreenLivePluginData r0 = this.d;
        Long r1 = null;
        if (r0 == null) goto L5;
        Integer r2 = Integer.valueOf(r0.getLiveStatus());
    L6:
        r4.append(r2);
        r4.append(", uid:");
        ScreenLivePluginData r5 = this.d;
        if (r5 == null) goto L9;
        r1 = Long.valueOf(r5.getLivingUid());
    L9:
        r4.append(r1);
        com.yy.base.logger.m.l("AudienceLiveHandler", r4.toString(), new Object[0]);
        i();
        return;
    L5:
        r2 = null;
        goto L6
    }
}
