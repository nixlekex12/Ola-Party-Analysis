package com.yy.base.fdutils;

import java.nio.file.Files;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ boolean a(Path r0) {
        return Files.isSymbolicLink(r0);
    }
}
