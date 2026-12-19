package com.iab.omid.library.bytedance2.processor;

import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class d implements a {
    private final int[] a;

    public d() {
        this.a = new int[2];
    }

    private void a(ViewGroup r3, JSONObject r4, a.InterfaceC0540a r5, boolean r6) {
        int r0 = 0;
    L4:
        if (r0 >= r3.getChildCount()) goto L6;
        r5.a(r3.getChildAt(r0), this, r4, r6);
        r0 = r0 + 1;
        goto L4
    }

    @TargetApi(21)
    private void b(ViewGroup r6, JSONObject r7, a.InterfaceC0540a r8, boolean r9) {
        HashMap r0 = new HashMap();
        int r1 = 0;
    L4:
        if (r1 >= r6.getChildCount()) goto L9;
        View r2 = r6.getChildAt(r1);
        ArrayList r3 = (ArrayList) r0.get(Float.valueOf(r2.getZ()));
        if (r3 != null) goto L8;
        r3 = new ArrayList();
        r0.put(Float.valueOf(r2.getZ()), r3);
    L8:
        r3.add(r2);
        r1 = r1 + 1;
        goto L4
    L9:
        ArrayList r10 = new ArrayList(r0.keySet());
        Collections.sort(r10);
        Iterator r11 = r10.iterator();
    L11:
        if (r11.hasNext() == false) goto L16;
        Iterator r4 = ((ArrayList) r0.get((Float) r11.next())).iterator();
    L14:
        if (r4.hasNext() == false) goto L11;
        r8.a((View) r4.next(), this, r7, r9);
        goto L14
    }

    @Override // com.iab.omid.library.bytedance2.processor.a
    public JSONObject a(View r5) {
        if (r5 == null) goto L5;
        int r1 = r5.getWidth();
        int r2 = r5.getHeight();
        r5.getLocationOnScreen(this.a);
        int[] r6 = this.a;
        return com.iab.omid.library.bytedance2.utils.c.a(r6[0], r6[1], r1, r2);
    L5:
        return com.iab.omid.library.bytedance2.utils.c.a(0, 0, 0, 0);
    }

    @Override // com.iab.omid.library.bytedance2.processor.a
    public void a(View r2, JSONObject r3, a.InterfaceC0540a r4, boolean r5, boolean r6) {
        if ((r2 instanceof ViewGroup) == true) goto L5;
        return;
    L5:
        ViewGroup r7 = (ViewGroup) r2;
        if (r5 == false) goto L9;
        b(r7, r3, r4, r6);
        return;
    L9:
        a(r7, r3, r4, r6);
    }
}
