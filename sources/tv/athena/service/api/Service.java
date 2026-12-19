package tv.athena.service.api;

import com.google.protobuf.nano.h;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.service.api.hide.IService;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class Service {
    public static final Service INSTANCE = null;

    @Nullable
    private static IService serviceImpl;

    static {
        INSTANCE = new Service();
    }

    private Service() {
    }

    @JvmStatic
    public static final void bind(long r7, int r9, @NotNull Function1<? super Long, byte[]> r10, @NotNull IBindCallback r11) {
        Intrinsics.g(r10, "tokenProvider");
        Intrinsics.g(r11, "callback");
        IService r1 = serviceImpl;
        if (r1 == null) goto L6;
        r1.bind(r7, r9, r10, r11);
        return;
    }

    @JvmStatic
    @NotNull
    public static final ConnectStatus getConnectStatus() {
        IService r0 = serviceImpl;
        if (r0 == null) goto L8;
        ConnectStatus r1 = r0.getConnectStatus();
        if (r1 == null) goto L8;
        return r1;
    L8:
        return ConnectStatus.UNKNOWN;
    }

    @JvmStatic
    public static final <T extends h> void send(@NotNull String r8, @NotNull String r9, @NotNull String r10, @NotNull h r11, @NotNull Map<String, String> r12, @NotNull IMessageCallback<T> r13) {
        Intrinsics.g(r8, "context");
        Intrinsics.g(r9, "serverName");
        Intrinsics.g(r10, "funcName");
        Intrinsics.g(r11, CrashHianalyticsData.MESSAGE);
        Intrinsics.g(r12, "clientHeader");
        Intrinsics.g(r13, "callback");
        IService r1 = serviceImpl;
        if (r1 == null) goto L6;
        r1.send(r8, r9, r10, r11, r12, r13);
        return;
    }

    @JvmStatic
    public static final void send(@NotNull String r10, @NotNull String r11, @NotNull String r12, @NotNull byte[] r13, @NotNull String r14, @NotNull String r15, @NotNull Map<String, String> r16, @NotNull IDataCallback r17) {
        Intrinsics.g(r10, "context");
        Intrinsics.g(r11, "serverName");
        Intrinsics.g(r12, "funcName");
        Intrinsics.g(r13, CrashHianalyticsData.MESSAGE);
        Intrinsics.g(r14, "protoType");
        Intrinsics.g(r15, "tranceid");
        Intrinsics.g(r16, "clientHeader");
        Intrinsics.g(r17, "callback");
        IService r1 = serviceImpl;
        if (r1 == null) goto L6;
        r1.send(r10, r11, r12, r13, r14, r15, r16, r17);
        return;
    }

    @JvmStatic
    public static final <K extends IUnPack> void send(@NotNull String r8, @NotNull String r9, @NotNull String r10, @NotNull byte[] r11, @NotNull Map<String, String> r12, @NotNull IByteArrayCallback<K> r13) {
        Intrinsics.g(r8, "context");
        Intrinsics.g(r9, "serverName");
        Intrinsics.g(r10, "funcName");
        Intrinsics.g(r11, CrashHianalyticsData.MESSAGE);
        Intrinsics.g(r12, "clientHeader");
        Intrinsics.g(r13, "callback");
        IService r1 = serviceImpl;
        if (r1 == null) goto L6;
        r1.send(r8, r9, r10, r11, r12, r13);
        return;
    }

    @JvmStatic
    public static final void setKickByService(@NotNull IBindCallback r1) {
        Intrinsics.g(r1, "callback");
        IService r0 = serviceImpl;
        if (r0 == null) goto L6;
        r0.setKickByService(r1);
        return;
    }

    @JvmStatic
    public static final void subscribeBroadcast(@NotNull ArrayList<GroupType> r1, @NotNull ISubscribeGroupTypeCallback r2) {
        Intrinsics.g(r1, "groupList");
        Intrinsics.g(r2, "callback");
        IService r0 = serviceImpl;
        if (r0 == null) goto L6;
        r0.subscribeBroadcast(r1, r2);
        return;
    }

    @JvmStatic
    public static final void subscribeStrBroadcast(@NotNull Set<String> r1, @NotNull ISubscribeGroupTypeCallback r2) {
        Intrinsics.g(r1, "groupList");
        Intrinsics.g(r2, "callback");
        IService r0 = serviceImpl;
        if (r0 == null) goto L6;
        r0.subscribeStrBroadcast(r1, r2);
        return;
    }

    @JvmStatic
    public static final void unSubscribeStrBroadcast(@NotNull Set<String> r1, @NotNull ISubscribeGroupTypeCallback r2) {
        Intrinsics.g(r1, "groupList");
        Intrinsics.g(r2, "callback");
        IService r0 = serviceImpl;
        if (r0 == null) goto L6;
        r0.unSubscribeStrBroadcast(r1, r2);
        return;
    }

    @JvmStatic
    public static final void unbind(@NotNull IUnbindCallback r1) {
        Intrinsics.g(r1, "callback");
        IService r0 = serviceImpl;
        if (r0 == null) goto L6;
        r0.unbind(r1);
        return;
    }

    @JvmStatic
    public static final void unsubscribeBroadcast(@NotNull ArrayList<GroupType> r1, @NotNull ISubscribeGroupTypeCallback r2) {
        Intrinsics.g(r1, "groupList");
        Intrinsics.g(r2, "callback");
        IService r0 = serviceImpl;
        if (r0 == null) goto L6;
        r0.unsubscribeBroadcast(r1, r2);
        return;
    }

    @Nullable
    public final IService getServiceImpl() {
        return serviceImpl;
    }

    public final void setServiceImpl(@Nullable IService r1) {
        serviceImpl = r1;
    }
}
