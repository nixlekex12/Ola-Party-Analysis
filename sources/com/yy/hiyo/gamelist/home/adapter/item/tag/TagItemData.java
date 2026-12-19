package com.yy.hiyo.gamelist.home.adapter.item.tag;

import androidx.annotation.NonNull;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class TagItemData extends AItemData {
    public String iconUrl;
    public final List<CommonGameCardItemData> moreList;

    @NonNull
    public String tagId;

    @NonNull
    public String text;

    public TagItemData() {
        this.moreList = new ArrayList();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20003;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
