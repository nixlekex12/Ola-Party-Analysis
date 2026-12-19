package com.duowan.sword.plugin.file.storage.cleaner.strategy;

import com.duowan.sword.plugin.s;
import java.io.File;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class e extends b {
    private final int g;

    public e(@NotNull String r2, int r3, int r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "parentDirPath");
        super(r2, r3, r5);
        this.g = r4;
    }

    @Override // com.duowan.sword.plugin.file.storage.cleaner.strategy.b
    protected void c() {
        if (e().c() >= this.g) goto L5;
        return;
    L5:
        Iterator<T> r0 = g().iterator();
    L7:
        if (r0.hasNext() == false) goto L14;
        File r1 = (File) r0.next();
        if (r1.isFile() == false) goto L7;
        if (com.duowan.sword.plugin.file.storage.f.a.d(r1.lastModified(), d()) == false) goto L7;
        com.duowan.sword.utils.b.c(r1);
        s.f("FileStorageCleaner", " delete file : " + r1.getAbsolutePath(), new Object[0]);
        goto L7
    }
}
