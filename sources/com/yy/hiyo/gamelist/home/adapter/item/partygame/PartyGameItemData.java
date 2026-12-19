package com.yy.hiyo.gamelist.home.adapter.item.partygame;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.base.bean.c;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.VideoEntConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class PartyGameItemData extends AGameItemData {

    @NotNull
    private final String gameSizePostfix;

    @Nullable
    private VideoEntConf videoEntConf;

    public PartyGameItemData() {
        String r0 = x1.v(CommonExtensionsKt.d(320).intValue(), CommonExtensionsKt.d(380).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r0, "getThumbnailPostfixPx(32…2Px(), 380.dp2Px(), true)");
        this.gameSizePostfix = r0;
    }

    @NotNull
    public final String getGameCover() {
        return this.squareCover + this.gameSizePostfix;
    }

    @Nullable
    public final VideoEntConf getVideoEntConf() {
        return this.videoEntConf;
    }

    public final boolean isValid() {
        VideoEntConf r0 = this.videoEntConf;
        if (r0 == null) goto L12;
        String r1 = r0.videoUrl;
        if (r1 == null) goto L12;
        if (r1.length() <= 0) goto L9;
        boolean r2 = true;
    L10:
        if (r2 != true) goto L12;
        return true;
    L9:
        r2 = false;
    L12:
        return false;
    }

    public final void setVideoEntConf(@Nullable VideoEntConf r1) {
        this.videoEntConf = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return -1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return c.b(this);
    }
}
