package com.yy.hiyo.bbs.bussiness.tag.tagedit;

import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.bussiness.tag.tagcreate.f0;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class TagEditVM extends BasePresenter<com.yy.hiyo.mvp.base.h> {
    public b a;

    @NotNull
    private final t<TagEditWindow.a> b;

    @NotNull
    private final t<String> c;

    @NotNull
    private final t<String> d;

    @NotNull
    private final t<Boolean> f;

    public static final class a implements f0.a {
        final /* synthetic */ TagEditVM a;

        a(TagEditVM r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagcreate.f0.a
        public void a(int r1, @Nullable Exception r2) {
            this.a.cf().n(Boolean.FALSE);
            ToastUtils.l(this.a.getMvpContext().getContext(), R.string.check_network_and_retry);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagcreate.f0.a
        public void onSuccess(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
            float r0 = this.a.getMvpContext().getContext().getResources().getDisplayMetrics().widthPixels;
            float r1 = r0 / 1.7777778f;
            TagEditVM r2 = this.a;
            String r3 = r2.bf().f();
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            TagEditVM.Ze(r2, r3, r5, r0, r1);
        }
    }

    public TagEditVM() {
        t<TagEditWindow.a> r0 = new t();
        this.b = r0;
        this.c = new t();
        this.d = new t();
        this.f = new t();
        r0.q(TagEditWindow.a.b.a);
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.g.class)).mc(new c(this), true);
    }

    public static /* synthetic */ void Xe(TagEditVM r0, com.yy.hiyo.bbs.base.bean.b r1) {
        Ye(r0, r1);
    }

    private static final void Ye(TagEditVM r1, com.yy.hiyo.bbs.base.bean.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.q(new TagEditWindow.a.C1132a(r2.v()));
    }

    public static final /* synthetic */ void Ze(TagEditVM r0, String r1, String r2, float r3, float r4) {
        r0.hf(r1, r2, r3, r4);
    }

    private final void hf(String r8, final String r9, final float r10, final float r11) {
        if (Intrinsics.c(r8, df().b()) == true) goto L5;
    L8:
        ((com.yy.hiyo.bbs.base.service.j) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.j.class)).vF(df().c(), df().d(), r8, r9, new TagEditVM$updateTag$1(r9, this, r10, r11));
        return;
    L5:
        if (Intrinsics.c(r9, df().a()) == false) goto L8;
        this.f.n(Boolean.FALSE);
        v.r().g(com.yy.appbase.a.s.j, 100);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    static /* synthetic */ void m723if(TagEditVM r1, String r2, String r3, float r4, float r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = r1.df().b();
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = r1.df().a();
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = 0.0f;
    L12:
        if ((r6 & 8) == 0) goto L14;
        r5 = 0.0f;
    L14:
        r1.hf(r2, r3, r4, r5);
    }

    @NotNull
    public final t<String> af() {
        return this.c;
    }

    @NotNull
    public final t<String> bf() {
        return this.d;
    }

    @NotNull
    public final t<Boolean> cf() {
        return this.f;
    }

    @NotNull
    public final b df() {
        b r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x(RemoteMessageConst.MessageBody.PARAM);
        return null;
    }

    @NotNull
    public final t<TagEditWindow.a> ef() {
        return this.b;
    }

    public final void ff(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void gf() {
        this.f.n(Boolean.TRUE);
        String r0 = this.c.f();
        String r1 = null;
        if (r0 != null) goto L5;
    L12:
        if (r1 != null) goto L18;
        String r2 = this.d.f();
        if (r2 != null) goto L16;
        r2 = "";
    L16:
        m723if(this, r2, null, 0.0f, 0.0f, 14, null);
        return;
    L18:
        return;
    L5:
        if (Intrinsics.c(df().a(), this.c.f()) == false) goto L7;
    L9:
        r0 = null;
    L10:
        if (r0 == null) goto L12;
        f0.a.c(r0, new a(this));
        r1 = r0;
        goto L12
    L7:
        if (new File(this.c.f()).exists() == false) goto L9;
        goto L9
    }
}
