package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.google.android.gms.location.LocationRequest;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1cSDK {
    private static char[] AFInAppEventParameterName = null;
    private static int AFInAppEventType = 0;
    private static boolean AFKeystoreWrapper = false;
    private static int afErrorLog = 1;
    private static int afRDLog;
    private static boolean valueOf;
    private static long values;

    public static class AFa1wSDK extends HashMap<String, Object> {
        private static char AFInAppEventParameterName = 0;
        private static int AFLogger = 0;
        private static int afRDLog = 1;
        private static char[] valueOf;
        private static long values;
        private final Map<String, Object> AFInAppEventType;
        private final Context AFKeystoreWrapper;

        public static class AFa1zSDK {
            private static int AFInAppEventType = 0;
            private static int valueOf = 1;
            private static char[] values;

            static {
                values = new char[]{127};
            }

            public AFa1zSDK() {
            }

            private static void AFInAppEventParameterName(boolean r12, String r13, int[] r14, Object[] r15) {
                if (r13 == null) goto L4;
                Object r16 = r13.getBytes("ISO-8859-1");
            L4:
                byte[] r17 = (byte[]) r16;
                Object r0 = AFg1sSDK.AFInAppEventParameterName;
                monitor-enter(r0);
                int r2 = r14[0];     // Catch: Throwable -> L35
                int r4 = r14[1];     // Catch: Throwable -> L35
                int r6 = r14[2];     // Catch: Throwable -> L35
                int r7 = r14[3];     // Catch: Throwable -> L35
                char[] r9 = new char[r4];     // Catch: Throwable -> L35
                System.arraycopy(values, r2, r9, 0, r4);     // Catch: Throwable -> L35
                if (r17 == null) goto L18;
                char[] r3 = new char[r4];     // Catch: Throwable -> L35
                AFg1sSDK.values = 0;     // Catch: Throwable -> L35
                char r8 = 0;
            L10:
                int r10 = AFg1sSDK.values;     // Catch: Throwable -> L35
                if (r10 >= r4) goto L17;
                if (r17[r10] != 1) goto L15;
                r3[r10] = (char) (((r9[r10] << 1) + 1) - r8);     // Catch: Throwable -> L35
            L16:
                r8 = r3[r10];     // Catch: Throwable -> L35
                AFg1sSDK.values = r10 + 1;     // Catch: Throwable -> L35
                goto L10
            L15:
                r3[r10] = (char) ((r9[r10] << 1) - r8);     // Catch: Throwable -> L35
                goto L16
            L17:
                r9 = r3;
            L18:
                if (r7 <= 0) goto L20;
                char[] r18 = new char[r4];     // Catch: Throwable -> L35
                System.arraycopy(r9, 0, r18, 0, r4);     // Catch: Throwable -> L35
                int r5 = r4 - r7;     // Catch: Throwable -> L35
                System.arraycopy(r18, 0, r9, r5, r7);     // Catch: Throwable -> L35
                System.arraycopy(r18, r7, r9, 0, r5);     // Catch: Throwable -> L35
            L20:
                if (r12 == false) goto L26;
                char[] r19 = new char[r4];     // Catch: Throwable -> L35
                AFg1sSDK.values = 0;     // Catch: Throwable -> L35
            L22:
                int r110 = AFg1sSDK.values;     // Catch: Throwable -> L35
                if (r110 >= r4) goto L25;
                r19[r110] = r9[(r4 - r110) - 1];     // Catch: Throwable -> L35
                AFg1sSDK.values = r110 + 1;     // Catch: Throwable -> L35
                goto L22
            L25:
                r9 = r19;
            L26:
                if (r6 <= 0) goto L31;
                AFg1sSDK.values = 0;     // Catch: Throwable -> L35
            L28:
                int r111 = AFg1sSDK.values;     // Catch: Throwable -> L35
                if (r111 >= r4) goto L31;
                r9[r111] = (char) (r9[r111] - r14[2]);     // Catch: Throwable -> L35
                AFg1sSDK.values = r111 + 1;     // Catch: Throwable -> L35
            L31:
                String r112 = new String(r9);     // Catch: Throwable -> L35
                monitor-exit(r0);     // Catch: Throwable -> L35
                r15[0] = r112;
                return;
            L35:
                th = move-exception;
                throw th;
            }

            private static byte[] AFInAppEventParameterName(@NonNull byte[] r4) throws Exception {
                int r0 = valueOf + 57;
                AFInAppEventType = r0 % TJ.FLAG_FORCESSE3;
                int r1 = r0 % 2;
                boolean r2 = false;
                int r3 = 0;
            L4:
                if (r3 >= r4.length) goto L6;
                char r5 = 27;
            L7:
                if (r5 == '5') goto L9;
                r4[r3] = (byte) (r4[r3] ^ ((r3 % 2) + 42));
                r3 = r3 + 1;
                goto L4
            L9:
                int r6 = AFInAppEventType + 71;
                valueOf = r6 % TJ.FLAG_FORCESSE3;
                if ((r6 % 2) == 0) goto L13;
                r2 = true;
            L13:
                if (r2 == false) goto L19;
                return r4;
            L19:
                throw null;     // Catch: Throwable -> L17
            L17:
                th = move-exception;
                throw th;
            L6:
                r5 = '5';
                goto L7
            }

            @NonNull
            private static byte[] AFInAppEventType(@NonNull String r2) throws Exception {
                int r0 = valueOf + 57;
                AFInAppEventType = r0 % TJ.FLAG_FORCESSE3;
                int r1 = r0 % 2;
                byte[] r3 = r2.getBytes(Charset.defaultCharset());
                int r4 = AFInAppEventType + 79;
                valueOf = r4 % TJ.FLAG_FORCESSE3;
                int r5 = r4 % 2;
                return r3;
            }

            @NonNull
            public static String values(String r2) throws Exception {
                int r0 = valueOf + 35;
                AFInAppEventType = r0 % TJ.FLAG_FORCESSE3;
                int r1 = r0 % 2;
                String r3 = values(AFInAppEventParameterName(AFInAppEventType(r2)));
                int r4 = valueOf + 61;
                AFInAppEventType = r4 % TJ.FLAG_FORCESSE3;
                int r5 = r4 % 2;
                return r3;
            }

            @NonNull
            private static String values(@NonNull byte[] r10) throws Exception {
                StringBuilder r0 = new StringBuilder();
                int r1 = r10.length;
                int r3 = 0;
            L4:
                if (r3 >= r1) goto L6;
                boolean r5 = true;
            L7:
                if (r5 != true) goto L8;
                int r6 = AFInAppEventType + 103;
                valueOf = r6 % TJ.FLAG_FORCESSE3;
                if ((r6 % 2) != 0) goto L13;
                boolean r7 = true;
            L14:
                if (r7 == false) goto L18;
                String r8 = Integer.toHexString(r10[r3]);
                if (r8.length() != 1) goto L21;
            L20:
                StringBuilder r9 = new StringBuilder();
                Object[] r11 = new Object[1];
                AFInAppEventParameterName(true, null, new int[]{0, 1, 79, 1}, r11);
                r9.append(((String) r11[0]).intern());
                r9.append(r8);
                r8 = r9.toString();
                int r4 = valueOf + 31;
                AFInAppEventType = r4 % TJ.FLAG_FORCESSE3;
                int r12 = r4 % 2;
            L21:
                r0.append(r8);
                r3 = r3 + 1;
                goto L4
            L18:
                r8 = Integer.toHexString(r10[r3]);
                if (r8.length() != 1) goto L21;
            L13:
                r7 = false;
                goto L14
            L8:
                String r13 = r0.toString();
                int r2 = valueOf + 55;
                AFInAppEventType = r2 % TJ.FLAG_FORCESSE3;
                int r14 = r2 % 2;
                return r13;
            L6:
                r5 = false;
                goto L7
            }
        }

        static {
            AFInAppEventParameterName();
            MotionEvent.axisFromString("");
            Color.red(0);
            TextUtils.indexOf("", "");
            TextUtils.getTrimmedLength("");
            ViewConfiguration.getGlobalActionKeyTimeout();
            KeyEvent.keyCodeFromString("");
            ViewConfiguration.getScrollDefaultDelay();
            Color.green(0);
            TextUtils.getTrimmedLength("");
            PointF.length(0.0f, 0.0f);
            TextUtils.indexOf("", "", 0);
            int r0 = afRDLog + 55;
            AFLogger = r0 % TJ.FLAG_FORCESSE3;
            if ((r0 % 2) == 0) goto L5;
            char r1 = 'F';
        L6:
            if (r1 != 25) goto L13;
            return;
        L13:
            int r2 = 92 / 0;     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        L5:
            r1 = 25;
            goto L6
        }

        public AFa1wSDK(Map<String, Object> r1, Context r2) {
            this.AFInAppEventType = r1;
            this.AFKeystoreWrapper = r2;
            put(AFKeystoreWrapper(), valueOf());
        }

        static void AFInAppEventParameterName() {
            values = -8808188081031332702L;
            AFInAppEventParameterName = 7;
            valueOf = new char[]{2, 13820, 4, 13787, 13728, 13794, 13816, 13819, 6, 3, 7, 13777, 13736, 5, 13795, 13810, 13784, 13738, 13817, 13805, 13772, 13740, 13781, 13812, 13748, 13756, 13823, 13814, 13768, 13815, 13807, 13803, 13821, 13822, 13804, 13813, 13754, 13780, 13802, 13809, 13811, '\b', 13790, 13739, 13765, 13800, 13806, 1, 13801};
        }

        private static void AFInAppEventParameterName(int r10, byte r11, String r12, Object[] r13) {
            if (r12 == null) goto L4;
            Object r14 = r12.toCharArray();
        L4:
            char[] r15 = (char[]) r14;
            Object r0 = AFg1oSDK.AFLogger;
            monitor-enter(r0);
            char[] r1 = valueOf;     // Catch: Throwable -> L33
            char r2 = AFInAppEventParameterName;     // Catch: Throwable -> L33
            char[] r3 = new char[r10];     // Catch: Throwable -> L33
            if ((r10 % 2) == 0) goto L9;
            int r4 = r10 - 1;     // Catch: Throwable -> L33
            r3[r4] = (char) (r15[r4] - r11);     // Catch: Throwable -> L33
        L11:
            if (r4 <= 1) goto L26;
            AFg1oSDK.AFInAppEventParameterName = 0;     // Catch: Throwable -> L33
        L13:
            int r7 = AFg1oSDK.AFInAppEventParameterName;     // Catch: Throwable -> L33
            if (r7 >= r4) goto L26;
            AFg1oSDK.valueOf = r15[r7];     // Catch: Throwable -> L33
            AFg1oSDK.values = r15[AFg1oSDK.AFInAppEventParameterName + 1];     // Catch: Throwable -> L33
            if (AFg1oSDK.valueOf != AFg1oSDK.values) goto L18;
            r3[AFg1oSDK.AFInAppEventParameterName] = (char) (AFg1oSDK.valueOf - r11);     // Catch: Throwable -> L33
            r3[AFg1oSDK.AFInAppEventParameterName + 1] = (char) (AFg1oSDK.values - r11);     // Catch: Throwable -> L33
        L25:
            AFg1oSDK.AFInAppEventParameterName += 2;     // Catch: Throwable -> L33
            goto L13
        L18:
            AFg1oSDK.AFInAppEventType = AFg1oSDK.valueOf / r2;     // Catch: Throwable -> L33
            AFg1oSDK.afDebugLog = AFg1oSDK.valueOf % r2;     // Catch: Throwable -> L33
            AFg1oSDK.AFKeystoreWrapper = AFg1oSDK.values / r2;     // Catch: Throwable -> L33
            AFg1oSDK.afRDLog = AFg1oSDK.values % r2;     // Catch: Throwable -> L33
            if (AFg1oSDK.afDebugLog != AFg1oSDK.afRDLog) goto L22;
            AFg1oSDK.AFInAppEventType = ((AFg1oSDK.AFInAppEventType + r2) - 1) % r2;     // Catch: Throwable -> L33
            AFg1oSDK.AFKeystoreWrapper = ((AFg1oSDK.AFKeystoreWrapper + r2) - 1) % r2;     // Catch: Throwable -> L33
            int r8 = (AFg1oSDK.AFInAppEventType * r2) + AFg1oSDK.afDebugLog;     // Catch: Throwable -> L33
            int r9 = (AFg1oSDK.AFKeystoreWrapper * r2) + AFg1oSDK.afRDLog;     // Catch: Throwable -> L33
            int r16 = AFg1oSDK.AFInAppEventParameterName;     // Catch: Throwable -> L33
            r3[r16] = r1[r8];     // Catch: Throwable -> L33
            r3[r16 + 1] = r1[r9];     // Catch: Throwable -> L33
            goto L25
        L22:
            if (AFg1oSDK.AFInAppEventType != AFg1oSDK.AFKeystoreWrapper) goto L24;
            AFg1oSDK.afDebugLog = ((AFg1oSDK.afDebugLog + r2) - 1) % r2;     // Catch: Throwable -> L33
            AFg1oSDK.afRDLog = ((AFg1oSDK.afRDLog + r2) - 1) % r2;     // Catch: Throwable -> L33
            int r17 = (AFg1oSDK.AFInAppEventType * r2) + AFg1oSDK.afDebugLog;     // Catch: Throwable -> L33
            int r18 = (AFg1oSDK.AFKeystoreWrapper * r2) + AFg1oSDK.afRDLog;     // Catch: Throwable -> L33
            int r19 = AFg1oSDK.AFInAppEventParameterName;     // Catch: Throwable -> L33
            r3[r19] = r1[r17];     // Catch: Throwable -> L33
            r3[r19 + 1] = r1[r18];     // Catch: Throwable -> L33
            goto L25
        L24:
            int r20 = (AFg1oSDK.AFInAppEventType * r2) + AFg1oSDK.afRDLog;     // Catch: Throwable -> L33
            int r21 = (AFg1oSDK.AFKeystoreWrapper * r2) + AFg1oSDK.afDebugLog;     // Catch: Throwable -> L33
            int r22 = AFg1oSDK.AFInAppEventParameterName;     // Catch: Throwable -> L33
            r3[r22] = r1[r20];     // Catch: Throwable -> L33
            r3[r22 + 1] = r1[r21];     // Catch: Throwable -> L33
        L26:
            int r110 = 0;
        L27:
            if (r110 >= r10) goto L29;
            r3[r110] = (char) (r3[r110] ^ 13722);     // Catch: Throwable -> L33
            r110 = r110 + 1;     // Catch: Throwable -> L33
            goto L27
        L29:
            String r111 = new String(r3);     // Catch: Throwable -> L33
            monitor-exit(r0);     // Catch: Throwable -> L33
            r13[0] = r111;
            return;
        L9:
            r4 = r10;
        L33:
            th = move-exception;
            throw th;
        }

        private static StringBuilder AFInAppEventType(@NonNull String... r11) throws Exception {
            ArrayList r0 = new ArrayList();
            int r1 = r11.length;
            int r2 = 0;
        L4:
            if (r2 >= 3) goto L6;
            r0.add(Integer.valueOf(r11[r2].length()));
            r2 = r2 + 1;
            goto L4
        L6:
            Collections.sort(r0);
            int r3 = ((Integer) r0.get(0)).intValue();
            StringBuilder r4 = new StringBuilder();
            int r5 = AFLogger + 65;
            afRDLog = r5 % TJ.FLAG_FORCESSE3;
            int r6 = r5 % 2;
            int r7 = 0;
        L8:
            if (r7 >= r3) goto L10;
            boolean r8 = false;
        L11:
            if (r8 == true) goto L25;
            int r9 = AFLogger + 47;
            afRDLog = r9 % TJ.FLAG_FORCESSE3;
            int r10 = r9 % 2;
            Integer r12 = null;
            int r13 = 0;
        L13:
            if (r13 >= 3) goto L15;
            boolean r14 = true;
        L16:
            if (r14 == false) goto L24;
            int r15 = r11[r13].charAt(r7);
            if (r12 != null) goto L20;
            char r16 = '\b';
        L21:
            if (r16 == '\b') goto L23;
            r15 = r15 ^ r12.intValue();
        L23:
            r12 = Integer.valueOf(r15);
            r13 = r13 + 1;
            goto L13
        L20:
            r16 = 4;
            goto L21
        L24:
            r4.append(Integer.toHexString(r12.intValue()));
            r7 = r7 + 1;
            goto L8
        L15:
            r14 = false;
            goto L16
        L25:
            int r17 = afRDLog + 13;
            AFLogger = r17 % TJ.FLAG_FORCESSE3;
            int r18 = r17 % 2;
            return r4;
        L10:
            r8 = true;
            goto L11
        }

        @NonNull
        private String AFKeystoreWrapper() {
            int r0 = AFLogger + 71;
            afRDLog = r0 % TJ.FLAG_FORCESSE3;
            int r1 = r0 % 2;
            String r4 = Integer.toString(Build.VERSION.SDK_INT);     // Catch: Exception -> L31
            Map<String, Object> r5 = this.AFInAppEventType;     // Catch: Exception -> L31
            Object[] r8 = new Object[1];     // Catch: Exception -> L31
            AFKeystoreWrapper("㳃㳿㲋㱧㰧㷨㶥㵌㴎㻐㺁㹛", 59 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), r8);     // Catch: Exception -> L31
            String r6 = r5.get(((String) r8[0]).intern()).toString();     // Catch: Exception -> L31
            Map<String, Object> r7 = this.AFInAppEventType;     // Catch: Exception -> L31
            Object[] r11 = new Object[1];     // Catch: Exception -> L31
            AFInAppEventParameterName(4 - ImageFormat.getBitsPerPixel(0), (byte) (118 - (ViewConfiguration.getTouchSlop() >> 8)), "\u00030\t\u0015㙴", r11);     // Catch: Exception -> L31
            String r9 = r7.get(((String) r11[0]).intern()).toString();     // Catch: Exception -> L31
            if (r9 != null) goto L6;
            boolean r10 = true;
        L7:
            if (r10 == false) goto L10;
            int r12 = AFLogger + 73;
            afRDLog = r12 % TJ.FLAG_FORCESSE3;
            int r13 = r12 % 2;
            Object[] r14 = new Object[1];     // Catch: Exception -> L31
            AFInAppEventParameterName((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 7, (byte) ((Process.myPid() >> 22) + 123), "$\u0017\u0002\u0017\u001f\u0000#,", r14);     // Catch: Exception -> L31
            r9 = ((String) r14[0]).intern();     // Catch: Exception -> L31
        L10:
            StringBuilder r15 = new StringBuilder(r6);     // Catch: Exception -> L31
            r15.reverse();     // Catch: Exception -> L31
            StringBuilder r16 = AFInAppEventType(new String[]{r4, r9, r15.toString()});     // Catch: Exception -> L31
            int r17 = r16.length();     // Catch: Exception -> L31
            if (r17 <= 4) goto L19;
            int r18 = AFLogger + LocationRequest.PRIORITY_NO_POWER;
            afRDLog = r18 % TJ.FLAG_FORCESSE3;
            if ((r18 % 2) != 0) goto L15;
            char r19 = '\'';
        L16:
            if (r19 == 'Z') goto L18;
            r16.delete(2, r17);     // Catch: Exception -> L31
        L23:
            Object[] r20 = new Object[1];     // Catch: Exception -> L31
            AFInAppEventParameterName(3 - Drawable.resolveOpacity(0, 0), (byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 33), "(\u0019㘞", r20);     // Catch: Exception -> L31
            r16.insert(0, ((String) r20[0]).intern());     // Catch: Exception -> L31
            return r16.toString();
        L18:
            r16.delete(4, r17);     // Catch: Exception -> L31
            goto L23
        L15:
            r19 = 'Z';
        L19:
            if (r17 >= 4) goto L21;
            char r21 = '\b';
        L22:
            if (r21 != '\b') goto L23;
            int r22 = afRDLog + 47;
            AFLogger = r22 % TJ.FLAG_FORCESSE3;
            if ((r22 % 2) != 0) goto L27;
            r17 = r17 + 1;     // Catch: Exception -> L31
            r16.append('1');     // Catch: Exception -> L31
            goto L19
        L27:
            r17 = r17 + 82;
            r16.append('#');     // Catch: Exception -> L31
            goto L19
        L21:
            r21 = ']';
            goto L22
        L6:
            r10 = false;
        L31:
            e = move-exception;
            Object[] r23 = new Object[1];
            AFInAppEventParameterName((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 40, (byte) (86 - (ViewConfiguration.getWindowTouchSlop() >> 8)), "'\u001d\u0019/\u0013\r\f\u0019\u000f#\u0000\b)\u001a!('\u001d\u001b\u0018\u0018/\u000b*%\u001a\u001d'(\u0019\b+(\u0019\u000f#\u001a/+\u0012", r23);
            AFLogger.afErrorLogForExcManagerOnly(((String) r23[0]).intern(), e);
            StringBuilder r2 = new StringBuilder();
            Object[] r24 = new Object[1];
            AFInAppEventParameterName(42 - Color.argb(0, 0, 0, 0), (byte) (48 - TextUtils.getTrimmedLength("")), "\u0000\b)\u001a!('\u001d\u001b\u0018\u0018/\u000b*%\u001a\u001d'(\u0019\b+(\u0019\u000f#\u001a/+\u0012(\u0016\u0004\u0013\u0018(/'%\u0015\u0001'", r24);
            r2.append(((String) r24[0]).intern());
            r2.append(e);
            AFLogger.afRDLog(r2.toString());
            Object[] r3 = new Object[1];
            AFKeystoreWrapper("㳉\uebce鋖릀悿ྶ㚭", 55049 - TextUtils.getOffsetBefore("", 0), r3);
            return ((String) r3[0]).intern();
        }

        private static void AFKeystoreWrapper(String r7, int r8, Object[] r9) {
            if (r7 == null) goto L4;
            Object r10 = r7.toCharArray();
        L4:
            char[] r11 = (char[]) r10;
            Object r0 = AFg1qSDK.AFKeystoreWrapper;
            monitor-enter(r0);
            AFg1qSDK.AFInAppEventParameterName = r8;     // Catch: Throwable -> L14
            char[] r12 = new char[r11.length];     // Catch: Throwable -> L14
            AFg1qSDK.values = 0;     // Catch: Throwable -> L14
        L7:
            int r2 = AFg1qSDK.values;     // Catch: Throwable -> L14
            if (r2 >= r11.length) goto L10;
            r12[r2] = (char) (((long) (r11[r2] ^ (AFg1qSDK.AFInAppEventParameterName * r2))) ^ values);     // Catch: Throwable -> L14
            AFg1qSDK.values++;     // Catch: Throwable -> L14
            goto L7
        L10:
            String r13 = new String(r12);     // Catch: Throwable -> L14
            monitor-exit(r0);     // Catch: Throwable -> L14
            r9[0] = r13;
            return;
        L14:
            th = move-exception;
            throw th;
        }

        private String valueOf() {
            Map<String, Object> r6 = this.AFInAppEventType;     // Catch: Exception -> L5
            Object[] r9 = new Object[1];     // Catch: Exception -> L5
            AFKeystoreWrapper("㳃㳿㲋㱧㰧㷨㶥㵌㴎㻐㺁㹛", 59 - (ViewConfiguration.getWindowTouchSlop() >> 8), r9);     // Catch: Exception -> L5
            String r7 = r6.get(((String) r9[0]).intern()).toString();     // Catch: Exception -> L5
            Map<String, Object> r8 = this.AFInAppEventType;     // Catch: Exception -> L5
            Object[] r10 = new Object[1];     // Catch: Exception -> L5
            AFKeystoreWrapper("㳄′Ԣ樺伲갳鄕\uf618\udb04㠀ᵰɕ杯䑳\ua959", TextUtils.lastIndexOf("", '0') + 7418, r10);     // Catch: Exception -> L5
            String r11 = r8.get(((String) r10[0]).intern()).toString();     // Catch: Exception -> L5
            Object[] r12 = new Object[1];     // Catch: Exception -> L5
            AFInAppEventParameterName((ViewConfiguration.getJumpTapTimeout() >> 16) + 6, (byte) (Color.blue(0) + 39), "\u0016\u0019㗒㗒\u001a\n", r12);     // Catch: Exception -> L5
            String r13 = ((String) r12[0]).intern();     // Catch: Exception -> L5
            Object[] r14 = new Object[1];     // Catch: Exception -> L5
            AFKeystoreWrapper("㲏\u0ef9墓\uaaf7\uf42c", 12841 - (ViewConfiguration.getEdgeSlop() >> 16), r14);     // Catch: Exception -> L5
            String r15 = r13.replaceAll(((String) r14[0]).intern(), "");     // Catch: Exception -> L5
            StringBuilder r16 = new StringBuilder();     // Catch: Exception -> L5
            r16.append(r7);     // Catch: Exception -> L5
            r16.append(r11);     // Catch: Exception -> L5
            r16.append(r15);     // Catch: Exception -> L5
            String r17 = AFb1wSDK.AFKeystoreWrapper(r16.toString());     // Catch: Exception -> L5
            StringBuilder r18 = new StringBuilder();     // Catch: Exception -> L5
            r18.append("");     // Catch: Exception -> L5
            r18.append(r17.substring(0, 16));     // Catch: Exception -> L5
            String r2 = r18.toString();     // Catch: Exception -> L5
        L30:
            Context r19 = this.AFKeystoreWrapper;     // Catch: Exception -> L24
            Object[] r110 = new Object[1];     // Catch: Exception -> L24
            AFKeystoreWrapper("㳃Ⅹތ搿䩙ꣲ贘\uf30f퇣㘁ᒤ竐彰붷ꎊ聨\ue691쬣⥑\u0ff2氨刅냎锰ﮎ\ud9eb㸥Თ˷杌䖷ꨑ衃\ueea9팏ㅨ្", 7589 - (ViewConfiguration.getScrollDefaultDelay() >> 16), r110);     // Catch: Exception -> L24
            Intent r20 = r19.registerReceiver(null, new IntentFilter(((String) r110[0]).intern()));     // Catch: Exception -> L24
            if (r20 == null) goto L11;
            char r111 = 18;
        L12:
            int r112 = -2700;
            if (r111 != 18) goto L16;
            Object[] r113 = new Object[1];     // Catch: Exception -> L24
            AFKeystoreWrapper("㳖๊姕ꭵ\uf6f3쀑ᎍ崍ꢿ逸악", TextUtils.getOffsetAfter("", 0) + 12941, r113);     // Catch: Exception -> L24
            r112 = r20.getIntExtra(((String) r113[0]).intern(), -2700);     // Catch: Exception -> L24
        L16:
            String r1 = this.AFKeystoreWrapper.getApplicationInfo().nativeLibraryDir;     // Catch: Exception -> L24
            if (r1 == null) goto L21;
            int r21 = 40423 - (ViewConfiguration.getTapTimeout() >> 16);     // Catch: Exception -> L24
            Object[] r114 = new Object[1];     // Catch: Exception -> L24
            AFKeystoreWrapper("㳚ꅽݚ", r21, r114);     // Catch: Exception -> L24
            if (r1.contains(((String) r114[0]).intern()) == false) goto L21;
            int r3 = AFLogger + 35;
            afRDLog = r3 % TJ.FLAG_FORCESSE3;
            int r4 = r3 % 2;
            int r5 = 1;
        L22:
            Context r22 = this.AFKeystoreWrapper;     // Catch: Exception -> L24
            Object[] r115 = new Object[1];     // Catch: Exception -> L24
            AFInAppEventParameterName(7 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (byte) ((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 10), "/\u001b\u001b,&*", r115);     // Catch: Exception -> L24
            int r23 = ((SensorManager) r22.getSystemService(((String) r115[0]).intern())).getSensorList(-1).size();     // Catch: Exception -> L24
            StringBuilder r24 = new StringBuilder();     // Catch: Exception -> L24
            Object[] r116 = new Object[1];     // Catch: Exception -> L24
            AFKeystoreWrapper("㳀", (KeyEvent.getMaxKeyCode() >> 16) + 48463, r116);     // Catch: Exception -> L24
            r24.append(((String) r116[0]).intern());     // Catch: Exception -> L24
            r24.append(r112);     // Catch: Exception -> L24
            Object[] r117 = new Object[1];     // Catch: Exception -> L24
            AFInAppEventParameterName(2 - View.MeasureSpec.getMode(0), (byte) ((ViewConfiguration.getTapTimeout() >> 16) + 41), "\u001a\u0004", r117);     // Catch: Exception -> L24
            r24.append(((String) r117[0]).intern());     // Catch: Exception -> L24
            r24.append(r5);     // Catch: Exception -> L24
            Object[] r118 = new Object[1];     // Catch: Exception -> L24
            AFInAppEventParameterName(2 - (Process.myTid() >> 22), (byte) (112 - View.resolveSizeAndState(0, 0, 0)), "\u001b.", r118);     // Catch: Exception -> L24
            r24.append(((String) r118[0]).intern());     // Catch: Exception -> L24
            r24.append(r23);     // Catch: Exception -> L24
            Object[] r119 = new Object[1];     // Catch: Exception -> L24
            AFInAppEventParameterName(2 - Color.blue(0), (byte) (118 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), "\u0018'", r119);     // Catch: Exception -> L24
            r24.append(((String) r119[0]).intern());     // Catch: Exception -> L24
            r24.append(this.AFInAppEventType.size());     // Catch: Exception -> L24
            String r25 = r24.toString();     // Catch: Exception -> L24
            StringBuilder r26 = new StringBuilder();     // Catch: Exception -> L24
            r26.append(r2);     // Catch: Exception -> L24
            r26.append(AFa1zSDK.values(r25));     // Catch: Exception -> L24
            String r0 = r26.toString();     // Catch: Exception -> L24
        L26:
            int r27 = afRDLog + 97;
            AFLogger = r27 % TJ.FLAG_FORCESSE3;
            int r28 = r27 % 2;
            return r0;
        L21:
            r5 = 0;
            goto L22
        L11:
            r111 = 11;
        L24:
            e = move-exception;
            int r29 = Color.alpha(0) + 16;
            byte r30 = (byte) ((-16777138) - Color.rgb(0, 0, 0));
            Object[] r120 = new Object[1];
            AFInAppEventParameterName(r29, r30, "!\u00190\u0012\r\u0013\r\u0015!\u0017(\u0016㘶㘶&*", r120);
            AFLogger.afErrorLogForExcManagerOnly(((String) r120[0]).intern(), e);
            StringBuilder r31 = new StringBuilder();
            Object[] r32 = new Object[1];
            AFKeystoreWrapper("㳄\uda4e\uf1d1轩꛳밇富焞ࢯ☹㵅퓟\uf25f觿Ᵹ뺏吕珟ण₰㿀픓\uecca詨ꇶ뼒嚕汝ஹℲ㡐ퟙ\ued22蓪ꉠ릆圓溳и⎰㫅큙\uefba蔭", (ViewConfiguration.getEdgeSlop() >> 16) + 59021, r32);
            r31.append(((String) r32[0]).intern());
            r31.append(e);
            AFLogger.afRDLog(r31.toString());
            StringBuilder r33 = new StringBuilder();
            r33.append(r2);
            Object[] r34 = new Object[1];
            AFInAppEventParameterName(ExpandableListView.getPackedPositionType(0) + 16, (byte) (17 - (ViewConfiguration.getPressedStateDuration() >> 16)), "\u0003\u000f&\u0018\u001d-$-(\n\u000b\u0013\u0012+\b\u001c", r34);
            r33.append(((String) r34[0]).intern());
            r0 = r33.toString();
        L5:
            e = move-exception;
            Object[] r35 = new Object[1];
            AFInAppEventParameterName(TextUtils.getCapsMode("", 0, 0) + 38, (byte) ((Process.myPid() >> 22) + 32), "!\u00190\u0012\r\u0013\r\u0015!\u0017+\b\f#\u0015\u001b\u001d(!\u0019\u0018\u001b*\n/'\u0019\u001e%(\u0016\u0005)\u001d\r\u0015!\u0017", r35);
            AFLogger.afErrorLogForExcManagerOnly(((String) r35[0]).intern(), e);
            StringBuilder r36 = new StringBuilder();
            Object[] r37 = new Object[1];
            AFKeystoreWrapper("㳄\uda4e\uf1d1轩꛳밇富焞ࢯ☹㵅퓟\uf25f觿Ᵹ뺏吕珟ण₰㿀픓\uecca詨ꇶ뼒嚕汝ஹℲ㡐ퟙ\ued22蓪ꉠ릆圓溳и⎰㫅큙\uefba蔭", AndroidCharacter.getMirror('0') + 58973, r37);
            r36.append(((String) r37[0]).intern());
            r36.append(e);
            AFLogger.afRDLog(r36.toString());
            StringBuilder r38 = new StringBuilder();
            r38.append("");
            int r39 = 41140 - TextUtils.indexOf("", '0');
            Object[] r40 = new Object[1];
            AFKeystoreWrapper("㳀鱶綪\uded8븗\u1f4e\uf8ac塤㤾髏篔\udb5c듯ᗵ\uf576嘉㟃邟", r39, r40);
            r38.append(((String) r40[0]).intern());
            r2 = r38.toString();
            goto L30
        }
    }

    static {
        AFKeystoreWrapper();
        TextUtils.indexOf("", "");
        TextUtils.indexOf("", "");
        ViewConfiguration.getScrollDefaultDelay();
        PointF.length(0.0f, 0.0f);
        KeyEvent.getModifierMetaStateMask();
        TextUtils.lastIndexOf("", '0', 0);
        TextUtils.indexOf("", "", 0, 0);
        KeyEvent.getDeadChar(0, 0);
        TypedValue.complexToFraction(0, 0.0f, 0.0f);
        int r0 = afRDLog + 45;
        afErrorLog = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
    }

    public AFb1cSDK() {
    }

    private static String AFInAppEventParameterName(Context r12) {
        Properties r0 = System.getProperties();
        Object[] r3 = new Object[1];
        valueOf("ꯣꮉ籵喝殚竷㜷燼\uf5f5ḵ\uf7cc鏻៧렉鄋㑉넢姞", Process.myPid() >> 22, r3);
        if (r0.containsKey(((String) r3[0]).intern()) == false) goto L5;
        char r1 = 'c';
    L7:
        if (r1 != 'c') goto L29;
        int r2 = afErrorLog + LocationRequest.PRIORITY_NO_POWER;
        afRDLog = r2 % TJ.FLAG_FORCESSE3;
        int r4 = r2 % 2;
        String r13 = r12.getCacheDir().getPath();     // Catch: Exception -> L24
        Object[] r5 = new Object[1];     // Catch: Exception -> L24
        valueOf("\uf06d\uf042䗝\uee18到셥쨟賖긽➓", View.resolveSize(0, 0), r5);     // Catch: Exception -> L24
        String r14 = r13.replace(((String) r5[0]).intern(), "");     // Catch: Exception -> L24
        Object[] r6 = new Object[1];     // Catch: Exception -> L24
        AFInAppEventType(" \u009d\u0087\u009f\u009d\u0092\u009c\u009e\u009d\u0087", null, null, AndroidCharacter.getMirror('0') + 'O', r6);     // Catch: Exception -> L24
        Matcher r15 = Pattern.compile(((String) r6[0]).intern()).matcher(r14);     // Catch: Exception -> L24
        if (r15.find() == false) goto L13;
        boolean r7 = false;
    L14:
        if (r7 == true) goto L28;
        int r8 = afErrorLog + 63;
        afRDLog = r8 % TJ.FLAG_FORCESSE3;
        if ((r8 % 2) == 0) goto L18;
        char r9 = 16;
    L19:
        if (r9 == 16) goto L21;
        String r16 = r15.group(1);     // Catch: Exception -> L24
    L23:
        return r16;
    L21:
        r16 = r15.group(0);     // Catch: Exception -> L24
        goto L23
    L18:
        r9 = 7;
        goto L19
    L28:
        return null;
    L13:
        r7 = true;
    L24:
        e = move-exception;
        Object[] r10 = new Object[1];
        valueOf("\udcbd\udcfb롲䭽꾝搈㠛绝苠\uda3f\ue97c鲍悢籃迣㭤왡鶋\u2daf夨ꐾ㾛쎑螱\u0bd5䅚扈▱", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1, r10);
        AFLogger.afErrorLogForExcManagerOnly(((String) r10[0]).intern(), e);
        AFb1ySDK r11 = AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().getLevel();
        Object[] r17 = new Object[1];
        AFInAppEventType("\u0082\u0085\u0086\u0088\u008b\u0089\u0099£¢¡\u0097\u0092\u009a\u0099\u0089\u008c\u0093", null, null, 128 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), r17);
        String r18 = ((String) r17[0]).intern();
        StringBuilder r19 = new StringBuilder();
        Object[] r20 = new Object[1];
        valueOf("ፊጌꇐ⃖똿ྣⲭ橫䴗쎝苗蠻꽕旡\ue448⿒খ萩䘄䶞毉☹\ua83a錇쐢壸ৣㄇ☺殺殦圣肪ᴉ쵢\uf6e7\ue2e9뼔⼏ᒳ峛퇖烙먵뵚", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), r20);
        r19.append(((String) r20[0]).intern());
        r19.append(e);
        r11.AFInAppEventParameterName(r18, r19.toString());
        return null;
    L29:
        return null;
    L5:
        r1 = 'X';
        goto L7
    }

    @Nullable
    public static String AFInAppEventParameterName(Context r10, long r11) {
        StringBuilder r1 = new StringBuilder();
        StringBuilder r2 = new StringBuilder();
        StringBuilder r3 = new StringBuilder();
        Object[] r7 = new Object[1];
        AFInAppEventType("\u0084\u0089\u0090\u0081\u0082\u0081\u008f\u008d\u0082\u0085\u008c\u008b\u0089\u008a\u0089\u008e\u0087\u008d\u0082\u0085\u008c\u008b\u0089\u008a\u0089\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", null, null, View.MeasureSpec.getMode(0) + 127, r7);
        if (valueOf(((String) r7[0]).intern()) == false) goto L5;
        boolean r5 = true;
    L6:
        if (r5 == false) goto L8;
        int r6 = afErrorLog + 69;
        afRDLog = r6 % TJ.FLAG_FORCESSE3;
        int r8 = r6 % 2;
        Object[] r9 = new Object[1];
        AFInAppEventType("\u0091", null, null, 127 - ExpandableListView.getPackedPositionGroup(0), r9);
        Object r12 = r9[0];
    L9:
        r2.append(((String) r12).intern());
        r1.append(AFKeystoreWrapper(r10, r2));
        long r13 = r10.getPackageManager().getPackageInfo(r10.getPackageName(), 0).firstInstallTime;     // Catch: PackageManager.NameNotFoundException -> L13
        Object[] r14 = new Object[1];     // Catch: PackageManager.NameNotFoundException -> L13
        valueOf("㩯㨖蛅厁鄲糤\uf010뛃摺\ue4b9\uf1fd哟虻䊨霷\uf342\u208fꍩ㕍鄱䋼Ć", TextUtils.getTrimmedLength(""), r14);     // Catch: PackageManager.NameNotFoundException -> L13
        r1.append(new SimpleDateFormat(((String) r14[0]).intern(), Locale.US).format(new Date(r13)));     // Catch: PackageManager.NameNotFoundException -> L13
        int r15 = afRDLog + 47;
        afErrorLog = r15 % TJ.FLAG_FORCESSE3;
        int r16 = r15 % 2;
        r1.append(r11);
        AFInAppEventParameterName(r3);
        return AFInAppEventParameterName(AFKeystoreWrapper(AFKeystoreWrapper(AFKeystoreWrapper(r1.toString()), r2.toString(), 17), r3.toString(), 27), Long.valueOf(r11));
    L13:
        e = move-exception;
        Object[] r17 = new Object[1];
        valueOf("瑾琙뻣눆꤈鵮蘱샘⨮\udcabၙ⊸졝窃皏蔋滻鬞퓄\ue702ೳ㤃㪲㧕ꌉ䟚魺鮕䅁\ue5a3塞ﶯ", ViewConfiguration.getPressedStateDuration() >> 16, r17);
        AFLogger.afErrorLogForExcManagerOnly(((String) r17[0]).intern(), e);
        Object[] r18 = new Object[1];
        valueOf("ⳒⲰ寱\uf080䰞\udffe嘓ნ犋㦽劚\uf2c4邛龄㑇唺㘛繊阃㝲吆\udc16砶\ue9fcﯾꋝ\ud9fe䯡᧦ù뮣ⶏ뽨\ue738ᵫ谐", TextUtils.indexOf("", "", 0, 0), r18);
        return ((String) r18[0]).intern();
    L8:
        Object[] r19 = new Object[1];
        valueOf("\udb9b\udbab⌈嫲凞", 1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), r19);
        r12 = r19[0];
        goto L9
    L5:
        r5 = false;
        goto L6
    }

    private static String AFInAppEventParameterName(String r8) {
        int r0 = afErrorLog + 1;
        afRDLog = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        Object[] r2 = new Object[1];
        valueOf("센섒\uf229\ud8f1\uf5ec", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1, r2);
        if (r8.contains(((String) r2[0]).intern()) == true) goto L6;
        int r3 = afRDLog + 17;
        afErrorLog = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
        return r8;
    L6:
        Object[] r5 = new Object[1];
        AFInAppEventType("\u0087\u009c", null, null, (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, r5);
        String[] r9 = r8.split(((String) r5[0]).intern());
        int r6 = r9.length;
        StringBuilder r7 = new StringBuilder();
        int r10 = r6 - 1;
        r7.append(r9[r10]);
        Object[] r11 = new Object[1];
        valueOf("센섒\uf229\ud8f1\uf5ec", TextUtils.indexOf("", "", 0), r11);
        r7.append(((String) r11[0]).intern());
        int r12 = 1;
    L8:
        if (r12 >= r10) goto L10;
        char r13 = 6;
    L11:
        if (r13 != 6) goto L12;
        int r14 = afErrorLog + 55;
        afRDLog = r14 % TJ.FLAG_FORCESSE3;
        if ((r14 % 2) == 0) goto L17;
        boolean r15 = true;
    L18:
        if (r15 != true) goto L19;
        r7.append(r9[r12]);
        Object[] r16 = new Object[1];
        valueOf("센섒\uf229\ud8f1\uf5ec", ViewConfiguration.getLongPressTimeout() - 105, r16);
        r7.append(((String) r16[0]).intern());
        r12 = r12 + 48;
        goto L8
    L19:
        r7.append(r9[r12]);
        Object[] r17 = new Object[1];
        valueOf("센섒\uf229\ud8f1\uf5ec", ViewConfiguration.getLongPressTimeout() >> 16, r17);
        r7.append(((String) r17[0]).intern());
        r12 = r12 + 1;
        goto L8
    L17:
        r15 = false;
        goto L18
    L12:
        r7.append(r9[0]);
        return r7.toString();
    L10:
        r13 = 'C';
        goto L11
    }

    private static String AFInAppEventParameterName(String r8, Long r9) {
        if (r8 == null) goto L5;
        char r1 = 'A';
    L7:
        if (r1 != 'A') goto L42;
        if (r9 == null) goto L42;
        if (r8.length() != 32) goto L42;
        StringBuilder r0 = new StringBuilder(r8);
        String r10 = r9.toString();
        long r4 = 0;
        int r11 = 0;
        int r2 = 0;
    L14:
        if (r11 >= r10.length()) goto L16;
        r2 = r2 + Character.getNumericValue(r10.charAt(r11));
        r11 = r11 + 1;
        int r6 = afErrorLog + 81;
        afRDLog = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        goto L14
    L16:
        String r12 = Integer.toHexString(r2);
        r0.replace(7, r12.length() + 7, r12);
        int r13 = 0;
    L18:
        if (r13 >= r0.length()) goto L21;
        r4 = r4 + ((long) Character.getNumericValue(r0.charAt(r13)));
        r13 = r13 + 1;
    L21:
        if (r4 <= 100) goto L23;
        char r14 = '.';
    L24:
        if (r14 == '3') goto L30;
        int r15 = afErrorLog;
        int r16 = r15 + 41;
        afRDLog = r16 % TJ.FLAG_FORCESSE3;
        if ((r16 % 2) == 0) goto L28;
        r4 = r4 & 100;
    L29:
        int r17 = r15 + 25;
        afRDLog = r17 % TJ.FLAG_FORCESSE3;
        int r18 = r17 % 2;
        goto L21
    L28:
        r4 = r4 % 100;
        goto L29
    L30:
        r0.insert(23, (int) r4);
        if (r4 >= 10) goto L33;
        char r3 = 'J';
    L34:
        if (r3 != 'J') goto L41;
        int r19 = afErrorLog + 67;
        afRDLog = r19 % TJ.FLAG_FORCESSE3;
        if ((r19 % 2) == 0) goto L39;
        Object[] r5 = new Object[1];
        valueOf("\udb9b\udbab⌈嫲凞", (PointF.length(1.0f, 1.0f) > 0.0f ? 1 : (PointF.length(1.0f, 1.0f) == 0.0f ? 0 : -1)), r5);
        r0.insert(44, ((String) r5[0]).intern());
        goto L41
    L39:
        Object[] r20 = new Object[1];
        valueOf("\udb9b\udbab⌈嫲凞", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), r20);
        r0.insert(23, ((String) r20[0]).intern());
    L41:
        return r0.toString();
    L33:
        r3 = '=';
        goto L34
    L23:
        r14 = '3';
    L42:
        Object[] r21 = new Object[1];
        valueOf("ⳒⲰ寱\uf080䰞\udffe嘓ნ犋㦽劚\uf2c4邛龄㑇唺㘛繊阃㝲吆\udc16砶\ue9fcﯾꋝ\ud9fe䯡᧦ù뮣ⶏ뽨\ue738ᵫ谐", ViewConfiguration.getTapTimeout() >> 16, r21);
        return ((String) r21[0]).intern();
    L5:
        r1 = 'H';
        goto L7
    }

    private static void AFInAppEventParameterName(StringBuilder r14) {
        Object[] r3 = new Object[1];
        valueOf("\ue153\ue132\uec20䘠﯀楘㮾給뼄蹯\ue468齲嵌⡍苺㣦ﮚ즂⃨媉駁毗컩葕㘥ᔇ漋☙푱", Color.red(0), r3);
        boolean r1 = valueOf(((String) r3[0]).intern());
        char r4 = '.';
        if (r1 == false) goto L5;
        char r2 = 5;
    L7:
        if (r2 == '.') goto L9;
        Object[] r9 = new Object[1];
        AFInAppEventType("\u0091", null, null, 127 - TextUtils.getOffsetAfter("", 0), r9);
        String r5 = ((String) r9[0]).intern();
    L10:
        r14.append(r5);
        Object[] r10 = new Object[1];
        valueOf("⻧⺆壯ヴ伏ᾌ֚䍂炰㪠銼ꅖ鋿鲐\uf472ۤ㐸絘嘺播嘩\udf32렕멾歷ꇆ\u19ca", Drawable.resolveOpacity(0, 0), r10);
        if (valueOf(((String) r10[0]).intern()) == false) goto L13;
        char r6 = '`';
    L14:
        if (r6 == '`') goto L17;
        Object[] r11 = new Object[1];
        valueOf("\udb9b\udbab⌈嫲凞", TextUtils.getOffsetAfter("", 0), r11);
        Object r7 = r11[0];
    L18:
        r14.append(((String) r7).intern());
        Object[] r12 = new Object[1];
        AFInAppEventType("\u009a\u0092\u0081\u008e\u0099\u0082\u008d\u0092\u0098\u0087\u0092\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", null, null, TextUtils.getTrimmedLength("") + 127, r12);
        if (valueOf(((String) r12[0]).intern()) == false) goto L21;
        Object[] r8 = new Object[1];
        AFInAppEventType("\u0091", null, null, TextUtils.indexOf("", '0', 0, 0) + TJ.FLAG_FORCESSE3, r8);
        Object r13 = r8[0];
    L22:
        r14.append(((String) r13).intern());
        int r15 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 126;
        Object[] r16 = new Object[1];
        AFInAppEventType("\u0086\u0084\u009b\u0087\u0088\u0089\u0082\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", null, null, r15, r16);
        if (valueOf(((String) r16[0]).intern()) == true) goto L26;
        r4 = '<';
    L26:
        if (r4 == '<') goto L28;
        Object[] r17 = new Object[1];
        AFInAppEventType("\u0091", null, null, ExpandableListView.getPackedPositionChild(0) + TJ.FLAG_FORCESSE3, r17);
        String r0 = ((String) r17[0]).intern();
    L29:
        r14.append(r0);
        return;
    L28:
        Object[] r18 = new Object[1];
        valueOf("\udb9b\udbab⌈嫲凞", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), r18);
        r0 = ((String) r18[0]).intern();
        int r19 = afRDLog + 47;
        afErrorLog = r19 % TJ.FLAG_FORCESSE3;
        int r20 = r19 % 2;
        goto L29
    L21:
        Object[] r21 = new Object[1];
        valueOf("\udb9b\udbab⌈嫲凞", Color.blue(0), r21);
        r13 = r21[0];
        goto L22
    L17:
        Object[] r22 = new Object[1];
        AFInAppEventType("\u0091", null, null, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 127, r22);
        r7 = r22[0];
        goto L18
    L13:
        r6 = 11;
        goto L14
    L9:
        Object[] r23 = new Object[1];
        valueOf("\udb9b\udbab⌈嫲凞", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), r23);
        r5 = ((String) r23[0]).intern();
        int r24 = afErrorLog + 39;
        afRDLog = r24 % TJ.FLAG_FORCESSE3;
        int r25 = r24 % 2;
        goto L10
    L5:
        r2 = '.';
        goto L7
    }

    private static String AFInAppEventType(String r5) {
        int r0 = afRDLog + 67;
        afErrorLog = r0 % TJ.FLAG_FORCESSE3;
        boolean r2 = false;
        if ((r0 % 2) != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        int r6 = Integer.parseInt(r5, 3);
        int r3 = 51;
    L9:
        String r7 = Integer.toString(r6, r3);
        int r4 = afRDLog + 45;
        afErrorLog = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) == 0) goto L13;
        r2 = true;
    L13:
        if (r2 != true) goto L19;
        return r7;
    L19:
        throw null;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    L8:
        r6 = Integer.parseInt(r5, 2);
        r3 = 16;
        goto L9
    L5:
        r1 = false;
        goto L6
    }

    private static void AFInAppEventType(String r6, String r7, int[] r8, int r9, Object[] r10) {
        if (r7 == null) goto L4;
        Object r11 = r7.toCharArray();
    L4:
        char[] r12 = (char[]) r11;
        Object r13 = r6;
        if (r6 == null) goto L7;
        r13 = r6.getBytes("ISO-8859-1");
    L7:
        byte[] r14 = (byte[]) r13;
        Object r0 = AFg1mSDK.AFInAppEventParameterName;
        monitor-enter(r0);
        char[] r1 = AFInAppEventParameterName;     // Catch: Throwable -> L37
        int r2 = AFInAppEventType;     // Catch: Throwable -> L37
        if (valueOf == false) goto L20;
        int r15 = r14.length;     // Catch: Throwable -> L37
        AFg1mSDK.AFInAppEventType = r15;     // Catch: Throwable -> L37
        char[] r16 = new char[r15];     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = 0;     // Catch: Throwable -> L37
    L13:
        if (AFg1mSDK.valueOf >= AFg1mSDK.AFInAppEventType) goto L15;
        int r17 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        int r3 = AFg1mSDK.AFInAppEventType - 1;     // Catch: Throwable -> L37
        int r5 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        r16[r17] = (char) (r1[r14[r3 - r5] + r9] - r2);     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = r5 + 1;     // Catch: Throwable -> L37
        goto L13
    L15:
        String r18 = new String(r16);     // Catch: Throwable -> L37
        monitor-exit(r0);     // Catch: Throwable -> L37
        r10[0] = r18;
        return;
    L20:
        if (AFKeystoreWrapper == false) goto L29;
        int r19 = r12.length;     // Catch: Throwable -> L37
        AFg1mSDK.AFInAppEventType = r19;     // Catch: Throwable -> L37
        char[] r20 = new char[r19];     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = 0;     // Catch: Throwable -> L37
    L23:
        if (AFg1mSDK.valueOf >= AFg1mSDK.AFInAppEventType) goto L25;
        int r21 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        int r4 = AFg1mSDK.AFInAppEventType - 1;     // Catch: Throwable -> L37
        int r22 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        r20[r21] = (char) (r1[r12[r4 - r22] - r9] - r2);     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = r22 + 1;     // Catch: Throwable -> L37
        goto L23
    L25:
        String r23 = new String(r20);     // Catch: Throwable -> L37
        monitor-exit(r0);     // Catch: Throwable -> L37
        r10[0] = r23;
        return;
    L29:
        int r24 = r8.length;     // Catch: Throwable -> L37
        AFg1mSDK.AFInAppEventType = r24;     // Catch: Throwable -> L37
        char[] r25 = new char[r24];     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = 0;     // Catch: Throwable -> L37
    L31:
        if (AFg1mSDK.valueOf >= AFg1mSDK.AFInAppEventType) goto L33;
        int r26 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        int r27 = AFg1mSDK.AFInAppEventType - 1;     // Catch: Throwable -> L37
        int r28 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        r25[r26] = (char) (r1[r8[r27 - r28] - r9] - r2);     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = r28 + 1;     // Catch: Throwable -> L37
        goto L31
    L33:
        String r29 = new String(r25);     // Catch: Throwable -> L37
        monitor-exit(r0);     // Catch: Throwable -> L37
        r10[0] = r29;
        return;
    L37:
        th = move-exception;
        throw th;
    }

    private static String AFKeystoreWrapper(Context r13, StringBuilder r14) {
        StringBuilder r0 = new StringBuilder();
        String r1 = r13.getPackageName();
        String r2 = AFInAppEventParameterName(r1);
        Object[] r6 = new Object[1];
        AFInAppEventType("\u0091", null, null, 127 - View.resolveSizeAndState(0, 0, 0), r6);
        r14.append(((String) r6[0]).intern());
        r0.append(r2);
        if (AFInAppEventParameterName(r13) != null) goto L5;
        char r3 = '!';
    L7:
        if (r3 == '!') goto L9;
        Object[] r4 = new Object[1];
        AFInAppEventType("\u0091", null, null, 126 - TextUtils.indexOf("", '0'), r4);
        r14.append(((String) r4[0]).intern());
        r0.append(r1);
        int r5 = afRDLog + 15;
        afErrorLog = r5 % TJ.FLAG_FORCESSE3;
        int r7 = r5 % 2;
    L18:
        String r15 = values(r13);
        if (r15 != null) goto L21;
        char r8 = 'J';
    L22:
        if (r8 == 'J') goto L24;
        Object[] r9 = new Object[1];
        AFInAppEventType("\u0091", null, null, 127 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), r9);
        r14.append(((String) r9[0]).intern());
        r0.append(r15);
    L25:
        r0.append(Boolean.TRUE.toString());
        return r0.toString();
    L24:
        Object[] r10 = new Object[1];
        valueOf("\udb9b\udbab⌈嫲凞", ViewConfiguration.getScrollDefaultDelay() >> 16, r10);
        r14.append(((String) r10[0]).intern());
        r0.append(r1);
        goto L25
    L21:
        r8 = '+';
        goto L22
    L9:
        int r11 = afRDLog + 9;
        afErrorLog = r11 % TJ.FLAG_FORCESSE3;
        if ((r11 % 2) != 0) goto L12;
        char r12 = 23;
    L13:
        long r16 = ViewConfiguration.getZoomControlsTimeout();
        if (r12 == 0) goto L16;
        Object[] r17 = new Object[1];
        valueOf("\udb9b\udbab⌈嫲凞", 1 % (r16 > 1 ? 1 : (r16 == 1 ? 0 : -1)), r17);
        Object r18 = r17[0];
    L17:
        r14.append(((String) r18).intern());
        r0.append(r1);
        goto L18
    L16:
        Object[] r19 = new Object[1];
        valueOf("\udb9b\udbab⌈嫲凞", 1 - (r16 > 0 ? 1 : (r16 == 0 ? 0 : -1)), r19);
        r18 = r19[0];
        goto L17
    L12:
        r12 = 0;
        goto L13
    L5:
        r3 = ' ';
        goto L7
    }

    private static String AFKeystoreWrapper(String r2) {
        int r0 = afErrorLog + 67;
        afRDLog = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        String r3 = AFb1wSDK.AFInAppEventParameterName(AFb1wSDK.AFKeystoreWrapper(r2));
        int r4 = afErrorLog + 9;
        afRDLog = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return r3;
    }

    private static String AFKeystoreWrapper(String r1, String r2, int r3) {
        StringBuilder r0 = new StringBuilder(r1);
        r0.setCharAt(r3, AFInAppEventType(r2).charAt(0));
        String r4 = r0.toString();
        int r5 = afErrorLog + 25;
        afRDLog = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
        return r4;
    }

    static void AFKeystoreWrapper() {
        AFKeystoreWrapper = true;
        AFInAppEventParameterName = new char[]{365, 378, 368, 382, 379, 373, 314, 384, 369, 376, 380, 372, 389, 352, 345, 371, 317, 383, 335, 300, 313, 370, 385, 333, 367, 375, 353, 360, 310, 315, 308, 309, 377, 337, 388, 348, 338};
        valueOf = true;
        AFInAppEventType = 268;
        values = 3083629539937818510L;
    }

    private static void valueOf(String r8, int r9, Object[] r10) {
        if (r8 == null) goto L4;
        Object r11 = r8.toCharArray();
    L4:
        char[] r12 = (char[]) r11;
        Object r0 = AFg1tSDK.valueOf;
        monitor-enter(r0);
        char[] r13 = AFg1tSDK.valueOf(values, r12, r9);     // Catch: Throwable -> L14
        AFg1tSDK.AFInAppEventType = 4;     // Catch: Throwable -> L14
    L7:
        int r1 = AFg1tSDK.AFInAppEventType;     // Catch: Throwable -> L14
        if (r1 >= r13.length) goto L10;
        AFg1tSDK.AFKeystoreWrapper = r1 - 4;     // Catch: Throwable -> L14
        int r2 = AFg1tSDK.AFInAppEventType;     // Catch: Throwable -> L14
        r13[r2] = (char) (((long) (r13[r2] ^ r13[r2 % 4])) ^ (((long) AFg1tSDK.AFKeystoreWrapper) * values));     // Catch: Throwable -> L14
        AFg1tSDK.AFInAppEventType++;     // Catch: Throwable -> L14
        goto L7
    L10:
        String r3 = new String(r13, 4, r13.length - 4);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        r10[0] = r3;
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private static boolean valueOf(String r5) {
        int r0 = afErrorLog + 5;
        afRDLog = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        boolean r2 = false;
        Class.forName(r5);     // Catch: ClassNotFoundException -> L12
        int r6 = afRDLog + 113;
        afErrorLog = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) != 0) goto L7;
        r2 = true;
    L7:
        if (r2 == true) goto L15;
        return true;
    L15:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L12:
        e = move-exception;
        Object[] r3 = new Object[1];
        AFInAppEventType("\u0083\u0082\u0097\u0085\u0096\u0094\u0088\u0085\u0082\u0094\u0095\u0094\u0092\u0092\u0081\u008a\u0093\u0092\u0086", null, null, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 127, r3);
        AFLogger.afErrorLogForExcManagerOnly(((String) r3[0]).intern(), e);
        return false;
    }

    private static String values(Context r9) {
        int r0 = afRDLog + 9;
        afErrorLog = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = 'L';
    L6:
        boolean r3 = false;
        if (r1 == 'L') goto L12;
        PackageInfo r10 = r9.getPackageManager().getPackageInfo(r9.getPackageName(), 0);     // Catch: PackageManager.NameNotFoundException -> L10
    L9:
        String r11 = r10.packageName;     // Catch: PackageManager.NameNotFoundException -> L10
        int r2 = afErrorLog;
        int r4 = r2 + 65;
        afRDLog = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        int r6 = r2 + 13;
        afRDLog = r6 % TJ.FLAG_FORCESSE3;
        if ((r6 % 2) == 0) goto L17;
        r3 = true;
    L17:
        if (r3 == true) goto L26;
        return r11;
    L26:
        throw null;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L12:
        r10 = r9.getPackageManager().getPackageInfo(r9.getPackageName(), 0);     // Catch: PackageManager.NameNotFoundException -> L10
    L10:
        e = move-exception;
        int r8 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 126;
        Object[] r7 = new Object[1];
        AFInAppEventType("\u0083\u0082\u0097\u0085\u0096\u0094\u0088\u0085\u0082\u0094\u0088\u0092\u0089\u0096\u0086\u0082\u0081\u008f¡\u0085\u0084¥\u0089\u0090\u0081\u009a\u0099\u0081¤", null, null, r8, r7);
        AFLogger.afErrorLogForExcManagerOnly(((String) r7[0]).intern(), e);
        return null;
    L5:
        r1 = '>';
        goto L6
    }
}
