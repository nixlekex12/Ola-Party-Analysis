package com.yy.hiyo.channel.module.secretcall.secretvoice;

import android.app.Activity;
import android.content.Context;
import android.media.MediaPlayer;
import android.os.Message;
import android.os.Vibrator;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.appbase.unifyconfig.config.xa;
import com.yy.appbase.web.h;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.q1;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.module.secretcall.o;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.im.v;
import com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom;
import com.yy.hiyo.voice.base.roomvoice.e;
import com.yy.mediaservice.l0;
import com.yy.mediaservice.x;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a h = null;

    @NotNull
    private final o a;

    @NotNull
    private final com.yy.hiyo.channel.secretcall.a b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @Nullable
    private e<AbsVoiceRoom> d;

    @Nullable
    private MediaPlayer e;

    @NotNull
    private final List<Integer> f;

    @NotNull
    private final List<Integer> g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.secretcall.secretvoice.b$b, reason: collision with other inner class name */
    public static final class C1536b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ b a;

        C1536b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            if (b.b(this.a) == null) goto L8;
            e r3 = b.b(this.a);
            Intrinsics.e(r3);
            if (r3.a == 0) goto L9;
            e r4 = b.b(this.a);
            Intrinsics.e(r4);
            r4.a.changeMicStatus(true);
            return;
        L9:
            return;
        }
    }

    public static final class c implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ b a;
        final /* synthetic */ boolean b;

        c(b r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            if (b.b(this.a) == null) goto L10;
            e r3 = b.b(this.a);
            Intrinsics.e(r3);
            if (r3.a == 0) goto L11;
            e r4 = b.b(this.a);
            Intrinsics.e(r4);
            if (r4.a.mMyStatus.isMicOpen() == true) goto L12;
            e r5 = b.b(this.a);
            Intrinsics.e(r5);
            r5.a.changeMicStatus(this.b);
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    public static final class d implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ b a;
        final /* synthetic */ String b;

        d(b r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "filePath");
            b.c(this.a, r3, this.b);
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }
    }

    static {
        h = new a(null);
    }

    public b(@NotNull o r3) {
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        this.a = r3;
        com.hgrouter.service.b r4 = ServiceManagerProxy.getService(com.yy.hiyo.channel.secretcall.a.class);
        Intrinsics.checkNotNullExpressionValue(r4, "getService(ISecretCallService::class.java)");
        com.yy.hiyo.channel.secretcall.a r5 = (com.yy.hiyo.channel.secretcall.a) r4;
        this.b = r5;
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.c = r0;
        this.f = new ArrayList();
        this.g = new ArrayList();
        r0.d(r5.a());
    }

    public static /* synthetic */ void a(b r0, boolean r1, boolean r2) {
        k(r0, r1, r2);
    }

    public static final /* synthetic */ e b(b r0) {
        return r0.d;
    }

    public static final /* synthetic */ void c(b r0, String r1, String r2) {
        r0.q(r1, r2);
    }

    private final void d(e<AbsVoiceRoom> r3) {
        if (r3 == null) goto L4;
        Object r0 = r3.a;
    L5:
        if (r0 == null) goto L8;
        m.o();
        com.yy.base.event.kvo.a.a(r3.a.mMyStatus, this, "onMyMicStatusChange");
        com.yy.base.event.kvo.a.a(r3.a.mOtherStatus, this, "onOtherMicStatusChange");
        com.yy.base.event.kvo.a.a(r3.a.mMyStatus, this, "onMyTxQualityChange");
        com.yy.base.event.kvo.a.a(r3.a.mOtherStatus, this, "onOtherTxQualityChange");
        return;
    L8:
        return;
    L4:
        r0 = null;
        goto L5
    }

    private final void f(int r8, List<Integer> r9, boolean r10) {
        if (r8 >= 0) goto L4;
        return;
    L4:
        com.yy.hiyo.channel.module.secretcall.d r0 = com.yy.hiyo.channel.module.secretcall.d.a;
        long r1 = this.b.fj();
        if (r10 == false) goto L7;
        r0.c(r1, r8);
    L8:
        xa.a r2 = xa.b;
        int r3 = r2.b();
        int r4 = r2.a();
        long r5 = r2.c();
        if (r8 < r3) goto L22;
        r9.add(Integer.valueOf(r8));
        if (r9.size() >= r4) goto L13;
        return;
    L13:
        if (((System.currentTimeMillis() - d1.n("key_secret_call_net_quality_show_time", 0)) / ((long) 1000)) <= r5) goto L22;
        Context r6 = this.a.getContext();
        if (r10 == false) goto L17;
        int r7 = R.string.tip_secret_call_net_my;
    L18:
        ToastUtils.m(r6, r7, 0);
        d1.x("key_secret_call_net_quality_show_time", System.currentTimeMillis());
        com.yy.hiyo.channel.module.secretcall.d r11 = com.yy.hiyo.channel.module.secretcall.d.a;
        if (r10 == false) goto L21;
        r11.e();
        goto L22
    L21:
        r11.f();
        goto L22
    L17:
        r7 = R.string.tip_secret_call_net_other;
    L22:
        r9.clear();
        return;
    L7:
        r0.d(r1, r8);
        goto L8
    }

    private final void i(boolean r6, boolean r7) {
        m.l("SecretCallVoicePresenter", "handleMicBtnClick isInMultiRoom:" + r6, new Object[0]);
        if (r6 == true) goto L14;
        e<AbsVoiceRoom> r8 = this.d;
        if (r8 == null) goto L14;
        Intrinsics.e(r8);
        if (r8.a == 0) goto L14;
        m.l("SecretCallVoicePresenter", "handleMicBtnClick match:" + r7, new Object[0]);
        if (r7 == false) goto L12;
        Context r9 = this.a.getContext();
        Intrinsics.f(r9, "null cannot be cast to non-null type android.app.Activity");
        com.yy.appbase.permission.helper.e.J((Activity) r9, new c(this, r7));
        return;
    L12:
        e<AbsVoiceRoom> r10 = this.d;
        Intrinsics.e(r10);
        r10.a.changeMicStatus(r7);
        return;
    L14:
        m.l("SecretCallVoicePresenter", "handleMicBtnClick joinRoom", new Object[0]);
        e r11 = ((com.yy.hiyo.voice.base.roomvoice.b) h().U(com.yy.hiyo.voice.base.roomvoice.b.class)).Ia(v.e(com.yy.appbase.account.b.n(), this.b.fj()), 13, null);
        this.d = r11;
        d(r11);
        Context r12 = this.a.getContext();
        Intrinsics.f(r12, "null cannot be cast to non-null type android.app.Activity");
        com.yy.appbase.permission.helper.e.J((Activity) r12, new C1536b(this));
    }

    private static final void k(b r1, boolean r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r3 == false) goto L6;
        r1.i(true, r2);
        return;
    }

    private final void l(boolean r4) {
        String r5 = new JSONObject(j0.e(kotlin.o.a("micStatus", Boolean.valueOf(r4)))).toString();
        Intrinsics.checkNotNullExpressionValue(r5, "JSONObject(mapOf(\n      …pen\n        )).toString()");
        m.l("SecretCallVoicePresenter", "notify secret mic status: %s", new Object[]{r5});
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((h0) r0.U(h0.class)).Ih("", h.u, r5);
    }

    private final void m(boolean r4) {
        String r5 = new JSONObject(j0.e(kotlin.o.a("speakerStatus", Boolean.valueOf(r4)))).toString();
        Intrinsics.checkNotNullExpressionValue(r5, "JSONObject(mapOf(\n      …pen\n        )).toString()");
        m.l("SecretCallVoicePresenter", "notify secret speaker status: %s", new Object[]{r5});
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((h0) r0.U(h0.class)).Ih("", h.v, r5);
    }

    private final void q(String r2, String r3) {
        MediaPlayer r0 = this.e;     // Catch: Exception -> L16
        if (r0 == null) goto L5;
        r0.reset();     // Catch: Exception -> L16
    L5:
        MediaPlayer r1 = this.e;     // Catch: Exception -> L16
        if (r1 == null) goto L8;
        r1.setDataSource(r2);     // Catch: Exception -> L16
    L8:
        MediaPlayer r4 = this.e;     // Catch: Exception -> L16
        if (r4 == null) goto L11;
        r4.prepare();     // Catch: Exception -> L16
    L11:
        MediaPlayer r5 = this.e;     // Catch: Exception -> L16
        if (r5 == null) goto L14;
        r5.start();     // Catch: Exception -> L16
    L14:
        s(r3);     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        m.e("SecretCallVoicePresenter", e);
    }

    public final void e() {
        Context r0 = g.b;
        Intrinsics.checkNotNullExpressionValue(r0, "sApplicationContext");
        l0.c(r0);
        m(false);
    }

    public final void g() {
        this.d = null;
        MediaPlayer r1 = this.e;
        if (r1 == null) goto L5;
        r1.stop();
    L5:
        MediaPlayer r2 = this.e;
        if (r2 == null) goto L8;
        r2.release();
    L8:
        this.e = null;
        this.c.a();
        o();
        this.f.clear();
        this.g.clear();
        d1.x("key_secret_call_net_quality_show_time", 0);
    }

    @NotNull
    public final c0 h() {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.appbase.service.IServiceManager");
        return r0;
    }

    public final void j(final boolean r6) {
        m.l("SecretCallVoicePresenter", "switchMic turnOn:%b", new Object[]{Boolean.valueOf(r6)});
        l r0 = (l) ServiceManagerProxy.c().U(l.class);
        if (r0 == null) goto L7;
        j r1 = r0.T0();
        if (r1 == null) goto L7;
        String r2 = r1.e();
    L9:
        if (TextUtils.isEmpty(r2) == true) goto L15;
        m.l("SecretCallVoicePresenter", "matchSecret in channel:" + r2 + " exit first", new Object[0]);
        Message r3 = Message.obtain();
        if (com.yy.base.env.l.v0() == false) goto L13;
        int r4 = com.yy.framework.core.d.EXIT_ROOM;
    L14:
        r3.what = r4;
        r3.obj = new com.yy.hiyo.channel.module.secretcall.secretvoice.a(this, r6);
        com.yy.framework.core.v.r().v(r3);
        return;
    L13:
        r4 = com.yy.appbase.a.d.g;
        goto L14
    L15:
        m.l("SecretCallVoicePresenter", "matchSecret not in channel", new Object[0]);
        i(false, r6);
        return;
    L7:
        r2 = null;
        goto L9
    }

    public final void n() {
        this.c.d(this.b.a());
        this.e = new MediaPlayer();
    }

    public final void o() {
        Context r0 = g.b;
        Intrinsics.checkNotNullExpressionValue(r0, "sApplicationContext");
        l0.e(r0);
        m(true);
    }

    @KvoMethodAnnotation(name = "micOpen", sourceClass = RoomUserMicStatus.class, thread = 1)
    public final void onMyMicStatusChange(@Nullable com.yy.base.event.kvo.b r1) {
        if (r1 == null) goto L7;
        Boolean r2 = (Boolean) r1.o();
        if (r2 == null) goto L8;
        l(r2.booleanValue());
        return;
    L8:
        return;
    }

    @KvoMethodAnnotation(name = "txQuality", sourceClass = RoomUserMicStatus.class, thread = 1)
    public final void onMyTxQualityChange(@Nullable com.yy.base.event.kvo.b r3) {
        if (r3 == null) goto L7;
        Integer r4 = (Integer) r3.o();
        if (r4 == null) goto L8;
        f(r4.intValue(), this.f, true);
        return;
    L8:
        return;
    }

    @KvoMethodAnnotation(name = "micOpen", sourceClass = RoomUserMicStatus.class, thread = 1)
    public final void onOtherMicStatusChange(@Nullable com.yy.base.event.kvo.b r1) {
        if (r1 == null) goto L5;
        Boolean r2 = (Boolean) r1.o();
        return;
    }

    @KvoMethodAnnotation(name = "txQuality", sourceClass = RoomUserMicStatus.class, thread = 1)
    public final void onOtherTxQualityChange(@Nullable com.yy.base.event.kvo.b r3) {
        if (r3 == null) goto L7;
        Integer r4 = (Integer) r3.o();
        if (r4 == null) goto L8;
        f(r4.intValue(), this.g, false);
        return;
    L8:
        return;
    }

    public final void p(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "soundType");
        int r0 = r4.hashCode();
        if (r0 == (-977423767)) goto L15;
        if (r0 != 103668165) goto L7;
        r4.equals("match");
    L16:
        com.yy.hiyo.dyres.inner.d r1 = x2.V;
    L18:
        DyResLoader r2 = DyResLoader.a;
        Intrinsics.checkNotNullExpressionValue(r1, "fileName");
        r2.c(r1, new d(this, r4));
        return;
    L7:
        if (r0 != 1352226353) goto L16;
        if (r4.equals("countdown") == false) goto L16;
        r1 = x2.T;
        goto L18
    L15:
        if (r4.equals("public") == false) goto L16;
        r1 = x2.W;
        goto L18
    }

    public final void r(boolean r8) {
        if (r8 == false) goto L20;
        e<AbsVoiceRoom> r9 = this.d;
        if (r9 == null) goto L19;
        Intrinsics.e(r9);
        if (r9.a == 0) goto L19;
        e<AbsVoiceRoom> r10 = this.d;
        if (r10 == null) goto L18;
        T r11 = r10.a;
        if (r11 == 0) goto L18;
        String r12 = r11.mSessionId;
        if (r12 == null) goto L18;
        com.hgrouter.service.b r0 = h().U(x.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getServiceManager()\n    …diaComponent::class.java)");
        com.yy.mediaservice.room.a r13 = x.a.a((x) r0, r12, false, 2, null);
        if (r13 == null) goto L18;
        r13.U(1);
    L18:
        l(true);
        return;
    L19:
        j(true);
        return;
    L20:
        e<AbsVoiceRoom> r14 = this.d;
        if (r14 == null) goto L29;
        T r15 = r14.a;
        if (r15 == 0) goto L29;
        String r16 = r15.mSessionId;
        if (r16 == null) goto L29;
        com.hgrouter.service.b r1 = h().U(x.class);
        Intrinsics.checkNotNullExpressionValue(r1, "getServiceManager()\n    …diaComponent::class.java)");
        com.yy.mediaservice.room.a r17 = x.a.a((x) r1, r16, false, 2, null);
        if (r17 == null) goto L29;
        r17.d0(1);
    L29:
        l(false);
    }

    public final void s(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "soundType");
        Vibrator r0 = q1.p(this.a.getContext());
        if (r0 == null) goto L24;
        int r1 = r6.hashCode();
        if (r1 == (-977423767)) goto L20;
        if (r1 == 103668165) goto L16;
        if (r1 == 1352226353) goto L12;
    L21:
        r0.vibrate(new long[]{0, 1000}, -1);
        return;
    L12:
        if (r6.equals("countdown") == false) goto L21;
        r0.vibrate(new long[]{0, 500, 200, 500}, -1);
        return;
    L16:
        if (r6.equals("match") == false) goto L21;
        r0.vibrate(new long[]{0, 1000}, -1);
        return;
    L20:
        if (r6.equals("public") == false) goto L21;
        r0.vibrate(new long[]{0, 500}, -1);
        return;
    }
}
