package kotlin.time;

import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class e extends d {
    public e() {
    }

    @SinceKotlin
    @NotNull
    public static final DurationUnit d(char r2, boolean r3) {
        if (r3 == true) goto L9;
        if (r2 != 'D') goto L7;
        return DurationUnit.DAYS;
    L7:
        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + r2);
    L9:
        if (r2 != 'H') goto L12;
        return DurationUnit.HOURS;
    L12:
        if (r2 != 'M') goto L15;
        return DurationUnit.MINUTES;
    L15:
        if (r2 != 'S') goto L19;
        return DurationUnit.SECONDS;
    L19:
        throw new IllegalArgumentException("Invalid duration ISO time unit: " + r2);
    }

    @SinceKotlin
    @NotNull
    public static final DurationUnit e(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "shortName");
        int r0 = r3.hashCode();
        if (r0 == 100) goto L35;
        if (r0 == 104) goto L32;
        if (r0 == 109) goto L29;
        if (r0 == 115) goto L26;
        if (r0 == 3494) goto L23;
        if (r0 == 3525) goto L20;
        if (r0 != 3742) goto L39;
        if (r3.equals("us") == false) goto L39;
        return DurationUnit.MICROSECONDS;
    L39:
        throw new IllegalArgumentException("Unknown duration unit short name: " + r3);
    L20:
        if (r3.equals("ns") == false) goto L39;
        return DurationUnit.NANOSECONDS;
    L23:
        if (r3.equals("ms") == false) goto L39;
        return DurationUnit.MILLISECONDS;
    L26:
        if (r3.equals("s") == false) goto L39;
        return DurationUnit.SECONDS;
    L29:
        if (r3.equals("m") == false) goto L39;
        return DurationUnit.MINUTES;
    L32:
        if (r3.equals("h") == false) goto L39;
        return DurationUnit.HOURS;
    L35:
        if (r3.equals("d") == false) goto L39;
        return DurationUnit.DAYS;
    }
}
