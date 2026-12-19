package com.yy.hiyo.channel.module.endpage.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.proto.callback.k;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.starry.GetStarryInfoReq;
import net.ihago.money.api.starry.GetStarryInfoRes;
import net.ihago.money.api.starry.StarryInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class StarInfoVM extends BasePresenter<h> {

    @NotNull
    private final LiveData<Boolean> a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<f> b;
    private int c;

    public static final class a extends k<GetStarryInfoRes> {
        final /* synthetic */ StarInfoVM g;

        a(StarInfoVM r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetStarryInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetStarryInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetStarryInfoRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            this.g.ff(r2.info);
        }
    }

    public StarInfoVM() {
        this.a = StarModel.a.d();
        this.b = new com.yy.appbase.safelivedata.a();
    }

    public static /* synthetic */ void Xe(StarryInfo r0, StarInfoVM r1, List r2) {
        gf(r0, r1, r2);
    }

    public static /* synthetic */ e Ye(long r0, List r2) {
        return cf(r0, r2);
    }

    private static final e cf(long r4, List r6) {
        Intrinsics.checkNotNullExpressionValue(r6, "list");
        Iterator r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        Object r0 = r7.next();
        if (((e) r0).a() != r4) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L4;
    L13:
        return (e) r0;
    L8:
        r1 = false;
        goto L9
    L11:
        r0 = null;
        goto L13
    }

    private static final void gf(StarryInfo r10, StarInfoVM r11, List r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        if (r10 == null) goto L42;
        List<b> r1 = null;
        if (r12 == null) goto L19;
        Iterator r13 = r12.iterator();
    L8:
        if (r13.hasNext() == false) goto L15;
        Object r3 = r13.next();
        if (((e) r3).a() != (r10.level.longValue() + 1)) goto L12;
        boolean r4 = true;
    L13:
        if (r4 == false) goto L8;
    L16:
        e r5 = (e) r3;
        if (r5 == null) goto L19;
        r1 = r5.b();
        goto L19
    L12:
        r4 = false;
        goto L13
    L15:
        r3 = null;
    L19:
        if (r1 != null) goto L21;
        r1 = r.m();
    L21:
        ArrayList r14 = new ArrayList();
        Iterator<T> r6 = r1.iterator();
    L23:
        if (r6.hasNext() == false) goto L30;
        Object r7 = r6.next();
        if (((b) r7).c() < 1000) goto L27;
        boolean r8 = true;
    L28:
        if (r8 == false) goto L23;
        r14.add(r7);
        goto L23
    L27:
        r8 = false;
        goto L28
    L30:
        List r0 = r.X0(r1);
        r0.removeAll(r14);
        r0.addAll(r14);
        com.yy.appbase.safelivedata.a<f> r15 = r11.df();
        Long r16 = r10.starry_total;
        Intrinsics.checkNotNullExpressionValue(r16, "info.starry_total");
        long r9 = r16.longValue();
        String r17 = UriProvider.i1();
        Intrinsics.checkNotNullExpressionValue(r17, "getStarLevelRule()");
        r15.q(new f(r9, r0, r17));
        m.l("EndVM", "parseStarInfo " + r11.df().f(), new Object[0]);
        return;
    }

    public void Ze(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        boolean r1 = false;
        m.l("EndVM", "enterRule " + r5, new Object[0]);
        if (r5.length() <= 0) goto L5;
        r1 = true;
    L5:
        if (r1 == false) goto L8;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r5);
        return;
    }

    public final void af(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.hiyo.proto.r.o().I(r4, new GetStarryInfoReq.Builder().build(), new a(this));
    }

    @NotNull
    public final LiveData<e> bf(final long r3) {
        LiveData<e> r4 = c0.a(StarModel.a.a(), new d(r3));
        Intrinsics.checkNotNullExpressionValue(r4, "map(StarModel.levelConfi…evel == level }\n        }");
        return r4;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<f> df() {
        return this.b;
    }

    @NotNull
    public final LiveData<Boolean> ef() {
        return this.a;
    }

    public final void ff(@Nullable final StarryInfo r4) {
        StarModel.a.a().j(mo770getLifeCycleOwner(), new c(r4, this));
    }

    public final void hf() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60086411").p("function_id", "close_pg_star_level_click");
        int r1 = this.c;
        if (r1 != 0) goto L6;
        String r2 = "1";
    L9:
        i.O(r0.p("tab_type", r2));
        return;
    L6:
        if (r1 != 1) goto L8;
        r2 = "3";
        goto L9
    L8:
        r2 = "2";
        goto L9
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m765if() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60086411").p("function_id", "close_pg_star_level_show");
        int r1 = this.c;
        if (r1 != 0) goto L6;
        String r2 = "1";
    L9:
        i.O(r0.p("tab_type", r2));
        return;
    L6:
        if (r1 != 1) goto L8;
        r2 = "3";
        goto L9
    L8:
        r2 = "2";
        goto L9
    }

    public final void jf(int r1) {
        this.c = r1;
    }
}
