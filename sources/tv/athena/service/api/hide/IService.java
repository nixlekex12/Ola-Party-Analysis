package tv.athena.service.api.hide;

import com.google.protobuf.nano.h;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.service.api.ConnectStatus;
import tv.athena.service.api.GroupType;
import tv.athena.service.api.IBindCallback;
import tv.athena.service.api.IByteArrayCallback;
import tv.athena.service.api.IDataCallback;
import tv.athena.service.api.IMessageCallback;
import tv.athena.service.api.ISubscribeGroupTypeCallback;
import tv.athena.service.api.IUnPack;
import tv.athena.service.api.IUnbindCallback;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IService {

    @Metadata
    public static final class DefaultImpls {
        public static void unbind(IService r0, @NotNull IUnbindCallback r1) {
            Intrinsics.g(r1, "callback");
        }
    }

    void bind(long r1, int r3, @NotNull Function1<? super Long, byte[]> r4, @NotNull IBindCallback r5);

    @NotNull
    ConnectStatus getConnectStatus();

    <T extends h> void send(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull h r4, @NotNull Map<String, String> r5, @NotNull IMessageCallback<T> r6);

    void send(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull byte[] r4, @NotNull String r5, @NotNull String r6, @NotNull Map<String, String> r7, @NotNull IDataCallback r8);

    <K extends IUnPack> void send(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull byte[] r4, @NotNull Map<String, String> r5, @NotNull IByteArrayCallback<K> r6);

    void setKickByService(@NotNull IBindCallback r1);

    void start(long r1, @NotNull String r3, @NotNull String r4, int r5, @NotNull Map<String, String> r6, @NotNull Map<String, String> r7, int r8);

    void subscribeBroadcast(@NotNull ArrayList<GroupType> r1, @NotNull ISubscribeGroupTypeCallback r2);

    void subscribeStrBroadcast(@NotNull Set<String> r1, @NotNull ISubscribeGroupTypeCallback r2);

    void unSubscribeStrBroadcast(@NotNull Set<String> r1, @NotNull ISubscribeGroupTypeCallback r2);

    void unbind(@NotNull IUnbindCallback r1);

    void unsubscribeBroadcast(@NotNull ArrayList<GroupType> r1, @NotNull ISubscribeGroupTypeCallback r2);
}
