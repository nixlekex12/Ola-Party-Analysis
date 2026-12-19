package com.yy.hiyo.growth;

import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.m;
import com.yy.base.utils.s1;
import com.yy.base.utils.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.j;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RecentChannelAccessModel {

    @NotNull
    public static final RecentChannelAccessModel a = null;

    @Nullable
    private static volatile Long b;
    private static long c;
    private static long d;
    private static long e;
    private static long f;
    private static long g;
    private static long h;

    @NotNull
    private static Map<String, Long> i;

    @NotNull
    private static RecentChannelAccessData j;

    @SourceDebugExtension
    public static final class RecentChannelAccessData extends e {

        @KvoFieldAnnotation(name = "baseRecords")
        @NotNull
        private int[] baseRecords;

        @KvoFieldAnnotation(name = "launchRecords")
        @NotNull
        private int[] launchRecords;

        @KvoFieldAnnotation(name = "liveRecords")
        @NotNull
        private int[] liveRecords;

        @KvoFieldAnnotation(name = "othersRecords")
        @NotNull
        private int[] othersRecords;

        @KvoFieldAnnotation(name = "partyRecords")
        @NotNull
        private int[] partyRecords;

        @KvoFieldAnnotation(name = "teamUpRecords")
        @NotNull
        private int[] teamUpRecords;

        public RecentChannelAccessData() {
            int[] r1 = new int[15];
            int r3 = 0;
        L3:
            if (r3 >= 15) goto L5;
            r1[r3] = 0;
            r3 = r3 + 1;
            goto L3
        L5:
            this.launchRecords = r1;
            int[] r2 = new int[15];
            int r4 = 0;
        L6:
            if (r4 >= 15) goto L8;
            r2[r4] = 0;
            r4 = r4 + 1;
            goto L6
        L8:
            this.partyRecords = r2;
            int[] r5 = new int[15];
            int r6 = 0;
        L9:
            if (r6 >= 15) goto L11;
            r5[r6] = 0;
            r6 = r6 + 1;
            goto L9
        L11:
            this.liveRecords = r5;
            int[] r7 = new int[15];
            int r8 = 0;
        L12:
            if (r8 >= 15) goto L14;
            r7[r8] = 0;
            r8 = r8 + 1;
            goto L12
        L14:
            this.teamUpRecords = r7;
            int[] r9 = new int[15];
            int r10 = 0;
        L15:
            if (r10 >= 15) goto L17;
            r9[r10] = 0;
            r10 = r10 + 1;
            goto L15
        L17:
            this.baseRecords = r9;
            int[] r11 = new int[15];
            int r12 = 0;
        L18:
            if (r12 >= 15) goto L20;
            r11[r12] = 0;
            r12 = r12 + 1;
            goto L18
        L20:
            this.othersRecords = r11;
        }

        private final int computeAverage(int[] r9) {
            ArrayList r0 = new ArrayList();
            int r1 = r9.length;
            int r2 = 0;
            int r3 = 0;
            int r4 = 0;
        L3:
            boolean r5 = true;
            if (r3 >= r1) goto L14;
            int r6 = r9[r3];
            int r7 = r4 + 1;
            if (r6 <= 0) goto L9;
            if (r4 == 0) goto L9;
        L10:
            if (r5 == false) goto L12;
            r0.add(Integer.valueOf(r6));
        L12:
            r3 = r3 + 1;
            r4 = r7;
        L9:
            r5 = false;
            goto L10
        L14:
            if (r0.isEmpty() == false) goto L16;
            int r8 = 0;
        L27:
            if (r8 > 0) goto L29;
            return 0;
        L29:
            int r10 = r9.length;
            int r11 = 0;
            int r12 = 0;
        L30:
            if (r2 >= r10) goto L37;
            int r13 = r9[r2];
            int r14 = r12 + 1;
            if (r13 <= 0) goto L35;
            if (r12 == 0) goto L35;
            r11 = r11 + r13;
        L35:
            r2 = r2 + 1;
            r12 = r14;
            goto L30
        L37:
            return r11 / r8;
        L16:
            Iterator r15 = r0.iterator();
            r8 = 0;
        L18:
            if (r15.hasNext() == false) goto L27;
            if (((Number) r15.next()).intValue() <= 0) goto L22;
            boolean r16 = true;
        L23:
            if (r16 == false) goto L18;
            r8 = r8 + 1;
            if (r8 >= 0) goto L18;
            r.u();
            goto L18
        L22:
            r16 = false;
            goto L23
        }

        public final int getAverageBaseMin() {
            return computeAverage(this.baseRecords);
        }

        public final int getAverageLiveMin() {
            return computeAverage(this.liveRecords);
        }

        public final int getAveragePartyMin() {
            return computeAverage(this.partyRecords);
        }

        public final int getAverageTeamUpMin() {
            return computeAverage(this.teamUpRecords);
        }

        public final int getBaseActiveDays() {
            int[] r0 = this.baseRecords;
            ArrayList r1 = new ArrayList();
            int r2 = r0.length;
            int r4 = 0;
            int r5 = 0;
        L3:
            boolean r6 = true;
            if (r4 >= r2) goto L14;
            int r7 = r0[r4];
            int r8 = r5 + 1;
            if (r7 <= 0) goto L9;
            if (r5 == 0) goto L9;
        L10:
            if (r6 == false) goto L12;
            r1.add(Integer.valueOf(r7));
        L12:
            r4 = r4 + 1;
            r5 = r8;
        L9:
            r6 = false;
            goto L10
        L14:
            if (r1.isEmpty() == true) goto L39;
            Iterator r3 = r1.iterator();
            int r9 = 0;
        L18:
            if (r3.hasNext() == false) goto L28;
            if (((Number) r3.next()).intValue() <= 0) goto L22;
            boolean r10 = true;
        L23:
            if (r10 == false) goto L18;
            r9 = r9 + 1;
            if (r9 >= 0) goto L18;
            r.u();
            goto L18
        L22:
            r10 = false;
            goto L23
        L28:
            return r9;
        L39:
            return 0;
        }

        @NotNull
        public final int[] getBaseRecords() {
            return this.baseRecords;
        }

        public final int getLaunchActiveDays() {
            int[] r0 = this.launchRecords;
            ArrayList r1 = new ArrayList();
            int r2 = r0.length;
            int r4 = 0;
            int r5 = 0;
        L3:
            boolean r6 = true;
            if (r4 >= r2) goto L14;
            int r7 = r0[r4];
            int r8 = r5 + 1;
            if (r7 <= 0) goto L9;
            if (r5 == 0) goto L9;
        L10:
            if (r6 == false) goto L12;
            r1.add(Integer.valueOf(r7));
        L12:
            r4 = r4 + 1;
            r5 = r8;
        L9:
            r6 = false;
            goto L10
        L14:
            if (r1.isEmpty() == true) goto L39;
            Iterator r3 = r1.iterator();
            int r9 = 0;
        L18:
            if (r3.hasNext() == false) goto L28;
            if (((Number) r3.next()).intValue() <= 0) goto L22;
            boolean r10 = true;
        L23:
            if (r10 == false) goto L18;
            r9 = r9 + 1;
            if (r9 >= 0) goto L18;
            r.u();
            goto L18
        L22:
            r10 = false;
            goto L23
        L28:
            return r9;
        L39:
            return 0;
        }

        @NotNull
        public final int[] getLaunchRecords() {
            return this.launchRecords;
        }

        public final int getLiveActiveDays() {
            int[] r0 = this.liveRecords;
            ArrayList r1 = new ArrayList();
            int r2 = r0.length;
            int r4 = 0;
            int r5 = 0;
        L3:
            boolean r6 = true;
            if (r4 >= r2) goto L14;
            int r7 = r0[r4];
            int r8 = r5 + 1;
            if (r7 <= 0) goto L9;
            if (r5 == 0) goto L9;
        L10:
            if (r6 == false) goto L12;
            r1.add(Integer.valueOf(r7));
        L12:
            r4 = r4 + 1;
            r5 = r8;
        L9:
            r6 = false;
            goto L10
        L14:
            if (r1.isEmpty() == true) goto L39;
            Iterator r3 = r1.iterator();
            int r9 = 0;
        L18:
            if (r3.hasNext() == false) goto L28;
            if (((Number) r3.next()).intValue() <= 0) goto L22;
            boolean r10 = true;
        L23:
            if (r10 == false) goto L18;
            r9 = r9 + 1;
            if (r9 >= 0) goto L18;
            r.u();
            goto L18
        L22:
            r10 = false;
            goto L23
        L28:
            return r9;
        L39:
            return 0;
        }

        @NotNull
        public final int[] getLiveRecords() {
            return this.liveRecords;
        }

        @NotNull
        public final int[] getOthersRecords() {
            return this.othersRecords;
        }

        public final int getPartyActiveDays() {
            int[] r0 = this.partyRecords;
            ArrayList r1 = new ArrayList();
            int r2 = r0.length;
            int r4 = 0;
            int r5 = 0;
        L3:
            boolean r6 = true;
            if (r4 >= r2) goto L14;
            int r7 = r0[r4];
            int r8 = r5 + 1;
            if (r7 <= 0) goto L9;
            if (r5 == 0) goto L9;
        L10:
            if (r6 == false) goto L12;
            r1.add(Integer.valueOf(r7));
        L12:
            r4 = r4 + 1;
            r5 = r8;
        L9:
            r6 = false;
            goto L10
        L14:
            if (r1.isEmpty() == true) goto L39;
            Iterator r3 = r1.iterator();
            int r9 = 0;
        L18:
            if (r3.hasNext() == false) goto L28;
            if (((Number) r3.next()).intValue() <= 0) goto L22;
            boolean r10 = true;
        L23:
            if (r10 == false) goto L18;
            r9 = r9 + 1;
            if (r9 >= 0) goto L18;
            r.u();
            goto L18
        L22:
            r10 = false;
            goto L23
        L28:
            return r9;
        L39:
            return 0;
        }

        @NotNull
        public final int[] getPartyRecords() {
            return this.partyRecords;
        }

        public final int getTeamUpActiveDays() {
            int[] r0 = this.teamUpRecords;
            ArrayList r1 = new ArrayList();
            int r2 = r0.length;
            int r4 = 0;
            int r5 = 0;
        L3:
            boolean r6 = true;
            if (r4 >= r2) goto L14;
            int r7 = r0[r4];
            int r8 = r5 + 1;
            if (r7 <= 0) goto L9;
            if (r5 == 0) goto L9;
        L10:
            if (r6 == false) goto L12;
            r1.add(Integer.valueOf(r7));
        L12:
            r4 = r4 + 1;
            r5 = r8;
        L9:
            r6 = false;
            goto L10
        L14:
            if (r1.isEmpty() == true) goto L39;
            Iterator r3 = r1.iterator();
            int r9 = 0;
        L18:
            if (r3.hasNext() == false) goto L28;
            if (((Number) r3.next()).intValue() <= 0) goto L22;
            boolean r10 = true;
        L23:
            if (r10 == false) goto L18;
            r9 = r9 + 1;
            if (r9 >= 0) goto L18;
            r.u();
            goto L18
        L22:
            r10 = false;
            goto L23
        L28:
            return r9;
        L39:
            return 0;
        }

        @NotNull
        public final int[] getTeamUpRecords() {
            return this.teamUpRecords;
        }

        public final void setBaseRecords(@NotNull int[] r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.baseRecords = r2;
        }

        public final void setLaunchRecords(@NotNull int[] r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.launchRecords = r2;
        }

        public final void setLiveRecords(@NotNull int[] r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.liveRecords = r2;
        }

        public final void setOthersRecords(@NotNull int[] r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.othersRecords = r2;
        }

        public final void setPartyRecords(@NotNull int[] r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.partyRecords = r2;
        }

        public final void setTeamUpRecords(@NotNull int[] r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.teamUpRecords = r2;
        }
    }

    static {
        RecentChannelAccessModel r0 = new RecentChannelAccessModel();
        a = r0;
        i = new LinkedHashMap();
        j = new RecentChannelAccessData();
        b = Long.valueOf(com.yy.appbase.account.b.n());
        r0.i();
    }

    private RecentChannelAccessModel() {
    }

    private final boolean a(long r9, long r11, String r13, int[] r14, int r15) {
        int r12 = m.h(r11, r9);
        if (r12 > 0) goto L6;
        com.yy.base.logger.m.l("RecentChannelAccessModel", "anotherDayUpdate ignore, passDay: " + r12 + " not correct", new Object[0]);
        return false;
    L6:
        int[] r2 = new int[15];
        int r3 = 0;
    L7:
        if (r3 >= 15) goto L9;
        r2[r3] = 0;
        r3 = r3 + 1;
        goto L7
    L9:
        int r4 = r14.length;
        int r5 = 0;
        int r6 = 0;
    L10:
        if (r5 >= r4) goto L17;
        int r7 = r14[r5];
        int r8 = r6 + 1;
        int r10 = r6 + r12;
        if (r7 <= 0) goto L16;
        if (r10 < 0) goto L16;
        if (r10 >= 15) goto L16;
        r2[r10] = r7;
    L16:
        r5 = r5 + 1;
        r6 = r8;
        goto L10
    L17:
        if (r15 <= 0) goto L19;
        r2[0] = r15;
    L19:
        StringBuilder r16 = new StringBuilder();
        int r17 = 0;
        int r18 = 0;
    L20:
        if (r17 >= 15) goto L25;
        int r19 = r18 + 1;
        r16.append(String.valueOf(r2[r17]));
        if (r18 >= 14) goto L24;
        r16.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
    L24:
        r17 = r17 + 1;
        r18 = r19;
        goto L20
    L25:
        String r110 = r16.toString();
        Intrinsics.checkNotNullExpressionValue(r110, "recordStringBuilder.toString()");
        com.yy.base.logger.m.l("RecentChannelAccessModel", "anotherDayUpdate tag: " + r13 + ", passDay: " + r12 + ", addition: " + r15 + ", recordString: " + r110, new Object[0]);
        switch(r13.hashCode()) {
            case -1151626481: goto L49;
            case -910912975: goto L45;
            case -614577846: goto L41;
            case -105094218: goto L37;
            case 428952927: goto L33;
            case 2101652604: goto L29;
            default: goto L52;
        };
    L52:
        j.setValue(r13, r2);
        return true;
    L29:
        if (r13.equals("partyRecords") == false) goto L52;
        com.yy.appbase.account.a.a().putString("key_party_active_records_15", r110);
        com.yy.appbase.account.a.a().putLong("key_party_last_record_time_15", r9);
        d = r9;
        goto L52
    L33:
        if (r13.equals("othersRecords") == false) goto L52;
        com.yy.appbase.account.a.a().putString("key_others_active_records_15", r110);
        com.yy.appbase.account.a.a().putLong("key_others_last_time_15", r9);
        h = r9;
        goto L52
    L37:
        if (r13.equals("liveRecords") == false) goto L52;
        com.yy.appbase.account.a.a().putString("key_live_active_records_15", r110);
        com.yy.appbase.account.a.a().putLong("key_live_last_record_time_15", r9);
        e = r9;
        goto L52
    L41:
        if (r13.equals("teamUpRecords") == false) goto L52;
        com.yy.appbase.account.a.a().putString("key_team_up_active_records_15", r110);
        com.yy.appbase.account.a.a().putLong("key_team_up_last_time_15", r9);
        f = r9;
        goto L52
    L45:
        if (r13.equals("baseRecords") == false) goto L52;
        com.yy.appbase.account.a.a().putString("key_base_active_records_15", r110);
        com.yy.appbase.account.a.a().putLong("key_base_last_time_15", r9);
        g = r9;
        goto L52
    L49:
        if (r13.equals("launchRecords") == false) goto L52;
        com.yy.appbase.account.a.a().putString("key_launch_active_records_15", r110);
        com.yy.appbase.account.a.a().putLong("key_launch_last_record_time_15", r9);
        c = r9;
        goto L52
    }

    static /* synthetic */ boolean b(RecentChannelAccessModel r9, long r10, long r12, String r14, int[] r15, int r16, int r17, Object r18) {
        if ((r17 & 16) == 0) goto L5;
        int r8 = 1;
    L7:
        return r9.a(r10, r12, r14, r15, r8);
    L5:
        r8 = r16;
        goto L7
    }

    private final void c(String r10, int[] r11, String r12) {
        com.yy.base.logger.m.l("RecentChannelAccessModel", "fillDaysRecord recordKey:" + r10 + " recordString: " + r12, new Object[0]);
        if (r12 != null) goto L5;
    L8:
        boolean r13 = true;
    L9:
        if (r13 == false) goto L26;
        return;
    L26:
        Iterator r14 = h.J0(r12, new String[]{HiAnalyticsConstant.REPORT_VAL_SEPARATOR}, false, 0, 6, null).iterator();     // Catch: Exception -> L23
        int r15 = 0;
    L12:
        if (r14.hasNext() == false) goto L32;
        Object r1 = r14.next();     // Catch: Exception -> L23
        int r3 = r15 + 1;     // Catch: Exception -> L23
        if (r15 >= 0) goto L17;
        r.v();     // Catch: Exception -> L23
    L17:
        String r2 = (String) r1;     // Catch: Exception -> L23
        if (r15 < 0) goto L22;
        if (r15 >= r11.length) goto L22;
        r11[r15] = Integer.parseInt(r2);     // Catch: Exception -> L23
    L22:
        r15 = r3;
        goto L12
    L32:
        return;
    L23:
        e = move-exception;
        com.yy.base.logger.m.c("RecentChannelAccessModel", "fillDaysRecord error", e, new Object[0]);
        return;
    L5:
        if (r12.length() == 0) goto L8;
        r13 = false;
        goto L9
    }

    private final void e(String r11, int[] r12, boolean r13, boolean r14, String r15) {
        long r1 = System.currentTimeMillis();
        switch(r11.hashCode()) {
            case -1151626481: goto L21;
            case -910912975: goto L18;
            case -614577846: goto L15;
            case -105094218: goto L12;
            case 428952927: goto L9;
            case 2101652604: goto L6;
            default: goto L47;
        };
    L6:
        if (r11.equals("partyRecords") == false) goto L47;
        long r3 = d;
        d = r1;
    L23:
        if (r14 == true) goto L25;
        if (r13 == false) goto L42;
        if (s1.r(r3, r1) == false) goto L40;
        h(r11, r12, 0);
        return;
    L40:
        b(this, r1, r3, r11, r12, 0, 16, null);
        return;
    L42:
        if (s1.r(r3, r1) == true) goto L55;
        a(r1, r3, r11, r12, 0);
        return;
    L55:
        return;
    L25:
        if (TextUtils.isEmpty(r15) == false) goto L27;
        return;
    L27:
        if (i.get(r15) == null) goto L49;
        Long r16 = i.get(r15);
        if (r16 != null) goto L31;
        return;
    L31:
        if (r16.longValue() <= 0) goto L51;
        int r17 = (int) (((System.currentTimeMillis() - r16.longValue()) / ((long) 1000)) / ((long) 60));
        if (r17 <= 0) goto L35;
        h(r11, r12, r17);
    L35:
        i.put(r15, 0L);
        return;
    L51:
        return;
    L49:
        return;
    L9:
        if (r11.equals("othersRecords") == false) goto L47;
        r3 = h;
        h = r1;
        goto L23
    L12:
        if (r11.equals("liveRecords") == false) goto L47;
        r3 = e;
        e = r1;
        goto L23
    L15:
        if (r11.equals("teamUpRecords") == false) goto L47;
        r3 = f;
        f = r1;
        goto L23
    L18:
        if (r11.equals("baseRecords") == false) goto L47;
        r3 = g;
        g = r1;
        goto L23
    L21:
        if (r11.equals("launchRecords") == false) goto L47;
        r3 = c;
        c = r1;
    L47:
        throw new IllegalArgumentException("cannot recognize recordTag: " + r11);
    }

    static /* synthetic */ void f(RecentChannelAccessModel r6, String r7, int[] r8, boolean r9, boolean r10, String r11, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        boolean r4 = false;
    L7:
        if ((r12 & 16) == 0) goto L9;
        r11 = "";
    L9:
        r6.e(r7, r8, r9, r4, r11);
        return;
    L5:
        r4 = r10;
        goto L7
    }

    private final boolean h(String r10, int[] r11, int r12) {
        if (r11.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return false;
    L8:
        int r1 = r11[0];
        if (r1 != Integer.MAX_VALUE) goto L11;
        return false;
    L11:
        if (r12 != 0) goto L14;
        if (r1 != 0) goto L14;
        int r3 = 1;
    L15:
        int[] r5 = new int[15];
        int r6 = 0;
    L16:
        if (r6 >= 15) goto L23;
        if (r6 >= 0) goto L19;
    L21:
        int r7 = 0;
    L22:
        r5[r6] = r7;
        r6 = r6 + 1;
        goto L16
    L19:
        if (r6 >= r11.length) goto L21;
        r7 = r11[r6];
        goto L22
    L23:
        int r2 = r1 + r3;
        if (r2 <= 1440) goto L26;
        r5[0] = 1440;
    L27:
        StringBuilder r13 = new StringBuilder();
        int r4 = 0;
        int r8 = 0;
    L28:
        if (r4 >= 15) goto L33;
        int r9 = r8 + 1;
        r13.append(String.valueOf(r5[r4]));
        if (r8 >= 14) goto L32;
        r13.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
    L32:
        r4 = r4 + 1;
        r8 = r9;
        goto L28
    L33:
        String r14 = r13.toString();
        Intrinsics.checkNotNullExpressionValue(r14, "recordStringBuilder.toString()");
        switch(r10.hashCode()) {
            case -1151626481: goto L57;
            case -910912975: goto L53;
            case -614577846: goto L49;
            case -105094218: goto L45;
            case 428952927: goto L41;
            case 2101652604: goto L37;
            default: goto L61;
        };
    L61:
        com.yy.base.logger.m.l("RecentChannelAccessModel", "todayUpdate kvoTag: " + r10 + ", addition: " + r3 + ", newRecord: " + r14, new Object[0]);
        j.setValue(r10, r5);
        if (r12 > 0) goto L72;
        return false;
    L72:
        return true;
    L37:
        if (r10.equals("partyRecords") == false) goto L61;
        w r15 = com.yy.appbase.account.a.a();
        String r16 = "key_party_active_records_15";
    L60:
        r15.putString(r16, r14);
        goto L61
    L41:
        if (r10.equals("othersRecords") == false) goto L61;
        r15 = com.yy.appbase.account.a.a();
        r16 = "key_others_active_records_15";
        goto L60
    L45:
        if (r10.equals("liveRecords") == false) goto L61;
        r15 = com.yy.appbase.account.a.a();
        r16 = "key_live_active_records_15";
        goto L60
    L49:
        if (r10.equals("teamUpRecords") == false) goto L61;
        r15 = com.yy.appbase.account.a.a();
        r16 = "key_team_up_active_records_15";
        goto L60
    L53:
        if (r10.equals("baseRecords") == false) goto L61;
        r15 = com.yy.appbase.account.a.a();
        r16 = "key_base_active_records_15";
        goto L60
    L57:
        if (r10.equals("launchRecords") == false) goto L61;
        r15 = com.yy.appbase.account.a.a();
        r16 = "key_launch_active_records_15";
        goto L60
    L26:
        r5[0] = r2;
    L14:
        r3 = r12;
        goto L15
    L5:
        r0 = false;
        goto L6
    }

    private final void i() {
        Long r0 = b;
        if (r0 == null) goto L5;
        long r3 = r0.longValue();
    L7:
        if (r3 > 0) goto L10;
        com.yy.base.logger.m.w("RecentChannelAccessModel", "updateData fail, account is invalid", new Object[0]);
        return;
    L10:
        com.yy.base.logger.m.l("RecentChannelAccessModel", "updateData uid: " + com.yy.appbase.account.b.n(), new Object[0]);
        c = j("key_launch_last_record_time_15", j.getLaunchRecords(), "key_launch_active_records_15");
        d = j("key_party_last_record_time_15", j.getPartyRecords(), "key_party_active_records_15");
        e = j("key_live_last_record_time_15", j.getLiveRecords(), "key_live_active_records_15");
        f = j("key_team_up_last_time_15", j.getTeamUpRecords(), "key_team_up_active_records_15");
        g = j("key_base_last_time_15", j.getBaseRecords(), "key_base_active_records_15");
        h = j("key_others_last_time_15", j.getOthersRecords(), "key_others_active_records_15");
        return;
    L5:
        r3 = 0;
        goto L7
    }

    private final long j(String r7, int[] r8, String r9) {
        j.p(r8, 0, 0, 0, 6, null);
        long r3 = com.yy.appbase.account.a.a().getLong(r7, 0);
        if (r3 != 0) goto L5;
        r3 = System.currentTimeMillis();
        com.yy.appbase.account.a.a().putLong(r7, r3);
    L5:
        c(r9, r8, com.yy.appbase.account.a.a().getString(r9, ""));
        return r3;
    }

    @NotNull
    public final RecentChannelAccessData d() {
        Long r0 = b;
        long r1 = com.yy.appbase.account.b.n();
        if (r0 != null) goto L6;
    L7:
        b = Long.valueOf(com.yy.appbase.account.b.n());
        i();
    L9:
        return j;
    L6:
        if (r0.longValue() == r1) goto L9;
        goto L7
    }

    public final void g() {
        f(this, "launchRecords", j.getLaunchRecords(), true, false, null, 24, null);
        f(this, "partyRecords", j.getPartyRecords(), false, false, null, 24, null);
        f(this, "liveRecords", j.getLiveRecords(), false, false, null, 24, null);
        f(this, "teamUpRecords", j.getTeamUpRecords(), false, false, null, 24, null);
        f(this, "baseRecords", j.getBaseRecords(), false, false, null, 24, null);
        f(this, "othersRecords", j.getOthersRecords(), false, false, null, 24, null);
    }
}
