package com.yy.hiyo.gamelist.home.adapter.item;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.r;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AItemData extends com.yy.base.event.kvo.e implements com.yy.hiyo.gamelist.base.bean.d {
    public boolean animating;
    public String clickAction;
    public String contentId;
    private Map<String, Object> ext;
    public String gameOpenSource;
    public boolean hasBottomDivider;
    public boolean isGold;
    public String itemId;
    public int itemIndex;

    @KvoFieldAnnotation(name = "mChangeFlag")
    private Object mChangeFlag;

    @KvoFieldAnnotation(name = "mDataSetChangeFlag")
    private Object mDataSetChangeFlag;

    @KvoFieldAnnotation(name = "mEvent")
    private com.yy.appbase.common.event.a mEvent;
    private WeakReference<View> mItemViewRef;

    @KvoFieldAnnotation(name = "mRowChangeFlag")
    private Object mRowChangeFlag;
    public int moduleColumn;

    @Nullable
    public AModuleData moduleData;
    public int moduleIndex;
    public int moduleRow;
    public String recommendToken;

    public AItemData() {
        this.clickAction = "";
        this.recommendToken = "";
        this.gameOpenSource = "20";
        this.hasBottomDivider = true;
    }

    private void setChangeFlag(Object r2) {
        setValue("mChangeFlag", r2);
    }

    private void setDataSetChangeFlag(Object r2) {
        setValue("mDataSetChangeFlag", r2);
    }

    private void setRowChangeFlag(Object r2) {
        setValue("mRowChangeFlag", r2);
    }

    public void addExt(String r2, Object r3) {
        if (TextUtils.isEmpty(r2) == true) goto L11;
        if (r3 != null) goto L7;
        return;
    L7:
        if (this.ext != null) goto L9;
        this.ext = new HashMap();
    L9:
        this.ext.put(r2, r3);
        return;
    }

    public final boolean dispatchEventToParent(com.yy.appbase.common.event.a r3) {
        AModuleData r0 = this.moduleData;
        if (r0 == null) goto L8;
        boolean r1 = r0.interceptEvent(r3);
        AModuleData r2 = this.moduleData;
        if (r1 == false) goto L7;
        r2.notifyEvent(r3);
        return r1;
    L7:
        r2.dispatchEventToParent(r3);
        return r1;
    L8:
        return false;
    }

    @Nullable
    public Object getExt(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return null;
    L5:
        if (r.g(this.ext) == false) goto L7;
        return null;
    L7:
        return this.ext.get(r2);
    }

    @Override // com.yy.hiyo.gamelist.base.bean.d
    public String getId() {
        return this.contentId;
    }

    @Override // com.yy.hiyo.gamelist.base.bean.d
    public int getItemType() {
        return viewType();
    }

    @Override // com.yy.hiyo.gamelist.base.bean.d
    @Nullable
    public View getItemView() {
        WeakReference<View> r0 = this.mItemViewRef;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get();
    }

    public String getPrimaryKey() {
        return this.itemId;
    }

    @Nullable
    public String getStatisticsValue(@NotNull String r1) {
        return null;
    }

    protected boolean interceptEvent(com.yy.appbase.common.event.a r1) {
        return false;
    }

    public void notifyDataSetChange() {
        setDataSetChangeFlag(new Object());
    }

    public void notifyEvent(com.yy.appbase.common.event.a r2) {
        setValue("mEvent", r2);
    }

    public void notifyItemDataChange() {
        setChangeFlag(new Object());
    }

    public void notifyRowChange() {
        setRowChangeFlag(new Object());
    }

    public void setItemView(View r2) {
        if (r2 == null) goto L5;
        this.mItemViewRef = new WeakReference(r2);
        return;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("moduleId='");
        AModuleData r1 = this.moduleData;
        Object r2 = "";
        if (r1 != null) goto L5;
        String r3 = "";
    L6:
        r0.append(r3);
        r0.append('\'');
        r0.append(", tabId='");
        AModuleData r4 = this.moduleData;
        if (r4 == null) goto L10;
        r2 = Long.valueOf(r4.tabId);
    L10:
        r0.append(r2);
        r0.append('\'');
        r0.append(", itemId='");
        r0.append(this.itemId);
        r0.append('\'');
        r0.append(", contentId='");
        r0.append(this.contentId);
        r0.append('\'');
        r0.append(", moduleRow=");
        r0.append(this.moduleRow);
        r0.append(", moduleColumn=");
        r0.append(this.moduleColumn);
        return r0.toString();
    L5:
        r3 = r1.moduleId;
        goto L6
    }

    public abstract int viewType();

    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
