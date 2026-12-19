package com.facebook;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public interface l<RESULT> {
    void a(@NotNull FacebookException r1);

    void onCancel();

    void onSuccess(RESULT r1);
}
