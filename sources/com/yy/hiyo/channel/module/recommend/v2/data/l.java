package com.yy.hiyo.channel.module.recommend.v2.data;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.s;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.RoomListQucikJoinConfig;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.module.recommend.base.bean.v0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.channelgame.IChannelGameListModel;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.service.IGameService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class l {

    @NotNull
    public static final l a = null;
    private static final IChannelGameListModel b = null;

    @SourceDebugExtension
    public static final class a implements IRoomGameListCallback {
        final /* synthetic */ com.yy.appbase.common.e<List<v0>> a;

        a(com.yy.appbase.common.e<List<v0>> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.channelgame.IRoomGameListCallback
        public void onSuccess(int r8) {
            if (r8 == 0) goto L45;
            c0 r9 = ServiceManagerProxy.d();
            Boolean r0 = null;
            if (r9 == null) goto L8;
            com.yy.hiyo.game.service.i r10 = (com.yy.hiyo.game.service.i) r9.U(com.yy.hiyo.game.service.i.class);
            if (r10 == null) goto L8;
            List<GameInfo> r11 = r10.getVoiceRoomGameInfoList();
        L9:
            if (r11 != null) goto L11;
            r11 = r.m();
        L11:
            ArrayList r1 = new ArrayList();
            com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.ROOM_LIST_QUICK_JOIN);
            if ((r2 instanceof RoomListQucikJoinConfig) == false) goto L14;
            RoomListQucikJoinConfig r3 = (RoomListQucikJoinConfig) r2;
        L16:
            if (r3 == null) goto L24;
            RoomListQucikJoinConfig.RoomListQuickJoinData r4 = r3.a();
            if (r4 == null) goto L24;
            RoomListQucikJoinConfig.ChatRoomItem r5 = r4.getChatRoomItem();
            if (r5 == null) goto L24;
            if (r5.getIsShow() != 1) goto L24;
            String r6 = x0.k(R.string.title_quick_join_mini_radio);
            DataBeanFactory r7 = DataBeanFactory.a;
            Intrinsics.checkNotNullExpressionValue(r6, "name");
            String r12 = r5.getIconUrl();
            Intrinsics.checkNotNullExpressionValue(r12, "chatRoomItem.iconUrl");
            r1.add(r7.r(r6, r12, 1));
        L24:
            c0 r13 = ServiceManagerProxy.d();
            if (r13 == null) goto L27;
            s r14 = (s) r13.U(s.class);
        L28:
            if (r14 == null) goto L30;
            r0 = Boolean.valueOf(r14.Wx());
        L30:
            Iterator<T> r15 = r11.iterator();
        L32:
            if (r15.hasNext() == false) goto L44;
            GameInfo r16 = (GameInfo) r15.next();
            if (r16.isQuickJoin() == false) goto L32;
            if (Intrinsics.c(r0, Boolean.FALSE) == true) goto L43;
            boolean r17 = false;
            if (r14 != null) goto L40;
        L42:
            if (r17 == false) goto L32;
        L40:
            if (r14.oI(r16.gid) == true) goto L42;
            r17 = true;
        L43:
            r1.add(DataBeanFactory.a.q(r16));
            goto L32
        L44:
            this.a.onResult(r1);
            return;
        L27:
            r14 = null;
            goto L28
        L14:
            r3 = null;
        L8:
            r11 = null;
            goto L9
        L45:
            this.a.onResult(r.m());
        }
    }

    static {
        a = new l();
        b = ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj();
    }

    private l() {
    }

    @Nullable
    public GameInfo a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L7;
        return r1.getVoiceRoomGameInfoByGid(r3);
    L7:
        return null;
    }

    public final void b(@NotNull com.yy.appbase.common.e<List<v0>> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        b.requestGameList(new a(r3));
    }

    public final void c() {
        b.requestGameList(null);
    }
}
