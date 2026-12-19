package com.yy.hiyo.im.session.presenter;

import android.view.View;
import com.yy.hiyo.im.session.bean.StartShowNoticeBean;
import com.yy.hiyo.im.session.model.ChatSession;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class u0 extends f {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.im.session.bean.f d;

    @NotNull
    private final com.yy.hiyo.im.session.bean.e f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public u0() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(19, StartShowNoticeBean.class, com.yy.hiyo.im.session.model.z.class);
    }

    private final void D() {
        com.yy.base.logger.m.l("NoticeStartShowPresenter", "cleanRedCount", new Object[0]);
        ChatSession r1 = v("-12");
        if (r1 == null) goto L6;
        r1.x0(0);
    L6:
        this.b.k(r1);
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(@Nullable com.yy.framework.core.m r1, @Nullable com.yy.hiyo.im.session.h.a r2) {
        super.C(r1, r2);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.p, this);
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void a() {
        super.a();
        if (v("-12") == null) goto L6;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_notify_anchor_show"));
        return;
    }

    @Override // com.yy.hiyo.im.session.h
    @NotNull
    public com.yy.hiyo.im.session.bean.e c() {
        return this.f;
    }

    @Override // com.yy.hiyo.im.session.h
    public long f(@Nullable ChatSession<?> r3) {
        return 0;
    }

    @Override // com.yy.hiyo.im.session.h
    @NotNull
    public com.yy.hiyo.im.session.bean.f i() {
        return this.d;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void j(@Nullable ChatSession<?> r1, @Nullable View r2, int r3, int r4) {
        super.j(r1, r2, r3, r4);
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.OPEN_NOTICE_START_SHOW_LIST);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_notify_anchor_click"));
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        super.notify(r3);
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        D();
        return;
    L10:
        return;
    L5:
        if (r3.a != com.yy.hiyo.im.q.p) goto L7;
        r0 = true;
        goto L7
    }
}
