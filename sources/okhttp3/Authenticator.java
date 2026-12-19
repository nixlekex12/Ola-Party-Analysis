package okhttp3;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.authenticator.JavaNetAuthenticator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface Authenticator {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final Authenticator JAVA_NET_AUTHENTICATOR = null;

    @JvmField
    @NotNull
    public static final Authenticator NONE = null;

    @Metadata
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = null;

        @Metadata
        private static final class AuthenticatorNone implements Authenticator {
            public AuthenticatorNone() {
            }

            @Override // okhttp3.Authenticator
            @Nullable
            public Request authenticate(@Nullable Route r1, @NotNull Response r2) {
                Intrinsics.checkNotNullParameter(r2, "response");
                return null;
            }
        }

        static {
            $$INSTANCE = new Companion();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Companion = Companion.$$INSTANCE;
        NONE = new Companion.AuthenticatorNone();
        JAVA_NET_AUTHENTICATOR = new JavaNetAuthenticator(null, 1, 0 == true ? 1 : 0);
    }

    @Nullable
    Request authenticate(@Nullable Route r1, @NotNull Response r2) throws IOException;
}
