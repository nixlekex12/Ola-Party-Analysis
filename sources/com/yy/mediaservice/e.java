package com.yy.mediaservice;

import android.view.ViewGroup;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class e implements w {

    @NotNull
    private final String a;
    private int b;
    private int c;

    @NotNull
    private volatile PlaybackStatus d;

    @NotNull
    private volatile PlayerStatus e;
    private int f;

    @Nullable
    private volatile com.yy.hiyo.voice.base.mediav1.bean.c g;

    @Nullable
    private volatile ViewGroup h;

    @NotNull
    private final CopyOnWriteArraySet<b0> i;

    public e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.a = r2;
        this.d = PlaybackStatus.IDLE;
        this.e = PlayerStatus.INITIALED;
        this.f = 1000;
        this.i = new CopyOnWriteArraySet();
    }

    @Override // com.yy.mediaservice.w
    public void a(@NotNull b0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.i.add(r2);
    }

    @Override // com.yy.mediaservice.w
    public void b(@NotNull b0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.i.remove(r2);
    }

    @Override // com.yy.mediaservice.w
    public void c(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, @NotNull m0 r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r3, "stream");
        Intrinsics.checkNotNullParameter(r4, "options");
        this.e = PlayerStatus.STARTED;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    @Nullable
    public final ViewGroup e() {
        return this.h;
    }

    @Nullable
    protected final ViewGroup f() {
        return this.h;
    }

    @Nullable
    protected final com.yy.hiyo.voice.base.mediav1.bean.c g() {
        return this.g;
    }

    @Override // com.yy.mediaservice.w
    public int getVideoHeight() {
        return this.c;
    }

    @Override // com.yy.mediaservice.w
    public int getVideoWidth() {
        return this.b;
    }

    @NotNull
    protected final CopyOnWriteArraySet<b0> h() {
        return this.i;
    }

    @NotNull
    protected final PlaybackStatus i() {
        return this.d;
    }

    @NotNull
    public PlaybackStatus j() {
        return this.d;
    }

    @NotNull
    public PlayerStatus k() {
        return this.e;
    }

    @Nullable
    public final com.yy.hiyo.voice.base.mediav1.bean.c l() {
        return this.g;
    }

    public void m() {
        this.e = PlayerStatus.RELEASED;
        this.i.clear();
    }

    protected final void n(int r1) {
        this.c = r1;
    }

    protected final void o(@Nullable ViewGroup r1) {
        this.h = r1;
    }

    protected final void p(@Nullable com.yy.hiyo.voice.base.mediav1.bean.c r1) {
        this.g = r1;
    }

    protected final void q(@NotNull PlaybackStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    protected final void r(@NotNull PlayerStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public void s(int r1) {
        this.f = 1000;
    }

    @Override // com.yy.mediaservice.w
    public void stop() {
        this.e = PlayerStatus.STOPPED;
    }

    protected final void t(int r1) {
        this.b = r1;
    }
}
