package com.yy.hiyo.channel.family;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.MemberLabel;
import net.ihago.money.api.family.ScoreType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FamilyModuleData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_add_size")
    @NotNull
    private final com.yy.base.event.kvo.list.a<Long> addList;

    @Nullable
    private ChannelInfo channelInfo;

    @KvoFieldAnnotation(name = "kvo_del_size")
    @NotNull
    private com.yy.base.event.kvo.list.a<Long> delList;

    @NotNull
    private final d inActivityMemberItemData;

    @NotNull
    private final MemberPageData inActivityPageData;

    @Nullable
    private List<MemberLabel> labelList;

    @NotNull
    private final MemberPageData memberPageData;

    @KvoFieldAnnotation(name = "kvo_role_family")
    private int role;

    @NotNull
    private final e sortItemData;

    @KvoFieldAnnotation(name = "kvo_sort_type")
    private int sortType;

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

    public FamilyModuleData() {
        this.memberPageData = new MemberPageData();
        this.inActivityPageData = new MemberPageData();
        this.addList = new com.yy.base.event.kvo.list.a(this, "kvo_add_size");
        this.delList = new com.yy.base.event.kvo.list.a(this, "kvo_del_size");
        this.sortType = ScoreType.SCORE_TYPE_CONTRIBUTE.getValue();
        this.inActivityMemberItemData = new d();
        this.sortItemData = new e();
    }

    public final void cleanCacheData() {
        this.addList.clear();
        this.delList.clear();
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Long> getAddList() {
        return this.addList;
    }

    @Nullable
    public final ChannelInfo getChannelInfo() {
        return this.channelInfo;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Long> getDelList() {
        return this.delList;
    }

    @NotNull
    public final d getInActivityMemberItemData() {
        return this.inActivityMemberItemData;
    }

    @NotNull
    public final MemberPageData getInActivityPageData() {
        return this.inActivityPageData;
    }

    @Nullable
    public final List<MemberLabel> getLabelList() {
        return this.labelList;
    }

    @NotNull
    public final MemberPageData getMemberPageData() {
        return this.memberPageData;
    }

    @NotNull
    public final MemberPageData getPageData(boolean r1) {
        if (r1 == false) goto L5;
        return this.inActivityPageData;
    L5:
        return this.memberPageData;
    }

    public final int getRole() {
        return this.role;
    }

    @NotNull
    public final e getSortItemData() {
        return this.sortItemData;
    }

    public final int getSortType() {
        return this.sortType;
    }

    public final boolean isLimitSelectMaster() {
        long r0 = this.addList.size();
        ChannelInfo r2 = this.channelInfo;
        if (r2 == null) goto L5;
        long r3 = r2.masterLimit;
    L7:
        if (r0 < r3) goto L9;
        return true;
    L9:
        return false;
    L5:
        r3 = 5;
        goto L7
    }

    public final void setChannelInfo(@Nullable ChannelInfo r1) {
        this.channelInfo = r1;
    }

    public final void setDelList(@NotNull com.yy.base.event.kvo.list.a<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.delList = r2;
    }

    public final void setLabelList(@Nullable List<MemberLabel> r1) {
        this.labelList = r1;
    }

    public final void setRole(int r2) {
        setValue("kvo_role_family", Integer.valueOf(r2));
    }

    public final void setSortType(int r2) {
        setValue("kvo_sort_type", Integer.valueOf(r2));
    }

    public final void updateSize() {
    }
}
