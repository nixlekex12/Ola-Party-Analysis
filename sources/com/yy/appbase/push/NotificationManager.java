package com.yy.appbase.push;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.hgrouter.HgRouter;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.u0;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import ikxd.msg.PushSourceType;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final enum NotificationManager extends Enum<NotificationManager> {
    private static final /* synthetic */ NotificationManager[] $VALUES = null;
    public static final NotificationManager Instance = null;
    private PushNotification mPushNotification;

    class a implements Runnable {
        final /* synthetic */ NotificationManager a;

        a(NotificationManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            NotificationManager.access$000(this.a);
            NotificationManager.access$100(this.a);
        }
    }

    class b implements com.yy.appbase.screen.c {
        final /* synthetic */ NotificationManager a;

        b(NotificationManager r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.screen.c
        public void a(Context r1) {
        }

        @Override // com.yy.appbase.screen.c
        public void b(Context r2) {
            if (com.yy.base.g.t == false) goto L5;
            return;
        L5:
            NotificationManager.access$200(this.a, r2);
        }

        @Override // com.yy.appbase.screen.c
        public void c(Context r1) {
        }
    }

    private class c implements Runnable {
        private boolean a;
        private boolean b;
        private final Context c;
        private final PushNotificationData d;
        private final AtomicBoolean f;
        final /* synthetic */ NotificationManager g;

        class a implements com.yy.base.imageloader.g.d {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ int c;
            final /* synthetic */ int d;
            final /* synthetic */ c e;

            /* JADX INFO: renamed from: com.yy.appbase.push.NotificationManager$c$a$a, reason: collision with other inner class name */
            class RunnableC0757a implements Runnable {
                final /* synthetic */ Bitmap a;
                final /* synthetic */ a b;

                RunnableC0757a(a r1, Bitmap r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    String r3 = com.yy.base.utils.s.g(this.b.a);
                    c r0 = this.b.e;
                    Uri r1 = NotificationManager.access$400(r0.g, c.b(r0), r3, this.a);
                    if (c.c(this.b.e).b0() == false) goto L5;
                    c r2 = this.b.e;
                    NotificationManager r4 = r2.g;
                    Context r5 = c.b(r2);
                    Bitmap r6 = this.a;
                    a r7 = this.b;
                    Uri r8 = NotificationManager.access$600(r4, r5, r3, r6, r7.b, r7.c, r7.d);
                L6:
                    c.c(this.b.e).Q(r1);
                    c.c(this.b.e).R(r8);
                    c.d(this.b.e);
                    return;
                L5:
                    r8 = null;
                    goto L6
                }
            }

            a(c r1, String r2, int r3, int r4, int r5) {
                this.e = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(Exception r4) {
                com.yy.base.logger.m.d("NotificationViewManager", "load avatar: %s fail", new Object[]{this.a});
                c.e(this.e, r4);
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(Bitmap r4) {
                com.yy.base.taskexecutor.u.r(new RunnableC0757a(this, r4), 1000);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.yy.base.imageloader.g.d
            public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                com.yy.base.imageloader.k.a(this, r1, r2, r3);
            }

            @Override // com.hiyo.hgimage.api.g
            public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                com.yy.base.imageloader.k.b(this, r1, r2, r3);
            }
        }

        c(NotificationManager r2, Context r3, PushNotificationData r4) {
            this.g = r2;
            this.f = new AtomicBoolean(false);
            this.c = r3.getApplicationContext();
            this.d = r4;
        }

        public static /* synthetic */ void a(c r0) {
            r0.h();
        }

        static /* synthetic */ Context b(c r0) {
            return r0.c;
        }

        static /* synthetic */ PushNotificationData c(c r0) {
            return r0.d;
        }

        static /* synthetic */ void d(c r0) {
            r0.g();
        }

        static /* synthetic */ void e(c r0, Throwable r1) {
            r0.f(r1);
        }

        private void f(Throwable r1) {
            com.yy.base.taskexecutor.u.W(this);
        }

        private void g() {
            com.yy.base.taskexecutor.u.W(this);
        }

        private void h() {
            if (this.a == true) goto L6;
            this.b = true;
            com.yy.base.logger.m.w("NotificationViewManager", "notification prepare timeout", new Object[0]);
            run();
            return;
        }

        public void i() {
            if (this.f.compareAndSet(false, true) == true) goto L16;
            return;
        L16:
            String r0 = this.d.c();     // Catch: Throwable -> L12
            if (d1.g("notify_size", true) == false) goto L10;
            if (r0 == null) goto L10;
            if (r0.contains("image/resize") == true) goto L10;
            r0 = r0 + x1.r();     // Catch: Throwable -> L12
        L10:
            int r11 = this.d.q(true);     // Catch: Throwable -> L12
            int r12 = this.d.q(false);     // Catch: Throwable -> L12
            int r13 = this.d.p();     // Catch: Throwable -> L12
            com.yy.base.imageloader.g.t0(this.c, r0, new a(this, r0, r13, r11, r12)).y(r11, r12).u(DecodeFormat.PREFER_RGB_565).C(new com.bumptech.glide.load.resource.bitmap.e[]{new com.yy.base.imageloader.transform.c(r13)}).m();     // Catch: Throwable -> L12
            com.yy.base.taskexecutor.u.X(new k(this), 15000);
            return;
        L12:
            th = move-exception;
            com.yy.base.taskexecutor.u.X(new k(this), 15000);
            throw th;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == true) goto L8;
            this.a = true;
            NotificationManager.access$900(this.g, this.c, this.d);
            if (this.b == false) goto L9;
            NotificationTrack.r(this.d, "5");
            return;
        L9:
            return;
        }
    }

    static {
        NotificationManager r0 = new NotificationManager("Instance", 0);
        Instance = r0;
        $VALUES = new NotificationManager[]{r0};
    }

    private NotificationManager(String r3, int r4) {
        super(r3, r4);
        com.yy.base.taskexecutor.u.r(new a(this), 5000);
    }

    public static /* synthetic */ void a(NotificationManager r0, Context r1, t r2) {
        r0.lambda$showNotification$0(r1, r2);
    }

    static /* synthetic */ void access$000(NotificationManager r0) {
        r0.registerScreenStateBR();
    }

    static /* synthetic */ void access$100(NotificationManager r0) {
        r0.removePushImageFiles();
    }

    static /* synthetic */ void access$200(NotificationManager r0, Context r1) {
        r0.reshowPush(r1);
    }

    static /* synthetic */ Uri access$400(NotificationManager r0, Context r1, String r2, Bitmap r3) {
        return r0.getPushBitmapUri(r1, r2, r3);
    }

    static /* synthetic */ Uri access$600(NotificationManager r0, Context r1, String r2, Bitmap r3, int r4, int r5, int r6) {
        return r0.getPushBitmapBlurUri(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ void access$900(NotificationManager r0, Context r1, PushNotificationData r2) {
        r0.handleNotificationShow(r1, r2);
    }

    public static /* synthetic */ void b(NotificationManager r0, PushNotificationData r1, Context r2) {
        r0.lambda$showNotification$3(r1, r2);
    }

    public static /* synthetic */ void c(String r0, com.yy.appbase.service.k r1) {
        lambda$showNotification$1(r0, r1);
    }

    public static /* synthetic */ void d(JSONObject r0) {
        lambda$showNotification$2(r0);
    }

    private Uri getPushBitmapBlurUri(Context r5, String r6, Bitmap r7, int r8, int r9, int r10) {
        int r11 = w0.d(r8);     // Catch: Exception -> L10
        int r2 = r11 * 2;     // Catch: Exception -> L10
        int r1 = r7.getWidth() - r2;     // Catch: Exception -> L10
        int r3 = r7.getHeight() - r2;     // Catch: Exception -> L10
        if (r1 > 0) goto L6;
        r1 = r7.getWidth();     // Catch: Exception -> L10
    L6:
        if (r3 > 0) goto L8;
        r3 = r7.getHeight();     // Catch: Exception -> L10
    L8:
        return getPushBitmapUri(r5, "blur_" + r6, com.yy.base.utils.blur.a.a(com.yy.base.memoryrecycle.b.f(com.yy.base.memoryrecycle.b.c(r7, r11, r11, r1, r3), r9, r10, true), CrashConfig.DEFAULT_MAX_NO_OF_LINES, false));
    L10:
        e = move-exception;
        com.yy.base.logger.m.c("NotificationViewManager", "getPushBitmapBlurUri error", e, new Object[0]);
        return Uri.EMPTY;
    }

    private Uri getPushBitmapUri(Context r5, String r6, Bitmap r7) {
        if (r7 == null) goto L24;
        if (r7.isRecycled() == true) goto L24;
        if (p1.E(r6) == false) goto L27;
        r6 = System.currentTimeMillis() + "";
    L27:
        String r8 = getPushImagePath(r6 + ".png");     // Catch: Exception -> L20
        if (w1.j0(r8) == true) goto L14;
        w1.A0(r7, r8, Bitmap.CompressFormat.PNG, 80);     // Catch: Exception -> L20
    L14:
        Uri r9 = Uri.EMPTY;     // Catch: Exception -> L20
        Uri r10 = FileProvider.f(r5, r5.getPackageName() + ".fileprovider", new File(r8));     // Catch: Exception -> L17
        grantPermission(r10);     // Catch: Exception -> L17
    L29:
        return r10;
    L17:
        e = move-exception;
        com.yy.base.logger.m.c("NotificationViewManager", "getPushBitmapUri error", e, new Object[0]);     // Catch: Exception -> L20
        Uri r11 = Uri.parse(r8);     // Catch: Exception -> L20
        grantPermission(r11);     // Catch: Exception -> L20
        return r11;
    L20:
        e = move-exception;
        com.yy.base.logger.m.c("NotificationViewManager", "savePushBitmapToUri error", e, new Object[0]);
        return Uri.EMPTY;
    L24:
        return Uri.EMPTY;
    }

    private String getPushImageDir() {
        StringBuilder r0 = new StringBuilder();
        r0.append(w1.W());
        String r1 = File.separator;
        r0.append(r1);
        r0.append("image");
        r0.append(r1);
        return r0.toString();
    }

    private String getPushImagePath(String r3) {
        int r0 = r3.lastIndexOf(File.separatorChar);
        if (r0 == (-1)) goto L5;
        r3 = r3.substring(r0 + 1);
    L5:
        String r1 = getPushImageDir();
        w1.x(r1);
        return r1 + r3;
    }

    private void grantPermission(Uri r4) {
        com.yy.base.g.b.grantUriPermission("com.android.systemui", r4, 1);
    }

    private void handleNotificationShow(Context r2, PushNotificationData r3) {
        PushNotification r4 = PushNotification.e.j(r3);
        this.mPushNotification = r4;
        r4.z(r2);
    }

    private boolean isPushRestricted(PushNotificationData r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        if (com.yy.base.g.t == true) goto L7;
    L17:
        boolean r1 = false;
    L18:
        if (r1 == true) goto L23;
        if (r5.r() != PushShowLimitManager.LimitType.LIMIT_SHOW) goto L25;
        return true;
    L25:
        return false;
    L23:
        return r1;
    L7:
        if (r5.B() != PushSourceType.kPushSourceOnmicro) goto L9;
    L16:
        r1 = true;
        goto L18
    L9:
        if (r5.B() == PushSourceType.kPushSourcePlatformFriendChannelSitdown) goto L16;
        if (r5.B() == PushSourceType.kPushSourceChannelOtherSitdownFollow) goto L16;
        if (r5.B() == PushSourceType.kPushSourceChannelOtherSitdownFriend) goto L16;
        if (r5.B() != PushSourceType.kPushSourceChannelDIYPush) goto L17;
        goto L16
    }

    private /* synthetic */ void lambda$showNotification$0(Context r1, t r2) {
        showNotification(r1, r2.a());
    }

    private static /* synthetic */ void lambda$showNotification$1(String r1, com.yy.appbase.service.k r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r1) == true) goto L8;
        r2.bq(r1);
        return;
    }

    private static /* synthetic */ void lambda$showNotification$2(JSONObject r2) {
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.v0, r2));
    }

    private /* synthetic */ void lambda$showNotification$3(PushNotificationData r6, Context r7) {
    L40:
        e = move-exception;
        com.yy.base.logger.m.c("NotificationViewManager", "show notification fail", e, new Object[0]);
        NotificationTrack.r(r6, "-1");
        return;
    L4:
        if (com.yy.base.g.f == true) goto L44;
    L9:
        com.yy.base.logger.m.l("NotificationViewManager", "show push data: " + r6, new Object[0]);     // Catch: Exception -> L40
        if (r6.O() == true) goto L14;
        com.yy.base.logger.m.w("NotificationViewManager", "showNotification ignore, is not valid", new Object[0]);     // Catch: Exception -> L40
        NotificationTrack.r(r6, "1");     // Catch: Exception -> L40
        return;
    L14:
        if (com.yy.appbase.push.lockscreen.d.j().k(r6.G()) == false) goto L18;
        com.yy.base.logger.m.l("NotificationViewManager", "is Lock screen push data: %s", new Object[]{r6});     // Catch: Exception -> L40
        com.yy.appbase.push.lockscreen.d.j().f(r6);     // Catch: Exception -> L40
        NotificationTrack.r(r6, "8");     // Catch: Exception -> L40
        return;
    L18:
        if (isPushRestricted(r6) == false) goto L21;
        com.yy.base.logger.m.w("NotificationViewManager", "push data: %s is shield", new Object[]{r6});     // Catch: Exception -> L40
        NotificationTrack.r(r6, "2");     // Catch: Exception -> L40
        return;
    L21:
        final JSONObject r2 = r6.v();     // Catch: Exception -> L40
        com.yy.base.taskexecutor.u.W(new g(r2));     // Catch: Exception -> L40
        if (r6.L() == false) goto L26;
        com.yy.base.logger.m.w("NotificationViewManager", "push data: %s is ignore", new Object[]{r6});     // Catch: Exception -> L40
        NotificationTrack.r(r6, "3");     // Catch: Exception -> L40
        return;
    L26:
        if (r6.h() == true) goto L30;
        com.yy.base.logger.m.l("NotificationViewManager", "show notification ignore, is not customize push: " + r6.z(), new Object[0]);     // Catch: Exception -> L40
        return;
    L30:
        if (l.l() == false) goto L36;
        if (l.m(r6.B()) == false) goto L34;
        prepareNotificationAvatar(r7, r6);     // Catch: Exception -> L40
        return;
    L34:
        NotificationTrack.r(r6, "6");     // Catch: Exception -> L40
        com.yy.base.logger.m.l("NotificationViewManager", "show notification ignore, is mute: " + r6.z(), new Object[0]);     // Catch: Exception -> L40
        return;
    L36:
        if (r6.i() == false) goto L38;
        showFloatPushView(r7, r6);     // Catch: Exception -> L40
        return;
    L38:
        NotificationTrack.r(r6, "4");     // Catch: Exception -> L40
        com.yy.base.logger.m.l("NotificationViewManager", "total switch not open, not allow float push", new Object[0]);     // Catch: Exception -> L40
        return;
    L44:
        com.yy.base.logger.m.l("NotificationViewManager", "show push payload: " + r6.x(), new Object[0]);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        com.yy.base.logger.m.c("NotificationViewManager", "debug mode show push payload error", e, new Object[0]);     // Catch: Exception -> L40
        goto L9
    }

    private void prepareNotificationAvatar(Context r2, PushNotificationData r3) {
        new c(this, r2, r3).i();
    }

    private void registerScreenStateBR() {
        ((com.yy.appbase.screen.a) HgRouter.g(com.yy.appbase.screen.a.class)).n3(new b(this));
    }

    private void removePushImageFiles() {
        String r1 = getPushImageDir();
        if (p1.E(r1) == false) goto L20;
        return;
    L20:
        long r3 = System.currentTimeMillis();     // Catch: Exception -> L17
        File[] r2 = new File(r1).listFiles();     // Catch: Exception -> L17
        if (r2 == null) goto L13;
        int r7 = r2.length;     // Catch: Exception -> L17
        int r8 = 0;
        boolean r9 = false;
    L8:
        if (r8 >= r7) goto L14;
        File r10 = r2[r8];     // Catch: Exception -> L17
        if ((r3 - r10.lastModified()) <= 86400000) goto L12;
        w1.w0(r10);     // Catch: Exception -> L17
        r9 = true;
    L12:
        r8 = r8 + 1;     // Catch: Exception -> L17
    L14:
        if (r9 == false) goto L26;
        com.yy.base.logger.m.l("NotificationViewManager", "clear old push image files", new Object[0]);     // Catch: Exception -> L17
        return;
    L26:
        return;
    L13:
        r9 = false;
    L17:
        e = move-exception;
        com.yy.base.logger.m.c("NotificationViewManager", "removePushImageFiles error", e, new Object[0]);
    }

    private void reshowPush(Context r2) {
        PushNotification r0 = this.mPushNotification;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.x(r2);
    }

    private void runOnAsync(@NonNull Runnable r2) {
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        com.yy.base.taskexecutor.u.q(r2);
        return;
    L5:
        r2.run();
    }

    public static NotificationManager valueOf(String r1) {
        return (NotificationManager) Enum.valueOf(NotificationManager.class, r1);
    }

    public static NotificationManager[] values() {
        return (NotificationManager[]) $VALUES.clone();
    }

    public void cancelNotification(Context r3, String r4) {
        com.yy.base.logger.m.l("NotificationViewManager", "cancelNotification id: %d", new Object[]{r4});
        NotifyIdInfo r5 = (NotifyIdInfo) com.yy.base.utils.json.a.j(r4, NotifyIdInfo.class);
        if (r5 == null) goto L6;
        PushNotification.e.d(r5);
        return;
    }

    public void cancelNotification(PushNotificationData r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        NotifyIdInfo r3 = r2.n();
        if (r3 == null) goto L8;
        PushNotification.e.d(r3);
        return;
    }

    public PushSourceType getPushSourceType(String r4) {
        if (p1.E(r4) == true) goto L9;
        return PushSourceType.fromValue(Integer.parseInt(r4));
    L6:
        e = move-exception;
        com.yy.base.logger.m.c("NotificationViewManager", "getPushSourceType error", e, new Object[0]);
    L9:
        return PushSourceType.kPushSourceUnknown;
    }

    public void showFloatPushView(Context r6, PushNotificationData r7) {
        com.yy.base.logger.m.l("NotificationViewManager", "showFloatPushView", new Object[0]);
        FloatPushItem r0 = new FloatPushItem();
        r0.setContent(r7.g());
        r0.setImageUrl(r7.c());
        r0.setPushId(r7.z());
        r0.setPushSource(String.valueOf(r7.B().getValue()));
        r0.setTitle(r7.H());
        r0.setUid(r7.I());
        Intent r1 = new Intent("android.intent.action.VIEW");
        r1.addCategory("android.intent.category.DEFAULT");
        r1.setFlags(268435456);
        r1.setComponent(new ComponentName("com.live.party", "com.yy.hiyo.FloatWindowActivity"));
        r1.putExtra("push_float_data", r0);
        r1.putExtra("payload", r7.x());
        r1.putExtra("offline_msg", r7.N());
        r6.startActivity(r1);
        NotificationTrack.r(r7, "9");
    }

    public void showMicNotification(Context r7) {
        NotificationCompat.d r0 = new NotificationCompat.d(r7, "notify");
        PendingIntent r2 = PendingIntent.getActivity(r7, 1, new Intent(r7, r7.getClass()), u0.a(134217728));
        r0.I(PushNotification.e.f()).r(x0.k(R.string.voice_chatting)).q(x0.k(R.string.notify_click_return)).l(false).p(r2);
        Notification r1 = r0.b();
        r1.flags = 32;
        android.app.NotificationManager r8 = (android.app.NotificationManager) r7.getSystemService(RemoteMessageConst.NOTIFICATION);
        if (Build.VERSION.SDK_INT < 26) goto L11;
        NotificationChannel r3 = new NotificationChannel("notify", x0.k(R.string.voice_calls), 3);
        com.google.android.gms.ads.internal.util.f.a(r3, true);
        androidx.browser.trusted.c.a(r8, r3);
    L11:
        r8.notify(HwBuildEx.VersionCodes.CUR_DEVELOPMENT, r1);     // Catch: SecurityException -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("NotificationViewManager", e);
    }

    public void showNotification(final Context r5, final PushNotificationData r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        NotificationTrack.y(r5, r6);
        if (r6.B() == PushSourceType.kPushSourceChannel) goto L7;
    L13:
        runOnAsync(new i(this, r6, r5));
        return;
    L7:
        if (com.yy.base.g.d == false) goto L13;
        final String r0 = r6.f();
        if (ServiceManagerProxy.e() == false) goto L13;
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L13;
        r1.d(com.yy.appbase.service.k.class, new h(r0));
        goto L13
    }

    public void showNotification(@NonNull final Context r2, @NonNull final t r3) {
        Runnable r0 = new j(this, r2, r3);
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        com.yy.base.taskexecutor.u.q(r0);
        return;
    L5:
        r0.run();
    }
}
