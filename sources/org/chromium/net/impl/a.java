package org.chromium.net.impl;

import java.nio.ByteBuffer;
import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class a implements CronetBidirectionalStream.f {
    public static final org.chromium.base.g<CronetBidirectionalStream.f> a = null;

    /* JADX INFO: renamed from: org.chromium.net.impl.a$a, reason: collision with other inner class name */
    class C2824a implements org.chromium.base.g<CronetBidirectionalStream.f> {
        C2824a() {
        }
    }

    static {
        a = new C2824a();
    }

    a() {
    }

    public static CronetBidirectionalStream.f c() {
        org.chromium.base.j.a(false);
        return new a();
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.f
    public boolean a(long r1, CronetBidirectionalStream r3, ByteBuffer[] r4, int[] r5, int[] r6, boolean r7) {
        return org.chromium.base.natives.a.G(r1, r3, r4, r5, r6, r7);
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.f
    public void b(long r1, CronetBidirectionalStream r3, boolean r4) {
        org.chromium.base.natives.a.F(r1, r3, r4);
    }
}
