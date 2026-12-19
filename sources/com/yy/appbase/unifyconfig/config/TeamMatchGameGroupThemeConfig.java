package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class TeamMatchGameGroupThemeConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private HashMap<String, GameGroupThemeBean> a;

    @Keep
    public static final class GameGroupThemeBean {

        @Nullable
        private String apply_btn_text_color;

        @Nullable
        private String avater_frame_join;

        @Nullable
        private String avater_frame_recommend;

        @Nullable
        private String btn_game_create_group_9;

        @Nullable
        private String create_channel_text_color;
        private boolean entranceIsShow;

        @Nullable
        private String game_group_count_icon;

        @Nullable
        private String game_group_entrance_icon;

        @Nullable
        private String game_group_entrance_title;

        @Nullable
        private String game_group_img_plus;

        @Nullable
        private String game_group_join_item_bg;

        @Nullable
        private String game_group_page_bg_bottom;

        @Nullable
        private String game_group_page_bg_top;

        @Nullable
        private String game_group_page_bg_top_land;

        @Nullable
        private String game_group_recommend_item_bg;

        @Nullable
        private String game_group_tab_select;

        @Nullable
        private String game_group_tab_unselect;

        @Nullable
        private String group_count_text_color;

        @Nullable
        private String group_game_item_btn_apply;

        @Nullable
        private String group_game_item_btn_getin;

        @Nullable
        private String img_tip_channel_9;

        @Nullable
        private String tab_text_normal_color;

        @Nullable
        private String tab_text_select_color;

        public GameGroupThemeBean() {
        }

        @Nullable
        public final String getApply_btn_text_color() {
            return this.apply_btn_text_color;
        }

        @Nullable
        public final String getAvater_frame_join() {
            return this.avater_frame_join;
        }

        @Nullable
        public final String getAvater_frame_recommend() {
            return this.avater_frame_recommend;
        }

        @Nullable
        public final String getBtn_game_create_group_9() {
            return this.btn_game_create_group_9;
        }

        @Nullable
        public final String getCreate_channel_text_color() {
            return this.create_channel_text_color;
        }

        public final boolean getEntranceIsShow() {
            return this.entranceIsShow;
        }

        @Nullable
        public final String getGame_group_count_icon() {
            return this.game_group_count_icon;
        }

        @Nullable
        public final String getGame_group_entrance_icon() {
            return this.game_group_entrance_icon;
        }

        @Nullable
        public final String getGame_group_entrance_title() {
            return this.game_group_entrance_title;
        }

        @Nullable
        public final String getGame_group_img_plus() {
            return this.game_group_img_plus;
        }

        @Nullable
        public final String getGame_group_join_item_bg() {
            return this.game_group_join_item_bg;
        }

        @Nullable
        public final String getGame_group_page_bg_bottom() {
            return this.game_group_page_bg_bottom;
        }

        @Nullable
        public final String getGame_group_page_bg_top() {
            return this.game_group_page_bg_top;
        }

        @Nullable
        public final String getGame_group_page_bg_top_land() {
            return this.game_group_page_bg_top_land;
        }

        @Nullable
        public final String getGame_group_recommend_item_bg() {
            return this.game_group_recommend_item_bg;
        }

        @Nullable
        public final String getGame_group_tab_select() {
            return this.game_group_tab_select;
        }

        @Nullable
        public final String getGame_group_tab_unselect() {
            return this.game_group_tab_unselect;
        }

        @Nullable
        public final String getGroup_count_text_color() {
            return this.group_count_text_color;
        }

        @Nullable
        public final String getGroup_game_item_btn_apply() {
            return this.group_game_item_btn_apply;
        }

        @Nullable
        public final String getGroup_game_item_btn_getin() {
            return this.group_game_item_btn_getin;
        }

        @Nullable
        public final String getImg_tip_channel_9() {
            return this.img_tip_channel_9;
        }

        @Nullable
        public final String getTab_text_normal_color() {
            return this.tab_text_normal_color;
        }

        @Nullable
        public final String getTab_text_select_color() {
            return this.tab_text_select_color;
        }

        public final void setApply_btn_text_color(@Nullable String r1) {
            this.apply_btn_text_color = r1;
        }

        public final void setAvater_frame_join(@Nullable String r1) {
            this.avater_frame_join = r1;
        }

        public final void setAvater_frame_recommend(@Nullable String r1) {
            this.avater_frame_recommend = r1;
        }

        public final void setBtn_game_create_group_9(@Nullable String r1) {
            this.btn_game_create_group_9 = r1;
        }

        public final void setCreate_channel_text_color(@Nullable String r1) {
            this.create_channel_text_color = r1;
        }

        public final void setEntranceIsShow(boolean r1) {
            this.entranceIsShow = r1;
        }

        public final void setGame_group_count_icon(@Nullable String r1) {
            this.game_group_count_icon = r1;
        }

        public final void setGame_group_entrance_icon(@Nullable String r1) {
            this.game_group_entrance_icon = r1;
        }

        public final void setGame_group_entrance_title(@Nullable String r1) {
            this.game_group_entrance_title = r1;
        }

        public final void setGame_group_img_plus(@Nullable String r1) {
            this.game_group_img_plus = r1;
        }

        public final void setGame_group_join_item_bg(@Nullable String r1) {
            this.game_group_join_item_bg = r1;
        }

        public final void setGame_group_page_bg_bottom(@Nullable String r1) {
            this.game_group_page_bg_bottom = r1;
        }

        public final void setGame_group_page_bg_top(@Nullable String r1) {
            this.game_group_page_bg_top = r1;
        }

        public final void setGame_group_page_bg_top_land(@Nullable String r1) {
            this.game_group_page_bg_top_land = r1;
        }

        public final void setGame_group_recommend_item_bg(@Nullable String r1) {
            this.game_group_recommend_item_bg = r1;
        }

        public final void setGame_group_tab_select(@Nullable String r1) {
            this.game_group_tab_select = r1;
        }

        public final void setGame_group_tab_unselect(@Nullable String r1) {
            this.game_group_tab_unselect = r1;
        }

        public final void setGroup_count_text_color(@Nullable String r1) {
            this.group_count_text_color = r1;
        }

        public final void setGroup_game_item_btn_apply(@Nullable String r1) {
            this.group_game_item_btn_apply = r1;
        }

        public final void setGroup_game_item_btn_getin(@Nullable String r1) {
            this.group_game_item_btn_getin = r1;
        }

        public final void setImg_tip_channel_9(@Nullable String r1) {
            this.img_tip_channel_9 = r1;
        }

        public final void setTab_text_normal_color(@Nullable String r1) {
            this.tab_text_normal_color = r1;
        }

        public final void setTab_text_select_color(@Nullable String r1) {
            this.tab_text_select_color = r1;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.google.gson.reflect.a<HashMap<String, GameGroupThemeBean>> {
        b() {
        }
    }

    static {
        b = new a(null);
    }

    public TeamMatchGameGroupThemeConfig() {
        this.a = new HashMap();
    }

    @Nullable
    public final GameGroupThemeBean a(@Nullable String r8) {
        if (TextUtils.isEmpty(r8) == false) goto L5;
        return null;
    L5:
        HashMap<String, GameGroupThemeBean> r0 = this.a;
        if (r0 == null) goto L19;
        Iterator<Map.Entry<String, GameGroupThemeBean>> r1 = r0.entrySet().iterator();
    L9:
        if (r1.hasNext() == false) goto L19;
        Map.Entry<String, GameGroupThemeBean> r2 = r1.next();
        boolean r3 = true;
        if (r8 != null) goto L13;
    L15:
        r3 = false;
    L16:
        if (r3 == false) goto L9;
        return r2.getValue();
    L13:
        if (kotlin.text.h.U(r8, r2.getKey(), false, 2, null) != true) goto L15;
    L19:
        return null;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.TEAM_MATCH_ROOM_GAME_GROUP_THEME;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L17;
        com.yy.base.logger.m.l("TeamMatchGameGroupThemeConfig", "config = " + r5, new Object[0]);     // Catch: Exception -> L12
        Object r6 = new com.google.gson.e().m(r5, new b().getType());     // Catch: Exception -> L12
        Intrinsics.checkNotNullExpressionValue(r6, "Gson().fromJson(\n       …{}.type\n                )");     // Catch: Exception -> L12
        this.a = (HashMap) r6;     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.l("TeamMatchGameGroupThemeConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r2 = false;
        goto L9
    }
}
