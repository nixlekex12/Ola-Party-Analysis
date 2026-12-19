package okhttp3.internal.authenticator;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.Address;
import okhttp3.Authenticator;
import okhttp3.Challenge;
import okhttp3.Credentials;
import okhttp3.Dns;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class JavaNetAuthenticator implements Authenticator {

    @NotNull
    private final Dns defaultDns;

    @Metadata
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[Proxy.Type.values().length];
            r0[Proxy.Type.DIRECT.ordinal()] = 1;
            $EnumSwitchMapping$0 = r0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaNetAuthenticator() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public JavaNetAuthenticator(@NotNull Dns r2) {
        Intrinsics.checkNotNullParameter(r2, "defaultDns");
        this.defaultDns = r2;
    }

    public /* synthetic */ JavaNetAuthenticator(Dns r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = Dns.SYSTEM;
    L5:
        this(r1);
    }

    private final InetAddress connectToInetAddress(Proxy r3, HttpUrl r4, Dns r5) throws IOException {
        Proxy.Type r0 = r3.type();
        if (r0 != null) goto L5;
        int r1 = -1;
    L7:
        if (r1 == 1) goto L15;
        SocketAddress r6 = r3.address();
        if (r6 == null) goto L14;
        InetAddress r7 = ((InetSocketAddress) r6).getAddress();
        Intrinsics.checkNotNullExpressionValue(r7, "address() as InetSocketAddress).address");
        return r7;
    L14:
        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
    L15:
        return (InetAddress) r.h0(r5.lookup(r4.host()));
    L5:
        r1 = WhenMappings.$EnumSwitchMapping$0[r0.ordinal()];
        goto L7
    }

    @Override // okhttp3.Authenticator
    @Nullable
    public Request authenticate(@Nullable Route r21, @NotNull Response r22) throws IOException {
        Intrinsics.checkNotNullParameter(r22, "response");
        List<Challenge> r1 = r22.challenges();
        Request r3 = r22.request();
        HttpUrl r4 = r3.url();
        if (r22.code() != 407) goto L5;
        boolean r2 = true;
    L7:
        if (r21 != null) goto L9;
        Proxy r7 = null;
    L10:
        if (r7 != null) goto L12;
        r7 = Proxy.NO_PROXY;
    L12:
        Iterator<Challenge> r5 = r1.iterator();
    L14:
        if (r5.hasNext() == false) goto L40;
        Challenge r8 = r5.next();
        if (h.z("Basic", r8.scheme(), true) == false) goto L14;
        if (r21 != null) goto L20;
    L19:
        Dns r9 = null;
    L24:
        if (r9 != null) goto L27;
        r9 = this.defaultDns;
    L27:
        if (r2 == false) goto L33;
        SocketAddress r11 = r7.address();
        if (r11 == null) goto L32;
        InetSocketAddress r12 = (InetSocketAddress) r11;
        String r13 = r12.getHostName();
        Intrinsics.checkNotNullExpressionValue(r7, "proxy");
        PasswordAuthentication r10 = java.net.Authenticator.requestPasswordAuthentication(r13, connectToInetAddress(r7, r4, r9), r12.getPort(), r4.scheme(), r8.realm(), r8.scheme(), r4.url(), java.net.Authenticator.RequestorType.PROXY);
    L34:
        if (r10 == null) goto L14;
        if (r2 == false) goto L37;
        String r6 = "Proxy-Authorization";
    L38:
        String r14 = r10.getUserName();
        Intrinsics.checkNotNullExpressionValue(r14, "auth.userName");
        char[] r15 = r10.getPassword();
        Intrinsics.checkNotNullExpressionValue(r15, "auth.password");
        return r3.newBuilder().header(r6, Credentials.basic(r14, new String(r15), r8.charset())).build();
    L37:
        r6 = "Authorization";
        goto L38
    L32:
        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
    L33:
        String r16 = r4.host();
        Intrinsics.checkNotNullExpressionValue(r7, "proxy");
        r10 = java.net.Authenticator.requestPasswordAuthentication(r16, connectToInetAddress(r7, r4, r9), r4.port(), r4.scheme(), r8.realm(), r8.scheme(), r4.url(), java.net.Authenticator.RequestorType.SERVER);
        goto L34
    L20:
        Address r17 = r21.address();
        if (r17 == null) goto L19;
        r9 = r17.dns();
        goto L24
    L40:
        return null;
    L9:
        r7 = r21.proxy();
        goto L10
    L5:
        r2 = false;
        goto L7
    }
}
