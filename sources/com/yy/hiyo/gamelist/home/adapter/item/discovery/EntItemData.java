package com.yy.hiyo.gamelist.home.adapter.item.discovery;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.ItemClientEnt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class EntItemData extends AItemData {

    @JvmField
    @Nullable
    public String bgColor;

    @JvmField
    @Nullable
    public String bgImgUrl;

    @JvmField
    public int bgRes;

    @JvmField
    @Nullable
    public String jumpUri;

    @JvmField
    @Nullable
    public String title;

    public EntItemData() {
    }

    public void inflate(@NotNull ItemClientEnt r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        this.bgColor = r2.BgColor;
        this.bgImgUrl = r2.BgURL;
        this.title = r2.Name;
        String r3 = r2.JumpURL;
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        this.jumpUri = r3;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
