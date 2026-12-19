package com.duowan.sword.plugin.file.storage.cleaner.strategy;

import com.duowan.sword.plugin.s;
import java.io.File;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a extends b {
    public a(@NotNull String r2, boolean r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "parentDirPath");
        super(r2, r4, r3);
    }

    public /* synthetic */ a(String r1, boolean r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = true;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.duowan.sword.plugin.file.storage.cleaner.strategy.b
    protected void c() {
        Iterator<T> r0 = g().iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        File r1 = (File) r0.next();
        if (r1.isFile() == false) goto L4;
        if (r1.length() > 0) goto L4;
        com.duowan.sword.utils.b.c(r1);
        s.f("FileStorageCleaner", " delete file : " + r1.getAbsolutePath(), new Object[0]);
        goto L4
    }
}
