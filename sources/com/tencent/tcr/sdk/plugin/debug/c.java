package com.tencent.tcr.sdk.plugin.debug;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class c extends d {
    public final Map<String, String> a;
    public final Set<String> b;
    public final Set<String> c;

    public c(Context r2, @Nullable AttributeSet r3) {
        this(r2, null, 0);
    }

    public c(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new LinkedHashMap();
        this.b = new HashSet();
        this.c = new HashSet();
    }

    public void a(String r2, String r3, boolean r4, boolean r5) {
        this.a.put(r2, r3);
        if (r4 == false) goto L5;
        this.b.add(r2);
    L5:
        if (r5 == false) goto L7;
        this.c.add(r2);
    L7:
        Iterator<String> r6 = this.c.iterator();
    L9:
        if (r6.hasNext() == false) goto L11;
        String r7 = r6.next();
        String r8 = this.a.get(r7);
        this.a.remove(r7);
        this.a.put(r7, r8);
        goto L9
    L11:
        StringBuilder r9 = new StringBuilder();
        Iterator<Map.Entry<String, String>> r10 = this.a.entrySet().iterator();
    L13:
        if (r10.hasNext() == false) goto L19;
        Map.Entry<String, String> r11 = r10.next();
        String r12 = r11.getKey();
        if (this.b.contains(r12) == false) goto L17;
        r9.append(r11.getValue());
        String r13 = "\n";
    L18:
        r9.append(r13);
        goto L13
    L17:
        r9.append(r12);
        r9.append(": ");
        r9.append(r11.getValue());
        r13 = " \n";
        goto L18
    L19:
        setText(r9);
    }
}
