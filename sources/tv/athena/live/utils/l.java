package tv.athena.live.utils;

import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.yy.hiidostatis.api.HiidoSDK;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.ServiceSDKConfig;
import tv.athena.service.api.GroupType;
import tv.athena.service.api.IMessageCallback;
import tv.athena.service.api.IMessageCusRetryCallback;
import tv.athena.service.api.ISubscribeGroupTypeCallback;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.Service;
import tv.athena.service.api.ServiceFailResult;

/* JADX INFO: loaded from: classes12.dex */
public class l {
    public static final String a = null;

    static class a implements ISubscribeGroupTypeCallback {
        final /* synthetic */ long a;
        final /* synthetic */ long b;
        final /* synthetic */ IDataCallback c;
        final /* synthetic */ long d;
        final /* synthetic */ HashMap e;

        a(long r1, long r3, IDataCallback r5, long r6, HashMap r8) {
            this.a = r1;
            this.b = r3;
            this.c = r5;
            this.d = r6;
            this.e = r8;
        }

        @Override // tv.athena.service.api.ISubscribeGroupTypeCallback
        public void onFail(ServiceFailResult r7, Exception r8) {
            tv.athena.live.utils.a.f("ServiceUtils", "subscribe group:subscribeBroadcast onFail [failResult: " + r7 + " ], [groupType : " + this.a + "][groupID : " + this.b + "][Exception: " + r8.getMessage() + " ]");
            IDataCallback r0 = this.c;
            if (r0 == null) goto L9;
            int r2 = r7.getResultCode();
            if (r8.getMessage() == null) goto L7;
            String r9 = r8.getMessage();
        L8:
            r0.onDataNotAvailable(r2, r9);
            goto L9
        L7:
            r9 = "";
        L9:
            n.j(tv.athena.live.constants.a.g(), System.currentTimeMillis() - this.d, r7.getResultCode() + "", this.e);
        }

        @Override // tv.athena.service.api.ISubscribeGroupTypeCallback
        public void onSuccess(String r5, int r6) {
            tv.athena.live.utils.a.f("ServiceUtils", "subscribe group:subscribeBroadcast onSuccess [context: " + r5 + "] [resultCode: " + r6 + "] [groupType : " + this.a + "][groupID : " + this.b + "]");
            IDataCallback r7 = this.c;
            if (r7 == null) goto L5;
            r7.onDataLoaded(0);
        L5:
            n.j(tv.athena.live.constants.a.g(), System.currentTimeMillis() - this.d, "0", this.e);
        }
    }

    static class b implements ISubscribeGroupTypeCallback {
        final /* synthetic */ long a;
        final /* synthetic */ long b;
        final /* synthetic */ IDataCallback c;

        b(long r1, long r3, IDataCallback r5) {
            this.a = r1;
            this.b = r3;
            this.c = r5;
        }

        @Override // tv.athena.service.api.ISubscribeGroupTypeCallback
        public void onFail(ServiceFailResult r4, Exception r5) {
            tv.athena.live.utils.a.f("ServiceUtils", "unsubscribe group:unsubscribeBroadcast onFail [failResult: " + r4 + " ] [Exception: " + r5.getMessage() + " ][groupType : " + this.a + "][groupID : " + this.b + "]");
            IDataCallback r0 = this.c;
            if (r0 == null) goto L10;
            int r6 = r4.getResultCode();
            if (r5.getMessage() == null) goto L7;
            String r7 = r5.getMessage();
        L8:
            r0.onDataNotAvailable(r6, r7);
            return;
        L7:
            r7 = "";
            goto L8
        }

        @Override // tv.athena.service.api.ISubscribeGroupTypeCallback
        public void onSuccess(String r3, int r4) {
            tv.athena.live.utils.a.f("ServiceUtils", "unsubscribe group:unsubscribeBroadcast onSuccess [context: " + r3 + " ], [resultCode: " + r4 + " ], [groupType : " + this.a + "], [groupID : " + this.b + "]");
            IDataCallback r5 = this.c;
            if (r5 == null) goto L6;
            r5.onDataLoaded(0);
            return;
        }
    }

    static class c implements ISubscribeGroupTypeCallback {
        final /* synthetic */ Set a;
        final /* synthetic */ IDataCallback b;
        final /* synthetic */ long c;
        final /* synthetic */ HashMap d;

        c(Set r1, IDataCallback r2, long r3, HashMap r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
        }

