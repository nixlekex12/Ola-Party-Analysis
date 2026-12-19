package com.yy.hiyo.gamelist.home.adapter.item.videogame;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.ItemAdvertising;
import net.ihago.rec.srv.home.VideoEntConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class VideoGameItemData extends AGameItemData {

    @Nullable
    private ItemAdvertising ad;

    @NotNull
    private final String gameSizePostfix;

    @Nullable
    private VideoEntConf videoEntConf;

    @NotNull
    private final String videoSizePostfix;

    public VideoGameItemData() {
        String r0 = x1.v(CommonExtensionsKt.d(120).intValue(), CommonExtensionsKt.d(150).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r0, "getThumbnailPostfixPx(12…2Px(), 150.dp2Px(), true)");
        this.videoSizePostfix = r0;
        String r1 = x1.v(CommonExtensionsKt.d(30).intValue(), CommonExtensionsKt.d(30).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r1, "getThumbnailPostfixPx(30…p2Px(), 30.dp2Px(), true)");
        this.gameSizePostfix = r1;
    }

    @Nullable
    public final ItemAdvertising getAd() {
        return this.ad;
    }

    @NotNull
    public final String getGameCover() {
        return this.squareCover + this.gameSizePostfix;
    }

    @NotNull
    public final String getVideoCover() {
        StringBuilder r0 = new StringBuilder();
        VideoEntConf r1 = this.videoEntConf;
        boolean r2 = true;
        if (r1 == null) goto L12;
        String r3 = r1.coverUrl;
        if (r3 == null) goto L12;
        if (r3.length() <= 0) goto L9;
        boolean r4 = true;
    L10:
        if (r4 != true) goto L12;
    L13:
        if (r2 == false) goto L18;
        VideoEntConf r5 = this.videoEntConf;
        if (r5 == null) goto L17;
        String r6 = r5.coverUrl;
    L19:
        r0.append(r6);
        r0.append(this.videoSizePostfix);
        return r0.toString();
    L17:
        r6 = null;
        goto L19
    L18:
        r6 = this.squareCover;
        goto L19
    L9:
        r4 = false;
    L12:
        r2 = false;
        goto L13
    }

    @Nullable
    public final VideoEntConf getVideoEntConf() {
        return this.videoEntConf;
    }

    public final boolean isValid() {
        VideoEntConf r0 = this.videoEntConf;
        if (r0 == null) goto L12;
        String r1 = r0.coverUrl;
        if (r1 == null) goto L12;
        if (r1.length() <= 0) goto L9;
        boolean r2 = true;
    L10:
        if (r2 != true) goto L12;
        boolean r3 = true;
    L13:
        if (r3 == false) goto L27;
        VideoEntConf r4 = this.videoEntConf;
        if (r4 == null) goto L24;
        String r5 = r4.videoUrl;
        if (r5 == null) goto L24;
        if (r5.length() <= 0) goto L21;
        boolean r6 = true;
    L22:
        if (r6 != true) goto L24;
        boolean r7 = true;
    L25:
        if (r7 == false) goto L27;
        return true;
    L21:
        r6 = false;
    L24:
        r7 = false;
    L27:
        return false;
    L9:
        r2 = false;
    L12:
        r3 = false;
        goto L13
    }

    public final void setAd(@Nullable ItemAdvertising r1) {
        this.ad = r1;
    }

    public final void setVideoEntConf(@Nullable VideoEntConf r1) {
        this.videoEntConf = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20051;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
