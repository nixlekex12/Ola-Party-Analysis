package com.yy.hiyo.pk.video.data;

import android.text.TextUtils;
import androidx.lifecycle.n;
import biz.ActivityEntry;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.logger.m;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.data.entity.g;
import com.yy.hiyo.pk.video.data.model.h;
import com.yy.hiyo.pk.video.data.model.i;
import com.yy.hiyo.pk.video.data.notify.d;
import com.yy.hiyo.proto.r;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.show.api.pk.ConnectInfo;
import net.ihago.show.api.pk.ConnectNotify;
import net.ihago.show.api.pk.ConnectStatus;
import net.ihago.show.api.pk.EPhase;
import net.ihago.show.api.pk.MediaStatus;
import net.ihago.show.api.pk.PKAnchorEntranceNotify;
import net.ihago.show.api.pk.PkInviteNotify;
import net.ihago.show.api.pk.PkPhaseInfo;
import net.ihago.show.api.pk.ToggleMediaNotify;
import net.ihago.show.api.pk.UserPkStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkDataManager {

    @NotNull
    public static final a f = null;

    @Nullable
    private static n g;

    @NotNull
    private static final j<PkAwardResource> h = null;

    @Nullable
    private volatile String a;
    private volatile boolean b;
    private volatile long c;

    @NotNull
    private final j d;

    @NotNull
    private final j e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final PkAwardResource a() {
            return (PkAwardResource) PkDataManager.b().getValue();
        }

        @NotNull
        public final PkAwardResource b() {
            return a();
        }

        @NotNull
        public final n c() {
            if (PkDataManager.a() == null) goto L6;
            n r0 = PkDataManager.a();
            Intrinsics.e(r0);
            return r0;
        L6:
            return com.yy.hiyo.mvp.base.c.b.a();
        }
    }

    public static final class b implements com.yy.hiyo.pk.video.data.notify.b {
        final /* synthetic */ PkDataManager a;

        b(PkDataManager r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.pk.video.data.notify.b
        public void a(@NotNull ToggleMediaNotify r2) {
            Intrinsics.checkNotNullParameter(r2, "toggleMediaNotify");
            PkDataManager.f(this.a, r2);
        }

        @Override // com.yy.hiyo.pk.video.data.notify.b
        public void b(@NotNull PKAnchorEntranceNotify r2) {
            Intrinsics.checkNotNullParameter(r2, "pkAnchorEntrance");
            PkDataManager.c(this.a).b(r2);
        }

        @Override // com.yy.hiyo.pk.video.data.notify.b
        public void c(@NotNull PkPhaseInfo r2, @NotNull ConnectInfo r3) {
            Intrinsics.checkNotNullParameter(r2, "pkPhaseInfo");
            Intrinsics.checkNotNullParameter(r3, "connectInfo");
            PkDataManager.d(this.a, r2, r3);
        }

        @Override // com.yy.hiyo.pk.video.data.notify.b
        public void d(@NotNull PkInviteNotify r2) {
            Intrinsics.checkNotNullParameter(r2, "pkInvite");
            PkDataManager.i(this.a, r2);
        }

        @Override // com.yy.hiyo.pk.video.data.notify.b
        public void e(@NotNull ConnectNotify r2) {
            Intrinsics.checkNotNullParameter(r2, "connectNotify");
            PkDataManager.c(this.a).e(r2);
        }

        @Override // com.yy.hiyo.pk.video.data.notify.b
        public void g(@NotNull ActivityEntry r2) {
            Intrinsics.checkNotNullParameter(r2, "activityEntry");
            PkDataManager.c(this.a).g(r2);
        }
    }

    public static final class c implements a0 {
        final /* synthetic */ PkDataManager a;
        final /* synthetic */ PkInviteNotify b;

        c(PkDataManager r1, PkInviteNotify r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
            m.l("FTPK_PkData", "getUserInfo is Empty!", new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r10, @Nullable List<UserInfoKS> r11) {
            if (r11 != null) goto L5;
        L19:
            m.l("FTPK_PkData", "getUserInfo is Empty!", new Object[0]);
            return;
        L5:
            if ((!r11.isEmpty()) == false) goto L19;
            long r2 = r11.get(0).uid;
            String r1 = r11.get(0).nick;
            if (r1 != null) goto L9;
            String r5 = "";
        L10:
            String r3 = r11.get(0).avatar;
            if (r3 != null) goto L13;
            String r6 = "";
        L14:
            int r7 = UserPkStatus.USER_PKSTATUS_NONE.getValue();
            String r4 = r11.get(0).country;
            if (r4 != null) goto L17;
            String r8 = "";
        L18:
            PkDataManager.e(this.a, this.b, new PkUserData(r2, r5, r6, r7, r8, String.valueOf(r11.get(0).vid)));
            return;
        L17:
            r8 = r4;
            goto L18
        L13:
            r6 = r3;
            goto L14
        L9:
            r5 = r1;
            goto L10
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    static {
        f = new a(null);
        h = k.b(PkDataManager$Companion$mPkAwardResource$2.INSTANCE);
    }

    public PkDataManager() {
        v();
        this.d = k.b(PkDataManager$mPkDataRepository$2.INSTANCE);
        this.e = k.b(new PkDataManager$mPkPreviewModel$2(this));
    }

    public static final /* synthetic */ n a() {
        return g;
    }

    public static final /* synthetic */ j b() {
        return h;
    }

    public static final /* synthetic */ i c(PkDataManager r0) {
        return r0.n();
    }

    public static final /* synthetic */ void d(PkDataManager r0, PkPhaseInfo r1, ConnectInfo r2) {
        r0.s(r1, r2);
    }

    public static final /* synthetic */ void e(PkDataManager r0, PkInviteNotify r1, PkUserData r2) {
        r0.t(r1, r2);
    }

    public static final /* synthetic */ void f(PkDataManager r0, ToggleMediaNotify r1) {
        r0.u(r1);
    }

    public static final /* synthetic */ void g(PkDataManager r0, String r1, boolean r2) {
        r0.w(r1, r2);
    }

    public static final /* synthetic */ void h(PkDataManager r0, long r1) {
        r0.x(r1);
    }

    public static final /* synthetic */ void i(PkDataManager r0, PkInviteNotify r1) {
        r0.y(r1);
    }

    private final LinkedHashMap<String, com.yy.hiyo.pk.video.data.a> m() {
        return (LinkedHashMap) this.d.getValue();
    }

    private final i n() {
        return (i) this.e.getValue();
    }

    private final void s(PkPhaseInfo r6, ConnectInfo r7) {
        if (TextUtils.isEmpty(r6.pk_id) == false) goto L5;
    L16:
        Long r0 = r6.pking_finish_timestamp;
        Intrinsics.checkNotNullExpressionValue(r0, "pkPhaseInfo.pking_finish_timestamp");
        x(r0.longValue());
        i r1 = n();
        String r3 = r6.pk_id;
        Intrinsics.checkNotNullExpressionValue(r3, "pkPhaseInfo.pk_id");
        r1.n(r3, r7);
        if (TextUtils.isEmpty(r6.pk_id) == true) goto L23;
        com.yy.hiyo.pk.video.data.a r2 = m().get(r6.pk_id);
        if (r2 == null) goto L23;
        h r4 = r2.b();
        if (r4 == null) goto L23;
        r4.P(r6, r7);
    L23:
        Integer r8 = r6.phase;
        int r9 = EPhase.EPHASE_PK_NOSTART.getValue();
        if (r8 != null) goto L27;
        return;
    L27:
        if (r8.intValue() != r9) goto L30;
        this.b = false;
        return;
    L30:
        return;
    L5:
        if (TextUtils.isEmpty(this.a) == false) goto L7;
    L8:
        String r5 = r6.pk_id;
        Intrinsics.checkNotNullExpressionValue(r5, "pkPhaseInfo.pk_id");
        Integer r10 = r7.status;
        int r11 = ConnectStatus.CONNECT_STATUS_CONNECTING.getValue();
        if (r10 != null) goto L12;
    L14:
        boolean r12 = false;
    L15:
        w(r5, r12);
        goto L16
    L12:
        if (r10.intValue() != r11) goto L14;
        r12 = true;
        goto L15
    L7:
        if (Intrinsics.c(this.a, r6.pk_id) == true) goto L16;
        goto L8
    }

    private final void t(PkInviteNotify r5, PkUserData r6) {
        Integer r0 = r5.operation;
        if (r0 != null) goto L6;
    L10:
        com.yy.hiyo.pk.video.data.entity.c r1 = new com.yy.hiyo.pk.video.data.entity.c(r6, r5);
        n().d(r1);
        if (TextUtils.isEmpty(r5.pk_id) == true) goto L18;
        com.yy.hiyo.pk.video.data.a r7 = m().get(r5.pk_id);
        if (r7 == null) goto L19;
        com.yy.hiyo.pk.video.data.model.j r8 = r7.c();
        if (r8 == null) goto L20;
        r8.d(r1);
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L6:
        if (r0.intValue() != 2) goto L10;
        String r2 = r5.pk_id;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.pk_id");
        w(r2, true);
        i r3 = q();
        Long r4 = r5.from_uid;
        Intrinsics.checkNotNullExpressionValue(r4, "notify.from_uid");
        com.yy.hiyo.pk.video.data.entity.h r9 = r3.y(r4.longValue());
        if (r9 == null) goto L10;
        String r10 = r5.pk_id;
        Intrinsics.checkNotNullExpressionValue(r10, "notify.pk_id");
        p(r10).b().x(r9);
        goto L10
    }

    private final void u(ToggleMediaNotify r10) {
        String r1 = r10.cid;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.cid");
        Long r0 = r10.uid;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.uid");
        long r2 = r0.longValue();
        if (r10.media_status == MediaStatus.MS_Video) goto L5;
        boolean r4 = true;
    L6:
        g r8 = new g(r1, r2, r4, false, 8, null);
        com.yy.hiyo.pk.video.data.a r11 = o();
        if (r11 == null) goto L12;
        h r12 = r11.b();
        if (r12 == null) goto L13;
        r12.p(r8);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r4 = false;
        goto L6
    }

    private final void v() {
        r.o().B(new d(new b(this)));
        r.o().B(new com.yy.hiyo.pk.video.data.notify.c(new PkDataManager$registerPkNotify$2(this)));
    }

    private final void w(String r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    private final void x(long r1) {
        this.c = r1;
    }

    private final void y(PkInviteNotify r7) {
        Long r0 = r7.from_uid;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.from_uid");
        if (r0.longValue() <= 0) goto L5;
        com.yy.appbase.kvomodule.module.c r1 = (com.yy.appbase.kvomodule.module.c) e.i(com.yy.appbase.kvomodule.module.c.class);
        Long r2 = r7.from_uid;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.from_uid");
        r1.p(r2.longValue(), new c(this, r7));
        return;
    L5:
        m.l("FTPK_PkData", "notify.from_uid is null!", new Object[0]);
    }

    public final void j() {
        this.b = false;
        n().a();
        Iterator<Map.Entry<String, com.yy.hiyo.pk.video.data.a>> r0 = m().entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<String, com.yy.hiyo.pk.video.data.a> r1 = r0.next();
        String r2 = r1.getKey();
        r1.getValue().a();
        goto L4
    }

    public final long k() {
        return this.c;
    }

    @Nullable
    public final String l() {
        return this.a;
    }

    @Nullable
    public final com.yy.hiyo.pk.video.data.a o() {
        if (TextUtils.isEmpty(this.a) == true) goto L5;
        String r0 = this.a;
        Intrinsics.e(r0);
        return p(r0);
    L5:
        m.l("FTPK_PkData", "pk id is Null, can't get getPkDataRepository", new Object[0]);
        return null;
    }

    @NotNull
    public final synchronized com.yy.hiyo.pk.video.data.a p(@NotNull String r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "pkId");     // Catch: Throwable -> L15
        if (m().containsKey(r5) == false) goto L6;
        com.yy.hiyo.pk.video.data.a r6 = m().get(r5);     // Catch: Throwable -> L15
        Intrinsics.e(r6);     // Catch: Throwable -> L15
        com.yy.hiyo.pk.video.data.a r7 = r6;     // Catch: Throwable -> L15
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "if (mPkDataRepository.co…kDataRepository\n        }");     // Catch: Throwable -> L15
        if (m().size() <= 3) goto L13;
        String r0 = m().keySet().iterator().next();     // Catch: Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r0, "mPkDataRepository.keys.iterator().next()");     // Catch: Throwable -> L15
        String r1 = r0;     // Catch: Throwable -> L15
        com.yy.hiyo.pk.video.data.a r2 = m().remove(r1);     // Catch: Throwable -> L15
        if (r2 == null) goto L12;
        r2.a();     // Catch: Throwable -> L15
    L12:
        m.l("FTPK_PkData", "PkDataRepository is Full，remove PK id = " + r1, new Object[0]);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return r7;
    L6:
        PkDataRepositoryImpl r3 = new PkDataRepositoryImpl();     // Catch: Throwable -> L15
        m().put(r5, r3);     // Catch: Throwable -> L15
        r7 = r3;
    L15:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final i q() {
        return n();
    }

    public final boolean r() {
        return this.b;
    }
}
