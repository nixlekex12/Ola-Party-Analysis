package com.yy.base.bridge;

import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class LoadSoCallback$reportLoadSoError$2$1 extends Lambda implements Function1<File, Boolean> {
    public static final LoadSoCallback$reportLoadSoError$2$1 INSTANCE = null;

    static {
        INSTANCE = new LoadSoCallback$reportLoadSoError$2$1();
    }

    LoadSoCallback$reportLoadSoError$2$1() {
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@NotNull File r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        return Boolean.valueOf(r2.isFile());
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(File r1) {
        return invoke2(r1);
    }
}
