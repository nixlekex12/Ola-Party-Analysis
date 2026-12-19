package com.yy.hiyo.camera.album.extensions;

import android.widget.EditText;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class v {
    @NotNull
    public static final String a(@NotNull EditText r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return kotlin.text.h.f1(r1.getText().toString()).toString();
    }
}
