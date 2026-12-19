package androidx.databinding;

import android.util.Log;
import android.view.View;
import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class MergedDataBinderMapper extends e {
    private Set<Class<? extends e>> a;
    private List<e> b;
    private List<String> c;

    public MergedDataBinderMapper() {
        this.a = new HashSet();
        this.b = new CopyOnWriteArrayList();
        this.c = new CopyOnWriteArrayList();
    }

    private boolean e() {
        Iterator<String> r2 = this.c.iterator();
        boolean r3 = false;
    L4:
        if (r2.hasNext() == false) goto L16;
        String r4 = r2.next();
        Class<?> r5 = Class.forName(r4);     // Catch: InstantiationException -> L10 IllegalAccessException -> L12 ClassNotFoundException -> L15
        if (e.class.isAssignableFrom(r5) == false) goto L4;
        d((e) r5.newInstance());     // Catch: InstantiationException -> L10 IllegalAccessException -> L12 ClassNotFoundException -> L15
        this.c.remove(r4);     // Catch: InstantiationException -> L10 IllegalAccessException -> L12 ClassNotFoundException -> L15
        goto L4
    L9:
        r3 = true;
    L12:
        e = e;
        StringBuilder r6 = new StringBuilder();
    L14:
        r6.append("unable to add feature mapper for ");
        r6.append(r4);
        Log.e("MergedDataBinderMapper", r6.toString(), e);
    L10:
        e = e;
        r6 = new StringBuilder();
        goto L14
    L16:
        return r3;
    }

    @Override // androidx.databinding.e
    public ViewDataBinding b(f r3, View r4, int r5) {
        Iterator<e> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        ViewDataBinding r1 = r0.next().b(r3, r4, r5);
        if (r1 == null) goto L4;
        return r1;
    L9:
        if (e() == true) goto L11;
        return null;
    L11:
        return b(r3, r4, r5);
    }

    @Override // androidx.databinding.e
    public ViewDataBinding c(f r3, View[] r4, int r5) {
        Iterator<e> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        ViewDataBinding r1 = r0.next().c(r3, r4, r5);
        if (r1 == null) goto L4;
        return r1;
    L9:
        if (e() == true) goto L11;
        return null;
    L11:
        return c(r3, r4, r5);
    }

    public void d(e r3) {
        Class<?> r0 = r3.getClass();
        if (this.a.add((Class<? extends e>) r0) == false) goto L8;
        this.b.add(r3);
        Iterator<e> r4 = r3.a().iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        d(r4.next());
        goto L6
    L10:
        return;
    }
}
