package co.touchlab.stately.concurrency;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class a {
    private final long a;

    public a() {
        this.a = Thread.currentThread().getId();
    }

    public final boolean a() {
        if (this.a != Thread.currentThread().getId()) goto L5;
        return true;
    L5:
        return false;
    }
}
