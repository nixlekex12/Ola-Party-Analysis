package com.bytedance.sdk.openadsdk.Jd;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.icD.pvs.IP;
import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.Mxy;
import com.bytedance.sdk.component.icD.pvs.NB;
import com.bytedance.sdk.component.icD.pvs.bNS;
import com.bytedance.sdk.component.icD.pvs.qh;
import com.bytedance.sdk.component.icD.pvs.sUS;
import java.io.BufferedInputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class pvs implements INetWork {
    protected qh icD;
    protected qh pvs;

    public pvs() {
        qh.pvs r0 = new qh.pvs();
        TimeUnit r1 = TimeUnit.SECONDS;
        this.pvs = r0.pvs(10, r1).icD(10, r1).vG(10, r1).pvs();
        this.icD = new qh.pvs().pvs(10, r1).icD(30, r1).vG(30, r1).pvs();
    }

    private Map<String, String> pvs(sUS r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        HashMap r0 = new HashMap();
        int r1 = 0;
    L7:
        if (r1 >= r5.pvs()) goto L9;
        r0.put(r5.pvs(r1), r5.icD(r1));
        r1 = r1 + 1;
        goto L7
    L9:
        return r0;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doGet(String r5) throws Exception {
        Ju r6 = new Ju.pvs().pvs().icD(r5).icD();
        bNS r7 = this.pvs.pvs(r6).pvs();
        Map<String, String> r1 = pvs(r7.yiw());
        if (r7.vG() != 200) goto L5;
        String r2 = r7.sUS().icD();
    L7:
        return new Response(r1, r2, r7.vG(), r7.NB());
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String r4, String r5) throws Exception {
        IP r6 = IP.pvs(Mxy.pvs("application/json; charset=utf-8"), r5);
        Ju r7 = new Ju.pvs().icD(r4).pvs(r6).icD();
        bNS r8 = this.pvs.pvs(r7).pvs();
        Map<String, String> r0 = pvs(r8.yiw());
        if (r8.vG() != 200) goto L5;
        String r1 = r8.sUS().icD();
    L7:
        return new Response(r0, r1, r8.vG(), r8.NB());
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String r4, List<Pair<String, String>> r5) throws Exception {
        NB.pvs r0 = new NB.pvs();
        if (r5 == null) goto L8;
        Iterator<Pair<String, String>> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        Pair<String, String> r1 = r6.next();
        r0.pvs((String) r1.first, (String) r1.second);
    L8:
        Ju r7 = new Ju.pvs().icD(r4).pvs(r0.pvs()).icD();
        bNS r8 = this.pvs.pvs(r7).pvs();
        Map<String, String> r2 = pvs(r8.yiw());
        if (r8.vG() != 200) goto L11;
        String r3 = r8.sUS().icD();
    L13:
        return new Response(r2, r3, r8.vG(), r8.NB());
    L11:
        r3 = null;
        goto L13
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void downloadFile(String r6, long r7, BufferOutputStream r9) throws Exception {
        BufferedInputStream r8 = null;
        bNS r0 = this.icD.pvs(new Ju.pvs().pvs().icD(r6).icD()).pvs();     // Catch: Throwable -> L19 Exception -> L21
        int r1 = r0.vG();     // Catch: Throwable -> L19 Exception -> L21
        BufferedInputStream r2 = new BufferedInputStream(r0.sUS().vG());     // Catch: Exception -> L17 Throwable -> L19
        byte[] r3 = new byte[2048];     // Catch: Throwable -> L13 Exception -> L15
    L7:
        int r4 = r2.read(r3, 0, 2048);     // Catch: Throwable -> L13 Exception -> L15
        if (r4 == (-1)) goto L11;
        r9.write(r3, 0, r4);     // Catch: Throwable -> L13 Exception -> L15
    L11:
        CloseableUtils.close(r2);
        return;
    L15:
        Exception e = e;
        r8 = r2;
    L24:
        throw new RuntimeException("downloadFile failed, code: " + r1 + ", url:" + r6 + ", caused by:" + e.getMessage(), e);     // Catch: Throwable -> L19
    L13:
        th = th;
        r8 = r2;
    L25:
        CloseableUtils.close(r8);
        throw th;
    L17:
        e = e;
    L21:
        e = move-exception;
        e = e;
        r1 = 0;
    L19:
        th = th;
        goto L25
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void syncDoGet(final String r3) {
        Ju r0 = new Ju.pvs().pvs().icD(r3).icD();
        this.pvs.pvs(r0).pvs(new AnonymousClass1(this, r3));
    }
}
