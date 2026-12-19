package com.yy.hiyo.matchlistbase;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.d1;
import com.yy.hiyo.matchlistbase.ac.AcData;
import com.yy.hiyo.matchlistbase.card.MatchModuleCard;
import com.yy.hiyo.matchlistbase.card.MatchType;
import com.yy.hiyo.matchlistbase.matchsuccess.MatchSuccessItem;
import com.yy.hiyo.matchlistbase.screening.FilterConfig;
import com.yy.hiyo.matchlistbase.screening.ScreeningConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MatchInfoData extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private AcData acData;

    @KvoFieldAnnotation(name = "kvo_cur_display_match_card")
    private int curShowMatchCard;

    @KvoFieldAnnotation(name = "kvo_drift_bottle_match_card")
    @NotNull
    private final MatchModuleCard driftMatchCard;

    @NotNull
    private FilterConfig filterConfig;

    @KvoFieldAnnotation(name = "kvo_has_update_display_match_card")
    private boolean hasUpdateCardData;

    @KvoFieldAnnotation(name = "kvo_match_history_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<MatchSuccessItem> historyList;

    @KvoFieldAnnotation(name = "kvo_match_guide_jump_link")
    @Nullable
    private c jumpInfo;

    @KvoFieldAnnotation(name = "kvo_mask_match_card")
    @NotNull
    private final MatchModuleCard maskMatchCard;

    @KvoFieldAnnotation(name = "kvo_mask_match_user")
    @Nullable
    private com.yy.hiyo.matchlistbase.user.a maskMatchUser;

    @KvoFieldAnnotation(name = "kvo_mask_soul_switch_visible")
    private boolean maskSoulSwitchVisible;

    @KvoFieldAnnotation(name = "kvo_nearby_match_card")
    @NotNull
    private final MatchModuleCard nearbyMatchCard;

    @KvoFieldAnnotation(name = "kvo_nearby_match_user")
    @Nullable
    private com.yy.hiyo.matchlistbase.user.a nearbyMatchUser;

    @KvoFieldAnnotation(name = "kvo_new_discover_page_auth")
    private boolean newDiscoverAuth;

    @KvoFieldAnnotation(name = "kvo_question_completed_result")
    private boolean questionHasFinish;

    @KvoFieldAnnotation(name = "kvo_recommend_module_card")
    @NotNull
    private final MatchModuleCard recommendModule;

    @NotNull
    private ScreeningConfig screeningConfig;

    @KvoFieldAnnotation(name = "kvo_secret_match_card")
    @NotNull
    private final MatchModuleCard secretMatchCard;

    @KvoFieldAnnotation(name = "kvo_nearby_match_card")
    @NotNull
    private final MatchModuleCard soulMatchCard;

    @KvoFieldAnnotation(name = "kvo_soul_match_user")
    @Nullable
    private com.yy.hiyo.matchlistbase.user.a soulMatchUser;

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

    public MatchInfoData() {
        this.screeningConfig = new ScreeningConfig().praseInfo();
        this.filterConfig = new FilterConfig();
        this.questionHasFinish = true;
        this.newDiscoverAuth = d1.g("key_has_new_discover_auth_" + com.yy.appbase.account.b.n(), false);
        this.historyList = new com.yy.base.event.kvo.list.a(this, "kvo_match_history_list");
        this.recommendModule = new MatchModuleCard(MatchType.MATCH_RECOMMEND);
        this.soulMatchCard = new MatchModuleCard(MatchType.MATCH_TYPE_SOUL);
        this.nearbyMatchCard = new MatchModuleCard(MatchType.MATCH_TYPE_NEARBY);
        this.secretMatchCard = new MatchModuleCard(MatchType.MATCH_TYPE_VOICE);
        this.driftMatchCard = new MatchModuleCard(MatchType.MATCH_TYPE_DRIFT);
        MatchType r1 = MatchType.MATCH_TYPE_MASK;
        this.maskMatchCard = new MatchModuleCard(r1);
        this.curShowMatchCard = d1.l("key_cur_display_match_card", r1.getType());
        this.acData = new AcData();
    }

    @NotNull
    public final AcData getAcData() {
        return this.acData;
    }

    public final int getCurShowMatchCard() {
        return this.curShowMatchCard;
    }

    @NotNull
    public final MatchModuleCard getDriftMatchCard() {
        return this.driftMatchCard;
    }

    @NotNull
    public final FilterConfig getFilterConfig() {
        return this.filterConfig;
    }

    public final boolean getHasUpdateCardData() {
        return this.hasUpdateCardData;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<MatchSuccessItem> getHistoryList() {
        return this.historyList;
    }

    @Nullable
    public final c getJumpInfo() {
        return null;
    }

    @NotNull
    public final MatchModuleCard getMaskMatchCard() {
        return this.maskMatchCard;
    }

    @Nullable
    public final com.yy.hiyo.matchlistbase.user.a getMaskMatchUser() {
        return this.maskMatchUser;
    }

    public final boolean getMaskSoulSwitchVisible() {
        return this.maskSoulSwitchVisible;
    }

    @NotNull
    public final MatchModuleCard getNearbyMatchCard() {
        return this.nearbyMatchCard;
    }

    @Nullable
    public final com.yy.hiyo.matchlistbase.user.a getNearbyMatchUser() {
        return this.nearbyMatchUser;
    }

    public final boolean getNewDiscoverAuth() {
        if (this.newDiscoverAuth == false) goto L5;
    L6:
        return true;
    L5:
        if (d1.g("key_has_new_discover_auth_" + com.yy.appbase.account.b.n(), false) == true) goto L6;
        return false;
    }

    public final boolean getQuestionHasFinish() {
        return this.questionHasFinish;
    }

    @NotNull
    public final MatchModuleCard getRecommendModule() {
        return this.recommendModule;
    }

    @NotNull
    public final ScreeningConfig getScreeningConfig() {
        return this.screeningConfig;
    }

    @NotNull
    public final MatchModuleCard getSecretMatchCard() {
        return this.secretMatchCard;
    }

    @NotNull
    public final MatchModuleCard getSoulMatchCard() {
        return this.soulMatchCard;
    }

    @Nullable
    public final com.yy.hiyo.matchlistbase.user.a getSoulMatchUser() {
        return this.soulMatchUser;
    }

    public final void setAcData(@NotNull AcData r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.acData = r2;
    }

    public final void setCurShowMatchCard(int r2) {
        setValue("kvo_cur_display_match_card", Integer.valueOf(r2));
    }

    public final void setFilterConfig(@NotNull FilterConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.filterConfig = r2;
    }

    public final void setHasUpdateCardData(boolean r2) {
        setValue("kvo_has_update_display_match_card", Boolean.valueOf(r2));
    }

    public final void setJumpInfo(@Nullable c r2) {
        setValue("kvo_match_guide_jump_link", r2);
    }

    public final void setMaskMatchUser(@Nullable com.yy.hiyo.matchlistbase.user.a r2) {
        setValue("kvo_mask_match_user", r2);
    }

    public final void setMaskSoulSwitchVisible(boolean r2) {
        setValue("kvo_mask_soul_switch_visible", Boolean.valueOf(r2));
    }

    public final void setNearbyMatchUser(@Nullable com.yy.hiyo.matchlistbase.user.a r2) {
        setValue("kvo_nearby_match_user", r2);
    }

    public final void setNewDiscoverAuth(boolean r4) {
        d1.u("key_has_new_discover_auth_" + com.yy.appbase.account.b.n(), r4);
        setValue("kvo_new_discover_page_auth", Boolean.valueOf(r4));
    }

    public final void setQuestionHasFinish(boolean r2) {
        setValue("kvo_question_completed_result", Boolean.valueOf(r2));
    }

    public final void setScreeningConfig(@NotNull ScreeningConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.screeningConfig = r2;
    }

    public final void setSoulMatchUser(@Nullable com.yy.hiyo.matchlistbase.user.a r2) {
        setValue("kvo_soul_match_user", r2);
    }
}