        @Override // tv.athena.service.api.ISubscribeGroupTypeCallback
        public void onFail(ServiceFailResult r7, Exception r8) {
            tv.athena.live.utils.a.f("ServiceUtils", "subscribe group:subscribeStrBroadcast onFail [failResult: " + r7 + " ], [Exception: " + r8.getMessage() + " ]");
            IDataCallback r0 = this.b;
            if (r0 == null) goto L9;
            int r2 = r7.getResultCode();
            if (r8.getMessage() == null) goto L7;
            String r9 = r8.getMessage();
        L8:
            r0.onDataNotAvailable(r2, r9);
            goto L9
        L7:
            r9 = "";
        L9:
            n.j(tv.athena.live.constants.a.h(), System.currentTimeMillis() - this.c, r7.getResultCode() + "", this.d);
        }

        @Override // tv.athena.service.api.ISubscribeGroupTypeCallback
        public void onSuccess(String r5, int r6) {
            tv.athena.live.utils.a.f("ServiceUtils", "subscribe group:subscribeStrBroadcast onSuccess [context: " + r5 + " ], [resultCode: " + r6 + " ], [groupList: " + this.a + " ]");
            IDataCallback r7 = this.b;
            if (r7 == null) goto L5;
            r7.onDataLoaded(0);
        L5:
            n.j(tv.athena.live.constants.a.h(), System.currentTimeMillis() - this.c, "0", this.d);
        }
    }

    static class d implements ISubscribeGroupTypeCallback {
        final /* synthetic */ IDataCallback a;

        d(IDataCallback r1) {
            this.a = r1;
        }

        @Override // tv.athena.service.api.ISubscribeGroupTypeCallback
        public void onFail(ServiceFailResult r3, Exception r4) {
            tv.athena.live.utils.a.f("ServiceUtils", "unsubscribe group:unSubscribeStrBroadcast onFail [failResult: " + r3 + " ], [Exception: " + r4.getMessage() + " ]");
            IDataCallback r0 = this.a;
            if (r0 == null) goto L10;
            int r5 = r3.getResultCode();
            if (r4.getMessage() == null) goto L7;
            String r6 = r4.getMessage();
        L8:
            r0.onDataNotAvailable(r5, r6);
            return;
        L7:
            r6 = "";
            goto L8
        }

        @Override // tv.athena.service.api.ISubscribeGroupTypeCallback
        public void onSuccess(String r3, int r4) {
            tv.athena.live.utils.a.f("ServiceUtils", "unsubscribe group:unSubscribeStrBroadcast onSuccess [context: " + r3 + " ], [resultCode: " + r4 + " ]");
            IDataCallback r5 = this.a;
            if (r5 == null) goto L6;
            r5.onDataLoaded(0);
            return;
        }
    }

    public static class e {
        public String a;
        public String b;
        public String c;
        public com.google.protobuf.nano.h d;
        public Map<String, String> e;

        static {
        }

        public e() {
            this.a = "";
            this.e = new HashMap();
            Application r0 = tv.athena.live.basesdk.liveroom.b.k().h();
            this.e.put("lpf_country", tv.athena.util.a.c());
            this.e.put("lpf_language", tv.athena.util.a.d());
            this.e.put("lpf_stype", "1");
            this.e.put("lpf_osVersion", tv.athena.util.a.e());
            this.e.put("lpf_machine", tv.athena.util.a.a.b());
            this.e.put("lpf_hdid", HiidoSDK.o().k(r0));
            this.e.put("lpf_compAppid", tv.athena.live.basesdk.liveroom.b.k().j());
            this.e.put("lpf_loginToken", c());
            this.e.put("lpf_athLiveSdk_verion", "2.2.2282-duowan");
            this.e.put("lpf_blitzplayer_version", "11.5.7");
            this.e.put("lpf_thunder_version", "3.10.11");
            this.e.put("lpf_business_version", b());
        }

        private String b() {
            ServiceSDKConfig r0 = tv.athena.live.basesdk.liveroom.b.k().l().getServiceSDKConfig();
            if (r0 != null) goto L7;
            return "";
        L7:
            return r0.getBusinessVersion();
        }

        private String c() {
            ServiceSDKConfig r0 = tv.athena.live.basesdk.liveroom.b.k().l().getServiceSDKConfig();
            if (r0 != null) goto L7;
            return "";
        L7:
            return r0.getLoginToken();
        }

