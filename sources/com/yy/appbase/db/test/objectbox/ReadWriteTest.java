package com.yy.appbase.db.test.objectbox;

import com.yy.appbase.data.ChatSessionDBBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
final class ReadWriteTest extends a {

    @NotNull
    private final String g;
    private final int h;

    @NotNull
    private final c i;
    private io.objectbox.a<ChatSessionDBBean> j;
    private int k;

    @Nullable
    private List<? extends ChatSessionDBBean> l;

    public ReadWriteTest(@NotNull String r2, int r3, @NotNull c r4) {
        Intrinsics.checkNotNullParameter(r2, "TAG");
        Intrinsics.checkNotNullParameter(r4, "log");
        this.g = r2;
        this.h = r3;
        this.i = r4;
    }

    private final ChatSessionDBBean l(int r6) {
        ChatSessionDBBean r0 = new ChatSessionDBBean();
        r0.B("index-" + r6);
        r0.F((long) r6);
        r0.E(System.currentTimeMillis());
        r0.q(((long) (r6 * 100)) + 10000);
        r0.s(((long) (r6 * 1000)) + 100000);
        r0.v("expiredTime " + r6);
        if ((r6 % 2) != 0) goto L5;
        boolean r7 = true;
    L6:
        r0.u(r7);
        return r0;
    L5:
        r7 = false;
        goto L6
    }

    private final void m() {
        long r0 = System.currentTimeMillis();
        ArrayList r2 = new ArrayList();
    L3:
        int r3 = this.k;
        if (r3 >= this.h) goto L6;
        r2.add(l(r3));
        this.k++;
        goto L3
    L6:
        io.objectbox.a<ChatSessionDBBean> r4 = this.j;
        if (r4 != null) goto L9;
        Intrinsics.x("box");
        r4 = null;
    L9:
        r4.p(r2);
        long r5 = System.currentTimeMillis() - r0;
        this.i.b(this.g, "putList duration: " + r5);
    }

    private final void n() {
        long r0 = System.currentTimeMillis();
        int r2 = this.h / 2;
    L4:
        if (this.k >= r2) goto L9;
        io.objectbox.a<ChatSessionDBBean> r3 = this.j;
        if (r3 != null) goto L8;
        Intrinsics.x("box");
        r3 = null;
    L8:
        r3.o(l(this.k));
        this.k++;
        goto L4
    L9:
        long r4 = System.currentTimeMillis() - r0;
        this.i.b(this.g, "putSingle duration: " + r4);
    }

    private final void o() {
        long r0 = System.currentTimeMillis();
        io.objectbox.a<ChatSessionDBBean> r2 = this.j;
        if (r2 != null) goto L5;
        Intrinsics.x("box");
        r2 = null;
    L5:
        List<ChatSessionDBBean> r3 = r2.f();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.collections.List<com.yy.appbase.data.ChatSessionDBBean>");
        this.l = r3;
        long r4 = System.currentTimeMillis() - r0;
        this.i.b(this.g, "readAll duration: " + r4);
    }

    private final void p() {
        long r0 = System.currentTimeMillis();
        int r2 = this.h / 2;
        List<? extends ChatSessionDBBean> r3 = this.l;
        if (r3 == null) goto L17;
        ArrayList r4 = new ArrayList();
        Iterator<T> r5 = r3.iterator();
    L6:
        if (r5.hasNext() == false) goto L13;
        Object r6 = r5.next();
        if (((ChatSessionDBBean) r6).k() >= r2) goto L10;
        boolean r7 = true;
    L11:
        if (r7 == false) goto L6;
        r4.add(r6);
        goto L6
    L10:
        r7 = false;
        goto L11
    L13:
        List r8 = new ArrayList(r.w(r4, 10));
        Iterator r9 = r4.iterator();
    L15:
        if (r9.hasNext() == false) goto L18;
        r8.add(Long.valueOf(((ChatSessionDBBean) r9.next()).getId()));
    L18:
        Iterator r10 = r8.iterator();
    L20:
        if (r10.hasNext() == false) goto L25;
        long r11 = ((Number) r10.next()).longValue();
        io.objectbox.a<ChatSessionDBBean> r12 = this.j;
        if (r12 != null) goto L24;
        Intrinsics.x("box");
        r12 = null;
    L24:
        ChatSessionDBBean r13 = r12.c(r11);
        goto L20
    L25:
        this.i.b(this.g, "readId ids: " + r8.size());
        long r14 = System.currentTimeMillis() - r0;
        this.i.b(this.g, "readId duration: " + r14);
        return;
    L17:
        r8 = r.m();
        goto L18
    }

    private final void q() {
        long r0 = System.currentTimeMillis();
        int r2 = this.h / 2;
        List<? extends ChatSessionDBBean> r3 = this.l;
        if (r3 == null) goto L17;
        ArrayList r4 = new ArrayList();
        Iterator<T> r5 = r3.iterator();
    L6:
        if (r5.hasNext() == false) goto L13;
        Object r6 = r5.next();
        if (((ChatSessionDBBean) r6).k() >= r2) goto L10;
        boolean r7 = true;
    L11:
        if (r7 == false) goto L6;
        r4.add(r6);
        goto L6
    L10:
        r7 = false;
        goto L11
    L13:
        List r8 = new ArrayList(r.w(r4, 10));
        Iterator r9 = r4.iterator();
    L15:
        if (r9.hasNext() == false) goto L18;
        r8.add(Long.valueOf(((ChatSessionDBBean) r9.next()).getId()));
    L18:
        io.objectbox.a<ChatSessionDBBean> r10 = this.j;
        if (r10 != null) goto L21;
        Intrinsics.x("box");
        r10 = null;
    L21:
        r10.d(r8);
        this.i.b(this.g, "readIdList ids: " + r8.size());
        long r11 = System.currentTimeMillis() - r0;
        this.i.b(this.g, "readIdList duration: " + r11);
        return;
    L17:
        r8 = r.m();
        goto L18
    }

