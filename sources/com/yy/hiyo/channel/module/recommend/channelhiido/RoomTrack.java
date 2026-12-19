package com.yy.hiyo.channel.module.recommend.channelhiido;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.thirdreport.h;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.j1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.module.recommend.base.bean.a0;
import com.yy.hiyo.channel.module.recommend.base.channelhiido.a;
import com.yy.yylite.commonbase.hiido.i;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.ihago.room.api.rrec.EFrontpageTab;

/* JADX INFO: loaded from: classes7.dex */
public final enum RoomTrack extends Enum<RoomTrack> {
    private static final /* synthetic */ RoomTrack[] $VALUES = null;
    public static final RoomTrack INSTANCE = null;
    private Map<String, a> attentionMap;
    private Map<String, a> ktvMap;
    private Map<String, a> mKtvListMap;
    private Map<String, a> mNearbyListMap;
    private Map<String, a> mNearbyMap;
    private Map<String, a> mOpearListMap;
    private Map<String, a> map;
    private Map<String, a> opearMap;

    static {
        RoomTrack r0 = new RoomTrack("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new RoomTrack[]{r0};
    }

    private RoomTrack(String r1, int r2) {
        super(r1, r2);
        this.map = new ConcurrentHashMap();
        this.attentionMap = new ConcurrentHashMap();
        this.ktvMap = new ConcurrentHashMap();
        this.opearMap = new ConcurrentHashMap();
        this.mNearbyMap = new ConcurrentHashMap();
        this.mKtvListMap = new ConcurrentHashMap();
        this.mOpearListMap = new ConcurrentHashMap();
        this.mNearbyListMap = new ConcurrentHashMap();
    }

    private com.yy.yylite.commonbase.hiido.a event() {
        return com.yy.hiyo.channel.base.hiido.a.a.h();
    }

    private com.yy.yylite.commonbase.hiido.a event(String r2) {
        return com.yy.hiyo.channel.base.hiido.a.a.i(r2);
    }

    private void report(com.yy.yylite.commonbase.hiido.a r1) {
        i.O(r1);
    }

    private void reportRoomListGuideClose(int r4) {
        i.O(event().p("function_id", "guide_fin_close").p("guide_fin_close_type", "" + r4));
    }

    public static String urlEncoderContent(String r3) {
        return URLEncoder.encode(r3, "UTF-8");
    L4:
        e = move-exception;
        m.l("RoomTrack", "urlEncoderContent e=%s", new Object[]{e.toString()});
        return r3;
    }

    public static RoomTrack valueOf(String r1) {
        return (RoomTrack) Enum.valueOf(RoomTrack.class, r1);
    }

    public static RoomTrack[] values() {
        return (RoomTrack[]) $VALUES.clone();
    }

    public void addKtvRoomListReport(String r3, a r4) {
        r4.l0(System.currentTimeMillis());
        this.mKtvListMap.put(r3, r4);
    }

    public void addKtvRoomReport(String r3, a r4) {
        r4.l0(System.currentTimeMillis());
        this.ktvMap.put(r3, r4);
    }

    public void addNearbyRoomListReport(String r3, a r4) {
        r4.l0(System.currentTimeMillis());
        this.mNearbyListMap.put(r3, r4);
    }

    public void addNearbyRoomReport(String r3, a r4) {
        r4.l0(System.currentTimeMillis());
        this.mNearbyMap.put(r3, r4);
    }

    public void addOpearRoomListReport(String r3, a r4) {
        r4.l0(System.currentTimeMillis());
        this.mOpearListMap.put(r3, r4);
    }

    public void addOpearRoomReport(String r3, a r4) {
        r4.l0(System.currentTimeMillis());
        this.opearMap.put(r3, r4);
    }

    public void addRoomAttentionItemReport(String r3, a r4) {
        r4.l0(System.currentTimeMillis());
        this.attentionMap.put(r3, r4);
    }

    public void addRoomListItemReport(String r3, a r4) {
        r4.l0(System.currentTimeMillis());
        this.map.put(r3, r4);
    }

    public void channelImGroupClick(String r4, String r5, String r6, String r7, String r8) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_click").p("room_id", r4).p("discoverd_group_source", r5).p("channel_order_num", r7).p("channel_tab_num", r6).p("channel_recall_type", r8));
    }

