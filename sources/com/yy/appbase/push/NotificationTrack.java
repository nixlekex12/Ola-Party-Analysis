package com.yy.appbase.push;

import android.content.Context;
import com.yy.base.utils.r0;
import ikxd.msg.PushSourceType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class NotificationTrack {

    @NotNull
    public static final NotificationTrack a = null;

    @NotNull
    private static final ConcurrentHashMap<Long, Runnable> b = null;

    static {
        a = new NotificationTrack();
        b = new ConcurrentHashMap();
    }

    private NotificationTrack() {
    }

    @JvmStatic
    public static final void A(final int r2, @NotNull final PushNotificationData r3) {
        Intrinsics.checkNotNullParameter(r3, "pushData");
        com.yy.weight.extensions.k.u(a, new NotificationTrack$reportPushSdkShow$1(r3, r2));
    }

    @JvmStatic
    public static final void B(@Nullable final Context r2, @NotNull final t r3) {
        Intrinsics.checkNotNullParameter(r3, "pushDataParam");
        com.yy.weight.extensions.k.u(a, new NotificationTrack$reportPushShow$2(r2, r3));
    }

    @JvmStatic
    public static final void C(@Nullable Context r1, @NotNull final PushNotificationData r2) {
        Intrinsics.checkNotNullParameter(r2, "pushData");
        com.yy.weight.extensions.k.u(a, new NotificationTrack$reportPushShow$1(r2));
    }

    @JvmStatic
    public static final void D(@NotNull final PushNotificationData r2) {
        Intrinsics.checkNotNullParameter(r2, "pushData");
        com.yy.weight.extensions.k.u(a, new NotificationTrack$reportPushShowAgain$1(r2));
    }

    public static /* synthetic */ void a(long r0, PushNotificationData r2) {
        p(r0, r2);
    }

    public static final /* synthetic */ com.yy.yylite.commonbase.hiido.a b(NotificationTrack r0, PushNotificationData r1) {
        return r0.h(r1);
    }

    public static final /* synthetic */ void c(NotificationTrack r0, PushNotificationData r1) {
        r0.o(r1);
    }

    public static final /* synthetic */ void d(NotificationTrack r0, PushNotificationData r1) {
        r0.u(r1);
    }

    public static final /* synthetic */ void e(NotificationTrack r0, PushNotificationData r1) {
        r0.v(r1);
    }

    public static final /* synthetic */ void f(NotificationTrack r0, PushNotificationData r1) {
        r0.w(r1);
    }

    private final com.yy.yylite.commonbase.hiido.a g(com.yy.yylite.commonbase.hiido.a r3, PushNotificationData r4) {
        JSONObject r5 = r4.w();
        r3.p("temp_id", String.valueOf(r5.optInt("yycustompushtype")));
        r3.p("temp_id_large", String.valueOf(r5.optInt("yycustompushlargetype")));
        if (r5.optJSONObject("pushsdk") == null) goto L5;
        r3.p("lock_screen", String.valueOf(r5.optInt("lock")));
        r3.p("top", String.valueOf(r5.optInt("top")));
    L5:
        return r3;
    }

    private final com.yy.yylite.commonbase.hiido.a h(PushNotificationData r6) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("push_source", String.valueOf(r6.B().getValue())).p("notify_state", l.j());
        String r2 = "1";
        if (r0.a(com.yy.base.g.b) == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r3 = r0.p("switch_state", r1).p("push_position", r6.E()).p("push_id", String.valueOf(r6.z())).p("push_style", String.valueOf(r6.G())).p("jump_type", String.valueOf(r6.y())).p("localpush_id", String.valueOf(r6.s()));
        if (com.yy.base.g.t == false) goto L9;
        String r4 = "1";
    L10:
        com.yy.yylite.commonbase.hiido.a r5 = r3.p("app_foreground", r4).p("gid", r6.k()).p("msg_id", r6.t());
        if ((r6.A() instanceof a0) == false) goto L13;
        String r7 = "1";
    L14:
        com.yy.yylite.commonbase.hiido.a r8 = r5.p("show_priority", r7).p("push_type", String.valueOf(r6.C())).p("channel_type", String.valueOf(r6.l().getId()));
        if (r6.N() == true) goto L18;
        r2 = "0";
    L18:
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("offline_msg", r2).p("channel", r6.j());
        if (r6.h() == false) goto L21;
        String r10 = "local";
    L22:
        com.yy.yylite.commonbase.hiido.a r11 = r9.p("show_source", r10);
        if (r6.F().length() <= 0) goto L25;
        boolean r12 = true;
    L26:
        if (r12 == false) goto L28;
        r11.p("room_id", r6.F());
    L28:
        Intrinsics.checkNotNullExpressionValue(r11, "event");
        g(r11, r6);
        return r11;
    L25:
        r12 = false;
        goto L26
    L21:
        r10 = "sdk";
        goto L22
    L13:
        r7 = "0";
        goto L14
    L9:
        r4 = "0";
        goto L10
    L5:
        r1 = "2";
        goto L6
    }

    private final String i(PushNotificationData r3) {
        JSONObject r4 = r3.w().optJSONObject("channel");
        if (r4 == null) goto L6;
        String r0 = r4.optString("cid", "");
        Intrinsics.checkNotNullExpressionValue(r0, "channelJson.optString(\"cid\", \"\")");
        return r0;
    L6:
        return "";
    }

    private final Map<String, String> j(PushNotificationData r4) {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put("push_id", String.valueOf(r4.z()));
        r0.put("push_source", String.valueOf(r4.B().getValue()));
        r0.put("push_style", String.valueOf(r4.G()));
        r0.put("jump_type", String.valueOf(r4.y()));
        r0.put("push_position", r4.E());
        r0.put("channel", r4.j());
        if (r4.N() == false) goto L5;
        String r1 = "1";
    L6:
        r0.put("offline_msg", r1);
        r0.put("push_type", String.valueOf(r4.C()));
        if (r4.h() == false) goto L9;
        String r5 = "local";
    L10:
        r0.put("show_source", r5);
        return r0;
    L9:
        r5 = "sdk";
        goto L10
    L5:
        r1 = "0";
        goto L6
    }

    @JvmStatic
    public static final void k(@Nullable PushNotificationData r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "reason");
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.h() == false) goto L8;
        String r0 = "push_click/customize";
    L9:
        long r1 = System.currentTimeMillis() - r5.D();
        com.yy.yylite.commonbase.hiido.i.T(r0, r1, r6, a.j(r5));
        com.yy.base.logger.m.l("NotificationTrack", "metric push click uri: " + r0 + " fail: " + r6 + ", duration: " + r1, new Object[0]);
        return;
    L8:
        r0 = "push_click/sdk";
        goto L9
    }

    @JvmStatic
    public static final void l(@Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "reason");
        com.yy.yylite.commonbase.hiido.i.T("push_click/sdk", 0, r5, j0.e(new Pair("payload", r4)));
        com.yy.base.logger.m.d("NotificationTrack", "metric push click fail: " + r5 + ", payload: " + r4, new Object[0]);
    }

    @JvmStatic
    public static final void m(@Nullable PushNotificationData r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.h() == false) goto L7;
        String r0 = "push_click/customize";
    L8:
        long r1 = System.currentTimeMillis() - r5.D();
        com.yy.yylite.commonbase.hiido.i.T(r0, r1, "0", a.j(r5));
        com.yy.base.logger.m.l("NotificationTrack", "metric push click uri: " + r0 + " success, duration: " + r1, new Object[0]);
        return;
    L7:
        r0 = "push_click/sdk";
        goto L8
    }

    private final void n(PushNotificationData r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        long r0 = r3.m();
        Runnable r4 = b.remove(Long.valueOf(r0));
        if (r4 == null) goto L8;
        com.yy.base.taskexecutor.u.Z(r4);
        return;
    }

    private final void o(final PushNotificationData r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        final long r0 = r6.m();
        if (r0 <= 0) goto L10;
        ConcurrentHashMap<Long, Runnable> r2 = b;
        if (r2.get(Long.valueOf(r0)) != null) goto L10;
        Runnable r3 = new m(r0, r6);
        r2.put(Long.valueOf(r0), r3);
        com.yy.base.taskexecutor.u.r(r3, 600000);
    L10:
        if (r6.h() == false) goto L12;
        String r1 = "push_receive/customize";
    L13:
        com.yy.yylite.commonbase.hiido.i.T(r1, System.currentTimeMillis() - r6.D(), "0", j(r6));
        return;
    L12:
        r1 = "push_receive/sdk";
        goto L13
    }

    private static final void p(long r1, PushNotificationData r3) {
        if (b.get(Long.valueOf(r1)) == null) goto L6;
        r(r3, "7");
        return;
    }

    @JvmStatic
    public static final void q(int r1, long r2, @NotNull Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r4, "map");
        com.yy.yylite.commonbase.hiido.i.L("push_token_bind", r2, String.valueOf(r1), r4);
    }

    @JvmStatic
    public static final void r(@Nullable PushNotificationData r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "reason");
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.h() == false) goto L8;
        String r0 = "push_show/customize";
    L9:
        long r1 = System.currentTimeMillis() - r5.D();
        NotificationTrack r3 = a;
        com.yy.yylite.commonbase.hiido.i.T(r0, r1, r6, r3.j(r5));
        r3.n(r5);
        com.yy.base.logger.m.l("NotificationTrack", "metric push show uri: " + r0 + " fail: " + r6 + ", duration: " + r1, new Object[0]);
        return;
    L8:
        r0 = "push_show/sdk";
        goto L9
    }

    @JvmStatic
    public static final void s(@Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "reason");
        com.yy.yylite.commonbase.hiido.i.T("push_show/sdk", 0, r5, j0.e(new Pair("payload", r4)));
        com.yy.base.logger.m.d("NotificationTrack", "metric push show fail: " + r5 + ", payload: " + r4, new Object[0]);
    }

    @JvmStatic
    public static final void t(@Nullable PushNotificationData r6) {
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.h() == false) goto L7;
        String r0 = "push_show/customize";
    L8:
        long r1 = System.currentTimeMillis() - r6.D();
        NotificationTrack r3 = a;
        com.yy.yylite.commonbase.hiido.i.T(r0, r1, "0", r3.j(r6));
        r3.n(r6);
        com.yy.base.logger.m.l("NotificationTrack", "metric push show uri: " + r0 + " success, duration: " + r1, new Object[0]);
        return;
    L7:
        r0 = "push_show/sdk";
        goto L8
    }

    private final void u(PushNotificationData r4) {
        if (r4.B() != PushSourceType.kPushSourceChannelDIYPush) goto L6;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129149").p("function_id", "push_click").p("push_id", String.valueOf(r4.z())).p("push_state", "1").p("cid", i(r4)));
        return;
    }

    private final void v(PushNotificationData r4) {
        if (r4.B() != PushSourceType.kPushSourceChannelDIYPush) goto L6;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129149").p("function_id", "push_receive").p("push_id", String.valueOf(r4.z())).p("push_state", "1").p("cid", i(r4)));
        return;
    }

    private final void w(PushNotificationData r4) {
        if (r4.B() != PushSourceType.kPushSourceChannelDIYPush) goto L6;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129149").p("function_id", "push_show").p("push_id", String.valueOf(r4.z())).p("push_state", "1").p("cid", i(r4)));
        return;
    }

    @JvmStatic
    public static final void x(@Nullable Context r1, @NotNull final PushNotificationData r2) {
        Intrinsics.checkNotNullParameter(r2, "pushData");
        com.yy.weight.extensions.k.u(a, new NotificationTrack$reportPushClick$1(r2));
    }

    @JvmStatic
    public static final void y(@Nullable Context r1, @NotNull final PushNotificationData r2) {
        Intrinsics.checkNotNullParameter(r2, "pushData");
        com.yy.weight.extensions.k.u(a, new NotificationTrack$reportPushReceive$1(r2));
    }

    @JvmStatic
    public static final void z(final int r2, @NotNull final PushNotificationData r3) {
        Intrinsics.checkNotNullParameter(r3, "pushData");
        com.yy.weight.extensions.k.u(a, new NotificationTrack$reportPushSdkReceive$1(r3, r2));
    }
}
