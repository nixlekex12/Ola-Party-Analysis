package com.yy.hiyo.channel.component.textgroup;

import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    static {
    }

    public static boolean a(long r0, int r2) {
        return com.yy.hiyo.channel.base.db.a.c(r0, r2);
    }

    public static boolean b(BaseImMsg r2, int r3) {
        List<MsgSection> r4 = r2.getSections();
        if (r4 != null) goto L5;
    L14:
        return false;
    L5:
        if (r4.isEmpty() == true) goto L14;
        Iterator<MsgSection> r5 = r4.iterator();
    L9:
        if (r5.hasNext() == false) goto L14;
        if (r5.next().getType() != r3) goto L9;
        return true;
    }

    public static int c(BaseImMsg r1) {
        List<MsgSection> r2 = r1.getSections();
        if (r2 != null) goto L5;
        return -1;
    L5:
        if (r2.isEmpty() == false) goto L8;
        return -1;
    L8:
        return r2.get(0).getType();
    }
}
