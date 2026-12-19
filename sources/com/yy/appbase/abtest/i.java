package com.yy.appbase.abtest;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface i extends k {

    public static final class a {
        @NotNull
        public static String a(@NotNull i r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "key");
            return "";
        }
    }

    @NotNull
    String getHiidoValue();

    @NotNull
    String getValue(@NotNull String r1);
}
