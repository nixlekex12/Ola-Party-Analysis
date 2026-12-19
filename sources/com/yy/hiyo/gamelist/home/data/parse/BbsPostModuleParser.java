package com.yy.hiyo.gamelist.home.data.parse;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment"})
public final class BbsPostModuleParser extends com.yy.hiyo.gamelist.home.data.parse.a {

    @Nullable
    private com.yy.hiyo.gamelist.home.adapter.item.bbspost.b b;

    @NotNull
    private String c;

    @NotNull
    private ConcurrentHashMap<Long, Function1<com.yy.hiyo.gamelist.home.adapter.item.bbspost.b, Unit>> d;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ LinearModuleItemData a;

        a(LinearModuleItemData r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            r2.setEmpty();
            int r6 = r4.getChildLayoutPosition(r3);
            if (r6 != 0) goto L7;
            r2.left = AModuleData.DP_15;
            int r7 = AModuleData.DP_5;
        L5:
            r2.right = r7;
            if (com.yy.base.utils.e0.i() == false) goto L14;
            int r8 = r2.left;
            r2.left = r2.right;
            r2.right = r8;
            return;
        L14:
            return;
        L7:
            if (r6 != (this.a.itemList.size() - 1)) goto L9;
            r2.left = AModuleData.DP_5;
            r7 = AModuleData.DP_15;
            goto L5
        L9:
            r7 = AModuleData.DP_5;
            r2.left = r7;
            goto L5
        }
    }

    public BbsPostModuleParser(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
        this.c = "100";
        this.d = new ConcurrentHashMap();
    }

    public static /* synthetic */ void e(BbsPostModuleParser r0, LinearModuleItemData r1, Tab r2, Map r3, TabStatic r4, com.yy.hiyo.bbs.base.service.g r5) {
        k(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ ConcurrentHashMap f(BbsPostModuleParser r0) {
        return r0.d;
    }

    public static final /* synthetic */ String g(BbsPostModuleParser r0) {
        return r0.c;
    }

    public static final /* synthetic */ void h(BbsPostModuleParser r0, com.yy.hiyo.gamelist.home.adapter.item.bbspost.b r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void i(BbsPostModuleParser r0, String r1) {
        r0.c = r1;
    }

    private final void j(final long r5, com.yy.hiyo.bbs.base.service.g r7, Function1<? super com.yy.hiyo.gamelist.home.adapter.item.bbspost.b, Unit> r8) {
        boolean r1 = false;
        com.yy.base.logger.m.l("HomeUiParse_bbs_post", r5 + " fetchPostList begin", new Object[0]);
        com.yy.hiyo.gamelist.home.adapter.item.bbspost.b r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        if (r1 == false) goto L11;
        com.yy.hiyo.gamelist.home.adapter.item.bbspost.b r6 = this.b;
        Intrinsics.e(r6);
        r8.invoke(r6);
        return;
    L11:
        if (this.d.get(Long.valueOf(r5)) == null) goto L14;
        this.d.put(Long.valueOf(r5), r8);
        return;
    L14:
        this.d.put(Long.valueOf(r5), r8);
        r7.Vp(new BbsPostModuleParser$fetchPostList$1(this, r5));
        return;
    L5:
        if (r0.b() != true) goto L7;
        r1 = true;
        goto L7
    }

    private static final void k(final BbsPostModuleParser r9, final LinearModuleItemData r10, final Tab r11, final Map r12, final TabStatic r13, com.yy.hiyo.bbs.base.service.g r14) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$this_apply");
        Intrinsics.checkNotNullParameter(r11, "$tab");
        Intrinsics.checkNotNullParameter(r12, "$gameStaticMap");
        Intrinsics.checkNotNullParameter(r13, "$tabStatic");
        long r0 = r10.tabId;
        Intrinsics.checkNotNullExpressionValue(r14, "postService");
        r9.j(r0, r14, new BbsPostModuleParser$parse$1$2$1(r10, r11, r9, r12, r13));
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull final Map<Long, com.yy.hiyo.gamelist.home.data.t> r12, @NotNull final TabStatic r13, @NotNull final Tab r14) {
        Intrinsics.checkNotNullParameter(r12, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r13, "tabStatic");
        Intrinsics.checkNotNullParameter(r14, "tab");
        com.yy.base.logger.m.l("HomeUiParse_bbs_post", "parse " + r14.ModelID + ", " + r13.TID, new Object[0]);
        final LinearModuleItemData r0 = d().f(r12, r13, r14);
        StringBuilder r3 = new StringBuilder();
        r3.append("parse tabId ");
        r3.append(r0.tabId);
        r3.append(", tabUiType ");
        r3.append(r0.tabUiType);
        r3.append(", ");
        r3.append(r13.Name);
        r3.append(", ");
        r3.append(r13.Desc);
        r3.append(" itemList size ");
        r3.append(r14.Items.size());
        r3.append(", , first itemType ");
        List<Item> r1 = r14.Items;
        if (r1 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue(r1, "Items");
        Item r2 = (Item) kotlin.collections.r.k0(r1, 0);
        if (r2 == null) goto L7;
        Long r4 = r2.Type;
    L8:
        r3.append(r4);
        r3.append(", hash ");
        r3.append(r0);
        com.yy.base.logger.m.b("HomeUiParse_bbs_post", r3.toString(), new Object[0]);
        r0.itemDecoration = new a(r0);
        r0.viewType = 10007;
        r0.jumpUri = com.yy.base.env.a.a() + "bbs/square?discover=1";
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L11;
        r5.d(com.yy.hiyo.bbs.base.service.g.class, new i(this, r0, r14, r12, r13));
    L11:
        return r0;
    L7:
        r4 = null;
        goto L8
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r4, @NotNull TabStatic r5) {
        Intrinsics.checkNotNullParameter(r4, "tab");
        Intrinsics.checkNotNullParameter(r5, "tabStatic");
        Long r6 = r5.UIType;
        long r0 = TabUIType.TabUITypeBBSInvitation_people.getValue();
        if (r6 != null) goto L6;
    L8:
        return false;
    L6:
        if (r6.longValue() != r0) goto L8;
        return true;
    }
}
