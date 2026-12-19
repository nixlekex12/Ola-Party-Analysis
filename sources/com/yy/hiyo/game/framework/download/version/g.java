package com.yy.hiyo.game.framework.download.version;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    @SerializedName("gameId")
    @NotNull
    private String a;

    @SerializedName("version")
    @NotNull
    private String b;

    @SerializedName("md5")
    @NotNull
    private String c;

    @SerializedName("isGrayGame")
    private boolean d;

    @SerializedName("lastPlay")
    private long e;

    @SerializedName("downloadTime")
    private long f;

    @SerializedName("size")
    private long g;

    @SerializedName("count")
    private int h;

    @SerializedName("canAutoDownload")
    private boolean i;

    @SerializedName("preDelete")
    private int j;

    @SerializedName("hadDelete")
    private boolean k;

    @SerializedName("VerName")
    @NotNull
    private String l;

    public g() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.i = true;
        this.l = "";
    }

    public final void A(int r1) {
        this.j = r1;
    }

    public final void B(long r1) {
        this.g = r1;
    }

    public final void C(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    public final void D(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final boolean E(@NotNull BasicGameInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "gameInfo");
        if (TextUtils.equals(r5.getModulerMd5(), this.c) == true) goto L5;
        String r0 = r5.getModulerMd5();
        Intrinsics.checkNotNullExpressionValue(r0, "gameInfo.modulerMd5");
        this.c = r0;
        boolean r1 = true;
    L7:
        if (Intrinsics.c(r5.getModulerVer(), this.b) == true) goto L10;
        String r2 = r5.getModulerVer();
        Intrinsics.checkNotNullExpressionValue(r2, "gameInfo.modulerVer");
        this.b = r2;
        r1 = true;
    L10:
        if (Intrinsics.c(r5.getModulerVerName(), this.l) == true) goto L16;
        String r6 = r5.getModulerVerName();
        if (r6 != null) goto L14;
        r6 = "";
    L14:
        this.l = r6;
        return true;
    L16:
        return r1;
    L5:
        r1 = false;
        goto L7
    }

    public final void a() {
        this.k = true;
        this.b = "";
        this.c = "";
        this.g = 0;
        this.l = "";
    }

    public final int b() {
        return this.h;
    }

    public final int c() {
        return this.h;
    }

    public final long d() {
        return this.f;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    @NotNull
    public final String f() {
        return this.a;
    }

    public final boolean g() {
        return this.k;
    }

    public final long h() {
        return this.e;
    }

    public final long i() {
        return this.e;
    }

    @NotNull
    public final String j() {
        return this.c;
    }

    public final int k() {
        return this.j;
    }

    public final float l() {
        return this.g;
    }

    public final long m() {
        return this.g;
    }

    @NotNull
    public final String n() {
        return this.l;
    }

    @Nullable
    public final String o() {
        return this.b;
    }

    @NotNull
    public final String p() {
        return this.b;
    }

    public final boolean q() {
        if (TextUtils.isEmpty(this.b) == false) goto L5;
    L9:
        return false;
    L5:
        if (TextUtils.isEmpty(this.c) == true) goto L9;
        if (this.g <= 0) goto L9;
        return true;
    }

    public final boolean r() {
        return this.d;
    }

    public final void s(boolean r1) {
        this.i = r1;
    }

    public final void t(int r1) {
        this.h = r1;
    }

    @NotNull
    public String toString() {
        return "GameVersionInfo(gameId=" + this.a + ", version=" + this.b + ", md5=" + this.c + ", preDelete=" + this.j + "lastPlay=" + this.e + ", size=" + this.g + ", count=" + this.h + ", canAutoDownload=" + this.i + ", hadDelete=" + this.k + ", verName=" + this.l + ')';
    }

    public final void u(long r1) {
        this.f = r1;
    }

    public final void v(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void w(boolean r1) {
        this.d = r1;
    }

    public final void x(boolean r1) {
        this.k = r1;
    }

    public final void y(long r1) {
        this.e = r1;
    }

    public final void z(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }
}
