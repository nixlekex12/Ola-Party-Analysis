package com.yy.hiyo.gamelist.home.adapter.item.single;

import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class SingleItemData extends AGameItemData {

    @JvmField
    public long id;

    @JvmField
    public boolean reserved;

    @JvmField
    public int type;

    @JvmField
    @Nullable
    public String videoUrl;

    public SingleItemData() {
        setViewType(20004);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
