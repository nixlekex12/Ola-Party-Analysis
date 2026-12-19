package com.yy.hiyo.gamelist.home.data.parse;

import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.gamelist.home.adapter.item.operategame.OperateGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.operategame.OperateGameSubItemData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.game.srv.gameinfo.GameTab;
import net.ihago.game.srv.gameinfo.GetOperateGamesReq;
import net.ihago.game.srv.gameinfo.GetOperateGamesRes;
import net.ihago.game.srv.gameinfo.OperateGamesItemInfo;
import net.ihago.game.srv.gameinfo.OperateGamesTabInfo;
import net.ihago.rec.srv.home.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class o0 {

    @NotNull
    private static final a d = null;

    @NotNull
    private final Map<Long, Boolean> a;

    @NotNull
    private final Map<Long, LinearModuleItemData> b;

    @NotNull
    private final androidx.collection.f<Long, OperateGamesTabInfo> c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetOperateGamesRes> {
        final /* synthetic */ o0 g;
        final /* synthetic */ long h;
        final /* synthetic */ List<GameTab> i;
        final /* synthetic */ Item j;

        b(o0 r1, long r2, List<GameTab> r4, Item r5) {
            this.g = r1;
            this.h = r2;
            this.i = r4;
            this.j = r5;
            super("OperateGameModel");
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 0;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetOperateGamesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            o0.d(this.g, this.h);
            super.u(r5, r6);
            o0.e(this.g, this.h, false);
            com.yy.base.logger.m.l("OperateGameModel", "requestOperateGames error " + r5 + ' ' + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetOperateGamesRes) r1, r2, r4);
        }

        public void x(@NotNull GetOperateGamesRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, "res");
            super.w(r7, r8, r10);
            o0.e(this.g, this.h, false);
            com.yy.base.logger.m.l("OperateGameModel", "requestOperateGames " + r7.tabs.size() + ' ' + r10 + ' ' + r8, new Object[0]);
            if (q(r8) == false) goto L25;
            List<OperateGamesTabInfo> r9 = r7.tabs;
            Intrinsics.checkNotNullExpressionValue(r9, "res.tabs");
            long r11 = this.h;
            Iterator<T> r12 = r9.iterator();
        L6:
            if (r12.hasNext() == false) goto L16;
            Object r13 = r12.next();
            Long r0 = ((OperateGamesTabInfo) r13).tid;
            if (r0 != null) goto L11;
        L13:
            boolean r1 = false;
        L14:
            if (r1 == false) goto L6;
        L17:
            OperateGamesTabInfo r14 = (OperateGamesTabInfo) r13;
            if (r14 == null) goto L25;
            o0 r15 = this.g;
            long r16 = this.h;
            List<GameTab> r2 = this.i;
            Item r3 = this.j;
            if (r14.items.size() != 3) goto L24;
            o0.b(r15).put(r14.tid, r14);
            LinearModuleItemData r17 = (LinearModuleItemData) o0.a(r15).get(Long.valueOf(r16));
            if (r17 == null) goto L25;
            o0.c(r15, r17, r2, r3, r14);
            goto L25
        L24:
            com.yy.base.logger.m.l("OperateGameModel", "requestOperateGames tid=" + r14.tid + ", items != 3", new Object[0]);
            goto L25
        L11:
            if (r0.longValue() != r11) goto L13;
            r1 = true;
            goto L14
        L16:
            r13 = null;
        L25:
            o0.d(this.g, this.h);
        }
    }

    static {
        d = new a(null);
    }

    public o0() {
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new androidx.collection.f(2);
    }

    public static final /* synthetic */ Map a(o0 r0) {
        return r0.b;
    }

    public static final /* synthetic */ androidx.collection.f b(o0 r0) {
        return r0.c;
    }

    public static final /* synthetic */ void c(o0 r0, LinearModuleItemData r1, List r2, Item r3, OperateGamesTabInfo r4) {
        r0.f(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void d(o0 r0, long r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ void e(o0 r0, long r1, boolean r3) {
        r0.k(r1, r3);
    }

    private final void f(LinearModuleItemData r6, List<GameTab> r7, Item r8, OperateGamesTabInfo r9) {
        List<OperateGamesItemInfo> r10 = r9.items;
        Intrinsics.checkNotNullExpressionValue(r10, "operateGamesTabInfo.items");
        ArrayList r11 = new ArrayList(kotlin.collections.r.w(r10, 10));
        Iterator<T> r12 = r10.iterator();
        int r0 = 0;
    L4:
        if (r12.hasNext() == false) goto L9;
        Object r1 = r12.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        OperateGamesItemInfo r3 = (OperateGamesItemInfo) r1;
        Intrinsics.checkNotNullExpressionValue(r3, "itemInfo");
        OperateGameSubItemData r4 = new OperateGameSubItemData(r3);
        r4.moduleData = r6;
        r4.moduleColumn = r0;
        r4.itemId = r8.ItemID;
        r4.contentId = r8.ContentId;
        r4.itemIndex = r2;
        r11.add(r4);
        r0 = r2;
        goto L4
    L9:
        OperateGameItemData r13 = new OperateGameItemData(r11);
        r13.moduleData = r6;
        r13.itemId = r8.ItemID;
        r13.contentId = r8.ContentId;
        r6.itemList.clear();
        r6.itemList.add(r13);
        r6.notifyItemDataChange();
    }

    private final boolean g(long r2) {
        return Intrinsics.c(this.a.get(Long.valueOf(r2)), Boolean.TRUE);
    }

    private final void h(long r2) {
        this.b.remove(Long.valueOf(r2));
    }

    private final void j(LinearModuleItemData r4) {
        this.b.put(Long.valueOf(r4.tabId), r4);
    }

    private final void k(long r1, boolean r3) {
        Long r2 = Long.valueOf(r1);
        Boolean r4 = Boolean.valueOf(r3);
        this.a.put(r2, r4);
    }

    public final void i(@NotNull LinearModuleItemData r9, @NotNull List<GameTab> r10, @NotNull Item r11) {
        Intrinsics.checkNotNullParameter(r9, "moduleData");
        Intrinsics.checkNotNullParameter(r10, "tabs");
        Intrinsics.checkNotNullParameter(r11, "item");
        long r3 = r9.tabId;
        OperateGamesTabInfo r0 = this.c.get(Long.valueOf(r3));
        if (r0 == null) goto L6;
        f(r9, r10, r11, r0);
        return;
    L6:
        j(r9);
        if (g(r3) == false) goto L9;
        return;
    L9:
        k(r3, true);
        GetOperateGamesReq r12 = new GetOperateGamesReq.Builder().tabs(r10).build();
        com.yy.hiyo.proto.r.o().H(r12, new b(this, r3, r10, r11));
    }
}
