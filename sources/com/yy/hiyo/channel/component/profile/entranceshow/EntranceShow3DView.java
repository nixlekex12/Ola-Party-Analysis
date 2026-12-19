package com.yy.hiyo.channel.component.profile.entranceshow;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.duowan.hiyo.soloshow.base.SoloPageData;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.soloshow.EnterShowType;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class EntranceShow3DView extends YYConstraintLayout {

    @NotNull
    public static final a o = null;
    private long d;
    private long f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final com.duowan.hiyo.soloshow.base.e h;

    @Nullable
    private Function0<Unit> i;
    private com.yy.hiyo.channel.component.profile.entranceshow.data.a j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final com.duowan.hiyo.soloshow.base.a l;
    private boolean m;

    @NotNull
    private final Runnable n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.duowan.hiyo.soloshow.base.a {
        final /* synthetic */ EntranceShow3DView a;

        b(EntranceShow3DView r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.soloshow.base.a
        public void a(@NotNull com.duowan.hiyo.soloshow.base.b r6) {
            Intrinsics.checkNotNullParameter(r6, "status");
            if (r6.b() != 0) goto L8;
            if (Intrinsics.c(r6.a(), "EntranceShow3DView") == false) goto L8;
            com.yy.base.logger.m.l("EntranceShow3DView", "onNotify start play", new Object[0]);
            EntranceShow3DView.y3(this.a, System.currentTimeMillis());
        L8:
            if (r6.b() == 1) goto L10;
            return;
        L10:
            if (Intrinsics.c(r6.a(), "EntranceShow3DView") == false) goto L14;
            EntranceShow3DView.w3(this.a);
            EntranceShow3DView.t3(this.a);
            com.yy.base.logger.m.l("EntranceShow3DView", "onNotify finish play", new Object[0]);
            EntranceShow3DView.v3(this.a);
            EntranceShow3DView.u3(this.a);
            return;
        }
    }

    static {
        o = new a(null);
    }

    @JvmOverloads
    public EntranceShow3DView(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, 0, 6, null);
    }

    @JvmOverloads
    public EntranceShow3DView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public EntranceShow3DView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.g = new com.yy.base.event.kvo.helper.a(this);
        this.h = (com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class);
        this.k = kotlin.k.b(EntranceShow3DView$deviceMap$2.INSTANCE);
        this.l = new b(this);
        this.n = new com.yy.hiyo.channel.component.profile.entranceshow.a(this);
    }

    public /* synthetic */ EntranceShow3DView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void B3() {
        com.yy.yylite.commonbase.hiido.i.J("soloshow/voiceRoom", 0, "1", getDeviceMap());
    }

    private final void C3() {
        if (this.d <= 0) goto L6;
        com.yy.yylite.commonbase.hiido.i.J("soloshow/voiceRoomExitCompleted", System.currentTimeMillis() - this.d, "0", getDeviceMap());
        return;
    }

    private final void D3() {
        if (this.d <= 0) goto L6;
        com.yy.yylite.commonbase.hiido.i.J("soloshow/voiceRoomLoadCompleted", System.currentTimeMillis() - this.d, "0", getDeviceMap());
        return;
    }

    private final void H3() {
        M3();
        Function0<Unit> r0 = this.i;
        if (r0 == null) goto L5;
        r0.invoke();
    L5:
        this.m = true;
        com.yy.base.taskexecutor.u.Y(this.n);
        this.h.U0("EntranceShow3DView");
        this.h.kz("EntranceShow3DView", new com.yy.hiyo.channel.component.profile.entranceshow.b(this));
        this.g.a();
    }

    private static final void J3(EntranceShow3DView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.C3();
    }

    private final void K3() {
        if (this.f <= 0) goto L6;
        com.yy.yylite.commonbase.hiido.i.J("soloshow/voiceRoomPlayDur", System.currentTimeMillis() - this.f, "0", getDeviceMap());
        return;
    }

    private final void M3() {
        if (this.d <= 0) goto L6;
        com.yy.yylite.commonbase.hiido.i.J("soloshow/voiceRoomExit", System.currentTimeMillis() - this.d, "0", getDeviceMap());
        return;
    }

    private final void N3(AbsChannelWindow r11) {
        P3();
        this.d = System.currentTimeMillis();
        this.g.d(this.h.l1("EntranceShow3DView"));
        com.duowan.hiyo.soloshow.base.e r3 = this.h;
        SoloShowType r0 = SoloShowType.OnlyEnterShow;
        com.yy.hiyo.channel.component.profile.entranceshow.data.a r1 = this.j;
        if (r1 != null) goto L5;
        Intrinsics.x(RemoteMessageConst.DATA);
        r1 = null;
    L5:
        com.duowan.hiyo.soloshow.base.g r4 = new com.duowan.hiyo.soloshow.base.g(r0, r1.a, "EntranceShow3DView");
        r4.v(true);
        r4.z(false);
        r4.s(SoloShowEntrance.VoiceRoom);
        r4.B(true);
        e0 r6 = r11.getPanelLayer();
        Intrinsics.checkNotNullExpressionValue(r6, "channelWindow.panelLayer");
        com.duowan.hiyo.soloshow.base.e.a.a(r3, r4, this, r6, null, 8, null);
        com.yy.base.taskexecutor.u.X(this.n, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }

    private final void O3() {
        this.h.j0("EntranceShow3DView", this.l);
        com.duowan.hiyo.soloshow.base.e r3 = this.h;
        EnterShowType r5 = EnterShowType.PARTY_2D;
        com.yy.hiyo.channel.component.profile.entranceshow.data.a r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x(RemoteMessageConst.DATA);
        r0 = null;
    L5:
        r3.y2("EntranceShow3DView", r5, r0.a, "EntranceShow3DView");
    }

    private final void P3() {
        com.yy.yylite.commonbase.hiido.i.J("soloshow/voiceRoom", 0, "0", getDeviceMap());
    }

    private static final void Q3(EntranceShow3DView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.m == true) goto L6;
        r1.H3();
        r1.B3();
        return;
    }

    private final Map<String, String> getDeviceMap() {
        return (Map) this.k.getValue();
    }

    public static /* synthetic */ void r3(EntranceShow3DView r0) {
        Q3(r0);
    }

    public static /* synthetic */ void s3(EntranceShow3DView r0) {
        J3(r0);
    }

    public static final /* synthetic */ void t3(EntranceShow3DView r0) {
        r0.z3();
    }

    public static final /* synthetic */ void u3(EntranceShow3DView r0) {
        r0.B3();
    }

    public static final /* synthetic */ void v3(EntranceShow3DView r0) {
        r0.H3();
    }

    public static final /* synthetic */ void w3(EntranceShow3DView r0) {
        r0.K3();
    }

    public static final /* synthetic */ void y3(EntranceShow3DView r0, long r1) {
        r0.f = r1;
    }

    private final void z3() {
        if (this.d <= 0) goto L6;
        com.yy.yylite.commonbase.hiido.i.J("soloshow/voiceRoomPlayCompleted", System.currentTimeMillis() - this.d, "0", getDeviceMap());
        return;
    }

    public final void L3(@NotNull com.yy.hiyo.channel.component.profile.entranceshow.data.a r2, @NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "notify");
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.j = r2;
        this.i = r3;
        AbstractWindow r4 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f();
        if ((r4 instanceof AbsChannelWindow) == false) goto L5;
        AbsChannelWindow r5 = (AbsChannelWindow) r4;
    L6:
        if (r5 == null) goto L8;
        N3(r5);
        return;
    L8:
        H3();
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Nullable
    public final Function0<Unit> getOnFinishCallback() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_solo_page_load_game_completed", sourceClass = SoloPageData.class)
    public final void loadGameCompleted(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (this.h.l1("EntranceShow3DView").getLoadGameCompleted() == false) goto L6;
        D3();
        O3();
        return;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r1) {
        return true;
    }

    public final void setOnFinishCallback(@Nullable Function0<Unit> r1) {
        this.i = r1;
    }
}
