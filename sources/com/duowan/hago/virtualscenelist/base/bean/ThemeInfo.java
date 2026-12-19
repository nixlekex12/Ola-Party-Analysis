package com.duowan.hago.virtualscenelist.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.LabelRes;
import net.ihago.money.api.theme3d.Resource;
import net.ihago.money.api.theme3d.ThemeType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class ThemeInfo extends e {

    @NotNull
    public static final a Companion = null;
    private long acquireTime;
    private long crystal_value;
    private long currentDecoration;
    private long deadline;
    private long decorationTarget;

    @NotNull
    private String describe;
    private long expAttached;
    private long expire_sec;
    private boolean fromOfficial;

    @NotNull
    private List<c> labels;

    @NotNull
    private String laya_game_id;
    private long onlineTime;

    @NotNull
    private List<Resource> pre_ress;

    @NotNull
    private String theme_id;
    private int theme_type;
    private int thresholdLevel;

    @NotNull
    private String unity_game_id;

    @KvoFieldAnnotation(name = "kvo_valid")
    private boolean valid;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(a r0, ThemeInfo r1, net.ihago.money.api.theme3d.ThemeInfo r2) {
            r0.c(r1, r2);
        }

        private final void c(ThemeInfo r12, net.ihago.money.api.theme3d.ThemeInfo r13) {
            String r0 = r13.theme_id;
            Intrinsics.checkNotNullExpressionValue(r0, "serInfo.theme_id");
            r12.setTheme_id(r0);
            Boolean r1 = r13.valid;
            Intrinsics.checkNotNullExpressionValue(r1, "serInfo.valid");
            r12.setValid(r1.booleanValue());
            List<LabelRes> r2 = r13.labels;
            Intrinsics.checkNotNullExpressionValue(r2, "serInfo.labels");
            ArrayList r3 = new ArrayList(r.w(r2, 10));
            Iterator<T> r4 = r2.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            LabelRes r5 = (LabelRes) r4.next();
            String r6 = r5.label;
            Intrinsics.checkNotNullExpressionValue(r6, "it.label");
            String r7 = r5.start_color;
            Intrinsics.checkNotNullExpressionValue(r7, "it.start_color");
            String r8 = r5.stop_color;
            Intrinsics.checkNotNullExpressionValue(r8, "it.stop_color");
            r3.add(new c(r6, r7, r8, 0, 8, null));
            goto L4
        L6:
            r12.setLabels(r3);
            Integer r9 = r13.theme_type;
            Intrinsics.checkNotNullExpressionValue(r9, "serInfo.theme_type");
            r12.setTheme_type(r9.intValue());
            List<Resource> r10 = r13.pre_ress;
            Intrinsics.checkNotNullExpressionValue(r10, "serInfo.pre_ress");
            r12.setPre_ress(r10);
            String r11 = r13.laya_game_id;
            Intrinsics.checkNotNullExpressionValue(r11, "serInfo.laya_game_id");
            r12.setLaya_game_id(r11);
            String r14 = r13.unity_game_id;
            Intrinsics.checkNotNullExpressionValue(r14, "serInfo.unity_game_id");
            r12.setUnity_game_id(r14);
            Long r15 = r13.deadline;
            Intrinsics.checkNotNullExpressionValue(r15, "serInfo.deadline");
            r12.setDeadline(r15.longValue());
            Long r16 = r13.expire_sec;
            Intrinsics.checkNotNullExpressionValue(r16, "serInfo.expire_sec");
            r12.setExpire_sec(r16.longValue());
            Long r17 = r13.crystal_value;
            Intrinsics.checkNotNullExpressionValue(r17, "serInfo.crystal_value");
            r12.setCrystal_value(r17.longValue());
            String r18 = r13.describe;
            Intrinsics.checkNotNullExpressionValue(r18, "serInfo.describe");
            r12.setDescribe(r18);
            Integer r19 = r13.theme_type;
            int r20 = ThemeType.THEME_ACTIVITY.getValue();
            if (r19 != null) goto L10;
        L12:
            Long r21 = r13.unlock_ts;
            String r22 = "serInfo.unlock_ts";
        L13:
            Intrinsics.checkNotNullExpressionValue(r21, r22);
            r12.setAcquireTime(r21.longValue());
            Long r23 = r13.decorate_cur;
            Intrinsics.checkNotNullExpressionValue(r23, "serInfo.decorate_cur");
            r12.setCurrentDecoration(r23.longValue());
            Long r24 = r13.online_begin_ts;
            Intrinsics.checkNotNullExpressionValue(r24, "serInfo.online_begin_ts");
            r12.setOnlineTime(r24.longValue());
            Long r25 = r13.decorate_target;
            Intrinsics.checkNotNullExpressionValue(r25, "serInfo.decorate_target");
            r12.setDecorationTarget(r25.longValue());
            Integer r26 = r13.unlock_lv;
            Intrinsics.checkNotNullExpressionValue(r26, "serInfo.unlock_lv");
            r12.setThresholdLevel(r26.intValue());
            Boolean r27 = r13.official_reward;
            Intrinsics.checkNotNullExpressionValue(r27, "serInfo.official_reward");
            r12.setFromOfficial(r27.booleanValue());
            Long r110 = r13.add_room_score;
            Intrinsics.checkNotNullExpressionValue(r110, "serInfo.add_room_score");
            r12.setExpAttached(r110.longValue());
            return;
        L10:
            if (r19.intValue() != r20) goto L12;
            r21 = r13.effect_ts;
            r22 = "serInfo.effect_ts";
            goto L13
        }

        @NotNull
        public final ThemeInfo b(@NotNull net.ihago.money.api.theme3d.ThemeInfo r2) {
            Intrinsics.checkNotNullParameter(r2, "serInfo");
            ThemeInfo r0 = new ThemeInfo();
            c(r0, r2);
            return r0;
        }
    }

    static {
        Companion = new a(null);
    }

    public ThemeInfo() {
        this.labels = new ArrayList();
        this.theme_id = "";
        this.theme_type = ThemeType.THEME_NONE.getValue();
        this.pre_ress = new ArrayList();
        this.laya_game_id = "";
        this.unity_game_id = "";
        this.deadline = -1;
        this.expire_sec = -1;
        this.crystal_value = -1;
        this.describe = "";
    }

    public final long getAcquireTime() {
        return this.acquireTime;
    }

    public final long getCrystal_value() {
        return this.crystal_value;
    }

    public final long getCurrentDecoration() {
        return this.currentDecoration;
    }

    public final long getDeadline() {
        return this.deadline;
    }

    public final long getDecorationTarget() {
        return this.decorationTarget;
    }

    @NotNull
    public final String getDescribe() {
        return this.describe;
    }

    public final long getExpAttached() {
        return this.expAttached;
    }

    public final long getExpire_sec() {
        return this.expire_sec;
    }

    public final boolean getFromOfficial() {
        return this.fromOfficial;
    }

    @NotNull
    public final List<c> getLabels() {
        return this.labels;
    }

    @NotNull
    public final String getLaya_game_id() {
        return this.laya_game_id;
    }

    public final long getOnlineTime() {
        return this.onlineTime;
    }

    @NotNull
    public final List<Resource> getPre_ress() {
        return this.pre_ress;
    }

    @NotNull
    public final String getTheme_id() {
        return this.theme_id;
    }

    public final int getTheme_type() {
        return this.theme_type;
    }

    public final int getThresholdLevel() {
        return this.thresholdLevel;
    }

    @NotNull
    public final String getUnity_game_id() {
        return this.unity_game_id;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public final void setAcquireTime(long r1) {
        this.acquireTime = r1;
    }

    public final void setCrystal_value(long r1) {
        this.crystal_value = r1;
    }

    public final void setCurrentDecoration(long r1) {
        this.currentDecoration = r1;
    }

    public final void setDeadline(long r1) {
        this.deadline = r1;
    }

    public final void setDecorationTarget(long r1) {
        this.decorationTarget = r1;
    }

    public final void setDescribe(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.describe = r2;
    }

    public final void setExpAttached(long r1) {
        this.expAttached = r1;
    }

    public final void setExpire_sec(long r1) {
        this.expire_sec = r1;
    }

    public final void setFromOfficial(boolean r1) {
        this.fromOfficial = r1;
    }

    public final void setLabels(@NotNull List<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.labels = r2;
    }

    public final void setLaya_game_id(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.laya_game_id = r2;
    }

    public final void setOnlineTime(long r1) {
        this.onlineTime = r1;
    }

    public final void setPre_ress(@NotNull List<Resource> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.pre_ress = r2;
    }

    public final void setTheme_id(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.theme_id = r2;
    }

    public final void setTheme_type(int r1) {
        this.theme_type = r1;
    }

    public final void setThresholdLevel(int r1) {
        this.thresholdLevel = r1;
    }

    public final void setUnity_game_id(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.unity_game_id = r2;
    }

    public final void setValid(boolean r1) {
        this.valid = r1;
    }

    public final void update(@NotNull net.ihago.money.api.theme3d.ThemeInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "serInfo");
        a.a(Companion, this, r2);
    }
}
