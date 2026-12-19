package com.bykv.vk.openvk.preload.geckox.d;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import java.io.File;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c extends com.bykv.vk.openvk.preload.b.d<Map<String, List<Pair<String, Long>>>, List<UpdatePackage>> {
    private com.bykv.vk.openvk.preload.geckox.b g;
    private Map<String, Map<String, Object>> h;
    private Map<String, List<CheckRequestBodyModel.TargetChannel>> i;
    private com.bykv.vk.openvk.preload.geckox.e.a j;
    private String k;
    private com.bykv.vk.openvk.preload.geckox.statistic.model.b l;

    public static class a extends RuntimeException {
        a(String r1) {
            super(r1);
        }
    }

    public static class b extends RuntimeException {
        b(String r1, Throwable r2) {
            super(r1, r2);
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.c$c, reason: collision with other inner class name */
    public static class C0192c extends RuntimeException {
        C0192c(String r1, Throwable r2) {
            super(r1, r2);
        }
    }

    public c() {
        this.l = new com.bykv.vk.openvk.preload.geckox.statistic.model.b();
    }

    private static long a(List<Pair<String, Long>> r2, String r3) {
        Iterator<Pair<String, Long>> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Pair<String, Long> r0 = r4.next();
        if (((String) r0.first).equals(r3) == false) goto L4;
        return ((Long) r0.second).longValue();
    L9:
        return 0;
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private Object a2(com.bykv.vk.openvk.preload.b.b<List<UpdatePackage>> r19, Map<String, List<Pair<String, Long>>> r20) throws Throwable {
        char r3 = 2;
        char r6 = 0;
        char r5 = 1;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start get server channel version[v3]... local channel version:", r20});
        Map<String, List<UpdatePackage>> r0 = a(r20);
        com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.g, this.l);
        Iterator<Map.Entry<String, List<UpdatePackage>>> r4 = r0.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L26;
        Iterator<UpdatePackage> r8 = r4.next().getValue().iterator();
    L7:
        if (r8.hasNext() == false) goto L4;
        UpdatePackage r9 = r8.next();
        long r10 = r9.getLocalVersion();
        long r12 = r9.getVersion();
        if (r12 >= r10) goto L7;
        Object[] r14 = new Object[5];
        r14[r6] = r9.getChannel();
        r14[r5] = "rollback：";
        r14[r3] = Long.valueOf(r10);
        r14[3] = "->";
        r14[4] = Long.valueOf(r12);
        GeckoLogger.d("gecko-debug-tag", r14);
        File[] r11 = new File(this.g.n, r9.getAccessKey() + File.separator + r9.getChannel()).listFiles(new AnonymousClass1(this));
        if (r11 == null) goto L25;
        if (r11.length == 0) goto L25;
        int r13 = r11.length;
        int r15 = 0;
    L16:
        if (r15 >= r13) goto L7;
        File r16 = r11[r15];
        long r17 = Long.parseLong(r16.getName());     // Catch: Exception -> L46
        if (r17 <= r12) goto L22;
        final File r18 = new File(r16.getParent(), r16.getName() + "--pending-delete");
        r16.renameTo(r18);
        com.bykv.vk.openvk.preload.geckox.utils.e.a().execute(new AnonymousClass2(this, r18));
        goto L24
    L22:
        if (r17 != r12) goto L24;
        r8.remove();
    L24:
        r15 = r15 + 1;
        r3 = 2;
        r5 = 1;
        r6 = 0;
    L25:
        r3 = 2;
        r5 = 1;
        r6 = 0;
        goto L7
    L26:
        ArrayList r7 = new ArrayList();
        Iterator<Map.Entry<String, List<UpdatePackage>>> r1 = r0.entrySet().iterator();
    L28:
        if (r1.hasNext() == false) goto L30;
        r7.addAll(r1.next().getValue());
        goto L28
    L30:
        Object r21 = null;
        List<Pair<String, com.bykv.vk.openvk.preload.geckox.g.a>> r22 = c(r7);     // Catch: Throwable -> L37
        r21 = r19.a(r7);     // Catch: Throwable -> L35
        b(r22);
        GeckoLogger.d("gecko-debug-tag", new Object[]{"all channel update finished"});
    L41:
        a(r7);
        return r21;
    L35:
        th = th;
    L47:
        GeckoLogger.e("gecko-debug-tag", "filterChannel:", th);     // Catch: Throwable -> L43
        b(r22);
        GeckoLogger.d("gecko-debug-tag", new Object[]{"all channel update finished"});
    L43:
        th = move-exception;
        b(r22);
        GeckoLogger.d("gecko-debug-tag", new Object[]{"all channel update finished"});
        throw th;
    L37:
        th = th;
        r22 = null;
        goto L47
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Map<String, List<UpdatePackage>> a(Map<String, List<Pair<String, Long>>> r8) throws Exception {
        String r0 = b(r8);
        String r1 = "https://" + this.g.k + "/gecko/server/v3/package";
        this.l.f = com.bykv.vk.openvk.preload.geckox.utils.h.a(this.g.a);     // Catch: Exception -> L62
        Response r2 = this.g.d.doPost(r1, r0);     // Catch: Exception -> L62
        com.bykv.vk.openvk.preload.geckox.statistic.model.b r3 = this.l;     // Catch: Exception -> L62
        r3.g = r2.code;     // Catch: Exception -> L62
        r3.d = r2.msg;     // Catch: Exception -> L62
        Map<String, String> r4 = r2.headers;     // Catch: Exception -> L62
        String r5 = "";
        if (r4 != null) goto L7;
    L18:
        r3.e = r5;     // Catch: Exception -> L62
        if (r2.code != 200) goto L61;
        String r6 = r2.body;     // Catch: Exception -> L62
        GeckoLogger.d("gecko-debug-tag", new Object[]{"response:", r6});     // Catch: Exception -> L62
        Type r7 = new AnonymousClass3(this).c;     // Catch: Throwable -> L57
        com.bykv.vk.openvk.preload.a.f r9 = com.bykv.vk.openvk.preload.geckox.c.b.a().a;     // Catch: Throwable -> L57
        if (r6 != null) goto L24;
        Object r10 = null;
    L25:
        com.bykv.vk.openvk.preload.geckox.model.Response r11 = (com.bykv.vk.openvk.preload.geckox.model.Response) r10;     // Catch: Throwable -> L57
        int r12 = r11.status;
        if (r12 != 0) goto L52;
        T r13 = r11.data;
        if (r13 == 0) goto L49;
        com.bykv.vk.openvk.preload.geckox.a.a.a(this.g.a, ((ComponentModel) r13).getUniversalStrategies(), this.g.n, this.j);
        Map<String, List<UpdatePackage>> r14 = ((ComponentModel) r11.data).getPackages();
        if (r14 != null) goto L33;
    L47:
        com.bykv.vk.openvk.preload.geckox.a.a.a(this.g);
        return new HashMap();
    L33:
        if (r14.isEmpty() == true) goto L47;
        Iterator<String> r15 = this.g.e.iterator();
    L37:
        if (r15.hasNext() == false) goto L46;
        String r16 = r15.next();
        List<UpdatePackage> r17 = r14.get(r16);
        if (r17 == null) goto L37;
        if (r17.isEmpty() == true) goto L37;
        Iterator<UpdatePackage> r18 = r17.iterator();
    L44:
        if (r18.hasNext() == false) goto L37;
        UpdatePackage r19 = r18.next();
        r19.setAccessKey(r16);
        r19.setLocalVersion(a(r8.get(r16), r19.getChannel()));
        goto L44
    L46:
        return r14;
    L49:
        com.bykv.vk.openvk.preload.geckox.statistic.model.b r20 = this.l;
        r20.d = "check update error：response.data==null";
        com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.g, r20);
        throw new a("check update error：response.data==null");
    L52:
        if (r12 != 2000) goto L55;
        com.bykv.vk.openvk.preload.geckox.a.a.a(this.g);
        return new HashMap();
    L55:
        String r21 = "check update error，unknow status code，response.status：" + r11.status;
        com.bykv.vk.openvk.preload.geckox.statistic.model.b r22 = this.l;
        r22.d = r21;
        com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.g, r22);
        throw new a(r21);
    L24:
        com.bykv.vk.openvk.preload.a.d.a r23 = new com.bykv.vk.openvk.preload.a.d.a(new StringReader(r6));     // Catch: Throwable -> L57
        r23.a = r9.j;     // Catch: Throwable -> L57
        r10 = r9.a(r23, r7);     // Catch: Throwable -> L57
        com.bykv.vk.openvk.preload.a.f.a(r10, r23);     // Catch: Throwable -> L57
    L57:
        th = move-exception;
        this.l.d = "json parse failed：" + th.getMessage();
        com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.g, this.l);
        throw new b("json parse failed：" + r6 + " caused by:" + th.getMessage(), th);
    L61:
        throw new NetworkErrorException("net work get failed, code: " + r2.code + ", url:" + r1);     // Catch: Exception -> L62
    L7:
        if (r4.isEmpty() == true) goto L18;
        String r24 = r4.get("x-tt-logid");     // Catch: Exception -> L62
        if (TextUtils.isEmpty(r24) == true) goto L12;
    L11:
        r5 = r24;
        goto L18
    L12:
        r24 = r4.get("X-Tt-Logid");     // Catch: Exception -> L62
        if (TextUtils.isEmpty(r24) == false) goto L11;
        String r25 = r4.get("X-TT-LOGID");     // Catch: Exception -> L62
        if (TextUtils.isEmpty(r25) == true) goto L18;
        r5 = r25;
    L62:
        e = move-exception;
        com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.g, this.l);
        throw new C0192c("request failed：url:" + r1 + ", caused by:" + e.getMessage(), e);
    }

    private void a(List<UpdatePackage> r5) {
        if (r5.isEmpty() == false) goto L5;
        return;
    L5:
        Iterator<UpdatePackage> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        UpdatePackage r0 = r6.next();
        com.bykv.vk.openvk.preload.geckox.a.c.a(new File(new File(this.g.n, r0.getAccessKey()), r0.getChannel()).getAbsolutePath());
        goto L7
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private String b(Map<String, List<Pair<String, Long>>> r14) {
        CheckRequestBodyModel r0 = new CheckRequestBodyModel();
        com.bykv.vk.openvk.preload.geckox.b r1 = this.g;
        Context r2 = r1.a;
        long r4 = r1.h.longValue();
        com.bykv.vk.openvk.preload.geckox.b r3 = this.g;
        String r6 = r3.i;
        String r7 = r3.j;
        String r8 = com.bykv.vk.openvk.preload.geckox.utils.a.b(r2);
        String r9 = com.bykv.vk.openvk.preload.geckox.utils.h.a(r2);
        com.bykv.vk.openvk.preload.geckox.b r5 = this.g;
        r0.setCommon(new Common(r4, r6, r7, r8, r9, r5.m, r5.l));
        HashMap r10 = new HashMap();
        Iterator<Map.Entry<String, List<Pair<String, Long>>>> r15 = r14.entrySet().iterator();
    L4:
        if (r15.hasNext() == false) goto L30;
        Map.Entry<String, List<Pair<String, Long>>> r11 = r15.next();
        HashMap r12 = new HashMap();
        Iterator<Pair<String, Long>> r13 = r11.getValue().iterator();
    L7:
        if (r13.hasNext() == false) goto L9;
        Pair<String, Long> r16 = r13.next();
        CheckRequestBodyModel.LocalChannel r17 = new CheckRequestBodyModel.LocalChannel();
        r17.localVersion = (Long) r16.second;
        r12.put(r16.first, r17);
        goto L7
    L9:
        r10.put(r11.getKey(), r12);
        goto L4
    L30:
        com.bykv.vk.openvk.preload.a.f r18 = com.bykv.vk.openvk.preload.geckox.c.b.a().a;     // Catch: Throwable -> L28
        com.bykv.vk.openvk.preload.geckox.statistic.model.b r19 = this.l;     // Catch: Throwable -> L28
        r19.a = r18.a(r10);     // Catch: Throwable -> L28
        r0.setLocal(r10);     // Catch: Throwable -> L28
        HashMap r20 = new HashMap();     // Catch: Throwable -> L28
        Iterator<String> r21 = this.g.e.iterator();     // Catch: Throwable -> L28
    L12:
        if (r21.hasNext() == false) goto L23;
        String r22 = r21.next();     // Catch: Throwable -> L28
        CheckRequestBodyModel.Group r23 = new CheckRequestBodyModel.Group();     // Catch: Throwable -> L28
        r23.groupName = this.k;     // Catch: Throwable -> L28
        Map<String, List<CheckRequestBodyModel.TargetChannel>> r24 = this.i;     // Catch: Throwable -> L28
        if (r24 == null) goto L22;
        if (r24.isEmpty() == true) goto L22;
        List<CheckRequestBodyModel.TargetChannel> r25 = this.i.get(r22);     // Catch: Throwable -> L28
        if (r25 == null) goto L22;
        if (r25.isEmpty() == true) goto L22;
        ArrayList r26 = new ArrayList();     // Catch: Throwable -> L28
        r23.targetChannels = r26;     // Catch: Throwable -> L28
        r26.addAll(r25);     // Catch: Throwable -> L28
    L22:
        r20.put(r22, r23);     // Catch: Throwable -> L28
        goto L12
    L23:
        com.bykv.vk.openvk.preload.geckox.statistic.model.b r27 = this.l;     // Catch: Throwable -> L28
        r27.b = r18.a(r20);     // Catch: Throwable -> L28
        r0.setDeployments(r20);     // Catch: Throwable -> L28
        Map<String, Map<String, Object>> r28 = this.h;     // Catch: Throwable -> L28
        if (r28 == null) goto L26;
        com.bykv.vk.openvk.preload.geckox.statistic.model.b r29 = this.l;     // Catch: Throwable -> L28
        r29.c = r18.a(r28);     // Catch: Throwable -> L28
        r0.setCustom(this.h);     // Catch: Throwable -> L28
    L26:
        return r18.a(r0);
    L28:
        return "";
    }

    private static void b(List<Pair<String, com.bykv.vk.openvk.preload.geckox.g.a>> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Iterator<Pair<String, com.bykv.vk.openvk.preload.geckox.g.a>> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L12;
        ((com.bykv.vk.openvk.preload.geckox.g.a) r4.next().second).a();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        GeckoLogger.e("gecko-debug-tag", "releaseLock:", e);
        goto L6
    }

    private List<Pair<String, com.bykv.vk.openvk.preload.geckox.g.a>> c(List<UpdatePackage> r10) {
        if (r10.isEmpty() == true) goto L5;
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        Iterator<UpdatePackage> r3 = r10.iterator();
    L8:
        if (r3.hasNext() == false) goto L27;
        UpdatePackage r4 = r3.next();
        File r6 = new File(new File(this.g.n, r4.getAccessKey()), r4.getChannel());     // Catch: Exception -> L25
        if (r6.isFile() == false) goto L14;
        com.bykv.vk.openvk.preload.geckox.utils.c.a(r6);     // Catch: Exception -> L25
    L14:
        if (r6.mkdirs() == true) goto L20;
        if (r6.isDirectory() == true) goto L20;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"can not create channel dir：", r6.getAbsolutePath()});     // Catch: Exception -> L25
        throw new RuntimeException("can not create channel dir:" + r6.getAbsolutePath());     // Catch: Exception -> L25
    L20:
        com.bykv.vk.openvk.preload.geckox.g.a r5 = com.bykv.vk.openvk.preload.geckox.g.a.a(r6.getAbsolutePath() + File.separator + "update.lock");     // Catch: Exception -> L25
        if (r5 != null) goto L22;
        com.bykv.vk.openvk.preload.geckox.e.a r7 = this.j;     // Catch: Exception -> L25
        r4.getChannel();     // Catch: Exception -> L25
        goto L8
    L22:
        r1.add(new Pair(r4.getChannel(), r5));     // Catch: Exception -> L25
        r2.add(r4);     // Catch: Exception -> L25
    L25:
        e = move-exception;
        GeckoLogger.e("gecko-debug-tag", "filterChannel:", e);
        r4.getChannel();
        com.bykv.vk.openvk.preload.geckox.e.a r8 = this.j;
        goto L8
    L27:
        r10.clear();
        r10.addAll(r2);
        return r1;
    L5:
        return Collections.emptyList();
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.b.b<List<UpdatePackage>> r1, Map<String, List<Pair<String, Long>>> r2) throws Throwable {
        return a2(r1, r2);
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final void a(Object... r2) {
        super.a(r2);
        this.g = (com.bykv.vk.openvk.preload.geckox.b) r2[0];
        this.h = (Map) r2[1];
        this.i = (Map) r2[2];
        this.j = (com.bykv.vk.openvk.preload.geckox.e.a) r2[3];
        this.k = (String) r2[4];
    }
}
