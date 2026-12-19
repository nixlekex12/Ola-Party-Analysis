package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class ConnectInterceptor implements Interceptor {

    @NotNull
    public static final ConnectInterceptor INSTANCE = null;

    static {
        INSTANCE = new ConnectInterceptor();
    }

    private ConnectInterceptor() {
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain r11) throws IOException {
        Intrinsics.checkNotNullParameter(r11, "chain");
        RealInterceptorChain r12 = (RealInterceptorChain) r11;
        return RealInterceptorChain.copy$okhttp$default(r12, 0, r12.getCall$okhttp().initExchange$okhttp(r12), null, 0, 0, 0, 61, null).proceed(r12.getRequest$okhttp());
    }
}
