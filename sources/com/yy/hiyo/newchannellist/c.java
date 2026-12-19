package com.yy.hiyo.newchannellist;

import com.yy.hiyo.newchannellist.v5.listui.ViewHolderHelper;
import com.yy.hiyo.proto.RoomBannerEntryType;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import net.ihago.room.api.rrec.Banner;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements g {
    public c() {
    }

    @Override // com.yy.hiyo.newchannellist.g
    public void a(@NotNull me.drakeet.multitype.f r1, long r2, int r4, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r5) {
        Intrinsics.checkNotNullParameter(r1, "adapter");
        Intrinsics.checkNotNullParameter(r5, "onItemClick");
        ViewHolderHelper.a.c(r1, r5);
    }

    @Override // com.yy.hiyo.newchannellist.g
    @NotNull
    public String b(@NotNull l r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        return "" + com.yy.hiyo.newchannellist.hiido.a.a.a(r3);
    }

    @Override // com.yy.hiyo.newchannellist.g
    public boolean c(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        return r2 instanceof l;
    }

    @Override // com.yy.hiyo.newchannellist.g
    public void d(@NotNull Banner r3, @NotNull com.yy.appbase.recommend.bean.a r4) {
        Intrinsics.checkNotNullParameter(r3, "pb");
        Intrinsics.checkNotNullParameter(r4, "banner");
        List<RoomBanner> r5 = r3.room_banner;
        if (r5 == null) goto L13;
        RoomBanner r6 = (RoomBanner) r.j0(r5);
        if (r6 == null) goto L14;
        Integer r0 = r6.entry_type;
        int r1 = RoomBannerEntryType.ERBET_USER_HOLD_ACTIVITY.getValue();
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() != r1) goto L15;
        r4.c(com.yy.hiyo.newchannellist.v5.listui.holder.f.d(r6));
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.newchannellist.g
    public void e(@NotNull RoomTabItem r2, @NotNull com.yy.appbase.recommend.bean.c r3) {
        Intrinsics.checkNotNullParameter(r2, "tabItem");
        Intrinsics.checkNotNullParameter(r3, "channel");
        g.a.a(this, r2, r3);
        String r0 = r3.getToken();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        l r4 = w.k(r2, r0);
        r3.setListItem(r4);
        r4.D(r3);
    }
}
