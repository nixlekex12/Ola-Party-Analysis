package com.hiyo.netquality.diagno.tester;

import com.hiyo.netquality.diagno.tester.BaseTestResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public interface a<T extends BaseTestResult> {
    @NotNull
    T executeTest(@NotNull String r1);
}
