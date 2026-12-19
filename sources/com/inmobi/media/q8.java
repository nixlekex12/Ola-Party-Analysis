package com.inmobi.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import androidx.annotation.RequiresApi;
import com.applovin.impl.c00;
import com.applovin.impl.e00;
import com.applovin.impl.f00;
import com.applovin.impl.g00;
import com.applovin.impl.h00;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class q8 {

    @NotNull
    public final Context a;

    @NotNull
    public final a b;
    public boolean c;

    @NotNull
    public final Object d;

    @RequiresApi
    @NotNull
    public final AudioAttributes e;

    @RequiresApi
    @Nullable
    public AudioFocusRequest f;

    @Nullable
    public AudioManager.OnAudioFocusChangeListener g;

    public interface a {
        void a();

        void b();

        void c();

        void d();
    }

    public q8(@NotNull Context r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "audioFocusListener");
        this.a = r2;
        this.b = r3;
        this.d = new Object();
        AudioAttributes r4 = new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build();
        Intrinsics.checkNotNullExpressionValue(r4, "Builder()\n        .setUs…M_MUSIC)\n        .build()");
        this.e = r4;
    }

    public static final void a(q8 r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 != (-2)) goto L5;
        Object r5 = r3.d;
        monitor-enter(r5);
        r3.c = true;     // Catch: Throwable -> L32
        Unit r0 = Unit.a;     // Catch: Throwable -> L32
    L29:
        monitor-exit(r5);
        r3.b.a();
        return;
    L32:
        th = move-exception;
        throw th;
    L5:
        if (r4 == (-1)) goto L19;
        if (r4 != 1) goto L41;
        Object r6 = r3.d;
        monitor-enter(r6);
    L16:
        th = move-exception;
        throw th;
    L11:
        if (r3.c == false) goto L13;
        r3.b.b();     // Catch: Throwable -> L16
    L13:
        r3.c = false;     // Catch: Throwable -> L16
        Unit r7 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(r6);
        return;
    L41:
        return;
    L19:
        r5 = r3.d;
        monitor-enter(r5);
        r3.c = false;     // Catch: Throwable -> L23
        Unit r1 = Unit.a;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    public final void a() {
        Object r0 = this.d;
        monitor-enter(r0);
        Object r1 = this.a.getSystemService("audio");     // Catch: Throwable -> L22
        if ((r1 instanceof AudioManager) == false) goto L7;
        AudioManager r2 = (AudioManager) r1;     // Catch: Throwable -> L22
    L8:
        if (r2 != null) goto L10;
    L19:
        Unit r3 = Unit.a;     // Catch: Throwable -> L22
        monitor-exit(r0);
        return;
    L10:
        if (Build.VERSION.SDK_INT < 26) goto L15;
        AudioFocusRequest r4 = this.f;     // Catch: Throwable -> L22
        if (r4 == null) goto L19;
        h00.a(r2, r4);     // Catch: Throwable -> L22
        goto L19
    L15:
        AudioManager.OnAudioFocusChangeListener r5 = this.g;     // Catch: Throwable -> L22
        if (r5 == null) goto L19;
        r2.abandonAudioFocus(r5);     // Catch: Throwable -> L22
        goto L19
    L7:
        r2 = null;
    L22:
        th = move-exception;
        throw th;
    }

    public final AudioManager.OnAudioFocusChangeListener b() {
        return new ij(this);
    }

    public final void c() {
        Object r0 = this.d;
        monitor-enter(r0);
        Object r1 = this.a.getSystemService("audio");     // Catch: Throwable -> L27
        if ((r1 instanceof AudioManager) == false) goto L7;
        AudioManager r2 = (AudioManager) r1;     // Catch: Throwable -> L27
    L8:
        if (r2 != null) goto L10;
        int r3 = 0;
    L20:
        Unit r4 = Unit.a;     // Catch: Throwable -> L27
        monitor-exit(r0);
        if (r3 != 1) goto L25;
        this.b.c();
        return;
    L25:
        this.b.d();
        return;
    L10:
        if (this.g != null) goto L13;
        this.g = b();     // Catch: Throwable -> L27
    L13:
        if (Build.VERSION.SDK_INT >= 26) goto L15;
        r3 = r2.requestAudioFocus(this.g, 3, 2);     // Catch: Throwable -> L27
        goto L20
    L15:
        if (this.f != null) goto L17;
        AudioFocusRequest.Builder r5 = c00.a(new AudioFocusRequest.Builder(2), this.e);     // Catch: Throwable -> L27
        AudioManager.OnAudioFocusChangeListener r6 = this.g;     // Catch: Throwable -> L27
        Intrinsics.e(r6);     // Catch: Throwable -> L27
        AudioFocusRequest r7 = f00.a(e00.a(r5, r6));     // Catch: Throwable -> L27
        Intrinsics.checkNotNullExpressionValue(r7, "Builder(AudioManager.AUD…r!!)\n            .build()");     // Catch: Throwable -> L27
        this.f = r7;     // Catch: Throwable -> L27
    L17:
        AudioFocusRequest r8 = this.f;     // Catch: Throwable -> L27
        Intrinsics.e(r8);     // Catch: Throwable -> L27
        r3 = g00.a(r2, r8);     // Catch: Throwable -> L27
        goto L20
    L7:
        r2 = null;
    L27:
        th = move-exception;
        throw th;
    }
}
