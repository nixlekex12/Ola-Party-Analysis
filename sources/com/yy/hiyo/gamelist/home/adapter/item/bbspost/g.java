package com.yy.hiyo.gamelist.home.adapter.item.bbspost;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends com.yy.hiyo.gamelist.home.adapter.item.a<com.yy.hiyo.gamelist.home.adapter.item.bbspost.a> {

    @NotNull
    private static final a a = null;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Function1<BbsPostItemData, Unit> {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        public void a(@NotNull BbsPostItemData r8) {
            Intrinsics.checkNotNullParameter(r8, "it");
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.C0726a.a;
            Bundle r1 = new Bundle();
            boolean r2 = true;
            r1.putSerializable("bbs_post_detail_post_list", r.g(new BasePostInfo[]{r8.getPost()}));
            r1.putSerializable("bbs_post_detail_postinfo", r8.getPost());
            r1.putSerializable("bbs_post_detail_postid", r8.getPostId());
            r1.putInt("bbs_post_detail_from", 8);
            r1.putBoolean("needBackToSquare", false);
            if (r8.getPostPlan() != 2) goto L5;
            boolean r3 = true;
        L6:
            r1.putBoolean("bbs_post_detail_entry_video", r3);
            if (r8.getPostPlan() == 2) goto L10;
            r2 = false;
        L10:
            r1.putBoolean("bbs_post_detail_entry_fromhagotv", r2);
            r0.setData(r1);
            v.r().v(r0);
            g.h(this.a, r8.getPostId());
            g.i(this.a, r8.getPost());
            return;
        L5:
            r3 = false;
            goto L6
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BbsPostItemData r1) {
            a(r1);
            return Unit.a;
        }
    }

    static {
        a = new a(null);
    }

    public g() {
    }

    public static final /* synthetic */ void h(g r0, String r1) {
        r0.j(r1);
    }

    public static final /* synthetic */ void i(g r0, BasePostInfo r1) {
        r0.l(r1);
    }

    private final void j(String r4) {
        m.l("BbsPostItemPresenter", "markClicked " + r4, new Object[0]);
        ((com.yy.hiyo.bbs.base.service.h) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.h.class)).Ef(r4);
    }

    private final void l(BasePostInfo r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "index_post_card_click").p("post_id", r4.getPostId()).p("token", r4.getToken()).p("post_pg_source", com.yy.hiyo.bbs.base.d.a.b(22)));
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return k(r1, r2);
    }

    @NotNull
    public com.yy.hiyo.gamelist.home.adapter.item.bbspost.a k(@NotNull ViewGroup r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "parent");
        b r0 = new b(this);
        if (r7 != 20021) goto L5;
        com.yy.hiyo.gamelist.databinding.g r8 = com.yy.hiyo.gamelist.databinding.g.a(X2CUtils.inflate(r6.getContext(), R.layout.home_item_bbs_post_v1, r6, false));
        Intrinsics.checkNotNullExpressionValue(r8, "bind(itemView)");
        return new c(r8, r0);
    L5:
        if (r7 != 20027) goto L7;
        com.yy.hiyo.gamelist.databinding.h r9 = com.yy.hiyo.gamelist.databinding.h.a(X2CUtils.inflate(r6.getContext(), R.layout.home_item_bbs_post_v2, r6, false));
        Intrinsics.checkNotNullExpressionValue(r9, "bind(itemView)");
        return new d(r9, r0);
    L7:
        if (r7 == 20050) goto L9;
        com.yy.hiyo.gamelist.databinding.g r10 = com.yy.hiyo.gamelist.databinding.g.a(X2CUtils.inflate(r6.getContext(), R.layout.home_item_bbs_post_v1, r6, false));
        Intrinsics.checkNotNullExpressionValue(r10, "bind(itemView)");
        return new c(r10, r0);
    L9:
        View r11 = X2CUtils.inflate(r6.getContext(), R.layout.home_item_bbs_post_v3, r6, false);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView");
        return new e(r11, r0);
    }
}
