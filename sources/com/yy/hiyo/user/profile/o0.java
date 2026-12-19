package com.yy.hiyo.user.profile;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import biz.UserInfo;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvo.UserInfoKS_;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.hiidostatis.api.StatisContent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import net.ihago.uinfo.api.uinfo.ERet;
import net.ihago.uinfo.api.uinfo.GetUinfoByVerReq;
import net.ihago.uinfo.api.uinfo.GetUinfoByVerRes;
import net.ihago.uinfo.api.uinfo.UIDVer;
import net.ihago.uinfo.api.uinfo.UpdateUinfoReq;
import net.ihago.uinfo.api.uinfo.UpdateUinfoRes;

/* JADX INFO: loaded from: classes9.dex */
public class o0 {
    private com.yy.appbase.db.orm.f<UserInfoKS> a;
    private HashMap<Long, UserInfoKS> b;
    private ArrayList<UserInfoKS> c;
    private net.ihago.uinfo.api.uinfo.a d;
    private volatile boolean e;
    private final Map<Long, Long> f;
    private final List<l> g;
    private final Object h;
    private final UserInfo i;

    class a implements com.yy.appbase.service.oos.b {
        final /* synthetic */ AtomicBoolean a;
        final /* synthetic */ com.yy.appbase.callback.b b;
        final /* synthetic */ AtomicBoolean c;
        final /* synthetic */ Map d;
        final /* synthetic */ o0 e;

        a(o0 r1, AtomicBoolean r2, com.yy.appbase.callback.b r3, AtomicBoolean r4, Map r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r3, int r4, Exception r5) {
            this.a.set(true);
            com.yy.base.logger.m.d("NewUserInfoModel", "doUploadAvatarAndSceneImage upload avatar failed, errorCode: " + r4 + ", e: " + Log.getStackTraceString(r5), new Object[0]);
            if (this.b != null) goto L5;
            return;
        L5:
            if (this.c.getAndSet(true) == true) goto L9;
            this.b.W8(-1, "upload avatar failed.", new Object[0]);
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r5) {
            com.yy.base.logger.m.l("NewUserInfoModel", "doUploadAvatarAndSceneImage upload avatar success, key: " + r5.getObjectKey() + ", path: " + r5.getUploadFilePath() + ", url: " + r5.mUrl + ", fileSize: " + r5.mFileSize, new Object[0]);
            if (TextUtils.isEmpty(r5.mUrl) == false) goto L10;
            this.a.set(true);
            if (this.b != null) goto L7;
            return;
        L7:
            if (this.c.getAndSet(true) == true) goto L17;
            this.b.W8(-1, "upload avatar failed.", new Object[0]);
            return;
        L17:
            return;
        L10:
            this.d.put("avatar", r5.mUrl);
            if (this.d.size() == 2) goto L13;
            return;
        L13:
            if (this.a.get() == true) goto L19;
            o0.k(this.e, (String) this.d.get("avatar"), (String) this.d.get("bodyShot"), this.b);
            return;
        }
    }

    class b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ AtomicBoolean a;
        final /* synthetic */ Map b;
        final /* synthetic */ com.yy.appbase.callback.b c;
        final /* synthetic */ AtomicBoolean d;
        final /* synthetic */ o0 e;

