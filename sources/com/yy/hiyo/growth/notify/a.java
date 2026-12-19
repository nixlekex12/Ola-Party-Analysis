package com.yy.hiyo.growth.notify;

import android.content.Context;
import android.util.SparseArray;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.push.tips.PushPermissionTipManager;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r0;
import com.yy.base.utils.s1;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.growth.notify.processor.BBsProcessor;
import com.yy.hiyo.growth.notify.processor.FollowerStartLiveProcessor;
import com.yy.hiyo.growth.notify.processor.GameInviteProcessor;
import com.yy.hiyo.growth.notify.processor.ImUnReadProcessor;
import com.yy.hiyo.growth.notify.processor.NewFollowProcessor;
import com.yy.hiyo.growth.notify.processor.UserPageProcessor;
import com.yy.hiyo.im.base.o;
import com.yy.hiyo.proto.r;
import ikxd.msg.MsgInnerType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.api.userprofile.QueryRowReq;
import net.ihago.base.api.userprofile.QueryRowRes;
import net.ihago.base.api.userprofile.Row;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final C1939a h = null;

    @NotNull
    private final NotificationTestExperiment a;

    @NotNull
    private ArrayList<h5.d0> b;
    private boolean c;
    private boolean d;
    private boolean e;

    @NotNull
    private final SparseArray<List<o>> f;

    @Nullable
    private com.yy.hiyo.growth.notify.processor.c g;

    /* JADX INFO: renamed from: com.yy.hiyo.growth.notify.a$a, reason: collision with other inner class name */
    public static final class C1939a {
        private C1939a() {
        }

        public /* synthetic */ C1939a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final com.yy.hiyo.growth.notify.processor.c a(int r1) {
            switch(r1) {
                case 1: goto L10;
                case 2: goto L16;
                case 3: goto L15;
                case 4: goto L14;
                case 5: goto L13;
                case 6: goto L12;
                default: goto L11;
            };
        L11:
            return new com.yy.hiyo.growth.notify.processor.b();
        L12:
            return new FollowerStartLiveProcessor();
        L13:
            return new BBsProcessor();
        L14:
            return new UserPageProcessor();
        L15:
            return new NewFollowProcessor();
        L16:
            return new ImUnReadProcessor();
        L10:
            return new GameInviteProcessor();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(Integer.valueOf(((h5.d0) r1).c()), Integer.valueOf(((h5.d0) r2).c()));
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ a a;
        final /* synthetic */ com.yy.hiyo.growth.notify.dialog.d.b b;

        public c(a r1, com.yy.hiyo.growth.notify.dialog.d.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.b(this.a, this.b);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ a a;
        final /* synthetic */ com.yy.hiyo.growth.notify.dialog.d.b b;

        public d(a r1, com.yy.hiyo.growth.notify.dialog.d.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.b(this.a, this.b);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<QueryRowRes> {
        final /* synthetic */ a d;

        e(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(QueryRowRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull QueryRowRes r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, CrashHianalyticsData.MESSAGE);
            if (r.u(r2) == false) goto L19;
            Row r3 = r1.row;
            if (r3 == null) goto L20;
            Map<String, String> r5 = r3.columns;
            if (r5 == null) goto L21;
            a r6 = this.d;
            o r7 = new o();
            r7.M(r5.get("friend_uid"));
            r7.u(r5.get("avatar"));
            r7.A(r5.get("nick"));
            String r8 = r7.r();
            if (r8 != null) goto L11;
        L14:
            boolean r9 = true;
        L15:
            if (r9 == true) goto L17;
            a.a(r6, 6).add(r7);
        L17:
            m.l("notificationTestExp", r7.toString(), new Object[0]);
            return;
        L11:
            if (r8.length() == 0) goto L14;
            r9 = false;
            goto L15
        L21:
            return;
        L20:
            return;
        }
    }

    static {
        h = new C1939a(null);
    }

    public a(@NotNull NotificationTestExperiment r2) {
        Intrinsics.checkNotNullParameter(r2, "exp");
        this.a = r2;
        this.b = new ArrayList();
        c();
        this.f = new SparseArray();
    }

    public static final /* synthetic */ List a(a r0, int r1) {
        return r0.e(r1);
    }

    public static final /* synthetic */ void b(a r0, com.yy.hiyo.growth.notify.dialog.d.b r1) {
        r0.j(r1);
    }

    private final void c() {
        if (this.c == false) goto L5;
        return;
    L5:
        h5 r0 = this.a.d();
        if (r0 == null) goto L23;
        h5.m r1 = r0.a();
        if (r1 == null) goto L23;
        h5.c0 r2 = r1.s();
        if (r2 == null) goto L23;
        List<h5.d0> r3 = r2.a();
        if (r3 == null) goto L23;
        ArrayList<h5.d0> r4 = new ArrayList();
        Iterator<T> r5 = r3.iterator();
    L15:
        if (r5.hasNext() == false) goto L20;
        h5.d0 r6 = (h5.d0) r5.next();
        if (r6.c() <= 0) goto L15;
        r4.add(r6);
        goto L15
    L20:
        if (r4.size() <= 1) goto L22;
        kotlin.collections.r.z(r4, new b());
    L22:
        this.b = r4;
        this.c = true;
    L23:
        i();
    }

    private final List<o> e(int r4) {
        m.l("notificationTestExp", "收到消息ID:" + r4, new Object[0]);
        List<o> r0 = this.f.get(1);
        if (r0 != null) goto L6;
        ArrayList r1 = new ArrayList();
        this.f.put(r4, r1);
        return r1;
    L6:
        return r0;
    }

    private final void f() {
        c();
        if (this.e == false) goto L10;
        Iterator<T> r0 = this.b.iterator();
    L6:
        if (r0.hasNext() == false) goto L16;
        h5.d0 r3 = (h5.d0) r0.next();
        if (r3.b() != 2) goto L6;
        com.yy.hiyo.growth.notify.processor.c r4 = h.a(r3.b());
        this.g = r4;
        Intrinsics.e(r4);
        u.X(new c(this, r4.b(this.a.q(), r3, null)), 0);
        goto L6
    L16:
        return;
    L10:
        Iterator<T> r1 = this.b.iterator();
    L12:
        if (r1.hasNext() == false) goto L27;
        h5.d0 r5 = (h5.d0) r1.next();
        List<o> r6 = this.f.get(r5.b());
        if (r6 == null) goto L12;
        com.yy.hiyo.growth.notify.processor.c r7 = h.a(r5.b());
        this.g = r7;
        Intrinsics.e(r7);
        u.X(new d(this, r7.b(this.a.q(), r5, r6)), 0);
        this.f.clear();
        goto L12
    }

    private final void i() {
        long r0 = com.yy.appbase.account.b.n();
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        String r2 = s1.h(System.currentTimeMillis() - ((long) 86400000), "yearmonday", TimeZone.getTimeZone("GMT+8"));
        QueryRowReq r1 = new QueryRowReq.Builder().uid(Long.valueOf(r0)).table("hago_dm_open_push_uid_d").date(r2).build();
        r.o().M(r1, new e(this));
    }

    private final void j(com.yy.hiyo.growth.notify.dialog.d.b r4) {
        h r0 = this.a.t();
        Integer r1 = null;
        if (r0 == null) goto L7;
        if (r4 == null) goto L6;
        new com.yy.hiyo.growth.notify.dialog.d().i(r0, r4);
        goto L7
    L6:
        PushPermissionTipManager.g(this.a.q(), PushPermissionTipManager.Source.IM, null, 4, null);
    L7:
        StringBuilder r5 = new StringBuilder();
        r5.append("show dialog and the itemId:");
        com.yy.hiyo.growth.notify.processor.c r2 = this.g;
        if (r2 == null) goto L10;
        r1 = Integer.valueOf(r2.a());
    L10:
        r5.append(r1);
        m.l("notificationTestExp", r5.toString(), new Object[0]);
        this.a.Y();
    }

    public final void d(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (r0.a(r2) == false) goto L7;
        com.yy.hiyo.growth.notify.processor.c r3 = this.g;
        if (r3 == null) goto L7;
        r3.c();
    L7:
        this.g = null;
    }

    public final void g() {
        this.e = true;
    }

    public final void h(@NotNull List<?> r8) {
        Intrinsics.checkNotNullParameter(r8, "msgList");
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L49;
        Object r0 = r9.next();
        if ((r0 instanceof o) == false) goto L4;
        o r1 = (o) r0;
        int r3 = (int) r1.e();
        boolean r4 = false;
        if (r3 != MsgInnerType.kMsgInnerEm.getValue()) goto L11;
    L9:
        boolean r2 = true;
    L14:
        if (r2 == false) goto L17;
    L15:
        boolean r5 = true;
    L20:
        if (r5 == false) goto L23;
    L21:
        r4 = true;
    L25:
        if (r4 == true) goto L26;
        if (r3 == MsgInnerType.kMsgInnerFollow.getValue()) goto L31;
        if (r3 != MsgInnerType.kMsgInnerPK.getValue()) goto L44;
        JSONObject r6 = ((o) r0).t();     // Catch: Exception -> L39
        if (r6 != null) goto L37;
        long r7 = ((o) r0).l();     // Catch: Exception -> L39
    L41:
        if ((System.currentTimeMillis() - r7) <= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L4;
        List r10 = e(1);
    L28:
        r10.add(r0);
        goto L4
    L37:
        r7 = new JSONObject(r6.getString("payload")).getLong("inviteTime");     // Catch: Exception -> L39
    L39:
        r7 = r1.l();
        goto L41
    L44:
        if (r3 == MsgInnerType.kMsgInnerLike.getValue()) goto L45;
        if (r3 != MsgInnerType.kMsgInnerBBS.getValue()) goto L4;
        int r11 = 5;
    L27:
        r10 = e(r11);
        goto L28
    L45:
        r11 = 4;
        goto L27
    L31:
        r11 = 3;
        goto L27
    L26:
        r11 = 2;
        goto L27
    L23:
        if (r3 != MsgInnerType.kMsgInnerTxt.getValue()) goto L25;
    L17:
        if (r3 == MsgInnerType.kMsgInnerPic.getValue()) goto L15;
        r5 = false;
        goto L20
    L11:
        if (r3 == MsgInnerType.kMsgInnerBigEmoji.getValue()) goto L9;
        r2 = false;
        goto L14
    }

    public final void k() {
        f();
    }
}
