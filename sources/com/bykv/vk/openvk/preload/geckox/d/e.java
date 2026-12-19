package com.bykv.vk.openvk.preload.geckox.d;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.utils.j;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e extends com.bykv.vk.openvk.preload.b.d<String, Map<String, List<Pair<String, Long>>>> {
    private File g;
    private List<String> h;

    public e() {
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.b.b<Map<String, List<Pair<String, Long>>>> r12, String r13) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", new Object[]{"get local channel version:", r13});
        HashMap r14 = new HashMap();
        Iterator<String> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L19;
        String r1 = r0.next();
        File r3 = new File(this.g, r1);
        String[] r4 = r3.list();
        ArrayList r5 = new ArrayList();
        if (r4 == null) goto L17;
        if (r4.length <= 0) goto L17;
        int r6 = r4.length;
        int r7 = 0;
    L10:
        if (r7 >= r6) goto L17;
        String r8 = r4[r7];
        File r9 = new File(r3, r8);
        if (r9.isDirectory() == false) goto L16;
        Long r10 = j.a(r9);
        if (r10 == null) goto L16;
        r5.add(new Pair(r8, r10));
    L16:
        r7 = r7 + 1;
    L17:
        r14.put(r1, r5);
        goto L4
    L19:
        return r12.a(r14);
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final void a(Object... r2) {
        super.a(r2);
        this.g = (File) r2[0];
        this.h = (List) r2[1];
    }
}