        public boolean a() {
            if (this.c != null) goto L5;
            return false;
        L5:
            if (this.b != null) goto L7;
            return false;
        L7:
            if (this.d == null) goto L14;
            return true;
        L14:
            return false;
        }

        public String toString() {
            return "ServiceReq{mContent='" + this.a + "', mFunctionName='" + this.b + "', mServerName='" + this.c + "', mReqParam=" + this.d + '}';
        }
    }

    public static abstract class f<T extends com.google.protobuf.nano.h> implements IMessageCusRetryCallback<T> {
        protected Bundle a;

        public f() {
            this.a = new Bundle();
        }

        @Override // tv.athena.service.api.IMessageCusRetryCallback
        @NotNull
        public Bundle getRetryStrategy() {
            return this.a;
        }
    }

    public static class g<T extends com.google.protobuf.nano.h> implements IMessageCusRetryCallback<T> {
        private f<T> a;
        private long b;
        private String c;
        private HashMap<String, String> d;

        public g(f<T> r3) {
            this.a = r3;
            HashMap<String, String> r4 = new HashMap();
            this.d = r4;
            if (tv.athena.live.basesdk.liveroom.b.k().v() == false) goto L5;
            String r0 = "custom";
        L6:
            r4.put("transport_type", r0);
            return;
        L5:
            r0 = "yyservice";
            goto L6
        }

        public void a(String r3, String r4) {
            this.b = System.currentTimeMillis();
            this.c = tv.athena.live.basesdk.liveroom.b.k().g() + "/android/svc/" + r3 + "/" + r4;
        }

        @Override // tv.athena.service.api.IMessageCallback
        @NotNull
        public T get() {
            f<T> r0 = this.a;
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.get();
        }

        @Override // tv.athena.service.api.IMessageCusRetryCallback
        @NotNull
        public Bundle getRetryStrategy() {
            f<T> r0 = this.a;
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.getRetryStrategy();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r5, @Nullable Exception r6) {
            f<T> r0 = this.a;
            if (r0 == null) goto L5;
            r0.onMessageFail(r5, r6);
        L5:
            n.j(this.c, System.currentTimeMillis() - this.b, r5.getResultCode() + "", this.d);
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<T> r5) {
            f<T> r0 = this.a;
            if (r0 == null) goto L5;
            r0.onMessageSuccess(r5);
        L5:
            n.j(this.c, System.currentTimeMillis() - this.b, "0", this.d);
        }
    }

    public static class h<T extends com.google.protobuf.nano.h> implements IMessageCallback<T> {
        private IMessageCallback<T> a;
        private long b;
        private String c;
        private String d;
        private HashMap<String, String> e;
        private boolean f;

        public h(IMessageCallback<T> r2, String r3, boolean r4) {
            this.a = r2;
            this.d = r3;
            this.f = r4;
            HashMap<String, String> r5 = new HashMap();
            this.e = r5;
            if (tv.athena.live.basesdk.liveroom.b.k().v() == false) goto L5;
            String r6 = "custom";
        L6:
            r5.put("transport_type", r6);
            if (r4 == false) goto L10;
            this.e.put("session_id", l.a);
            return;
        L10:
            return;
        L5:
            r6 = "yyservice";
            goto L6
        }

        public void a(String r3, String r4) {
            this.b = System.currentTimeMillis();
            this.c = tv.athena.live.basesdk.liveroom.b.k().g() + "/android/svc/" + r3 + "/" + r4;
        }

        @Override // tv.athena.service.api.IMessageCallback
        @NotNull
        public T get() {
            IMessageCallback<T> r0 = this.a;
            if (r0 != null) goto L6;
            return null;
        L6:
            return (T) r0.get();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r5, @Nullable Exception r6) {
            IMessageCallback<T> r0 = this.a;
            if (r0 == null) goto L6;
            r0.onMessageFail(r5, r6);
        L6:
            if (this.e != null) goto L8;
        L14:
            String r7 = this.c;
            long r1 = System.currentTimeMillis() - this.b;
            if (TextUtils.isEmpty(this.d) == false) goto L17;
            StringBuilder r2 = new StringBuilder();
            r2.append(r5.getResultCode());
            r2.append("");
        L18:
            n.j(r7, r1, r2.toString(), this.e);
            return;
        L17:
            r2 = new StringBuilder();
            r2.append(this.d);
            r2.append("_");
            r2.append(r5.getResultCode());
            goto L18
        L8:
            if (this.f == false) goto L14;
            if (TextUtils.isEmpty(this.d) == false) goto L12;
            HashMap<String, String> r8 = this.e;
            String r3 = "first";
        L13:
            r8.put("request_type", r3);
            goto L14
        L12:
            r8 = this.e;
            r3 = "retry";
            goto L13
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<T> r5) {
            IMessageCallback<T> r0 = this.a;
            if (r0 == null) goto L6;
            r0.onMessageSuccess(r5);
        L6:
            if (this.e != null) goto L8;
        L14:
            n.j(this.c, System.currentTimeMillis() - this.b, "0", this.e);
            return;
        L8:
            if (this.f == false) goto L14;
            if (TextUtils.isEmpty(this.d) == false) goto L12;
            HashMap<String, String> r6 = this.e;
            String r1 = "first";
        L13:
            r6.put("request_type", r1);
            goto L14
        L12:
            r6 = this.e;
            r1 = "retry";
            goto L13
        }
    }

