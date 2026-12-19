package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c0 {

    @NotNull
    public static final a c = null;
    private static final String d = null;

    @NotNull
    private final String a;

    @NotNull
    private final SharedPreferences b;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final Date b(Bundle r5, String r6) {
            if (r5 != null) goto L5;
            return null;
        L5:
            long r7 = r5.getLong(r6, Long.MIN_VALUE);
            if (r7 != Long.MIN_VALUE) goto L9;
            return null;
        L9:
            return new Date(r7);
        }

        @JvmStatic
        @Nullable
        public final String a(@NotNull Bundle r2) {
            Intrinsics.checkNotNullParameter(r2, "bundle");
            return r2.getString("com.facebook.TokenCachingStrategy.ApplicationId");
        }

        @JvmStatic
        @Nullable
        public final Date c(@NotNull Bundle r2) {
            Intrinsics.checkNotNullParameter(r2, "bundle");
            return b(r2, "com.facebook.TokenCachingStrategy.ExpirationDate");
        }

        @JvmStatic
        @Nullable
        public final Date d(@NotNull Bundle r2) {
            Intrinsics.checkNotNullParameter(r2, "bundle");
            return b(r2, "com.facebook.TokenCachingStrategy.LastRefreshDate");
        }

        @JvmStatic
        @Nullable
        public final AccessTokenSource e(@NotNull Bundle r3) {
            Intrinsics.checkNotNullParameter(r3, "bundle");
            if (r3.containsKey("com.facebook.TokenCachingStrategy.AccessTokenSource") == false) goto L6;
            return (AccessTokenSource) r3.getSerializable("com.facebook.TokenCachingStrategy.AccessTokenSource");
        L6:
            if (r3.getBoolean("com.facebook.TokenCachingStrategy.IsSSO") == false) goto L9;
            return AccessTokenSource.FACEBOOK_APPLICATION_WEB;
        L9:
            return AccessTokenSource.WEB_VIEW;
        }

        @JvmStatic
        @Nullable
        public final String f(@NotNull Bundle r2) {
            Intrinsics.checkNotNullParameter(r2, "bundle");
            return r2.getString("com.facebook.TokenCachingStrategy.Token");
        }

        @JvmStatic
        public final boolean g(@Nullable Bundle r8) {
            if (r8 != null) goto L5;
            return false;
        L5:
            String r1 = r8.getString("com.facebook.TokenCachingStrategy.Token");
            if (r1 != null) goto L8;
            return false;
        L8:
            if (r1.length() != 0) goto L10;
            boolean r2 = true;
        L11:
            if (r2 == false) goto L14;
            return false;
        L14:
            if (r8.getLong("com.facebook.TokenCachingStrategy.ExpirationDate", 0) == 0) goto L18;
            return true;
        L18:
            return false;
        L10:
            r2 = false;
            goto L11
        }
    }

    static {
        c = new a(null);
        d = c0.class.getSimpleName();
    }

    @JvmOverloads
    public c0(@NotNull Context r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        if (r4 != null) goto L5;
    L9:
        r4 = "com.facebook.SharedPreferencesTokenCachingStrategy.DEFAULT_KEY";
    L10:
        this.a = r4;
        Context r1 = r3.getApplicationContext();
        if (r1 == null) goto L14;
        r3 = r1;
    L14:
        SharedPreferences r5 = r3.getSharedPreferences(r4, 0);
        Intrinsics.checkNotNullExpressionValue(r5, "context.getSharedPreferences(this.cacheKey, Context.MODE_PRIVATE)");
        this.b = r5;
        return;
    L5:
        if (r4.length() != 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == false) goto L10;
    L7:
        r2 = false;
        goto L8
    }

    public /* synthetic */ c0(Context r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final void b(String r10, Bundle r11) throws JSONException {
        String r0 = this.b.getString(r10, "{}");
        if (r0 == null) goto L158;
        JSONObject r1 = new JSONObject(r0);
        String r2 = r1.getString("valueType");
        if (r2 == null) goto L172;
        int r4 = 0;
        switch(r2.hashCode()) {
            case -1573317553: goto L140;
            case -1383386164: goto L130;
            case -1374008726: goto L120;
            case -1361632968: goto L105;
            case -1325958191: goto L101;
            case -1097129250: goto L91;
            case -891985903: goto L87;
            case -766441794: goto L77;
            case 104431: goto L73;
            case 3029738: goto L69;
            case 3039496: goto L65;
            case 3052374: goto L57;
            case 3118337: goto L52;
            case 3327612: goto L48;
            case 97526364: goto L44;
            case 100361105: goto L34;
            case 109413500: goto L30;
            case 1359468275: goto L20;
            case 2067161310: goto L10;
            default: goto L192;
        };
    L192:
        return;
    L10:
        if (r2.equals("short[]") == false) goto L193;
        JSONArray r3 = r1.getJSONArray("value");
        int r5 = r3.length();
        short[] r6 = new short[r5];
        int r7 = r5 - 1;
        if (r7 < 0) goto L18;
    L14:
        int r8 = r4 + 1;
        r6[r4] = (short) r3.getInt(r4);
        if (r8 > r7) goto L18;
        r4 = r8;
    L18:
        r11.putShortArray(r10, r6);
        return;
    L193:
        return;
    L20:
        if (r2.equals("double[]") == false) goto L194;
        JSONArray r9 = r1.getJSONArray("value");
        int r12 = r9.length();
        double[] r13 = new double[r12];
        int r14 = r12 - 1;
        if (r14 < 0) goto L28;
    L24:
        int r15 = r4 + 1;
        r13[r4] = r9.getDouble(r4);
        if (r15 > r14) goto L28;
        r4 = r15;
    L28:
        r11.putDoubleArray(r10, r13);
        return;
    L194:
        return;
    L30:
        if (r2.equals("short") == false) goto L195;
        r11.putShort(r10, (short) r1.getInt("value"));
        return;
    L195:
        return;
    L34:
        if (r2.equals("int[]") == false) goto L196;
        JSONArray r16 = r1.getJSONArray("value");
        int r17 = r16.length();
        int[] r18 = new int[r17];
        int r19 = r17 - 1;
        if (r19 < 0) goto L42;
    L38:
        int r20 = r4 + 1;
        r18[r4] = r16.getInt(r4);
        if (r20 > r19) goto L42;
        r4 = r20;
    L42:
        r11.putIntArray(r10, r18);
        return;
    L196:
        return;
    L44:
        if (r2.equals("float") == false) goto L197;
        r11.putFloat(r10, (float) r1.getDouble("value"));
        return;
    L197:
        return;
    L48:
        if (r2.equals("long") == false) goto L198;
        r11.putLong(r10, r1.getLong("value"));
        return;
    L198:
        return;
    L52:
        if (r2.equals("enum") == false) goto L199;
        r11.putSerializable(r10, Enum.valueOf(Class.forName(r1.getString("enumType")), r1.getString("value")));     // Catch: Throwable -> L159
        return;
    L213:
        return;
    L199:
        return;
    L57:
        if (r2.equals("char") == false) goto L201;
        String r21 = r1.getString("value");
        if (r21 != null) goto L62;
        return;
    L62:
        if (r21.length() != 1) goto L180;
        r11.putChar(r10, r21.charAt(0));
        return;
    L180:
        return;
    L201:
        return;
    L65:
        if (r2.equals("byte") == false) goto L202;
        r11.putByte(r10, (byte) r1.getInt("value"));
        return;
    L202:
        return;
    L69:
        if (r2.equals("bool") == false) goto L203;
        r11.putBoolean(r10, r1.getBoolean("value"));
        return;
    L203:
        return;
    L73:
        if (r2.equals("int") == false) goto L204;
        r11.putInt(r10, r1.getInt("value"));
        return;
    L204:
        return;
    L77:
        if (r2.equals("float[]") == false) goto L205;
        JSONArray r22 = r1.getJSONArray("value");
        int r23 = r22.length();
        float[] r24 = new float[r23];
        int r25 = r23 - 1;
        if (r25 < 0) goto L85;
    L81:
        int r26 = r4 + 1;
        r24[r4] = (float) r22.getDouble(r4);
        if (r26 > r25) goto L85;
        r4 = r26;
    L85:
        r11.putFloatArray(r10, r24);
        return;
    L205:
        return;
    L87:
        if (r2.equals("string") == false) goto L206;
        r11.putString(r10, r1.getString("value"));
        return;
    L206:
        return;
    L91:
        if (r2.equals("long[]") == false) goto L207;
        JSONArray r27 = r1.getJSONArray("value");
        int r28 = r27.length();
        long[] r29 = new long[r28];
        int r30 = r28 - 1;
        if (r30 < 0) goto L99;
    L95:
        int r31 = r4 + 1;
        r29[r4] = r27.getLong(r4);
        if (r31 > r30) goto L99;
        r4 = r31;
    L99:
        r11.putLongArray(r10, r29);
        return;
    L207:
        return;
    L101:
        if (r2.equals("double") == false) goto L208;
        r11.putDouble(r10, r1.getDouble("value"));
        return;
    L208:
        return;
    L105:
        if (r2.equals("char[]") == false) goto L209;
        JSONArray r32 = r1.getJSONArray("value");
        int r33 = r32.length();
        char[] r34 = new char[r33];
        int r35 = r33 - 1;
        if (r35 < 0) goto L118;
        int r36 = 0;
    L110:
        int r37 = r36 + 1;
        String r38 = r32.getString(r36);
        if (r38 != null) goto L113;
    L115:
        if (r37 > r35) goto L118;
        r36 = r37;
        goto L110
    L113:
        if (r38.length() != 1) goto L115;
        r34[r36] = r38.charAt(0);
    L118:
        r11.putCharArray(r10, r34);
        return;
    L209:
        return;
    L120:
        if (r2.equals("byte[]") == false) goto L210;
        JSONArray r39 = r1.getJSONArray("value");
        int r40 = r39.length();
        byte[] r41 = new byte[r40];
        int r42 = r40 - 1;
        if (r42 < 0) goto L128;
    L124:
        int r43 = r4 + 1;
        r41[r4] = (byte) r39.getInt(r4);
        if (r43 > r42) goto L128;
        r4 = r43;
    L128:
        r11.putByteArray(r10, r41);
        return;
    L210:
        return;
    L130:
        if (r2.equals("bool[]") == false) goto L211;
        JSONArray r44 = r1.getJSONArray("value");
        int r45 = r44.length();
        boolean[] r46 = new boolean[r45];
        int r47 = r45 - 1;
        if (r47 < 0) goto L138;
    L134:
        int r48 = r4 + 1;
        r46[r4] = r44.getBoolean(r4);
        if (r48 > r47) goto L138;
        r4 = r48;
    L138:
        r11.putBooleanArray(r10, r46);
        return;
    L211:
        return;
    L140:
        if (r2.equals("stringList") == false) goto L212;
        JSONArray r49 = r1.getJSONArray("value");
        int r50 = r49.length();
        ArrayList<String> r51 = new ArrayList(r50);
        if (r50 <= 0) goto L155;
    L144:
        int r52 = r4 + 1;
        Object r53 = r49.get(r4);
        if (r53 != JSONObject.NULL) goto L147;
        String r54 = null;
    L149:
        r51.add(r4, r54);
        if (r52 >= r50) goto L155;
        r4 = r52;
        goto L144
    L147:
        if (r53 == null) goto L154;
        r54 = (String) r53;
        goto L149
    L154:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    L155:
        r11.putStringArrayList(r10, r51);
        return;
    L212:
        return;
    L172:
        return;
    L158:
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final void a() {
        this.b.edit().clear().apply();
    }

    @Nullable
    public final Bundle c() {
        Bundle r0 = new Bundle();
        Iterator<String> r1 = this.b.getAll().keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L15;
        String r2 = r1.next();
        Intrinsics.checkNotNullExpressionValue(r2, "key");     // Catch: JSONException -> L8
        b(r2, r0);     // Catch: JSONException -> L8
    L8:
        e = move-exception;
        com.facebook.internal.n0.a r3 = com.facebook.internal.n0.e;
        LoggingBehavior r4 = LoggingBehavior.CACHE;
        String r5 = d;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r3.a(r4, 5, r5, "Error reading cached value for key: '" + r2 + "' -- " + e);
        return null;
    L15:
        return r0;
    }
}
