package com.duowan.hiyo.dress.innner.business.page.bean;

import com.duowan.hiyo.dress.base.bean.DressTypeInfo;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class DressTabItem extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final List<DressShowItem> itemList;

    @KvoFieldAnnotation(name = "kvo_selected")
    private boolean selected;

    @NotNull
    private final DressTypeInfo tab;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public DressTabItem(@NotNull DressTypeInfo r2, @NotNull List<DressShowItem> r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "itemList");
        this.tab = r2;
        this.itemList = r3;
    }

    @NotNull
    public final List<DressShowItem> getItemList() {
        return this.itemList;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final DressTypeInfo getTab() {
        return this.tab;
    }

    public final void setSelected(boolean r1) {
        this.selected = r1;
    }

    @NotNull
    public final String showIcon() {
        if (this.selected == false) goto L6;
        return this.tab.getSelectedUrl();
    L6:
        return this.tab.getDefaultUrl();
    }
}
