package com.bytedance.sdk.component.widget;

import com.bytedance.sdk.component.utils.Ju;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    public static boolean pvs(List<String> r2, String r3) {
        if (r2 != null) goto L5;
    L17:
        return false;
    L5:
        if (r2.isEmpty() == true) goto L17;
        Iterator<String> r4 = r2.iterator();
    L9:
        if (r4.hasNext() == false) goto L17;
        if (Pattern.matches(r4.next(), r3) == false) goto L9;
        return true;
    L15:
        th = move-exception;
        Ju.icD(th.toString());
        goto L9
    }
}
