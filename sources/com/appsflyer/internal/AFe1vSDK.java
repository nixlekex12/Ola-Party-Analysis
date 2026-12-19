package com.appsflyer.internal;

import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1vSDK {
    private static int AFInAppEventParameterName = 1;
    private static int AFInAppEventType;
    private static long AFKeystoreWrapper;
    private static char valueOf;
    private static int values;

    static {
        AFKeystoreWrapper();
        TypedValue.complexToFloat(0);
        TextUtils.getOffsetBefore("", 0);
        int r0 = AFInAppEventParameterName + 41;
        AFInAppEventType = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
    }

    public AFe1vSDK() {
    }

    @NonNull
    private static AFf1tSDK AFInAppEventType(@NonNull AFf1zSDK r9, @Nullable String r10, @NonNull String r11, @NonNull String r12) {
        boolean r0 = true;
        if (r10 == null) goto L5;
        char r6 = (char) ((Process.getThreadPriority(0) + 20) >> 6);
        String r2 = "";
        Object[] r1 = new Object[1];
        values("沫ⅾꆪ缺", "퀽束銔\udc06", "넮鱾粠㠧\ud81d➎慄쳝䪌醸䑠脍エ䫟杧걳綣넍꤬\udda0\ue455⋅䑡莵\ude04㮽薋枳\uf1e7⬸閫液䂳\uf233蘛鷣㵍凃\uf111쿑䦋嵽枛下圍ᶐ뚮汴奸肾\ue666淍뭹嘳\ud821櫩䭚\u16fb㊗엶葉袋ឪ䖍", r6, (-1) - Process.getGidForName(""), r1);
        String r3 = ((String) r1[0]).intern();
        if (r9.valueOf != AFf1ySDK.valueOf) goto L13;
        r2 = new StringBuilder(r11).reverse().toString();
    L14:
        String r13 = r9.AFInAppEventType;
        boolean r14 = valueOf(new StringBuilder(r12).reverse().toString(), r13, "android", "v1", r2).equals(r10);
        if (r14 == false) goto L17;
        AFf1uSDK r15 = AFf1uSDK.values;
    L19:
        return new AFf1tSDK(r14, r15);
    L17:
        r15 = AFf1uSDK.AFInAppEventParameterName;
        goto L19
    L13:
        r12 = r3;
        goto L14
    L5:
        if (r9.valueOf == AFf1ySDK.values) goto L9;
        r0 = false;
    L9:
        return new AFf1tSDK(r0, AFf1uSDK.AFInAppEventType);
    }

    static void AFKeystoreWrapper() {
        values = 0;
        valueOf = 0;
        AFKeystoreWrapper = 9167817743544511659L;
    }

    @VisibleForTesting
    private static String valueOf(String r2, String r3, String r4, String r5, String r6) {
        boolean r1 = false;
        String r7 = AFb1wSDK.AFInAppEventType(AFb1wSDK.values(new String[]{r3, r4, r5, r6, ""}), r2);
        if (r7.length() >= 12) goto L5;
        boolean r8 = true;
    L6:
        if (r8 == false) goto L18;
        int r9 = AFInAppEventType;
        int r10 = r9 + 91;
        AFInAppEventParameterName = r10 % TJ.FLAG_FORCESSE3;
        int r11 = r10 % 2;
        int r12 = r9 + 91;
        AFInAppEventParameterName = r12 % TJ.FLAG_FORCESSE3;
        if ((r12 % 2) == 0) goto L11;
        r1 = true;
    L11:
        if (r1 == false) goto L19;
        return r7;
    L19:
        throw null;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L18:
        return r7.substring(0, 12);
    L5:
        r8 = false;
        goto L6
    }

    private static void values(String r8, String r9, String r10, char r11, int r12, Object[] r13) {
        if (r10 == null) goto L4;
        Object r14 = r10.toCharArray();
    L4:
        char[] r15 = (char[]) r14;
        Object r16 = r9;
        if (r9 == null) goto L7;
        r16 = r9.toCharArray();
    L7:
        char[] r17 = (char[]) r16;
        Object r18 = r8;
        if (r8 == null) goto L10;
        r18 = r8.toCharArray();
    L10:
        char[] r19 = (char[]) r18;
        Object r0 = AFg1nSDK.AFKeystoreWrapper;
        monitor-enter(r0);
        char[] r20 = (char[]) r17.clone();     // Catch: Throwable -> L20
        char[] r21 = (char[]) r19.clone();     // Catch: Throwable -> L20
        r20[0] = (char) (r11 ^ r20[0]);     // Catch: Throwable -> L20
        r21[2] = (char) (r21[2] + ((char) r12));     // Catch: Throwable -> L20
        int r110 = r15.length;     // Catch: Throwable -> L20
        char[] r111 = new char[r110];     // Catch: Throwable -> L20
        AFg1nSDK.AFInAppEventParameterName = 0;     // Catch: Throwable -> L20
    L13:
        int r2 = AFg1nSDK.AFInAppEventParameterName;     // Catch: Throwable -> L20
        if (r2 >= r110) goto L16;
        int r3 = (r2 + 2) % 4;     // Catch: Throwable -> L20
        int r4 = (r2 + 3) % 4;     // Catch: Throwable -> L20
        int r5 = r20[r2 % 4] * 32718;     // Catch: Throwable -> L20
        char r6 = r21[r3];     // Catch: Throwable -> L20
        char r7 = (char) ((r5 + r6) % 65535);     // Catch: Throwable -> L20
        AFg1nSDK.valueOf = r7;     // Catch: Throwable -> L20
        r21[r4] = (char) (((r20[r4] * 32718) + r6) / 65535);     // Catch: Throwable -> L20
        r20[r4] = r7;     // Catch: Throwable -> L20
        int r22 = AFg1nSDK.AFInAppEventParameterName;     // Catch: Throwable -> L20
        r111[r22] = (char) (((((long) (r7 ^ r15[r22])) ^ AFKeystoreWrapper) ^ ((long) values)) ^ ((long) valueOf));     // Catch: Throwable -> L20
        AFg1nSDK.AFInAppEventParameterName = r22 + 1;     // Catch: Throwable -> L20
        goto L13
    L16:
        String r23 = new String(r111);     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        r13[0] = r23;
        return;
    L20:
        th = move-exception;
        throw th;
    }

    @NonNull
    public final AFf1tSDK valueOf(@NonNull AFf1zSDK r5, @Nullable String r6, @NonNull String r7, @NonNull String r8) {
        int r0 = AFInAppEventType;
        int r1 = r0 + 15;
        AFInAppEventParameterName = r1 % TJ.FLAG_FORCESSE3;
        int r2 = r1 % 2;
        boolean r3 = true;
        if (r5 == null) goto L14;
        if (r7 == null) goto L6;
        boolean r4 = true;
    L7:
        if (r4 == false) goto L14;
        int r9 = r0 + 9;
        AFInAppEventParameterName = r9 % TJ.FLAG_FORCESSE3;
        int r10 = r9 % 2;
        if (r8 == null) goto L11;
        char r11 = 15;
    L12:
        if (r11 == '#') goto L14;
    L15:
        if (r3 == true) goto L19;
        return new AFf1tSDK(false, AFf1uSDK.valueOf);
    L19:
        return AFInAppEventType(r5, r6, r7, r8);
    L11:
        r11 = '#';
        goto L12
    L6:
        r4 = false;
    L14:
        r3 = false;
        goto L15
    }
}
