package com.yy.hiyo.gamelist.home.adapter.module;

import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import java.util.ArrayList;
import java.util.List;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.TabTypeEnum;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AModuleData extends ARowModuleData {
    public static final int DP_10 = 0;
    public static final int DP_15 = 0;
    public static final int DP_5 = 0;
    public String bgColor;
    public String bgUrl;
    public String bottomMoreText;
    public boolean clearMarginOnGone;
    public a contentMargin;
    public String desc;
    public String descColor;
    public String emojIcon;
    public String extendInfo;
    public boolean hasBottomDivider;
    public boolean hasMore;
    public int headerMargin;
    public String imgUrl;
    public boolean isGold;
    public List<AItemData> itemList;
    public int itemSize;
    public String jumpUri;
    public int maxColumn;
    public int moduleMarginBottom;
    public int moduleMarginLeft;
    public int moduleMarginRight;
    public int moduleMarginTop;
    public int moduleMoreTop;
    public String moduleToken;

    @DrawableRes
    public int moreIconId;
    public final List<AItemData> moreList;
    public String moreLocation;
    public int pageLevel;
    public List<Item> serverItemList;
    public boolean showModule;
    public boolean supportSplit;
    public int tabContentType;
    public long tabId;
    public long tabUiType;
    public List<String> tagIds;
    public String title;
    public String titleColor;
    public int titleIcon;
    public int titleIconDimension;
    public TabTypeEnum typeEnum;

    public static class a {
        public int a;
        public int b;
        public int c;
        public int d;

        public a() {
        }

        public void a() {
            this.a = 0;
            this.b = 0;
            this.c = 0;
            this.d = 0;
        }
    }

    static {
        int r0 = w0.d(5.0f);
        DP_5 = r0;
        DP_10 = r0 * 2;
        DP_15 = r0 * 3;
    }

    public AModuleData() {
        this.titleColor = "#FF333333";
        int r0 = DP_15;
        this.titleIconDimension = r0;
        this.descColor = "#FF999999";
        this.headerMargin = r0;
        this.contentMargin = new a();
        this.moreIconId = R.drawable.home_module_more_icon;
        this.pageLevel = 1;
        this.tagIds = new ArrayList(0);
        this.itemList = new ArrayList(8);
        this.serverItemList = new ArrayList(8);
        this.moreList = new ArrayList(8);
        this.bottomMoreText = "";
        this.typeEnum = TabTypeEnum.TabNone;
        this.tabContentType = -1;
        this.moduleMoreTop = 0;
        this.clearMarginOnGone = false;
        this.maxColumn = 0;
        this.moreLocation = "1";
        this.supportSplit = true;
        this.hasBottomDivider = true;
        a r1 = this.contentMargin;
        r1.d = DP_10;
    }

    public a getContentMargin() {
        return this.contentMargin;
    }

    public int getItemSize() {
        int r0 = this.itemSize;
        if (r0 <= 0) goto L6;
        return r0;
    L6:
        if (this.itemList.isEmpty() == false) goto L8;
        return 1;
    L8:
        return this.itemList.size();
    }

    public boolean hadTab() {
        if (TextUtils.isEmpty(this.emojIcon) == true) goto L5;
    L12:
        return true;
    L5:
        if (TextUtils.isEmpty(this.title) == false) goto L12;
        if (TextUtils.isEmpty(this.desc) == false) goto L12;
        if (hasMore() == true) goto L12;
        return false;
    }

    public boolean hasMore() {
        if (this.hasMore == false) goto L5;
    L8:
        return true;
    L5:
        if (this.moreList.isEmpty() == false) goto L8;
        return false;
    }

    public boolean isEmpty() {
        return this.itemList.isEmpty();
    }

    @Nullable
    public abstract AModuleData morePageData();

    public void replaceItemList(List<AItemData> r1) {
        if (r1 != null) goto L4;
        this.itemList.clear();
        return;
    L4:
        this.itemList = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public String toString() {
        return "AModuleData{tabId=" + this.tabId + ", tabUiType=" + this.tabUiType + ", itemSize=" + this.itemSize + ", bgUrl='" + this.bgUrl + "', bgColor='" + this.bgColor + "', emojIcon='" + this.emojIcon + "', title='" + this.title + "', titleColor='" + this.titleColor + "', titleIcon=" + this.titleIcon + ", titleIconDimension=" + this.titleIconDimension + ", desc='" + this.desc + "', descColor='" + this.descColor + "', hasMore=" + this.hasMore + ", moduleMarginLeft=" + this.moduleMarginLeft + ", moduleMarginRight=" + this.moduleMarginRight + ", moduleMarginTop=" + this.moduleMarginTop + ", moduleMarginBottom=" + this.moduleMarginBottom + ", headerMargin=" + this.headerMargin + ", contentMargin=" + this.contentMargin + ", extendInfo='" + this.extendInfo + "', imgUrl='" + this.imgUrl + "', isGold=" + this.isGold + ", showModule=" + this.showModule + ", jumpUri='" + this.jumpUri + "', moreIconId=" + this.moreIconId + ", pageLevel=" + this.pageLevel + ", moduleToken='" + this.moduleToken + "', tagIds=" + this.tagIds + ", itemList=" + this.itemList + ", serverItemList=" + this.serverItemList + ", moreList=" + this.moreList + ", bottomMoreText='" + this.bottomMoreText + "', typeEnum=" + this.typeEnum + ", tabContentType=" + this.tabContentType + ", moduleMoreTop=" + this.moduleMoreTop + ", clearMarginOnGone=" + this.clearMarginOnGone + ", maxColumn=" + this.maxColumn + ", moreLocation='" + this.moreLocation + "', supportSplit=" + this.supportSplit + ", hasBottomDivider=" + this.hasBottomDivider + '}';
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public boolean visible() {
        if (this.showModule == false) goto L5;
    L8:
        return true;
    L5:
        if (this.itemList.isEmpty() == false) goto L8;
        return false;
    }
}
