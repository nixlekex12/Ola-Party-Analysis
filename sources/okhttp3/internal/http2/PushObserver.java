package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface PushObserver {

    @JvmField
    @NotNull
    public static final PushObserver CANCEL = null;

    @NotNull
    public static final Companion Companion = null;

    @Metadata
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = null;

        @Metadata
        private static final class PushObserverCancel implements PushObserver {
            public PushObserverCancel() {
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onData(int r1, @NotNull BufferedSource r2, int r3, boolean r4) throws IOException {
                Intrinsics.checkNotNullParameter(r2, "source");
                r2.skip(r3);
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onHeaders(int r1, @NotNull List<Header> r2, boolean r3) {
                Intrinsics.checkNotNullParameter(r2, "responseHeaders");
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onRequest(int r1, @NotNull List<Header> r2) {
                Intrinsics.checkNotNullParameter(r2, "requestHeaders");
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public void onReset(int r1, @NotNull ErrorCode r2) {
                Intrinsics.checkNotNullParameter(r2, "errorCode");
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
        CANCEL = new Companion.PushObserverCancel();
    }

    boolean onData(int r1, @NotNull BufferedSource r2, int r3, boolean r4) throws IOException;

    boolean onHeaders(int r1, @NotNull List<Header> r2, boolean r3);

    boolean onRequest(int r1, @NotNull List<Header> r2);

    void onReset(int r1, @NotNull ErrorCode r2);
}
