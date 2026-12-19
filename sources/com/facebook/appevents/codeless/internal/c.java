package com.facebook.appevents.codeless.internal;

import android.util.Log;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;
    private static final String b = null;
    private static Class<?> c;

    static {
        a = new c();
        b = c.class.getCanonicalName();
    }

    private c() {
    }

    @JvmStatic
    public static final void a() {
        d("UnityFacebookSDKPlugin", "CaptureViewHierarchy", "");
    }

    private final Class<?> b() {
        Class<?> r0 = Class.forName("com.unity3d.player.UnityPlayer");
        Intrinsics.checkNotNullExpressionValue(r0, "forName(UNITY_PLAYER_CLASS)");
        return r0;
    }

    @JvmStatic
    public static final void c(@Nullable String r2) {
        d("UnityFacebookSDKPlugin", "OnReceiveMapping", r2);
    }

    @JvmStatic
    public static final void d(@Nullable String r10, @Nullable String r11, @Nullable String r12) {
    L16:
        e = move-exception;
        Log.e(b, "Failed to send message to Unity", e);
        return;
    L4:
        if (c != null) goto L6;
        c = a.b();     // Catch: Exception -> L16
    L6:
        Class<?> r1 = c;     // Catch: Exception -> L16
        if (r1 == null) goto L14;
        Method r0 = r1.getMethod("UnitySendMessage", new Class[]{String.class, String.class, String.class});     // Catch: Exception -> L16
        Class<?> r2 = c;     // Catch: Exception -> L16
        if (r2 == null) goto L12;
        r0.invoke(r2, new Object[]{r10, r11, r12});     // Catch: Exception -> L16
        return;
    L12:
        Intrinsics.x("unityPlayer");     // Catch: Exception -> L16
        throw null;     // Catch: Exception -> L16
    L14:
        Intrinsics.x("unityPlayer");     // Catch: Exception -> L16
        throw null;     // Catch: Exception -> L16
    }
}
