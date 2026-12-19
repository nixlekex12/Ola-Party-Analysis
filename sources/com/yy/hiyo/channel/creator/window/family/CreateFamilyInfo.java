package com.yy.hiyo.channel.creator.window.family;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.FamilyThemeInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CreateFamilyInfo extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "activeDay")
    private long activeDay;

    @KvoFieldAnnotation(name = "activeMic")
    private long activeMic;

    @KvoFieldAnnotation(name = "conditionChanged")
    @NotNull
    private Object conditionChanged;

    @KvoFieldAnnotation(name = "duration")
    private long duration;

    @KvoFieldAnnotation(name = "isOpen")
    @Nullable
    private Boolean isOpen;

    @KvoFieldAnnotation(name = "selectedTheme")
    @Nullable
    private FamilyThemeInfo selectedTheme;

    @KvoFieldAnnotation(name = "wealth")
    private long wealth;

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

    public CreateFamilyInfo() {
        this.conditionChanged = new Object();
        this.wealth = 1;
        this.duration = 3;
        this.activeDay = 3;
        this.activeMic = 3;
        this.isOpen = Boolean.FALSE;
    }

    public final long getActiveDay() {
        return this.activeDay;
    }

    public final long getActiveMic() {
        return this.activeMic;
    }

    @NotNull
    public final Object getConditionChanged() {
        return this.conditionChanged;
    }

    public final long getDuration() {
        return this.duration;
    }

    @Nullable
    public final FamilyThemeInfo getSelectedTheme() {
        return this.selectedTheme;
    }

    public final long getWealth() {
        return this.wealth;
    }

    @Nullable
    public final Boolean isOpen() {
        return this.isOpen;
    }

    public final void setActiveDay(long r1) {
        setValue("activeDay", Long.valueOf(r1));
        setConditionChanged(new Object());
    }

    public final void setActiveMic(long r1) {
        setValue("activeMic", Long.valueOf(r1));
        setConditionChanged(new Object());
    }

    public final void setConditionChanged(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("conditionChanged", r2);
    }

    public final void setDuration(long r1) {
        setValue("duration", Long.valueOf(r1));
        setConditionChanged(new Object());
    }

    public final void setOpen(@Nullable Boolean r2) {
        setValue("isOpen", r2);
        setConditionChanged(new Object());
    }

    public final void setSelectedTheme(@Nullable FamilyThemeInfo r2) {
        setValue("selectedTheme", r2);
        setConditionChanged(new Object());
    }

    public final void setWealth(long r1) {
        setValue("wealth", Long.valueOf(r1));
        setConditionChanged(new Object());
    }
}
