package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3791Yy implements AnonymousClass66 {
    public static byte[] A03;
    public static String[] A04;
    public Set<AnonymousClass69> A00;
    public final InterfaceC3598Rj A01;
    public final List<AnonymousClass68> A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 107);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A03 = new byte[]{-72, -72, -67, 11, -46, -72, -67, 11, 41, 59, 59, 45, 60, 59};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private synchronized void A03() {
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L4:
        if (this.A01.A9C() == true) goto L8;
        BuildConfigApi.isDebug();     // Catch: Throwable -> L23
        monitor-exit(this);
        return;
    L8:
        Set<AnonymousClass69> r1 = A01(this.A01.A6h());     // Catch: Throwable -> L23
        if (this.A00.equals(r1) == true) goto L16;
        if (r1 == null) goto L16;
        this.A00 = r1;     // Catch: Throwable -> L23
        Iterator<AnonymousClass68> r2 = this.A02.iterator();     // Catch: Throwable -> L23
    L13:
        if (r2.hasNext() == false) goto L16;
        r2.next().A3d();     // Catch: Throwable -> L23
    L16:
        if (BuildConfigApi.isDebug() == false) goto L21;
        Iterator<AnonymousClass69> r6 = this.A00.iterator();     // Catch: Throwable -> L23
    L19:
        if (r6.hasNext() == false) goto L21;
        AnonymousClass69 r5 = r6.next();     // Catch: Throwable -> L23
        String.format(Locale.US, A00(0, 8, 45), new Object[]{r5.A8D(), r5.getUrl()});     // Catch: Throwable -> L23
    L21:
        monitor-exit(this);
    }

    static {
        A04 = new String[]{"Yyt8Jrp", "FvQHlihhdkZe9tXm7YLHdG4gIBqm", "h7ITXytSbKbsxwMfZDKdUPEvMsTrizAq", "0TuNzKSIMRKA8K3EzRQL94hbriXTa7QT", "ySuQOOQJHVodSpCznPaDLfXVVxuxvbGA", "XYB8XYCfCTfWBGtKG07Wi1HuHmIQx2qC", "71D0xe3tljOi7f3b0iOVOXaXnoSWhNo4", "dwdYeokke3ChTNA3vTF4hdqHGwVronGN"};
        A02();
    }

    public C3791Yy(InterfaceC3345Hj r3) {
        this.A00 = new HashSet();
        this.A02 = new ArrayList();
        InterfaceC3598Rj r1 = r3.A4i(EnumC3599Rk.A0B);
        this.A01 = r1;
        r1.A3R(new C3792Yz(this));
        A03();
    }

    public static Set<AnonymousClass69> A01(JSONObject r6) {
        HashSet r4 = new HashSet();
        JSONArray r5 = r6.optJSONArray(A00(8, 6, 93));
        if (r5 != null) goto L5;
        return null;
    L5:
        int i = 0;
    L7:
        if (i >= r5.length()) goto L19;
        JSONObject r0 = r5.optJSONObject(i);
        if (r0 == null) goto L10;
        C3790Yx r1 = C3790Yx.A00(r0);
        if (r1 == null) goto L13;
        r4.add(r1);
        if (A04[1].length() == 21) goto L18;
        String[] r2 = A04;
        r2[6] = "2zeGpFgTpOohtr7xv9EhLTO87hKhrQIZ";
        r2[3] = "Z45Lb0RXWpRaUi2IX7mXCACeVe5qt7dU";
        i = i + 1;
        goto L7
    L18:
        throw new RuntimeException();
    L13:
        return null;
    L10:
        return null;
    L19:
        return r4;
    }

    public static /* synthetic */ void A04(C3791Yy r0) {
        r0.A03();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass66
    public final void A3P(AnonymousClass68 r2) {
        this.A02.add(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass66
    public final synchronized Set<AnonymousClass69> A62() {
        monitor-enter(this);
        HashSet r0 = new HashSet(this.A00);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
