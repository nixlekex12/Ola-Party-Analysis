package com.yy.hiyo.tools.revenue.report;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.yylite.commonbase.hiido.a;
import com.yy.yylite.commonbase.hiido.i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ReportTrack {

    @NotNull
    public static final ReportTrack a = null;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface MatchPointType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface RewardResult {
    }

    static {
        a = new ReportTrack();
    }

    private ReportTrack() {
    }

    private final a k() {
        a r0 = a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    private final void p(a r2, String r3) {
        i.O(r2.p("function_id", r3));
    }

    public final void a(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "location");
        Intrinsics.checkNotNullParameter(r5, "adId");
        i.O(a.o().d("20028437").p("function_id", "ad_block_fulscreen_entra_click").p("location_id", r4).p("ad_id", r5));
    }

    public final void b(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "location");
        Intrinsics.checkNotNullParameter(r5, "adId");
        i.O(a.o().d("20028437").p("function_id", "ad_block_fulscreen_entra_show").p("location_id", r4).p("ad_id", r5));
    }

    public final void c(@NotNull String r3, @NotNull String r4, @NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r3, "matchPoint");
        Intrinsics.checkNotNullParameter(r4, "pkId");
        Intrinsics.checkNotNullParameter(r5, "cid");
        a r7 = k().p("matchpoint", r3).p("round_id", r4).p("room_id", r5).p("owner_id", String.valueOf(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n            .put…(\"owner_id\", \"$ownerUid\")");
        p(r7, "pk_matchpoint_close_btn_click");
    }

    public final void d(@NotNull String r3, @NotNull String r4, @NotNull String r5, long r6, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r3, "matchPoint");
        Intrinsics.checkNotNullParameter(r4, "pkId");
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r8, "rewardResult");
        a r7 = k().p("matchpoint", r3).p("round_id", r4).p("room_id", r5).p("owner_id", String.valueOf(r6)).p("reward_results", r8);
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n            .put…d_results\", rewardResult)");
        p(r7, "pk_matchpoint_icon_click");
    }

    public final void e(@NotNull String r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        Intrinsics.checkNotNullParameter(r4, "cid");
        a r6 = k().p("round_id", r3).p("room_id", r4).p("owner_id", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n            .put…(\"owner_id\", \"$ownerUid\")");
        p(r6, "pk_spoils_close_btn_click");
    }

    public final void f(@NotNull String r3, @NotNull String r4, long r5, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r7, "rewardResult");
        a r6 = k().p("round_id", r3).p("room_id", r4).p("owner_id", String.valueOf(r5)).p("reward_results", r7);
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n            .put…d_results\", rewardResult)");
        p(r6, "pk_spoils_reward_click");
    }

    public final void g(@NotNull String r3, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "giftId");
        Intrinsics.checkNotNullParameter(r4, "cid");
        a r6 = a.o().d("60131029").p("gift_id", r3).p("room_id", r4).p("gid", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "obtain().eventId(\"601310…, cid).put(\"gid\", \"$gid\")");
        p(r6, "quick_gift_click");
    }

    public final void h(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "status");
        a r4 = a.o().d("60131029").p("send_status", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "obtain().eventId(\"601310…ut(\"send_status\", status)");
        p(r4, "guide_cpgift_pop_click");
    }

    public final void i() {
        a r0 = a.o().d("60131029");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"60131029\")");
        p(r0, "guide_cpgift_pop_show");
    }

    public final void j() {
        a r0 = a.o().d("60131029");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"60131029\")");
        p(r0, "introduce_cpgift_pop_show");
    }

    public final void l(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        a r5 = a.o().d("60131029").p("room_id", r3).p("gid", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "obtain().eventId(\"601310…, cid).put(\"gid\", \"$gid\")");
        p(r5, "filter_popup_show");
    }

    public final void m(@NotNull String r3, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "giftId");
        Intrinsics.checkNotNullParameter(r4, "cid");
        a r6 = a.o().d("60131029").p("gift_id", r3).p("room_id", r4).p("gid", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "obtain().eventId(\"601310…, cid).put(\"gid\", \"$gid\")");
        p(r6, "filter_popup_gift");
    }

    public final void n(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        i.O(a.o().d("60131203").p("function_id", "room_guide_picture_click").p("guide_picture_type", r4));
    }

    public final void o(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        i.O(a.o().d("60131203").p("function_id", "room_guide_picture_show").p("guide_picture_type", r4));
    }

    public final void q(@NotNull String r3, @NotNull String r4, @NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r3, "matchPoint");
        Intrinsics.checkNotNullParameter(r4, "pkId");
        Intrinsics.checkNotNullParameter(r5, "cid");
        a r7 = k().p("matchpoint", r3).p("round_id", r4).p("room_id", r5).p("owner_id", String.valueOf(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n            .put…(\"owner_id\", \"$ownerUid\")");
        p(r7, "pk_matchpoint_direct_show");
    }

    public final void r(@NotNull String r3, @NotNull String r4, @NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r3, "matchPoint");
        Intrinsics.checkNotNullParameter(r4, "pkId");
        Intrinsics.checkNotNullParameter(r5, "cid");
        a r7 = k().p("matchpoint", r3).p("round_id", r4).p("room_id", r5).p("owner_id", String.valueOf(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n            .put…(\"owner_id\", \"$ownerUid\")");
        p(r7, "pk_matchpoint_sendgift_show");
    }

    public final void s(@NotNull String r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        Intrinsics.checkNotNullParameter(r4, "cid");
        a r6 = k().p("round_id", r3).p("room_id", r4).p("owner_id", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n            .put…(\"owner_id\", \"$ownerUid\")");
        p(r6, "pk_spoils_reward_show");
    }
}
