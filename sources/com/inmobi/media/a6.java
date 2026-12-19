package com.inmobi.media;

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class a6 extends Lambda implements Function1<g7, Unit> {
    public final /* synthetic */ b6 a;
    public final /* synthetic */ List<c6> b;

    public a6(b6 r1, List<c6> r2) {
        this.a = r1;
        this.b = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public Unit invoke(g7 r6) {
        g7 r7 = r6;
        Intrinsics.checkNotNullParameter(r7, "dbData");
        q7.a r0 = q7.a;
        String r1 = r7.a;
        Intrinsics.checkNotNullParameter(r1, "fileName");
        c6 r2 = null;
        Iterator<WeakReference<rb>> r3 = q7.b.iterator();     // Catch: Exception -> L13
    L4:
        if (r3.hasNext() == false) goto L15;
        rb r4 = r3.next().get();     // Catch: Exception -> L13
        if (r4 != null) goto L9;
        String r5 = null;
    L11:
        if (Intrinsics.c(r5, r1) == false) goto L4;
        boolean r8 = true;
    L16:
        if (r8 == true) goto L33;
        this.a.getClass();
        String r9 = r7.a;
        Intrinsics.checkNotNullParameter(r9, "filePath");
        File r10 = new File(r9);
        if (r10.exists() == true) goto L20;
    L25:
        String r11 = null;
    L26:
        if (r11 == null) goto L29;
        JSONObject r12 = new JSONObject(r11);
        JSONObject r13 = r12.getJSONObject("vitals");
        JSONArray r14 = r12.getJSONArray("log");
        Intrinsics.checkNotNullExpressionValue(r13, "vitals");
        Intrinsics.checkNotNullExpressionValue(r14, "logs");
        r2 = new c6(r13, r14, r7);
    L29:
        if (r2 == null) goto L33;
        this.b.add(r2);
        goto L33
    L20:
        if (r10.isFile() == false) goto L25;
        r11 = kotlin.io.g.k(r10, null, 1, null);     // Catch: Exception -> L24
    L24:
        Intrinsics.o("error while reading - ", r9);
    L33:
        return Unit.a;
    L9:
        r5 = r4.j;     // Catch: Exception -> L13
    L15:
        r8 = false;
    L13:
        e = move-exception;
        w5.a.a(new g2(e));
        goto L15
    }
}
