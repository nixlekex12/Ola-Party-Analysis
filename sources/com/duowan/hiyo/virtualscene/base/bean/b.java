package com.duowan.hiyo.virtualscene.base.bean;

import android.view.ViewGroup;
import com.duowan.hiyo.virtualscene.base.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    @NotNull
    private String a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    @Nullable
    private ViewGroup d;

    @Nullable
    private String e;

    @Nullable
    private c f;
    private int g;

    @Nullable
    private String h;
    private long i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private int p;

    @NotNull
    private final Map<String, Object> q;

    public b(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "sceneId");
        Intrinsics.checkNotNullParameter(r3, "gid");
        Intrinsics.checkNotNullParameter(r4, "sessionId");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.e = "";
        this.n = true;
        this.q = new LinkedHashMap();
    }

    public final void A(@Nullable c r1) {
        this.f = r1;
    }

    @Nullable
    public final String a() {
        return this.e;
    }

    @Nullable
    public final ViewGroup b() {
        return this.d;
    }

    @NotNull
    public final Map<String, Object> c() {
        return this.q;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public final long e() {
        return this.i;
    }

    @Nullable
    public final String f() {
        return this.h;
    }

    @NotNull
    public final String g() {
        return this.a;
    }

    @NotNull
    public final String h() {
        return this.c;
    }

    public final boolean i() {
        return this.o;
    }

    @Nullable
    public final c j() {
        return this.f;
    }

    public final boolean k() {
        return this.l;
    }

    public final boolean l() {
        return this.n;
    }

    public final boolean m() {
        return this.m;
    }

    public final boolean n() {
        return this.j;
    }

    public final boolean o() {
        return this.k;
    }

    public final void p(@Nullable String r1) {
        this.e = r1;
    }

    public final void q(@Nullable ViewGroup r1) {
        this.d = r1;
    }

    public final void r(long r1) {
        this.i = r1;
    }

    public final void s(@Nullable String r1) {
        this.h = r1;
    }

    public final void t(boolean r1) {
        this.l = r1;
    }

    @NotNull
    public String toString() {
        return "StartParam(sceneId='" + this.a + "', gid='" + this.b + "', sessionId='" + this.c + "', container=" + this.d + ", cid=" + this.e + ", startReason=" + this.g + ", loadingTips=" + this.h + ", joinSceneTime=" + this.i + ", isTrain=" + this.j + ", isUseTextureView=" + this.k + ", isMediaOverlay=" + this.l + ", isSurfaceOnTop=" + this.m + ", isShow=" + this.n + ", usePureColor=" + this.o + ", engineProcessType=" + this.p + ", )";
    }

    public final void u(boolean r1) {
        this.n = r1;
    }

    public final void v(int r1) {
        this.g = r1;
    }

    public final void w(boolean r1) {
        this.m = r1;
    }

    public final void x(boolean r1) {
        this.j = r1;
    }

    public final void y(boolean r1) {
        this.o = r1;
    }

    public final void z(boolean r1) {
        this.k = r1;
    }
}
