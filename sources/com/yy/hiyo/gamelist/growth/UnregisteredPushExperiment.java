package com.yy.hiyo.gamelist.growth;

import android.content.Context;
import android.content.Intent;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.push.NotificationManager;
import com.yy.appbase.push.PushNotificationData;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.gamelist.desktopredpoint.r;
import com.yy.hiyo.login.account.AccountInfo;
import ikxd.msg.PushPayloadType;
import ikxd.msg.PushSourceType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class UnregisteredPushExperiment extends AbsExperiment {

    @NotNull
    public static final a q = null;

    @Nullable
    private PushNotificationData l;

    @Nullable
    private JSONObject m;
    private boolean n;
    private boolean o;
    private boolean p;

    @GrowthExperimentCreator
    public static final class UnregisteredPushExperimentCreator extends com.yy.appbase.growth.d {
        public UnregisteredPushExperimentCreator() {
            m("UnregisteredPush");
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new UnregisteredPushExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return false;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
            if (r0 == null) goto L5;
            long r3 = r0.uuid;
        L7:
            if (r3 <= 0) goto L9;
        L11:
            return false;
        L9:
            if (com.yy.hiyo.login.account.m.w() > 0) goto L11;
            return true;
        L5:
            r3 = 0;
            goto L7
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        q = new a(null);
    }

    public UnregisteredPushExperiment() {
    }

    public static /* synthetic */ void S(Ref$ObjectRef r0, Function1 r1) {
        b0(r0, r1);
    }

    public static /* synthetic */ void T(Function1 r0, Ref$ObjectRef r1) {
        c0(r0, r1);
    }

    public static /* synthetic */ void U(JSONObject r0) {
        h0(r0);
    }

    public static final /* synthetic */ void V(UnregisteredPushExperiment r0, Context r1) {
        r0.Y(r1);
    }

    public static final /* synthetic */ void W(UnregisteredPushExperiment r0, JSONObject r1) {
        r0.g0(r1);
    }

    public static final /* synthetic */ void X(UnregisteredPushExperiment r0, Context r1, long r2) {
        r0.i0(r1, r2);
    }

    private final void Y(Context r11) {
        com.yy.base.logger.m.l("UnregisteredPush", "checkOnAlarm, show notification", new Object[0]);
        JSONObject r9 = com.yy.base.utils.json.a.e();
        r9.put("push_id", 2019);
        r9.put("style", 16);
        r9.put("suspend_flag", 1);
        r9.put("type", PushPayloadType.kPushPayloadAutoGuestLogin.getValue());
        PushSourceType r8 = PushSourceType.kPushSourceUnregUserSocial;
        Intrinsics.checkNotNullExpressionValue(r9, "payloadJson");
        PushNotificationData r1 = new PushNotificationData(2019, "512", r8, r9).c0(r11.getString(R.string.unregistered_push_content), r11.getString(R.string.unregistered_push_title), "https://o-static.ihago.net/ikxd/29737d96fb6e4248923e8abab3e83306/2.png");
        NotificationManager.Instance.showNotification(r11, r1);
        this.l = r1;
        r.i().t(1);
        this.p = true;
        a0(new UnregisteredPushExperiment$checkOnAlarm$1(this));
        this.n = false;
    }

    private final void Z() {
        com.yy.base.logger.m.l("UnregisteredPush", "enter experiment", new Object[0]);
        r.i().t(1);
        this.o = true;
        a0(new UnregisteredPushExperiment$enter$1(this));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object, org.json.JSONObject] */
    private final void a0(final Function1<? super JSONObject, Unit> r3) {
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        ?? r1 = this.m;
        r0.element = r1;
        if (r1 == 0) goto L5;
        r3.invoke(r1);
        return;
    L5:
        u.q(new l(r0, r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void b0(final Ref$ObjectRef r7, final Function1 r8) {
        Intrinsics.checkNotNullParameter(r7, "$noticeJson");
        Intrinsics.checkNotNullParameter(r8, "$callback");
        String r0 = d1.o("key_unregistered_push_notice");
        com.yy.base.logger.m.l("UnregisteredPush", "findLastNoticeJson: " + r0, new Object[0]);
        long r3 = System.currentTimeMillis();
        Intrinsics.checkNotNullExpressionValue(r0, "lastNoticeString");
        if (r0.length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        JSONObject r2 = com.yy.base.utils.json.a.e();
        r2.put("triggerTime", r3 + 300000);
        r2.put("triggerDone", false);
        T r4 = r2;
    L9:
        r7.element = r4;
        u.W(new m(r8, r7));
        return;
    L8:
        r4 = com.yy.base.utils.json.a.f(r0);
        goto L9
    L5:
        r1 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void c0(Function1 r1, Ref$ObjectRef r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "$noticeJson");
        JSONObject r3 = (JSONObject) r2.element;
        if (r3 != null) goto L5;
        return;
    L5:
        r1.invoke(r3);
    }

    private final void d0(Context r4) {
        com.yy.base.logger.m.l("UnregisteredPush", "handleLogin", new Object[0]);
        if (this.o == false) goto L5;
        r.i().v(-1);
    L5:
        com.yy.hiyo.gamelist.base.alerm.f.a.d(r4, "action_alarm_unregistered_push", 21);
        PushNotificationData r5 = this.l;
        if (r5 == null) goto L8;
        NotificationManager.Instance.cancelNotification(r5);
    L8:
        K();
    }

    private final void e0(Context r6, JSONObject r7) {
        if (r7 != null) goto L17;
        return;
    L17:
        long r1 = r7.optLong("push_id", 0);     // Catch: Exception -> L14
        int r8 = r7.optInt("push_source", 0);     // Catch: Exception -> L14
        com.yy.base.logger.m.l("UnregisteredPush", "handlePush pushId: " + r1 + ", pushSource: " + r8, new Object[0]);     // Catch: Exception -> L14
        if (r8 == PushSourceType.kPushSourceUnregUserSocial.getValue()) goto L9;
        return;
    L9:
        if (r1 == 2019) goto L11;
        return;
    L11:
        if (this.p == false) goto L21;
        r.i().t(-1);     // Catch: Exception -> L14
        return;
    L21:
        return;
    L14:
        e = move-exception;
        com.yy.base.logger.m.c("UnregisteredPush", "handlePush error", e, new Object[0]);
    }

    private final boolean f0(Intent r5) {
        if (r5 == null) goto L5;
        String r1 = r5.getAction();
    L7:
        if (Intrinsics.c(r1, "yylitepushinfo") == true) goto L22;
    L21:
        return false;
    L22:
    L19:
        e = move-exception;
        com.yy.base.logger.m.c("UnregisteredPush", "isUnregisteredPushIntent error", e, new Object[0]);
        goto L21
    L9:
        if (r5.hasExtra("payload") == false) goto L21;
        String r6 = r5.getStringExtra("payload");     // Catch: Exception -> L19
        if (r6 != null) goto L13;
        r6 = "";
    L13:
        JSONObject r7 = com.yy.base.utils.json.a.f(r6);     // Catch: Exception -> L19
        int r0 = r7.optInt("push_source", 0);     // Catch: Exception -> L19
        int r8 = r7.optInt("type", 0);     // Catch: Exception -> L19
        if (r0 != PushSourceType.kPushSourceUnregUserSocial.getValue()) goto L21;
        if (r8 != PushPayloadType.kPushPayloadAutoGuestLogin.getValue()) goto L21;
        return true;
    L5:
        r1 = null;
        goto L7
    }

    private final void g0(final JSONObject r2) {
        this.m = r2;
        u.q(new k(r2));
    }

    private static final void h0(JSONObject r1) {
        Intrinsics.checkNotNullParameter(r1, "$noticeJson");
        d1.y("key_unregistered_push_notice", r1.toString());
    }

    private final void i0(Context r10, long r11) {
        com.yy.base.logger.m.l("UnregisteredPush", "startAlarm delay: " + r11, new Object[0]);
        com.yy.hiyo.gamelist.base.alerm.f.a.k(r10, "action_alarm_unregistered_push", r11, 21);
        this.n = true;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        int r0 = r4.what;
        if (r0 != com.yy.appbase.growth.l.b) goto L10;
        Context r1 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");
        Object r5 = r4.obj;
        if ((r5 instanceof JSONObject) == false) goto L7;
        JSONObject r6 = (JSONObject) r5;
    L8:
        e0(r1, r6);
        return;
    L7:
        r6 = null;
        goto L8
    L10:
        if (r0 != com.yy.appbase.growth.l.c) goto L14;
        Context r7 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r7, "sApplicationContext");
        Y(r7);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        Intent r2 = null;
        if (r4.what != com.yy.appbase.growth.l.a) goto L9;
        Object r5 = r4.obj;
        if ((r5 instanceof Intent) == false) goto L8;
        r2 = (Intent) r5;
    L8:
        return Boolean.valueOf(f0(r2));
    L9:
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        int r3 = r2.a;
        if (r3 != a0.v) goto L6;
        Z();
        return;
    L6:
        if (r3 != a0.w) goto L10;
        Context r4 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r4, "sApplicationContext");
        d0(r4);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
        com.yy.base.logger.m.l("UnregisteredPush", "onRecycle", new Object[0]);
        this.l = null;
    }
}
