package com.yy.hiyo.gamelist.home.data.parse;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends d {
    private final RecycleImageView g;
    private final YYTextView h;

    public k(@NotNull View r2, @NotNull Function2<? super BbsTagItemData, ? super Integer, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "onClickAction");
        super(r2, r3);
        this.g = (RecycleImageView) r2.findViewById(R.id.cover_iv);
        this.h = (YYTextView) r2.findViewById(R.id.tag_tv);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        I((BbsTagItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.d
    protected void I(@NotNull BbsTagItemData r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.I(r9);
        TagBean r0 = r9.getTagBean();
        BasePostInfo r1 = r9.getPost();
        if (r1 == null) goto L12;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r2 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r1);
        if (r2 == null) goto L12;
        ArrayList<PostImage> r3 = r2.a();
        if (r3 == null) goto L12;
        PostImage r4 = (PostImage) kotlin.collections.r.j0(r3);
        if (r4 == null) goto L12;
        String r5 = r4.getThumbnailUrl();
        if (r5 == null) goto L12;
    L18:
        if (r5 != null) goto L20;
    L23:
        boolean r6 = true;
    L24:
        if (r6 == false) goto L26;
        r5 = r9.getTagBean().getMImage();
    L26:
        com.yy.base.imageloader.g.R(this.g, CommonExtensionsKt.C(r5, 130, 0, false, 6, null), R.drawable.icon_default_photo);
        this.h.setText(r0.getMText());
        return;
    L20:
        if (kotlin.text.h.C(r5) == true) goto L23;
        r6 = false;
    L12:
        BasePostInfo r7 = r9.getPost();
        if (r7 == null) goto L17;
        VideoSectionInfo r8 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r7);
        if (r8 == null) goto L17;
        r5 = r8.getMSnapThumbnail();
    L17:
        r5 = null;
        goto L18
    }
}
