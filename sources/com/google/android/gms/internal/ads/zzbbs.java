package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.MurmurHash3;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbbs {
    public static int zza(String r2) {
        byte[] r3 = r2.getBytes("UTF-8");     // Catch: UnsupportedEncodingException -> L4
    L6:
        return MurmurHash3.murmurhash3_x86_32(r3, 0, r3.length, 0);
    L4:
        r3 = r2.getBytes();
        goto L6
    }

    @Nullable
    public static String[] zzb(@Nullable String r11, boolean r12) {
        if (r11 != null) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList();
        char[] r1 = r11.toCharArray();
        int r3 = 0;
        boolean r4 = false;
        int r5 = 0;
    L7:
        if (r3 >= r11.length()) goto L72;
        int r6 = Character.codePointAt(r1, r3);
        int r7 = Character.charCount(r6);
        if (Character.isLetter(r6) == false) goto L53;
        Character.UnicodeBlock r8 = Character.UnicodeBlock.of(r6);
        if (r8.equals(Character.UnicodeBlock.BOPOMOFO) == false) goto L13;
    L48:
        if (r4 == false) goto L50;
        r0.add(new String(r1, r5, r3 - r5));
    L50:
        r0.add(new String(r1, r3, r7));
    L51:
        r4 = false;
    L71:
        r3 = r3 + r7;
        goto L7
    L13:
        if (r8.equals(Character.UnicodeBlock.BOPOMOFO_EXTENDED) == true) goto L48;
        if (r8.equals(Character.UnicodeBlock.CJK_COMPATIBILITY) == true) goto L48;
        if (r8.equals(Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS) == true) goto L48;
        if (r8.equals(Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS_SUPPLEMENT) == true) goto L48;
        if (r8.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS) == true) goto L48;
        if (r8.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A) == true) goto L48;
        if (r8.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B) == true) goto L48;
        if (r8.equals(Character.UnicodeBlock.ENCLOSED_CJK_LETTERS_AND_MONTHS) == true) goto L48;
        if (r8.equals(Character.UnicodeBlock.HANGUL_JAMO) == true) goto L48;
        if (r8.equals(Character.UnicodeBlock.HANGUL_SYLLABLES) == true) goto L48;
        if (r8.equals(Character.UnicodeBlock.HIRAGANA) == true) goto L48;
        if (r8.equals(Character.UnicodeBlock.KATAKANA) == true) goto L48;
        if (r8.equals(Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS) == true) goto L48;
        if (r6 < 65382) goto L44;
        if (r6 <= 65437) goto L48;
    L44:
        if (r6 < 65441) goto L53;
        if (r6 <= 65500) goto L48;
    L53:
        if (Character.isLetterOrDigit(r6) == false) goto L55;
    L68:
        if (true == r4) goto L70;
    L69:
        r5 = r3;
    L70:
        r4 = true;
        goto L71
    L55:
        if (Character.getType(r6) == 6) goto L68;
        if (Character.getType(r6) == 8) goto L68;
        if (r12 == true) goto L61;
    L66:
        if (r4 == false) goto L51;
        r0.add(new String(r1, r5, r3 - r5));
        goto L51
    L61:
        if (Character.charCount(r6) != 1) goto L66;
        if (Character.toChars(r6)[0] != '\'') goto L66;
        if (true == r4) goto L70;
    L72:
        if (r4 == false) goto L75;
        r0.add(new String(r1, r5, r3 - r5));
    L75:
        return (String[]) r0.toArray(new String[r0.size()]);
    }
}
