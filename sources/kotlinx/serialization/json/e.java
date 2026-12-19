package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {
    private final boolean a;
    private final boolean b;
    private final boolean c;
    private final boolean d;
    private final boolean e;
    private final boolean f;

    @NotNull
    private final String g;
    private final boolean h;
    private final boolean i;

    @NotNull
    private final String j;
    private final boolean k;
    private final boolean l;

    public e(boolean r2, boolean r3, boolean r4, boolean r5, boolean r6, boolean r7, @NotNull String r8, boolean r9, boolean r10, @NotNull String r11, boolean r12, boolean r13) {
        Intrinsics.checkNotNullParameter(r8, "prettyPrintIndent");
        Intrinsics.checkNotNullParameter(r11, "classDiscriminator");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
    }

    public /* synthetic */ e(boolean r15, boolean r16, boolean r17, boolean r18, boolean r19, boolean r20, String r21, boolean r22, boolean r23, String r24, boolean r25, boolean r26, int r27, DefaultConstructorMarker r28) {
        boolean r2 = false;
        if ((r27 & 1) == 0) goto L5;
        boolean r1 = false;
    L7:
        if ((r27 & 2) == 0) goto L9;
        boolean r3 = false;
    L11:
        if ((r27 & 4) == 0) goto L13;
        boolean r4 = false;
    L15:
        if ((r27 & 8) == 0) goto L17;
        boolean r5 = false;
    L19:
        if ((r27 & 16) == 0) goto L21;
        boolean r6 = false;
    L22:
        boolean r8 = true;
        if ((r27 & 32) == 0) goto L25;
        boolean r7 = true;
    L27:
        if ((r27 & 64) == 0) goto L29;
        String r9 = "    ";
    L31:
        if ((r27 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        boolean r10 = false;
    L35:
        if ((r27 & 256) == 0) goto L37;
        boolean r11 = false;
    L39:
        if ((r27 & 512) == 0) goto L41;
        String r12 = "type";
    L43:
        if ((r27 & Segment.SHARE_MINIMUM) != 0) goto L47;
        r2 = r25;
    L47:
        if ((r27 & 2048) != 0) goto L50;
        r8 = r26;
    L50:
        this(r1, r3, r4, r5, r6, r7, r9, r10, r11, r12, r2, r8);
        return;
    L41:
        r12 = r24;
        goto L43
    L37:
        r11 = r23;
        goto L39
    L33:
        r10 = r22;
        goto L35
    L29:
        r9 = r21;
        goto L31
    L25:
        r7 = r20;
        goto L27
    L21:
        r6 = r19;
        goto L22
    L17:
        r5 = r18;
        goto L19
    L13:
        r4 = r17;
        goto L15
    L9:
        r3 = r16;
        goto L11
    L5:
        r1 = r15;
        goto L7
    }

    public final boolean a() {
        return this.k;
    }

    public final boolean b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.j;
    }

    public final boolean d() {
        return this.h;
    }

    public final boolean e() {
        return this.a;
    }

    public final boolean f() {
        return this.f;
    }

    public final boolean g() {
        return this.b;
    }

    public final boolean h() {
        return this.e;
    }

    @NotNull
    public final String i() {
        return this.g;
    }

    public final boolean j() {
        return this.l;
    }

    public final boolean k() {
        return this.i;
    }

    public final boolean l() {
        return this.c;
    }

    @NotNull
    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.a + ", ignoreUnknownKeys=" + this.b + ", isLenient=" + this.c + ", allowStructuredMapKeys=" + this.d + ", prettyPrint=" + this.e + ", explicitNulls=" + this.f + ", prettyPrintIndent='" + this.g + "', coerceInputValues=" + this.h + ", useArrayPolymorphism=" + this.i + ", classDiscriminator='" + this.j + "', allowSpecialFloatingPointValues=" + this.k + ')';
    }
}
