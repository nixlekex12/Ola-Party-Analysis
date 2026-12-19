package com.huawei.agconnect.core.a;

import com.huawei.agconnect.AGCInitFinishManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class a extends AGCInitFinishManager {
    private static final List<AGCInitFinishManager.AGCInitFinishCallback> a = null;

    static {
        a = new CopyOnWriteArrayList();
    }

    public a() {
    }

    public static void a() {
        Iterator<AGCInitFinishManager.AGCInitFinishCallback> r0 = a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onFinish();
        goto L4
    }

    @Override // com.huawei.agconnect.AGCInitFinishManager
    public void addAGCInitFinishCallback(AGCInitFinishManager.AGCInitFinishCallback r2) {
        if (r2 == null) goto L5;
        a.add(r2);
        return;
    }
}
