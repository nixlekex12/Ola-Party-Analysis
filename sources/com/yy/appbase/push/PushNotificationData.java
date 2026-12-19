package com.yy.appbase.push;

import android.net.Uri;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import ikxd.msg.PushSourceType;
import ikxd.msg.StyleType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class PushNotificationData {

    @NotNull
    private String A;

    @Nullable
    private Uri B;

    @Nullable
    private Uri C;

    @NotNull
    private final JSONObject a;

    @NotNull
    private final String b;

    @NotNull
    private final PushSourceType c;
    private final long d;
    private final int e;

    @Nullable
    private String f;

    @Nullable
    private String g;

    @Nullable
    private String h;
    private int i;
    private long j;
    private int k;
    private int l;

    @NotNull
    private String m;

    @NotNull
    private String n;

    @NotNull
    private String o;
    private int p;
    private boolean q;
    private long r;
    private boolean s;
    private boolean t;

    @NotNull
    private final kotlin.j u;

    @NotNull
    private final kotlin.j v;

    @NotNull
    private final kotlin.j w;

    @NotNull
    private final kotlin.j x;
    private final long y;

    @Nullable
    private NotifyIdInfo z;

    public PushNotificationData(long r18, @Nullable String r20, @NotNull PushSourceType r21, @NotNull JSONObject r22) {
        PushSourceType r1 = r21;
        Intrinsics.checkNotNullParameter(r1, "paramPushSource");
        Intrinsics.checkNotNullParameter(r22, "payloadJson");
        this.a = r22;
        if (r20 != null) goto L5;
    L8:
        boolean r5 = true;
    L10:
        if (r5 == false) goto L12;
        String r6 = r22.optString("push_channel", "128");
        Intrinsics.checkNotNullExpressionValue(r6, "{\n        payloadJson.op…anager.FCM_CHANNEL)\n    }");
    L13:
        this.b = r6;
        if (r1 != PushSourceType.UNRECOGNIZED) goto L16;
        r1 = PushSourceType.fromValue(r22.optInt("push_source"));
        Intrinsics.checkNotNullExpressionValue(r1, "{\n            PushSource…\"push_source\"))\n        }");
    L16:
        this.c = r1;
        this.d = r18;
        this.e = r22.optInt("type", -1);
        this.f = r22.optString("push_title");
        this.g = r22.optString("push_content");
        this.h = r22.optString("avatar");
        this.m = "";
        this.n = "";
        this.o = "";
        this.s = true;
        this.u = kotlin.k.b(new PushNotificationData$limitType$2(this));
        this.v = kotlin.k.b(new PushNotificationData$pushPriority$2(this));
        this.w = kotlin.k.b(new PushNotificationData$notifyChannel$2(this));
        this.x = kotlin.k.b(new PushNotificationData$group$2(this));
        long r10 = r22.optLong("receive_time", System.currentTimeMillis());
        this.y = r10;
        this.A = "2";
        Z(r22.optInt("style"));
        this.k = r22.optInt("msgid");
        this.l = r22.optInt("push_type");
        String r13 = r22.optString("push_report_position", "2");
        Intrinsics.checkNotNullExpressionValue(r13, "payloadJson.optString(\"push_report_position\", \"2\")");
        Y(r13);
        if (this.r != 0) goto L26;
        JSONObject r3 = r22.optJSONObject("im");
        long r23 = r10;
        if (r3 == null) goto L22;
        this.r = r3.optLong("from_uid", 0);
    L22:
        if (this.r != 0) goto L28;
        JSONObject r4 = r22.optJSONObject("friend");
        if (r4 == null) goto L28;
        this.r = r4.optLong("from_uid", 0);
    L28:
        if (r22.has("jump") == false) goto L39;
        JSONObject r7 = com.yy.base.utils.json.a.f(r22.optString("jump"));
        if (r7.has("gameid") == false) goto L33;
        String r8 = r7.optString("gameid");
        Intrinsics.checkNotNullExpressionValue(r8, "jumpPayload.optString(\"gameid\")");
        U(r8);
    L33:
        if (r7.has("msgid") == false) goto L36;
        String r9 = r7.optString("msgid");
        Intrinsics.checkNotNullExpressionValue(r9, "jumpPayload.optString(\"msgid\")");
        this.m = r9;
    L36:
        if (p1.E(this.n) == false) goto L39;
        String r11 = r7.optString("ownerid");
        Intrinsics.checkNotNullExpressionValue(r11, "jumpPayload.optString(\"ownerid\")");
        U(r11);
    L39:
        if (p1.E(this.n) == false) goto L41;
        String r12 = r22.optString("gid");
        Intrinsics.checkNotNullExpressionValue(r12, "payloadJson.optString(\"gid\")");
        U(r12);
    L41:
        String r14 = r22.optString("roomid", "");
        Intrinsics.checkNotNullExpressionValue(r14, "payloadJson.optString(\"roomid\", \"\")");
        this.o = r14;
        if (p1.E(r14) == false) goto L45;
        String r15 = r22.optString("room_id", "");
        Intrinsics.checkNotNullExpressionValue(r15, "payloadJson.optString(\"room_id\", \"\")");
        this.o = r15;
    L45:
        if (r22.has("pushsdk") == false) goto L50;
        JSONObject r16 = com.yy.base.utils.json.a.f(r22.optString("pushsdk"));
        if (r16.has("redpoint") == false) goto L50;
        this.p = com.yy.base.utils.json.a.f(r16.optString("redpoint")).optInt("type");
    L50:
        if (r22.optInt("suspend_flag") != 1) goto L52;
        boolean r17 = true;
    L53:
        this.q = r17;
        r22.put("push_source", String.valueOf(r1.getValue()));
        r22.put("push_id", z());
        r22.put("push_channel", r6);
        r22.put("receive_time", r23);
        T(r22.optBoolean("push_customize", true));
        return;
    L52:
        r17 = false;
        goto L53
    L26:
        r23 = r10;
        goto L28
    L12:
        r6 = r20;
        goto L13
    L5:
        if (r20.length() == 0) goto L8;
        r5 = false;
        goto L10
    }

    public PushNotificationData(long r8, @NotNull String r10, @Nullable String r11, @Nullable String r12) {
        Intrinsics.checkNotNullParameter(r10, "fromChannel");
        PushSourceType r5 = NotificationManager.Instance.getPushSourceType(r11);
        Intrinsics.checkNotNullExpressionValue(r5, "Instance.getPushSourceType(pushSourceString)");
        JSONObject r13 = com.yy.base.utils.json.a.f(r12);     // Catch: Exception -> L5
    L4:
        JSONObject r6 = r13;
        Intrinsics.checkNotNullExpressionValue(r6, "try {\n                  …bject()\n                }");
        this(r8, r10, r5, r6);
        return;
    L5:
        r13 = com.yy.base.utils.json.a.e();
        goto L4
    }

    public PushNotificationData(@Nullable String r7) {
        PushSourceType r4 = PushSourceType.UNRECOGNIZED;
        JSONObject r8 = com.yy.base.utils.json.a.f(r7);     // Catch: Exception -> L5
    L4:
        JSONObject r5 = r8;
        Intrinsics.checkNotNullExpressionValue(r5, "try {\n            JsonPa…ainJSONObject()\n        }");
        this(0, null, r4, r5);
        return;
    L5:
        r8 = com.yy.base.utils.json.a.e();
        goto L4
    }

    public PushNotificationData(@NotNull String r8, @Nullable String r9) {
        Intrinsics.checkNotNullParameter(r8, "fromChannel");
        PushSourceType r5 = PushSourceType.UNRECOGNIZED;
        JSONObject r10 = com.yy.base.utils.json.a.f(r9);     // Catch: Exception -> L5
    L4:
        JSONObject r6 = r10;
        Intrinsics.checkNotNullExpressionValue(r6, "try {\n            JsonPa…ainJSONObject()\n        }");
        this(0, r8, r5, r6);
        return;
    L5:
        r10 = com.yy.base.utils.json.a.e();
        goto L4
    }

    private final PushShowLimitManager.LimitType J(long r1) {
        return PushShowLimitManager.b(r1);
    }

    private final z K(PushShowLimitManager.LimitType r3) {
        if (r3 != PushShowLimitManager.LimitType.LIMIT_PRIORITY) goto L7;
        com.yy.base.logger.m.d("PushPriority", "push limited !!  set priority low ", new Object[0]);
        return b0.a;
    L7:
        return a0.a;
    }

    public static final /* synthetic */ PushShowLimitManager.LimitType a(PushNotificationData r0, long r1) {
        return r0.J(r1);
    }

    public static final /* synthetic */ z b(PushNotificationData r0, PushShowLimitManager.LimitType r1) {
        return r0.K(r1);
    }

    @NotNull
    public final z A() {
        return (z) this.v.getValue();
    }

    @NotNull
    public final PushSourceType B() {
        return this.c;
    }

    public final int C() {
        return this.l;
    }

    public final long D() {
        return this.y;
    }

    @NotNull
    public final String E() {
        return this.A;
    }

    @NotNull
    public final String F() {
        return this.o;
    }

    public final int G() {
        return this.i;
    }

    @Nullable
    public final String H() {
        return this.f;
    }

    public final long I() {
        return this.r;
    }

    public final boolean L() {
        int r0 = this.p;
        if (r0 != 1) goto L5;
        return true;
    L5:
        if (r0 == 2) goto L10;
        return false;
    L10:
        return true;
    }

    public final boolean M() {
        if (this.i != StyleType.StyleTypeGameInvite.getValue()) goto L5;
    L26:
        return true;
    L5:
        if (this.i == StyleType.StyleTypeFriend.getValue()) goto L26;
        if (this.i == StyleType.StyleTypeBigButton.getValue()) goto L26;
        if (this.i == StyleType.StyleTypeSmallButton.getValue()) goto L26;
        if (this.i == StyleType.StyleTypeViewCircleSmallButton.getValue()) goto L26;
        if (this.i == StyleType.StyleTypeTitleAcceptButton.getValue()) goto L26;
        if (this.i == StyleType.StyleTypeBackgroundTitleStyle.getValue()) goto L26;
        if (this.i == StyleType.StyleTypeBackgroundStyle.getValue()) goto L26;
        if (this.i == StyleType.StyleTypeMedia.getValue()) goto L26;
        if (this.i == StyleType.StyleTypeLockScreen1.getValue()) goto L26;
        if (this.i == StyleType.StyleTypeLockScreen2.getValue()) goto L26;
        return false;
    }

    public final boolean N() {
        return this.t;
    }

    public final boolean O() {
        if (CommonExtensionsKt.k(this.g) == true) goto L5;
    L9:
        return false;
    L5:
        if (CommonExtensionsKt.k(this.f) == false) goto L9;
        if (this.a.length() <= 0) goto L9;
        return true;
    }

    public final void P(@Nullable String r1) {
        this.h = r1;
    }

    public final void Q(@Nullable Uri r1) {
        this.B = r1;
    }

    public final void R(@Nullable Uri r1) {
        this.C = r1;
    }

    public final void S(@Nullable String r1) {
        this.g = r1;
    }

    public final void T(boolean r3) {
        if (this.s == r3) goto L6;
        this.s = r3;
        this.a.put("push_customize", r3);
        return;
    }

    public final void U(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "value");
        if (Intrinsics.c(this.n, r4) == true) goto L16;
        this.n = r4;
        if (r4.length() <= 0) goto L7;
        boolean r5 = true;
    L8:
        if (r5 == false) goto L17;
        this.a.put("gid", this.n);     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.c("PushNotificationData", "set gameId error", e, new Object[0]);
        return;
    L17:
        return;
    L7:
        r5 = false;
        goto L8
    }

    public final void V(long r1) {
        this.j = r1;
    }

    public final void W(@Nullable NotifyIdInfo r4) {
        if (Intrinsics.c(this.z, r4) == true) goto L12;
        this.z = r4;
        this.a.put("notify_id", r4);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.c("PushNotificationData", "set push idInfo error", e, new Object[0]);
        return;
    }

    public final void X(boolean r1) {
        this.t = r1;
    }

    public final void Y(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "value");
        if (Intrinsics.c(this.A, r4) == true) goto L16;
        this.A = r4;
        if (r4.length() <= 0) goto L7;
        boolean r5 = true;
    L8:
        if (r5 == false) goto L17;
        this.a.put("push_report_position", this.A);     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.c("PushNotificationData", "set report position error", e, new Object[0]);
        return;
    L17:
        return;
    L7:
        r5 = false;
        goto L8
    }

    public final void Z(int r4) {
        if (this.i == r4) goto L12;
        this.i = r4;
        this.a.put("style", r4);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.c("PushNotificationData", "set style error", e, new Object[0]);
        return;
    }

    public final void a0(@Nullable String r1) {
        this.f = r1;
    }

    public final boolean b0() {
        if (this.i != StyleType.StyleTypeBig.getValue()) goto L5;
    L10:
        return true;
    L5:
        if (this.i == StyleType.StyleTypeBigButton.getValue()) goto L10;
        if (this.i == StyleType.StyleTypeBig64.getValue()) goto L10;
        return false;
    }

    @Nullable
    public final String c() {
        return this.h;
    }

    @NotNull
    public final PushNotificationData c0(@Nullable String r1, @Nullable String r2, @Nullable String r3) {
        this.g = r1;
        this.f = r2;
        this.h = r3;
        return this;
    }

    @Nullable
    public final Uri d() {
        return this.B;
    }

    @NotNull
    public final PushNotificationData d0(boolean r1, boolean r2) {
        T(r1);
        this.t = r2;
        return this;
    }

    @Nullable
    public final Uri e() {
        return this.C;
    }

    @NotNull
    public final PushNotificationData e0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        U(r2);
        return this;
    }

    @NotNull
    public final String f() {
        JSONObject r0 = this.a.optJSONObject("channel");
        if (r0 == null) goto L5;
        String r1 = r0.optString("cid");
        Intrinsics.checkNotNullExpressionValue(r1, "channel.optString(\"cid\")");
        return r1;
    L5:
        return "";
    }

    @NotNull
    public final PushNotificationData f0(long r1) {
        this.j = r1;
        return this;
    }

    @Nullable
    public final String g() {
        return this.g;
    }

    @NotNull
    public final PushNotificationData g0(int r1) {
        Z(r1);
        return this;
    }

    public final boolean h() {
        return this.s;
    }

    @NotNull
    public final PushNotificationData h0(long r1) {
        this.r = r1;
        return this;
    }

    public final boolean i() {
        return this.q;
    }

    @NotNull
    public final String j() {
        return this.b;
    }

    @NotNull
    public final String k() {
        return this.n;
    }

    @NotNull
    public final GroupType l() {
        return (GroupType) this.x.getValue();
    }

    public final long m() {
        return this.j;
    }

    @Nullable
    public final NotifyIdInfo n() {
        if (this.z != null) goto L6;
        this.z = (NotifyIdInfo) com.yy.base.utils.json.a.j(this.a.optString("notify_id"), NotifyIdInfo.class);
    L6:
        return this.z;
    }

    @NotNull
    public final String o() {
        JSONObject r0 = this.a.optJSONObject("im");
        if (r0 == null) goto L5;
        String r1 = r0.optString("session_id");
        Intrinsics.checkNotNullExpressionValue(r1, "imJson.optString(\"session_id\")");
        return r1;
    L5:
        return "";
    }

    public final int p() {
        return 5;
    }

    public final int q(boolean r2) {
        if (r2 == false) goto L5;
        return w0.j(com.yy.base.g.b) - CommonExtensionsKt.d(30).intValue();
    L5:
        return CommonExtensionsKt.d(150).intValue();
    }

    @NotNull
    public final PushShowLimitManager.LimitType r() {
        return (PushShowLimitManager.LimitType) this.u.getValue();
    }

    public final int s() {
        return this.k;
    }

    @NotNull
    public final String t() {
        return this.m;
    }

    @NotNull
    public String toString() {
        return "PushNotificationData(fromChannel='" + this.b + "', pushId=" + z() + ", pushSource=" + this.c + ", payloadType=" + this.e + ", title=" + this.f + ", content=" + this.g + ", avatar=" + this.h + ", style=" + this.i + ", localPushId=" + this.k + ", pushType=" + this.l + ", msgId='" + this.m + "', gameId='" + this.n + "', roomId='" + this.o + "', redPointType=" + this.p + ", floatPush=" + this.q + ", uid=" + this.r + ", showPush=" + this.s + ", isOffline=" + this.t + ", idFromSDK=" + this.j + ')';
    }

    @NotNull
    public final ChannelType u() {
        return (ChannelType) this.w.getValue();
    }

    @Nullable
    public final JSONObject v() {
        return com.yy.base.utils.json.a.f(this.a.toString());
    L4:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    @NotNull
    public final JSONObject w() {
        return this.a;
    }

    @NotNull
    public final String x() {
        String r0 = this.a.toString();
        Intrinsics.checkNotNullExpressionValue(r0, "payloadJson.toString()");
        return r0;
    }

    public final int y() {
        return this.e;
    }

    public final long z() {
        long r0 = this.d;
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        return this.a.optLong("push_id");
    }
}
