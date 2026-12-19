package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i0 {

    @NotNull
    private final List<f0> a;

    public i0() {
        this.a = new ArrayList();
    }

    public final void a(@Nullable f0 r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.a.contains(r2) == true) goto L8;
        this.a.add(r2);
        return;
    }

    public final void b() {
        this.a.clear();
    }

    public final void c(int r3) {
        Iterator<f0> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a(r3);
        goto L4
    }

    public final void d(@Nullable f0 r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.a.contains(r2) == false) goto L8;
        this.a.remove(r2);
        return;
    }
}
