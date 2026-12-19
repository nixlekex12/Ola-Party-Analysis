package okhttp3;

import java.io.IOException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum Protocol extends Enum<Protocol> {
    private static final /* synthetic */ Protocol[] $VALUES = null;

    @NotNull
    public static final Companion Companion = null;
    public static final Protocol H2_PRIOR_KNOWLEDGE = null;
    public static final Protocol HTTP_1_0 = null;
    public static final Protocol HTTP_1_1 = null;
    public static final Protocol HTTP_2 = null;
    public static final Protocol QUIC = null;

    @Deprecated
    public static final Protocol SPDY_3 = null;

    @NotNull
    private final String protocol;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Protocol get(@NotNull String r3) throws IOException {
            Intrinsics.checkNotNullParameter(r3, "protocol");
            Protocol r0 = Protocol.HTTP_1_0;
            if (Intrinsics.c(r3, Protocol.access$getProtocol$p(r0)) == true) goto L19;
            r0 = Protocol.HTTP_1_1;
            if (Intrinsics.c(r3, Protocol.access$getProtocol$p(r0)) == true) goto L19;
            r0 = Protocol.H2_PRIOR_KNOWLEDGE;
            if (Intrinsics.c(r3, Protocol.access$getProtocol$p(r0)) == true) goto L19;
            r0 = Protocol.HTTP_2;
            if (Intrinsics.c(r3, Protocol.access$getProtocol$p(r0)) == true) goto L19;
            r0 = Protocol.SPDY_3;
            if (Intrinsics.c(r3, Protocol.access$getProtocol$p(r0)) == true) goto L19;
            r0 = Protocol.QUIC;
            if (Intrinsics.c(r3, Protocol.access$getProtocol$p(r0)) == true) goto L19;
            throw new IOException(Intrinsics.o("Unexpected protocol: ", r3));
        L19:
            return r0;
        }
    }

    private static final /* synthetic */ Protocol[] $values() {
        return new Protocol[]{HTTP_1_0, HTTP_1_1, SPDY_3, HTTP_2, H2_PRIOR_KNOWLEDGE, QUIC};
    }

    static {
        HTTP_1_0 = new Protocol("HTTP_1_0", 0, "http/1.0");
        HTTP_1_1 = new Protocol("HTTP_1_1", 1, "http/1.1");
        SPDY_3 = new Protocol("SPDY_3", 2, "spdy/3.1");
        HTTP_2 = new Protocol("HTTP_2", 3, "h2");
        H2_PRIOR_KNOWLEDGE = new Protocol("H2_PRIOR_KNOWLEDGE", 4, "h2_prior_knowledge");
        QUIC = new Protocol("QUIC", 5, "quic");
        $VALUES = $values();
        Companion = new Companion(null);
    }

    private Protocol(String r1, int r2, String r3) {
        super(r1, r2);
        this.protocol = r3;
    }

    public static final /* synthetic */ String access$getProtocol$p(Protocol r0) {
        return r0.protocol;
    }

    @JvmStatic
    @NotNull
    public static final Protocol get(@NotNull String r1) throws IOException {
        return Companion.get(r1);
    }

    public static Protocol valueOf(String r1) {
        return (Protocol) Enum.valueOf(Protocol.class, r1);
    }

    public static Protocol[] values() {
        return (Protocol[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.protocol;
    }
}
