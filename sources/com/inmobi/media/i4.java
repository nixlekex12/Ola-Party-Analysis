package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.v1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i4<T extends v1> extends u1<T> {
    public i4(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "tableName");
        Intrinsics.checkNotNullParameter(r3, "tableSchema");
        super(r2, r3);
    }

    public final void a(int r10) {
        List r11 = u1.a(this, null, null, null, null, "ts ASC", Integer.valueOf(r10), 15, null);
        ArrayList r0 = new ArrayList();
        Iterator r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L14;
        v1 r1 = (v1) r12.next();
        Intrinsics.checkNotNullExpressionValue("i4", "TAG");
        Integer r2 = null;
        if (r1 != null) goto L8;
        Integer r3 = null;
    L9:
        Intrinsics.o("Deleting event with id: ", r3);
        if (r1 == null) goto L13;
        r2 = Integer.valueOf(r1.c);
    L13:
        r0.add(r2);
        goto L4
    L8:
        r3 = Integer.valueOf(r1.c);
        goto L9
    L14:
        ArrayList r13 = new ArrayList();
        Iterator r4 = r0.iterator();
    L16:
        if (r4.hasNext() == false) goto L20;
        Integer r5 = (Integer) r4.next();
        if (r5 == null) goto L16;
        r13.add(r5);
        goto L16
    L20:
        a(r13);
    }

    public final void a(long r5) {
        a("ts<?", new String[]{String.valueOf(System.currentTimeMillis() - (r5 * ((long) 1000)))});
        Intrinsics.checkNotNullExpressionValue("i4", "TAG");
    }

    public final void a(@NotNull List<Integer> r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIdList");
        if (r5.isEmpty() == false) goto L5;
        return;
    L5:
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
        int r2 = r5.size() - 1;
        if (r2 <= 0) goto L11;
    L7:
        int r3 = r1 + 1;
        r0.append(r5.get(r1));
        r0.append(",");
        if (r3 >= r2) goto L11;
        r1 = r3;
    L11:
        r0.append(r5.get(r5.size() - 1));
        int r6 = u1.a(this, "id IN (" + r0 + ')', null, 2, null);
        Intrinsics.checkNotNullExpressionValue("i4", "TAG");
        Intrinsics.o("Deleted Count: ", Integer.valueOf(r6));
    }

    public final boolean a(long r8, long r10) {
        Intrinsics.checkNotNullExpressionValue("i4", "TAG");
        TimeUnit r0 = TimeUnit.MILLISECONDS;
        long r1 = r0.toSeconds(System.currentTimeMillis()) + r8;
        List<T> r9 = b(1);
        if ((!r9.isEmpty()) == false) goto L7;
        Object r11 = ((ArrayList) r9).get(0);
        Intrinsics.e(r11);
        if ((r1 - r0.toSeconds(((v1) r11).b)) < r10) goto L7;
        return true;
    L7:
        return false;
    }

    public final int b() {
        return u1.b(this, null, null, null, null, null, null, 63, null);
    }

    @NotNull
    public final List<T> b(int r12) {
        Intrinsics.checkNotNullExpressionValue("i4", "TAG");
        List r13 = u1.a(this, null, null, null, null, "ts ASC", Integer.valueOf(r12), 15, null);
        ArrayList r0 = new ArrayList();
        Iterator r14 = r13.iterator();
    L4:
        if (r14.hasNext() == false) goto L8;
        v1 r1 = (v1) r14.next();
        if (r1 == null) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    public final boolean b(long r9) {
        List<T> r1 = b(1);
        if ((!r1.isEmpty()) == false) goto L7;
        TimeUnit r2 = TimeUnit.MILLISECONDS;
        long r4 = System.currentTimeMillis();
        Object r3 = ((ArrayList) r1).get(0);
        Intrinsics.e(r3);
        if (r2.toSeconds(r4 - ((v1) r3).b) <= r9) goto L7;
        return true;
    L7:
        return false;
    }

    public final void c(long r4) {
        Context r0 = vc.d();
        if (r0 == null) goto L6;
        t6.b.a(r0, "batch_processing_info").b(Intrinsics.o(this.a, "_last_batch_process"), r4);
        return;
    }
}
