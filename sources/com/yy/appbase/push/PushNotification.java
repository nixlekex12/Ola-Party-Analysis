package com.yy.appbase.push;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.annotation.DrawableRes;
import androidx.core.app.NotificationCompat;
import androidx.core.app.u0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.xiaomi.push.service.g0;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.base.utils.d1;
import com.yy.base.utils.q1;
import com.yy.base.utils.x0;
import ikxd.msg.PushPayloadType;
import ikxd.msg.PushSourceType;
import ikxd.msg.StyleType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.entity.PostType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class PushNotification {

    @NotNull
    public static final a e = null;

    @NotNull
    private static final Map<Integer, List<NotifyIdInfo>> f = null;

    @NotNull
    private static final List<Integer> g = null;
    private static int h;

    @NotNull
    private static final HashMap<String, NotifyIdPostInfo> i = null;

    @NotNull
    private final PushNotificationData a;

    @NotNull
    private final NotifyIdInfo b;

    @Nullable
    private n c;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(a r0, NotifyIdInfo r1, String r2, int r3) {
            r0.c(r1, r2, r3);
        }

        public static final /* synthetic */ NotifyIdPostInfo b(a r0, String r1) {
            return r0.e(r1);
        }

        private final synchronized void c(NotifyIdInfo r3, String r4, int r5) {
            monitor-enter(this);
            NotifyIdPostInfo r0 = e(r4);     // Catch: Throwable -> L9
            if (r0 == null) goto L6;
            r5 = r5 + r0.getCount();     // Catch: Throwable -> L9
        L6:
            PushNotification.e().put(r4, new NotifyIdPostInfo(r3, r4, r5));     // Catch: Throwable -> L9
            monitor-exit(this);
            return;
        L9:
            th = move-exception;
            throw th;
        }

        private final synchronized NotifyIdPostInfo e(String r2) {
            monitor-enter(this);
            NotifyIdPostInfo r3 = (NotifyIdPostInfo) PushNotification.e().get(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return r3;
        L6:
            th = move-exception;
            throw th;
        }

        private final u0 i() {
            u0 r0 = u0.d(com.yy.base.g.b);
            Intrinsics.checkNotNullExpressionValue(r0, "from(RuntimeContext.sApplicationContext)");
            return r0;
        }

        public final void d(@NotNull NotifyIdInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "idInfo");
            List r0 = (List) PushNotification.c().get(Integer.valueOf(r4.getGroupId()));
            u0 r1 = i();
            if (r0 != null) goto L5;
        L7:
            r1.b(r4.getNotifyId());
            monitor-enter(this);
            if (r0 != null) goto L18;
        L13:
            PushNotification.f().remove(Integer.valueOf(r4.getNotifyId()));     // Catch: Throwable -> L11
            monitor-exit(this);
            return;
        L11:
            th = move-exception;
            throw th;
        L18:
            r0.remove(r4);     // Catch: Throwable -> L11
            goto L13
        L5:
            if (r0.isEmpty() == false) goto L7;
            r1.b(r4.getGroupId());
            goto L7
        }

        @DrawableRes
        public final int f() {
            if (Build.VERSION.SDK_INT <= 26) goto L5;
            return R.drawable.push_logo_white;
        L5:
            return R.drawable.push_logo;
        }

        public final synchronized boolean g(@NotNull NotifyIdInfo r2) {
            monitor-enter(this);
            Intrinsics.checkNotNullParameter(r2, "idInfo");     // Catch: Throwable -> L6
            boolean r3 = PushNotification.f().contains(Integer.valueOf(r2.getNotifyId()));     // Catch: Throwable -> L6
            monitor-exit(this);
            return r3;
        L6:
            th = move-exception;
            throw th;
        }

        public final void h(@NotNull NotifyIdInfo r5, @Nullable NotificationCompat.d r6, @Nullable NotificationCompat.d r7) {
            Intrinsics.checkNotNullParameter(r5, "idInfo");
            u0 r0 = i();
            if (r6 != null) goto L29;
        L7:
            if (r7 == null) goto L9;
            r0.f(r5.getGroupId(), r7.b());     // Catch: Exception -> L5
        L9:
            monitor-enter(this);     // Catch: Exception -> L5
            if (r6 != null) goto L27;
        L16:
            if (r7 == null) goto L20;
            List r8 = (List) PushNotification.c().get(Integer.valueOf(r5.getGroupId()));     // Catch: Throwable -> L14
            if (r8 == null) goto L20;
            r8.add(r5);     // Catch: Throwable -> L14
        L20:
            Unit r9 = Unit.a;     // Catch: Throwable -> L14
            monitor-exit(this);     // Catch: Exception -> L5
            return;
        L14:
            th = move-exception;
            throw th;     // Catch: Exception -> L5
        L5:
            e = move-exception;
            com.yy.base.logger.m.c("PushNotification", "notify: " + r5 + " fail", e, new Object[0]);
            return;
        L27:
            if (PushNotification.f().contains(Integer.valueOf(r5.getNotifyId())) == true) goto L16;
            PushNotification.f().add(Integer.valueOf(r5.getNotifyId()));     // Catch: Throwable -> L14
            goto L16
        L29:
            int r1 = r5.getNotifyId();     // Catch: Exception -> L5
            Notification r2 = r6.b();     // Catch: Exception -> L5
            com.yy.appbase.badger.e.h(r2);     // Catch: Exception -> L5
            Unit r3 = Unit.a;     // Catch: Exception -> L5
            r0.f(r1, r2);     // Catch: Exception -> L5
            goto L7
        }

        @NotNull
        public final PushNotification j(@NotNull PushNotificationData r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l("PushNotification", "PushNotificationData " + r4, new Object[0]);
            return new PushNotification(r4, null);
        }

        public final synchronized void k(@Nullable String r2) {
            monitor-enter(this);
            kotlin.jvm.internal.e0.d(PushNotification.e()).remove(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }
    }

    static {
        e = new a(null);
        f = j0.k(new Pair[]{kotlin.o.a(Integer.valueOf(GroupType.IM_MESSAGES.getId()), new ArrayList()), kotlin.o.a(Integer.valueOf(GroupType.CHANNEL_MESSAGES.getId()), new ArrayList()), kotlin.o.a(Integer.valueOf(GroupType.PUSH_BACKSTAGE.getId()), new ArrayList()), kotlin.o.a(Integer.valueOf(GroupType.NOTIFICATIONS.getId()), new ArrayList())});
        g = new ArrayList();
        i = new HashMap();
    }

    private PushNotification(PushNotificationData r7) {
        this.a = r7;
        this.b = new NotifyIdInfo(f.c().b(r7), r7.l().getId());
        this.d = true;
        if (Build.VERSION.SDK_INT < 26) goto L6;
        android.app.NotificationManager r1 = q1.k(com.yy.base.g.b);
        NotificationChannel r2 = new NotificationChannel(r7.u().getId(), r7.u().getVisibleName(), r7.A().a());
        com.google.android.gms.ads.internal.util.f.a(r2, true);
        androidx.browser.trusted.c.a(r1, r2);
        g0.a(r2, 1);
        com.yy.base.logger.m.l("PushNotification", "init, priority = " + r7.A() + ", NotificationChannel: " + r2, new Object[0]);
        return;
    }

    public /* synthetic */ PushNotification(PushNotificationData r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    private final void A(Context r5, n r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        this.c = r6;
        e.h(this.b, r6.a(), r6.b());
        if (r6.a() == null) goto L8;
        PushShowLimitManager.m();
        NotificationTrack.C(r5, this.a);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.W));
        return;
    }

    public static /* synthetic */ void a(Function1 r0, n r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void b(PushNotification r0, boolean r1, Context r2, Function1 r3) {
        u(r0, r1, r2, r3);
    }

    public static final /* synthetic */ Map c() {
        return f;
    }

    public static final /* synthetic */ NotifyIdInfo d(PushNotification r0) {
        return r0.b;
    }

    public static final /* synthetic */ HashMap e() {
        return i;
    }

    public static final /* synthetic */ List f() {
        return g;
    }

    public static final /* synthetic */ void g(PushNotification r0, Context r1, boolean r2, Function1 r3) {
        r0.t(r1, r2, r3);
    }

    public static final /* synthetic */ void h(PushNotification r0) {
        r0.w();
    }

    public static final /* synthetic */ void i(PushNotification r0, Context r1, n r2) {
        r0.A(r1, r2);
    }

    private final NotificationCompat.d j(boolean r4) {
        NotificationCompat.d r0 = new NotificationCompat.d(com.yy.base.g.b, this.a.u().getId());
        r0.N(1);
        r0.l(true);
        r0.H(true);
        r0.O(System.currentTimeMillis());
        r0.I(e.f());
        r0.E(r4);
        r0.F(this.a.A().b());
        if (this.a.u() != ChannelType.IM_MESSAGES) goto L5;
        String r5 = "social";
    L6:
        r0.m(r5);
        if (y() == false) goto L9;
        r0.y(String.valueOf(this.a.l().getId()));
    L9:
        return r0;
    L5:
        r5 = "recommendation";
        goto L6
    }

    private final NotificationCompat.d k() {
        NotificationCompat.d r0 = new NotificationCompat.d(com.yy.base.g.b, this.a.u().getId());
        r0.N(1);
        r0.l(true);
        r0.F(this.a.A().b());
        r0.H(true);
        r0.O(System.currentTimeMillis());
        r0.I(e.f());
        r0.r(this.a.l().getVisibleName());
        r0.q(this.a.g());
        r0.y(String.valueOf(this.a.l().getId()));
        r0.z(true);
        return r0;
    }

    private final String l(Context r5, PushSourceType r6, int r7, String r8, int r9, String r10, String r11) {
        a r0 = e;
        NotifyIdPostInfo r12 = a.b(r0, r8);
        if (r12 == null) goto L21;
        if (r9 <= 0) goto L21;
        r0.d(r12.getNotifyIdInfo());
        int r13 = (r12.getCount() + r9) - 1;
        if (r13 > 0) goto L9;
        return r10;
    L9:
        if (r6 != PushSourceType.kPushSourceBBSPostLike) goto L19;
        if (r7 != PostType.POST_TYPE_ROOT.getValue()) goto L16;
        kotlin.jvm.internal.d0 r14 = kotlin.jvm.internal.d0.a;
        String r15 = r5.getString(R.string.push_bbs_post_like_batch);
        Intrinsics.checkNotNullExpressionValue(r15, "context.getString(R.stri…push_bbs_post_like_batch)");
        String r16 = String.format(r15, Arrays.copyOf(new Object[]{r11, Integer.valueOf(r13)}, 2));
    L13:
        Intrinsics.checkNotNullExpressionValue(r16, "format(format, *args)");
        return r16;
    L16:
        if (r7 != PostType.POST_TYPE_COMMENT.getValue()) goto L21;
        kotlin.jvm.internal.d0 r17 = kotlin.jvm.internal.d0.a;
        String r18 = r5.getString(R.string.push_bbs_comment_like_batch);
        Intrinsics.checkNotNullExpressionValue(r18, "context.getString(R.stri…h_bbs_comment_like_batch)");
        r16 = String.format(r18, Arrays.copyOf(new Object[]{r11, Integer.valueOf(r13)}, 2));
        goto L13
    L19:
        if (r6 != PushSourceType.kPushSourceBBSCommentLike) goto L21;
        kotlin.jvm.internal.d0 r19 = kotlin.jvm.internal.d0.a;
        String r20 = r5.getString(R.string.push_bbs_reply_like_batch);
        Intrinsics.checkNotNullExpressionValue(r20, "context.getString(R.stri…ush_bbs_reply_like_batch)");
        r16 = String.format(r20, Arrays.copyOf(new Object[]{r11, Integer.valueOf(r13)}, 2));
    L21:
        return r10;
    }

    private final String n() {
        JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L4
        r0.put("type", PushPayloadType.kPushPayloadFriend.getValue());     // Catch: JSONException -> L4
        r0.put("push_source", this.a.B());     // Catch: JSONException -> L4
        r0.put("push_id", this.a.z());     // Catch: JSONException -> L4
        r0.put("notify_id", this.b);     // Catch: JSONException -> L4
        String r1 = r0.toString();     // Catch: JSONException -> L4
        Intrinsics.checkNotNullExpressionValue(r1, "payloadJson.toString()");     // Catch: JSONException -> L4
        return r1;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("PushNotification", e);
        return "";
    }

    private final String o() {
        JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L4
        r0.put("type", PushPayloadType.kPushPayloadUInfo.getValue());     // Catch: JSONException -> L4
        r0.put("push_source", this.a.B());     // Catch: JSONException -> L4
        r0.put("push_id", this.a.z());     // Catch: JSONException -> L4
        r0.put("notify_id", this.b);     // Catch: JSONException -> L4
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L4
        r1.put("uid", this.a.I());     // Catch: JSONException -> L4
        r0.put("uinfo", r1);     // Catch: JSONException -> L4
        String r2 = r0.toString();     // Catch: JSONException -> L4
        Intrinsics.checkNotNullExpressionValue(r2, "payloadJson.toString()");     // Catch: JSONException -> L4
        return r2;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("PushNotification", e);
        return "";
    }

    private final String p(Context r11) {
        String r0 = this.a.g();
        if (r0 != null) goto L5;
        String r8 = "";
    L7:
        if (this.a.B() != PushSourceType.kPushSourceBBSPostLike) goto L9;
    L10:
        JSONObject r1 = this.a.w().optJSONObject("post");
        if (r1 == null) goto L15;
        String r6 = r1.optString("postid", "");
        int r7 = r1.optInt("batch_count", 0);
        String r9 = r1.optString("last_nick", "");
        int r5 = r1.optInt("posttype", -1);
        PushSourceType r4 = this.a.B();
        Intrinsics.checkNotNullExpressionValue(r6, "postId");
        Intrinsics.checkNotNullExpressionValue(r9, "lastNick");
        return l(r11, r4, r5, r6, r7, r8, r9);
    L15:
        return r8;
    L9:
        if (this.a.B() == PushSourceType.kPushSourceBBSCommentLike) goto L10;
        return r8;
    L5:
        r8 = r0;
        goto L7
    }

    private final String q() {
        String r0 = this.a.H();
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        if (o.h(this.a.B(), this.a.w()) == true) goto L8;
        return r0;
    L8:
        if (r0.length() <= 16) goto L18;
        StringBuilder r1 = new StringBuilder();
        String r2 = r0.substring(0, 16);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String…ing(startIndex, endIndex)");
        r1.append(r2);
        r1.append("...");
        r0 = r1.toString();
    L18:
        int r3 = ((Number) ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).l(this.a.o()).first).intValue() + 1;     // Catch: Exception -> L17
        if (r3 <= 99) goto L13;
        String r4 = "99+";
    L14:
        String r5 = r0 + "[" + r4 + "]";     // Catch: Exception -> L17
        Intrinsics.checkNotNullExpressionValue(r5, "{\n                val un….toString()\n            }");     // Catch: Exception -> L17
        return r5;
    L13:
        r4 = String.valueOf(r3);     // Catch: Exception -> L17
    L21:
        return r0;
    }

    private final u r(Context r9) {
        if (Intrinsics.c("128", this.a.j()) == false) goto L5;
        Intent r0 = new Intent("android.intent.action.VIEW");
        r0.addCategory("android.intent.category.DEFAULT");
        r0.putExtra("push_intent_flag", true);
        ComponentName r7 = new ComponentName("com.live.party", "com.yy.hiyo.MainActivity");
        r0.setComponent(r7);
        Intent r1 = new Intent("android.intent.action.VIEW");
        r1.addCategory("android.intent.category.DEFAULT");
        r1.putExtra("push_intent_flag", true);
        r1.setComponent(r7);
        Intent r2 = new Intent("android.intent.action.VIEW");
        r2.addCategory("android.intent.category.DEFAULT");
        r2.putExtra("push_intent_flag", true);
        r2.setComponent(r7);
    L6:
        r0.putExtra("payload", this.a.x());
        r0.putExtra("offline_msg", this.a.N());
        r0.addFlags(270532608);
        r1.addFlags(270532608);
        r1.putExtra("payload", o());
        r1.putExtra("offline_msg", this.a.N());
        r2.addFlags(270532608);
        r2.putExtra("payload", n());
        r2.putExtra("offline_msg", this.a.N());
        u r3 = new u();
        int r4 = h;
        h = r4 + 1;
        com.yy.base.utils.u0.a r5 = com.yy.base.utils.u0.a;
        r3.e(PendingIntent.getActivity(r9, r4, r0, r5.a(134217728)));
        int r6 = h;
        h = r6 + 1;
        r3.d(PendingIntent.getActivity(r9, r6, r1, r5.a(134217728)));
        int r8 = h;
        h = r8 + 1;
        r3.c(PendingIntent.getActivity(r9, r8, r2, r5.a(134217728)));
        return r3;
    L5:
        r0 = new Intent();
        ComponentName r10 = new ComponentName("com.live.party", "com.yy.hiyo.MainActivity");
        r0.setComponent(r10);
        r0.setAction("yylitepushinfo");
        Intent r11 = new Intent();
        r11.setAction("yylitepushinfo");
        r11.setComponent(r10);
        Intent r12 = new Intent();
        r12.setAction("yylitepushinfo");
        r12.setComponent(r10);
        r1 = r11;
        r2 = r12;
        goto L6
    }

    private final e0 s(Context r12, u r13, NotificationCompat.d r14) {
        e0 r0 = new e0();
        r0.e(new RemoteViews(r12.getPackageName(), R.layout.layout_push_common_content));
        String r1 = p(r12);
        String r2 = q();
        int r3 = this.a.G();
        if (r3 != StyleType.StyleTypeUnknown.getValue()) goto L6;
        r0.e(new RemoteViews(r12.getPackageName(), R.layout.layout_push_content));
    L55:
        if (r0.c() != null) goto L58;
        r0.f(r0.b());
    L58:
        if (r0.a() != null) goto L62;
        r0.d(new RemoteViews(r12.getPackageName(), R.layout.layout_push_large_one_btn_content));
        RemoteViews r15 = r0.a();
        if (r15 == null) goto L62;
        r15.setOnClickPendingIntent(R.id.tv_profile, r13.b());
    L62:
        RemoteViews r16 = r0.b();
        if (r16 == null) goto L65;
        r16.setTextViewText(R.id.tv_push_content_content, r1);
    L65:
        RemoteViews r17 = r0.b();
        if (r17 == null) goto L68;
        r17.setTextViewText(R.id.tv_push_tittle, r2);
    L68:
        RemoteViews r18 = r0.c();
        if (r18 == null) goto L71;
        r18.setTextViewText(R.id.tv_push_content_content, r1);
    L71:
        RemoteViews r19 = r0.c();
        if (r19 == null) goto L74;
        r19.setTextViewText(R.id.tv_push_tittle, r2);
    L74:
        RemoteViews r110 = r0.a();
        if (r110 == null) goto L77;
        r110.setTextViewText(R.id.tv_push_content_content, r1);
    L77:
        RemoteViews r111 = r0.a();
        if (r111 == null) goto L81;
        r111.setTextViewText(R.id.tv_push_tittle, r2);
    L81:
        if (r1.length() <= 50) goto L94;
        if (r0.a() == null) goto L94;
        RemoteViews r112 = r0.b();
        if (r112 == null) goto L87;
        r112.setTextViewTextSize(R.id.tv_push_content_content, 1, 12.0f);
    L87:
        RemoteViews r113 = r0.a();
        if (r113 == null) goto L90;
        r113.setTextViewTextSize(R.id.tv_push_content_content, 1, 12.0f);
    L90:
        RemoteViews r114 = r0.c();
        if (r114 == null) goto L94;
        r114.setTextViewTextSize(R.id.tv_push_content_content, 1, 12.0f);
    L94:
        if (this.a.d() == null) goto L104;
        RemoteViews r115 = r0.b();
        if (r115 == null) goto L98;
        r115.setImageViewUri(R.id.iv_push_avatar, this.a.d());
    L98:
        RemoteViews r116 = r0.a();
        if (r116 == null) goto L101;
        r116.setImageViewUri(R.id.iv_push_avatar, this.a.d());
    L101:
        RemoteViews r117 = r0.c();
        if (r117 == null) goto L114;
        r117.setImageViewUri(R.id.iv_push_avatar, this.a.d());
    L114:
        if (this.a.M() == true) goto L116;
        r14.t(r0.b());
    L121:
        r14.q(r1);
        r14.r(r2);
        com.yy.base.logger.m.l("PushNotification", "show newContent: " + r1 + ", newTitle: " + r2 + " idInfo: " + this.b, new Object[0]);
        return r0;
    L116:
        if (Build.VERSION.SDK_INT < 24) goto L118;
        r14.K(new NotificationCompat.e());
        RemoteViews r118 = r0.c();
    L119:
        r14.t(r118);
        r14.s(r0.a());
        goto L121
    L118:
        r118 = r0.b();
        goto L119
    L104:
        RemoteViews r119 = r0.b();
        if (r119 == null) goto L107;
        r119.setImageViewResource(R.id.iv_push_avatar, R.drawable.icon_avatar_default_male);
    L107:
        RemoteViews r120 = r0.a();
        if (r120 == null) goto L110;
        r120.setImageViewResource(R.id.iv_push_avatar, R.drawable.icon_avatar_default_male);
    L110:
        RemoteViews r121 = r0.c();
        if (r121 == null) goto L114;
        r121.setImageViewResource(R.id.iv_push_avatar, R.drawable.icon_avatar_default_male);
        goto L114
    L6:
        if (r3 != StyleType.StyleTypeAcceptSquareSmallButton.getValue()) goto L20;
        r0.e(new RemoteViews(r12.getPackageName(), R.layout.layout_push_round_image_with_btn));
        RemoteViews r4 = r0.b();
        if (r4 == null) goto L10;
        r4.setTextViewText(R.id.tv_profile, x0.k(R.string.im_push_accept));
    L10:
        RemoteViews r5 = r0.b();
        if (r5 == null) goto L13;
        r5.setOnClickPendingIntent(R.id.tv_profile, r13.b());
    L13:
        RemoteViews r6 = r0.b();
        if (r6 == null) goto L16;
        r6.setTextViewText(R.id.tv_push_content_content, r1);
    L16:
        RemoteViews r7 = r0.b();
        if (r7 == null) goto L55;
    L18:
        r7.setTextViewText(R.id.tv_push_tittle, r2);
        goto L55
    L20:
        if (r3 != StyleType.StyleTypeViewSquareSmallButton.getValue()) goto L34;
        r0.e(new RemoteViews(r12.getPackageName(), R.layout.layout_push_round_image_with_btn));
        RemoteViews r8 = r0.b();
        if (r8 == null) goto L24;
        r8.setTextViewText(R.id.tv_profile, x0.k(R.string.btn_push_look));
    L24:
        RemoteViews r9 = r0.b();
        if (r9 == null) goto L27;
        r9.setOnClickPendingIntent(R.id.tv_profile, r13.b());
    L27:
        RemoteViews r10 = r0.b();
        if (r10 == null) goto L30;
        r10.setTextViewText(R.id.tv_push_content_content, r1);
    L30:
        r7 = r0.b();
        if (r7 == null) goto L55;
    L34:
        if (r3 != StyleType.StyleTypeBigButton.getValue()) goto L41;
        r0.f(new RemoteViews(r12.getPackageName(), R.layout.layout_push_activity_small_content));
        r0.d(new RemoteViews(r12.getPackageName(), R.layout.layout_push_activity_button_large_content));
        if (this.a.e() == null) goto L55;
        RemoteViews r11 = r0.a();
        if (r11 == null) goto L55;
        r11.setImageViewUri(R.id.blur_background, this.a.e());
        goto L55
    L41:
        if (r3 != StyleType.StyleTypeGameInvite.getValue()) goto L55;
        r0.d(new RemoteViews(r12.getPackageName(), R.layout.layout_push_large_two_btn_content));
        RemoteViews r20 = r0.a();
        if (r20 == null) goto L45;
        r20.setOnClickPendingIntent(R.id.tv_left, r13.a());
    L45:
        RemoteViews r21 = r0.a();
        if (r21 == null) goto L48;
        r21.setOnClickPendingIntent(R.id.tv_right, r13.b());
    L48:
        RemoteViews r22 = r0.a();
        if (r22 == null) goto L51;
        r22.setTextViewText(R.id.tv_left, x0.k(R.string.btn_push_look));
    L51:
        RemoteViews r23 = r0.a();
        if (r23 == null) goto L55;
        r23.setTextViewText(R.id.tv_right, x0.k(R.string.btn_push_go));
        goto L55
    }

    private final void t(final Context r2, final boolean r3, final Function1<? super n, Unit> r4) {
        com.yy.base.taskexecutor.u.q(new v(this, r3, r2, r4));
    }

    private static final void u(PushNotification r2, boolean r3, Context r4, final Function1 r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$context");
        Intrinsics.checkNotNullParameter(r5, "$callback");
        final n r0 = new n();     // Catch: Exception -> L10
        NotificationCompat.d r6 = r2.j(r3);     // Catch: Exception -> L10
        r0.c(r6);     // Catch: Exception -> L10
        u r1 = r2.r(r4);     // Catch: Exception -> L10
        r2.s(r4, r1, r6);     // Catch: Exception -> L10
        r6.p(r1.b());     // Catch: Exception -> L10
        if (Build.VERSION.SDK_INT >= 24) goto L6;
    L8:
        com.yy.base.taskexecutor.u.W(new w(r5, r0));     // Catch: Exception -> L10
        return;
    L6:
        if (r2.y() == false) goto L8;
        r0.d(r2.k());     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.yy.base.logger.m.c("PushNotification", "prepareBuilder fail", e, new Object[0]);
        NotificationTrack.r(r2.a, "-1");
    }

    private static final void v(Function1 r1, n r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "$builderBundle");
        r1.invoke(r2);
    }

    private final void w() {
        if (this.a.B() != PushSourceType.kPushSourceBBSPostLike) goto L5;
    L6:
        JSONObject r0 = this.a.w().optJSONObject("post");
        if (r0 == null) goto L9;
        String r1 = r0.optString("postid", "");
        int r2 = r0.optInt("batch_count", 0);
        a r3 = e;
        NotifyIdInfo r4 = this.b;
        Intrinsics.checkNotNullExpressionValue(r1, "postId");
        a.a(r3, r4, r1, r2);
    L9:
        this.a.W(this.b);
        return;
    L5:
        if (this.a.B() != PushSourceType.kPushSourceBBSCommentLike) goto L9;
        goto L6
    }

    private final boolean y() {
        if (com.yy.appbase.account.b.u() == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L11;
        return r0;
    L11:
        return !s.e().i();
    L5:
        if (this.a.l() != GroupType.PUSH_BACKSTAGE) goto L8;
        r0 = false;
        goto L9
    }

    @NotNull
    public final PushNotificationData m() {
        return this.a;
    }

    public final void x(@NotNull Context r11) {
        Intrinsics.checkNotNullParameter(r11, "context");
        if (e.g(this.b) == true) goto L5;
        return;
    L5:
        if (this.d == false) goto L7;
    L10:
        com.yy.base.logger.m.l("PushNotification", "reshow pushId: " + this.a.z() + ", content: " + this.a.g(), new Object[0]);
        A(r11, this.c);
        d1.x("screen_present_time", System.currentTimeMillis());
        this.d = false;
        NotificationTrack.D(this.a);
        return;
    L7:
        if ((System.currentTimeMillis() - d1.m("screen_present_time")) >= 3600000) goto L10;
        com.yy.base.logger.m.w("PushNotification", "reshow pushId: " + this.a.z() + ", content: " + this.a.g() + " ignore, during is less than one hour", new Object[0]);
    }

    public final void z(@NotNull final Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        s.e().g(this.a, new PushNotification$show$1(this, r4));
    }
}
