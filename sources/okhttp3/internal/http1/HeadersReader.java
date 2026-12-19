package okhttp3.internal.http1;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class HeadersReader {

    @NotNull
    public static final Companion Companion = null;
    private long headerLimit;

    @NotNull
    private final BufferedSource source;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public HeadersReader(@NotNull BufferedSource r3) {
        Intrinsics.checkNotNullParameter(r3, "source");
        this.source = r3;
        this.headerLimit = 262144;
    }

    @NotNull
    public final BufferedSource getSource() {
        return this.source;
    }

    @NotNull
    public final Headers readHeaders() {
        Headers.Builder r0 = new Headers.Builder();
    L3:
        String r1 = readLine();
        if (r1.length() != 0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == true) goto L9;
        r0.addLenient$okhttp(r1);
        goto L3
    L9:
        return r0.build();
    L6:
        r2 = false;
        goto L7
    }

    @NotNull
    public final String readLine() {
        String r0 = this.source.readUtf8LineStrict(this.headerLimit);
        this.headerLimit -= (long) r0.length();
        return r0;
    }
}
