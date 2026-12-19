package com.yy.im.recharge.base;

import com.yy.framework.core.ui.AbstractWindow;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c implements b {

    @NotNull
    private final Set<b> a;

    public c() {
        this.a = new LinkedHashSet();
    }

    public void a(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a.add(r2);
    }

    @Override // com.yy.im.recharge.base.b
    public void onWindowAttach(@NotNull AbstractWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "window");
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((b) r0.next()).onWindowAttach(r3);
        goto L4
    }

    @Override // com.yy.im.recharge.base.b
    public void onWindowDetach(@NotNull AbstractWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "window");
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((b) r0.next()).onWindowDetach(r3);
        goto L4
    }

    @Override // com.yy.im.recharge.base.b
    public void onWindowHidden(@NotNull AbstractWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "window");
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((b) r0.next()).onWindowHidden(r3);
        goto L4
    }

    @Override // com.yy.im.recharge.base.b
    public void onWindowShown(@NotNull AbstractWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "window");
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((b) r0.next()).onWindowShown(r3);
        goto L4
    }
}
