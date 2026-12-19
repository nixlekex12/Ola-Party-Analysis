package androidx.activity.contextaware;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final Set<b> a;
    private volatile Context b;

    public a() {
        this.a = new CopyOnWriteArraySet();
    }

    public void a(@NonNull b r2) {
        if (this.b == null) goto L5;
        r2.a(this.b);
    L5:
        this.a.add(r2);
    }

    public void b() {
        this.b = null;
    }

    public void c(@NonNull Context r3) {
        this.b = r3;
        Iterator<b> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a(r3);
        goto L4
    }

    @Nullable
    public Context d() {
        return this.b;
    }

    public void e(@NonNull b r2) {
        this.a.remove(r2);
    }
}
