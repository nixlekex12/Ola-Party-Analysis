package kmm.com.hummer.im.model.chat;

import java.util.List;
import java.util.Map;
import kmm.com.hummer.im._internals.bridge.h;
import kmm.com.hummer.im._internals.proto.ImProto;
import kmm.com.hummer.im.model.id.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {

    @Nullable
    private kmm.com.hummer.im.model.id.d a;

    @Nullable
    private b b;
    private long c;
    private long d;
    private long e;
    private long f;
    private boolean g;
    private boolean h;

    @NotNull
    private ImProto.Attribute i;

    @Nullable
    private a j;

    @Nullable
    private String k;

    @Nullable
    private Map<String, String> l;

    @Nullable
    private kmm.com.hummer.im.model.chat.replyInfo.a m;

    @Nullable
    private kmm.com.hummer.im.model.chat.store.a n;

    @Nullable
    private RevokeType o;

    @Nullable
    private List<Integer> p;

    @Nullable
    private Map<String, String> q;

    @Nullable
    private String r;

    @Nullable
    private Long s;

    @Nullable
    private kmm.com.hummer.im.model.id.d t;

    @Nullable
    private d u;
    private boolean v;

    @Metadata
    public static abstract class a {
        public a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public c(@Nullable kmm.com.hummer.im.model.id.d r1, @Nullable b r2) {
        this.a = r1;
        this.b = r2;
        this.i = ImProto.Attribute.kAccept;
    }

    public /* synthetic */ c(kmm.com.hummer.im.model.id.d r2, b r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = null;
    L8:
        this(r2, r3);
    }

    public final void A(@Nullable kmm.com.hummer.im.model.id.d r1) {
        this.a = r1;
    }

    public final void B(@Nullable kmm.com.hummer.im.model.chat.replyInfo.a r1) {
        this.m = r1;
    }

    public final void C(@Nullable RevokeType r1) {
        this.o = r1;
    }

    public final void D(@Nullable Map<String, String> r1) {
        this.q = r1;
    }

    public final void E(@Nullable kmm.com.hummer.im.model.id.d r1) {
        this.t = r1;
    }

    public final void F(long r1) {
        this.d = r1;
    }

    public final void G(long r1) {
        this.s = Long.valueOf(r1);
    }

    public final void H(long r1) {
        this.f = r1;
    }

    public final void I(@Nullable a r2) {
        if (r2 != null) goto L5;
        h.b("Source", kmm.com.hummer.im._internals.log.trace.a.f.a("performStarting").e("newState is <null>"));
        return;
    L5:
        this.j = r2;
    }

    public final void J(@NotNull kmm.com.hummer.im.model.chat.store.a r2) {
        Intrinsics.checkNotNullParameter(r2, "storeStrategy");
        this.n = r2;
    }

    @NotNull
    public final c K(@Nullable List<Integer> r1) {
        this.p = r1;
        return this;
    }

    public final void L(long r1) {
        this.c = r1;
    }

    public final void M(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        this.r = r2;
    }

    public final void N() {
        this.v = true;
    }

    @Nullable
    public final String a() {
        return this.k;
    }

    @Nullable
    public final b b() {
        return this.b;
    }

    @Nullable
    public final Map<String, String> c() {
        return this.l;
    }

    @Nullable
    public final d d() {
        return this.u;
    }

    @Nullable
    public final kmm.com.hummer.im.model.id.d e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof c) == true) goto L8;
        return false;
    L8:
        String r1 = this.r;
        if (r1 == null) goto L15;
        String r5 = ((c) r4).r;
        if (r5 == null) goto L15;
        if (Intrinsics.c(r1, r5) == false) goto L15;
        return true;
    L15:
        return false;
    }

    @NotNull
    public final kmm.com.hummer.im.model.chat.replyInfo.a f() {
        kmm.com.hummer.im.model.chat.replyInfo.a r0 = this.m;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return kmm.com.hummer.im.model.chat.replyInfo.a.g.a();
    }

    @Nullable
    public final RevokeType g() {
        return this.o;
    }

    @Nullable
    public final Map<String, String> h() {
        return this.q;
    }

    public int hashCode() {
        String r0 = this.r;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }

    @Nullable
    public final kmm.com.hummer.im.model.id.d i() {
        return this.t;
    }

    public final long j() {
        return this.d;
    }

    @Nullable
    public final a k() {
        return this.j;
    }

    @Nullable
    public final kmm.com.hummer.im.model.chat.store.a l() {
        return this.n;
    }

    @Nullable
    public final List<Integer> m() {
        return this.p;
    }

    @Nullable
    public final kmm.com.hummer.im.model.id.d n() {
        kmm.com.hummer.im.model.id.d r0 = this.t;
        if ((r0 instanceof e) == false) goto L14;
        if ((this.a instanceof e) == false) goto L14;
        kmm.com.hummer.im.d r1 = kmm.com.hummer.im.d.a;
        if (r1.C(r0) == true) goto L14;
        if (r1.C(this.a) == true) goto L15;
        return null;
    L15:
        return this.t;
    L14:
        return this.a;
    }

    public final long o() {
        return this.c;
    }

    @Nullable
    public final String p() {
        return this.r;
    }

    public final boolean q() {
        if (this.m == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean r() {
        if (this.o == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final void s(@Nullable String r1) {
        this.k = r1;
    }

    public final void t(@NotNull ImProto.Attribute r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    @NotNull
    public String toString() {
        return "Message{uuid='" + this.r + "', seqId=" + this.s + ", acquired=" + this.v + '}';
    }

    public final void u(@Nullable b r1) {
        this.b = r1;
    }

    public final void v(boolean r1) {
        this.g = r1;
    }

    public final void w(@Nullable Map<String, String> r1) {
        this.l = r1;
    }

    public final void x(boolean r1) {
        this.h = r1;
    }

    public final void y(@Nullable d r1) {
        this.u = r1;
    }

    public final void z(long r1) {
        this.e = r1;
    }
}
