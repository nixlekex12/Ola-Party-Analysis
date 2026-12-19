package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bykv.vk.openvk.preload.geckox.utils.f;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class GeckoHubImp {

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.GeckoHubImp$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class a {
        private static GeckoHubImp a;

        static {
            a = new GeckoHubImp(null);
        }

        static /* synthetic */ GeckoHubImp a() {
            return a;
        }
    }

    private GeckoHubImp() {
    }

    /* synthetic */ GeckoHubImp(AnonymousClass1 r1) {
        this();
    }

    public static GeckoHubImp inst(Context r0) {
        c.a(r0);
        return a.a();
    }

    public static void setRandomHost(String r0) {
        c.a(r0);
    }

    public static void setThreadPoolExecutorCallback(IThreadPoolCallback r0) {
        b.a(r0);
    }

    public WebResourceResponse findRes(ILoader r2, String r3, String r4) {
        return c.a().a(r2, r3, r4).getWebResourceResponse();
    }

    public WebResourceResponseModel findResAndMsg(ILoader r2, String r3, String r4) {
        return c.a().a(r2, r3, r4);
    }

    public com.bykv.vk.openvk.preload.falconx.loader.a getGeckoResLoader() {
        c.a();
        return c.b();
    }

    public int getResCount(ILoader r1, String r2) {
        c.a();
        return c.a(r1, r2);
    }

    public void preload(String r6, IStatisticMonitor r7, Set<String> r8, INetWork r9) {
        c r0 = c.a();
        if (TextUtils.isEmpty(r6) == true) goto L33;
        b.a r1 = new b.a(c.b);
        r1.b = Arrays.asList(new String[]{"cca47107bfcbdb211d88f3385aeede40"});
        r1.c = Arrays.asList(new String[]{"cca47107bfcbdb211d88f3385aeede40"});
        r1.i = 38L;
        r1.k = r6;
        r1.j = "9999999.0.0";
        com.bykv.vk.openvk.preload.geckox.a.a.a.C0191a r10 = new com.bykv.vk.openvk.preload.geckox.a.a.a.C0191a();
        r10.a = 20;
        com.bykv.vk.openvk.preload.geckox.a.a.b r3 = com.bykv.vk.openvk.preload.geckox.a.a.b.c;
        if (r3 != null) goto L7;
        r3 = com.bykv.vk.openvk.preload.geckox.a.a.b.a;
    L7:
        r10.b = r3;
        r1.h = new com.bykv.vk.openvk.preload.geckox.a.a.a(r10, (byte) 0);
        r1.m = c.a;
        r1.g = false;
        r1.l = c.c;
        r1.f = r7;
        r1.a = r9;
        b r11 = new b(r1, (byte) 0);
        r0.d = r9;
        List<String> r12 = r11.e;
        if (r12 == null) goto L32;
        if (r12.isEmpty() == true) goto L32;
        Context r13 = r11.a;
        if (r13 == null) goto L14;
        f.a = r13;
    L14:
        com.bykv.vk.openvk.preload.geckox.a r14 = new com.bykv.vk.openvk.preload.geckox.a(r11);
        HashMap r15 = new HashMap();
        LinkedList r16 = new LinkedList();
        Iterator<String> r17 = r8.iterator();
    L16:
        if (r17.hasNext() == false) goto L18;
        r16.add(new CheckRequestBodyModel.TargetChannel(r17.next()));
        goto L16
    L18:
        r15.put("cca47107bfcbdb211d88f3385aeede40", r16);
        if (TextUtils.isEmpty("default") == true) goto L30;
        if (r14.a() == false) goto L28;
        if (r14.a(r15) == false) goto L26;
        b.b().execute(new com.bykv.vk.openvk.preload.geckox.a.AnonymousClass1(r14, "default", r15));
        return;
    L26:
        throw new IllegalArgumentException("target keys not in deployments keys");
    L28:
        throw new IllegalArgumentException("deployments keys not in local keys");
    L30:
        throw new IllegalArgumentException("groupType == null");
    L32:
        throw new IllegalArgumentException("access key empty");
    }

    public void releaseGeckoResLoader(ILoader r1) {
        c.a();
        c.a(r1);
    }
}
