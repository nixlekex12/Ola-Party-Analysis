package com.yy.im.cim;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.VersionUtils;
import com.yy.hiyo.proto.RPCManagerWrapper;
import com.yy.hiyo.proto.p0;
import com.yy.im.protocol.MsgProtocolSwitch;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import net.ihago.base.srv.pubsubgroup.ClearGroupReq;
import net.ihago.base.srv.pubsubgroup.ClearGroupRes;
import net.ihago.base.srv.pubsubgroup.SubGroupReq;
import net.ihago.base.srv.pubsubgroup.SubGroupRes;
import net.ihago.base.srv.pubsubgroup.UnsubGroupReq;
import net.ihago.base.srv.pubsubgroup.UnsubGroupRes;
import net.ihago.im.api.imcheck.CheckUseCimRequest;
import net.ihago.im.api.imcheck.CheckUseCimResponse;

/* JADX INFO: loaded from: classes9.dex */
public final enum CIMModule extends Enum<CIMModule> {
    private static final /* synthetic */ CIMModule[] $VALUES = null;
    public static final CIMModule INSTANCE = null;
    private static com.yy.im.cim.service.b sChannel;
    private static boolean sInitSuccess;
    private final Set<CIMProxy.r> handlers;
    private long mAppId;
    private final CopyOnWriteArrayList<CIMProxy.e0> mChanneStateListener;
    private long mConnectedTS;
    protected final d mGroupNotifyListener;
    private long mMySelfUid;
    protected final d mNotifyListener;
    private long mSeq;
    private String region;

    class a implements com.yy.im.cim.service.b {
        final /* synthetic */ CIMModule a;

        /* JADX INFO: renamed from: com.yy.im.cim.CIMModule$a$a, reason: collision with other inner class name */
        class C2557a extends com.yy.hiyo.proto.callback.b<byte[]> {
            final /* synthetic */ CIMProxy.g0 d;
            final /* synthetic */ CIMProxy.j f;
            final /* synthetic */ Integer[] g;
            final /* synthetic */ a h;

