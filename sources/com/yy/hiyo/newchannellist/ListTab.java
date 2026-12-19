package com.yy.hiyo.newchannellist;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.ECategory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ListTab extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;
    private final int catId;

    @KvoFieldAnnotation(name = "hasMore")
    private boolean hasMore;
    private final boolean isDefault;
    private final boolean isLiveGlobal;
    private long offset;
    private boolean pullToRefreshEnable;

    @KvoFieldAnnotation(name = "requestResult")
    @Nullable
    private volatile com.yy.architecture.c<? extends com.yy.appbase.common.k<l>> requestResult;
    private final long tabId;

    @NotNull
    private final String title;

    @KvoFieldAnnotation(name = "totalList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<l> totalList;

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

    public ListTab(long r2, @NotNull String r4, int r5, boolean r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r4, "title");
        this.tabId = r2;
        this.title = r4;
        this.catId = r5;
        this.isDefault = r6;
        this.isLiveGlobal = r7;
        this.totalList = new com.yy.base.event.kvo.list.a(this, "totalList");
        this.hasMore = true;
        this.pullToRefreshEnable = true;
    }

    public /* synthetic */ ListTab(long r10, String r12, int r13, boolean r14, boolean r15, int r16, DefaultConstructorMarker r17) {
        if ((r16 & 8) == 0) goto L5;
        boolean r7 = false;
    L7:
        if ((r16 & 16) == 0) goto L9;
        boolean r8 = false;
    L10:
        this(r10, r12, r13, r7, r8);
        return;
    L9:
        r8 = r15;
        goto L10
    L5:
        r7 = r14;
        goto L7
    }

    public static final /* synthetic */ void access$setHasMore(ListTab r0, boolean r1) {
        r0.setHasMore(r1);
    }

    public static final /* synthetic */ void access$setOffset$p(ListTab r0, long r1) {
        r0.offset = r1;
    }

    public static /* synthetic */ ListTab copy$default(ListTab r7, long r8, String r10, int r11, boolean r12, boolean r13, int r14, Object r15) {
        if ((r14 & 1) == 0) goto L5;
        r8 = r7.tabId;
    L5:
        long r1 = r8;
        if ((r14 & 2) == 0) goto L8;
        r10 = r7.title;
    L8:
        String r3 = r10;
        if ((r14 & 4) == 0) goto L11;
        r11 = r7.catId;
    L11:
        int r4 = r11;
        if ((r14 & 8) == 0) goto L14;
        r12 = r7.isDefault;
    L14:
        boolean r5 = r12;
        if ((r14 & 16) == 0) goto L18;
        r13 = r7.isLiveGlobal;
    L18:
        return r7.copy(r1, r3, r4, r5, r13);
    }

    private final void setHasMore(boolean r2) {
        setValue("hasMore", Boolean.valueOf(r2));
    }

    public final long component1() {
        return this.tabId;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.catId;
    }

    public final boolean component4() {
        return this.isDefault;
    }

    public final boolean component5() {
        return this.isLiveGlobal;
    }

    @NotNull
    public final ListTab copy(long r9, @NotNull String r11, int r12, boolean r13, boolean r14) {
        Intrinsics.checkNotNullParameter(r11, "title");
        return new ListTab(r9, r11, r12, r13, r14);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ListTab) == true) goto L8;
        return false;
    L8:
        ListTab r9 = (ListTab) r8;
        if (this.tabId == r9.tabId) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.title, r9.title) == true) goto L15;
        return false;
    L15:
        if (this.catId == r9.catId) goto L18;
        return false;
    L18:
        if (this.isDefault == r9.isDefault) goto L21;
        return false;
    L21:
        if (this.isLiveGlobal == r9.isLiveGlobal) goto L23;
        return false;
    L23:
        return true;
    }

    public final int getCatId() {
        return this.catId;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final boolean getPullToRefreshEnable() {
        return this.pullToRefreshEnable;
    }

    @Nullable
    public final com.yy.architecture.c<com.yy.appbase.common.k<l>> getRequestResult() {
        return this.requestResult;
    }

    public final long getTabId() {
        return this.tabId;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<l> getTotalList() {
        return this.totalList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.tabId) * 31) + this.title.hashCode()) * 31) + this.catId) * 31;
        boolean r1 = this.isDefault;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.isLiveGlobal;
        if (r5 == true) goto L10;
        r2 = r5;
    L10:
        return r4 + r2;
    }

    public final boolean isDefault() {
        return this.isDefault;
    }

    public final boolean isEventTab() {
        if (this.catId != ECategory.EV5Event.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isGCC() {
        if (this.catId != ECategory.GCC.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isGangUpV5() {
        if (this.catId != ECategory.EGangUp.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isHotV5() {
        if (this.catId != ECategory.EV5Hot.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isLiveGlobal() {
        return this.isLiveGlobal;
    }

    public final boolean isLiveV5() {
        if (this.catId != ECategory.ERadioVideo.getValue()) goto L5;
    L8:
        return true;
    L5:
        if (this.isLiveGlobal == true) goto L8;
        return false;
    }

    public final boolean isNearByV5() {
        if (this.catId != ECategory.EV5Global.getValue()) goto L5;
    L10:
        return true;
    L5:
        if (this.catId == ECategory.EShowGlobalLive.getValue()) goto L10;
        if (this.isLiveGlobal == true) goto L10;
        return false;
    }

    public final void loadMoreFinishedOnUi(@NotNull final y<l> r2) {
        Intrinsics.checkNotNullParameter(r2, "page");
        com.yy.weight.extensions.k.w(this, new AnonymousClass1(this, r2));
    }

    public final void refreshFinishedOnUi(@NotNull final y<l> r2) {
        Intrinsics.checkNotNullParameter(r2, "page");
        com.yy.weight.extensions.k.w(this, new C40301(this, r2));
    }

    public final void setPullToRefreshEnable(boolean r1) {
        this.pullToRefreshEnable = r1;
    }

    public final void setRequestResult(@Nullable com.yy.architecture.c<? extends com.yy.appbase.common.k<l>> r2) {
        setValue("requestResult", r2);
    }

    @NotNull
    public String toString() {
        return "ListTab(tabId=" + this.tabId + ", title=" + this.title + ", catId=" + this.catId + ", totalList.size=" + this.totalList.size() + ", hasMore=" + this.hasMore + ", offset=" + this.offset;
    }
}
