package com.yy.hiyo.gamelist.home.data.parse;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.withfriends.ThreeDFriendData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.strategy.GetPlayWithFriendsReq;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ThreeDFriendsModuleParser extends com.yy.hiyo.gamelist.home.data.parse.a {

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final ConcurrentHashMap<Long, List<ThreeDFriendData>> c;

    @NotNull
    private final ConcurrentHashMap<Long, CopyOnWriteArrayList<LinearModuleItemData>> d;
    private long f;

    @Nullable
    private LinearModuleItemData g;

    @SourceDebugExtension
    public static final class a extends RecyclerView.l {
        final /* synthetic */ LinearModuleItemData a;

        a(LinearModuleItemData r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r3, @NotNull View r4, @NotNull RecyclerView r5, @NotNull RecyclerView.x r6) {
            Intrinsics.checkNotNullParameter(r3, "outRect");
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "parent");
            Intrinsics.checkNotNullParameter(r6, "state");
            super.getItemOffsets(r3, r4, r5, r6);
            int r7 = r5.getChildAdapterPosition(r4);
            if (r7 != 0) goto L6;
            r3.left = com.yy.base.utils.w0.d(7);
        L5:
            r3.right = 0;
        L11:
            if (com.yy.base.utils.e0.i() == false) goto L14;
            int r8 = r3.left;
            r3.left = r3.right;
            r3.right = r8;
            return;
        L14:
            return;
        L6:
            List<AItemData> r0 = this.a.itemList;
            Intrinsics.checkNotNullExpressionValue(r0, "moduleData.itemList");
            if (r7 != kotlin.collections.r.o(r0)) goto L9;
            r3.right = com.yy.base.utils.w0.d(7);
            r3.left = 0;
            goto L11
        L9:
            r3.left = 0;
            goto L5
        }
    }

    public ThreeDFriendsModuleParser(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
        this.b = kotlin.k.b(ThreeDFriendsModuleParser$rpcService$2.INSTANCE);
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
    }

    public static final /* synthetic */ void e(ThreeDFriendsModuleParser r0, LinearModuleItemData r1, List r2) {
        r0.i(r1, r2);
    }

    public static final /* synthetic */ ConcurrentHashMap f(ThreeDFriendsModuleParser r0) {
        return r0.c;
    }

    public static final /* synthetic */ ConcurrentHashMap g(ThreeDFriendsModuleParser r0) {
        return r0.d;
    }

    public static final /* synthetic */ void h(ThreeDFriendsModuleParser r0, long r1) {
        r0.f = r1;
    }

    private final void i(LinearModuleItemData r4, List<ThreeDFriendData> r5) {
        com.yy.base.logger.m.l("ThreeDFriendsModuleParser", "fillInModule tabId = " + r4.tabId + ", size = " + r5.size(), new Object[0]);
        r4.itemList.clear();
        r4.itemList.addAll(r5);
        r4.notifyItemDataChange();
    }

    private final net.ihago.base.srv.strategy.a j() {
        return (net.ihago.base.srv.strategy.a) this.b.getValue();
    }

    private final void k() {
        if (this.d.isEmpty() == true) goto L5;
        return;
    L5:
        if (this.f > 0) goto L7;
        return;
    L7:
        if ((System.currentTimeMillis() - this.f) <= 60000) goto L14;
        LinearModuleItemData r0 = this.g;
        if (r0 == null) goto L15;
        com.yy.base.logger.m.l("ThreeDFriendsModuleParser", "refreshModule 刷新", new Object[0]);
        l(r0);
        return;
    L15:
        return;
    }

    private final void l(final LinearModuleItemData r6) {
        CopyOnWriteArrayList<LinearModuleItemData> r0 = this.d.get(Long.valueOf(r6.tabId));
        if (r0 == null) goto L5;
        com.yy.base.logger.m.l("ThreeDFriendsModuleParser", "requestData tabId = " + r6.tabId + ", already has one requesting", new Object[0]);
        r0.add(r6);
        return;
    L5:
        this.d.put(Long.valueOf(r6.tabId), new CopyOnWriteArrayList(new LinearModuleItemData[]{r6}));
        net.ihago.base.srv.strategy.a r1 = j();
        GetPlayWithFriendsReq r2 = new GetPlayWithFriendsReq().newBuilder().build();
        Intrinsics.checkNotNullExpressionValue(r2, "GetPlayWithFriendsReq().newBuilder().build()");
        r1.a(r2).a().a(new ThreeDFriendsModuleParser$requestData$1(r6, this)).a(new ThreeDFriendsModuleParser$requestData$2(r6, this));
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.a, com.yy.hiyo.gamelist.home.data.parse.k0
    public void a(boolean r1, boolean r2) {
        super.a(r1, r2);
        k();
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @NotNull
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r6, @NotNull TabStatic r7, @NotNull Tab r8) {
        Intrinsics.checkNotNullParameter(r6, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r7, "tabStatic");
        Intrinsics.checkNotNullParameter(r8, "tab");
        com.yy.base.logger.m.l("ThreeDFriendsModuleParser", "parse TabNewPlayWithFriend tabId = " + r8.TID, new Object[0]);
        LinearModuleItemData r9 = new LinearModuleItemData();
        d().b(r9, r7, r8);
        r9.itemDecoration = new a(r9);
        if (this.c.get(Long.valueOf(r9.tabId)) == null) goto L6;
        com.yy.base.logger.m.l("ThreeDFriendsModuleParser", "requestData tabId = " + r9.tabId + ", hasCache", new Object[0]);
        List<ThreeDFriendData> r10 = this.c.get(Long.valueOf(r9.tabId));
        Intrinsics.e(r10);
        i(r9, r10);
        this.g = r9;
        return r9;
    L6:
        this.g = r9;
        l(r9);
        return r9;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType != TabTypeEnum.TabNewPlayWithFriend) goto L5;
        return true;
    L5:
        return false;
    }
}
