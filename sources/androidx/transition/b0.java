package androidx.transition;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b0 {
    public final Map<String, Object> a;
    public View b;
    final ArrayList<Transition> c;

    @Deprecated
    public b0() {
        this.a = new HashMap();
        this.c = new ArrayList();
    }

    public b0(@NonNull View r2) {
        this.a = new HashMap();
        this.c = new ArrayList();
        this.b = r2;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof b0) == false) goto L10;
        b0 r4 = (b0) r3;
        if (this.b == r4.b) goto L7;
        return false;
    L7:
        if (this.a.equals(r4.a) == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public String toString() {
        String r1 = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.b + "\n") + "    values:";
        Iterator<String> r2 = this.a.keySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        String r3 = r2.next();
        r1 = r1 + "    " + r3 + ": " + this.a.get(r3) + "\n";
        goto L4
    L6:
        return r1;
    }
}
