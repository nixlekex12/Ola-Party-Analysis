package tv.athena.service.custom;

import android.os.Handler;
import android.os.Looper;
import com.google.protobuf.nano.h;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.liveplatform.proto.nano.LpfClientBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.klog.api.KLog;
import tv.athena.service.api.ConnectStatus;
import tv.athena.service.api.GroupType;
import tv.athena.service.api.IByteArrayCallback;
import tv.athena.service.api.IDataCallback;
import tv.athena.service.api.IMessageCallback;
import tv.athena.service.api.ISubscribeGroupTypeCallback;
import tv.athena.service.api.IUnPack;
import tv.athena.service.api.UUidUtil;
import tv.athena.service.transport.c;
import tv.athena.service.transport.g;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class AthCustomServiceImpl extends tv.athena.service.custom.a {
    public static final a e = null;

    @NotNull
    private ConnectStatus a;
    private final ConcurrentHashMap<String, String> b;
    private long c;

    @NotNull
    private final g d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    static final class b implements Runnable {
        final /* synthetic */ Function0 a;

        b(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    static {
        e = new a(null);
    }

    public AthCustomServiceImpl(@NotNull g r2) {
        Intrinsics.g(r2, "transport");
        this.d = r2;
        this.a = ConnectStatus.UNKNOWN;
        this.b = new ConcurrentHashMap();
    }

    public static final /* synthetic */ void a(AthCustomServiceImpl r0, Function0 r1) {
        r0.c(r1);
    }

    private final void c(Function0<Unit> r3) {
        if (Intrinsics.c(Looper.getMainLooper(), Looper.myLooper()) == false) goto L5;
        r3.invoke();
        return;
    L5:
        new Handler(Looper.getMainLooper()).post(new b(r3));
    }

    @NotNull
    public final ConnectStatus b() {
        return this.a;
    }

    public final void d(@NotNull ConnectStatus r2) {
        Intrinsics.g(r2, "<set-?>");
        this.a = r2;
    }

    @Override // tv.athena.service.api.hide.IService
    @NotNull
    public ConnectStatus getConnectStatus() {
        return this.a;
    }

    @Override // tv.athena.service.api.hide.IService
    public <T extends h> void send(@NotNull String r10, @NotNull final String r11, @NotNull final String r12, @NotNull final h r13, @NotNull Map<String, String> r14, @NotNull final IMessageCallback<T> r15) {
        Intrinsics.g(r10, "context");
        Intrinsics.g(r11, "serverName");
        Intrinsics.g(r12, "funcName");
        Intrinsics.g(r13, CrashHianalyticsData.MESSAGE);
        Intrinsics.g(r14, "clientHeader");
        Intrinsics.g(r15, "callback");
        final String r16 = UUidUtil.getUUID32();
        LpfClientBase.ServicePayloadCompat r0 = new LpfClientBase.ServicePayloadCompat();
        LpfClientBase.ServicePayloadHeader r1 = new LpfClientBase.ServicePayloadHeader();
        ConcurrentHashMap r2 = new ConcurrentHashMap();
        r2.putAll(this.b);
        r2.putAll(r14);
        r1.appid = String.valueOf(this.c);
        r1.serverName = r11;
        r1.functionName = r12;
        r1.clientHeader = r2;
        r1.traceid = r16;
        r0.servicePayloadHeader = r1;
        r0.payload = h.toByteArray(r13);
        c r17 = new c();
        r17.f(r11);
        r17.e(r12);
        r17.d(h.toByteArray(r0));
        KLog.i("AthCustomService", "send serverName:" + r11 + " funcName:" + r12 + " traceId:" + r16 + " request:" + r17);
        this.d.a(r17, new AnonymousClass1(this, r15, r11, r12, r16, r13), new AnonymousClass2(this, r16, r15));
    }

    @Override // tv.athena.service.api.hide.IService
    public void send(@NotNull String r8, @NotNull final String r9, @NotNull final String r10, @NotNull final byte[] r11, @NotNull String r12, @NotNull final String r13, @NotNull Map<String, String> r14, @NotNull final IDataCallback r15) {
        Intrinsics.g(r8, "context");
        Intrinsics.g(r9, "serverName");
        Intrinsics.g(r10, "funcName");
        Intrinsics.g(r11, CrashHianalyticsData.MESSAGE);
        Intrinsics.g(r12, "protoType");
        Intrinsics.g(r13, "tranceid");
        Intrinsics.g(r14, "clientHeader");
        Intrinsics.g(r15, "callback");
        LpfClientBase.ServicePayloadCompat r16 = new LpfClientBase.ServicePayloadCompat();
        LpfClientBase.ServicePayloadHeader r17 = new LpfClientBase.ServicePayloadHeader();
        ConcurrentHashMap r0 = new ConcurrentHashMap();
        r0.putAll(this.b);
        r0.putAll(r14);
        r17.appid = String.valueOf(this.c);
        r17.serverName = r9;
        r17.functionName = r10;
        r17.clientHeader = r0;
        r17.traceid = r13;
        r16.servicePayloadHeader = r17;
        r16.payload = r11;
        c r18 = new c();
        r18.f(r9);
        r18.e(r10);
        r18.d(h.toByteArray(r16));
        KLog.i("AthCustomService", "send " + r9 + ' ' + r10 + ' ' + r13 + ' ' + r18);
        this.d.a(r18, new AnonymousClass5(this, r13, r9, r10, r15, r11), new AnonymousClass6(this, r13, r15));
    }

    @Override // tv.athena.service.api.hide.IService
    public <K extends IUnPack> void send(@NotNull String r10, @NotNull final String r11, @NotNull final String r12, @NotNull final byte[] r13, @NotNull Map<String, String> r14, @NotNull final IByteArrayCallback<K> r15) {
        Intrinsics.g(r10, "context");
        Intrinsics.g(r11, "serverName");
        Intrinsics.g(r12, "funcName");
        Intrinsics.g(r13, CrashHianalyticsData.MESSAGE);
        Intrinsics.g(r14, "clientHeader");
        Intrinsics.g(r15, "callback");
        final String r16 = UUidUtil.getUUID32();
        LpfClientBase.ServicePayloadCompat r0 = new LpfClientBase.ServicePayloadCompat();
        LpfClientBase.ServicePayloadHeader r1 = new LpfClientBase.ServicePayloadHeader();
        ConcurrentHashMap r2 = new ConcurrentHashMap();
        r2.putAll(this.b);
        r2.putAll(r14);
        r1.appid = String.valueOf(this.c);
        r1.serverName = r11;
        r1.functionName = r12;
        r1.clientHeader = r2;
        r1.traceid = r16;
        r0.servicePayloadHeader = r1;
        r0.payload = r13;
        c r17 = new c();
        r17.f(r11);
        r17.e(r12);
        r17.d(h.toByteArray(r0));
        KLog.i("AthCustomService", "send " + r11 + ' ' + r12 + ' ' + r16 + ' ' + r17);
        this.d.a(r17, new AnonymousClass3(this, r16, r15, r11, r12, r13), new AnonymousClass4(this, r16, r15));
    }

    @Override // tv.athena.service.api.hide.IService
    public void start(long r1, @NotNull String r3, @NotNull String r4, int r5, @NotNull Map<String, String> r6, @NotNull Map<String, String> r7, int r8) {
        Intrinsics.g(r3, "areaCode");
        Intrinsics.g(r4, "serverIp");
        Intrinsics.g(r6, "headers");
        Intrinsics.g(r7, "routeArgs");
        this.c = r1;
        this.b.clear();
        this.b.putAll(r6);
        this.b.putAll(r7);
        this.d.f(new C40821(this));
    }

    @Override // tv.athena.service.api.hide.IService
    public void subscribeBroadcast(@NotNull ArrayList<GroupType> r7, @NotNull final ISubscribeGroupTypeCallback r8) {
        Intrinsics.g(r7, "groupList");
        Intrinsics.g(r8, "callback");
        final String r0 = UUidUtil.getUUID32();
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        Iterator<T> r9 = r7.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        GroupType r3 = (GroupType) r9.next();
        r1.add(Long.valueOf(r3.getGroupType()));
        r2.add(Long.valueOf(r3.getGroupId()));
        goto L4
    L6:
        g r10 = this.d;
        Object[] r4 = r1.toArray(new Long[0]);
        if (r4 == null) goto L15;
        Long[] r5 = (Long[]) r4;
        Object[] r6 = r2.toArray(new Long[0]);
        if (r6 == null) goto L13;
        r10.d(r5, (Long[]) r6, new C40832(this, r0, r8), new C40843(this, r0, r8));
        return;
    L13:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    L15:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // tv.athena.service.api.hide.IService
    public void subscribeStrBroadcast(@NotNull Set<String> r5, @NotNull final ISubscribeGroupTypeCallback r6) {
        Intrinsics.g(r5, "groupList");
        Intrinsics.g(r6, "callback");
        final String r0 = UUidUtil.getUUID32();
        this.d.g(r5, new C40851(this, r0, r6), new C40862(this, r0, r6));
    }

    @Override // tv.athena.service.api.hide.IService
    public void unSubscribeStrBroadcast(@NotNull Set<String> r5, @NotNull final ISubscribeGroupTypeCallback r6) {
        Intrinsics.g(r5, "groupList");
        Intrinsics.g(r6, "callback");
        final String r0 = UUidUtil.getUUID32();
        this.d.c(r5, new C40871(this, r0, r6), new C40882(this, r0, r6));
    }

    @Override // tv.athena.service.api.hide.IService
    public void unsubscribeBroadcast(@NotNull ArrayList<GroupType> r7, @NotNull final ISubscribeGroupTypeCallback r8) {
        Intrinsics.g(r7, "groupList");
        Intrinsics.g(r8, "callback");
        final String r0 = UUidUtil.getUUID32();
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        Iterator<T> r9 = r7.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        GroupType r3 = (GroupType) r9.next();
        r1.add(Long.valueOf(r3.getGroupType()));
        r2.add(Long.valueOf(r3.getGroupId()));
        goto L4
    L6:
        g r10 = this.d;
        Object[] r4 = r1.toArray(new Long[0]);
        if (r4 == null) goto L15;
        Long[] r5 = (Long[]) r4;
        Object[] r6 = r2.toArray(new Long[0]);
        if (r6 == null) goto L13;
        r10.e(r5, (Long[]) r6, new C40892(this, r0, r8), new C40903(this, r0, r8));
        return;
    L13:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    L15:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
