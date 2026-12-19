package com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.plugins.radio.lunmic.service.AnchorScheduleUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ScheduleTimeItem extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String formatTime;
    private final int index;

    @KvoFieldAnnotation(name = "kvo_state")
    @NotNull
    private SelectState state;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.data.e timeSection;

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

    public ScheduleTimeItem(int r2, @NotNull com.yy.hiyo.channel.plugins.radio.lunmic.data.e r3, @NotNull SelectState r4) {
        Intrinsics.checkNotNullParameter(r3, "timeSection");
        Intrinsics.checkNotNullParameter(r4, "_state");
        this.index = r2;
        this.timeSection = r3;
        this.formatTime = "";
        this.state = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(ScheduleTimeItem.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.ScheduleTimeItem");
        ScheduleTimeItem r6 = (ScheduleTimeItem) r5;
        if (this.index == r6.index) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.timeSection, r6.timeSection) == true) goto L18;
        return false;
    L18:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    @NotNull
    public final String getFormatTime() {
        if (Intrinsics.c(this.formatTime, "") == false) goto L6;
        StringBuilder r0 = new StringBuilder();
        AnchorScheduleUtils r1 = AnchorScheduleUtils.a;
        r0.append(r1.e(this.timeSection.a()));
        r0.append(" - ");
        r0.append(r1.f(this.timeSection.b()));
        this.formatTime = r0.toString();
    L6:
        return this.formatTime;
    }

    public final int getIndex() {
        return this.index;
    }

    @NotNull
    public final SelectState getState() {
        return this.state;
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.radio.lunmic.data.e getTimeSection() {
        return this.timeSection;
    }

    public int hashCode() {
        return (this.index * 31) + this.timeSection.hashCode();
    }

    public final void setState(@NotNull SelectState r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.state = r2;
    }
}
