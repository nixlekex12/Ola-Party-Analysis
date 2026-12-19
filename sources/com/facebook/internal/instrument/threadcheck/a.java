package com.facebook.internal.instrument.threadcheck;

import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class a {

    @NotNull
    public static final a a = null;
    private static final String b = null;
    private static boolean c;

    static {
        a = new a();
        b = a.class.getCanonicalName();
    }

    private a() {
    }

    @JvmStatic
    public static final void a() {
        c = true;
    }
}
