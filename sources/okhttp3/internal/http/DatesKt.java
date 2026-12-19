package okhttp3.internal.http;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class DatesKt {

    @NotNull
    private static final DateFormat[] BROWSER_COMPATIBLE_DATE_FORMATS = null;

    @NotNull
    private static final String[] BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS = null;

    @NotNull
    private static final DatesKt$STANDARD_DATE_FORMAT$1 STANDARD_DATE_FORMAT = null;

    /* JADX WARN: Type inference failed for: r0v0, types: [okhttp3.internal.http.DatesKt$STANDARD_DATE_FORMAT$1] */
    static {
        STANDARD_DATE_FORMAT = new DatesKt$STANDARD_DATE_FORMAT$1();
        String[] r0 = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS = r0;
        BROWSER_COMPATIBLE_DATE_FORMATS = new DateFormat[r0.length];
    }

    @Nullable
    public static final Date toHttpDateOrNull(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        if (r11.length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        return null;
    L9:
        ParsePosition r1 = new ParsePosition(0);
        Date r3 = STANDARD_DATE_FORMAT.get().parse(r11, r1);
        if (r1.getIndex() != r11.length()) goto L12;
        return r3;
    L12:
        String[] r4 = BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;
        monitor-enter(r4);
        int r5 = r4.length;     // Catch: Throwable -> L27
        int r6 = 0;
    L15:
        if (r6 >= r5) goto L24;
        int r7 = r6 + 1;     // Catch: Throwable -> L27
        DateFormat[] r8 = BROWSER_COMPATIBLE_DATE_FORMATS;     // Catch: Throwable -> L27
        DateFormat r9 = r8[r6];     // Catch: Throwable -> L27
        if (r9 != null) goto L19;
        r9 = new SimpleDateFormat(BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS[r6], Locale.US);     // Catch: Throwable -> L27
        r9.setTimeZone(Util.UTC);     // Catch: Throwable -> L27
        r8[r6] = r9;     // Catch: Throwable -> L27
    L19:
        r1.setIndex(0);     // Catch: Throwable -> L27
        Date r10 = r9.parse(r11, r1);     // Catch: Throwable -> L27
        if (r1.getIndex() != 0) goto L21;
        r6 = r7;
        goto L15
    L21:
        monitor-exit(r4);
        return r10;
    L24:
        Unit r12 = Unit.a;     // Catch: Throwable -> L27
        monitor-exit(r4);
        return null;
    L27:
        th = move-exception;
        throw th;
    L5:
        r0 = false;
        goto L7
    }

    @NotNull
    public static final String toHttpDateString(@NotNull Date r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        String r2 = STANDARD_DATE_FORMAT.get().format(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "STANDARD_DATE_FORMAT.get().format(this)");
        return r2;
    }
}
