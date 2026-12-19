package com.pgl.ssdk;

import com.pgl.ssdk.ces.out.DungeonFlag;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.pgl.ssdk.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3980i {
    @DungeonFlag
    private static Collection<? extends Certificate> a(ByteBuffer r2) throws C3972a, NoSuchAlgorithmException, CertificateException {
        ByteBuffer r3 = C3977f.a(r2);
        r3.get(new byte[r3.remaining()]);
        r3.flip();
        r3.position(0);
        C3977f.a(r3);
        byte[] r4 = C3977f.b(C3977f.a(r3));
        return CertificateFactory.getInstance("X.509").generateCertificates(new ByteArrayInputStream(r4));
    }

    public static List<Certificate> a(InterfaceC3984m r2, AbstractC3974c.a r3) throws IOException, C3976e {
        ByteBuffer r4 = C3977f.a(C3977f.a(r2, r3, 1896449818).a);     // Catch: Throwable -> L20
        if (r4.hasRemaining() == false) goto L30;
        ArrayList r0 = new ArrayList();
    L11:
        if (r4.hasRemaining() == false) goto L16;
        r0.addAll(a(C3977f.a(r4)));     // Catch: Throwable -> L14 Throwable -> L20
    L16:
        return r0;
    L30:
        return null;
    L31:
        return null;
    L17:
        e = move-exception;
        throw new C3976e(e.getMessage());
    }
}
