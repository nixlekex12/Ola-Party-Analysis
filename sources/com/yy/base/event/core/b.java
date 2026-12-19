package com.yy.base.event.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private int a;
    private List<Object> b;
    private Map<String, Object> c;

    public b() {
        this.b = new ArrayList();
        this.c = new HashMap();
        this.a = 0;
    }

    public void a(Object r2) {
        this.b.add(r2);
    }

    public void b(Object... r2) {
        Collections.addAll(this.b, r2);
    }

    @Nullable
    public <T> T c(int r3) {
        if (this.b.size() <= r3) goto L13;
        if (r3 < 0) goto L14;
        return (T) this.b.get(r3);
    L7:
        e = move-exception;
        m.d("FrameWork_Event", "EventBundle getArgWithIndex failed : " + e.toString(), new Object[0]);
        return null;
    L14:
        return null;
    L13:
        return null;
    }

    @Nullable
    public <T> T d(String r3) {
        return (T) this.c.get(r3);
    L4:
        e = move-exception;
        m.d("FrameWork_Event", "EventBundle getArgWithKey failed : " + e.toString(), new Object[0]);
        return null;
    }

    public void e(@NonNull b r3) {
        this.b.addAll(r3.b);
        this.c.putAll(r3.c);
        int r0 = this.a;
        this.a = r3.a | r0;
    }

    public void f(@NonNull String r2, @Nullable Object r3) {
        if (this.c.put(r2, r3) != null) goto L6;
        a(r3);
        return;
    }
}
