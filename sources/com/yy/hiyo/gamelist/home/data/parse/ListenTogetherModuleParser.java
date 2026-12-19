package com.yy.hiyo.gamelist.home.data.parse;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.gamelist.home.adapter.item.listentogether.ListenTogetherItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import net.ihago.room.api.rrec.SongChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment"})
public final class ListenTogetherModuleParser extends com.yy.hiyo.gamelist.home.data.parse.a {

    @Nullable
    private com.yy.hiyo.gamelist.home.adapter.item.listentogether.b b;

    @NotNull
    private String c;

    @NotNull
    private final String[] d;

    public static final class a implements com.yy.hiyo.channel.base.l.g {
        final /* synthetic */ ListenTogetherModuleParser a;
        final /* synthetic */ Function1<com.yy.hiyo.gamelist.home.adapter.item.listentogether.b, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(ListenTogetherModuleParser r1, Function1<? super com.yy.hiyo.gamelist.home.adapter.item.listentogether.b, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.l.g
        public void onFail(int r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.channel.base.l.g
        public void onSuccess(@Nullable List<SongChannel> r13) {
            ArrayList r0 = new ArrayList();
            int r1 = 0;
            boolean r2 = true;
            if (r13 != null) goto L5;
        L7:
            r2 = false;
        L8:
            if (r2 == false) goto L12;
            int r3 = r13.size();
        L10:
            if (r1 >= r3) goto L12;
            SongChannel r4 = r13.get(r1);
            String r5 = r4.cid;
            Intrinsics.checkNotNullExpressionValue(r5, "channel.cid");
            String r6 = this.a.i()[r1 % this.a.i().length];
            String r7 = r4.owner_avatar;
            Intrinsics.checkNotNullExpressionValue(r7, "channel.owner_avatar");
            String r8 = r4.song;
            Intrinsics.checkNotNullExpressionValue(r8, "channel.song");
            Long r9 = r4.player_num;
            Intrinsics.checkNotNullExpressionValue(r9, "channel.player_num");
            r0.add(new ListenTogetherItemData(r5, r6, r7, r8, r9.longValue()));
            r1 = r1 + 1;
        L12:
            com.yy.hiyo.gamelist.home.adapter.item.listentogether.b r14 = new com.yy.hiyo.gamelist.home.adapter.item.listentogether.b("listen together", r0);
            if (r14.b() == false) goto L15;
            ListenTogetherModuleParser.g(this.a, r14);
        L15:
            this.b.invoke(r14);
            return;
        L5:
            if ((!r13.isEmpty()) != true) goto L7;
            goto L7
        }
    }

    public static final class b extends RecyclerView.l {
        final /* synthetic */ LinearModuleItemData a;

        b(LinearModuleItemData r1) {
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

    public ListenTogetherModuleParser(@NotNull j0 r5) {
        Intrinsics.checkNotNullParameter(r5, "mainParser");
        super(r5);
        this.c = "100";
        this.d = new String[]{"#38D08D", "#42BCFF", "#9586FF", "#FF85A5", "#FFB717"};
    }

    public static /* synthetic */ void e(Function1 r0, com.yy.hiyo.channel.base.l r1) {
        k(r0, r1);
    }

    public static final /* synthetic */ void f(ListenTogetherModuleParser r0, com.yy.hiyo.channel.base.l r1, Function1 r2) {
        r0.h(r1, r2);
    }

    public static final /* synthetic */ void g(ListenTogetherModuleParser r0, com.yy.hiyo.gamelist.home.adapter.item.listentogether.b r1) {
        r0.b = r1;
    }

    private final void h(com.yy.hiyo.channel.base.l r5, Function1<? super com.yy.hiyo.gamelist.home.adapter.item.listentogether.b, Unit> r6) {
        boolean r0 = false;
        com.yy.base.logger.m.l("ListenTogetherModuleParser", "fetchPostList begin", new Object[0]);
        com.yy.hiyo.gamelist.home.adapter.item.listentogether.b r1 = this.b;
        if (r1 != null) goto L5;
    L7:
        if (r0 == false) goto L9;
        com.yy.hiyo.gamelist.home.adapter.item.listentogether.b r2 = this.b;
        Intrinsics.e(r2);
        r6.invoke(r2);
    L9:
        r5.Sy(6, new a(this, r6));
        return;
    L5:
        if (r1.b() != true) goto L7;
        r0 = true;
        goto L7
    }

    private final void j(final Function1<? super com.yy.hiyo.channel.base.l, Unit> r4) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.d(com.yy.hiyo.channel.base.l.class, new l0(r4));
        return;
    }

    private static final void k(Function1 r1, com.yy.hiyo.channel.base.l r2) {
        Intrinsics.checkNotNullParameter(r1, "$next");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.invoke(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull final Map<Long, com.yy.hiyo.gamelist.home.data.t> r12, @NotNull final TabStatic r13, @NotNull final Tab r14) {
        Intrinsics.checkNotNullParameter(r12, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r13, "tabStatic");
        Intrinsics.checkNotNullParameter(r14, "tab");
        com.yy.base.logger.m.l("ListenTogetherModuleParser", "parse", new Object[0]);
        final LinearModuleItemData r1 = d().n(r12, r13, r14, new ListenTogetherModuleItemData());
        StringBuilder r3 = new StringBuilder();
        r3.append("parse tabId ");
        r3.append(r1.tabId);
        r3.append(", tabUiType ");
        r3.append(r1.tabUiType);
        r3.append(", ");
        r3.append(r13.Name);
        r3.append(", ");
        r3.append(r13.Desc);
        r3.append(" itemList size ");
        r3.append(r14.Items.size());
        r3.append(", , first itemType ");
        List<Item> r4 = r14.Items;
        if (r4 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue(r4, "Items");
        Item r5 = (Item) kotlin.collections.r.k0(r4, 0);
        if (r5 == null) goto L7;
        Long r6 = r5.Type;
    L8:
        r3.append(r6);
        r3.append(", hash ");
        r3.append(r1);
        com.yy.base.logger.m.l("ListenTogetherModuleParser", r3.toString(), new Object[0]);
        r1.itemDecoration = new b(r1);
        r1.viewType = 10016;
        j(new ListenTogetherModuleParser$parse$data$1$2(this, r1, r14, r12, r13));
        r1.hasMore = true;
        r1.desc = null;
        return r1;
    L7:
        r6 = null;
        goto L8
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType == TabTypeEnum.TabListenTogetherEnt) goto L5;
    L7:
        return false;
    L5:
        if (((int) r3.UIType.longValue()) != TabUIType.TabUITypeGrid_1_n_slider.getValue()) goto L7;
        return true;
    }

    @NotNull
    public final String[] i() {
        return this.d;
    }
}
