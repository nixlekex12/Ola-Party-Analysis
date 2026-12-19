package okhttp3.internal.http2;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.internal.Util;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Http2 {

    @NotNull
    private static final String[] BINARY = null;

    @JvmField
    @NotNull
    public static final ByteString CONNECTION_PREFACE = null;

    @NotNull
    private static final String[] FLAGS = null;

    @NotNull
    private static final String[] FRAME_NAMES = null;

    @NotNull
    public static final Http2 INSTANCE = null;

    static {
        INSTANCE = new Http2();
        CONNECTION_PREFACE = ByteString.Companion.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        FRAME_NAMES = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        FLAGS = new String[64];
        String[] r1 = new String[256];
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r3 >= 256) goto L6;
        String r5 = Integer.toBinaryString(r3);
        Intrinsics.checkNotNullExpressionValue(r5, "toBinaryString(it)");
        r1[r3] = h.I(Util.format("%8s", new Object[]{r5}), ' ', '0', false, 4, null);
        r3 = r3 + 1;
        goto L4
    L6:
        BINARY = r1;
        String[] r0 = FLAGS;
        r0[0] = "";
        r0[1] = "END_STREAM";
        int[] r4 = {1};
        r0[8] = "PADDED";
        int r6 = 0;
    L8:
        if (r6 >= 1) goto L10;
        int r7 = r4[r6];
        r6 = r6 + 1;
        String[] r8 = FLAGS;
        r8[r7 | 8] = Intrinsics.o(r8[r7], "|PADDED");
        goto L8
    L10:
        String[] r9 = FLAGS;
        r9[4] = "END_HEADERS";
        r9[32] = "PRIORITY";
        r9[36] = "END_HEADERS|PRIORITY";
        int[] r10 = {4, 32, 36};
        int r11 = 0;
    L11:
        if (r11 >= 3) goto L15;
        int r12 = r10[r11];
        r11 = r11 + 1;
        int r13 = 0;
    L13:
        if (r13 >= 1) goto L11;
        int r14 = r4[r13];
        r13 = r13 + 1;
        String[] r15 = FLAGS;
        int r16 = r14 | r12;
        r15[r16] = r15[r14] + '|' + r15[r12];
        r15[r16 | 8] = r15[r14] + '|' + r15[r12] + "|PADDED";
        goto L13
    L15:
        int r17 = FLAGS.length;
    L16:
        if (r2 >= r17) goto L21;
        int r18 = r2 + 1;
        String[] r19 = FLAGS;
        if (r19[r2] != null) goto L20;
        r19[r2] = BINARY[r2];
    L20:
        r2 = r18;
        goto L16
    }

    private Http2() {
    }

    @NotNull
    public final String formatFlags(int r8, int r9) {
        if (r9 != 0) goto L6;
        return "";
    L6:
        if (r8 == 2) goto L38;
        if (r8 == 3) goto L38;
        if (r8 == 4) goto L33;
        if (r8 == 6) goto L33;
        if (r8 == 7) goto L38;
        if (r8 == 8) goto L38;
        String[] r0 = FLAGS;
        if (r9 >= r0.length) goto L20;
        String r1 = r0[r9];
        Intrinsics.e(r1);
    L21:
        String r2 = r1;
        if (r8 == 5) goto L24;
    L27:
        if (r8 == 0) goto L29;
        return r2;
    L29:
        if ((r9 & 32) == 0) goto L40;
        boolean r4 = false;
        int r5 = 4;
        Object r6 = null;
        String r3 = "PRIORITY";
        String r7 = "COMPRESSED";
    L31:
        return h.J(r2, r3, r7, r4, r5, r6);
    L40:
        return r2;
    L24:
        if ((r9 & 4) == 0) goto L27;
        r4 = false;
        r5 = 4;
        r6 = null;
        r3 = "HEADERS";
        r7 = "PUSH_PROMISE";
        goto L31
    L20:
        r1 = BINARY[r9];
    L33:
        if (r9 != 1) goto L36;
        return "ACK";
    L36:
        return BINARY[r9];
    L38:
        return BINARY[r9];
    }

    @NotNull
    public final String formattedType$okhttp(int r3) {
        String[] r0 = FRAME_NAMES;
        if (r3 >= r0.length) goto L6;
        return r0[r3];
    L6:
        return Util.format("0x%02x", new Object[]{Integer.valueOf(r3)});
    }

    @NotNull
    public final String frameLog(boolean r3, int r4, int r5, int r6, int r7) {
        String r0 = formattedType$okhttp(r6);
        String r8 = formatFlags(r6, r7);
        if (r3 == false) goto L5;
        String r9 = "<<";
    L7:
        return Util.format("%s 0x%08x %5d %-13s %s", new Object[]{r9, Integer.valueOf(r4), Integer.valueOf(r5), r0, r8});
    L5:
        r9 = ">>";
        goto L7
    }
}