    static {
        a = v.a();
    }

    public static <T extends com.google.protobuf.nano.h> void a(e r8, String r9, boolean r10, IMessageCallback<T> r11) {
        if (r8.a() == false) goto L5;
        if (r11 == null) goto L5;
    L6:
        tv.athena.live.utils.a.f("ServiceUtils", "send [req : " + r8.toString() + " ]");
        h r7 = new h(r11, r9, r10);
        r7.a(r8.c, r8.b);
        Service.send(r8.a, r8.c, r8.b, r8.d, r8.e, r7);
        return;
    L5:
        tv.athena.live.utils.a.f("ProtocolService", "paramerror " + r8.toString());
        goto L6
    }

    public static <T extends com.google.protobuf.nano.h> void b(e r2, IMessageCallback<T> r3) {
        a(r2, null, false, r3);
    }

    public static <T extends com.google.protobuf.nano.h> void c(e r8, f<T> r9) {
        if (r8.a() == false) goto L5;
        if (r9 == null) goto L5;
    L6:
        tv.athena.live.utils.a.f("ServiceUtils", "sendNoRetry [req : " + r8.toString() + " ]");
        g r7 = new g(r9);
        r7.a(r8.c, r8.b);
        Service.send(r8.a, r8.c, r8.b, r8.d, r8.e, r7);
        return;
    L5:
        tv.athena.live.utils.a.f("ProtocolService", "paramerror " + r8.toString());
        goto L6
    }

    public static void d(long r11, long r13, IDataCallback<Integer> r15) {
        if (tv.athena.live.basesdk.liveroom.b.k().v() == false) goto L5;
        HashSet r12 = new HashSet();
        r12.add("LPF-" + r13);
        f(r12, r15);
        return;
    L5:
        GroupType r0 = new GroupType(r11, r13);
        ArrayList r1 = new ArrayList();
        r1.add(r0);
        long r8 = System.currentTimeMillis();
        HashMap r10 = new HashMap();
        if (tv.athena.live.basesdk.liveroom.b.k().v() == false) goto L8;
        String r2 = "custom";
    L9:
        r10.put("transport_type", r2);
        Service.subscribeBroadcast(r1, new a(r11, r13, r15, r8, r10));
        return;
    L8:
        r2 = "yyservice";
        goto L9
    }

    public static void e(Set<String> r1) {
        f(r1, null);
    }

    public static void f(Set<String> r7, IDataCallback<Integer> r8) {
        long r3 = System.currentTimeMillis();
        HashMap r5 = new HashMap();
        if (tv.athena.live.basesdk.liveroom.b.k().v() == false) goto L5;
        String r0 = "custom";
    L6:
        r5.put("transport_type", r0);
        Service.subscribeStrBroadcast(r7, new c(r7, r8, r3, r5));
        return;
    L5:
        r0 = "yyservice";
        goto L6
    }

    public static void g(Set<String> r1) {
        h(r1, null);
    }

    public static void h(Set<String> r1, IDataCallback<Integer> r2) {
        Service.unSubscribeStrBroadcast(r1, new d(r2));
    }

    public static void i(long r8, long r10, IDataCallback<Integer> r12) {
        if (tv.athena.live.basesdk.liveroom.b.k().v() == false) goto L5;
        HashSet r9 = new HashSet();
        r9.add("LPF-" + r10);
        h(r9, r12);
        return;
    L5:
        GroupType r0 = new GroupType(r8, r10);
        ArrayList r1 = new ArrayList();
        r1.add(r0);
        Service.unsubscribeBroadcast(r1, new b(r8, r10, r12));
    }
}
