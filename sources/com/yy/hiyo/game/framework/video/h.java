package com.yy.hiyo.game.framework.video;

import android.graphics.Point;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.j;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.framework.core.player.u;
import com.yy.hiyo.videorecord.s;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class h extends k implements i, com.yy.hiyo.videorecord.h {

    @NotNull
    public static final a h = null;

    @Nullable
    private ViewGroup a;

    @NotNull
    private final u b;

    @NotNull
    private final com.yy.hiyo.game.framework.msg.controller.a c;

    @NotNull
    private final Map<Long, com.yy.hiyo.videorecord.i> d;

    @NotNull
    private final j f;

    @Nullable
    private GameInfo g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public h(@NotNull m r2, @NotNull com.yy.hiyo.game.framework.msg.controller.a r3, @NotNull u r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "notifyGameRouter");
        Intrinsics.checkNotNullParameter(r4, "mCallback");
        super(r2);
        this.b = r4;
        this.c = r3;
        this.d = new LinkedHashMap();
        j r5 = com.yy.base.taskexecutor.u.k();
        Intrinsics.checkNotNullExpressionValue(r5, "createAQueueExcuter()");
        this.f = r5;
    }

    private final void AO(Runnable r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        this.f.execute(r4, 0);
    }

    private final String BO(Object... r8) {
        if (r8.length != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L10;
        return "{}";
    L10:
        if ((r8.length % 2) != 0) goto L12;
        boolean r1 = true;
    L13:
        if (r1 == false) goto L24;
        JSONObject r2 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L20
        int r4 = 0;
    L16:
        if (r4 >= (r8.length - 1)) goto L18;
        r2.put(r8[r4].toString(), r8[r4 + 1]);     // Catch: JSONException -> L20
        r4 = r4 + 2;     // Catch: JSONException -> L20
        goto L16
    L18:
        String r9 = r2.toString();     // Catch: JSONException -> L20
        Intrinsics.checkNotNullExpressionValue(r9, "jsonObject.toString()");     // Catch: JSONException -> L20
        return r9;
    L20:
        e = move-exception;
        com.yy.base.logger.m.c("GameVideoController", "formatJson", e, new Object[0]);
        return "{}";
    L24:
        throw new IllegalArgumentException("format json params is illegal".toString());
    L12:
        r1 = false;
        goto L13
    L5:
        r0 = false;
        goto L7
    }

    private final ViewGroup CO(ViewGroup r4) {
        ViewGroup r0 = this.a;
        if (r0 == null) goto L17;
        if (r0 != null) goto L6;
    L16:
        this.a = null;
        goto L17
    L6:
        if (r0.getParent() == null) goto L16;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L16;
        throw e;
    L17:
        this.a = new YYFrameLayout(this.mContext);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, -1);
        r2.gravity = 8388611;
        ViewGroup r3 = this.a;
        if (r3 == null) goto L21;
        r3.setLayoutParams(r2);
    L21:
        r4.addView(this.a);
        ViewGroup r5 = this.a;
        Intrinsics.e(r5);
        return r5;
    }

    private final int DO(com.yy.hiyo.game.framework.video.videohandlers.f.b r2) {
        String r3 = r2.f();
        if (Intrinsics.c(r3, "fill") == false) goto L6;
        return 1;
    L6:
        if (Intrinsics.c(r3, "contain") == false) goto L8;
        return 2;
    L8:
        return 0;
    }

    private static final void FO(h r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.c.c(r3.BO(new Object[]{"code", 0}), AppNotifyGameDefine.ErrorVideo, r4);
    }

    private static final void IO(h r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.c.c(r3.BO(new Object[]{"code", 0}), AppNotifyGameDefine.LoadingVideo, r4);
    }

    private static final void KO(h r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.c.c(r3.BO(new Object[]{"code", 0}), AppNotifyGameDefine.PauseVideo, r4);
    }

    private static final void MO(h r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.c.c(r3.BO(new Object[]{"code", 0}), AppNotifyGameDefine.StopVideo, r4);
    }

    private static final void OO(h r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.c.c(r3.BO(new Object[]{"code", 0}), AppNotifyGameDefine.StartVideo, r4);
    }

    private static final void QO(h r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.c.c(r3.BO(new Object[]{"code", 0}), AppNotifyGameDefine.ResumeVideo, r4);
    }

    private static final void RO(h r1, com.yy.hiyo.game.framework.video.videohandlers.f.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ViewGroup r0 = r1.b.FL();
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r1.SO(r0, r2);
        return;
    L8:
        return;
    }

    private final void SO(ViewGroup r11, com.yy.hiyo.game.framework.video.videohandlers.f.b r12) {
        com.yy.hiyo.videorecord.base.a r2 = new com.yy.hiyo.videorecord.base.a();
        r2.b = r12.h();
        r2.c = r12.b();
        Point r4 = new Point(r12.i(), r12.j());
        if (this.d.containsKey(Long.valueOf(r12.c())) == false) goto L8;
        com.yy.hiyo.videorecord.i r0 = this.d.get(Long.valueOf(r12.c()));
        if (r0 == null) goto L7;
        r0.N5();
    L7:
        this.d.remove(Long.valueOf(r12.c()));
    L8:
        c0 r1 = getServiceManager();
        String r7 = null;
        if (r1 == null) goto L11;
        s r3 = (s) r1.U(s.class);
    L12:
        Intrinsics.e(r3);
        com.yy.hiyo.videorecord.i r13 = r3.Gt(this, r2, r12.e(), r4, CO(r11), Long.valueOf(r12.c()));
        Map<Long, com.yy.hiyo.videorecord.i> r5 = this.d;
        Long r6 = Long.valueOf(r12.c());
        Intrinsics.checkNotNullExpressionValue(r13, "gameView");
        r5.put(r6, r13);
        int r8 = DO(r12);
        int r9 = 0;
        if (TextUtils.isEmpty(r12.g()) == false) goto L15;
        com.yy.base.logger.m.l("GameVideoController", "error! reallyPlay src is empty", new Object[0]);
        return;
    L15:
        String r10 = r12.g();
        int r14 = 100;
        if (r12.a() != 2) goto L24;
        StringBuilder r15 = new StringBuilder();
        GameInfo r16 = this.g;
        if (r16 == null) goto L20;
        r7 = r16.gid;
    L20:
        if (r7 != null) goto L22;
        r7 = "";
    L22:
        r15.append(com.yy.hiyo.game.framework.engine.b.f(r7));
        r15.append(r12.g());
        r10 = r15.toString();
        r14 = 2;
    L24:
        if (r12.d() == false) goto L26;
        r9 = -1;
    L26:
        r13.ac(r10, r8, r9, r14);
        return;
    L11:
        r3 = null;
        goto L12
    }

    public static /* synthetic */ void tO(h r0, com.yy.hiyo.game.framework.video.videohandlers.f.b r1) {
        RO(r0, r1);
    }

    public static /* synthetic */ void uO(h r0, long r1) {
        QO(r0, r1);
    }

    public static /* synthetic */ void vO(h r0, long r1) {
        OO(r0, r1);
    }

    public static /* synthetic */ void wO(h r0, long r1) {
        FO(r0, r1);
    }

    public static /* synthetic */ void xO(h r0, long r1) {
        IO(r0, r1);
    }

    public static /* synthetic */ void yO(h r0, long r1) {
        KO(r0, r1);
    }

    public static /* synthetic */ void zO(h r0, long r1) {
        MO(r0, r1);
    }

    public void EO(final long r3) {
        AO(new f(this, r3));
        com.yy.base.logger.m.l("GameVideoController", "error id " + r3, new Object[0]);
    }

    public void GO(long r3) {
        com.yy.base.logger.m.l("GameVideoController", "firstFrame id " + r3, new Object[0]);
    }

    @Override // com.yy.hiyo.videorecord.h
    public /* bridge */ /* synthetic */ void H7(Long r3) {
        HO(r3.longValue());
    }

    public void HO(final long r3) {
        AO(new e(this, r3));
        com.yy.base.logger.m.l("GameVideoController", "loading id " + r3, new Object[0]);
    }

    @Override // com.yy.hiyo.videorecord.h
    public /* bridge */ /* synthetic */ void Hr(Long r3) {
        NO(r3.longValue());
    }

    public void JO(final long r3) {
        AO(new d(this, r3));
        com.yy.base.logger.m.l("GameVideoController", "pausing id " + r3, new Object[0]);
    }

    public void LO(final long r3) {
        this.d.remove(Long.valueOf(r3));
        AO(new b(this, r3));
        com.yy.base.logger.m.l("GameVideoController", "onPlayerPlayCompletion id " + r3, new Object[0]);
    }

    @Override // com.yy.hiyo.videorecord.h
    public /* bridge */ /* synthetic */ void Mu(Long r3) {
        LO(r3.longValue());
    }

    @Override // com.yy.hiyo.videorecord.h
    public /* bridge */ /* synthetic */ void My(Long r3) {
        GO(r3.longValue());
    }

    public void NO(final long r3) {
        AO(new c(this, r3));
        com.yy.base.logger.m.l("GameVideoController", "playing id " + r3, new Object[0]);
    }

    public void PO(final long r3) {
        AO(new com.yy.hiyo.game.framework.video.a(this, r3));
        com.yy.base.logger.m.l("GameVideoController", "resume id " + r3, new Object[0]);
    }

    @Override // com.yy.hiyo.videorecord.h
    public /* bridge */ /* synthetic */ void Ro(Long r3) {
        PO(r3.longValue());
    }

    public final void TO(@Nullable GameInfo r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.game.framework.video.i
    public void cL(long r2, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.videorecord.i r5 = this.d.get(Long.valueOf(r2));
        if (r5 == null) goto L5;
        r5.e2();
    L5:
        this.d.remove(Long.valueOf(r2));
    }

    @Override // com.yy.hiyo.game.framework.video.i
    public void dC(long r2, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.videorecord.i r3 = this.d.get(Long.valueOf(r2));
        if (r3 == null) goto L6;
        r3.B2();
        return;
    }

    @Override // com.yy.hiyo.videorecord.h
    public /* bridge */ /* synthetic */ void fr(Long r3) {
        JO(r3.longValue());
    }

    @Override // com.yy.hiyo.game.framework.video.i
    public void hh(long r2, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.videorecord.i r3 = this.d.get(Long.valueOf(r2));
        if (r3 == null) goto L6;
        r3.C4();
        return;
    }

    @Override // com.yy.hiyo.videorecord.h
    public /* bridge */ /* synthetic */ void qa(Long r3) {
        EO(r3.longValue());
    }

    @Override // com.yy.hiyo.game.framework.video.i
    public void zB(@Nullable final com.yy.hiyo.game.framework.video.videohandlers.f.b r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        StringBuilder r5 = new StringBuilder();
        r5.append("play id ");
        if (r3 == null) goto L5;
        Long r0 = Long.valueOf(r3.c());
    L6:
        r5.append(r0);
        com.yy.base.logger.m.l("GameVideoController", r5.toString(), new Object[0]);
        com.yy.base.taskexecutor.u.W(new g(this, r3));
        return;
    L5:
        r0 = null;
        goto L6
    }
}
