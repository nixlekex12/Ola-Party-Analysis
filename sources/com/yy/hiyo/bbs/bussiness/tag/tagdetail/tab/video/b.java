package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.callback.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    private static final a d = null;

    @Nullable
    private final com.yy.hiyo.bbs.base.service.g a;
    private boolean b;

    @NotNull
    private String c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.b$b, reason: collision with other inner class name */
    public static final class C1131b implements l {
        final /* synthetic */ boolean a;
        final /* synthetic */ b b;
        final /* synthetic */ l c;
        final /* synthetic */ String d;

        C1131b(boolean r1, b r2, l r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void a(@NotNull String r5, @Nullable String r6, int r7) {
            Intrinsics.checkNotNullParameter(r5, "pid");
            m.l("PostModel", "likePost fail code:" + r7 + ", like: " + this.a + ", postId: " + this.d, new Object[0]);
            b.a(this.b, false);
            l r0 = this.c;
            if (r0 == null) goto L6;
            r0.a(r5, r6, r7);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void c(@NotNull String r5, long r6) {
            Intrinsics.checkNotNullParameter(r5, "pid");
            m.l("PostModel", "likePost success like: " + this.a + ", postId: " + r5 + ", nums: " + r6, new Object[0]);
            b.a(this.b, false);
            l r0 = this.c;
            if (r0 == null) goto L6;
            r0.c(r5, r6);
            return;
        }
    }

    static {
        d = new a(null);
    }

    public b() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        com.yy.hiyo.bbs.base.service.g r1 = (com.yy.hiyo.bbs.base.service.g) r0.U(com.yy.hiyo.bbs.base.service.g.class);
    L6:
        this.a = r1;
        this.c = "";
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static final /* synthetic */ void a(b r0, boolean r1) {
        r0.b = r1;
    }

    public final void b(@NotNull String r4, boolean r5, @Nullable m0 r6, @Nullable l r7) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        m.l("PostModel", "likePost like: " + r5 + ", postId: " + r4 + ", isLikeRequesting: " + this.b, new Object[0]);
        if (this.b == true) goto L5;
    L7:
        this.b = true;
        this.c = r4;
        com.yy.hiyo.bbs.base.service.g r0 = this.a;
        if (r0 == null) goto L11;
        r0.pe(r4, r5, r6, new C1131b(r5, this, r7, r4));
        return;
    L11:
        return;
    L5:
        if (Intrinsics.c(this.c, r4) == false) goto L7;
    }
}
