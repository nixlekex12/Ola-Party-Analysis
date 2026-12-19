package com.yy.im.module.room.post;

import androidx.annotation.MainThread;
import com.live.party.R;
import com.yy.appbase.data.ChatSessionDBBean;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.im.v;
import com.yy.im.module.room.WhoHasSeenMeGuideStep;
import com.yy.im.module.room.z;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public abstract class BasePostItemComponent {

    @NotNull
    private final String a;

    public static final class a implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ BasePostItemComponent a;
        final /* synthetic */ long b;
        final /* synthetic */ com.yy.im.module.room.refactor.callback.c c;

        a(BasePostItemComponent r1, long r2, com.yy.im.module.room.refactor.callback.c r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.d(this.a.g(), "getRecommendGame onFail code: " + r2, new Object[0]);
        }

        public void a(@Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (r3 != null) goto L5;
        L8:
            boolean r0 = true;
        L9:
            if (r0 == false) goto L12;
            m.d(this.a.g(), "getRecommendGame onSuccess but no data.", new Object[0]);
            return;
        L12:
            com.yy.im.model.a r5 = com.yy.im.module.room.utils.b.o(r3, this.b);
            this.c.w7(r5);
            z.a.b(this.b, WhoHasSeenMeGuideStep.FIRST_GAME_RECOMMEND);
            this.a.j(this.b, this.c);
            return;
        L5:
            if (h.C(r3) == true) goto L8;
            r0 = false;
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ j b;
        final /* synthetic */ n c;
        final /* synthetic */ String d;

        public b(ArrayList r1, j r2, n r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList r0 = this.a;
            if (r0 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L11;
            ChatSessionDBBean r2 = new ChatSessionDBBean();
            r2.B(this.d);
            this.b.u(r2);
            long r3 = 0;
        L12:
            this.c.invoke(this.b, r2, Long.valueOf(r3));
            return;
        L11:
            Object r4 = this.a.get(0);
            Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.data.ChatSessionDBBean");
            r2 = (ChatSessionDBBean) r4;
            r3 = r2.f();
            goto L12
        L5:
            if (r0.isEmpty() == true) goto L8;
            r1 = false;
            goto L9
        }
    }

    public BasePostItemComponent() {
        String r0 = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(r0, "this.javaClass.simpleName");
        this.a = r0;
    }

    public static /* synthetic */ void a(j r0, n r1, String r2, ArrayList r3) {
        e(r0, r1, r2, r3);
    }

    private final void d(final String r2, final j<ChatSessionDBBean> r3, final n<? super j<ChatSessionDBBean>, ? super ChatSessionDBBean, ? super Long, Unit> r4) {
        r3.H(r2, new com.yy.im.module.room.post.a(r3, r4, r2));
    }

    private static final void e(j r2, n r3, String r4, ArrayList r5) {
        Intrinsics.checkNotNullParameter(r2, "$chatSessionDb");
        Intrinsics.checkNotNullParameter(r3, "$block");
        Intrinsics.checkNotNullParameter(r4, "$session");
        if (u.O() == false) goto L6;
        u.S(new b(r5, r2, r3, r4));
        return;
    L6:
        if (r5 != null) goto L8;
    L11:
        boolean r1 = true;
    L12:
        if (r1 == false) goto L14;
        ChatSessionDBBean r6 = new ChatSessionDBBean();
        r6.B(r4);
        r2.u(r6);
        long r0 = 0;
    L15:
        r3.invoke(r2, r6, Long.valueOf(r0));
        return;
    L14:
        Object r7 = r5.get(0);
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.appbase.data.ChatSessionDBBean");
        r6 = (ChatSessionDBBean) r7;
        r0 = r6.f();
        goto L15
    L8:
        if (r5.isEmpty() == true) goto L11;
        r1 = false;
        goto L12
    }

    private final j<ChatSessionDBBean> f() {
        o r0 = (o) ServiceManagerProxy.getService(o.class);
        if (r0 != null) goto L5;
        return null;
    L5:
        j<ChatSessionDBBean> r1 = r0.uc(ChatSessionDBBean.class);
        if ((r1 instanceof j) == true) goto L9;
        r1 = null;
    L9:
        if (r1 != null) goto L11;
        return null;
    L11:
        return r1;
    }

    public final void b(int r4, long r5, @NotNull com.yy.im.module.room.refactor.callback.c r7) {
        Intrinsics.checkNotNullParameter(r7, "vmCallback");
        m.l(this.a, "start check insert recommend game.", new Object[0]);
        if (z.a.a(r5) < WhoHasSeenMeGuideStep.FIRST_GAME_RECOMMEND.getValue()) goto L6;
        return;
    L6:
        if (r4 == 12) goto L8;
        return;
    L8:
        f.a.a(r5, new a(this, r5, r7));
    }

    protected abstract void c(long r1, @NotNull j<ChatSessionDBBean> r3, @NotNull ChatSessionDBBean r4, long r5, @NotNull Function1<? super BasePostInfo, Unit> r7);

    @NotNull
    protected final String g() {
        return this.a;
    }

    @NotNull
    protected abstract PostItemVersion h();

    public void i(@NotNull ImMessageDBBean r2) {
        Intrinsics.checkNotNullParameter(r2, "postMessage");
    }

    @MainThread
    protected final void j(long r5, @NotNull com.yy.im.module.room.refactor.callback.c r7) {
        Intrinsics.checkNotNullParameter(r7, "vmCallback");
        z r0 = z.a;
        int r1 = r0.a(r5);
        WhoHasSeenMeGuideStep r2 = WhoHasSeenMeGuideStep.SECOND_BREAK_ICE_NOTICE;
        if (r1 < r2.getValue()) goto L6;
        return;
    L6:
        if (r7.q1() == true) goto L8;
        r7.w7(com.yy.im.module.room.utils.b.k(x0.k(R.string.tips_who_has_seen_me_break_ice), r5));
    L8:
        com.yy.hiyo.im.session.base.report.a.a.n();
        r0.b(r5, r2);
    }

    @MainThread
    public final void k(@NotNull BasePostInfo r2, int r3, long r4, @NotNull com.yy.im.module.room.refactor.callback.c r6) {
        Intrinsics.checkNotNullParameter(r2, "basePostInfo");
        Intrinsics.checkNotNullParameter(r6, "vmCallback");
        com.yy.im.model.a r0 = com.yy.im.module.room.utils.b.q(r2, r4, h());
        if (r0 != null) goto L6;
        b(r3, r4, r6);
        return;
    L6:
        r6.w7(r0);
        z.a.b(r4, WhoHasSeenMeGuideStep.FIRST_GAME_RECOMMEND);
        j(r4, r6);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_post_card_show").p("act_uid", String.valueOf(r4)).p("recommend_post_id", String.valueOf(r2.getPostId())));
    }

    public void l(int r3, final long r4, @NotNull final Function1<? super BasePostInfo, Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "block");
        String r5 = v.e(com.yy.appbase.account.b.n(), r4);
        if (r5 != null) goto L5;
    L8:
        boolean r0 = true;
    L10:
        if (r0 == false) goto L13;
        r6.invoke(null);
        return;
    L13:
        j<ChatSessionDBBean> r1 = f();
        if (r1 != null) goto L17;
        r6.invoke(null);
        return;
    L17:
        Intrinsics.checkNotNullExpressionValue(r5, "session");
        d(r5, r1, new BasePostItemComponent$loadPost$1(this, r4, r6));
        return;
    L5:
        if (h.C(r5) == true) goto L8;
        r0 = false;
        goto L10
    }
}
