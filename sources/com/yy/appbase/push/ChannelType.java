package com.yy.appbase.push;

import android.app.NotificationChannel;
import android.os.Build;
import com.live.party.R;
import com.yy.base.utils.x0;
import ikxd.msg.PushSourceType;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final enum ChannelType extends Enum<ChannelType> {
    private static final /* synthetic */ ChannelType[] $VALUES = null;
    public static final ChannelType CHANNEL_MESSAGES = null;
    public static final ChannelType IM_MESSAGES = null;
    public static final ChannelType PUSH_BACKSTAGE = null;
    public static final ChannelType PUSH_BACKSTAGE_PRIORITY_LOW = null;
    public static final ChannelType PUSH_UNREGISTERED = null;
    public static final ChannelType RECOMMENDATIONS = null;
    public static final ChannelType RECOMMENDATIONS_PRIORITY_LOW = null;

    @NotNull
    private String id;

    @NotNull
    private final List<PushSourceType> types;

    @NotNull
    private final String visibleName;

    private static final /* synthetic */ ChannelType[] $values() {
        return new ChannelType[]{IM_MESSAGES, CHANNEL_MESSAGES, PUSH_BACKSTAGE, PUSH_BACKSTAGE_PRIORITY_LOW, PUSH_UNREGISTERED, RECOMMENDATIONS, RECOMMENDATIONS_PRIORITY_LOW};
    }

    static {
        String r3 = o.a() + "IM_MESSAGES";
        String r4 = x0.k(R.string.short_summary_notification_channel_messages);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.short…ication_channel_messages)");
        IM_MESSAGES = new ChannelType("IM_MESSAGES", 0, r3, r4, o.e());
        String r10 = o.a() + "CHANNEL_MESSAGES";
        String r11 = x0.k(R.string.short_summary_notification_group_channel);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.short…tification_group_channel)");
        CHANNEL_MESSAGES = new ChannelType("CHANNEL_MESSAGES", 1, r10, r11, o.c());
        String r5 = o.a() + "PUSH_BACKSTAGE";
        String r6 = x0.k(R.string.short_summary_notification_group_notifications);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.short…tion_group_notifications)");
        PUSH_BACKSTAGE = new ChannelType("PUSH_BACKSTAGE", 2, r5, r6, o.f());
        String r12 = o.a() + "PUSH_BACKSTAGE_LOW";
        String r13 = x0.k(R.string.short_summary_notification_group_notifications);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.short…tion_group_notifications)");
        PUSH_BACKSTAGE_PRIORITY_LOW = new ChannelType("PUSH_BACKSTAGE_PRIORITY_LOW", 3, r12, r13, o.f());
        String r7 = o.a() + "PUSH_UNREGISTERED";
        String r8 = x0.k(R.string.short_summary_notification_group_notifications);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.short…tion_group_notifications)");
        PUSH_UNREGISTERED = new ChannelType("PUSH_UNREGISTERED", 4, r7, r8, o.g());
        String r14 = o.a() + "RECOMMENDATIONS";
        String r15 = x0.k(R.string.short_summary_notification_channel_recommendations);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.short…_channel_recommendations)");
        RECOMMENDATIONS = new ChannelType("RECOMMENDATIONS", 5, r14, r15, null, 4, null);
        String r18 = o.a() + "RECOMMENDATIONS_LOW";
        String r1 = x0.k(R.string.short_summary_notification_channel_recommendations);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.short…_channel_recommendations)");
        RECOMMENDATIONS_PRIORITY_LOW = new ChannelType("RECOMMENDATIONS_PRIORITY_LOW", 6, r18, r1, null, 4, null);
        $VALUES = $values();
    }

    private ChannelType(String r1, int r2, String r3, String r4, List r5) {
        super(r1, r2);
        this.id = r3;
        this.visibleName = r4;
        this.types = r5;
    }

    /* synthetic */ ChannelType(String r7, int r8, String r9, String r10, List r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 4) == 0) goto L5;
        r11 = kotlin.collections.r.m();
    L5:
        this(r7, r8, r9, r10, r11);
    }

    public static ChannelType valueOf(String r1) {
        return (ChannelType) Enum.valueOf(ChannelType.class, r1);
    }

    public static ChannelType[] values() {
        return (ChannelType[]) $VALUES.clone();
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<PushSourceType> getTypes() {
        return this.types;
    }

    @NotNull
    public final String getVisibleName() {
        return this.visibleName;
    }

    public final boolean isOpen(@Nullable NotificationChannel r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        if (Build.VERSION.SDK_INT >= 26) goto L7;
    L8:
        return true;
    L7:
        if (androidx.browser.trusted.e.a(r5) != 0) goto L8;
        return false;
    }

    public final void setId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.id = r2;
    }
}
