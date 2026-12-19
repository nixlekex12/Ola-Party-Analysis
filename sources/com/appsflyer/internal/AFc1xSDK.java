package com.appsflyer.internal;

import android.util.Base64;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class AFc1xSDK {

    @NotNull
    public static final AFa1xSDK AFa1xSDK = null;

    @NotNull
    public final String AFInAppEventParameterName;
    public int AFInAppEventType;

    @NotNull
    public final String AFKeystoreWrapper;

    @NotNull
    public final String values;

    @Metadata
    public static final class AFa1xSDK {
        private AFa1xSDK() {
        }

        public /* synthetic */ AFa1xSDK(DefaultConstructorMarker r1) {
            this();
        }

        private static String AFInAppEventParameterName(String r2, String r3) {
            String r4 = r2.substring(r3.length());
            Intrinsics.checkNotNullExpressionValue(r4, "");
            String r5 = kotlin.text.h.f1(r4).toString();
            Intrinsics.checkNotNullParameter(r5, "");
            Charset r0 = kotlin.text.b.b;
            byte[] r6 = r5.getBytes(r0);
            Intrinsics.checkNotNullExpressionValue(r6, "");
            Intrinsics.checkNotNullParameter(r6, "");
            byte[] r7 = Base64.decode(r6, 2);
            Intrinsics.checkNotNullExpressionValue(r7, "");
            return new String(r7, r0);
        }

        @Nullable
        public static AFc1xSDK AFInAppEventType(@NotNull String r11) {
            Intrinsics.checkNotNullParameter(r11, "");
            List r12 = kotlin.text.h.J0(r11, new String[]{"\n"}, false, 0, 6, null);
            if (r12.size() == 4) goto L5;
            return null;
        L5:
            Iterator r13 = r12.iterator();
            String r1 = null;
            String r3 = null;
            String r4 = null;
            Integer r5 = null;
        L7:
            if (r13.hasNext() == false) goto L21;
            String r6 = (String) r13.next();
            if (kotlin.text.h.P(r6, "label=", false, 2, null) == true) goto L10;
            if (kotlin.text.h.P(r6, "hashName=", false, 2, null) == true) goto L13;
            if (kotlin.text.h.P(r6, "stackTrace=", false, 2, null) == true) goto L16;
            if (kotlin.text.h.P(r6, "c=", false, 2, null) == false) goto L21;
            String r7 = r6.substring(2);
            Intrinsics.checkNotNullExpressionValue(r7, "");
            r5 = Integer.valueOf(Integer.parseInt(kotlin.text.h.f1(r7).toString()));
            goto L7
        L16:
            r4 = AFInAppEventParameterName(r6, "stackTrace=");
            goto L7
        L13:
            r3 = AFInAppEventParameterName(r6, "hashName=");
            goto L7
        L10:
            r1 = AFInAppEventParameterName(r6, "label=");
        L21:
            if (AFKeystoreWrapper(r5, new String[]{r1, r3, r4}) == false) goto L23;
            return null;
        L23:
            Intrinsics.e(r1);
            Intrinsics.e(r3);
            Intrinsics.e(r4);
            Intrinsics.e(r5);
            return new AFc1xSDK(r1, r3, r4, r5.intValue());
        }

        private static boolean AFKeystoreWrapper(Integer r4, String... r5) {
            if (r4 != null) goto L5;
            boolean r6 = true;
        L6:
            int r2 = r5.length;
            int r3 = 0;
        L8:
            if (r3 >= 3) goto L22;
            String r7 = r5[r3];
            if (r6 == true) goto L20;
            if (r7 != null) goto L13;
        L16:
            boolean r8 = true;
        L17:
            if (r8 == true) goto L20;
            r6 = false;
        L21:
            r3 = r3 + 1;
            goto L8
        L13:
            if (r7.length() == 0) goto L16;
            r8 = false;
        L20:
            r6 = true;
            goto L21
        L22:
            return r6;
        L5:
            r6 = false;
            goto L6
        }
    }

    static {
        AFa1xSDK = new AFa1xSDK(null);
    }

    public AFc1xSDK(@NotNull String r2, @NotNull String r3, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "");
        Intrinsics.checkNotNullParameter(r3, "");
        Intrinsics.checkNotNullParameter(r4, "");
        this.AFInAppEventParameterName = r2;
        this.AFKeystoreWrapper = r3;
        this.values = r4;
        this.AFInAppEventType = r5;
    }

    public /* synthetic */ AFc1xSDK(String r1, String r2, String r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = 1;
    L5:
        this(r1, r2, r3, r4);
    }

    @NotNull
    public final JSONObject AFInAppEventType() {
        JSONObject r0 = new JSONObject();
        r0.put("label", this.AFInAppEventParameterName);
        r0.put("hash_name", this.AFKeystoreWrapper);
        r0.put("st", this.values);
        r0.put("c", String.valueOf(this.AFInAppEventType));
        return r0;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AFc1xSDK) == true) goto L8;
        return false;
    L8:
        AFc1xSDK r6 = (AFc1xSDK) r5;
        if (Intrinsics.c(this.AFInAppEventParameterName, r6.AFInAppEventParameterName) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.AFKeystoreWrapper, r6.AFKeystoreWrapper) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.values, r6.values) == true) goto L18;
        return false;
    L18:
        if (this.AFInAppEventType == r6.AFInAppEventType) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        return (((((this.AFInAppEventParameterName.hashCode() * 31) + this.AFKeystoreWrapper.hashCode()) * 31) + this.values.hashCode()) * 31) + this.AFInAppEventType;
    }

    @NotNull
    public final String toString() {
        StringBuilder r0 = new StringBuilder("AFc1xSDK(AFInAppEventType=");
        r0.append(this.AFInAppEventParameterName);
        r0.append(", AFInAppEventParameterName=");
        r0.append(this.AFKeystoreWrapper);
        r0.append(", valueOf=");
        r0.append(this.values);
        r0.append(", values=");
        r0.append(this.AFInAppEventType);
        r0.append(')');
        return r0.toString();
    }
}
