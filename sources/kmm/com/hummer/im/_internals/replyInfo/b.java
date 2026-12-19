package kmm.com.hummer.im._internals.replyInfo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kmm.com.hummer.im._internals.bridge.k;
import kmm.com.hummer.im._internals.proto.ImProto;
import kmm.com.hummer.im._internals.proto.ReplyProto;
import kmm.com.hummer.im._internals.shared.h;
import kmm.com.hummer.im.f;
import kmm.com.hummer.im.model.completion.d;
import kmm.com.hummer.im.model.completion.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b implements kmm.com.hummer.im.service.c, h {

    @NotNull
    public static final a a = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.replyInfo.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C2776b implements d<ReplyProto.b> {
        final /* synthetic */ b a;
        final /* synthetic */ kmm.com.hummer.im.model.completion.h<List<kmm.com.hummer.im.model.chat.c>, Boolean> b;

        C2776b(b r1, kmm.com.hummer.im.model.completion.h<List<kmm.com.hummer.im.model.chat.c>, Boolean> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@NotNull ReplyProto.b r5) {
            Intrinsics.checkNotNullParameter(r5, "result");
            ArrayList r0 = new ArrayList();
            Iterator<ReplyProto.d> r1 = r5.d().iterator();
        L4:
            if (r1.hasNext() == false) goto L8;
            ReplyProto.d r2 = r1.next();
            kmm.com.hummer.im.model.chat.c r3 = b.b(this.a, r2);
            if (r3 == null) goto L4;
            r0.add(r3);
            goto L4
        L8:
            kmm.com.hummer.im._internals.bridge.h.d("RISVC", kmm.com.hummer.im._internals.log.trace.a.f.a("fetchReplyInfos").c("rSize", Integer.valueOf(r5.d().size())).c("lSize", Integer.valueOf(r0.size())).c("more", Boolean.valueOf(r5.b())));
            kmm.com.hummer.im.model.completion.a.f(this.b, r0, Boolean.valueOf(r5.b()));
        }

        @Override // kmm.com.hummer.im.model.completion.d
        public /* bridge */ /* synthetic */ void onSuccess(ReplyProto.b r1) {
            a(r1);
        }
    }

    @Metadata
    public static final class c implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ kmm.com.hummer.im.model.completion.h<List<kmm.com.hummer.im.model.chat.c>, Boolean> a;

        c(kmm.com.hummer.im.model.completion.h<List<kmm.com.hummer.im.model.chat.c>, Boolean> r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull f r2) {
            Intrinsics.checkNotNullParameter(r2, "error");
            kmm.com.hummer.im.model.completion.a.c(this.a, r2);
        }
    }

    static {
        a = new a(null);
    }

    public b() {
    }

    public static final /* synthetic */ kmm.com.hummer.im.model.chat.c b(b r0, ReplyProto.d r1) {
        return r0.k(r1);
    }

    private final kmm.com.hummer.im.model.chat.c k(ReplyProto.d r13) {
        kmm.com.hummer.im._internals.chatsvc.c r0 = kmm.com.hummer.im._internals.chatsvc.c.a;
        byte[] r1 = r13.b();
        long r2 = r13.g();
        ImProto r4 = ImProto.a;
        return r0.g(r1, r2, r4.a(r13.a()), r13.c(), false, r13.d(), ReplyProto.a.a(r13.e()), r4.c(r13.f()), false, null);
    }

    @Override // kmm.com.hummer.im.service.c
    public void a(@Nullable kmm.com.hummer.im.model.id.d r5, @Nullable kmm.com.hummer.im.model.chat.replyInfo.b r6, @Nullable kmm.com.hummer.im.c<List<kmm.com.hummer.im.model.chat.c>, Boolean> r7) {
        kmm.com.hummer.im.model.completion.h r0 = new kmm.com.hummer.im.model.completion.h(r7);
        if (kmm.com.hummer.im.d.a.D() == true) goto L5;
        f r8 = new f(1011, "Hummer not open, or using anonymous mode");
    L7:
        if (r5 != null) goto L9;
        r8 = new f(1002, "<target> should not be null");
    L9:
        if (r6 != null) goto L11;
        r8 = new f(1002, "<params> should not be null");
    L11:
        if (r8 == null) goto L14;
        kmm.com.hummer.im._internals.bridge.h.b("RISVC", kmm.com.hummer.im._internals.log.trace.a.f.a("fetchReplyInfos").e(r8.toString()));
        kmm.com.hummer.im.model.completion.a.c(r0, r8);
        return;
    L14:
        Intrinsics.e(r6);
        if (r6.b() <= 100) goto L18;
        r6.e(100);
    L20:
        kmm.com.hummer.im.service.a r9 = (kmm.com.hummer.im.service.a) k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r9 == null) goto L24;
        Intrinsics.e(r5);
        r9.r(new kmm.com.hummer.im._internals.replyInfo.a(r5, r6, new g().f(new C2776b(this, r0)).e(new c(r0))));
        return;
    L24:
        return;
    L18:
        if (r6.b() >= 1) goto L20;
        r6.e(1);
        goto L20
    L5:
        r8 = null;
        goto L7
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public kotlin.reflect.c<? extends Object>[] d() {
        return null;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void f() {
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @NotNull
    public kotlin.reflect.c<? extends Object>[] g() {
        return new kotlin.reflect.c[]{z.b(kmm.com.hummer.im.service.a.class)};
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void h() {
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void s(@NotNull kmm.com.hummer.im.model.completion.f r2) {
        Intrinsics.checkNotNullParameter(r2, "completion");
        kmm.com.hummer.im.model.completion.a.d(r2);
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public kotlin.reflect.c<? extends Object>[] v() {
        return null;
    }
}
