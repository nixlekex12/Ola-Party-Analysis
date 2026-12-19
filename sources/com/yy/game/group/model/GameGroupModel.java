package com.yy.game.group.model;

import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.game.group.n;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.utils.b;
import com.yy.hiyo.game.base.bean.GameGroupEnterParams;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import net.ihago.room.api.relationchainrrec.RecGroup4GamePageReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GameGroupModel extends d0 {

    @NotNull
    private final String a;

    @NotNull
    private final t<com.yy.appbase.page.a<List<GroupInfo>>> b;

    @NotNull
    private final t<com.yy.appbase.page.a<List<GroupInfo>>> c;

    @Nullable
    private List<GroupInfo> d;

    @Nullable
    private Page f;

    @SourceDebugExtension
    public static final class a implements l.f {
        final /* synthetic */ GameGroupModel a;
        final /* synthetic */ String b;

        a(GameGroupModel r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r4, @Nullable Exception r5) {
            String r0 = GameGroupModel.Ze(this.a);
            StringBuilder r1 = new StringBuilder();
            r1.append("onError: ");
            r1.append(r4);
            r1.append(" , ");
            if (r5 == null) goto L5;
            String r6 = r5.getMessage();
        L6:
            r1.append(r6);
            m.s(r0, r1.toString());
            com.yy.appbase.page.a<List<GroupInfo>> r7 = new com.yy.appbase.page.a();
            r7.g(false);
            this.a.cf().n(r7);
            return;
        L5:
            r6 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r7) {
            com.yy.appbase.page.a<List<GroupInfo>> r0 = new com.yy.appbase.page.a();
            ArrayList r1 = null;
            if (r7 == null) goto L13;
            String r2 = this.b;
            ArrayList r3 = new ArrayList();
            Iterator<T> r8 = r7.iterator();
        L6:
            if (r8.hasNext() == false) goto L14;
            MyJoinChannelItem r4 = (MyJoinChannelItem) r8.next();
            if (p1.m(r2, r4.indieGameId) == true) goto L11;
            r4 = null;
        L11:
            if (r4 == null) goto L6;
            r3.add(r4);
        L14:
            r0.g(true);
            if (r3 == null) goto L20;
            r1 = new ArrayList(r.w(r3, 10));
            Iterator r9 = r3.iterator();
        L18:
            if (r9.hasNext() == false) goto L20;
            r1.add(b.a.a((MyJoinChannelItem) r9.next()));
        L20:
            r0.d(r1);
            this.a.cf().n(r0);
            return;
        L13:
            r3 = null;
            goto L14
        }
    }

    public GameGroupModel() {
        this.a = "GameGroupModel";
        this.b = new t();
        this.c = new t();
    }

    public static /* synthetic */ Boolean Xe(MyJoinChannelItem r0) {
        return ef(r0);
    }

    public static final /* synthetic */ List Ye(GameGroupModel r0) {
        return r0.d;
    }

    public static final /* synthetic */ String Ze(GameGroupModel r0) {
        return r0.a;
    }

    public static final /* synthetic */ void af(GameGroupModel r0, List r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void bf(GameGroupModel r0, Page r1) {
        r0.f = r1;
    }

    private static final Boolean ef(MyJoinChannelItem r1) {
        return Boolean.valueOf(Intrinsics.c(r1.source, "hago.channel"));
    }

    @NotNull
    public final t<com.yy.appbase.page.a<List<GroupInfo>>> cf() {
        return this.b;
    }

    public final void df(@Nullable String r4) {
        ((l) ServiceManagerProxy.getService(l.class)).zu(new a(this, r4), true, new com.yy.game.group.model.a());
    }

    public final void ff(@NotNull GameGroupEnterParams r6, boolean r7, @NotNull final n<com.yy.appbase.page.a<List<GroupInfo>>> r8) {
        Intrinsics.checkNotNullParameter(r6, "params");
        Intrinsics.checkNotNullParameter(r8, "uiCallback");
        if (this.f == null) goto L5;
        if (r7 == true) goto L5;
    L6:
        final RecGroup4GamePageReq.Builder r9 = new RecGroup4GamePageReq.Builder();
        r9.page = this.f;
        Integer r0 = r6.getFirstType();
        int r1 = 0;
        if (r0 == null) goto L9;
        int r2 = r0.intValue();
    L10:
        r9.first_type = r2;
        Integer r3 = r6.getSecondType();
        if (r3 == null) goto L13;
        r1 = r3.intValue();
    L13:
        r9.second_type = r1;
        r9.game_id = r6.getGameId();
        com.yy.hiyo.proto.r.o().M(r9.build(), new GameGroupModel$getRecommendGroupList$1(this, r9, r8));
        return;
    L9:
        r2 = 0;
    L5:
        this.f = new Page(0L, 0L, 0L, 0L);
        goto L6
    }

    @NotNull
    public final t<com.yy.appbase.page.a<List<GroupInfo>>> gf() {
        return this.c;
    }
}
