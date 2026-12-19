package com.yy.hiyo.gamelist.home.adapter.item.favorite;

import androidx.privacysandbox.ads.adservices.adselection.b;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.gamelist.base.bean.c;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class FavoriteDetailData extends FavoriteItemData {
    private long latestPlayTime;

    public FavoriteDetailData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.favorite.FavoriteItemData
    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof FavoriteDetailData) == true) goto L9;
        return false;
    L9:
        if (super.equals(r8) == true) goto L12;
        return false;
    L12:
        if (this.latestPlayTime == ((FavoriteDetailData) r8).latestPlayTime) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final String formatLatestPlayTime() {
        long r0 = (Calendar.getInstance().getTimeInMillis() - this.latestPlayTime) / ((long) 60000);
        if (r0 > 1) goto L7;
        String r1 = x0.k(R.string.home_my_favourite_time_min_desc);
        String r2 = "{\n            ResourceUt…_time_min_desc)\n        }";
    L5:
        Intrinsics.checkNotNullExpressionValue(r1, r2);
        return r1;
    L7:
        if (r0 >= 60) goto L9;
        r1 = x0.l(R.string.home_my_favourite_time_mins_desc, new Object[]{Long.valueOf(r0)});
        r2 = "{\n            ResourceUt…s_desc, remain)\n        }";
        goto L5
    L9:
        long r3 = r0 / ((long) 60);
        if (r3 > 1) goto L14;
        int r4 = R.string.home_my_favourite_time_hour_desc;
    L12:
        r1 = x0.k(r4);
    L17:
        r2 = "{\n            remain /= …)\n            }\n        }";
        goto L5
    L14:
        if (r3 >= 24) goto L16;
        r1 = x0.l(R.string.home_my_favourite_time_hours_desc, new Object[]{Long.valueOf(r3)});
        goto L17
    L16:
        r4 = R.string.home_my_favourite_time_day_desc;
        goto L12
    }

    public final long getLatestPlayTime() {
        return this.latestPlayTime;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.favorite.FavoriteItemData
    public int hashCode() {
        return (super.hashCode() * 31) + b.a(this.latestPlayTime);
    }

    public final void setLatestPlayTime(long r1) {
        this.latestPlayTime = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.favorite.FavoriteItemData, com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20047;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.favorite.FavoriteItemData, com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return c.b(this);
    }
}
