package com.yy.appbase.push;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum GroupType extends Enum<GroupType> {
    private static final /* synthetic */ GroupType[] $VALUES = null;
    public static final GroupType CHANNEL_MESSAGES = null;
    public static final GroupType IM_MESSAGES = null;
    public static final GroupType NONE = null;
    public static final GroupType NOTIFICATIONS = null;
    public static final GroupType PUSH_BACKSTAGE = null;
    private final int id;

    @NotNull
    private final String visibleName;

    private static final /* synthetic */ GroupType[] $values() {
        return new GroupType[]{IM_MESSAGES, CHANNEL_MESSAGES, PUSH_BACKSTAGE, NOTIFICATIONS, NONE};
    }

    static {
        String r1 = x0.k(R.string.short_summary_notification_group_messages);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.short…ification_group_messages)");
        IM_MESSAGES = new GroupType("IM_MESSAGES", 0, 1000, r1);
        String r2 = x0.k(R.string.short_summary_notification_group_channel);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.short…tification_group_channel)");
        CHANNEL_MESSAGES = new GroupType("CHANNEL_MESSAGES", 1, 1001, r2);
        String r3 = x0.k(R.string.short_summary_notification_group_notifications);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.short…tion_group_notifications)");
        PUSH_BACKSTAGE = new GroupType("PUSH_BACKSTAGE", 2, 1002, r3);
        String r4 = x0.k(R.string.short_summary_notification_channel_recommendations);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.short…_channel_recommendations)");
        NOTIFICATIONS = new GroupType("NOTIFICATIONS", 3, 1003, r4);
        NONE = new GroupType("NONE", 4, 1004, "");
        $VALUES = $values();
    }

    private GroupType(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.id = r3;
        this.visibleName = r4;
    }

    public static GroupType valueOf(String r1) {
        return (GroupType) Enum.valueOf(GroupType.class, r1);
    }

    public static GroupType[] values() {
        return (GroupType[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getVisibleName() {
        return this.visibleName;
    }
}
