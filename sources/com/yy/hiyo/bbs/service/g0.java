package com.yy.hiyo.bbs.service;

import androidx.annotation.UiThread;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.ZhenYiYueReq;
import net.ihago.bbs.srv.mgr.ZhenYiYueRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 implements com.yy.hiyo.bbs.base.service.h {

    @NotNull
    private final ArrayList<String> a;

    @NotNull
    private final Runnable b;
    private boolean c;

    public static final class a extends com.yy.hiyo.proto.callback.k<ZhenYiYueRes> {
        a() {
            super("ZhenYiYueReq");
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<ZhenYiYueRes> {
        b() {
            super("ZhenYiYueReq");
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<ZhenYiYueRes> {
        c() {
            super("ZhenYiYueReq");
        }
    }

    public g0() {
        this.a = new ArrayList();
        this.b = new f0(this);
    }

    public static /* synthetic */ void b(g0 r0) {
        d(r0);
    }

    private final void c(List<String> r3) {
        ZhenYiYueReq r4 = new ZhenYiYueReq.Builder().post_ids(r3).build();
        com.yy.hiyo.proto.r.o().M(r4, new a());
    }

    private static final void d(g0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c = false;
        r1.c(r1.a);
        r1.a.clear();
    }

    @Override // com.yy.hiyo.bbs.base.service.h
    @UiThread
    public void DM(@NotNull List<String> r3) {
        Intrinsics.checkNotNullParameter(r3, "postIdList");
        this.a.addAll(r3);
        if (this.c == true) goto L6;
        com.yy.base.taskexecutor.u.X(this.b, 5000);
        this.c = true;
        return;
    }

    @Override // com.yy.hiyo.bbs.base.service.h
    public void Ef(@Nullable String r1) {
        com.yy.hiyo.bbs.base.service.h.a.a(this, r1);
    }

    @Override // com.yy.hiyo.bbs.base.service.h
    public void Zk(@NotNull List<String> r3) {
        Intrinsics.checkNotNullParameter(r3, "postIdList");
        ZhenYiYueReq r4 = new ZhenYiYueReq.Builder().click_post_ids(r3).build();
        com.yy.hiyo.proto.r.o().M(r4, new b());
    }

    @Override // com.yy.hiyo.bbs.base.service.h
    public void bj(@NotNull BasePostInfo r9, int r10, long r11, int r13, int r14) {
        Intrinsics.checkNotNullParameter(r9, "postInfo");
        b1.a.M0(r9, r10, r11, r13, r14);
    }

    @Override // com.yy.hiyo.bbs.base.service.h
    public void rf(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        ZhenYiYueReq r4 = new ZhenYiYueReq.Builder().uninteresting_post_ids(kotlin.collections.r.e(r3)).build();
        com.yy.hiyo.proto.r.o().M(r4, new c());
    }
}