    private final void r() {
        long r0 = System.currentTimeMillis();
        int r2 = this.h / 2;
        List<? extends ChatSessionDBBean> r3 = this.l;
        if (r3 == null) goto L17;
        ArrayList r4 = new ArrayList();
        Iterator<T> r5 = r3.iterator();
    L6:
        if (r5.hasNext() == false) goto L13;
        Object r6 = r5.next();
        if (((ChatSessionDBBean) r6).k() < r2) goto L10;
        boolean r7 = true;
    L11:
        if (r7 == false) goto L6;
        r4.add(r6);
        goto L6
    L10:
        r7 = false;
        goto L11
    L13:
        List r8 = new ArrayList(r.w(r4, 10));
        Iterator r9 = r4.iterator();
    L15:
        if (r9.hasNext() == false) goto L18;
        r8.add(Long.valueOf(((ChatSessionDBBean) r9.next()).getId()));
    L18:
        io.objectbox.a<ChatSessionDBBean> r10 = this.j;
        if (r10 != null) goto L21;
        Intrinsics.x("box");
        r10 = null;
    L21:
        r10.y(r8);
        this.i.b(this.g, "removeIdList ids: " + r8.size());
        long r11 = System.currentTimeMillis() - r0;
        this.i.b(this.g, "removeIdList duration: " + r11);
        return;
    L17:
        r8 = r.m();
        goto L18
    }

    private final void s() {
        long r0 = System.currentTimeMillis();
        int r2 = this.h / 2;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L8;
        io.objectbox.a<ChatSessionDBBean> r4 = this.j;
        if (r4 != null) goto L7;
        Intrinsics.x("box");
        r4 = null;
    L7:
        List<? extends ChatSessionDBBean> r5 = this.l;
        Intrinsics.e(r5);
        r4.v(r5.get(r3));
        r3 = r3 + 1;
        goto L3
    L8:
        long r6 = System.currentTimeMillis() - r0;
        this.i.b(this.g, "removeSingle duration: " + r6);
    }

    @Nullable
    public final Object t(@NotNull kotlin.coroutines.c<? super Unit> r9) {
        if ((r9 instanceof ReadWriteTest$startTest$1) == false) goto L7;
        ReadWriteTest$startTest$1 r0 = (ReadWriteTest$startTest$1) r9;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r10 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        switch(r0.label) {
            case 0: goto L20;
            case 1: goto L19;
            case 2: goto L18;
            case 3: goto L17;
            case 4: goto L16;
            case 5: goto L15;
            case 6: goto L14;
            case 7: goto L13;
            case 8: goto L12;
            default: goto L11;
        };
    L12:
        ReadWriteTest r3 = (ReadWriteTest) r0.L$0;
        n.b(r10);
    L46:
        r3.k();
        return Unit.a;
    L13:
        ReadWriteTest r4 = (ReadWriteTest) r0.L$0;
        n.b(r10);
    L42:
        r4.r();
        r0.L$0 = r4;
        r0.label = 8;
        if (DelayKt.b(1000, r0) != r2) goto L45;
        return r2;
    L45:
        r3 = r4;
        goto L46
    L14:
        r4 = (ReadWriteTest) r0.L$0;
        n.b(r10);
    L39:
        r4.s();
        r0.L$0 = r4;
        r0.label = 7;
        if (DelayKt.b(500, r0) != r2) goto L42;
        return r2;
    L15:
        r4 = (ReadWriteTest) r0.L$0;
        n.b(r10);
    L36:
        r4.q();
        r0.L$0 = r4;
        r0.label = 6;
        if (DelayKt.b(1000, r0) != r2) goto L39;
        return r2;
    L16:
        r4 = (ReadWriteTest) r0.L$0;
        n.b(r10);
    L33:
        r4.p();
        r0.L$0 = r4;
        r0.label = 5;
        if (DelayKt.b(500, r0) != r2) goto L36;
        return r2;
    L17:
        r4 = (ReadWriteTest) r0.L$0;
        n.b(r10);
    L30:
        r4.o();
        r0.L$0 = r4;
        r0.label = 4;
        if (DelayKt.b(500, r0) != r2) goto L33;
        return r2;
    L18:
        r4 = (ReadWriteTest) r0.L$0;
        n.b(r10);
    L27:
        r4.m();
        r0.L$0 = r4;
        r0.label = 3;
        if (DelayKt.b(1000, r0) != r2) goto L30;
        return r2;
    L19:
        r4 = (ReadWriteTest) r0.L$0;
        n.b(r10);
    L24:
        io.objectbox.a<ChatSessionDBBean> r11 = r4.f();
        Intrinsics.checkNotNullExpressionValue(r11, "testEntityBox");
        r4.j = r11;
        r4.n();
        r0.L$0 = r4;
        r0.label = 2;
        if (DelayKt.b(500, r0) != r2) goto L27;
        return r2;
    L20:
        n.b(r10);
        j();
        r0.L$0 = this;
        r0.label = 1;
        if (DelayKt.b(1000, r0) != r2) goto L23;
        return r2;
    L23:
        r4 = this;
        goto L24
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L7:
        r0 = new ReadWriteTest$startTest$1(this, r9);
        goto L8
    }
}
