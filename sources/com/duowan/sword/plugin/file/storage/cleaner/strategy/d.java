package com.duowan.sword.plugin.file.storage.cleaner.strategy;

import com.duowan.sword.plugin.s;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d implements c {

    @NotNull
    private final List<b> a;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull List<? extends b> r2) {
        Intrinsics.checkNotNullParameter(r2, "cleanStrategies");
        this.a = r2;
    }

    @Override // com.duowan.sword.plugin.file.storage.cleaner.strategy.c
    public void a(@NotNull File r3) {
        Intrinsics.checkNotNullParameter(r3, "file");
        r3.setLastModified(System.currentTimeMillis());
        s.f("FileStorageCleaner", " extendLife: " + r3.getAbsolutePath(), new Object[0]);
    }

    @Override // com.duowan.sword.plugin.file.storage.cleaner.strategy.c
    public void b() {
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((b) r0.next()).b();
        goto L4
    }
}
