package com.yy.base.activity;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final b a = null;

    @NotNull
    private static final List<a> b = null;

    public interface a {
        void onActivityResult(int r1, int r2, @Nullable Intent r3);
    }

    static {
        a = new b();
        b = new ArrayList();
    }

    private b() {
    }

    @JvmStatic
    public static final void a() {
        b.clear();
    }

    @JvmStatic
    public static final void b(int r2, int r3, @Nullable Intent r4) {
        Iterator<T> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((a) r0.next()).onActivityResult(r2, r3, r4);
        goto L4
    }
}
