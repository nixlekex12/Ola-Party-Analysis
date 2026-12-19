package com.yy.base.fdutils;

import java.nio.file.Files;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ Path a(Path r0) {
        return Files.readSymbolicLink(r0);
    }
}
