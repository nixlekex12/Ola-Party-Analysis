package com.bykv.vk.openvk.preload.geckox.d;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.utils.j;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.bykv.vk.openvk.preload.b.d<List<String>, List<Pair<String, Long>>> {
    private File g;
    private String h;

    public d() {
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.b.b<List<Pair<String, Long>>> r8, List<String> r9) throws Throwable {
        List<String> r10 = r9;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"get local channel version:", r10});
        File r0 = new File(this.g, this.h);
        ArrayList r1 = new ArrayList();
        Iterator<String> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L11;
        String r2 = r11.next();
        Long r3 = j.a(new File(r0, r2));
        if (r3 != null) goto L8;
        long r5 = 0;
    L9:
        r1.add(new Pair(r2, Long.valueOf(r5)));
        goto L4
    L8:
        r5 = r3.longValue();
        goto L9
    L11:
        return r8.a(r1);
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final void a(Object... r2) {
        super.a(r2);
        this.g = (File) r2[0];
        this.h = (String) r2[1];
    }
}
