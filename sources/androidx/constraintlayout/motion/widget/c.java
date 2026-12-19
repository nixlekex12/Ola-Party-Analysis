package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static int f = -1;
    int a;
    int b;
    String c;
    protected int d;
    HashMap<String, ConstraintAttribute> e;

    static {
    }

    public c() {
        int r0 = f;
        this.a = r0;
        this.b = r0;
    }

    public abstract void a(HashMap<String, r> r1);

    abstract void b(HashSet<String> r1);

    abstract void c(Context r1, AttributeSet r2);

    boolean d(String r2) {
        String r0 = this.c;
        if (r0 == null) goto L8;
        if (r2 != null) goto L7;
        return false;
    L7:
        return r2.matches(r0);
    L8:
        return false;
    }

    public void e(HashMap<String, Integer> r1) {
    }
}
