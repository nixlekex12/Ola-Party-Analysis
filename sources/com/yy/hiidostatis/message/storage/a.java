package com.yy.hiidostatis.message.storage;

import android.content.Context;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.inner.implementation.TaskData;
import com.yy.hiidostatis.inner.implementation.e;
import com.yy.hiidostatis.message.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a implements f {
    private Context a;
    private e b;

    /* JADX INFO: renamed from: com.yy.hiidostatis.message.storage.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C1028a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[StatisContent.Priority.values().length];
            a = r0;
            r0[StatisContent.Priority.PRIORITY_LOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[StatisContent.Priority.PRIORITY_NORMAL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[StatisContent.Priority.PRIORITY_HIGH.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public a(Context r1, e r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.yy.hiidostatis.message.f
    public int a(List<StatisContent> r11) {
        ArrayList r0 = new ArrayList();
        HashMap r1 = new HashMap();
        Iterator<StatisContent> r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L22;
        StatisContent r2 = r12.next();
        TaskData r3 = new TaskData(r2.l());
        r3.setContent(r2.c());
        r3.setDataId(r2.o());
        r3.setVerifyMd5(r3.createVerifyMd5());
        r3.setAid(r2.m());
        r3.setCrepid(r2.n());
        int r4 = C1028a.a[r2.p().ordinal()];
        if (r4 != 1) goto L8;
        long r6 = System.currentTimeMillis() - 3600000;
    L15:
        r3.setOrder(r6);
    L16:
        Integer r5 = (Integer) r1.get(r2.l());
        String r7 = r2.l();
        if (r5 != null) goto L19;
        int r8 = 1;
    L20:
        r1.put(r7, r8);
        r0.add(r3);
        goto L4
    L19:
        r8 = Integer.valueOf(r5.intValue() + 1);
        goto L20
    L8:
        if (r4 != 2) goto L10;
        r6 = System.currentTimeMillis();
        goto L15
    L10:
        if (r4 != 3) goto L16;
        r6 = System.currentTimeMillis() + 86400000;
        goto L15
    L22:
        return this.b.j(this.a, r0, r1);
    }

    @Override // com.yy.hiidostatis.message.f
    public int b(List<StatisContent> r6) {
        ArrayList r0 = new ArrayList();
        Iterator<StatisContent> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L7;
        StatisContent r1 = r7.next();
        TaskData r2 = new TaskData(r1.l());
        r2.setContent(r1.c());
        r2.setDataId(r1.o());
        r2.setVerifyMd5(r2.createVerifyMd5());
        r2.setAid(r1.m());
        r2.setCrepid(r1.n());
        r0.add(r2);
        goto L4
    L7:
        return this.b.b(this.a, r0);
    }
}
