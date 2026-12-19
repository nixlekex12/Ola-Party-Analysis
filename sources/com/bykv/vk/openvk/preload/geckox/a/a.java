package com.bykv.vk.openvk.preload.geckox.a;

import android.accounts.NetworkErrorException;
import android.content.Context;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import com.bykv.vk.openvk.preload.geckox.utils.h;
import com.bykv.vk.openvk.preload.geckox.utils.j;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a$a, reason: collision with other inner class name */
    static class C0190a {
        String a;
        String b;
        int c;
        long d;
        File e;

        C0190a(String r1, String r2, int r3, long r4, File r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r6;
        }
    }

    public static void a(final Context r23, Map<String, ComponentModel.b> r24, File r25, final com.bykv.vk.openvk.preload.geckox.e.a r26) {
        if (r24 != null) goto L4;
        return;
    L4:
        if (r24.isEmpty() == true) goto L97;
        ArrayList r0 = new ArrayList();     // Catch: Exception -> L61
        Iterator<Map.Entry<String, ComponentModel.b>> r2 = r24.entrySet().iterator();     // Catch: Exception -> L61
    L7:
        if (r2.hasNext() == false) goto L60;
        Map.Entry<String, ComponentModel.b> r3 = r2.next();     // Catch: Exception -> L61
        String r4 = r3.getKey();     // Catch: Exception -> L61
        File r12 = new File(r25, r4);     // Catch: Exception -> L61
        if (r12.isDirectory() == false) goto L7;
        ComponentModel.b r5 = r3.getValue();     // Catch: Exception -> L61
        if (r5 == null) goto L7;
        List<ComponentModel.a> r6 = r5.a;     // Catch: Exception -> L61
        if (r6 == null) goto L7;
        if (r6.isEmpty() == true) goto L7;
        List<ComponentModel.a> r7 = r5.a;     // Catch: Exception -> L61
        HashSet r14 = new HashSet();     // Catch: Exception -> L61
        Iterator<ComponentModel.a> r8 = r7.iterator();     // Catch: Exception -> L61
    L19:
        if (r8.hasNext() == false) goto L7;
        ComponentModel.a r9 = r8.next();     // Catch: Exception -> L61
        String r15 = r9.a;     // Catch: Exception -> L61
        if (r14.contains(r15) == true) goto L19;
        r14.add(r15);     // Catch: Exception -> L61
        int r11 = r9.b;     // Catch: Exception -> L61
        List<Long> r10 = r9.c;     // Catch: Exception -> L61
        File r13 = new File(r12, r15);     // Catch: Exception -> L61
        String r16 = "--pending-delete";
        if (r11 == 1) goto L44;
        if (r11 != 2) goto L28;
        if (r10 == null) goto L29;
        List<Long> r17 = j.b(r13);     // Catch: Exception -> L61
        if (r17 == null) goto L29;
        if (r17.isEmpty() == true) goto L29;
        Iterator<Long> r18 = r17.iterator();     // Catch: Exception -> L61
    L38:
        if (r18.hasNext() == false) goto L19;
        Long r19 = r18.next();     // Catch: Exception -> L61
        if (r10.get(0).longValue() <= r19.longValue()) goto L43;
        File r20 = new File(r13, r19 + r16);     // Catch: Exception -> L61
        new File(r13, String.valueOf(r19)).renameTo(r20);     // Catch: Exception -> L61
        r0.add(new C0190a(r4, r15, r11, r19.longValue(), r20));     // Catch: Exception -> L61
    L43:
        r16 = r16;
        r10 = r10;
        r11 = r11;
        r8 = r8;
        r13 = r13;
        r2 = r2;
    L29:
        Iterator<Map.Entry<String, ComponentModel.b>> r27 = r2;
        Iterator<ComponentModel.a> r21 = r8;
    L59:
        r2 = r27;
        r8 = r21;
        goto L19
    L28:
        if (r11 != 3) goto L29;
        File r22 = new File(r12, r15);     // Catch: Exception -> L61
        File r28 = new File(r12, r15 + "--pending-delete");     // Catch: Exception -> L61
        r22.renameTo(r28);     // Catch: Exception -> L61
        r0.add(new C0190a(r4, r15, r11, 0, r28));     // Catch: Exception -> L61
        goto L29
    L44:
        r27 = r2;
        r21 = r8;
        File r29 = r13;
        if (r10 == null) goto L59;
        List<Long> r1 = j.b(r29);     // Catch: Exception -> L61
        if (r1 == null) goto L59;
        if (r1.isEmpty() == true) goto L59;
        Iterator<Long> r30 = r1.iterator();     // Catch: Exception -> L61
    L52:
        if (r30.hasNext() == false) goto L59;
        Long r31 = r30.next();     // Catch: Exception -> L61
        if (r10.contains(r31) == false) goto L57;
        File r32 = r29;
        File r110 = new File(r32, r31 + "--pending-delete");     // Catch: Exception -> L61
        new File(r32, String.valueOf(r31)).renameTo(r110);     // Catch: Exception -> L61
        File r111 = r32;
        r0.add(new C0190a(r4, r15, r11, r31.longValue(), r110));     // Catch: Exception -> L61
    L58:
        r30 = r30;
        r29 = r111;
        goto L52
    L57:
        r111 = r29;
        goto L58
    L60:
        final ArrayList r33 = r0;
    L63:
        if (r33 != null) goto L65;
        return;
    L65:
        e.a().execute(new AnonymousClass1(r23, r33, r26));
        return;
    L61:
        e = move-exception;
        e.printStackTrace();
        r33 = null;
        goto L63
    }

    public static void a(com.bykv.vk.openvk.preload.geckox.b r10) {
        if (r10.o == true) goto L5;
        return;
    L5:
        Common r0 = new Common(r10.h.longValue(), r10.i, r10.j, com.bykv.vk.openvk.preload.geckox.utils.a.b(r10.a), h.a(r10.a), r10.m, r10.l);
        StatisticModel r1 = new StatisticModel();
        r1.f838common = r0;
        r1.packages.addAll(b.a(r10.a).a());
        if (r1.packages.isEmpty() == false) goto L8;
        return;
    L8:
        String r2 = "https://" + r10.k + "/gecko/server/packages/stats";
        Response r11 = r10.d.doPost(r2, com.bykv.vk.openvk.preload.geckox.c.b.a().a.a(r1));     // Catch: Throwable -> L18
        if (r11.code != 200) goto L17;
        if (new JSONObject(r11.body).getInt("status") != 0) goto L15;
        return;
    L15:
        throw new RuntimeException("upload failed");     // Catch: Throwable -> L18
    L17:
        throw new NetworkErrorException("net work get failed, code: " + r11.code + ", url:" + r2);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        th.printStackTrace();
    }
}
