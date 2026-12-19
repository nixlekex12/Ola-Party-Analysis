package com.yy.socialplatform.platform.facebook;

import android.content.Context;
import com.google.android.gms.location.LocationRequest;
import com.yy.base.utils.p1;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
class a {
    protected Context a;
    protected i b;

    a(Context r1, i r2) {
        this.a = r1;
        this.b = r2;
    }

    public int a(int r2) {
        if (r2 != 200) goto L6;
        return 103;
    L6:
        if (r2 != 100) goto L9;
        return LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
    L9:
        if (r2 != 210) goto L12;
        return 106;
    L12:
        if (r2 != 110) goto L14;
        return 107;
    L14:
        return 108;
    }

    public Set<String> b(Set<String> r4) {
        HashSet r0 = new HashSet(r4);
        r0.addAll(Arrays.asList(new String[]{"id", "name"}));
        String r5 = p1.p("picture.height(%d).width(%d)", new Object[]{1080, 1080});
        if (r5 == null) goto L5;
        r0.add(r5);
    L5:
        return r0;
    }

    public void c() {
    }

    public void d() {
    }
}