    public void channelImGroupItemShow(String r3, String r4, String r5, String r6, String r7) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("room_id", r3).p("function_id", "channel_show").p("discoverd_group_source", r4).p("channel_order_num", r6).p("channel_tab_num", r5).p("channel_recall_type", r7));
    }

    public void channelImGroupJoinClick(String r4, String r5, String r6, String r7, String r8) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_join_click").p("room_id", r4).p("discoverd_group_source", r5).p("channel_order_num", r7).p("channel_tab_num", r6).p("channel_recall_type", r8));
    }

    public void channelImGroupShow(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_show").p("discoverd_group_source", r4));
    }

    public void createGroupClick(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "discover_channel_create_click").p("discoverd_group_source", r4));
    }

    public void discoverBannerClick(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "discover_channel_banner_click").p("banner_id", r4));
    }

    public void discoverBannerShow(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "discover_channel_banner_show").p("banner_id", r4));
    }

    public void discoverGuideClick() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_page_guide_click").p("click_area", "1"));
    }

    public void discoverGuideDismiss() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_page_guide_click").p("click_area", "2"));
    }

    public void discoverGuideShow() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_page_guide_show"));
    }

    public String getPluginId(j r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.R2() == null) goto L16;
        ChannelPluginData r4 = r3.R2().yf();
        if (r4 != null) goto L11;
        return "";
    L11:
        if (r4.getPluginId() != null) goto L14;
        return "";
    L14:
        return r4.getPluginId();
    L16:
        return "";
    }

    public String getPluginId(String r3) {
        return getPluginId(((l) ServiceManagerProxy.d().U(l.class)).tm(r3));
    }

    public int getUserRole(String r3) {
        j r4 = ((l) ServiceManagerProxy.d().U(l.class)).tm(r3);
        if (r4 != null) goto L7;
        return -1;
    L7:
        return r4.t3().d4();
    }

    public void onFamilyBannerClick(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "family_banner_click").p("banner_source", r4));
    }

    public void onFamilyBannerShow(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "family_banner_show").p("banner_source", r4));
    }

    public void onKtvRoomListReport(String r7) {
        long r0 = System.currentTimeMillis();
        if (this.mKtvListMap.containsKey(r7) == false) goto L11;
        a r2 = this.mKtvListMap.get(r7);
        if (r2 != null) goto L7;
    L9:
        this.mKtvListMap.remove(r7);
        return;
    L7:
        if ((r0 - r2.y()) <= 1000) goto L9;
        reportContentShowRoom(r2);
        goto L9
    }

    public void onKtvRoomReport(String r7) {
        long r0 = System.currentTimeMillis();
        if (this.ktvMap.containsKey(r7) == false) goto L11;
        a r2 = this.ktvMap.get(r7);
        if (r2 != null) goto L7;
    L9:
        this.ktvMap.remove(r7);
        return;
    L7:
        if ((r0 - r2.y()) <= 1000) goto L9;
        reportContentShowRoom(r2);
        goto L9
    }

    public void onMultiVideoBannerClick() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "party_recommend_tab_click"));
    }

    public void onMultiVideoBannerShow() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "party_recommend_tab_show"));
    }

    public void onNearbyRoomListReport(String r7) {
        long r0 = System.currentTimeMillis();
        if (this.mNearbyListMap.containsKey(r7) == false) goto L11;
        a r2 = this.mNearbyListMap.get(r7);
        if (r2 != null) goto L7;
    L9:
        this.mNearbyListMap.remove(r7);
        return;
    L7:
        if ((r0 - r2.y()) <= 1000) goto L9;
        reportContentShowRoom(r2);
        goto L9
    }

    public void onNearbyRoomReport(String r7) {
        long r0 = System.currentTimeMillis();
        if (this.mNearbyMap.containsKey(r7) == false) goto L11;
        a r2 = this.mNearbyMap.get(r7);
        if (r2 != null) goto L7;
    L9:
        this.mNearbyMap.remove(r7);
        return;
    L7:
        if ((r0 - r2.y()) <= 1000) goto L9;
        reportContentShowRoom(r2);
        goto L9
    }

    public void onOpearReport(String r7) {
        long r0 = System.currentTimeMillis();
        if (this.opearMap.containsKey(r7) == false) goto L11;
        a r2 = this.opearMap.get(r7);
        if (r2 != null) goto L7;
    L9:
        this.opearMap.remove(r7);
        return;
    L7:
        if ((r0 - r2.y()) <= 1000) goto L9;
        reportContentShowRoom(r2);
        goto L9
    }

    public void onOpearRoomListReport(String r7) {
        long r0 = System.currentTimeMillis();
        if (this.mOpearListMap.containsKey(r7) == false) goto L11;
        a r2 = this.mOpearListMap.get(r7);
        if (r2 != null) goto L7;
    L9:
        this.mOpearListMap.remove(r7);
        return;
    L7:
        if ((r0 - r2.y()) <= 1000) goto L9;
        reportContentShowRoom(r2);
        goto L9
    }

    public void onQuickJoinShow() {
        i.O(event().p("function_id", "quick_join_show"));
    }

    public void onReminderListShow(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "chat_list_show").p("if_follow_remind", r4).p("mode_key", String.valueOf(2)));
    }

    public void onRoomAttentionItemReport(String r7) {
        long r0 = System.currentTimeMillis();
        if (this.attentionMap.containsKey(r7) == false) goto L11;
        a r2 = this.attentionMap.get(r7);
        if (r2 != null) goto L7;
    L9:
        this.attentionMap.remove(r7);
        return;
    L7:
        if ((r0 - r2.y()) <= 1000) goto L9;
        reportContentShowRoom(r2);
        goto L9
    }

    public void onRoomListItemReport(String r7) {
        long r0 = System.currentTimeMillis();
        if (this.map.containsKey(r7) == false) goto L11;
        a r2 = this.map.get(r7);
        if (r2 != null) goto L7;
    L9:
        this.map.remove(r7);
        return;
    L7:
        if ((r0 - r2.y()) <= 1000) goto L9;
        reportContentShowRoom(r2);
        goto L9
    }

    public void onRoomListMoreReportAll(int r9, boolean r10) {
        long r0 = System.currentTimeMillis();
        if (r9 != EFrontpageTab.ERoomKTV.getValue()) goto L14;
        Iterator<Map.Entry<String, a>> r11 = this.mKtvListMap.entrySet().iterator();
    L6:
        if (r11.hasNext() == false) goto L35;
        Map.Entry<String, a> r2 = r11.next();
        if (r2.getValue() == null) goto L6;
        if ((r0 - r2.getValue().y()) > 1000) goto L12;
        if (r10 == false) goto L6;
    L12:
        reportContentShowRoom(r2.getValue());
    L35:
        this.mKtvListMap.clear();
        this.mNearbyListMap.clear();
        this.mOpearListMap.clear();
        return;
    L14:
        if (r9 != EFrontpageTab.ERoomNearby.getValue()) goto L25;
        Iterator<Map.Entry<String, a>> r12 = this.mNearbyListMap.entrySet().iterator();
    L17:
        if (r12.hasNext() == false) goto L35;
        Map.Entry<String, a> r3 = r12.next();
        if (r3.getValue() == null) goto L17;
        if ((r0 - r3.getValue().y()) > 1000) goto L23;
        if (r10 == false) goto L17;
    L23:
        reportContentShowRoom(r3.getValue());
        goto L17
    L25:
        if (r9 != EFrontpageTab.ERoomOperate.getValue()) goto L35;
        Iterator<Map.Entry<String, a>> r13 = this.mOpearListMap.entrySet().iterator();
    L28:
        if (r13.hasNext() == false) goto L35;
        Map.Entry<String, a> r4 = r13.next();
        if (r4.getValue() == null) goto L28;
        if ((r0 - r4.getValue().y()) > 1000) goto L34;
        if (r10 == false) goto L28;
    L34:
        reportContentShowRoom(r4.getValue());
        goto L28
    }

    public void onRoomListReportAll(boolean r10) {
        long r0 = System.currentTimeMillis();
        Iterator<Map.Entry<String, a>> r2 = this.map.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L11;
        Map.Entry<String, a> r3 = r2.next();
        if (r3.getValue() == null) goto L4;
        if ((r0 - r3.getValue().y()) > 1000) goto L10;
        if (r10 == false) goto L4;
    L10:
        reportContentShowRoom(r3.getValue());
        goto L4
    L11:
        long r1 = System.currentTimeMillis();
        Iterator<Map.Entry<String, a>> r4 = this.attentionMap.entrySet().iterator();
    L13:
        if (r4.hasNext() == false) goto L20;
        Map.Entry<String, a> r5 = r4.next();
        if (r5.getValue() == null) goto L13;
        if ((r1 - r5.getValue().y()) > 1000) goto L19;
        if (r10 == false) goto L13;
    L19:
        reportContentShowRoom(r5.getValue());
        goto L13
    L20:
        long r6 = System.currentTimeMillis();
        Iterator<Map.Entry<String, a>> r7 = this.ktvMap.entrySet().iterator();
    L22:
        if (r7.hasNext() == false) goto L29;
        Map.Entry<String, a> r8 = r7.next();
        if (r8.getValue() == null) goto L22;
        if ((r6 - r8.getValue().y()) > 1000) goto L28;
        if (r10 == false) goto L22;
    L28:
        reportContentShowRoom(r8.getValue());
        goto L22
    L29:
        long r9 = System.currentTimeMillis();
        Iterator<Map.Entry<String, a>> r11 = this.mNearbyMap.entrySet().iterator();
    L31:
        if (r11.hasNext() == false) goto L38;
        Map.Entry<String, a> r12 = r11.next();
        if (r12.getValue() == null) goto L31;
        if ((r9 - r12.getValue().y()) > 1000) goto L37;
        if (r10 == false) goto L31;
    L37:
        reportContentShowRoom(r12.getValue());
        goto L31
    L38:
        long r13 = System.currentTimeMillis();
        Iterator<Map.Entry<String, a>> r14 = this.opearMap.entrySet().iterator();
    L40:
        if (r14.hasNext() == false) goto L47;
        Map.Entry<String, a> r15 = r14.next();
        if (r15.getValue() == null) goto L40;
        if ((r13 - r15.getValue().y()) > 1000) goto L46;
        if (r10 == false) goto L40;
    L46:
        reportContentShowRoom(r15.getValue());
        goto L40
    L47:
        this.map.clear();
        this.attentionMap.clear();
        this.ktvMap.clear();
        this.mNearbyMap.clear();
        this.opearMap.clear();
    }

    public void onVoiceRoomHistoryClick() {
        i.O(event().p("function_id", "history_click"));
    }

    public void onVoiceRoomListClickBack() {
        i.O(event().p("function_id", "list_back_click"));
    }

    public void onVoiceRoomListCreateRoomClick(int r4) {
        i.O(event().p("function_id", "new_room_click").p("new_room_type", String.valueOf(r4)));
    }

    public void onVoiceRoomListNetError() {
        i.O(event().p("function_id", "net_unusual_show"));
    }

    public void onVoiceRoomListNetErrorRetry() {
        i.O(event().p("function_id", "net_unusual_refresh_click"));
    }

    public void partyGameAmongUsItemClick(String r4, int r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_list_twe_roleplay_click").p("gid", r4).p("showNum", r5 + ""));
    }

    public void partyGameAmongUsItemShow(String r4, int r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_list_two_roleplay_show").p("gid", r4).p("showNum", r5 + ""));
    }

    public void partyGameItemClick(boolean r4) {
        if (r4 == false) goto L4;
        String r5 = "2";
    L5:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_list_room_click").p("style", r5));
        return;
    L4:
        r5 = "1";
        goto L5
    }

    public void partyGameItemHeadShow(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_list_head_show").p("head_num", r4 + ""));
    }

    public void partyGameItemShow(boolean r4) {
        if (r4 == false) goto L4;
        String r5 = "2";
    L5:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_list_room_show").p("style", r5));
        return;
    L4:
        r5 = "1";
        goto L5
    }

    public void partyGameLudoItemClick(String r4, int r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_list_one_roleplay_click").p("gid", r4).p("showNum", r5 + ""));
    }

    public void partyGameLudoItemShow(String r4, int r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_list_one_roleplay_show").p("gid", r4).p("showNum", r5 + ""));
    }

    public void reportAggEnterShow(int r4, String r5) {
        report(event().p("function_id", "agg_enter_show").p("channel_class_type", "" + r4).p("module_id", r5));
    }

    public void reportBannerClick(String r4, String r5) {
        report(event().p("function_id", "room_banner_click").p("banner_id", r4).p("act_url", r5));
    }

    public void reportBannerShow(String r4, String r5) {
        report(event().p("function_id", "room_banner_show").p("banner_id", r4).p("act_url", r5));
    }

    public void reportChannelGuidanceClick(String r4, String r5, String r6) {
        i.O(event().p("function_id", "tab_guide_card_click").p("first_level_tab", r5).p("second_level_tab", r6).p("gid", r4));
    }

    public void reportChannelGuidanceShow(String r4, String r5, String r6) {
        i.O(event().p("function_id", "tab_guide_card_show").p("first_level_tab", r5).p("second_level_tab", r6).p("gid", r4));
    }

    public void reportChannelImGroupThemeTabClick(String r4) {
        i.O(event("20023799").p("function_id", "channel_im_group_theme_tab_click").p("theme_tab_id", r4));
    }

    public void reportChannelListRefresh(String r4, String r5) {
        i.O(event("20028823").p("function_id", "channel_refresh").p("first_level_tab", r4).p("second_level_tab", r5));
    }

    public void reportChannelListShow(long r4, int r6, long r7) {
        report(event().p("function_id", "chat_list_show").p("channel_class_tab_id", "" + r4).p("channel_class_type", "" + r6).p("remain_time", "" + r7).p("page_level_id", "1"));
    }

    public void reportChannelListTabClick(int r4) {
        report(event().p("function_id", "channel_list_class_but_click").p("channel_class_type", "" + r4));
        if (r4 != 1) goto L6;
        reportChannelShow();
        return;
    L6:
        if (r4 != 5) goto L10;
        reportLiveShow();
        return;
    }

    public void reportChannelPgMoreClick(String r4, String r5, String r6, String r7) {
        i.O(event("20028823").p("function_id", "channel_pg_more_click").p("module_id", r4).p("server_module_id", r5).p("first_level_tab", r6).p("second_level_tab", r7));
    }

    public void reportChannelPgShow(String r4, String r5, String r6) {
        com.yy.yylite.commonbase.hiido.a r7 = event("20028823").p("function_id", "channel_pg_show").p("first_level_tab", r4).p("second_level_tab", r5);
        if (TextUtils.isEmpty(r6) == false) goto L5;
        r6 = "";
    L5:
        i.O(r7.p("nation_code", r6));
    }

    public void reportChannelShow() {
        h.a.f(new ThirdTrackEvent(ThirdTrackEvent.j));
    }

    public void reportChannelTabClick(String r4, String r5, String r6) {
        com.yy.yylite.commonbase.hiido.a r7 = event("20028823").p("function_id", "channel_tab_click").p("first_level_tab", r4).p("second_level_tab", r5);
        if (TextUtils.isEmpty(r6) == false) goto L5;
        r6 = "";
    L5:
        i.O(r7.p("nation_code", r6));
    }

    public void reportClickNationIcon(String r4) {
        i.O(event("20028823").p("function_id", "nation_icon_click").p("nation_code", r4));
    }

    public void reportContentClick(a r5) {
        boolean r0 = !TextUtils.equals(r5.m(), "1");
        com.yy.yylite.commonbase.hiido.a r1 = event().p("function_id", "content_click").p("first_level_tab", r5.f()).p("second_level_tab", r5.v());
        if (r0 == false) goto L5;
        String r2 = "row_num_s";
    L6:
        com.yy.yylite.commonbase.hiido.a r3 = r1.p(r2, r5.u());
        if (r0 == false) goto L9;
        String r4 = "column_num_s";
    L10:
        i.O(r3.p(r4, r5.b()).p("module_type", r5.m()));
        return;
    L9:
        r4 = "column_num";
        goto L10
    L5:
        r2 = "row_num";
        goto L6
    }

    public void reportContentClickForTeamUpHall(String r4, j1 r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "content_click_rc").p("room_id", r4).p("row_num", r5.q()).p("column_num", r5.b()));
    }

    public void reportContentShowRoom(a r7) {
        if (r7 == null) goto L35;
        String r0 = urlEncoderContent(r7.toString());
        String r2 = "1";
        if (TextUtils.equals(r7.m(), "1") == false) goto L6;
    L8:
        boolean r1 = false;
    L9:
        com.yy.yylite.commonbase.hiido.a r3 = event().p("function_id", "room_content_show").p("content_show", r0).p("room_high", r7.i());
        if (r7.D() == false) goto L12;
        String r4 = String.valueOf(r7.c());
    L13:
        com.yy.yylite.commonbase.hiido.a r5 = r3.p("content_type_id", r4);
        if (r7.B() == false) goto L16;
        String r6 = "1";
    L17:
        com.yy.yylite.commonbase.hiido.a r8 = r5.p("guide_tag_id", r6).p("room_show_high", r7.j()).p("token", r7.z()).p("tab_id", r7.x()).p("server_module_id", r7.w()).p("first_level_tab", r7.f()).p("second_level_tab", r7.v()).p("icon_style", r7.h()).p("nation_code", r7.n()).p("gid", r7.g()).p("radio_model", r7.r()).p("live_type", r7.a()).p("turn_info", r7.d()).p("party_enter_source", r7.p()).p("empty_seat", String.valueOf(r7.e())).p("online_numbers", String.valueOf(r7.o()));
        if (r1 == false) goto L20;
        String r9 = "row_num_s";
    L21:
        com.yy.yylite.commonbase.hiido.a r10 = r8.p(r9, r7.u());
        if (r1 == false) goto L24;
        String r11 = "column_num_s";
    L25:
        com.yy.yylite.commonbase.hiido.a r12 = r10.p(r11, r7.b()).p("module_type", r7.m()).p("room_distribute_type", String.valueOf(r7.s())).p("num_id", String.valueOf(r7.q()));
        if (r7.A() == false) goto L28;
        String r13 = "1";
    L29:
        com.yy.yylite.commonbase.hiido.a r14 = r12.p("is_cool_start", r13);
        if (r7.M == true) goto L33;
        r2 = "0";
    L33:
        i.O(r14.p("if_screen", r2));
        m.o();
        return;
    L28:
        r13 = "0";
        goto L29
    L24:
        r11 = "column_num";
        goto L25
    L20:
        r9 = "row_num";
        goto L21
    L16:
        r6 = "2";
        goto L17
    L12:
        r4 = "";
        goto L13
    L6:
        if (r7.C() == true) goto L8;
        r1 = true;
        goto L9
    }

    public void reportContentShowTeamUpRoom(a r4) {
        if (r4 == null) goto L8;
        urlEncoderContent(r4.toString());
        if (TextUtils.equals(r4.m(), "1") == true) goto L6;
        r4.C();
    L6:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "content_show_rc").p("room_id", r4.t()).p("row_num", r4.u()).p("column_num", r4.b()));
        m.o();
        return;
    }

    public void reportDiscoverRecommendGroupClick(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_featured_card_click").p("room_id", r4));
    }

    public void reportDiscoverRecommendGroupJoin(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_featured_card_join_click").p("room_id", r4));
    }

    public void reportDiscoverRecommendGroupShow(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_featured_card_show").p("room_id", r4));
    }

    public void reportDiscoverRecommendMoreGroupClick() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "more_channels_button_click"));
    }

    public void reportDiscoverRecommendMoreGroupShow() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "more_channels_button_show"));
    }

    public void reportFollowRemindClick(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_model_click").p("relation_type", r4));
    }

    public void reportFollowRemindShow(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_model_show").p("relation_num", r4));
    }

    public void reportGangupRoomClick() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_gangup_lobby_gangup_play_click"));
    }

    public void reportGangupRoomShow(String r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r3).p("function_id", "party_gangup_lobby_gangup_module_show"));
    }

    public void reportGroupMoreClick(int r4, String r5) {
        i.O(event().p("function_id", "list_more_but_click").p("channel_class_type", "" + r4).p("module_id", r5));
    }

    public void reportKtvPageShow() {
        i.O(event().p("function_id", "ktv_sec_pg_show"));
    }

    public void reportLiveShow() {
        h.a.f(new ThirdTrackEvent(ThirdTrackEvent.k));
    }

    public void reportMlbbGangupClick(@Nullable a0 r5) {
        int r0 = 0;
        if (r5 != null) goto L5;
        int r1 = 0;
    L6:
        if (r5 == null) goto L9;
        r0 = r5.a() + 1;
    L9:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_chat_gather_card_click").p("row_id", String.valueOf(r1)).p("column_id", String.valueOf(r0)));
        return;
    L5:
        r1 = r5.c() + 1;
        goto L6
    }

    public void reportMlbbGangupShow(@Nullable a0 r5) {
        int r0 = 0;
        if (r5 != null) goto L5;
        int r1 = 0;
    L6:
        if (r5 == null) goto L9;
        r0 = r5.a() + 1;
    L9:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_chat_gather_card_show").p("row_id", String.valueOf(r1)).p("column_id", String.valueOf(r0)));
        return;
    L5:
        r1 = r5.c() + 1;
        goto L6
    }

    public void reportModuleClose(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "module_close_click").p("module_id", r4));
    }

    public void reportMoreListShow(String r4) {
        report(event().p("function_id", "chat_list_show").p("module_id", r4).p("page_level_id", "2"));
    }

    public void reportNationClick(String r4) {
        i.O(event("20028823").p("function_id", "channel_pg_nation_click").p("country_id", r4));
    }

    public void reportNationFilterClick(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "global_live_tab_but_click").p("global_live_tab_but_type", r4));
    }

    public void reportNationMoreCloseClick() {
        i.O(event("20028823").p("function_id", "channel_pg_nation_more_close"));
    }

    public void reportNationMoreOpenClick() {
        i.O(event("20028823").p("function_id", "channel_pg_nation_more_click"));
    }

    public void reportNearbyPageShow() {
        i.O(event().p("function_id", "nearby_people_sec_pg_show"));
    }

    public void reportOpearPageShow() {
        i.O(event().p("function_id", "revenue_sec_pg_show"));
    }

    public void reportPacketLabelClick(String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20032603");
        if (com.yy.base.env.l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        report(r0.p("mode_key", r1).p("function_id", "packet_label_click").p("room_id", r4));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public void reportPacketLabelShow(String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20032603");
        if (com.yy.base.env.l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        report(r0.p("mode_key", r1).p("function_id", "packet_label_show").p("room_id", r4));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public void reportPartyCardClick() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_user_model_click"));
    }

    public void reportPartyMasterModuleClick() {
        i.O(event("20028823").p("function_id", "talent_card_click"));
    }

    public void reportPartyMasterModuleShow() {
        i.O(event("20028823").p("function_id", "talent_card_show"));
    }

    public void reportPartyModuleCardModuleShow() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_user_model_show"));
    }

    public void reportPopBlankClick(String r4) {
        report(event().p("function_id", "report_pop_blank_click").p("room_id", r4).p("gid", getPluginId(r4)).p("user_role", String.valueOf(getUserRole(r4))));
    }

    public void reportQuickJoinFixentranceClick(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quick_join_fixentrance_click").p("gid", r4));
    }

    public void reportRankingListEnterClick() {
        i.O(event().p("function_id", "ranking_list_enter_click"));
    }

    public void reportRankingListEnterShow() {
        i.O(event().p("function_id", "ranking_list_enter_show"));
    }

    public void reportRecommendPacketLabelClick(String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20032603");
        if (com.yy.base.env.l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        report(r0.p("mode_key", r1).p("function_id", "packet_recommend_click").p("room_id", r4));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public void reportRecommendPacketLabelShow(String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20032603");
        if (com.yy.base.env.l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        report(r0.p("mode_key", r1).p("function_id", "packet_recommend_show").p("room_id", r4));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public void reportRoomCreateClick(String r4) {
        i.O(event("20028823").p("function_id", "room_create_click").p("first_level_tab", r4));
    }

    public void reportRoomListGuideOutsideClose() {
        reportRoomListGuideClose(2);
    }

    public void reportRoomListGuideShow() {
        i.O(event().p("function_id", "guide_fin_show"));
    }

    public void reportRoomListGuideTimeoutClose() {
        reportRoomListGuideClose(1);
    }

    public void reportRoomListTopbarDoubleClick(int r4) {
        i.O(event().p("function_id", "back_first_screen_click").p("num_id", String.valueOf(r4)));
    }

    public void reportRoomMoreListClick(String r4) {
        i.O(event().p("function_id", "list_more_but_click").p("module_id", r4));
    }

    public void reportSameCityModuleShow() {
        report(event().p("function_id", "city_channel_enter_show"));
    }

    public void reportShowTabNationList(String r4) {
        i.O(event("20028823").p("function_id", "nation_list_show").p("nation_code", r4));
    }

    public void reportVideoMatchClick(int r4) {
        i.O(event("20045525").p("function_id", "multiple_matchroom_click").p("matchroom_type", String.valueOf(r4)));
    }
}
