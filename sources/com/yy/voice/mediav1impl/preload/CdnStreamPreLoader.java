package com.yy.voice.mediav1impl.preload;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import com.yy.hiyo.voice.base.mediav1.bean.c;
import com.yy.mediaservice.Status;
import com.yy.mediaservice.c0;
import com.yy.mediaservice.d;
import com.yy.mediaservice.n0;
import com.yy.mediaservice.x;
import com.yy.mediaservice.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class CdnStreamPreLoader implements c0 {

    @NotNull
    public static final a i = null;

    @NotNull
    private final String a;

    @Nullable
    private volatile c b;
    private volatile boolean c;
    private volatile boolean d;

    @Nullable
    private n0 e;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final b h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements x0 {
        final /* synthetic */ CdnStreamPreLoader a;

        b(CdnStreamPreLoader r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.x0
        public void a(@NotNull Status r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "status");
            Intrinsics.checkNotNullParameter(r3, "type");
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.yy.mediaservice.x0
        public void b(@NotNull List<? extends c> r8, @NotNull StreamType r9) {
            Intrinsics.checkNotNullParameter(r8, "added");
            Intrinsics.checkNotNullParameter(r9, "type");
            if (r9 == StreamType.STREAM_TYPE_CDN) goto L5;
            return;
        L5:
            if (this.a.f() == false) goto L97;
            ArrayList r10 = new ArrayList();
            Iterator<T> r11 = r8.iterator();
        L8:
            if (r11.hasNext() == false) goto L12;
            Object r0 = r11.next();
            if ((((c) r0) instanceof com.yy.hiyo.voice.base.mediav1.bean.a) == false) goto L8;
            r10.add(r0);
            goto L8
        L12:
            CdnStreamPreLoader r12 = this.a;
            ArrayList r1 = new ArrayList();
            Iterator r2 = r10.iterator();
        L13:
            boolean r3 = false;
            com.yy.hiyo.voice.base.mediav1.bean.a r4 = null;
            String r5 = null;
            if (r2.hasNext() == false) goto L28;
            Object r6 = r2.next();
            c r7 = (c) r6;
            n0 r13 = CdnStreamPreLoader.c(r12);
            if (r13 == null) goto L18;
            String r14 = r13.d();
        L19:
            if (r14 == null) goto L25;
            String r15 = r7.a();
            n0 r16 = CdnStreamPreLoader.c(r12);
            if (r16 == null) goto L24;
            r5 = r16.d();
        L24:
            if (Intrinsics.c(r15, r5) == true) goto L25;
        L26:
            if (r3 == false) goto L13;
            r1.add(r6);
        L25:
            r3 = true;
            goto L26
        L18:
            r14 = null;
            goto L19
        L28:
            n0 r17 = CdnStreamPreLoader.c(this.a);
            if (r17 == null) goto L31;
            String r18 = r17.e();
        L32:
            if (r18 == null) goto L69;
            n0 r19 = CdnStreamPreLoader.c(this.a);
            if (r19 == null) goto L36;
            String r20 = r19.e();
        L38:
            if (Intrinsics.c(r20, "unknown") == true) goto L69;
            CdnStreamPreLoader r21 = this.a;
            Iterator r22 = r1.iterator();
        L42:
            if (r22.hasNext() == false) goto L50;
            Object r23 = r22.next();
            String r24 = ((c) r23).f();
            n0 r25 = CdnStreamPreLoader.c(r21);
            if (r25 == null) goto L46;
            String r26 = r25.e();
        L48:
            if (Intrinsics.c(r24, r26) == false) goto L42;
        L51:
            c r27 = (c) r23;
            if (r27 != null) goto L73;
            r27 = (c) r.j0(r1);
            if (r27 != null) goto L73;
            CdnStreamPreLoader r28 = this.a;
            Iterator r29 = r10.iterator();
        L57:
            if (r29.hasNext() == false) goto L65;
            Object r30 = r29.next();
            String r31 = ((c) r30).f();
            n0 r32 = CdnStreamPreLoader.c(r28);
            if (r32 == null) goto L61;
            String r33 = r32.e();
        L63:
            if (Intrinsics.c(r31, r33) == false) goto L57;
        L66:
            r27 = (c) r30;
            if (r27 != null) goto L73;
        L71:
            r27 = (c) r.j0(r10);
            goto L73
        L61:
            r33 = null;
            goto L63
        L65:
            r30 = null;
        L73:
            if ((r27 instanceof com.yy.hiyo.voice.base.mediav1.bean.a) == false) goto L75;
            r4 = (com.yy.hiyo.voice.base.mediav1.bean.a) r27;
        L75:
            if (r4 == null) goto L98;
            CdnStreamPreLoader r34 = this.a;
            if (r34.f() == false) goto L99;
            r34.j(r4);
            m.l("CdnStreamPreLoader", '[' + r34.d() + "] preLoadStream \n " + r34.e(), new Object[0]);
            r34.i(r4);
            return;
        L99:
            return;
        L98:
            return;
        L46:
            r26 = null;
            goto L48
        L50:
            r23 = null;
            goto L51
        L36:
            r20 = null;
        L69:
            r27 = (c) r.j0(r1);
            if (r27 != null) goto L73;
        L31:
            r18 = null;
            goto L32
        }

        @Override // com.yy.mediaservice.x0
        public void c(@NotNull List<? extends c> r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "removed");
            Intrinsics.checkNotNullParameter(r3, "type");
        }
    }

    static {
        i = new a(null);
    }

    public CdnStreamPreLoader(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.a = r2;
        this.f = k.b(new CdnStreamPreLoader$streamManager$2(this));
        this.g = k.b(new CdnStreamPreLoader$streamPlayer$2(this));
        this.h = new b(this);
    }

    public static final /* synthetic */ n0 c(CdnStreamPreLoader r0) {
        return r0.e;
    }

    @Override // com.yy.mediaservice.c0
    public void a() {
    }

    @Override // com.yy.mediaservice.c0
    public void b(@NotNull n0 r4) {
        Intrinsics.checkNotNullParameter(r4, "options");
        m.l("CdnStreamPreLoader", "start info length[" + r4.f().length() + "] " + r4.d() + " [" + r4.e() + ']', new Object[0]);
        this.e = r4;
        this.c = true;
        g().b(this.h);
        g().start(r4.f());
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    @Override // com.yy.mediaservice.c0
    public void destroy() {
        this.c = false;
        h().stop();
        this.b = null;
        com.hgrouter.service.b r2 = ServiceManagerProxy.c().U(x.class);
        Intrinsics.checkNotNullExpressionValue(r2, "getInstance()\n          …diaComponent::class.java)");
        com.yy.mediaservice.room.a r0 = x.a.a((x) r2, this.a, false, 2, null);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.g0() == true) goto L9;
        r0.exit();
        return;
    }

    @Nullable
    protected final c e() {
        return this.b;
    }

    protected final boolean f() {
        return this.c;
    }

    @NotNull
    protected final com.yy.mediaservice.c g() {
        return (com.yy.mediaservice.c) this.f.getValue();
    }

    @NotNull
    protected final d h() {
        return (d) this.g.getValue();
    }

    public abstract void i(@NotNull c r1);

    protected final void j(@Nullable c r1) {
        this.b = r1;
    }

    @Override // com.yy.mediaservice.c0
    public void stop() {
        this.d = true;
        this.c = false;
        g().i(this.h);
    }
}
