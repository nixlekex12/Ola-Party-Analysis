package com.yy.hiidostatis.message.module.sessionreport;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    a a;
    String b;
    Number c;
    Map<String, String> d;
    Map<String, String> e;

    public e(a r1, String r2, Number r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    String a() {
        Map<String, String> r0 = this.d;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.isEmpty() == true) goto L16;
        StringBuilder r1 = new StringBuilder();
        ArrayList r2 = new ArrayList(this.d.keySet());
        Collections.sort(r2);
        Iterator r3 = r2.iterator();
    L9:
        if (r3.hasNext() == false) goto L11;
        String r4 = (String) r3.next();
        r1.append(r4);
        r1.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r1.append(this.d.get(r4));
        r1.append(",");
        goto L9
    L11:
        r1.setLength(r1.length() - 1);
        return r1.toString();
    L16:
        return "";
    }
}
