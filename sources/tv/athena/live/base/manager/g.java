package tv.athena.live.base.manager;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public class g {
    protected a a;
    protected d b;
    protected Map<Class<? extends tv.athena.live.base.arch.a>, tv.athena.live.base.arch.a> c;
    protected Map<Class<? extends tv.athena.live.base.arch.b>, tv.athena.live.base.arch.b> d;

    public g() {
        this.a = new a();
        this.b = new d();
        this.c = new HashMap();
        this.d = new HashMap();
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = tv.athena.live.basesdk.thunderblotwrapper.e.h.f(this);
        this.b.j(r0);
    }

    public d a() {
        return this.b;
    }

    public <T extends tv.athena.live.base.arch.b> T b(Class<T> r2) {
        return (T) this.d.get(r2);
    }

    protected void c() {
        Iterator<Class<? extends tv.athena.live.base.arch.a>> r0 = this.c.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Class<? extends tv.athena.live.base.arch.a> r1 = r0.next();
        tv.athena.live.base.arch.a r2 = this.c.get(r1);
        if (r2 == null) goto L4;
        r2.a();
        goto L4
    }

    protected void d(@NotNull List<f> r7) {
        int r0 = 0;
    L4:
        if (r0 >= r7.size()) goto L17;
        f r1 = r7.get(r0);
        if (r1 == null) goto L7;
        Class<? extends tv.athena.live.base.arch.a> r2 = r1.a();
        tv.athena.live.base.arch.a r3 = e.a(r2);
        if (r3 == null) goto L11;
        r3.b(this.b, r1.b());
        tv.athena.live.base.arch.b r4 = r3.getApi();
        this.d.put(r4.getApiKey(), r4);
        this.c.put(r2, r3);
    L11:
        r0 = r0 + 1;
        goto L4
    L7:
        Log.w("ComponentManager", "componentInfo is null, index:" + r0);
        return;
    }
}
