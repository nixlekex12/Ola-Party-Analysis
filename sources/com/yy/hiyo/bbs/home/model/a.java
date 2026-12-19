package com.yy.hiyo.bbs.home.model;

import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.recommend.bean.d;
import com.yy.appbase.recommend.bean.k;
import com.yy.hiyo.bbs.home.bean.e;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.Channel;
import net.ihago.bbs.srv.mgr.FollowNotice;
import net.ihago.bbs.srv.mgr.KTVData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final d a(Channel r4) {
        String r1 = r4.cinfo.cid;
        Intrinsics.checkNotNullExpressionValue(r1, "from.cinfo.cid");
        d r0 = new d(r1);
        String r2 = r4.cinfo.name;
        Intrinsics.checkNotNullExpressionValue(r2, "from.cinfo.name");
        r0.setName(r2);
        Long r3 = r4.onlines;
        Intrinsics.checkNotNullExpressionValue(r3, "from.onlines");
        r0.setPlayerNum(r3.longValue());
        Long r5 = r4.cinfo.creator;
        Intrinsics.checkNotNullExpressionValue(r5, "from.cinfo.creator");
        r0.setOwnerUid(r5.longValue());
        String r6 = r4.cinfo.room_avatar;
        Intrinsics.checkNotNullExpressionValue(r6, "from.cinfo.room_avatar");
        r0.setChannelAvatar(r6);
        Long r7 = r4.top_onlines;
        Intrinsics.checkNotNullExpressionValue(r7, "from.top_onlines");
        r0.setChannelOnlineCount(r7.longValue());
        r0.setKtvData(a.c(r4.ktv_data));
        Boolean r8 = r4.isRadio;
        Intrinsics.checkNotNullExpressionValue(r8, "from.isRadio");
        r0.setRadio(r8.booleanValue());
        Integer r9 = r4.cinfo.carousel_type;
        Intrinsics.checkNotNullExpressionValue(r9, "from.cinfo.carousel_type");
        r0.setCarouselType(r9.intValue());
        return r0;
    }

    private final k c(KTVData r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        k r0 = new k();
        Long r1 = r4.rank;
        Intrinsics.checkNotNullExpressionValue(r1, "data.rank");
        r0.c(r1.longValue());
        String r2 = r4.song_id;
        Intrinsics.checkNotNullExpressionValue(r2, "data.song_id");
        r0.d(r2);
        String r5 = r4.song_name;
        Intrinsics.checkNotNullExpressionValue(r5, "data.song_name");
        r0.e(r5);
        return r0;
    }

    private final e d(UserInfo r6) {
        Long r1 = r6.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "from.uid");
        long r2 = r1.longValue();
        String r3 = r6.avatar;
        Intrinsics.checkNotNullExpressionValue(r3, "from.avatar");
        String r7 = r6.nick;
        Intrinsics.checkNotNullExpressionValue(r7, "from.nick");
        return new e(r2, r3, r7);
    }

    @NotNull
    public final com.yy.hiyo.bbs.home.bean.b b(@NotNull FollowNotice r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.FROM);
        UserInfo r1 = r6.user;
        Intrinsics.checkNotNullExpressionValue(r1, "from.user");
        e r2 = d(r1);
        Channel r3 = r6.channel;
        Intrinsics.checkNotNullExpressionValue(r3, "from.channel");
        d r4 = a(r3);
        String r5 = r6.game.name;
        Intrinsics.checkNotNullExpressionValue(r5, "from.game.name");
        Integer r7 = r6.data_type;
        Intrinsics.checkNotNullExpressionValue(r7, "from.data_type");
        return new com.yy.hiyo.bbs.home.bean.b(r2, r4, r5, r7.intValue());
    }
}
