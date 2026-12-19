package com.bykv.vk.openvk.preload.geckox.d;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;

/* JADX INFO: loaded from: classes.dex */
public class i extends com.bykv.vk.openvk.preload.b.d<Pair<String, Long>, Pair<String, Long>> {
    public i() {
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.b.b<Pair<String, Long>> r4, Pair<String, Long> r5) throws Throwable {
        Pair<String, Long> r6 = r5;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"update success:", r6});
        return r4.a(r6);
    }
}
