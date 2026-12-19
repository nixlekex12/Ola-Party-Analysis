package com.hago.kmmbase;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class PlatformUtils {

    @NotNull
    public static final PlatformUtils a = null;

    @NotNull
    private static final kotlin.j b = null;

    @NotNull
    private static final kotlin.j c = null;

    @NotNull
    private static final kotlin.j d = null;

    static {
        a = new PlatformUtils();
        b = kotlin.k.b(PlatformUtils$currentPlatform$2.INSTANCE);
        c = kotlin.k.b(PlatformUtils$isAndroid$2.INSTANCE);
        d = kotlin.k.b(PlatformUtils$isIOS$2.INSTANCE);
    }

    private PlatformUtils() {
    }

    public static final /* synthetic */ String a(PlatformUtils r0) {
        return r0.b();
    }

    private final String b() {
        return (String) b.getValue();
    }

    public final boolean c() {
        return ((Boolean) c.getValue()).booleanValue();
    }

    public final boolean d() {
        return ((Boolean) d.getValue()).booleanValue();
    }
}
