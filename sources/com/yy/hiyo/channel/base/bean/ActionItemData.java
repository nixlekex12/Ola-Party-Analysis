package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.wallet.base.revenue.ad.Motion3dExpandData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ActionItemData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;
    private final int category;

    @KvoFieldAnnotation(name = "kvo_action_drawable")
    private int drawableId;
    private long expireAt;

    @KvoFieldAnnotation(name = "kvo_action_icon")
    @NotNull
    private String icon;
    private final long id;

    @KvoFieldAnnotation(name = "kvo_action_ad_motion")
    @Nullable
    private Motion3dExpandData motionAdExpand;

    @KvoFieldAnnotation(name = "kvo_action_name")
    @NotNull
    private String name;

    @KvoFieldAnnotation(name = "kvo_action_select")
    private int select;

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

    public ActionItemData(long r1, int r3) {
        this.id = r1;
        this.category = r3;
        this.name = "";
        this.icon = "";
    }

    public static /* synthetic */ ActionItemData copy$default(ActionItemData r0, long r1, int r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.id;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r3 = r0.category;
    L9:
        return r0.copy(r1, r3);
    }

    public final long component1() {
        return this.id;
    }

    public final int component2() {
        return this.category;
    }

    @NotNull
    public final ActionItemData copy(long r2, int r4) {
        return new ActionItemData(r2, r4);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ActionItemData) == true) goto L8;
        return false;
    L8:
        ActionItemData r9 = (ActionItemData) r8;
        if (this.id == r9.id) goto L12;
        return false;
    L12:
        if (this.category == r9.category) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getCategory() {
        return this.category;
    }

    public final int getDrawableId() {
        return this.drawableId;
    }

    public final long getExpireAt() {
        return this.expireAt;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final long getId() {
        return this.id;
    }

    @Nullable
    public final Motion3dExpandData getMotionAdExpand() {
        return this.motionAdExpand;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getSelect() {
        return this.select;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.id) * 31) + this.category;
    }

    public final void setDrawableId(int r2) {
        setValue("kvo_action_drawable", Integer.valueOf(r2));
    }

    public final void setExpireAt(long r1) {
        this.expireAt = r1;
    }

    public final void setIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_action_icon", r2);
    }

    public final void setMotionAdExpand(@Nullable Motion3dExpandData r2) {
        setValue("kvo_action_ad_motion", r2);
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_action_name", r2);
    }

    public final void setSelect(int r2) {
        setValue("kvo_action_select", Integer.valueOf(r2));
    }

    @NotNull
    public String toString() {
        return "ActionItemData(id=" + this.id + ", category=" + this.category + ')';
    }
}
