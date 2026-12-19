package com.vk.sdk;

import java.util.HashMap;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static final HashMap<Long, d> sRegisteredObjects = null;
    private long mRegisteredObjectId;

    static {
        sRegisteredObjects = new HashMap();
    }

    public d() {
    }

    public static d getRegisteredObject(long r1) {
        return sRegisteredObjects.get(Long.valueOf(r1));
    }

    public long registerObject() {
        if (sRegisteredObjects.containsKey(Long.valueOf(this.mRegisteredObjectId)) == true) goto L5;
        Random r0 = new Random();
    L7:
        long r1 = r0.nextLong();
        HashMap<Long, d> r3 = sRegisteredObjects;
        if (r3.containsKey(Long.valueOf(r1)) == true) goto L7;
        if (r1 == 0) goto L7;
        r3.put(Long.valueOf(r1), this);
        this.mRegisteredObjectId = r1;
        return r1;
    L5:
        return this.mRegisteredObjectId;
    }

    public void unregisterObject() {
        sRegisteredObjects.remove(Long.valueOf(this.mRegisteredObjectId));
        this.mRegisteredObjectId = 0;
    }
}
