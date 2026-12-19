package com.appsflyer.internal;

import android.util.Base64;
import androidx.annotation.WorkerThread;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public interface AFc1uSDK {

    public static final class AFa1ySDK {
        public Boolean AFInAppEventType;
        public final Boolean AFKeystoreWrapper;
        public final String values;

        public AFa1ySDK() {
        }

        public AFa1ySDK(String r1, Boolean r2) {
            this.values = r1;
            this.AFKeystoreWrapper = r2;
        }

        public static int AFInAppEventParameterName(String r4) {
            Intrinsics.checkNotNullParameter(r4, "");
            MatchResult r5 = new Regex("(\\d+).?(\\d+)?.?(\\d+)?(-rc\\d+)?(_.*)?").matchEntire(r4);
            if (r5 == null) goto L29;
            MatchGroup r0 = r5.a().get(1);
            int r1 = 0;
            if (r0 == null) goto L11;
            String r2 = r0.a();
            if (r2 == null) goto L11;
            Integer r3 = kotlin.text.h.n(r2);
            if (r3 == null) goto L11;
            int r6 = r3.intValue();
        L12:
            int r7 = r6 * 1000000;
            MatchGroup r8 = r5.a().get(2);
            if (r8 == null) goto L19;
            String r9 = r8.a();
            if (r9 == null) goto L19;
            Integer r10 = kotlin.text.h.n(r9);
            if (r10 == null) goto L19;
            int r11 = r10.intValue();
        L20:
            int r12 = r7 + (r11 * 1000);
            MatchGroup r13 = r5.a().get(3);
            if (r13 == null) goto L28;
            String r14 = r13.a();
            if (r14 == null) goto L28;
            Integer r15 = kotlin.text.h.n(r14);
            if (r15 == null) goto L28;
            r1 = r15.intValue();
        L28:
            return r12 + r1;
        L19:
            r11 = 0;
        L11:
            r6 = 0;
            goto L12
        L29:
            return -1;
        }

        @NotNull
        public static String AFInAppEventType(String r8) {
            Intrinsics.checkNotNullParameter(r8, "");
            MessageDigest r1 = MessageDigest.getInstance("SHA-256");
            byte[] r9 = r8.getBytes(kotlin.text.b.b);
            Intrinsics.checkNotNullExpressionValue(r9, "");
            byte[] r10 = r1.digest(r9);
            Intrinsics.checkNotNullExpressionValue(r10, "");
            int r2 = r10.length;
            String r4 = "";
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L5;
            byte r5 = r10[r3];
            StringBuilder r6 = new StringBuilder();
            r6.append(r4);
            String r7 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(r5)}, 1));
            Intrinsics.checkNotNullExpressionValue(r7, "");
            r6.append(r7);
            r4 = r6.toString();
            r3 = r3 + 1;
            goto L3
        L5:
            return r4;
        }

        public static boolean AFInAppEventType(HttpURLConnection r1) {
            Intrinsics.checkNotNullParameter(r1, "");
            if ((r1.getResponseCode() / 100) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public static double AFKeystoreWrapper(String r2) throws ParseException {
            Intrinsics.checkNotNullParameter(r2, "");
            return Double.parseDouble(r2);
        L5:
            Number r3 = NumberFormat.getInstance(Locale.getDefault()).parse(r2);
            if (r3 == null) goto L10;
            return r3.doubleValue();
        L10:
            throw new ParseException("Failed parse String into number", 0);
        }

        @NotNull
        public static String values(String r2) {
            Intrinsics.checkNotNullParameter(r2, "");
            byte[] r3 = r2.getBytes(kotlin.text.b.b);
            Intrinsics.checkNotNullExpressionValue(r3, "");
            String r4 = Base64.encodeToString(r3, 2);
            Intrinsics.checkNotNullExpressionValue(r4, "");
            return r4;
        }

        @NotNull
        public static JSONArray values(List<AFc1xSDK> r2) {
            Intrinsics.checkNotNullParameter(r2, "");
            ArrayList r0 = new ArrayList(kotlin.collections.r.w(r2, 10));
            Iterator<T> r3 = r2.iterator();
        L4:
            if (r3.hasNext() == false) goto L7;
            r0.add(((AFc1xSDK) r3.next()).AFInAppEventType());
            goto L4
        L7:
            return new JSONArray(r0);
        }
    }

    @WorkerThread
    void AFInAppEventParameterName(@NotNull byte[] r1, @Nullable Map<String, String> r2, int r3);
}
