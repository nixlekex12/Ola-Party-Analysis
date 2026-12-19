package com.yy.hiyo.channel.component.channellist.ui;

import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.StringRes;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.module.endpage.viewmodel.StarModel;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.starry.NobleConfInfo;
import net.ihago.money.api.starry.NobleTaskData;
import net.ihago.money.api.starry.TaskConfig;
import net.ihago.money.api.starry.TaskProgressInfo;
import net.ihago.money.api.starry.TaskStatus;
import net.ihago.money.api.starry.TaskType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 {

    @NotNull
    public static final a k = null;
    private final int a;
    private final int b;
    private final int c;
    private final long d;
    private final boolean e;

    @NotNull
    private final CharSequence f;
    private final int g;

    @NotNull
    private final Pair<Long, Long> h;

    @NotNull
    private final Pair<Long, Long> i;

    @Nullable
    private final String j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final long a(int r2, TaskStatus r3, NobleTaskData r4) {
            if (TaskType.TASK_FANS_CLUB_OPEN_NOBLE.getValue() != r2) goto L7;
            if (r4 == null) goto L6;
            Long r5 = r4.total_times;
        L9:
            return CommonExtensionsKt.p(r5);
        L6:
            r5 = null;
            goto L9
        L7:
            r5 = r3.value;
            goto L9
        }

        @DrawableRes
        private final int c(int r2) {
            if (r2 != TaskType.TASK_LIVE_TIME.getValue()) goto L6;
            return R.drawable.icon_task_live_time;
        L6:
            if (r2 != TaskType.TASK_FANS.getValue()) goto L9;
            return R.drawable.icon_task_new_fans;
        L9:
            if (r2 != TaskType.TASK_RECEIVE_GIFT.getValue()) goto L12;
            return R.drawable.icon_task_charm;
        L12:
            if (r2 != TaskType.TASK_FANS_CLUB.getValue()) goto L15;
            return R.drawable.icon_task_fans_club;
        L15:
            if (r2 != TaskType.TASK_SHARE.getValue()) goto L18;
            return R.drawable.icon_task_share;
        L18:
            if (r2 != TaskType.TASK_FANS_CLUB_OPEN_NOBLE.getValue()) goto L20;
            return R.drawable.icon_task_noble;
        L20:
            return 0;
        }

        private final String d(TaskStatus r2, NobleConfInfo r3) {
            Integer r4 = r2.type;
            int r0 = TaskType.TASK_FANS_CLUB_OPEN_NOBLE.getValue();
            if (r4 != null) goto L6;
        L10:
            return "";
        L6:
            if (r4.intValue() != r0) goto L10;
            if (r3 != null) goto L12;
            return null;
        L12:
            return r3.jump_url;
        }

        private final CharSequence e(TaskStatus r11) {
            Integer r0 = r11.type;
            int r1 = TaskType.TASK_LIVE_TIME.getValue();
            if (r0 != null) goto L6;
        L8:
            int r2 = TaskType.TASK_FANS.getValue();
            if (r0 != null) goto L12;
        L15:
            int r3 = TaskType.TASK_RECEIVE_GIFT.getValue();
            if (r0 != null) goto L19;
        L21:
            int r4 = TaskType.TASK_FANS_CLUB.getValue();
            if (r0 != null) goto L25;
        L27:
            int r5 = TaskType.TASK_SHARE.getValue();
            if (r0 != null) goto L31;
            return "";
        L31:
            if (r0.intValue() != r5) goto L36;
            Long r6 = r11.guide_info.cond_value;
            String r7 = x0.k(R.string.channel_drawer_task_tips_add_more_user_unit);
            String r12 = " +" + r11.guide_info.add_starry;
            StringBuilder r8 = new StringBuilder();
        L14:
            r8.append(x0.k(R.string.channel_drawer_task_tips_add_more));
            r8.append(' ');
            r8.append(r6);
            r8.append(r7);
            r8.append(r12);
            return r8.toString();
        L36:
            return "";
        L25:
            if (r0.intValue() != r4) goto L27;
            r6 = r11.guide_info.cond_value;
            r7 = x0.k(R.string.channel_drawer_task_tips_add_more_user_unit);
            r12 = " +" + r11.guide_info.add_starry;
            r8 = new StringBuilder();
            goto L14
        L19:
            if (r0.intValue() != r3) goto L21;
            return x0.k(R.string.channel_drawer_task_tips_add_more) + ' ' + r11.guide_info.cond_value + "" + (" +" + r11.guide_info.add_starry);
        L12:
            if (r0.intValue() != r2) goto L15;
            r6 = r11.guide_info.cond_value;
            r7 = x0.k(R.string.channel_drawer_task_tips_add_more_user_unit);
            r12 = " +" + r11.guide_info.add_starry;
            r8 = new StringBuilder();
            goto L14
        L6:
            if (r0.intValue() != r1) goto L8;
            return x0.k(R.string.channel_drawer_task_tips_add_more) + ' ' + Math.max(1, r11.guide_info.cond_value.longValue() / ((long) 60)) + x0.k(R.string.tip_wemeet_minutes) + (" +" + r11.guide_info.add_starry);
        }

        private final int f(int r2) {
            if (r2 != TaskType.TASK_LIVE_TIME.getValue()) goto L6;
            return R.string.channel_drawer_title_live_time;
        L6:
            if (r2 != TaskType.TASK_FANS.getValue()) goto L9;
            return R.string.title_new_fans;
        L9:
            if (r2 != TaskType.TASK_RECEIVE_GIFT.getValue()) goto L12;
            return R.string.channel_drawer_charisma;
        L12:
            if (r2 != TaskType.TASK_FANS_CLUB.getValue()) goto L15;
            return R.string.short_tips_new_fans_club_num;
        L15:
            if (r2 != TaskType.TASK_SHARE.getValue()) goto L18;
            return R.string.short_tips_task_share;
        L18:
            if (r2 != TaskType.TASK_FANS_CLUB_OPEN_NOBLE.getValue()) goto L20;
            return R.string.short_tips_task_open_noble;
        L20:
            return 0;
        }

        @NotNull
        public final l0 b(@NotNull TaskStatus r21, @Nullable TaskConfig r22, @Nullable NobleConfInfo r23, @Nullable NobleTaskData r24) {
            Intrinsics.checkNotNullParameter(r21, "task");
            int r5 = 0;
            if (com.yy.appbase.extension.a.a(StarModel.a.d().f()) == false) goto L9;
            TaskProgressInfo r4 = r21.progress_info;
            if (r4 == null) goto L9;
            Long r6 = r4.value;
            Intrinsics.checkNotNullExpressionValue(r6, "task.progress_info.value");
            long r7 = r6.longValue();
            Long r8 = r21.progress_info.max_value;
            Intrinsics.checkNotNullExpressionValue(r8, "task.progress_info.max_value");
            if (r7 >= r8.longValue()) goto L9;
            boolean r12 = true;
        L10:
            Integer r9 = r21.type;
            Intrinsics.checkNotNullExpressionValue(r9, "task.type");
            int r10 = r9.intValue();
            Integer r11 = r21.type;
            Intrinsics.checkNotNullExpressionValue(r11, "task.type");
            int r13 = c(r11.intValue());
            Integer r14 = r21.type;
            Intrinsics.checkNotNullExpressionValue(r14, "task.type");
            int r15 = f(r14.intValue());
            Integer r16 = r21.type;
            Intrinsics.checkNotNullExpressionValue(r16, "task.type");
            long r17 = a(r16.intValue(), r21, r24);
            if (r12 == false) goto L13;
            CharSequence r18 = e(r21);
        L14:
            CharSequence r19 = r18;
            if (r22 != null) goto L17;
        L19:
            Long r20 = null;
            if (r23 == null) goto L22;
            Long r25 = r23.open_min;
        L23:
            Long r26 = Long.valueOf(CommonExtensionsKt.p(r25));
            if (r23 == null) goto L26;
            Long r110 = r23.open_max;
        L27:
            Pair r2 = new Pair(r26, Long.valueOf(CommonExtensionsKt.p(r110)));
            if (r23 == null) goto L30;
            Long r27 = r23.renew_min;
        L31:
            Long r28 = Long.valueOf(CommonExtensionsKt.p(r27));
            if (r23 == null) goto L35;
            r20 = r23.renew_max;
        L35:
            return new l0(r10, r13, r15, r17, r12, r19, r5, r2, new Pair(r28, Long.valueOf(CommonExtensionsKt.p(r20))), d(r21, r23));
        L30:
            r27 = null;
            goto L31
        L26:
            r110 = null;
            goto L27
        L22:
            r25 = null;
            goto L23
        L17:
            if (CommonExtensionsKt.p(r22.cond_value) <= 0) goto L19;
            long r111 = r22.cond_value.longValue();
            Long r29 = r21.guide_info.cond_value;
            Intrinsics.checkNotNullExpressionValue(r29, "task.guide_info.cond_value");
            r5 = (int) ((((long) 100) * (r111 - r29.longValue())) / r22.cond_value.longValue());
            goto L19
        L13:
            r18 = "";
        L9:
            r12 = false;
            goto L10
        }
    }

    static {
        k = new a(null);
    }

    public l0(int r2, @DrawableRes int r3, @StringRes int r4, long r5, boolean r7, @NotNull CharSequence r8, @IntRange int r9, @NotNull Pair<Long, Long> r10, @NotNull Pair<Long, Long> r11, @Nullable String r12) {
        Intrinsics.checkNotNullParameter(r8, "tips");
        Intrinsics.checkNotNullParameter(r10, "new_noble_range");
        Intrinsics.checkNotNullParameter(r11, "renew_noble_range");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
    }

    public /* synthetic */ l0(int r16, int r17, int r18, long r19, boolean r21, CharSequence r22, int r23, Pair r24, Pair r25, String r26, int r27, DefaultConstructorMarker r28) {
        if ((r27 & 16) == 0) goto L5;
        boolean r9 = false;
    L7:
        if ((r27 & 32) == 0) goto L9;
        CharSequence r10 = "";
    L11:
        if ((r27 & 64) == 0) goto L13;
        int r11 = 0;
    L15:
        if ((r27 & TJ.FLAG_FORCESSE3) == 0) goto L17;
        Pair r12 = new Pair(0L, 0L);
    L19:
        if ((r27 & 256) == 0) goto L21;
        Pair r13 = new Pair(0L, 0L);
    L22:
        this(r16, r17, r18, r19, r9, r10, r11, r12, r13, r26);
        return;
    L21:
        r13 = r25;
        goto L22
    L17:
        r12 = r24;
        goto L19
    L13:
        r11 = r23;
        goto L15
    L9:
        r10 = r22;
        goto L11
    L5:
        r9 = r21;
        goto L7
    }

    public final long a() {
        return this.d;
    }

    public final int b() {
        return this.b;
    }

    @Nullable
    public final String c() {
        return this.j;
    }

    @NotNull
    public final Pair<Long, Long> d() {
        return this.h;
    }

    public final int e() {
        return this.g;
    }

    @NotNull
    public final Pair<Long, Long> f() {
        return this.i;
    }

    @NotNull
    public final CharSequence g() {
        return this.f;
    }

    public final int h() {
        return this.c;
    }

    public final int i() {
        return this.a;
    }

    public final boolean j() {
        return this.e;
    }
}
