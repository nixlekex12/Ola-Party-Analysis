package com.hiyo.grace;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class e0 {

    @NotNull
    public static final e0 a = null;

    @NotNull
    private static final char[] b = null;

    static {
        a = new e0();
        b = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    private e0() {
    }

    public final int a(int r4) {
        if (r4 > (-100)) goto L6;
        return 0;
    L6:
        if (r4 < (-55)) goto L9;
        return 4;
    L9:
        return (int) (((r4 - (-100)) * 4.0f) / 45.0f);
    }

    @NotNull
    public final String b(@NotNull String r15, int r16, int r17, @NotNull String r18, boolean r19, boolean r20, boolean r21, boolean r22, @Nullable com.hiyo.grace.bridge.a r23) {
        Intrinsics.checkNotNullParameter(r15, "input");
        Intrinsics.checkNotNullParameter(r18, "encodeSet");
        int r3 = r16;
    L3:
        if (r3 >= r17) goto L29;
        int r0 = r15.codePointAt(r3);
        if (r0 < 32) goto L27;
        if (r0 == 127) goto L27;
        if (r0 < 128) goto L12;
        if (r22 == true) goto L27;
    L12:
        if (kotlin.text.h.g0(r18, (char) r0, 0, false, 6, null) != (-1)) goto L27;
        if (r0 != 37) goto L22;
        if (r19 == false) goto L27;
        if (r20 == false) goto L22;
        if (o(r15, r3, r17) == false) goto L27;
    L22:
        if (r0 != 43) goto L25;
        if (r21 == true) goto L27;
    L25:
        r3 = r3 + Character.charCount(r0);
    L27:
        Buffer r13 = new Buffer();
        r13.writeUtf8(r15, r16, r3);
        d(r13, r15, r3, r17, r18, r19, r20, r21, r22, r23);
        return r13.readUtf8();
    L29:
        String r1 = r15.substring(r16, r17);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String…ing(startIndex, endIndex)");
        return r1;
    }

    @NotNull
    public final String c(@NotNull String r12, @NotNull String r13, boolean r14, boolean r15, boolean r16, boolean r17, @Nullable com.hiyo.grace.bridge.a r18) {
        Intrinsics.checkNotNullParameter(r12, "input");
        Intrinsics.checkNotNullParameter(r13, "encodeSet");
        return b(r12, 0, r12.length(), r13, r14, r15, r16, r17, r18);
    }

    public final void d(@NotNull Buffer r16, @NotNull String r17, int r18, int r19, @NotNull String r20, boolean r21, boolean r22, boolean r23, boolean r24, @Nullable com.hiyo.grace.bridge.a r25) {
        Intrinsics.checkNotNullParameter(r16, "out");
        Intrinsics.checkNotNullParameter(r17, "input");
        Intrinsics.checkNotNullParameter(r20, "encodeSet");
        Buffer r12 = null;
        int r4 = r18;
    L3:
        if (r4 >= r19) goto L54;
        int r13 = r17.codePointAt(r4);
        if (r21 == false) goto L14;
        if (r13 == 9) goto L52;
        if (r13 == 10) goto L52;
        if (r13 != 13) goto L14;
    L52:
        r4 = r4 + Character.charCount(r13);
    L14:
        if (r13 != 43) goto L21;
        if (r23 == false) goto L21;
        if (r21 == false) goto L18;
        String r5 = "+";
    L19:
        r16.writeUtf8(r5);
        goto L52
    L18:
        r5 = "%2B";
    L21:
        if (r13 < 32) goto L38;
        if (r13 == 127) goto L38;
        if (r13 < 128) goto L28;
        if (r24 == true) goto L38;
    L28:
        if (kotlin.text.h.g0(r20, (char) r13, 0, false, 6, null) != (-1)) goto L38;
        if (r13 != 37) goto L36;
        if (r21 == false) goto L38;
        if (r22 == false) goto L36;
        if (o(r17, r4, r19) == false) goto L38;
    L36:
        r16.writeUtf8CodePoint(r13);
    L38:
        if (r12 != null) goto L40;
        r12 = new Buffer();
    L40:
        if (r25 != null) goto L42;
    L45:
        r12.writeUtf8CodePoint(r13);
    L47:
        if (r12.exhausted() == true) goto L52;
        int r6 = 0;
        r6 = r12.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L51:
        r16.writeByte(37);
        char[] r7 = b;
        r16.writeByte(r7[(r6 >> 4) & 15]);
        r16.writeByte(r7[r6 & 15]);
        goto L47
    L42:
        if (Intrinsics.c(r25, com.hiyo.grace.bridge.b.e()) == true) goto L45;
        r12.writeString(r17, r4, Character.charCount(r13) + r4, r25.b());
        goto L47
    }

    public final boolean e(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Object r3 = r2.getSystemService("connectivity");
        if ((r3 instanceof ConnectivityManager) == false) goto L5;
        ConnectivityManager r4 = (ConnectivityManager) r3;
    L6:
        if (r4 == null) goto L11;
        NetworkInfo r5 = r4.getActiveNetworkInfo();
        if (r5 != null) goto L10;
        return false;
    L10:
        return r5.isRoaming();
    L11:
        return false;
    L5:
        r4 = null;
        goto L6
    }

    public final int f(char r3) {
        if (Intrinsics.h(r3, 48) < 0) goto L9;
        if (Intrinsics.h(r3, 57) > 0) goto L9;
        return r3 - '0';
    L9:
        if (Intrinsics.h(r3, 97) < 0) goto L15;
        if (Intrinsics.h(r3, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY) > 0) goto L15;
        return (r3 - 'a') + 10;
    L15:
        if (Intrinsics.h(r3, 65) >= 0) goto L17;
    L19:
        return -1;
    L17:
        if (Intrinsics.h(r3, 70) > 0) goto L19;
        return (r3 - 'A') + 10;
    }

    @Nullable
    public final String g() {
        Enumeration<NetworkInterface> r0 = NetworkInterface.getNetworkInterfaces();     // Catch: Exception -> L19
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.hasMoreElements() == false) goto L32;
        NetworkInterface r1 = r0.nextElement();     // Catch: Exception -> L19
        Intrinsics.f(r1, "null cannot be cast to non-null type java.net.NetworkInterface");     // Catch: Exception -> L19
        Enumeration<InetAddress> r2 = r1.getInetAddresses();     // Catch: Exception -> L19
        Intrinsics.checkNotNullExpressionValue(r2, "localEnumeration.nextEle…           .inetAddresses");     // Catch: Exception -> L19
    L8:
        if (r2.hasMoreElements() == false) goto L5;
        InetAddress r3 = r2.nextElement();     // Catch: Exception -> L19
        Intrinsics.f(r3, "null cannot be cast to non-null type java.net.InetAddress");     // Catch: Exception -> L19
        InetAddress r4 = r3;     // Catch: Exception -> L19
        if (r4.isLoopbackAddress() == true) goto L8;
        if ((r4 instanceof Inet4Address) == false) goto L8;
        if (r4.isLinkLocalAddress() == true) goto L8;
        return r4.getHostAddress();
    L32:
        return null;
    L31:
        return null;
    }

    @Nullable
    public final Type h(@NotNull Class<?> r4) {
        Intrinsics.checkNotNullParameter(r4, "clz");
        Type[] r0 = r4.getGenericInterfaces();
        if (r0.getClass().isAssignableFrom(ParameterizedType[].class) == false) goto L9;
        Intrinsics.checkNotNullExpressionValue(r0, "genericInterfaces");
        if (r0.length <= 0) goto L9;
        Type r1 = r0[0];
        Intrinsics.f(r1, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        return ((ParameterizedType) r1).getActualTypeArguments()[0];
    L9:
        return j(r4);
    }

    @NotNull
    public final Class<?> i(@NotNull Type r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        Objects.requireNonNull(r4);
        if ((r4 instanceof Class) == false) goto L7;
        return (Class) r4;
    L7:
        if ((r4 instanceof ParameterizedType) == false) goto L15;
        Type r5 = ((ParameterizedType) r4).getRawType();
        if ((r5 instanceof Class) == false) goto L13;
        return (Class) r5;
    L13:
        throw new IllegalArgumentException("Failed requirement.".toString());
    L15:
        if ((r4 instanceof GenericArrayType) == false) goto L19;
        Type r6 = ((GenericArrayType) r4).getGenericComponentType();
        Intrinsics.checkNotNullExpressionValue(r6, "componentType");
        return Array.newInstance(i(r6), 0).getClass();
    L19:
        if ((r4 instanceof TypeVariable) == false) goto L23;
        return Object.class;
    L23:
        if ((r4 instanceof WildcardType) == false) goto L27;
        Type r7 = ((WildcardType) r4).getUpperBounds()[0];
        Intrinsics.checkNotNullExpressionValue(r7, "type.upperBounds[0]");
        return i(r7);
    L27:
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + r4 + "> is of type " + r4.getClass().getName());
    }

    @Nullable
    public final Type j(@NotNull Class<?> r3) {
        Intrinsics.checkNotNullParameter(r3, "clz");
        Type r4 = r3.getGenericSuperclass();     // Catch: Exception -> L8
        Type[] r1 = new Type[0];     // Catch: Exception -> L8
        if (r4 == null) goto L6;
        r1 = ((ParameterizedType) r4).getActualTypeArguments();     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r1, "type as ParameterizedType).actualTypeArguments");     // Catch: Exception -> L8
    L6:
        return r1[0];
    L8:
        return null;
    }

    public final int k(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Object r3 = r2.getApplicationContext().getSystemService("wifi");     // Catch: Exception -> L12
        if ((r3 instanceof WifiManager) == false) goto L6;
        WifiManager r4 = (WifiManager) r3;     // Catch: Exception -> L12
    L7:
        if (r4 == null) goto L10;
        return r4.getConnectionInfo().getRssi();
    L10:
        return 0;
    L6:
        r4 = null;
    L15:
        return 0;
    }

    @Nullable
    public final List<InetAddress> l(@Nullable List<String> r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        List r6 = kotlin.collections.r.U0(r5);
        ArrayList r1 = new ArrayList();
        Iterator r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L19;
        String r2 = (String) r7.next();
        if (r2.length() != 0) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L20;
    L13:
        InetAddress r4 = null;
    L17:
        if (r4 == null) goto L7;
        r1.add(r4);
        goto L7
    L20:
        r4 = InetAddress.getByName(r2);     // Catch: Exception -> L16
    L11:
        r3 = false;
        goto L12
    L19:
        return r1;
    }

    public final boolean m(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Object r4 = r3.getSystemService("connectivity");
        if (r4 == null) goto L10;
        NetworkInfo r5 = ((ConnectivityManager) r4).getActiveNetworkInfo();
        if (r5 != null) goto L7;
        return false;
    L7:
        if (r5.getType() != 17) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @Nullable
    public final List<InetAddress> n(@Nullable String r5) throws UnknownHostException {
        if (r5 == null) goto L9;
        InetAddress[] r0 = InetAddress.getAllByName(r5);     // Catch: NullPointerException -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "getAllByName(hostname)");     // Catch: NullPointerException -> L5
        return kotlin.collections.r.p(Arrays.copyOf(r0, r0.length));
    L5:
        e = move-exception;
        UnknownHostException r1 = new UnknownHostException("Broken system behaviour for dns lookup of " + r5);
        r1.initCause(e);
        throw r1;
    L9:
        throw new UnknownHostException("hostname == null");
    }

    public final boolean o(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "encoded");
        int r0 = r5 + 2;
        if (r0 < r6) goto L5;
    L11:
        return false;
    L5:
        if (r4.charAt(r5) != '%') goto L11;
        if (f(r4.charAt(r5 + 1)) == (-1)) goto L11;
        if (f(r4.charAt(r0)) == (-1)) goto L11;
        return true;
    }
}
