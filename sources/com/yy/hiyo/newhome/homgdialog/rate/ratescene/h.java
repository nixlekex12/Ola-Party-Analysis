package com.yy.hiyo.newhome.homgdialog.rate.ratescene;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.utils.s1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class h extends RateAbstractScene {

    @NotNull
    private final r2 c;

    public h(@NotNull r2 r2) {
        Intrinsics.checkNotNullParameter(r2, "configData");
        this.c = r2;
    }

    public boolean d() {
        c0 r0 = ServiceManagerProxy.d();
        List r1 = null;
        if (r0 == null) goto L7;
        o r2 = (o) r0.U(o.class);
        if (r2 == null) goto L7;
        com.yy.appbase.data.j r3 = r2.Pk(ImMessageDBBean.class);
    L8:
        if (r3 == null) goto L11;
        r1 = r3.G();
    L11:
        if (r1 != null) goto L13;
    L16:
        boolean r4 = true;
    L17:
        if (r4 == false) goto L19;
        return false;
    L19:
        List r5 = r.U0(r1);
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.collections.List<com.yy.appbase.data.ImMessageDBBean>");
        if (r5.isEmpty() == false) goto L22;
        return false;
    L22:
        ArrayList r6 = new ArrayList();
        Iterator r7 = r5.iterator();
    L24:
        if (r7.hasNext() == false) goto L29;
        Object r8 = r7.next();
        if ((!s1.r(((ImMessageDBBean) r8).getClientSendTime(), System.currentTimeMillis())) == false) goto L24;
        r6.add(r8);
        goto L24
    L29:
        if (r5.isEmpty() == false) goto L31;
        return false;
    L31:
        LinkedHashMap r9 = new LinkedHashMap();
        Iterator r10 = r5.iterator();
    L33:
        if (r10.hasNext() == false) goto L38;
        Object r11 = r10.next();
        String r12 = ((ImMessageDBBean) r11).getSessionId();
        Object r13 = r9.get(r12);
        if (r13 != null) goto L37;
        r13 = new ArrayList();
        r9.put(r12, r13);
    L37:
        ((List) r13).add(r11);
        goto L33
    L38:
        LinkedHashMap r14 = new LinkedHashMap();
        Iterator r15 = r9.entrySet().iterator();
    L40:
        if (r15.hasNext() == false) goto L48;
        Map.Entry r16 = (Map.Entry) r15.next();
        if (((List) r16.getValue()).size() < this.c.E1) goto L44;
        boolean r17 = true;
    L45:
        if (r17 == false) goto L40;
        r14.put(r16.getKey(), r16.getValue());
        goto L40
    L44:
        r17 = false;
        goto L45
    L48:
        if (r14.isEmpty() == false) goto L50;
        return false;
    L50:
        Iterator r18 = r14.values().iterator();
    L52:
        if (r18.hasNext() == false) goto L56;
        List r19 = (List) r18.next();
        if ((((ImMessageDBBean) r.t0(r19)).getClientSendTime() - ((ImMessageDBBean) r.h0(r19)).getClientSendTime()) >= 3600000) goto L52;
        return true;
    L56:
        return false;
    L13:
        if (r1.isEmpty() == true) goto L16;
        r4 = false;
    L7:
        r3 = null;
        goto L8
    }
}
