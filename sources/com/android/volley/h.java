package com.android.volley;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public final int a;
    public final byte[] b;

    @Nullable
    public final Map<String, String> c;

    @Nullable
    public final List<e> d;
    public final boolean e;
    public final long f;

    private h(int r1, byte[] r2, @Nullable Map<String, String> r3, @Nullable List<e> r4, boolean r5, long r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        if (r4 != null) goto L5;
        List<e> r7 = null;
    L6:
        this.d = r7;
        this.e = r5;
        this.f = r6;
        return;
    L5:
        r7 = Collections.unmodifiableList(r4);
        goto L6
    }

    @Deprecated
    public h(int r9, byte[] r10, @Nullable Map<String, String> r11, boolean r12, long r13) {
        this(r9, r10, r11, a(r11), r12, r13);
    }

    public h(int r9, byte[] r10, boolean r11, long r12, @Nullable List<e> r14) {
        this(r9, r10, b(r14), r14, r11, r12);
    }

    @Deprecated
    public h(byte[] r8, @Nullable Map<String, String> r9) {
        this(CrashConfig.DEFAULT_MAX_NO_OF_LINES, r8, r9, false, 0);
    }

    @Nullable
    private static List<e> a(@Nullable Map<String, String> r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if (r4.isEmpty() == true) goto L8;
        ArrayList r0 = new ArrayList(r4.size());
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
    L11:
        if (r5.hasNext() == false) goto L13;
        Map.Entry<String, String> r1 = r5.next();
        r0.add(new e(r1.getKey(), r1.getValue()));
        goto L11
    L13:
        return r0;
    L8:
        return Collections.emptyList();
    }

    @Nullable
    private static Map<String, String> b(@Nullable List<e> r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.isEmpty() == true) goto L8;
        TreeMap r0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator<e> r4 = r3.iterator();
    L11:
        if (r4.hasNext() == false) goto L13;
        e r1 = r4.next();
        r0.put(r1.a(), r1.b());
        goto L11
    L13:
        return r0;
    L8:
        return Collections.emptyMap();
    }
}
