package com.yy.hiyo.channel.plugins.radio.lunmic.data;

import biz.UserInfo;
import com.live.party.R;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.radio.lunmic.service.AnchorScheduleUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class AnchorScheduleInfo extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_day")
    @NotNull
    private String dayFormat;

    @NotNull
    private String dayTime;

    @NotNull
    private final String id;
    private boolean isNow;

    @NotNull
    private final d scheduleDay;

    @NotNull
    private String sectionTime;

    @KvoFieldAnnotation(name = "kvo_time")
    @NotNull
    private String time;

    @NotNull
    private final e timeSection;
    private final long uid;

    @NotNull
    private final UserInfo userInfo;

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

    public AnchorScheduleInfo(@NotNull String r2, long r3, @NotNull UserInfo r5, @NotNull e r6, @NotNull d r7) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r5, "userInfo");
        Intrinsics.checkNotNullParameter(r6, "timeSection");
        Intrinsics.checkNotNullParameter(r7, "today");
        this.id = r2;
        this.uid = r3;
        this.userInfo = r5;
        this.timeSection = r6;
        this.dayFormat = "";
        this.time = "";
        this.scheduleDay = r7;
        this.dayTime = "";
        this.sectionTime = "";
    }

    public /* synthetic */ AnchorScheduleInfo(String r8, long r9, UserInfo r11, e r12, d r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 16) == 0) goto L5;
        r13 = d.d.a(r12.a() * ((long) 1000));
    L5:
        this(r8, r9, r11, r12, r13);
    }

    private final void setTime(String r2, String r3) {
        setValue("kvo_time", r2 + " - " + r3);
    }

    private final void updateShowTimeFormat() {
        long r0 = System.currentTimeMillis();
        long r2 = r0 / ((long) 1000);
        if (Intrinsics.c(this.dayFormat, "") == false) goto L5;
    L7:
        AnchorScheduleUtils r4 = AnchorScheduleUtils.a;
        long r1 = r4.b(r0);
        boolean r6 = false;
        this.isNow = false;
        long r7 = this.timeSection.a();
        if (r2 >= this.timeSection.b()) goto L13;
        if (r7 > r2) goto L13;
        r6 = true;
    L13:
        if (r6 == false) goto L16;
        this.isNow = true;
        setValue("kvo_day", x0.k(R.string.short_anchor_scheduel_now));
        setTime("", r4.f(this.timeSection.b()));
        return;
    L16:
        if (this.timeSection.a() < r1) goto L18;
        int r3 = R.string.short_anchor_scheduel_tomorrow;
    L19:
        setValue("kvo_day", x0.k(r3));
        setTime(r4.e(this.timeSection.a()), r4.f(this.timeSection.b()));
        return;
    L18:
        r3 = R.string.short_anchor_scheduel_today;
        goto L19
    L5:
        if (Intrinsics.c(this.time, "") == true) goto L7;
    }

    @NotNull
    public final String getDayShowText() {
        if (Intrinsics.c(this.dayTime, "") == false) goto L6;
        updateShowTimeFormat();
        this.dayTime = this.dayFormat + ' ' + this.time;
    L6:
        return this.dayTime;
    }

    @NotNull
    public final String getFormatTime() {
        if (Intrinsics.c(this.sectionTime, "") == false) goto L10;
        AnchorScheduleUtils r0 = AnchorScheduleUtils.a;
        String r1 = r0.e(this.timeSection.a());
        String r2 = r0.f(this.timeSection.b());
        if (this.timeSection.a() >= this.scheduleDay.c()) goto L7;
        StringBuilder r3 = new StringBuilder();
        r3.append(x0.k(R.string.yesterday));
        r3.append(' ');
    L8:
        r3.append(r1);
        r3.append(" - ");
        r3.append(r2);
        this.sectionTime = r3.toString();
        goto L10
    L7:
        r3 = new StringBuilder();
    L10:
        return this.sectionTime;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final d getScheduleDay() {
        return this.scheduleDay;
    }

    @NotNull
    public final e getTimeSection() {
        return this.timeSection;
    }

    public final long getUid() {
        return this.uid;
    }

    @NotNull
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final boolean isNow() {
        return this.isNow;
    }

    @NotNull
    public String toString() {
        return "{id: " + this.id + ", uid: " + this.uid + ", timeSection: " + this.timeSection + '}';
    }
}