            C2557a(a r1, CIMProxy.g0 r2, CIMProxy.j r3, Integer[] r4) {
                this.h = r1;
                this.d = r2;
                this.f = r3;
                this.g = r4;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public /* bridge */ /* synthetic */ void e(@Nullable byte[] r1) {
                j(r1);
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean f(boolean r6, String r7, int r8) {
                com.yy.base.logger.m.d("[Hago-CIM]", "Fail wss rpc:" + r7 + ",retryCount:" + this.g[0], new Object[0]);
                Integer[] r0 = this.g;
                r0[0] = Integer.valueOf(r0[0].intValue() + 1);
                if (r6 == true) goto L5;
            L16:
                this.f.b(new CIMProxy.i(1003, "wss rpc error(" + r8 + "," + r7 + ")"));
                return false;
            L5:
                if (r8 == 4000) goto L16;
                if (r8 == 4004) goto L16;
                if (r8 == 4002) goto L16;
                if (r8 == 4901) goto L16;
                if (this.g[0].intValue() >= 3) goto L16;
                return true;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean g(boolean r5) {
                com.yy.base.logger.m.d("[Hago-CIM]", "Timeout wss rpc,retryCount:" + this.g[0], new Object[0]);
                Integer[] r0 = this.g;
                r0[0] = Integer.valueOf(r0[0].intValue() + 1);
                if (r5 == true) goto L5;
            L8:
                this.f.b(new CIMProxy.i(1005, "Wss rpc timeout"));
                return false;
            L5:
                if (this.g[0].intValue() >= 3) goto L8;
                return true;
            }

            @Override // com.yy.hiyo.proto.callback.g
            public boolean g0() {
                return false;
            }

            public void j(@Nullable byte[] r5) {
                if (this.d == CIMProxy.c()) goto L6;
                com.yy.base.logger.m.d("[Hago-CIM]", "Overdue success response", new Object[0]);
                this.f.b(new CIMProxy.i(1000, "Overdue rpc response bcz Me has been changed!", r5));
                return;
            L6:
                com.yy.base.logger.m.l("[Hago-CIM]", "Success wss rpc:" + r5, new Object[0]);
                if (r5 != null) goto L14;
                this.f.b(new CIMProxy.i(AdError.INTERNAL_ERROR_CODE, "Empty wss rpc respone"));
                return;
            L14:
                this.f.c(r5);     // Catch: Throwable -> L10
                return;
            L10:
                th = move-exception;
                com.yy.base.logger.m.d("[Hago-CIM]", "handle rpc response error, e: " + th, new Object[0]);
            }
        }

        class b extends com.yy.hiyo.proto.callback.d<SubGroupRes> {
            final /* synthetic */ CIMProxy.g0 d;
            final /* synthetic */ CIMProxy.e f;
            final /* synthetic */ Integer[] g;
            final /* synthetic */ a h;

            b(a r1, CIMProxy.g0 r2, CIMProxy.e r3, Integer[] r4) {
                this.h = r1;
                this.d = r2;
                this.f = r3;
                this.g = r4;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean f(boolean r6, String r7, int r8) {
                com.yy.base.logger.m.d("[Hago-CIM]", "Fail unsubscribe group, reason:" + r7 + ",retryCount:" + this.g[0], new Object[0]);
                Integer[] r0 = this.g;
                r0[0] = Integer.valueOf(r0[0].intValue() + 1);
                if (r6 == true) goto L5;
            L16:
                this.f.a(new CIMProxy.i(1003, "unsubscribe error(" + r8 + "," + r7 + ")"));
                return false;
            L5:
                if (r8 == 4000) goto L16;
                if (r8 == 4004) goto L16;
                if (r8 == 4002) goto L16;
                if (r8 == 4901) goto L16;
                if (this.g[0].intValue() >= 3) goto L16;
                return true;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean g(boolean r5) {
                com.yy.base.logger.m.d("[Hago-CIM]", "Timeout subscribe group,retryCount:" + this.g[0], new Object[0]);
                Integer[] r0 = this.g;
                r0[0] = Integer.valueOf(r0[0].intValue() + 1);
                if (r5 == true) goto L5;
            L8:
                this.f.a(new CIMProxy.i(1005, "subscribe rpc timeout"));
                return false;
            L5:
                if (this.g[0].intValue() >= 3) goto L8;
                return true;
            }

            @Override // com.yy.hiyo.proto.callback.d
            public /* bridge */ /* synthetic */ void l(@NonNull SubGroupRes r1, long r2, String r4) {
                m(r1, r2, r4);
            }

            public void m(@NonNull SubGroupRes r2, long r3, String r5) {
                if (this.d == CIMProxy.c()) goto L6;
                com.yy.base.logger.m.d("[Hago-CIM]", "Overdue success response", new Object[0]);
                this.f.a(new CIMProxy.i(1000, "Overdue rpc response bcz Me has been changed!", r2));
                return;
            L6:
                CIMProxy.e r4 = this.f;
                if (r4 == null) goto L10;
                r4.onSuccess();
                return;
            }
        }

        class c extends com.yy.hiyo.proto.callback.d<UnsubGroupRes> {
            final /* synthetic */ CIMProxy.g0 d;
            final /* synthetic */ CIMProxy.e f;
            final /* synthetic */ Integer[] g;
            final /* synthetic */ a h;

            c(a r1, CIMProxy.g0 r2, CIMProxy.e r3, Integer[] r4) {
                this.h = r1;
                this.d = r2;
                this.f = r3;
                this.g = r4;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean f(boolean r6, String r7, int r8) {
                com.yy.base.logger.m.d("[Hago-CIM]", "Fail unsubscribe group, reason:" + r7 + ",retryCount:" + this.g[0], new Object[0]);
                Integer[] r0 = this.g;
                r0[0] = Integer.valueOf(r0[0].intValue() + 1);
                if (r6 == true) goto L5;
            L16:
                CIMProxy.e r9 = this.f;
                if (r9 == null) goto L19;
                r9.a(new CIMProxy.i(1003, "unsubscriberpc error(" + r8 + "," + r7 + ")"));
            L19:
                return false;
            L5:
                if (r8 == 4000) goto L16;
                if (r8 == 4004) goto L16;
                if (r8 == 4002) goto L16;
                if (r8 == 4901) goto L16;
                if (this.g[0].intValue() >= 3) goto L16;
                return true;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean g(boolean r5) {
                com.yy.base.logger.m.d("[Hago-CIM]", "Timeout unsubscribe group,retryCount:" + this.g[0], new Object[0]);
                Integer[] r0 = this.g;
                r0[0] = Integer.valueOf(r0[0].intValue() + 1);
                if (r5 == true) goto L5;
            L8:
                CIMProxy.e r6 = this.f;
                if (r6 == null) goto L11;
                r6.a(new CIMProxy.i(1005, "unsubscribe rpc timeout"));
            L11:
                return false;
            L5:
                if (this.g[0].intValue() >= 3) goto L8;
                return true;
            }

            @Override // com.yy.hiyo.proto.callback.d
            public /* bridge */ /* synthetic */ void l(@NonNull UnsubGroupRes r1, long r2, String r4) {
                m(r1, r2, r4);
            }

            public void m(@NonNull UnsubGroupRes r2, long r3, String r5) {
                if (this.d == CIMProxy.c()) goto L8;
                com.yy.base.logger.m.d("[Hago-CIM]", "Overdue success response", new Object[0]);
                CIMProxy.e r4 = this.f;
                if (r4 == null) goto L12;
                r4.a(new CIMProxy.i(1000, "Overdue rpc response bcz Me has been changed!", r2));
                return;
            L12:
                return;
            L8:
                CIMProxy.e r6 = this.f;
                if (r6 == null) goto L13;
                r6.onSuccess();
                return;
            }
        }

        a(CIMModule r1) {
            this.a = r1;
        }

        @Override // com.yy.im.cim.service.b
        public void a(@NonNull Set<String> r6, @Nullable CIMProxy.e r7) {
            if (r6 != null) goto L5;
        L9:
            com.yy.base.logger.m.d("[Hago-CIM]", "subscribeGroupcast empty!", new Object[0]);
            return;
        L5:
            if (r6.size() <= 0) goto L9;
            com.yy.base.logger.m.l("[Hago-CIM]", "subscribeGroupcast", new Object[0]);
            com.yy.hiyo.proto.r.o().M(new SubGroupReq.Builder().seqid(Long.valueOf(this.a.uniqueSeq())).uid(Long.valueOf(com.yy.appbase.account.b.n())).groups(new ArrayList(r6)).build(), new b(this, CIMProxy.c(), r7, new Integer[]{0, 0}));
        }

        @Override // com.yy.im.cim.service.b
        public void c(CIMProxy.r r4) {
            com.yy.base.logger.m.l("[Hago-CIM]", "addNotificationHandler", new Object[0]);
            this.a.addHandler(r4);
        }

        @Override // com.yy.im.cim.service.b
        public void h(@NonNull Set<String> r6, @Nullable CIMProxy.e r7) {
            if (r6 != null) goto L5;
        L9:
            com.yy.base.logger.m.d("[Hago-CIM]", "unsubscribeGroupcast empty!", new Object[0]);
            return;
        L5:
            if (r6.size() <= 0) goto L9;
            com.yy.base.logger.m.l("[Hago-CIM]", "unsubscribeGroupcast", new Object[0]);
            com.yy.hiyo.proto.r.o().M(new UnsubGroupReq.Builder().seqid(Long.valueOf(this.a.uniqueSeq())).uid(Long.valueOf(com.yy.appbase.account.b.n())).groups(new ArrayList(r6)).build(), new c(this, CIMProxy.c(), r7, new Integer[]{0, 0}));
        }

        @Override // com.yy.im.cim.service.b
        public void i(CIMProxy.e0 r4) {
            com.yy.base.logger.m.l("[Hago-CIM]", "removeStateListener:" + r4, new Object[0]);
            CIMModule.access$000(this.a).remove(r4);
        }

        @Override // com.yy.im.cim.service.b
        public void p(CIMProxy.r r2) {
            this.a.removeHandler(r2);
        }

        @Override // com.yy.im.cim.service.b
        public void q(CIMProxy.t r18) {
            if ((r18 instanceof CIMProxy.j) == true) goto L5;
            return;
        L5:
            CIMProxy.j r1 = (CIMProxy.j) r18;
            byte[] r0 = r1.a();     // Catch: Throwable -> L20
            if (r0 != null) goto L10;
            r1.b(new CIMProxy.i(1002, "Can't acquire data from RPC object", r1));     // Catch: Throwable -> L20
            return;
        L10:
            CIMProxy.g0 r3 = CIMProxy.c();
            String r4 = r1.d();
            if (r3 != null) goto L14;
            com.yy.base.logger.m.w("[Hago-CIM]", "触发cim消息 currentMe is null", new Object[0]);
            r1.b(new CIMProxy.i(1000, "HMR.getMe() is null, may have called HMR.close", "触发cim消息: " + r4 + "token uid" + RPCManagerWrapper.c0()));
            return;
        L14:
            Integer[] r10 = {0, 0};
            if (r3.a() == RPCManagerWrapper.c0()) goto L18;
            com.yy.base.logger.m.l("[Hago-CIM]", "触发cim消息 currentMe: %s token uid: %s", new Object[]{Long.valueOf(r3.a()), Long.valueOf(RPCManagerWrapper.c0())});
            r1.b(new CIMProxy.i(1000, "Overdue rpc response bcz Me has been changed!", "触发cim消息: " + r4 + r3.a() + "token uid" + RPCManagerWrapper.c0()));
            return;
        L18:
            com.yy.hiyo.proto.r.o().L("cim.private.hago.proxy", "/ProxyService/" + r4, r0, new C2557a(this, r3, r1, r10));
            return;
        L20:
            th = move-exception;
            r1.b(new CIMProxy.i(1000, "Exception happened:", th));
        }

        @Override // com.yy.im.cim.service.b
        public void r(CIMProxy.e0 r4) {
            com.yy.base.logger.m.l("[Hago-CIM]", "addStateListener:" + r4, new Object[0]);
            if (CIMModule.access$000(this.a).contains(r4) == true) goto L6;
            CIMModule.access$000(this.a).add(r4);
            return;
        }
    }

    class b implements CIMProxy.e {
        final /* synthetic */ e a;
        final /* synthetic */ CIMModule b;

        b(CIMModule r1, e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.im.cim.CIMProxy.e
        public void a(CIMProxy.i r8) {
            if (r8 == null) goto L7;
            com.yy.base.logger.m.d("[Hago-CIM]", "open error code:%d, tips:%s!", new Object[]{Integer.valueOf(r8.b), r8.c});
            e r0 = this.a;
            if (r0 == null) goto L12;
            r0.onError(r8.b, r8.c);
            return;
        L12:
            return;
        L7:
            e r9 = this.a;
            if (r9 == null) goto L10;
            r9.onError(-1, "");
        L10:
            com.yy.base.logger.m.d("[Hago-CIM]", "open error code:%d, tips:%s!", new Object[]{-1, ""});
        }

        @Override // com.yy.im.cim.CIMProxy.e
        public void onSuccess() {
            com.yy.base.logger.m.l("[Hago-CIM]", "open success!", new Object[0]);
            e r0 = this.a;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    class c extends com.yy.hiyo.proto.callback.b<byte[]> {
        final /* synthetic */ CIMProxy.g0 d;
        final /* synthetic */ long f;
        final /* synthetic */ long g;
        final /* synthetic */ boolean h;
        final /* synthetic */ e i;
        final /* synthetic */ Integer[] j;
        final /* synthetic */ CIMModule k;

        c(CIMModule r1, CIMProxy.g0 r2, long r3, long r5, boolean r7, e r8, Integer[] r9) {
            this.k = r1;
            this.d = r2;
            this.f = r3;
            this.g = r5;
            this.h = r7;
            this.i = r8;
            this.j = r9;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable byte[] r1) {
            j(r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r12, String r13, int r14) {
            com.yy.base.logger.m.d("[Hago-CIM]", "Fail CIM Check Switch:" + r13 + ",retryCount:" + this.j[0], new Object[0]);
            Integer[] r0 = this.j;
            r0[0] = Integer.valueOf(r0[0].intValue() + 1);
            if (r12 == true) goto L5;
        L16:
            CIMModule.access$300(this.k, this.f, "cproxy_error", 0, r14, "cproxy_error", this.g);
            return false;
        L5:
            if (r14 == 4000) goto L16;
            if (r14 == 4004) goto L16;
            if (r14 == 4002) goto L16;
            if (r14 == 4901) goto L16;
            if (this.j[0].intValue() >= 3) goto L16;
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r15) {
            com.yy.base.logger.m.d("[Hago-CIM]", "Timeout CIM Check Switch,retryCount:" + this.j[0], new Object[0]);
            Integer[] r0 = this.j;
            r0[0] = Integer.valueOf(r0[0].intValue() + 1);
            if (r15 == true) goto L5;
        L8:
            CIMModule.access$300(this.k, this.f, "CheckUseCim/" + CIMModule.access$200(this.k), 0, 1005, "CheckUseCim", this.g);
            return false;
        L5:
            if (this.j[0].intValue() >= 3) goto L8;
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.g
        public boolean g0() {
            return false;
        }

        public void j(@Nullable byte[] r21) {
            if (this.d == CIMProxy.c()) goto L7;
            com.yy.base.logger.m.d("[Hago-CIM]", "Overdue success response", new Object[0]);
            return;
        L7:
            if (r21 != null) goto L28;
            com.yy.base.logger.m.d("[Hago-CIM]", "Invalid CIM Check Switch Response:null", new Object[0]);
            CIMModule r6 = this.k;
            long r7 = this.f;
            String r9 = "CheckUseCim/" + CIMModule.access$200(this.k);
            long r10 = 0;
            int r12 = AdError.INTERNAL_ERROR_CODE;
        L25:
            CIMModule.access$300(r6, r7, r9, r10, r12, "CheckUseCim", this.g);
            return;
        L28:
            CheckUseCimResponse r0 = CheckUseCimResponse.ADAPTER.decode(r21);     // Catch: Exception -> L22
            com.yy.base.logger.m.l("[Hago-CIM]", "Success CIM Check Switch logId=" + r0.log_id, new Object[0]);     // Catch: Exception -> L22
            MsgProtocolSwitch r8 = MsgProtocolSwitch.INSTANCE;     // Catch: Exception -> L22
            r8.setIsSwitch(r0.is_use_cim.booleanValue());     // Catch: Exception -> L22
            long r11 = System.currentTimeMillis();     // Catch: Exception -> L22
            long r13 = this.f;     // Catch: Exception -> L22
            CIMModule r14 = this.k;     // Catch: Exception -> L22
            CIMModule.access$300(r14, r13, "CheckUseCim/" + CIMModule.access$200(this.k), r11 - r13, 0, "CheckUseCim", this.g);     // Catch: Exception -> L22
            if (this.h == true) goto L14;
            if (r8.isSwitch() == false) goto L14;
            CIMProxy.b(null);     // Catch: Exception -> L22
            CIMModule.access$400(this.k, com.yy.appbase.account.b.n(), CIMProxy.FetchStrategy.SkipFetched, this.i);     // Catch: Exception -> L22
        L27:
            return;
        L14:
            if (this.h == true) goto L16;
        L18:
            e r1 = this.i;     // Catch: Exception -> L22
            if (r1 == null) goto L27;
            r1.onError(-1, "already open or switch is off");     // Catch: Exception -> L22
            goto L27
        L16:
            if (r8.isSwitch() == true) goto L18;
            CIMProxy.b(null);     // Catch: Exception -> L22
        L22:
            e = move-exception;
            com.yy.base.logger.m.d("[Hago-CIM]", "Invalid CIM Check Switch Response:" + e.getMessage(), new Object[0]);
            r6 = this.k;
            r7 = this.f;
            r9 = "CheckUseCim/" + CIMModule.access$200(this.k);
            r10 = 0;
            r12 = AdError.SERVER_ERROR_CODE;
            goto L25
        }
    }

    private class d extends com.yy.hiyo.proto.a<byte[]> {
        private final int a;
        final /* synthetic */ CIMModule b;

        public d(CIMModule r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.proto.a, com.yy.hiyo.proto.notify.b
        public long Yz() {
            return this.a;
        }

        public void b(@NonNull byte[] r6) {
            com.yy.base.logger.m.l("[Hago-CIM]", "on new cim msg notify", new Object[0]);
            Set r0 = CIMModule.access$100(this.b);
            monitor-enter(r0);
            Iterator r1 = CIMModule.access$100(this.b).iterator();     // Catch: Throwable -> L16
        L6:
            if (r1.hasNext() == false) goto L14;
            CIMProxy.r r2 = (CIMProxy.r) r1.next();     // Catch: Throwable -> L16
            int r3 = this.a;     // Catch: Throwable -> L16
            if (r3 == 1) goto L9;
            if (r3 != 2) goto L6;
            String r4 = "service_api_gateway";
            String r5 = "cim.proto.PushService.IMPushGroupSysMsg";
        L10:
            r2.a(r4, r5, r6);     // Catch: Throwable -> L16
            goto L6
        L9:
            r4 = "service_api_gateway";
            r5 = "cim.proto.PushService.IMPushMsg";
            goto L10
        L14:
            monitor-exit(r0);     // Catch: Throwable -> L16
            return;
        L16:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public boolean g0() {
            return false;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "cim.impush";
        }

        @Override // com.yy.hiyo.proto.a, com.yy.hiyo.proto.notify.b
        public boolean od() {
            return true;
        }

        @Override // com.yy.hiyo.proto.a, com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            b((byte[]) r1);
        }
    }

    public interface e {
        void a();

        void onError(int r1, String r2);
    }

    static {
        CIMModule r0 = new CIMModule("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new CIMModule[]{r0};
        sInitSuccess = false;
        sChannel = null;
    }

    private CIMModule(String r1, int r2) {
        super(r1, r2);
        this.mChanneStateListener = new CopyOnWriteArrayList();
        this.mNotifyListener = new d(this, 1);
        this.mGroupNotifyListener = new d(this, 2);
        this.handlers = new HashSet();
        this.mMySelfUid = 0;
        this.mSeq = System.currentTimeMillis();
    }

    public static /* synthetic */ Unit a(Integer r0, String r1) {
        return lambda$init$0(r0, r1);
    }

    static /* synthetic */ CopyOnWriteArrayList access$000(CIMModule r0) {
        return r0.mChanneStateListener;
    }

    static /* synthetic */ Set access$100(CIMModule r0) {
        return r0.handlers;
    }

    static /* synthetic */ long access$200(CIMModule r2) {
        return r2.mAppId;
    }

    static /* synthetic */ void access$300(CIMModule r0, long r1, String r3, long r4, int r6, String r7, long r8) {
        r0.reportTemporary(r1, r3, r4, r6, r7, r8);
    }

    static /* synthetic */ void access$400(CIMModule r0, long r1, CIMProxy.FetchStrategy r3, e r4) {
        r0.open(r1, r3, r4);
    }

    public static /* synthetic */ Unit b(long r0, ClearGroupRes r2, Long r3, String r4) {
        return lambda$clearSubscribe$2(r0, r2, r3, r4);
    }

    public static /* synthetic */ Unit c(long r0, ClearGroupRes r2) {
        return lambda$clearSubscribe$1(r0, r2);
    }

    private void clearSubscribe(final long r4) {
        ClearGroupReq r0 = new ClearGroupReq.Builder().seqid(Long.valueOf(uniqueSeq())).uid(Long.valueOf(r4)).build();
        ((net.ihago.base.srv.pubsubgroup.a) p0.a(net.ihago.base.srv.pubsubgroup.a.class)).a(r0).a().a(new com.yy.im.cim.d(r4)).a(new com.yy.im.cim.e(r4));
    }

    private static /* synthetic */ Unit lambda$clearSubscribe$1(long r1, ClearGroupRes r3) {
        com.yy.base.logger.m.l("[Hago-CIM]", "clear group success, uid: " + r1, new Object[0]);
        return null;
    }

    private static /* synthetic */ Unit lambda$clearSubscribe$2(long r1, ClearGroupRes r3, Long r4, String r5) {
        com.yy.base.logger.m.l("[Hago-CIM]", "clear group error, uid: " + r1 + ", code: " + r4 + ", msg: " + r5, new Object[0]);
        return null;
    }

    private static /* synthetic */ Unit lambda$init$0(Integer r4, String r5) {
        if (6 != r4.intValue()) goto L6;
        com.yy.base.logger.m.d("[Hago-CIM]", r5, new Object[0]);
        return null;
    L6:
        if (4 != r4.intValue()) goto L8;
        com.yy.base.logger.m.l("[Hago-CIM]", r5, new Object[0]);
        return null;
    L8:
        boolean r6 = com.yy.base.g.a;
        return null;
    }

    private void open(long r6, CIMProxy.FetchStrategy r8, e r9) {
        if (sInitSuccess == true) goto L8;
        com.yy.base.logger.m.l("[Hago-CIM]", "not init for cim", new Object[0]);
        if (r9 == null) goto L30;
        r9.onError(-1, "cim init fail!");
        return;
    L30:
        return;
    L8:
        com.yy.base.logger.m.l("[Hago-CIM]", "start open cim:" + r6 + ",msg sync strategy:" + r8, new Object[0]);
        HashSet r10 = new HashSet();
        r10.add(SystemUtils.f());
        if (com.yy.hiyo.im.base.q.e() == true) goto L11;
        com.yy.hiyo.im.base.q.d();
    L11:
        List<String> r0 = com.yy.hiyo.im.base.q.c();
        if (r0 != null) goto L14;
    L23:
        com.yy.base.logger.m.d("[Hago-CIM]", "no push tags for uid:" + r6, new Object[0]);
    L24:
        CIMProxy.h(r6, this.region, r10, new b(this, r9));
        return;
    L14:
        if (r0.isEmpty() == true) goto L23;
        int r1 = r0.size();
        int r2 = 1;
    L16:
        if (r2 >= r1) goto L24;
        String r3 = r0.get(r2);
        if (r3 == null) goto L22;
        if (r3.contains("country_") == false) goto L22;
        r3 = r3.toLowerCase();
    L22:
        r10.add(r3);
        r2 = r2 + 2;
        goto L16
    }

    private void reportTemporary(long r3, String r5, long r6, int r8, String r9, long r10) {
        if (com.yy.hiyo.proto.r.o().v() == false) goto L15;
        long r11 = this.mConnectedTS;
        if (r11 != 0) goto L8;
        return;
    L8:
        if (r3 < r11) goto L10;
    L13:
        com.yy.base.logger.m.o();
        com.yy.yylite.commonbase.hiido.i.Q(50216, r5, r6, String.format(Locale.US, "%d", new Object[]{Integer.valueOf(r8)}));
        return;
    L10:
        if ((r11 - r3) <= 5000) goto L13;
        com.yy.base.logger.m.l("[Hago-CIM]", "may be no net work for cim", new Object[0]);
        return;
    }

    private void requestSwitch(e r14) {
        long r5 = System.currentTimeMillis();
        CheckUseCimRequest r0 = new CheckUseCimRequest.Builder().self_uid(Long.valueOf(com.yy.appbase.account.b.n())).log_id(Long.valueOf(r5)).os_type("Android").os_version(Build.VERSION.RELEASE).model_name(Build.MODEL).cim_sdk_version(CIMProxy.f()).hago_app_version(VersionUtils.g()).build();
        com.yy.base.logger.m.l("[Hago-CIM]", "CIM Check Switch logId=" + r5 + ",cimver=" + r0.cim_sdk_version + ",appver=" + r0.hago_app_version, new Object[0]);
        com.yy.hiyo.proto.r.o().L("net.ihago.im.srv.imcheck", "ImCheck.CheckUseCim", r0.encode(), new c(this, CIMProxy.c(), System.currentTimeMillis(), r5, MsgProtocolSwitch.INSTANCE.isSwitch(), r14, new Integer[]{0, 0}));
    }

    public static CIMModule valueOf(String r1) {
        return (CIMModule) Enum.valueOf(CIMModule.class, r1);
    }

    public static CIMModule[] values() {
        return (CIMModule[]) $VALUES.clone();
    }

    void addHandler(CIMProxy.r r3) {
        Set<CIMProxy.r> r0 = this.handlers;
        monitor-enter(r0);
        this.handlers.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean init(Context r5, long r6, String r8) {
        if (sChannel != null) goto L12;
        CIMProxy.l.b(new com.yy.im.cim.c());
        a r0 = new a(this);     // Catch: Throwable -> L10
        sChannel = r0;     // Catch: Throwable -> L10
        CIMProxy.i(r0);     // Catch: Throwable -> L10
        if (sInitSuccess == true) goto L8;
        CIMProxy.g(r5, r6);     // Catch: Throwable -> L10
    L8:
        f.g();     // Catch: Throwable -> L10
        this.region = r8;     // Catch: Throwable -> L10
        sInitSuccess = true;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        sInitSuccess = false;
        com.yy.base.logger.m.d("[Hago-CIM]", "Init CIM error:" + th, new Object[0]);
    L12:
        com.yy.base.logger.m.l("[Hago-CIM]", "channel: %s", new Object[]{CIMProxy.d(com.yy.im.cim.service.b.class)});
        return sInitSuccess;
    }

    public void open(long r7, e r9) {
        if (sInitSuccess == true) goto L9;
        com.yy.base.logger.m.l("[Hago-CIM]", "not init for cim", new Object[0]);
        if (r9 == null) goto L23;
        r9.onError(-1, "cim not init!");
        return;
    L23:
        return;
    L9:
        if (r7 > 0) goto L15;
        if (r9 == null) goto L12;
        r9.onError(-1, "no uid for cim!");
    L12:
        com.yy.base.logger.m.l("[Hago-CIM]", "no uid for cim", new Object[0]);
        return;
    L15:
        if (this.mMySelfUid == r7) goto L17;
    L21:
        clearSubscribe(r7);
        this.mMySelfUid = r7;
        com.yy.base.logger.m.l("[Hago-CIM]", "open for cim, uid:" + r7, new Object[0]);
        open(r7, CIMProxy.FetchStrategy.Continuously, r9);
        com.yy.hiyo.proto.r.o().C(this.mNotifyListener);
        com.yy.hiyo.proto.r.o().C(this.mGroupNotifyListener);
        return;
    L17:
        if (CIMProxy.e() != CIMProxy.State.Opened) goto L21;
        if (r9 == null) goto L24;
        r9.a();
        return;
    }

    void removeHandler(CIMProxy.r r3) {
        Set<CIMProxy.r> r0 = this.handlers;
        monitor-enter(r0);
        this.handlers.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void reset() {
        if (sInitSuccess == true) goto L6;
        com.yy.base.logger.m.l("[Hago-CIM]", "not init for cim", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("[Hago-CIM]", "reset cim", new Object[0]);
        com.yy.hiyo.proto.r.o().T(this.mNotifyListener);
        com.yy.hiyo.proto.r.o().T(this.mGroupNotifyListener);
        this.mMySelfUid = 0;
        CIMProxy.b(null);
        sChannel = null;
    }

    public void socketConnected() {
        this.mConnectedTS = System.currentTimeMillis();
        if (this.mChanneStateListener.isEmpty() == true) goto L8;
        com.yy.base.logger.m.l("[Hago-CIM]", "notify ws connected", new Object[0]);
        Iterator<CIMProxy.e0> r0 = this.mChanneStateListener.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        r0.next().b();
        goto L6
    L10:
        return;
    }

    public void socketConnecting() {
        if (this.mChanneStateListener.isEmpty() == true) goto L8;
        com.yy.base.logger.m.l("[Hago-CIM]", "notify ws socketConnecting", new Object[0]);
        Iterator<CIMProxy.e0> r0 = this.mChanneStateListener.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        r0.next().a();
        goto L6
    L10:
        return;
    }

    public void socketDisconnected() {
        if (this.mChanneStateListener.isEmpty() == true) goto L8;
        com.yy.base.logger.m.l("[Hago-CIM]", "notify ws socketDisconnected", new Object[0]);
        Iterator<CIMProxy.e0> r0 = this.mChanneStateListener.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        r0.next().onChannelDisconnected();
        goto L6
    L10:
        return;
    }

    public synchronized long uniqueSeq() {
        monitor-enter(this);
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L10
        long r2 = this.mSeq;     // Catch: Throwable -> L10
        if (r0 <= r2) goto L6;
        this.mSeq = r0;     // Catch: Throwable -> L10
    L7:
        long r1 = this.mSeq;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r1;
    L6:
        this.mSeq = r2 + 1;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }
}
