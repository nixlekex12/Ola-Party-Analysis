package okio.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okio.Utf8;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class _Utf8Kt {
    @NotNull
    public static final byte[] commonAsUtf8ToByteArray(@NotNull String r14) {
        Intrinsics.checkNotNullParameter(r14, "<this>");
        byte[] r0 = new byte[r14.length() * 4];
        int r1 = r14.length();
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L46;
        char r5 = r14.charAt(r3);
        if (Intrinsics.h(r5, TJ.FLAG_FORCESSE3) >= 0) goto L7;
        r0[r3] = (byte) r5;
        r3 = r3 + 1;
        goto L4
    L7:
        int r2 = r14.length();
        int r6 = r3;
    L8:
        if (r3 >= r2) goto L43;
        char r7 = r14.charAt(r3);
        if (Intrinsics.h(r7, TJ.FLAG_FORCESSE3) < 0) goto L11;
        if (Intrinsics.h(r7, 2048) >= 0) goto L22;
        int r9 = r6 + 1;
        r0[r6] = (byte) ((r7 >> 6) | 192);
        byte r8 = (byte) ((r7 & '?') | TJ.FLAG_FORCESSE3);
        int r10 = r9 + 1;
        r0[r9] = r8;
    L20:
        r3 = r3 + 1;
    L21:
        r6 = r10;
        goto L8
    L22:
        boolean r11 = true;
        if (55296 > r7) goto L26;
        if (r7 >= 57344) goto L26;
        boolean r12 = true;
    L28:
        if (r12 == true) goto L31;
        int r13 = r6 + 1;
        r0[r6] = (byte) ((r7 >> '\f') | 224);
        int r15 = r13 + 1;
        r0[r13] = (byte) (((r7 >> 6) & 63) | TJ.FLAG_FORCESSE3);
        byte r16 = (byte) ((r7 & '?') | TJ.FLAG_FORCESSE3);
        r10 = r15 + 1;
        r0[r15] = r16;
        goto L20
    L31:
        if (Intrinsics.h(r7, 56319) > 0) goto L42;
        int r17 = r3 + 1;
        if (r2 <= r17) goto L42;
        char r18 = r14.charAt(r17);
        if (56320 > r18) goto L38;
        if (r18 >= 57344) goto L38;
    L39:
        if (r11 == false) goto L42;
        int r19 = ((r7 << '\n') + r14.charAt(r17)) - 56613888;
        int r20 = r6 + 1;
        r0[r6] = (byte) ((r19 >> 18) | 240);
        int r21 = r20 + 1;
        r0[r20] = (byte) (((r19 >> 12) & 63) | TJ.FLAG_FORCESSE3);
        int r22 = r21 + 1;
        r0[r21] = (byte) (((r19 >> 6) & 63) | TJ.FLAG_FORCESSE3);
        byte r23 = (byte) ((r19 & 63) | TJ.FLAG_FORCESSE3);
        r10 = r22 + 1;
        r0[r22] = r23;
        r3 = r3 + 2;
    L38:
        r11 = false;
    L42:
        r10 = r6 + 1;
        r0[r6] = Utf8.REPLACEMENT_BYTE;
    L26:
        r12 = false;
        goto L28
    L11:
        int r24 = r6 + 1;
        r0[r6] = (byte) r7;
        r3 = r3 + 1;
    L12:
        r6 = r24;
        if (r3 >= r2) goto L8;
        if (Intrinsics.h(r14.charAt(r3), TJ.FLAG_FORCESSE3) >= 0) goto L8;
        r24 = r6 + 1;
        r0[r6] = (byte) r14.charAt(r3);
        r3 = r3 + 1;
        goto L12
    L43:
        byte[] r110 = Arrays.copyOf(r0, r6);
        Intrinsics.checkNotNullExpressionValue(r110, "copyOf(this, newSize)");
        return r110;
    L46:
        byte[] r111 = Arrays.copyOf(r0, r14.length());
        Intrinsics.checkNotNullExpressionValue(r111, "copyOf(this, newSize)");
        return r111;
    }

    @NotNull
    public static final String commonToUtf8String(@NotNull byte[] r16, int r17, int r18) {
        int r1 = r17;
        Intrinsics.checkNotNullParameter(r16, "<this>");
        if (r1 < 0) goto L134;
        if (r18 > r16.length) goto L134;
        if (r1 > r18) goto L134;
        char[] r3 = new char[r18 - r1];
        int r5 = 0;
    L8:
        if (r1 >= r18) goto L132;
        byte r6 = r16[r1];
        if (r6 >= 0) goto L11;
        if ((r6 >> 5) == (-2)) goto L19;
        if ((r6 >> 4) == (-2)) goto L39;
        if ((r6 >> 3) == (-2)) goto L75;
        r3[r5] = Utf8.REPLACEMENT_CHARACTER;
        r1 = r1 + 1;
        r5 = r5 + 1;
        goto L8
    L75:
        int r7 = r1 + 3;
        if (r18 > r7) goto L96;
        int r8 = r5 + 1;
        r3[r5] = Utf8.REPLACEMENT_CHARACTER;
        int r9 = r1 + 1;
        if (r18 > r9) goto L80;
    L95:
        r5 = r8;
    L23:
        int r10 = 1;
    L36:
        r1 = r1 + r10;
        goto L8
    L80:
        if ((r16[r9] & 192) != 128) goto L82;
        boolean r11 = true;
    L83:
        if (r11 == false) goto L95;
        int r12 = r1 + 2;
        if (r18 > r12) goto L88;
    L94:
        r5 = r8;
    L35:
        r10 = 2;
        goto L36
    L88:
        if ((r16[r12] & 192) != 128) goto L90;
        boolean r13 = true;
    L91:
        if (r13 == false) goto L94;
    L93:
        r5 = r8;
    L72:
        r10 = 3;
        goto L36
    L90:
        r13 = false;
        goto L91
    L82:
        r11 = false;
        goto L83
    L96:
        byte r14 = r16[r1 + 1];
        if ((r14 & 192) != 128) goto L99;
        boolean r15 = true;
    L100:
        if (r15 == true) goto L102;
        r8 = r5 + 1;
        r3[r5] = Utf8.REPLACEMENT_CHARACTER;
        goto L95
    L102:
        byte r19 = r16[r1 + 2];
        if ((r19 & 192) != 128) goto L105;
        boolean r110 = true;
    L106:
        if (r110 == true) goto L108;
        r8 = r5 + 1;
        r3[r5] = Utf8.REPLACEMENT_CHARACTER;
        goto L94
    L108:
        byte r20 = r16[r7];
        if ((r20 & 192) != 128) goto L111;
        boolean r111 = true;
    L112:
        if (r111 == true) goto L114;
        r8 = r5 + 1;
        r3[r5] = Utf8.REPLACEMENT_CHARACTER;
        goto L93
    L114:
        int r21 = (r6 << 18) ^ (((r20 ^ 3678080) ^ (r19 << 6)) ^ (r14 << 12));
        if (r21 <= 1114111) goto L117;
        int r22 = r5 + 1;
        r3[r5] = Utf8.REPLACEMENT_CHARACTER;
    L129:
        r10 = 4;
        r5 = r22;
        goto L36
    L117:
        if (55296 > r21) goto L120;
        if (r21 >= 57344) goto L120;
        boolean r112 = true;
    L121:
        if (r112 == false) goto L124;
        r22 = r5 + 1;
        r3[r5] = Utf8.REPLACEMENT_CHARACTER;
        goto L129
    L124:
        if (r21 >= 65536) goto L126;
        r22 = r5 + 1;
        r3[r5] = Utf8.REPLACEMENT_CHARACTER;
        goto L129
    L126:
        if (r21 == 65533) goto L128;
        int r23 = r5 + 1;
        r3[r5] = (char) ((r21 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
        char r24 = (char) ((r21 & 1023) + Utf8.LOG_SURROGATE_HEADER);
        r22 = r23 + 1;
        r3[r23] = r24;
        goto L129
    L128:
        r22 = r5 + 1;
        r3[r5] = Utf8.REPLACEMENT_CHARACTER;
    L120:
        r112 = false;
        goto L121
    L111:
        r111 = false;
        goto L112
    L105:
        r110 = false;
        goto L106
    L99:
        r15 = false;
        goto L100
    L39:
        int r25 = r1 + 2;
        if (r18 > r25) goto L49;
        int r26 = r5 + 1;
        r3[r5] = (char) Utf8.REPLACEMENT_CODE_POINT;
        int r27 = r1 + 1;
        if (r18 > r27) goto L44;
    L22:
        r5 = r26;
        goto L23
    L44:
        if ((r16[r27] & 192) != 128) goto L46;
        boolean r28 = true;
    L47:
        if (r28 == false) goto L22;
    L34:
        r5 = r26;
        goto L35
    L46:
        r28 = false;
        goto L47
    L49:
        byte r29 = r16[r1 + 1];
        if ((r29 & 192) != 128) goto L52;
        boolean r30 = true;
    L53:
        if (r30 == true) goto L55;
        r26 = r5 + 1;
        r3[r5] = (char) Utf8.REPLACEMENT_CODE_POINT;
        goto L22
    L55:
        byte r31 = r16[r25];
        if ((r31 & 192) != 128) goto L58;
        boolean r32 = true;
    L59:
        if (r32 == true) goto L61;
        r26 = r5 + 1;
        r3[r5] = (char) Utf8.REPLACEMENT_CODE_POINT;
        goto L34
    L61:
        int r33 = (r6 << 12) ^ ((r31 ^ (-123008)) ^ (r29 << 6));
        if (r33 >= 2048) goto L64;
        int r34 = r5 + 1;
        r3[r5] = (char) Utf8.REPLACEMENT_CODE_POINT;
    L71:
        r5 = r34;
        goto L72
    L64:
        if (55296 > r33) goto L67;
        if (r33 >= 57344) goto L67;
        boolean r113 = true;
    L68:
        if (r113 == false) goto L70;
        r34 = r5 + 1;
        r3[r5] = (char) Utf8.REPLACEMENT_CODE_POINT;
        goto L71
    L70:
        r34 = r5 + 1;
        r3[r5] = (char) r33;
    L67:
        r113 = false;
        goto L68
    L58:
        r32 = false;
        goto L59
    L52:
        r30 = false;
        goto L53
    L19:
        int r35 = r1 + 1;
        if (r18 > r35) goto L24;
        r26 = r5 + 1;
        r3[r5] = (char) Utf8.REPLACEMENT_CODE_POINT;
        goto L22
    L24:
        byte r36 = r16[r35];
        if ((r36 & 192) != 128) goto L27;
        boolean r37 = true;
    L28:
        if (r37 == true) goto L30;
        r26 = r5 + 1;
        r3[r5] = (char) Utf8.REPLACEMENT_CODE_POINT;
        goto L22
    L30:
        int r38 = (r6 << 6) ^ (r36 ^ 3968);
        if (r38 >= 128) goto L33;
        r26 = r5 + 1;
        r3[r5] = (char) Utf8.REPLACEMENT_CODE_POINT;
        goto L34
    L33:
        r26 = r5 + 1;
        r3[r5] = (char) r38;
        goto L34
    L27:
        r37 = false;
        goto L28
    L11:
        int r39 = r5 + 1;
        r3[r5] = (char) r6;
        r1 = r1 + 1;
    L12:
        r5 = r39;
        if (r1 >= r18) goto L8;
        byte r40 = r16[r1];
        if (r40 < 0) goto L8;
        r1 = r1 + 1;
        r39 = r5 + 1;
        r3[r5] = (char) r40;
        goto L12
    L132:
        return h.s(r3, 0, r5);
    L134:
        throw new ArrayIndexOutOfBoundsException("size=" + r16.length + " beginIndex=" + r1 + " endIndex=" + r18);
    }

    public static /* synthetic */ String commonToUtf8String$default(byte[] r0, int r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.length;
    L9:
        return commonToUtf8String(r0, r1, r2);
    }
}