        b(o0 r1, AtomicBoolean r2, Map r3, com.yy.appbase.callback.b r4, AtomicBoolean r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r3, int r4, Exception r5) {
            this.a.set(true);
            com.yy.base.logger.m.d("NewUserInfoModel", "doUploadBodyShot upload scene failed, errorCode: " + r4 + ", e: " + Log.getStackTraceString(r5), new Object[0]);
            if (this.c != null) goto L5;
            return;
        L5:
            if (this.d.getAndSet(true) == true) goto L9;
            this.c.W8(-1, "upload scene failed.", new Object[0]);
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r5) {
            com.yy.base.logger.m.l("NewUserInfoModel", "bodyShot upload success", new Object[0]);
            if (TextUtils.isEmpty(r5.mUrl) == false) goto L6;
            com.yy.base.logger.m.l("NewUserInfoModel", "bodyShot upload request url empty", new Object[0]);
            this.a.set(true);
            return;
        L6:
            this.b.put("bodyShot", r5.mUrl);
            if (this.b.size() == 2) goto L9;
            return;
        L9:
            if (this.a.get() == true) goto L13;
            o0.k(this.e, (String) this.b.get("avatar"), (String) this.b.get("bodyShot"), this.c);
            return;
        }
    }

    class c implements com.yy.appbase.service.callback.v {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ o0 b;

        c(o0 r1, com.yy.appbase.callback.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r3, long r4) {
            com.yy.base.logger.m.d("NewUserInfoModel", "doUpdateAvatar3dInfo updateInfo error, code: " + r4 + ", reason: " + r3, new Object[0]);
            com.yy.appbase.callback.b r5 = this.a;
            if (r5 == null) goto L6;
            r5.W8(-1, "update user info failed.", new Object[0]);
            return;
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull UserInfoKS r5) {
            com.yy.base.logger.m.l("NewUserInfoModel", "doUpdateAvatar3dInfo updateInfo success", new Object[0]);
            com.yy.appbase.callback.b r1 = this.a;
            if (r1 == null) goto L6;
            r1.O1(r5, new Object[0]);
            return;
        }
    }

    class d implements com.yy.base.callback.a<com.yy.appbase.service.o> {
        final /* synthetic */ o0 a;

        d(o0 r1) {
            this.a = r1;
        }

        public void a(com.yy.appbase.service.o r3) {
            o0.g(this.a, r3.q3(UserInfoKS.class));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.appbase.service.o r1) {
            a(r1);
        }
    }

    class e implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ o0 b;

        e(o0 r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.service.o r0 = (com.yy.appbase.service.o) ServiceManagerProxy.getService(com.yy.appbase.service.o.class);     // Catch: Exception -> L12
            if (o0.f(this.b) != null) goto L11;
            int r1 = this.a;     // Catch: Exception -> L12
            if (r1 < 0) goto L18;
            if (r0 == null) goto L9;
            o0.g(this.b, r0.q3(UserInfoKS.class));     // Catch: Exception -> L12
        L15:
            return;
        L9:
            o0.h(this.b, r1 - 1);     // Catch: Exception -> L12
            goto L15
        L18:
            return;
        L11:
            return;
        L12:
            e = move-exception;
            com.yy.base.logger.m.d("NewUserInfoModel", "initUserInfoTable error: " + e, new Object[0]);
        }
    }

    class f extends com.yy.hiyo.proto.callback.k<UpdateUinfoRes> {
        final /* synthetic */ com.yy.appbase.service.callback.v g;
        final /* synthetic */ long h;
        final /* synthetic */ o0 i;

        f(o0 r1, String r2, com.yy.appbase.service.callback.v r3, long r4) {
            this.i = r1;
            this.g = r3;
            this.h = r4;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((UpdateUinfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r12, int r13) {
            super.u(r12, r13);
            com.yy.base.logger.m.l("NewUserInfoModel", "updateInfo onError code %d, msg %s", new Object[]{Integer.valueOf(r13), r12});
            o0.j(this.i, this.h, null, r13, r12, this.g);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((UpdateUinfoRes) r1, r2, r4);
        }

        public void x(@NonNull UpdateUinfoRes r10, long r11, String r13) {
            super.w(r10, r11, r13);
            com.yy.base.logger.m.l("NewUserInfoModel", "updateInfo onResponse code %d, msg %s", new Object[]{Long.valueOf(r11), r13});
            if (com.yy.base.utils.g.e() == false) goto L6;
            com.yy.base.logger.m.l("NewUserInfoModel", "updateInfo res: " + com.yy.base.utils.json.a.o(r10), new Object[0]);
        L6:
            if (q(r11) == true) goto L8;
        L13:
            o0.j(this.i, this.h, r10, r11, r13, this.g);
            return;
        L8:
            if (r10.info.__isDefaultInstance() == true) goto L13;
            UserInfo r0 = r10.info;
            UserInfoKS r1 = q2.a(r0, this.i.v(r0.uid.longValue()));
            com.yy.appbase.service.callback.v r2 = this.g;
            if (r2 == null) goto L12;
            r2.b(r1);
        L12:
            o0.i(1, true, 0, r13, SystemClock.uptimeMillis() - this.h);
        }
    }

    class g implements Runnable {
        final /* synthetic */ com.yy.appbase.service.callback.t a;
        final /* synthetic */ List b;
        final /* synthetic */ o0 c;

        g(o0 r1, com.yy.appbase.service.callback.t r2, List r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.service.callback.t r0 = this.a;
            if (r0 == null) goto L9;
            List<UserInfoKS> r1 = this.b;
            if (r1 != null) goto L7;
            r1 = new ArrayList(0);
        L7:
            r0.b(r1);
            return;
        }
    }

    class h implements com.yy.appbase.service.callback.t {
        final /* synthetic */ AtomicBoolean a;
        final /* synthetic */ List b;
        final /* synthetic */ List c;
        final /* synthetic */ com.yy.appbase.service.callback.t d;
        final /* synthetic */ List e;
        final /* synthetic */ o0 f;

        h(o0 r1, AtomicBoolean r2, List r3, List r4, com.yy.appbase.service.callback.t r5, List r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r3, long r4) {
            if (this.a.get() == false) goto L5;
            return;
        L5:
            this.a.set(true);
            com.yy.appbase.service.callback.t r0 = this.d;
            if (r0 == null) goto L9;
            r0.a(r3, r4);
            return;
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r2) {
            if (this.a.get() == false) goto L5;
            return;
        L5:
            this.b.addAll(r2);
            if (this.b.size() != this.c.size()) goto L15;
            com.yy.appbase.service.callback.t r3 = this.d;
            if (r3 == null) goto L16;
            List r0 = this.e;
            if (r0 == null) goto L12;
            r0.addAll(this.b);
            r3 = this.d;
            List<UserInfoKS> r1 = this.e;
        L13:
            r3.b(r1);
            return;
        L12:
            r1 = this.b;
            goto L13
        L16:
            return;
        }
    }

    class i implements com.yy.appbase.service.callback.t {
        final /* synthetic */ AtomicBoolean a;
        final /* synthetic */ List b;
        final /* synthetic */ List c;
        final /* synthetic */ com.yy.appbase.service.callback.t d;
        final /* synthetic */ o0 e;

        i(o0 r1, AtomicBoolean r2, List r3, List r4, com.yy.appbase.service.callback.t r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r3, long r4) {
            if (this.a.get() == false) goto L5;
            return;
        L5:
            this.a.set(true);
            com.yy.appbase.service.callback.t r0 = this.d;
            if (r0 == null) goto L9;
            r0.a(r3, r4);
            return;
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r2) {
            if (this.a.get() == false) goto L5;
            return;
        L5:
            this.b.addAll(r2);
            if (this.b.size() != this.c.size()) goto L11;
            com.yy.appbase.service.callback.t r3 = this.d;
            if (r3 == null) goto L12;
            r3.b(this.b);
            return;
        L12:
            return;
        }
    }

    class j implements Runnable {
        final /* synthetic */ com.yy.appbase.service.callback.t a;
        final /* synthetic */ UserInfoKS b;
        final /* synthetic */ o0 c;

        j(o0 r1, com.yy.appbase.service.callback.t r2, UserInfoKS r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.service.callback.t r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(Collections.singletonList(this.b));
            return;
        }
    }

    class k implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ long d;
        final /* synthetic */ int f;

        k(boolean r1, String r2, int r3, long r4, int r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == false) goto L5;
        L12:
            String r2 = "0";
            if (this.c == 2) goto L15;
            String r0 = "hyuserinfo/" + this.c;
            long r3 = this.d;
            if (this.a == true) goto L23;
        L22:
            r2 = String.valueOf(this.f);
        L23:
            com.yy.yylite.commonbase.hiido.i.I(r0, r3, r2);
            return;
        L15:
            if (com.yy.base.utils.c1.d() == false) goto L25;
            r0 = "hyuserinfo/" + this.c;
            r3 = this.d;
            if (this.a == false) goto L22;
        L25:
            return;
        L5:
            if (com.yy.base.utils.p1.G(this.b) == false) goto L12;
            if (com.yy.base.utils.network.g.O(com.yy.base.g.b) == false) goto L12;
            StatisContent r1 = new StatisContent();
            r1.h("act", "hagoperf");
            r1.f("ifield", this.c);
            r1.f("ifieldtwo", this.a ? 1 : 0);
            r1.f("ifieldthree", com.yy.base.utils.network.g.O(com.yy.base.g.b) ? 1 : 0);
            if (com.yy.base.utils.p1.G(this.b) == false) goto L11;
            r1.h("sfield", this.b);
        L11:
            r1.f("ifieldfive", com.yy.base.env.l.K() ? 1 : 0);
            r1.h("perftype", "userinfo");
            com.yy.yylite.commonbase.hiido.i.M(r1);
            goto L12
        }
    }

    private static class l {

        @NonNull
        public List<UIDVer> a;

        @NonNull
        public com.yy.appbase.service.callback.t b;

        public l(@NonNull List<UIDVer> r1, @NonNull com.yy.appbase.service.callback.t r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public o0() {
        this.b = new HashMap();
        this.d = (net.ihago.uinfo.api.uinfo.a) com.yy.hiyo.proto.p0.a(net.ihago.uinfo.api.uinfo.a.class);
        this.e = false;
        this.f = new HashMap();
        this.g = new ArrayList();
        this.h = new byte[0];
        this.i = new UserInfo.Builder().uid(1L).hide_recomm(1L).on_micro(1L).hn(1L).hide_location(1L).flag_bit(1L).sex(1L).avatar("1").sign("1").nick("1").birthday("1").region("1").country("1").update_type(1L).last_last_login_time(1L).hometown("1").last_login_location("1").ver(1L).vlv(1L).vid(1L).first_login_time(1L).utype(1).atype(1L).job("1").label_ids(Collections.singletonList(1)).ovid(1L).sex_update_time(1L).certifications(Collections.singletonList("1")).avatar3d("1").avatar_scene("1").scene3d("1").reg_source(1).build();
        com.yy.appbase.service.o r1 = (com.yy.appbase.service.o) ServiceManagerProxy.getService(com.yy.appbase.service.o.class);
        if (r1 != null) goto L5;
        ServiceManagerProxy.d().d(com.yy.appbase.service.o.class, new d(this));
    L7:
        if (this.a != null) goto L10;
        x(20);
        return;
    L10:
        return;
    L5:
        this.a = r1.q3(UserInfoKS.class);
        goto L7
    }

    private static /* synthetic */ void A(l r2, String r3, Long r4) {
        r2.b.a(r3, r4.longValue());
    }

    private static /* synthetic */ Unit B(List r8, long r9, GetUinfoByVerRes r11, final Long r12, final String r13) {
        if (r8 == null) goto L7;
        Iterator r10 = r8.iterator();
    L5:
        if (r10.hasNext() == false) goto L7;
        final l r14 = (l) r10.next();
        com.yy.base.thread.c.e(1, new n0(r14, r13, r12));
    L7:
        I(2, false, r12.intValue(), "code " + r12 + ", msg " + r13, SystemClock.uptimeMillis() - r9);
        return null;
    }

    private /* synthetic */ void C() {
        Object r0 = this.h;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L12
        Iterator<Map.Entry<Long, Long>> r2 = this.f.entrySet().iterator();     // Catch: Throwable -> L12
    L6:
        if (r2.hasNext() == false) goto L8;
        Map.Entry<Long, Long> r3 = r2.next();     // Catch: Throwable -> L12
        r1.add(new UIDVer.Builder().uid(r3.getKey()).ver(r3.getValue()).build());     // Catch: Throwable -> L12
        goto L6
    L8:
        this.f.clear();     // Catch: Throwable -> L12
        ArrayList r4 = new ArrayList(this.g);     // Catch: Throwable -> L12
        this.g.clear();     // Catch: Throwable -> L12
        this.e = false;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        p(r1, r4);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private void H(@NonNull List<UIDVer> r9, @Nullable com.yy.appbase.service.callback.t r10) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("NewUserInfoModel", "scheduleRequestUserInfos: " + TextUtils.join(",", r9), new Object[0]);
    L5:
        com.yy.base.logger.m.l("NewUserInfoModel", "scheduleRequestUserInfos req size: " + r9.size(), new Object[0]);
        Object r0 = this.h;
        monitor-enter(r0);
    L33:
        th = move-exception;
        throw th;
    L8:
        if ((this.f.size() + r9.size()) < 100) goto L15;
        if (r10 != null) goto L11;
        List<l> r11 = null;
    L12:
        p(r9, r11);     // Catch: Throwable -> L33
        monitor-exit(r0);     // Catch: Throwable -> L33
        return;
    L11:
        r11 = Collections.singletonList(new l(r9, r10));     // Catch: Throwable -> L33
        goto L12
    L15:
        Iterator<UIDVer> r1 = r9.iterator();     // Catch: Throwable -> L33
    L17:
        if (r1.hasNext() == false) goto L23;
        UIDVer r2 = r1.next();     // Catch: Throwable -> L33
        Long r3 = this.f.get(r2.uid);     // Catch: Throwable -> L33
        Map<Long, Long> r4 = this.f;     // Catch: Throwable -> L33
        Long r5 = r2.uid;     // Catch: Throwable -> L33
        if (r3 != null) goto L21;
        long r6 = r2.ver.longValue();     // Catch: Throwable -> L33
    L22:
        r4.put(r5, Long.valueOf(r6));     // Catch: Throwable -> L33
        goto L17
    L21:
        r6 = Math.min(r2.ver.longValue(), r3.longValue());     // Catch: Throwable -> L33
        goto L22
    L23:
        if (r10 == null) goto L26;
        this.g.add(new l(r9, r10));     // Catch: Throwable -> L33
    L26:
        if (this.e == false) goto L29;
        monitor-exit(r0);     // Catch: Throwable -> L33
        return;
    L29:
        this.e = true;     // Catch: Throwable -> L33
        monitor-exit(r0);     // Catch: Throwable -> L33
        com.yy.base.taskexecutor.u.r(new j0(this), 40);
    }

    private static void I(int r8, boolean r9, int r10, String r11, long r12) {
        com.yy.base.taskexecutor.u.y(new k(r9, r11, r8, r12, r10));
    }

    public static /* synthetic */ Unit a(o0 r0, List r1, List r2, long r3, GetUinfoByVerRes r5) {
        return r0.z(r1, r2, r3, r5);
    }

    public static /* synthetic */ void b(o0 r0) {
        r0.C();
    }

    public static /* synthetic */ void c(l r0, List r1) {
        y(r0, r1);
    }

    public static /* synthetic */ Unit d(List r0, long r1, GetUinfoByVerRes r3, Long r4, String r5) {
        return B(r0, r1, r3, r4, r5);
    }

    public static /* synthetic */ void e(l r0, String r1, Long r2) {
        A(r0, r1, r2);
    }

    static /* synthetic */ com.yy.appbase.db.orm.f f(o0 r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.appbase.db.orm.f g(o0 r0, com.yy.appbase.db.orm.f r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ void h(o0 r0, int r1) {
        r0.x(r1);
    }

    static /* synthetic */ void i(int r0, boolean r1, int r2, String r3, long r4) {
        I(r0, r1, r2, r3, r4);
    }

    static /* synthetic */ void j(o0 r0, long r1, UpdateUinfoRes r3, long r4, String r6, com.yy.appbase.service.callback.v r7) {
        r0.w(r1, r3, r4, r6, r7);
    }

    static /* synthetic */ void k(o0 r0, String r1, String r2, com.yy.appbase.callback.b r3) {
        r0.q(r1, r2, r3);
    }

    @Nullable
    private String m(boolean r8, @NonNull String r9) {
        com.yy.base.logger.m.l("NewUserInfoModel", "createImageFileFromBase64File imageBase64Path: " + r9, new Object[0]);
        File r2 = new File(r9);     // Catch: Exception -> L17
        if (r2.exists() == true) goto L7;
        com.yy.base.logger.m.d("NewUserInfoModel", "createBitmapFromBase64File file not exists", new Object[0]);     // Catch: Exception -> L17
        return null;
    L7:
        com.yy.base.logger.m.l("NewUserInfoModel", "createImageFileFromBase64File base64 file size: " + r2.length(), new Object[0]);     // Catch: Exception -> L17
        if (r8 == true) goto L10;
        BufferedReader r10 = new BufferedReader(new FileReader(r2));     // Catch: Exception -> L17
        StringBuilder r11 = new StringBuilder();     // Catch: Exception -> L17
    L12:
        String r3 = r10.readLine();     // Catch: Exception -> L17
        if (r3 == null) goto L15;
        r11.append(r3);     // Catch: Exception -> L17
        r11.append("\n");     // Catch: Exception -> L17
        goto L12
    L15:
        String r12 = r11.toString();     // Catch: Exception -> L17
        byte[] r13 = Base64.decode(r12.substring(r12.lastIndexOf(",") + 1), 0);     // Catch: Exception -> L17
        File r14 = new File(com.yy.base.utils.filestorage.b.l().u(), System.currentTimeMillis() + "");     // Catch: Exception -> L17
        com.yy.base.utils.w1.O0(r14, r13, 0, r13.length);     // Catch: Exception -> L17
        com.yy.base.logger.m.l("NewUserInfoModel", "createImageFileFromBase64File image file size: " + r14.length(), new Object[0]);     // Catch: Exception -> L17
        return r14.getAbsolutePath();
    L10:
        return r2.getAbsolutePath();
    L17:
        e = move-exception;
        com.yy.base.logger.m.d("NewUserInfoModel", "createBitmapFromArgbBase64 error: " + Log.getStackTraceString(e), new Object[0]);
        return null;
    }

    private void n() {
        if (this.b.size() <= 1000) goto L14;
        UserInfoKS r0 = this.b.get(Long.valueOf(com.yy.appbase.account.b.n()));
        this.b.clear();
        ArrayList<UserInfoKS> r1 = this.c;
        if (r1 == null) goto L10;
        Iterator<UserInfoKS> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        UserInfoKS r3 = r2.next();
        this.b.put(Long.valueOf(r3.uid), r3);
    L10:
        if (r0 == null) goto L15;
        this.b.put(Long.valueOf(r0.uid), r0);
        return;
    L15:
        return;
    }

    private void o() {
        int r0 = this.c.size();
        if (r0 <= 200) goto L8;
        int r3 = 0;
    L6:
        if (r3 >= (r0 - 200)) goto L10;
        this.c.remove(0);
        r3 = r3 + 1;
        goto L6
    L10:
        return;
    }

    private void p(@NonNull final List<UIDVer> r11, @Nullable final List<l> r12) {
        final long r6 = System.currentTimeMillis();
        if (com.yy.base.utils.g.e() == false) goto L5;
        com.yy.base.logger.m.l("NewUserInfoModel", "doRequestUserInfo uid size: " + r11.size() + ", uids: " + TextUtils.join(",", r11), new Object[0]);
    L5:
        this.d.a(new GetUinfoByVerReq.Builder().selector(this.i).uids(r11).build()).a().a(new k0(this, r11, r12, r6)).a(new l0(r12, r6));
    }

    private void q(String r3, String r4, @Nullable com.yy.appbase.callback.b<UserInfoKS> r5) {
        L(new UserInfo.Builder().avatar3d("1").scene3d("1").build(), new UserInfo.Builder().avatar3d(r3).scene3d(r4).build(), new c(this, r5));
    }

    private void r(@NonNull String r15, @NonNull String r16, @NonNull String r17, @NonNull String r18, @Nullable com.yy.appbase.callback.b<UserInfoKS> r19) {
        AtomicBoolean r7 = new AtomicBoolean(false);
        HashMap r8 = new HashMap();
        AtomicBoolean r9 = new AtomicBoolean(false);
        ((com.yy.appbase.service.y) ServiceManagerProxy.getService(com.yy.appbase.service.y.class)).bf(r15 + System.currentTimeMillis() + ".png", r16, new a(this, r7, r19, r9, r8));
        ((com.yy.appbase.service.y) ServiceManagerProxy.getService(com.yy.appbase.service.y.class)).bf(r17 + System.currentTimeMillis() + ".png", r18, new b(this, r7, r8, r19, r9));
    }

    private void w(long r7, @Nullable UpdateUinfoRes r9, long r10, String r12, @Nullable com.yy.appbase.service.callback.v r13) {
        com.yy.base.logger.m.d("NewUserInfoModel", "handleUpdateInfoError res %s, code %d, msg %s, startTime %d", new Object[]{r9, Long.valueOf(r10), r12, Long.valueOf(r7)});
        if (r10 != ERet.kRetUserInfoInvalid.getValue()) goto L5;
    L20:
        int r0 = R.string.userinfo_update_violations;
    L21:
        String r1 = com.yy.base.utils.x0.k(r0);
    L22:
        if (r13 == null) goto L24;
        r13.a(r1, r10);
    L24:
        StringBuilder r14 = new StringBuilder();
        r14.append("UpdateUinfo Error, code ");
        r14.append(r10);
        r14.append(", msgTip ");
        r14.append(r12);
        r14.append(", res == null: ");
        if (r9 != null) goto L27;
        boolean r11 = true;
    L28:
        r14.append(r11);
        r14.append(", userTime: ");
        r14.append(SystemClock.uptimeMillis() - r7);
        String r15 = r14.toString();
        I(1, false, (int) r10, r15, SystemClock.uptimeMillis() - r7);
        com.yy.base.logger.m.d("NewUserInfoModel", "handleUpdateInfoError :%s", new Object[]{r15});
        return;
    L27:
        r11 = false;
        goto L28
    L5:
        if (r10 == 361) goto L20;
        if (r10 != 1) goto L11;
        r0 = R.string.userinfo_update_name_violations;
        goto L21
    L11:
        if (r10 != 2) goto L14;
        r0 = R.string.userinfo_update_sign_violations;
        goto L21
    L14:
        if (r10 != 3) goto L17;
        r0 = R.string.userinfo_update_home_violations;
        goto L21
    L17:
        if (r10 != 4) goto L19;
        r0 = R.string.userinfo_update_work_violations;
        goto L21
    L19:
        r1 = r12;
        goto L22
    }

    private void x(int r4) {
        com.yy.base.taskexecutor.u.X(new e(this, r4), 500);
    }

    private static /* synthetic */ void y(l r0, List r1) {
        r0.b.b(r1);
    }

    private /* synthetic */ Unit z(List r15, List r16, long r17, GetUinfoByVerRes r19) {
        ArrayList r2 = new ArrayList(r15.size());
        Iterator<UserInfo> r3 = r19.infos.iterator();
    L4:
        if (r3.hasNext() == false) goto L16;
        UserInfo r4 = r3.next();
        UserInfoKS r8 = v(r4.uid.longValue());
        if (r8.ver > r4.ver.longValue()) goto L4;
        if (r8.shadowUid != 0) goto L9;
        UserInfoKS r5 = q2.a(r4, r8);
        if (r5.uid > 0) goto L13;
    L15:
        r2.add(r5);
        goto L4
    L13:
        if (r5.vid <= 0) goto L15;
        r5.hasUpdatedFromServer = true;
        goto L15
    L9:
        r8.setValue("ver", r4.ver);
        r2.add(r8);
        com.yy.base.logger.m.d("NewUserInfoModel", "doRequestUserInfo request a AI uid: " + r8.uid + ", shadowUid: " + r8.shadowUid, new Object[0]);
        goto L4
    L16:
        l(r2);
        com.yy.base.logger.m.l("NewUserInfoModel", "doRequestUserInfo onResponse size %d , req list %d", new Object[]{Integer.valueOf(r19.infos.size()), Integer.valueOf(r15.size())});
        if (r16 == null) goto L26;
        Iterator r1 = r16.iterator();
    L20:
        if (r1.hasNext() == false) goto L26;
        final l r6 = (l) r1.next();
        final ArrayList r7 = new ArrayList();
        Iterator<UIDVer> r9 = r6.a.iterator();
    L23:
        if (r9.hasNext() == false) goto L25;
        r7.add(v(r9.next().uid.longValue()));
        goto L23
    L25:
        com.yy.base.thread.c.e(1, new m0(r6, r7));
    L26:
        I(2, true, 0, "", SystemClock.uptimeMillis() - r17);
        return null;
    }

    public void D(long r2, long r4, @Nullable com.yy.appbase.service.callback.t r6) {
        H(Collections.singletonList(new UIDVer.Builder().uid(Long.valueOf(r2)).ver(Long.valueOf(r4)).build()), r6);
    }

    public void E(long r3, @Nullable com.yy.appbase.service.callback.t r5) {
        UserInfoKS r0 = v(r3);
        if (r0.hasUpdatedFromServer == false) goto L6;
        com.yy.base.taskexecutor.u.W(new j(this, r5, r0));
        return;
    L6:
        H(Collections.singletonList(new UIDVer.Builder().uid(Long.valueOf(r3)).ver(Long.valueOf(r0.ver)).build()), r5);
    }

    public void F(@NonNull List<Long> r18, @Nullable com.yy.appbase.service.callback.t r19) {
        ArrayList r8 = new ArrayList(r18.size());
        Iterator<Long> r0 = r18.iterator();
        ArrayList r9 = null;
    L4:
        if (r0.hasNext() == false) goto L12;
        Long r1 = r0.next();
        UserInfoKS r2 = v(r1.longValue());
        if (r2.hasUpdatedFromServer == true) goto L7;
        r8.add(new UIDVer.Builder().uid(r1).ver(Long.valueOf(r2.ver)).build());
        goto L4
    L7:
        if (r9 != null) goto L9;
        r9 = new ArrayList();
    L9:
        r9.add(r2);
        goto L4
    L12:
        if (r8.isEmpty() == false) goto L15;
        com.yy.base.taskexecutor.u.W(new g(this, r19, r9));
        return;
    L15:
        int r11 = r8.size();
        ArrayList r12 = new ArrayList();
        int r3 = r11 / 100;
        int r4 = 0;
        if ((r11 % 100) != 0) goto L18;
        int r5 = 0;
    L19:
        int r13 = r3 + r5;
        AtomicBoolean r14 = new AtomicBoolean(false);
    L20:
        if (r4 >= r13) goto L22;
        int r15 = r4 + 1;
        H(r8.subList(r4 * 100, Math.min(r11, r15 * 100)), new h(this, r14, r12, r8, r19, r9));
        r4 = r15;
        r8 = r8;
        goto L20
    L22:
        return;
    L18:
        r5 = 1;
        goto L19
    }

    public void G(@NonNull UserInfoKS r5) {
        StringBuilder r1 = new StringBuilder();
        r1.append("saveUserInfo : ");
        if (r5 != null) goto L5;
        long r2 = -1;
    L6:
        r1.append(r2);
        com.yy.base.logger.m.l("NewUserInfoModel", r1.toString(), new Object[0]);
        com.yy.appbase.db.orm.f<UserInfoKS> r0 = this.a;
        if (r0 == null) goto L9;
    L13:
        if (r0 == null) goto L15;
        r0.s(r5);
        return;
    L15:
        if (r5 == null) goto L33;
        HashMap<Long, UserInfoKS> r3 = this.b;
        monitor-enter(r3);
        this.b.put(Long.valueOf(r5.uid), r5);     // Catch: Throwable -> L27
        if (this.c != null) goto L22;
        this.c = new ArrayList(100);     // Catch: Throwable -> L27
    L22:
        if (this.c.contains(r5) == true) goto L24;
        this.c.add(r5);     // Catch: Throwable -> L27
    L24:
        o();     // Catch: Throwable -> L27
        n();     // Catch: Throwable -> L27
        monitor-exit(r3);     // Catch: Throwable -> L27
        return;
    L27:
        th = move-exception;
        throw th;
    L33:
        return;
    L9:
        if (com.yy.base.utils.g.e() == false) goto L13;
        throw new IllegalArgumentException("接口调用时机过早，请检查业务时机是否合理！！！");
    L5:
        r2 = r5.uid;
        goto L6
    }

    void J() {
        com.yy.appbase.db.orm.f<UserInfoKS> r0 = this.a;
        if (r0 == null) goto L5;
    L7:
        long r1 = r0.q().a().a();
        com.yy.base.logger.m.l("NewUserInfoModel", "trimTable UserInfoKS has " + r1 + " items", new Object[0]);
        if (r1 <= 1000) goto L14;
        long r9 = com.yy.appbase.account.b.n();
        com.yy.base.logger.m.l("NewUserInfoModel", "trimTable current uid: " + r9, new Object[0]);
        long r11 = System.currentTimeMillis();
        List r2 = r0.q().c(UserInfoKS_.uid, Long.valueOf(r9)).a().b(0, r1 - 1000);
        if (com.yy.base.utils.r.f(r2) == true) goto L12;
        com.yy.base.logger.m.l("NewUserInfoModel", "trimTable size: " + r2.size(), new Object[0]);
        r0.k(r2);
    L12:
        com.yy.base.logger.m.l("NewUserInfoModel", "trimTable cost: " + (System.currentTimeMillis() - r11), new Object[0]);
        return;
    L14:
        return;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L7;
    }

    public void K(String r8, @NonNull String r9, int r10, int r11, @NonNull String r12, int r13, int r14, @Nullable com.yy.appbase.callback.b<UserInfoKS> r15) {
        com.yy.base.logger.m.l("NewUserInfoModel", "updateAvatar3D avatarWidth: " + r10 + ", height: " + r11, new Object[0]);     // Catch: Exception -> L22
        boolean r16 = "image/png".equals(r8);     // Catch: Exception -> L22
        String r3 = m(r16, r9);     // Catch: Exception -> L22
        if (TextUtils.isEmpty(r3) == false) goto L9;
        com.yy.base.logger.m.d("NewUserInfoModel", "updateAvatar3D avatarImagePath is null", new Object[0]);     // Catch: Exception -> L22
        if (r15 == null) goto L28;
        r15.W8(-1, "avatar image path is illegal.", new Object[0]);     // Catch: Exception -> L22
        return;
    L28:
        return;
    L9:
        String r5 = m(r16, r12);     // Catch: Exception -> L22
        if (TextUtils.isEmpty(r5) == false) goto L15;
        com.yy.base.logger.m.d("NewUserInfoModel", "updateAvatar3D bodyShotPath is null", new Object[0]);     // Catch: Exception -> L22
        if (r15 == null) goto L29;
        r15.W8(-1, "bodyShotPath is illegal.", new Object[0]);     // Catch: Exception -> L22
        return;
    L29:
        return;
    L15:
        com.yy.base.logger.m.l("NewUserInfoModel", "updateAvatar3D avatarImagePath: " + r3, new Object[0]);     // Catch: Exception -> L22
        if (TextUtils.isEmpty(r3) == false) goto L20;
        if (r15 == null) goto L30;
        r15.W8(-1, "avatar or scene image path is illegal.", new Object[0]);     // Catch: Exception -> L22
        return;
    L30:
        return;
    L20:
        r("avatar3d_to_upload_", r3, "bodyshot_to_upload_", r5, r15);     // Catch: Exception -> L22
        return;
    L22:
        e = move-exception;
        com.yy.base.logger.m.d("NewUserInfoModel", "updateAvatar3D error : " + Log.getStackTraceString(e), new Object[0]);
        if (r15 == null) goto L31;
        r15.W8(-1, "unknown error.", new Object[0]);
        return;
    }

    public void L(@Nullable UserInfo r8, @NonNull UserInfo r9, @Nullable com.yy.appbase.service.callback.v r10) {
        if (com.yy.base.utils.g.e() == false) goto L5;
        com.yy.base.logger.m.l("NewUserInfoModel", "updateInfo selector %s, user %s", new Object[]{com.yy.base.utils.json.a.o(r8), com.yy.base.utils.json.a.o(r9)});
    L5:
        com.yy.hiyo.proto.r.o().H(new UpdateUinfoReq.Builder().selector(r8).info(r9).build(), new f(this, "NewUserInfoModel.updateInfo", r10, SystemClock.uptimeMillis()));
    }

    public void l(@NonNull List<UserInfoKS> r6) {
        StringBuilder r1 = new StringBuilder();
        r1.append("batchSave : ");
        if (r6 != null) goto L5;
        int r2 = -1;
    L6:
        r1.append(r2);
        com.yy.base.logger.m.l("NewUserInfoModel", r1.toString(), new Object[0]);
        com.yy.appbase.db.orm.f<UserInfoKS> r0 = this.a;
        if (r0 == null) goto L9;
    L30:
        r0.t(r6);
        return;
    L9:
        if (com.yy.base.utils.g.e() == true) goto L30;
        HashMap<Long, UserInfoKS> r3 = this.b;
        monitor-enter(r3);
    L27:
        th = move-exception;
        throw th;
    L14:
        if (this.c != null) goto L16;
        this.c = new ArrayList(100);     // Catch: Throwable -> L27
    L16:
        Iterator<UserInfoKS> r7 = r6.iterator();     // Catch: Throwable -> L27
    L18:
        if (r7.hasNext() == false) goto L24;
        UserInfoKS r4 = r7.next();     // Catch: Throwable -> L27
        if (r4 == null) goto L18;
        this.b.put(Long.valueOf(r4.uid), r4);     // Catch: Throwable -> L27
        if (this.c.contains(r4) == true) goto L18;
        this.c.add(r4);     // Catch: Throwable -> L27
        goto L18
    L24:
        o();     // Catch: Throwable -> L27
        n();     // Catch: Throwable -> L27
        monitor-exit(r3);     // Catch: Throwable -> L27
        return;
    L5:
        r2 = r6.size();
        goto L6
    }

    public void s(long r3, @Nullable com.yy.appbase.service.callback.t r5) {
        UserInfoKS r0 = v(r3);
        H(Collections.singletonList(new UIDVer.Builder().uid(Long.valueOf(r3)).ver(Long.valueOf(r0.ver)).build()), r5);
    }

    public void t(@NonNull List<Long> r14, @Nullable com.yy.appbase.service.callback.t r15) {
        int r0 = r14.size();
        ArrayList r7 = new ArrayList();
        int r1 = r0 / 100;
        int r3 = 0;
        if ((r0 % 100) != 0) goto L5;
        int r2 = 0;
    L6:
        int r8 = r1 + r2;
        AtomicBoolean r9 = new AtomicBoolean(false);
    L7:
        if (r3 >= r8) goto L13;
        int r10 = r3 + 1;
        List<Long> r4 = r14.subList(r3 * 100, Math.min(r0, r10 * 100));
        ArrayList r11 = new ArrayList();
        Iterator<Long> r5 = r4.iterator();
    L10:
        if (r5.hasNext() == false) goto L12;
        Long r6 = r5.next();
        r11.add(new UIDVer.Builder().uid(r6).ver(Long.valueOf(v(r6.longValue()).ver)).build());
        goto L10
    L12:
        H(r11, new i(this, r9, r7, r14, r15));
        r3 = r10;
        goto L7
    L13:
        return;
    L5:
        r2 = 1;
        goto L6
    }

    @NonNull
    List<UserInfoKS> u() {
        com.yy.appbase.db.orm.f<UserInfoKS> r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
    L33:
        List<UserInfoKS> r2 = r0.q().a().b(0, 50);
        Collections.shuffle(r2);
        if (r2.size() > 10) goto L36;
        return r2;
    L36:
        return r2.subList(0, 10);
    L5:
        if (com.yy.base.utils.g.e() == true) goto L33;
        HashMap<Long, UserInfoKS> r3 = this.b;
        monitor-enter(r3);
        ArrayList r4 = new ArrayList(10);     // Catch: Throwable -> L30
        Collection<UserInfoKS> r5 = this.b.values();     // Catch: Throwable -> L30
        if (r5 != null) goto L12;
    L14:
        if (r5 == null) goto L28;
        int r6 = new Random().nextInt(r5.size());     // Catch: Throwable -> L30
        Iterator<UserInfoKS> r7 = r5.iterator();     // Catch: Throwable -> L30
    L17:
        if (r7.hasNext() == false) goto L28;
        UserInfoKS r8 = r7.next();     // Catch: Throwable -> L30
        if (r4.size() >= 10) goto L28;
        if (r6 > 10) goto L24;
    L22:
        r4.add(r8);     // Catch: Throwable -> L30
    L27:
        r1 = r1 + 1;     // Catch: Throwable -> L30
        goto L17
    L24:
        if (r1 < (r6 - 10)) goto L27;
        if (r1 >= r6) goto L27;
    L28:
        monitor-exit(r3);     // Catch: Throwable -> L30
        return r4;
    L12:
        if (r5.size() > 10) goto L14;
        r4.addAll(r5);     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        throw th;
    }

    @NonNull
    public UserInfoKS v(long r4) {
        com.yy.appbase.db.orm.f<UserInfoKS> r0 = this.a;
        if (r0 == null) goto L5;
    L9:
        if (r0 != null) goto L11;
        HashMap<Long, UserInfoKS> r1 = this.b;
        monitor-enter(r1);
        UserInfoKS r2 = this.b.get(Long.valueOf(r4));     // Catch: Throwable -> L19
        if (r2 != null) goto L17;
        r2 = com.yy.appbase.kvo.b.a.a(r4);     // Catch: Throwable -> L19
        r2.uid = r4;     // Catch: Throwable -> L19
    L17:
        monitor-exit(r1);     // Catch: Throwable -> L19
        return r2;
    L19:
        th = move-exception;
        throw th;
    L11:
        return (UserInfoKS) r0.m(Long.valueOf(r4));
    L5:
        if (com.yy.base.utils.g.e() == false) goto L9;
        throw new IllegalArgumentException("接口调用时机过早，请检查业务时机是否合理！！！");
    }
}
