package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3418Kj {
    public static byte[] A00;
    public static String[] A01;
    public static final Package A02 = null;
    public static final String A03 = null;
    public static final String A04 = null;
    public static final String A05 = null;
    public static final Set<C3780Yn> A06 = null;
    public static final AtomicReference<InterfaceC3425Ks> A07 = null;
    public static final AtomicReference<InterfaceC3427Ku> A08 = null;

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 18);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A00 = new byte[]{-111, -92, -89, -79, -70, -62, -92, -89, -62, -78, -91, -83, -62, -84, -89, -62, -82, -88, -68, -68, -49, -46, -36, -27, -19, -35, -32, -41, -43, -41, -36, -49, -38, -19, -45, -26, -30, -32, -49, -31, 102, 121, 124, -122, -113, -105, -117, 121, -114, 125, 124, -105, -117, -116, 121, -116, 125, -105, 124, 121, -116, 121, -57, -43, -22, -39, -40, -108, -25, -24, -43, -24, -39, -108, -42, -23, -30, -40, -32, -39, -108, -35, -25, -108, -39, -31, -28, -24, -19, -107, -19, -17, 0, -21, 1, 0, -11, -8, -77, -64, -79, -75, -66, -69, -73, -64, -58, -79, -58, -63, -67, -73, -64, -80, -68, -70, 123, -77, -82, -80, -78, -81, -68, -68, -72, 123, -82, -79, -64, 123, -74, -69, -63, -78, -65, -69, -82, -71, 123, -74, -67, -80, 123, -114, -62, -79, -74, -78, -69, -80, -78, -101, -78, -63, -60, -68, -65, -72, -97, -78, -70, -68, -63, -78, -114, -80, -63, -74, -61, -74, -63, -58, -30, -37, -24, -34, -26, -33, -49, -20, -29, -64, -23, -20, -52, -33, -19, -17, -26, -18, -92, -91, -110, -93, -91, 114, -108, -91, -102, -89, -102, -91, -86, -53, -52, -71, -54, -52, -103, -69, -52, -63, -50, -63, -52, -47, -98, -57, -54, -86, -67, -53, -51, -60, -52};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A0B(Intent r3, Set<String> r4) {
        Uri r0 = r3.getData();
        if (r0 != null) goto L5;
        return false;
    L5:
        String r2 = r0.toString();
        Iterator<String> r1 = r4.iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        if (r2.startsWith(r1.next()) == false) goto L7;
        return true;
    L12:
        return false;
    }

    static {
        A01 = new String[]{"R2O7PMYP6nkOeNui3I4WlXx4fu7rpRKA", "y", "n9RLgUbY6qPVyxnn4C2MCNq6tOX6tKMu", "KtI8XvYnNiAs4lVQz", "VIjGruAAxxfbDEfj8", "jnPluIPOifq7BY1vqnqKLiUetY3DHsfM", "J5aiTqmsNT2689NKU", "zCaDldCe0EtEl2h3W"};
        A07();
        Package r4 = C3418Kj.class.getPackage();
        A02 = r4;
        A04 = r4 + A06(40, 22, 38);
        A03 = r4 + A06(0, 19, 81);
        A05 = r4 + A06(19, 21, 124);
        A06 = Collections.newSetFromMap(new WeakHashMap());
        A07 = new AtomicReference();
        A08 = new AtomicReference();
    }

    public C3418Kj() {
    }

    public static Intent A00(Intent r4) {
        Intent r3 = r4.cloneFilter();
        r3.setFlags(r4.getFlags());
        Parcel r2 = Parcel.obtain();
        r2.writeBundle(r4.getExtras());
        r3.putExtra(A05, r2.marshall());
        r2.recycle();
        return r3;
    }

    public static Intent A01(Intent r5, ClassLoader r6) {
        Intent r4 = r5.cloneFilter();
        r4.setFlags(r5.getFlags());
        Bundle audienceNetworkActivityBundle = new Bundle();
        Parcel r3 = Parcel.obtain();
        byte[] r2 = r5.getByteArrayExtra(A05);
        if (r2 == null) goto L5;
        r3.unmarshall(r2, 0, r2.length);
        r3.setDataPosition(0);
        audienceNetworkActivityBundle = r3.readBundle(r6);
        r3.recycle();
    L5:
        r4.putExtras(audienceNetworkActivityBundle);
        return r4;
    }

    public static Bundle A02(Bundle r5, ClassLoader r6) {
        Parcel r4 = Parcel.obtain();
        byte[] r2 = r5.getByteArray(A04);
        if (r2 == null) goto L11;
        r4.unmarshall(r2, 0, r2.length);
        r4.setDataPosition(0);
        Bundle r3 = r4.readBundle(r6);
        r4.recycle();
        String[] r7 = A01;
        String r1 = r7[6];
        String r0 = r7[7];
        if (r1.length() != r0.length()) goto L7;
        String[] r8 = A01;
        r8[4] = "08vXapB5qdF8q1e2g";
        r8[3] = "bPV7EQI3jYdBWJzP2";
        return r3;
    L7:
        throw new RuntimeException();
    L11:
        throw new IllegalStateException(A06(62, 28, 98));
    }

    public static C3780Yn A03(Intent r3) {
        String r4 = r3.getStringExtra(A03);
        if (r4 == null) goto L10;
        Iterator<C3780Yn> r2 = A06.iterator();
    L6:
        if (r2.hasNext() == false) goto L15;
        C3780Yn r1 = r2.next();
        String adId = r1.A0E().getId();
        if (r4.equals(adId) == false) goto L6;
        return r1;
    L15:
        return null;
    L10:
        return null;
    }

    public static AdActivityIntent A04(C3780Yn r3) {
        AdActivityIntent r2 = new AdActivityIntent(r3.getApplicationContext(), A05());
        r2.putExtra(A03, r3.A0E().getId());
        A06.add(r3);
        return r2;
    }

    public static Class A05() {
        boolean r3 = ProcessUtils.isRemoteRenderingProcess();
        if (A01[1].length() != 1) goto L5;
        String[] r2 = A01;
        r2[4] = "4NnM5dRGBMW0KGxzs";
        r2[3] = "N6FCbEqQMIqNBYuck";
        if (r3 == true) goto L15;
        return AudienceNetworkActivity.class;
    L15:
        return Class.forName(A06(113, 59, 59));
    L10:
        e = move-exception;
        throw new RuntimeException(e);
    L5:
        throw new RuntimeException();
    }

    public static void A08(Activity r1, Intent r2) throws C3416Kh {
        r1.startActivityForResult(r2, 0);     // Catch: ActivityNotFoundException -> L4
        return;
    L4:
        e = move-exception;
        throw new C3416Kh(e);
    }

    public static void A09(Bundle r3, Bundle r4) {
        Parcel r2 = Parcel.obtain();
        r2.writeBundle(r4);
        r3.putByteArray(A04, r2.marshall());
        r2.recycle();
    }

    public static void A0A(C3780Yn r3, AdActivityIntent r4) throws C3416Kh {
        Context r2 = r3.getApplicationContext();
        if (C3369Ih.A25(r3) == false) goto L19;
        Context launchContext = r3.A0D();
        if (launchContext == null) goto L19;
        r2 = launchContext;
        if ((r4.getFlags() & 268435456) != 268435456) goto L19;
        r4.setFlags(r4.getFlags() ^ 268435456);
    L19:
    L16:
        e = move-exception;
        throw new C3416Kh(e);
    L10:
        if (ProcessUtils.isRemoteRenderingProcess() == true) goto L12;
        r2.startActivity(A00(r4));     // Catch: ActivityNotFoundException -> L16
        return;
    L12:
        if (A0J(r3, r4) == true) goto L20;
        r3.A0E().AF0();     // Catch: ActivityNotFoundException -> L16
        return;
    }

    public static boolean A0C(C3780Yn r1, Intent r2) throws C3416Kh {
        A07.get();
        return A0G(r1, r2, null);
    }

    public static boolean A0D(C3780Yn r5, Intent r6) throws C3416Kh {
        A07.get();
        if (0 != 0) goto L5;
    L6:
        return false;
    L5:
        if (r5.A0D() == null) goto L6;
        r5.A0B();
        r5.A0D();     // Catch: Exception -> L10 ActivityNotFoundException -> L13
        throw new NullPointerException(A06(203, 22, 70));     // Catch: Exception -> L10 ActivityNotFoundException -> L13
    L13:
        e = move-exception;
        throw new C3416Kh(e);
    L10:
        e = move-exception;
        AnonymousClass89 r7 = r5.A07();
        int r4 = C8A.A07;
        C8B r3 = new C8B(e);
        r7.A9a(A06(90, 8, 122), r4, r3);
        return false;
    }

    public static boolean A0E(C3780Yn r2, Intent r3) throws C3416Kh {
        return A0F(r2, A00(r3), -1);
    }

    public static boolean A0F(C3780Yn r1, Intent r2, int r3) throws C3416Kh {
        Activity currentActivity = ActivityUtils.A00();     // Catch: ActivityNotFoundException -> L13
        if (currentActivity != null) goto L5;
        currentActivity = r1.A0D();     // Catch: ActivityNotFoundException -> L13
    L5:
        if (currentActivity == null) goto L11;
        if (r3 < 0) goto L8;
        currentActivity.startActivityForResult(r2, r3);     // Catch: ActivityNotFoundException -> L13
        return true;
    L8:
        currentActivity.startActivity(r2);     // Catch: ActivityNotFoundException -> L13
        return true;
    L11:
        return false;
    L13:
        e = move-exception;
        throw new C3416Kh(e);
    }

    public static boolean A0G(C3780Yn r7, Intent r8, InterfaceC3425Ks r9) throws C3416Kh {
        if (A0B(r8, C3369Ih.A0V(r7)) == false) goto L5;
        return false;
    L5:
        Context r3 = r7;
        String[] r2 = A01;
        String r1 = r2[6];
        String r0 = r2[7];
        if (r1.length() != r0.length()) goto L8;
        A01[1] = "W";
        Context startContext = r7.A0D();
        if (startContext == null) goto L16;
        r3 = startContext;
    L12:
        if (r9 != null) goto L14;
    L32:
        r3.startActivity(r8);     // Catch: ActivityNotFoundException -> L27
        return true;
    L27:
        e = move-exception;
        throw new C3416Kh(e);
    L14:
        if (A0B(r8, C3369Ih.A0X(r7)) == true) goto L32;
        r7.A0B();
    L23:
        e = move-exception;
        throw new C3416Kh(e);
    L20:
        e = move-exception;
        AnonymousClass89 r5 = r7.A07();
        int r4 = C8A.A08;
        C8B r6 = new C8B(e);
        r5.A9a(A06(90, 8, 122), r4, r6);
        return false;
    L19:
        throw new NullPointerException(A06(190, 13, 31));     // Catch: Exception -> L20 ActivityNotFoundException -> L23
    L16:
        r8.addFlags(268435456);
        goto L12
    L8:
        throw new RuntimeException();
    }

    public static boolean A0H(C3780Yn r1, Uri r2, String r3) throws ActivityNotFoundException {
        A08.get();
        return A0I(r1, r2, r3, null);
    }

    public static boolean A0I(C3780Yn r4, Uri r5, String r6, InterfaceC3427Ku r7) throws ActivityNotFoundException {
        if (r7 != null) goto L4;
        return false;
    L4:
        if (r4.A0D() == null) goto L9;
        new Bundle().putString(A06(98, 15, 64), r6);
        r5.toString();
        r4.A0D();
        throw new NullPointerException(A06(172, 18, LocationRequest.PRIORITY_LOW_POWER));
    L9:
        return false;
    }

    public static boolean A0J(C3780Yn r2, AdActivityIntent r3) throws C3416Kh {
        return A0F(r2, A00(r3), 0);
    }
}
