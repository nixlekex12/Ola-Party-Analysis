package com.yy.hiyo.channel.family;

import biz.UserInfo;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.MemberLabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FamilyMemberItemData extends com.yy.base.event.kvo.e implements a {
    private final long activityTime;

    @NotNull
    private final List<Long> labelIds;

    @Nullable
    private List<MemberLabel> labelList;
    private final long nextScore;
    private final int roleType;
    private final long score;

    @KvoFieldAnnotation(name = "kvo_select_status")
    private boolean selected;

    @NotNull
    private final UserInfo user;

    public FamilyMemberItemData(@NotNull UserInfo r2, long r3, long r5, @NotNull List<Long> r7, long r8, int r10) {
        Intrinsics.checkNotNullParameter(r2, "user");
        Intrinsics.checkNotNullParameter(r7, "labelIds");
        this.user = r2;
        this.score = r3;
        this.nextScore = r5;
        this.labelIds = r7;
        this.activityTime = r8;
        this.roleType = r10;
    }

    public final long getActivityTime() {
        return this.activityTime;
    }

    @NotNull
    public final List<Long> getLabelIds() {
        return this.labelIds;
    }

    @Nullable
    public final List<MemberLabel> getLabelList() {
        return this.labelList;
    }

    public final long getNextScore() {
        return this.nextScore;
    }

    public final int getRoleType() {
        return this.roleType;
    }

    public final long getScore() {
        return this.score;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final UserInfo getUser() {
        return this.user;
    }

    public final void setLabelList(@Nullable List<MemberLabel> r1) {
        this.labelList = r1;
    }

    public final void setSelected(boolean r2) {
        setValue("kvo_select_status", Boolean.valueOf(r2));
    }
}
