package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface Dns {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final Dns SYSTEM = null;

    @Metadata
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = null;

        @Metadata
        private static final class DnsSystem implements Dns {
            public DnsSystem() {
            }

            @Override // okhttp3.Dns
            @NotNull
            public List<InetAddress> lookup(@NotNull String r4) {
                Intrinsics.checkNotNullParameter(r4, "hostname");
                InetAddress[] r0 = InetAddress.getAllByName(r4);     // Catch: NullPointerException -> L5
                Intrinsics.checkNotNullExpressionValue(r0, "getAllByName(hostname)");     // Catch: NullPointerException -> L5
                return j.h0(r0);
            L5:
                e = move-exception;
                UnknownHostException r1 = new UnknownHostException(Intrinsics.o("Broken system behaviour for dns lookup of ", r4));
                r1.initCause(e);
                throw r1;
            }
        }

        static {
            $$INSTANCE = new Companion();
        }

        private Companion() {
        }
    }

    static {
        Companion = Companion.$$INSTANCE;
        SYSTEM = new Companion.DnsSystem();
    }

    @NotNull
    List<InetAddress> lookup(@NotNull String r1) throws UnknownHostException;
}
