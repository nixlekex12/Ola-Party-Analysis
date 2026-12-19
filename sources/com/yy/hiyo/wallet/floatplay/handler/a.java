package com.yy.hiyo.wallet.floatplay.handler;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.floatplay.PlayState;
import com.yy.hiyo.wallet.base.w;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.floatingwindow.EOriginType;
import net.ihago.money.api.floatingwindow.GetConfigReq;
import net.ihago.money.api.floatingwindow.GetConfigRes;
import net.ihago.money.api.floatingwindow.ReportUserMinimizeReq;
import net.ihago.money.api.floatingwindow.ReportUserMinimizeRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a extends com.yy.hiyo.wallet.floatplay.handler.b {

    @NotNull
    public static final b i = null;

    @NotNull
    private final g f;
    private boolean g;
    private boolean h;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.floatplay.handler.a$a, reason: collision with other inner class name */
    public static final class ViewOnTouchListenerC2477a implements View.OnTouchListener {
        ViewOnTouchListenerC2477a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@Nullable View r1, @Nullable MotionEvent r2) {
            return false;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c extends k<GetConfigRes> {
        final /* synthetic */ a g;

        c(a r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.d("FloatPlayBaseHandler", "reportMiniServer code: %d, msg: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetConfigRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            m.l("FloatPlayBaseHandler", "checkReportMiniServer code: %d, msg: %s", new Object[]{Long.valueOf(r3), r5});
            a r4 = this.g;
            Boolean r6 = r2.report_user_minimize;
            Intrinsics.checkNotNullExpressionValue(r6, "message.report_user_minimize");
            a.l(r4, r6.booleanValue());
            a.k(this.g);
        }
    }

    public static final class d extends k<ReportUserMinimizeRes> {
        d() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReportUserMinimizeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.d("FloatPlayBaseHandler", "reportMiniServer code: %d, msg: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ReportUserMinimizeRes) r1, r2, r4);
        }

        public void x(@NotNull ReportUserMinimizeRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            m.l("FloatPlayBaseHandler", "reportMiniServer code: %d, msg: %s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    static {
        i = new b(null);
    }

    public a(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.wallet.base.floatplay.a r3, @NotNull g r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r3, "startParam");
        Intrinsics.checkNotNullParameter(r4, "handlerCallback");
        super(r2, r3);
        this.f = r4;
        r2.setEnabled(true);
        r2.setOnTouchListener(new ViewOnTouchListenerC2477a());
    }

    public static final /* synthetic */ void k(a r0) {
        r0.o();
    }

    public static final /* synthetic */ void l(a r0, boolean r1) {
        r0.h = r1;
    }

    private final void m() {
        if (this.g == true) goto L5;
        this.g = true;
        GetConfigReq r0 = new GetConfigReq.Builder().build();
        r.o().M(r0, new c(this));
        return;
    L5:
        o();
    }

    private final void o() {
        if (this.h == true) goto L6;
        m.l("FloatPlayBaseHandler", "reportMiniServer", new Object[0]);
        return;
    L6:
        ReportUserMinimizeReq r0 = new ReportUserMinimizeReq.Builder().act_type(Integer.valueOf(EOriginType.EOriginTypeGame.getValue())).game_id(i().f()).build();
        r.o().M(r0, new d());
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void a() {
        super.a();
        v.r().e(w.c, i());
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void b() {
        super.b();
        v.r().e(w.a, i());
        m();
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void destroy() {
        if (d() == PlayState.STOP) goto L5;
        v.r().e(w.c, i());
    L5:
        super.destroy();
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void g() {
        if (d() != PlayState.PAUSE) goto L5;
        v.r().e(w.b, i());
    L5:
        super.g();
    }

    @NotNull
    protected final g n() {
        return this.f;
    }
}
