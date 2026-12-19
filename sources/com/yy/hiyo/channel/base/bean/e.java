package com.yy.hiyo.channel.base.bean;

import com.live.party.R;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements i0 {

    @NotNull
    private final j0 a;

    @NotNull
    private final ToolsID b;
    private final boolean c;
    private int d;
    private boolean e;
    private boolean f;

    @Nullable
    private String g;

    @NotNull
    private String h;
    private int i;

    @NotNull
    private Map<String, Object> j;
    private int k;
    private int l;

    @NotNull
    private String m;
    private int n;
    private int o;
    private int p;

    @Nullable
    private String q;

    @NotNull
    private ActivityAction.LinkShowType r;

    public e(@NotNull j0 r2, @NotNull ToolsID r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "clickEvent");
        Intrinsics.checkNotNullParameter(r3, "id");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = com.yy.base.utils.x0.b(R.color.color_999999);
        this.f = true;
        this.h = "";
        this.i = -1;
        this.j = new LinkedHashMap();
        this.k = -1;
        this.l = -1;
        this.m = "";
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.r = ActivityAction.LinkShowType.NOTHING;
    }

    public /* synthetic */ e(j0 r1, ToolsID r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        this(r1, r2, r3);
    }

    public final void A(int r1) {
        this.l = r1;
    }

    public final void B(int r1) {
        this.k = r1;
    }

    public final void C(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void D(int r1) {
        this.d = r1;
    }

    @NotNull
    public final j0 a() {
        return this.a;
    }

    @NotNull
    public final Map<String, Object> b() {
        return this.j;
    }

    @Nullable
    public final String c() {
        return this.q;
    }

    public final int d() {
        return this.i;
    }

    @Nullable
    public final String e() {
        return this.g;
    }

    @NotNull
    public final ToolsID f() {
        return this.b;
    }

    public final boolean g() {
        return this.e;
    }

    public final int h() {
        return this.p;
    }

    @NotNull
    public final String i() {
        return this.m;
    }

    public final int j() {
        return this.o;
    }

    public final int k() {
        return this.n;
    }

    public final int l() {
        return this.l;
    }

    public final boolean m() {
        return this.c;
    }

    public final int n() {
        return this.k;
    }

    @NotNull
    public final String o() {
        return this.h;
    }

    public final int p() {
        return this.d;
    }

    public final void q(boolean r1) {
        this.f = r1;
    }

    public final void r(@Nullable String r1) {
        this.q = r1;
    }

    public final void s(int r1) {
        this.i = r1;
    }

    public final void t(@Nullable String r1) {
        this.g = r1;
    }

    public final void u(@NotNull ActivityAction.LinkShowType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.r = r2;
    }

    public final void v(boolean r1) {
        this.e = r1;
    }

    public final void w(int r1) {
        this.p = r1;
    }

    public final void x(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void y(int r1) {
        this.o = r1;
    }

    public final void z(int r1) {
        this.n = r1;
    }
}
