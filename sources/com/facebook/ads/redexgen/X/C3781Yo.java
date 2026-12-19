package com.facebook.ads.redexgen.X;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3781Yo implements InterfaceC30896g {
    public final Map<String, Set<String>> A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC30896g
    public final synchronized boolean A8x(String r2, String r3) {
        monitor-enter(this);
        Set<String> r0 = this.A00.get(r3);     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        if (r0.contains(r2) == false) goto L8;
        boolean r1 = true;
    L9:
        monitor-exit(this);
        return r1;
    L8:
        r1 = false;
    L11:
        th = move-exception;
        throw th;
    }

    public C3781Yo() {
        this.A00 = new HashMap();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC30896g
    public final synchronized void A4H(String r2) {
        monitor-enter(this);
        this.A00.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC30896g
    public final synchronized void AFq(String r3, String r4) {
        monitor-enter(this);
        Set<String> r1 = this.A00.get(r4);     // Catch: Throwable -> L9
        if (r1 != null) goto L6;
        r1 = new HashSet();     // Catch: Throwable -> L9
        this.A00.put(r4, r1);     // Catch: Throwable -> L9
    L6:
        r1.add(r3);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
