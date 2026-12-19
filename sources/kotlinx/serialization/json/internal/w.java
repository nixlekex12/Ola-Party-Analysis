package kotlinx.serialization.json.internal;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class w {
    @NotNull
    public static final JsonDecodingException a(@NotNull Number r1, @NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r1, "value");
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "output");
        return e(-1, k(r1, r2, r3));
    }

    @NotNull
    public static final JsonEncodingException b(@NotNull Number r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "value");
        Intrinsics.checkNotNullParameter(r5, "output");
        return new JsonEncodingException("Unexpected special floating-point value " + r4 + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + i(r5, 0, 1, null));
    }

    @NotNull
    public static final JsonEncodingException c(@NotNull Number r1, @NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r1, "value");
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "output");
        return new JsonEncodingException(k(r1, r2, r3));
    }

    @NotNull
    public static final JsonEncodingException d(@NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r3, "keyDescriptor");
        return new JsonEncodingException("Value of type '" + r3.i() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + r3.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    @NotNull
    public static final JsonDecodingException e(int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
        if (r3 < 0) goto L6;
        r4 = "Unexpected JSON token at offset " + r3 + ": " + r4;
    L6:
        return new JsonDecodingException(r4);
    }

    @NotNull
    public static final JsonDecodingException f(int r1, @NotNull String r2, @NotNull CharSequence r3) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r3, "input");
        return e(r1, r2 + "\nJSON input: " + h(r3, r1));
    }

    @NotNull
    public static final JsonDecodingException g(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "key");
        Intrinsics.checkNotNullParameter(r4, "input");
        return e(-1, "Encountered unknown key '" + r3 + "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: " + i(r4, 0, 1, null));
    }

    private static final CharSequence h(CharSequence r5, int r6) {
        if (r5.length() >= 200) goto L5;
        return r5;
    L5:
        String r1 = ".....";
        if (r6 != (-1)) goto L12;
        int r7 = r5.length() - 60;
        if (r7 > 0) goto L11;
        return r5;
    L11:
        return "....." + r5.subSequence(r7, r5.length()).toString();
    L12:
        int r0 = r6 - 30;
        int r8 = r6 + 30;
        if (r0 > 0) goto L15;
        String r3 = "";
    L17:
        if (r8 < r5.length()) goto L20;
        r1 = "";
    L20:
        return r3 + r5.subSequence(kotlin.ranges.l.c(r0, 0), kotlin.ranges.l.f(r8, r5.length())).toString() + r1;
    L15:
        r3 = ".....";
        goto L17
    }

    static /* synthetic */ CharSequence i(CharSequence r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = -1;
    L6:
        return h(r0, r1);
    }

    @NotNull
    public static final Void j(@NotNull a r7, @NotNull Number r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "result");
        a.y(r7, "Unexpected special floating-point value " + r8 + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
        throw new KotlinNothingValueException();
    }

    private static final String k(Number r2, String r3, String r4) {
        return "Unexpected special floating-point value " + r2 + " with key " + r3 + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + i(r4, 0, 1, null);
    }
}
