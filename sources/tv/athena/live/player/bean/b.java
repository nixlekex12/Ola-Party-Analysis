package tv.athena.live.player.bean;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b {

    @Nullable
    private e a;

    @Nullable
    private d b;

    @NotNull
    private String c;
    private boolean d;

    @NotNull
    private HashMap<String, Integer> e;
    private int f;
    private int g;
    private int h;

    @NotNull
    private StringBuilder i;
    private boolean j;
    private long k;

    @NotNull
    private String l;

    @NotNull
    private String m;
    private boolean n;

    @NotNull
    private final ConcurrentLinkedQueue<Long> o;

    @Nullable
    private String p;

    public b() {
        this.c = "-1";
        this.e = new HashMap();
        this.i = new StringBuilder();
        this.l = "-1";
        this.m = "-1";
        this.o = new ConcurrentLinkedQueue();
        this.p = "";
        this.k = System.currentTimeMillis();
    }

    public final void A(@Nullable e r1) {
        this.a = r1;
    }

    public final void B(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.l = r2;
    }

    public final void C(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.c = r2;
    }

    public final void D(boolean r1) {
        this.n = r1;
    }

    public final void a(@Nullable String r5) {
        if (r5 == null) goto L15;
        StringBuilder r0 = this.i;
        Boolean r1 = null;
        if (r0 == null) goto L7;
        r1 = Boolean.valueOf(h.U(r0, r5, false, 2, null));
    L7:
        if (r1.booleanValue() == true) goto L16;
        StringBuilder r2 = this.i;
        if (r2 == null) goto L11;
        r2.append(",");
    L11:
        StringBuilder r3 = this.i;
        if (r3 == null) goto L17;
        r3.append(r5);
        return;
    L17:
        return;
    L16:
        return;
    }

    public final void b(@NotNull List<Long> r3) {
        Intrinsics.g(r3, "mUid");
        if ((!r3.isEmpty()) == false) goto L8;
        Iterator<T> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        a(String.valueOf(((Number) r4.next()).longValue()));
        goto L6
    L10:
        return;
    }

    @Nullable
    public final String c() {
        return this.p;
    }

    @NotNull
    public final String d() {
        return this.m;
    }

    public final int e() {
        return this.h;
    }

    @NotNull
    public final StringBuilder f() {
        return this.i;
    }

    public final long g() {
        return this.k;
    }

    public final boolean h() {
        return this.j;
    }

    @NotNull
    public final HashMap<String, Integer> i() {
        return this.e;
    }

    public final boolean j() {
        return this.d;
    }

    public final int k() {
        return this.g;
    }

    public final int l() {
        return this.f;
    }

    @Nullable
    public final d m() {
        return this.b;
    }

    @Nullable
    public final e n() {
        return this.a;
    }

    @NotNull
    public final ConcurrentLinkedQueue<Long> o() {
        return this.o;
    }

    @NotNull
    public final String p() {
        return this.l;
    }

    @NotNull
    public final String q() {
        return this.c;
    }

    public final boolean r() {
        return this.n;
    }

    public final void s(@Nullable String r1) {
        this.p = r1;
    }

    public final void t(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.m = r2;
    }

    public final void u(int r1) {
        this.h = r1;
    }

    public final void v(boolean r1) {
        this.j = r1;
    }

    public final void w(boolean r1) {
        this.d = r1;
    }

    public final void x(int r1) {
        this.g = r1;
    }

    public final void y(int r1) {
        this.f = r1;
    }

    public final void z(@Nullable d r1) {
        this.b = r1;
    }
}
