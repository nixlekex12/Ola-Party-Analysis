package com.duowan.hago.virtualscenelist.base.data;

import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListViewItemInfo;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class VirtualSceneListData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_balance")
    private long balance;

    @KvoFieldAnnotation(name = "kvo_itemList")
    @NotNull
    private List<VirtualSceneListItemInfo> listInfo;

    @KvoFieldAnnotation(name = "kvo_itemPageList")
    @NotNull
    private List<VirtualSceneListViewItemInfo> pageList;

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

    public VirtualSceneListData() {
        this.balance = -1;
        this.listInfo = r.m();
        this.pageList = r.m();
    }

    public final long getBalance() {
        return this.balance;
    }

    @NotNull
    public final List<VirtualSceneListItemInfo> getListInfo() {
        return this.listInfo;
    }

    @NotNull
    public final List<VirtualSceneListViewItemInfo> getPageList() {
        return this.pageList;
    }

    public final void setBalance(long r1) {
        this.balance = r1;
    }

    public final void setListInfo(@NotNull List<VirtualSceneListItemInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.listInfo = r2;
    }

    public final void setPageList(@NotNull List<VirtualSceneListViewItemInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.pageList = r2;
    }
}
