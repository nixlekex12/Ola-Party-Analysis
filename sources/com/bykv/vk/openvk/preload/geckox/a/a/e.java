package com.bykv.vk.openvk.preload.geckox.a.a;

import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class e extends b {
    e() {
    }

    @Override // com.bykv.vk.openvk.preload.geckox.a.a.b
    public final void a() {
        Iterator<String> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L15;
        String r1 = r0.next();
        List<File> r2 = com.bykv.vk.openvk.preload.geckox.utils.c.b(new File(this.e, r1));
        if (r2 == null) goto L4;
        if (r2.size() <= this.d.a) goto L4;
        Iterator<File> r3 = r2.subList(0, r2.size() - this.d.a).iterator();
    L11:
        if (r3.hasNext() == false) goto L4;
        File r4 = r3.next();
        com.bykv.vk.openvk.preload.geckox.a.c.b(r4.getAbsolutePath());
        if (this.d.c == null) goto L11;
        r4.getName();
        goto L11
    }

    @Override // com.bykv.vk.openvk.preload.geckox.a.a.b
    public final void a(a r1, File r2, List<String> r3) {
        super.a(r1, r2, r3);
    }
}
