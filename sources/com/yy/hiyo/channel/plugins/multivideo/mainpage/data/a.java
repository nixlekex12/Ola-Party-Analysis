package com.yy.hiyo.channel.plugins.multivideo.mainpage.data;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @NotNull
    public final c a(@NotNull RoomTabItem r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        ArrayList r4 = new ArrayList();
        List<String> r0 = r10.girls_avatar_on_seat;
        Intrinsics.checkNotNullExpressionValue(r0, "data.girls_avatar_on_seat");
        r4.addAll(r0);
        List<String> r1 = r10.boys_avatar_on_seat;
        Intrinsics.checkNotNullExpressionValue(r1, "data.boys_avatar_on_seat");
        r4.addAll(r1);
        if (r4.size() != 0) goto L8;
        if (TextUtils.isEmpty(r10.url) == true) goto L8;
        String r2 = r10.url;
        Intrinsics.checkNotNullExpressionValue(r2, "data.url");
        r4.add(r2);
    L8:
        if (r4.size() <= 4) goto L11;
        String r6 = r10.id;
        Intrinsics.checkNotNullExpressionValue(r6, "data.id");
        String r5 = r10.name;
        Intrinsics.checkNotNullExpressionValue(r5, "data.name");
        Long r11 = r10.player_num;
        Intrinsics.checkNotNullExpressionValue(r11, "data.player_num");
        return new e(r6, r5, r4, r11.longValue());
    L11:
        String r7 = r10.id;
        Intrinsics.checkNotNullExpressionValue(r7, "data.id");
        String r8 = r10.name;
        Intrinsics.checkNotNullExpressionValue(r8, "data.name");
        Long r12 = r10.player_num;
        Intrinsics.checkNotNullExpressionValue(r12, "data.player_num");
        return new d(r7, r8, r4, r12.longValue());
    }
}
