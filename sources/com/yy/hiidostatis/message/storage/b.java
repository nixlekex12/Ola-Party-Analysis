package com.yy.hiidostatis.message.storage;

import android.content.Context;
import com.huawei.hms.framework.common.ContainerUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.hiidostatis.inner.implementation.TaskData;
import com.yy.hiidostatis.inner.implementation.e;
import com.yy.hiidostatis.inner.util.n;
import com.yy.hiidostatis.message.c;
import com.yy.hiidostatis.message.g;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class b implements g {
    private final Context a;
    private final e b;
    private Set<String> c;
    private List<String> d;
    private c e;
    private final com.yy.hiidostatis.provider.b f;

    public b(Context r3, com.yy.hiidostatis.provider.b r4, e r5, c r6) {
        this.c = new HashSet(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        this.d = new LinkedList();
        this.a = r3;
        this.b = r5;
        this.e = r6;
        this.f = r4;
    }

    private com.yy.hiidostatis.message.bean.a d(TaskData r15) {
        String r10 = String.format(Locale.CHINA, "act=mbsdkdata&EC=%d&appkey=%s&item=%s", new Object[]{Integer.valueOf(r15.getTryTimes()), r15.getAppkey(), r15.getAct()});
    L10:
        e = move-exception;
        e.printStackTrace();
        return null;
    L5:
        if (r15.getCrepid() != this.e.b()) goto L7;
        String r0 = String.format(Locale.CHINA, "%s&%s=%d&%s=%d&hd_stime=%d", new Object[]{r15.getContent(), "hd_packid", Integer.valueOf(r15.getPackId()), "hd_remain", Integer.valueOf(r15.getRemain()), Long.valueOf(n.p())});     // Catch: UnsupportedEncodingException -> L10
    L8:
        return new com.yy.hiidostatis.message.bean.a(Collections.singletonList(r15), 1, r10, r0.getBytes("UTF-8"), r0.length());
    L7:
        r0 = String.format(Locale.CHINA, "%s&%s=%d&%s=%d&%s=%d&hd_stime=%d", new Object[]{r15.getContent(), "hd_packid", Integer.valueOf(r15.getPackId()), "hd_curpid", Integer.valueOf(this.e.b()), "hd_remain", Integer.valueOf(r15.getRemain()), Long.valueOf(n.p())});     // Catch: UnsupportedEncodingException -> L10
        goto L8
    }

    private com.yy.hiidostatis.message.bean.a e(List<TaskData> r10) {
        long r2 = n.p();     // Catch: UnsupportedEncodingException -> L12
        StringBuilder r4 = new StringBuilder();     // Catch: UnsupportedEncodingException -> L12
        r4.append("[");     // Catch: UnsupportedEncodingException -> L12
        Iterator<TaskData> r6 = r10.iterator();     // Catch: UnsupportedEncodingException -> L12
    L5:
        if (r6.hasNext() == false) goto L10;
        TaskData r7 = r6.next();     // Catch: UnsupportedEncodingException -> L12
        r4.append("\"");     // Catch: UnsupportedEncodingException -> L12
        r4.append(r7.getContent());     // Catch: UnsupportedEncodingException -> L12
        r4.append(ContainerUtils.FIELD_DELIMITER);     // Catch: UnsupportedEncodingException -> L12
        r4.append("hd_packid");     // Catch: UnsupportedEncodingException -> L12
        r4.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: UnsupportedEncodingException -> L12
        r4.append(r7.getPackId());     // Catch: UnsupportedEncodingException -> L12
        r4.append(ContainerUtils.FIELD_DELIMITER);     // Catch: UnsupportedEncodingException -> L12
        r4.append("hd_remain");     // Catch: UnsupportedEncodingException -> L12
        r4.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: UnsupportedEncodingException -> L12
        r4.append(r7.getRemain());     // Catch: UnsupportedEncodingException -> L12
        if (r7.getCrepid() == this.e.b()) goto L9;
        r4.append(ContainerUtils.FIELD_DELIMITER);     // Catch: UnsupportedEncodingException -> L12
        r4.append("hd_curpid");     // Catch: UnsupportedEncodingException -> L12
        r4.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: UnsupportedEncodingException -> L12
        r4.append(this.e.b());     // Catch: UnsupportedEncodingException -> L12
    L9:
        r4.append("&hd_stime=");     // Catch: UnsupportedEncodingException -> L12
        r4.append(r2);     // Catch: UnsupportedEncodingException -> L12
        r4.append("\",");     // Catch: UnsupportedEncodingException -> L12
        goto L5
    L10:
        r4.setLength(r4.length() - 1);     // Catch: UnsupportedEncodingException -> L12
        r4.append("]");     // Catch: UnsupportedEncodingException -> L12
        return new com.yy.hiidostatis.message.bean.a(r10, r10.size(), "act=mbsdkdata", r4.toString().getBytes("UTF-8"), r4.length());
    L12:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    @Override // com.yy.hiidostatis.message.g
    public void a(List<TaskData> r6) {
        if (r6 == null) goto L13;
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L9
        Iterator<TaskData> r7 = r6.iterator();     // Catch: Throwable -> L9
    L5:
        if (r7.hasNext() == false) goto L7;
        TaskData r1 = r7.next();     // Catch: Throwable -> L9
        r0.add(new String[]{r1.getAct(), r1.getDataId()});     // Catch: Throwable -> L9
        goto L5
    L7:
        this.b.i(this.a, r0);     // Catch: Throwable -> L9
        return;
    L14:
        return;
    }

    @Override // com.yy.hiidostatis.message.g
    public com.yy.hiidostatis.message.bean.a b(int r4) {
        List<TaskData> r5 = this.b.c(this.a, r4);
        if (r5 != null) goto L5;
    L12:
        com.yy.hiidostatis.inner.util.log.c.a("data is null,end send. ", new Object[0]);
        return null;
    L5:
        if (r5.isEmpty() == true) goto L12;
        if (r5.size() != 1) goto L11;
        return d(r5.get(0));
    L11:
        return e(r5);
    }

    @Override // com.yy.hiidostatis.message.g
    public void c(List<TaskData> r3) {
        if (r3 == null) goto L13;
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L9
        Iterator<TaskData> r4 = r3.iterator();     // Catch: Throwable -> L9
    L5:
        if (r4.hasNext() == false) goto L7;
        r0.add(r4.next().getDataId());     // Catch: Throwable -> L9
        goto L5
    L7:
        this.b.h(this.a, r0);     // Catch: Throwable -> L9
        return;
    L14:
        return;
    }
}
