package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.x1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.ChannelUserStatusInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.teamBattle.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GameChannelInfoPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final Map<Long, ChannelUserStatusInfo> h;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a(@Nullable x1 r8) {
            if ((r8 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) == false) goto L13;
            Iterator<T> r9 = ((com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) r8).f().iterator();
        L6:
            if (r9.hasNext() == false) goto L11;
            UserInfo r0 = (UserInfo) r9.next();
            Long r3 = r0.uid;
            Intrinsics.checkNotNullExpressionValue(r3, "it.uid");
            if (r3.longValue() <= 0) goto L6;
            Long r10 = r0.uid;
            Intrinsics.checkNotNullExpressionValue(r10, "it.uid");
            return r10.longValue();
        L11:
            return 0;
        L13:
            if ((r8 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) == true) goto L15;
            return 0;
        L15:
            return ((com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) r8).c();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[IGameChannelInfoService$InfoState.values().length];
            r0[IGameChannelInfoService$InfoState.UPDATE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[IGameChannelInfoService$InfoState.DELETE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.channel.base.l.h {
        final /* synthetic */ com.yy.appbase.callback.b<Map<Long, ChannelUserStatusInfo>> a;
        final /* synthetic */ Map<Long, ChannelUserStatusInfo> b;
        final /* synthetic */ GameChannelInfoPresenter c;

        c(com.yy.appbase.callback.b<Map<Long, ChannelUserStatusInfo>> r1, Map<Long, ChannelUserStatusInfo> r2, GameChannelInfoPresenter r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.l.h
        public void a(int r5, @Nullable String r6, @Nullable Exception r7) {
            com.yy.base.logger.m.d("GameChannelInfoPresenter", "onError code:" + r5 + ", tips:" + r6 + ", e:" + r7, new Object[0]);
            com.yy.appbase.callback.b<Map<Long, ChannelUserStatusInfo>> r0 = this.a;
            if (r0 == null) goto L6;
            r0.W8(r5, r6, new Object[]{r7});
            return;
        }

        @Override // com.yy.hiyo.channel.base.l.h
        public void b(@Nullable HashMap<Long, String> r8) {
            com.yy.base.logger.m.l("GameChannelInfoPresenter", "requestChannelStatusInfos on success, data:" + r8, new Object[0]);
            if (r8 == null) goto L11;
            GameChannelInfoPresenter r0 = this.c;
            Iterator<Map.Entry<Long, String>> r9 = r8.entrySet().iterator();
        L6:
            if (r9.hasNext() == false) goto L11;
            Map.Entry<Long, String> r2 = r9.next();
            if (Intrinsics.c(r2.getValue(), r0.e()) == false) goto L9;
            r0.kf(r2.getKey().longValue()).setValue(RemoteMessageConst.Notification.CHANNEL_ID, null);
            goto L6
        L9:
            r0.kf(r2.getKey().longValue()).setValue(RemoteMessageConst.Notification.CHANNEL_ID, r2.getValue());
        L11:
            com.yy.appbase.callback.b<Map<Long, ChannelUserStatusInfo>> r10 = this.a;
            if (r10 == null) goto L21;
            r10.O1(this.b, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.channel.base.l.h
        public /* synthetic */ void c(HashMap r1, List r2) {
            com.yy.hiyo.channel.base.o.a(this, r1, r2);
        }
    }

    static {
        i = new a(null);
    }

    public GameChannelInfoPresenter() {
        this.h = new LinkedHashMap();
    }

    private final void nf(GameInfo r4, long r5, x1 r7) {
        if (r4 != null) goto L6;
    L4:
        kf(r5).setValue("entity", null);
        return;
    L6:
        if ((r7 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) == false) goto L11;
        if (((com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) r7).c() == true) goto L4;
    L11:
        if ((r7 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) == true) goto L13;
    L15:
        kf(r5).setValue("entity", r7);
        return;
    L13:
        if (((com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) r7).d() != 1) goto L15;
        goto L15
    }

    public void jf() {
        Iterator<T> r0 = this.h.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((ChannelUserStatusInfo) r0.next()).setValue("entity", null);
        goto L4
    }

    @NotNull
    public ChannelUserStatusInfo kf(long r11) {
        Map<Long, ChannelUserStatusInfo> r0 = this.h;
        Long r1 = Long.valueOf(r11);
        ChannelUserStatusInfo r2 = r0.get(r1);
        if (r2 != null) goto L6;
        r2 = new ChannelUserStatusInfo(r11, null, null, 6, null);
        r0.put(r1, r2);
    L6:
        return r2;
    }

    public void lf(@NotNull x1 r7, @NotNull IGameChannelInfoService$InfoState r8) {
        Intrinsics.checkNotNullParameter(r7, "info");
        Intrinsics.checkNotNullParameter(r8, "state");
        GameInfo r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r7.z());
        int r9 = b.a[r8.ordinal()];
        if (r9 != 1) goto L5;
        com.yy.base.logger.m.l("GameChannelInfoPresenter", "UPDATE info:" + r7, new Object[0]);
        if ((r7 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) == false) goto L34;
        Iterator<T> r10 = this.h.values().iterator();
    L21:
        if (r10.hasNext() == false) goto L29;
        ChannelUserStatusInfo r1 = (ChannelUserStatusInfo) r10.next();
        x1 r3 = r1.getEntity();
        if (r3 == null) goto L25;
        String r4 = r3.a();
    L27:
        if (Intrinsics.c(r4, r7.a()) == false) goto L21;
        kf(r1.getUid()).setValue("entity", null);
        goto L21
    L25:
        r4 = null;
        goto L27
    L29:
        Iterator<T> r11 = ((com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) r7).f().iterator();
    L31:
        if (r11.hasNext() == false) goto L51;
        Long r2 = ((UserInfo) r11.next()).uid;
        Intrinsics.checkNotNullExpressionValue(r2, "it.uid");
        nf(r0, r2.longValue(), r7);
        goto L31
    L51:
        return;
    L34:
        if ((r7 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) == false) goto L48;
        nf(r0, ((com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) r7).c(), r7);
        return;
    L48:
        return;
    L5:
        if (r9 != 2) goto L49;
        com.yy.base.logger.m.l("GameChannelInfoPresenter", "DELETE info:" + r7, new Object[0]);
        Iterator<T> r12 = this.h.values().iterator();
    L9:
        if (r12.hasNext() == false) goto L50;
        ChannelUserStatusInfo r5 = (ChannelUserStatusInfo) r12.next();
        String r6 = r7.a();
        x1 r13 = r5.getEntity();
        if (r13 == null) goto L13;
        String r14 = r13.a();
    L15:
        if (Intrinsics.c(r6, r14) == false) goto L9;
        kf(r5.getUid()).setValue("entity", null);
        goto L9
    L13:
        r14 = null;
        goto L15
    L50:
        return;
    }

    public void mf(@NotNull List<Long> r7, @Nullable com.yy.appbase.callback.b<Map<Long, ChannelUserStatusInfo>> r8) {
        Intrinsics.checkNotNullParameter(r7, "uids");
        com.yy.base.logger.m.l("GameChannelInfoPresenter", "requestChannelStatusInfos start:" + r7, new Object[0]);
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<T> r2 = r7.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        long r3 = ((Number) r2.next()).longValue();
        r0.put(Long.valueOf(r3), kf(r3));
        goto L4
    L6:
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).N3(false, true, r7, new c(r8, r0, this));
    }
}
