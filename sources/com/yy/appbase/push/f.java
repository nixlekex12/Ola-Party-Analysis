package com.yy.appbase.push;

import android.os.Build;
import android.text.TextUtils;
import android.util.LongSparseArray;
import com.huawei.hms.android.HwBuildEx;
import ikxd.msg.PushSourceType;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    private LongSparseArray<Integer> a;
    private AtomicInteger b;
    private AtomicInteger c;

    static /* synthetic */ class a {
    }

    private static class b {
        private static final f a = null;

        static {
            a = new f(null);
        }

        static /* synthetic */ f a() {
            return a;
        }
    }

    private f() {
        this.a = new LongSparseArray();
        this.b = new AtomicInteger(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        this.c = new AtomicInteger();
    }

    /* synthetic */ f(a r1) {
        this();
    }

    private int a(PushNotificationData r3) {
        if (r3 != null) goto L4;
        JSONObject r4 = null;
    L5:
        if (r4 == null) goto L7;
        String r5 = r4.optString("roomid");
    L9:
        if (TextUtils.isEmpty(r5) == true) goto L13;
        return r5.concat("invite").hashCode();
    L13:
        return (int) com.yy.appbase.account.b.n();
    L7:
        r5 = "";
        goto L9
    L4:
        r4 = r3.w().optJSONObject("vchat");
        goto L5
    }

    public static f c() {
        return b.a();
    }

    private int d(PushNotificationData r3) {
        if (f() == false) goto L7;
        return r3.l().getId() + 10066329;
    L7:
        if (o.h(r3.B(), r3.w()) == true) goto L32;
        if (r3.B() == PushSourceType.kPushSourceGameInvite) goto L32;
        if (r3.B() != PushSourceType.kPushSourceChannel) goto L20;
        String r4 = r3.f();
        if (TextUtils.isEmpty(r4) == true) goto L18;
        return r4.hashCode();
    L18:
        return (int) com.yy.appbase.account.b.n();
    L20:
        if (r3.l() != GroupType.PUSH_BACKSTAGE) goto L26;
        int r5 = this.b.incrementAndGet();
        if (r5 <= 10003) goto L33;
        this.b.set(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        return this.b.incrementAndGet();
    L33:
        return r5;
    L26:
        if (r3.B() != PushSourceType.kPushSourceChannelInvite) goto L30;
        return a(r3);
    L30:
        return this.c.incrementAndGet();
    L32:
        return (int) r3.I();
    }

    private int e(PushNotificationData r5) {
        long r0 = r5.I();
        if (r0 > 0) goto L7;
        return this.c.incrementAndGet();
    L7:
        if (this.a.indexOfKey(r0) > 0) goto L9;
        int r6 = this.c.incrementAndGet();
        this.a.put(r0, Integer.valueOf(r6));
        return r6;
    L9:
        return this.a.get(r0).intValue();
    }

    private boolean f() {
        boolean r0 = "xiaomi".equalsIgnoreCase(Build.MANUFACTURER);
        com.yy.base.logger.m.l("NotificationIdGenerator", "isMIui:" + r0, new Object[0]);
        return r0;
    }

    public int b(PushNotificationData r3) {
        if (r3 != null) goto L6;
        return -1;
    L6:
        if (Build.VERSION.SDK_INT < 24) goto L10;
        return d(r3);
    L10:
        return e(r3);
    }
}
