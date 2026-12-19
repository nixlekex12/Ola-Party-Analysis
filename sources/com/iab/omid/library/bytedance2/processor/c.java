package com.iab.omid.library.bytedance2.processor;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.utils.e;
import com.iab.omid.library.bytedance2.utils.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c implements a {
    private final a a;

    public c(a r1) {
        this.a = r1;
    }

    @NonNull
    ArrayList<View> a() {
        ArrayList<View> r0 = new ArrayList();
        com.iab.omid.library.bytedance2.internal.c r1 = com.iab.omid.library.bytedance2.internal.c.c();
        if (r1 == null) goto L21;
        Collection<com.iab.omid.library.bytedance2.adsession.a> r2 = r1.a();
        IdentityHashMap r3 = new IdentityHashMap((r2.size() * 2) + 3);
        Iterator<com.iab.omid.library.bytedance2.adsession.a> r4 = r2.iterator();
    L6:
        if (r4.hasNext() == false) goto L21;
        View r5 = r4.next().c();
        if (r5 == null) goto L6;
        if (h.e(r5) == false) goto L6;
        View r6 = r5.getRootView();
        if (r6 == null) goto L6;
        if (r3.containsKey(r6) == true) goto L6;
        r3.put(r6, r6);
        float r7 = h.c(r6);
        int r8 = r0.size();
    L16:
        if (r8 <= 0) goto L20;
        if (h.c(r0.get(r8 - 1)) <= r7) goto L20;
        r8 = r8 - 1;
    L20:
        r0.add(r8, r6);
    L21:
        return r0;
    }

    @Override // com.iab.omid.library.bytedance2.processor.a
    public JSONObject a(View r2) {
        JSONObject r3 = com.iab.omid.library.bytedance2.utils.c.a(0, 0, 0, 0);
        com.iab.omid.library.bytedance2.utils.c.a(r3, e.a());
        return r3;
    }

    @Override // com.iab.omid.library.bytedance2.processor.a
    public void a(View r2, JSONObject r3, a.InterfaceC0540a r4, boolean r5, boolean r6) {
        Iterator<View> r7 = a().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r4.a(r7.next(), this.a, r3, r6);
        goto L4
    }
}
