package okhttp3.internal.http;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.Protocol;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class StatusLine {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    public final int code;

    @JvmField
    @NotNull
    public final String message;

    @JvmField
    @NotNull
    public final Protocol protocol;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final StatusLine get(@NotNull Response r4) {
            Intrinsics.checkNotNullParameter(r4, "response");
            return new StatusLine(r4.protocol(), r4.code(), r4.message());
        }

        @NotNull
        public final StatusLine parse(@NotNull String r9) throws IOException {
            Intrinsics.checkNotNullParameter(r9, "statusLine");
            int r6 = 9;
            if (h.P(r9, "HTTP/1.", false, 2, null) == false) goto L19;
            if (r9.length() < 9) goto L17;
            if (r9.charAt(8) != ' ') goto L17;
            int r0 = r9.charAt(7) - '0';
            if (r0 != 0) goto L11;
            Protocol r1 = Protocol.HTTP_1_0;
        L21:
            int r2 = r6 + 3;
            if (r9.length() < r2) goto L37;
            String r3 = r9.substring(r6, r2);     // Catch: NumberFormatException -> L34
            Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String…ing(startIndex, endIndex)");     // Catch: NumberFormatException -> L34
            int r4 = Integer.parseInt(r3);     // Catch: NumberFormatException -> L34
            if (r9.length() > r2) goto L27;
            String r10 = "";
        L33:
            return new StatusLine(r1, r4, r10);
        L27:
            if (r9.charAt(r2) != ' ') goto L30;
            r10 = r9.substring(r6 + 4);
            Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).substring(startIndex)");
            goto L33
        L30:
            throw new ProtocolException(Intrinsics.o("Unexpected status line: ", r9));
        L35:
            throw new ProtocolException(Intrinsics.o("Unexpected status line: ", r9));
        L37:
            throw new ProtocolException(Intrinsics.o("Unexpected status line: ", r9));
        L11:
            if (r0 != 1) goto L14;
            r1 = Protocol.HTTP_1_1;
            goto L21
        L14:
            throw new ProtocolException(Intrinsics.o("Unexpected status line: ", r9));
        L17:
            throw new ProtocolException(Intrinsics.o("Unexpected status line: ", r9));
        L19:
            if (h.P(r9, "ICY ", false, 2, null) == false) goto L39;
            r1 = Protocol.HTTP_1_0;
            r6 = 4;
            goto L21
        L39:
            throw new ProtocolException(Intrinsics.o("Unexpected status line: ", r9));
        }
    }

    static {
        Companion = new Companion(null);
    }

    public StatusLine(@NotNull Protocol r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "protocol");
        Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
        this.protocol = r2;
        this.code = r3;
        this.message = r4;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        if (this.protocol != Protocol.HTTP_1_0) goto L5;
        String r1 = "HTTP/1.0";
    L6:
        r0.append(r1);
        r0.append(' ');
        r0.append(this.code);
        r0.append(' ');
        r0.append(this.message);
        String r2 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "StringBuilder().apply(builderAction).toString()");
        return r2;
    L5:
        r1 = "HTTP/1.1";
        goto L6
    }
}
