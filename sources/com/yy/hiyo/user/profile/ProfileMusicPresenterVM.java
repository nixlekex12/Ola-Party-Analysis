package com.yy.hiyo.user.profile;

import android.content.Context;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetUserPostInfoRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ProfileMusicPresenterVM {

    @NotNull
    private final kotlin.j a;
    private com.yy.hiyo.user.profile.bbs.e b;

    @NotNull
    private final androidx.lifecycle.t<com.yy.hiyo.user.profile.bbs.d<BasePostInfo>> c;

    @NotNull
    private final androidx.lifecycle.t<com.yy.hiyo.user.profile.bbs.d<BasePostInfo>> d;

    @NotNull
    private final androidx.lifecycle.t<Boolean> e;
    private long f;

    @NotNull
    private String g;

    @NotNull
    private final List<BasePostInfo> h;

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.callback.b<GetUserPostInfoRes> {
        final /* synthetic */ com.yy.hiyo.user.profile.bbs.e a;
        final /* synthetic */ boolean b;
        final /* synthetic */ ProfileMusicPresenterVM c;

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.ProfileMusicPresenterVM$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2395a implements Runnable {
            final /* synthetic */ com.yy.hiyo.user.profile.bbs.e a;
            final /* synthetic */ GetUserPostInfoRes b;
            final /* synthetic */ boolean c;
            final /* synthetic */ ProfileMusicPresenterVM d;

            public RunnableC2395a(com.yy.hiyo.user.profile.bbs.e r1, GetUserPostInfoRes r2, boolean r3, ProfileMusicPresenterVM r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.hiyo.user.profile.bbs.e r0 = this.a;
                Long r1 = this.b.page.offset;
                Intrinsics.checkNotNullExpressionValue(r1, "it.page.offset");
                r0.e(r1.longValue());
                Long r2 = this.b.page.total;
                Intrinsics.checkNotNullExpressionValue(r2, "it.page.total");
                r0.g(r2.longValue());
                Long r3 = this.b.page.snap;
                Intrinsics.checkNotNullExpressionValue(r3, "it.page.snap");
                r0.f(r3.longValue());
                ArrayList r4 = new ArrayList();
                Iterator<PostInfo> r5 = this.b.posts.iterator();
            L4:
                if (r5.hasNext() == false) goto L27;
                PostInfo r6 = r5.next();
                com.yy.hiyo.bbs.base.q r7 = com.yy.hiyo.bbs.base.q.a;
                Intrinsics.checkNotNullExpressionValue(r6, "item");
                BasePostInfo r8 = r7.e(r6);
                if (r8 == null) goto L4;
                Iterator r9 = ProfileMusicPresenterVM.c(this.d).iterator();
            L9:
                if (r9.hasNext() == false) goto L23;
                Object r10 = r9.next();
                BasePostInfo r11 = (BasePostInfo) r10;
                String r12 = r11.getPostId();
                boolean r13 = false;
                if (r12 != null) goto L13;
            L16:
                boolean r14 = true;
            L17:
                if (r14 == true) goto L21;
                if (Intrinsics.c(r11.getPostId(), r8.getPostId()) == false) goto L21;
                r13 = true;
            L21:
                if (r13 == false) goto L9;
            L24:
                if (r10 != null) goto L4;
                r4.add(r8);
                ProfileMusicPresenterVM.c(this.d).add(r8);
                goto L4
            L13:
                if (r12.length() == 0) goto L16;
                r14 = false;
                goto L17
            L23:
                r10 = null;
                goto L24
            L27:
                if (this.c == false) goto L29;
                androidx.lifecycle.t r15 = ProfileMusicPresenterVM.b(this.d);
                com.yy.hiyo.user.profile.bbs.d r16 = new com.yy.hiyo.user.profile.bbs.d(r4, this.a, null, 4, null);
            L30:
                r15.n(r16);
                return;
            L29:
                r15 = ProfileMusicPresenterVM.d(this.d);
                r16 = new com.yy.hiyo.user.profile.bbs.d(r4, this.a, null, 4, null);
                goto L30
            }
        }

        a(com.yy.hiyo.user.profile.bbs.e r1, boolean r2, ProfileMusicPresenterVM r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetUserPostInfoRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r7, @Nullable String r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            if (this.b == false) goto L5;
            androidx.lifecycle.t r10 = ProfileMusicPresenterVM.b(this.c);
            Object r11 = new com.yy.hiyo.user.profile.bbs.d(kotlin.collections.r.m(), new com.yy.hiyo.user.profile.bbs.e(), null, 4, null);
        L6:
            r10.n(r11);
            return;
        L5:
            r10 = ProfileMusicPresenterVM.a(this.c);
            r11 = Boolean.TRUE;
            goto L6
        }

        public void a(@Nullable GetUserPostInfoRes r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            if (r7 == null) goto L6;
            com.yy.hiyo.user.profile.bbs.e r9 = this.a;
            boolean r0 = this.b;
            ProfileMusicPresenterVM r1 = this.c;
            com.yy.weight.extensions.a.C2724a r4 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new RunnableC2395a(r9, r7, r0, r1), 0, r4.a());
            return;
        }
    }

    public ProfileMusicPresenterVM(@NotNull Context r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        this.a = kotlin.k.b(ProfileMusicPresenterVM$userPostListService$2.INSTANCE);
        this.c = new androidx.lifecycle.t();
        this.d = new androidx.lifecycle.t();
        this.e = new androidx.lifecycle.t();
        this.f = r3;
        this.g = "";
        this.h = new ArrayList();
    }

    public static final /* synthetic */ androidx.lifecycle.t a(ProfileMusicPresenterVM r0) {
        return r0.e;
    }

    public static final /* synthetic */ androidx.lifecycle.t b(ProfileMusicPresenterVM r0) {
        return r0.d;
    }

    public static final /* synthetic */ List c(ProfileMusicPresenterVM r0) {
        return r0.h;
    }

    public static final /* synthetic */ androidx.lifecycle.t d(ProfileMusicPresenterVM r0) {
        return r0.c;
    }

    private final void h(long r10, com.yy.hiyo.user.profile.bbs.e r12, PostInfo r13, boolean r14) {
        if (r14 == true) goto L4;
        this.h.clear();
    L4:
        Page r5 = new Page.Builder().offset(Long.valueOf(r12.a())).snap(Long.valueOf(r12.b())).build();
        com.yy.hiyo.bbs.base.service.g r1 = k();
        if (r1 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r5, "page");
        r1.in(r10, r13, r5, 1, new a(r12, r14, this));
        return;
    }

    private final com.yy.hiyo.bbs.base.service.g k() {
        return (com.yy.hiyo.bbs.base.service.g) this.a.getValue();
    }

    public final long e() {
        return this.f;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> f() {
        return this.e;
    }

    @NotNull
    public final androidx.lifecycle.t<com.yy.hiyo.user.profile.bbs.d<BasePostInfo>> g() {
        return this.d;
    }

    public final void i(long r8) {
        this.f = r8;
        com.yy.hiyo.user.profile.bbs.e r0 = new com.yy.hiyo.user.profile.bbs.e();
        this.b = r0;
        r0.e(0);
        com.yy.hiyo.user.profile.bbs.e r1 = this.b;
        if (r1 != null) goto L5;
        Intrinsics.x("pageInfo");
        r1 = null;
    L5:
        h(r8, r1, null, false);
    }

    @NotNull
    public final androidx.lifecycle.t<com.yy.hiyo.user.profile.bbs.d<BasePostInfo>> j() {
        return this.c;
    }

    public final void l() {
        long r1 = this.f;
        com.yy.hiyo.user.profile.bbs.e r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("pageInfo");
        r0 = null;
    L5:
        h(r1, r0, null, true);
    }
}
