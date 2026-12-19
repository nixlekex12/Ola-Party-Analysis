package com.hiyo.netquality.detect.recorder;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b {
    private final int a;

    @NotNull
    private final DataQueue b;

    public b(int r2) {
        this.a = r2;
        this.b = new DataQueue(r2);
    }

    public int a(int r3) {
        int r1 = 0;
        if (this.b.size() >= this.a) goto L5;
        return 0;
    L5:
        monitor-enter(this);
        Iterator<Integer> r4 = this.b.iterator();     // Catch: Throwable -> L14
    L8:
        if (r4.hasNext() == false) goto L10;
        r1 = r1 + r4.next().intValue();     // Catch: Throwable -> L14
        goto L8
    L10:
        Unit r5 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r1 / this.a;
    L14:
        th = move-exception;
        throw th;
    }

    public void b(int r1, int r2) {
        monitor-enter(this);
        this.b.addFirst(Integer.valueOf(r2));     // Catch: Throwable -> L6
        Unit r3 = Unit.a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
