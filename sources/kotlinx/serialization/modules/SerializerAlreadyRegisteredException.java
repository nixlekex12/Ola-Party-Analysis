package kotlinx.serialization.modules;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class SerializerAlreadyRegisteredException extends IllegalArgumentException {
    public SerializerAlreadyRegisteredException(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super(r2);
    }

    public SerializerAlreadyRegisteredException(@NotNull kotlin.reflect.c<?> r3, @NotNull kotlin.reflect.c<?> r4) {
        Intrinsics.checkNotNullParameter(r3, "baseClass");
        Intrinsics.checkNotNullParameter(r4, "concreteClass");
        this("Serializer for " + r4 + " already registered in the scope of " + r3);
    }
}
