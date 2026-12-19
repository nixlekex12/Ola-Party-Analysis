package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
public class RoomListQucikJoinConfig extends a {
    private RoomListQuickJoinData a;

    @DontProguardClass
    public static class ChatRoomItem {
        String iconUrl;
        int isShow;
        String title;

        public ChatRoomItem() {
        }

        public String getIconUrl() {
            return this.iconUrl;
        }

        public int getIsShow() {
            return this.isShow;
        }

        public String getTitle() {
            return this.title;
        }

        public void setIconUrl(String r1) {
            this.iconUrl = r1;
        }

        public void setIsShow(int r1) {
            this.isShow = r1;
        }

        public void setTitle(String r1) {
            this.title = r1;
        }
    }

    @DontProguardClass
    public static class RoomListQuickJoinData {
        private ChatRoomItem chatRoomItem;
        private int isShowQuickJoin;
        private String quickJoin;
        private int quickJoinPoint;

        public RoomListQuickJoinData() {
        }

        public ChatRoomItem getChatRoomItem() {
            return this.chatRoomItem;
        }

        public int getIsShowQuickJoin() {
            return this.isShowQuickJoin;
        }

        public String getQuickJoin() {
            return this.quickJoin;
        }

        public int getQuickJoinPoint() {
            return this.quickJoinPoint;
        }

        public void setChatRoomItem(ChatRoomItem r1) {
            this.chatRoomItem = r1;
        }

        public void setIsShowQuickJoin(int r1) {
            this.isShowQuickJoin = r1;
        }

        public void setQuickJoin(String r1) {
            this.quickJoin = r1;
        }

        public void setQuickJoinPoint(int r1) {
            this.quickJoinPoint = r1;
        }
    }

    public RoomListQucikJoinConfig() {
    }

    public RoomListQuickJoinData a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.ROOM_LIST_QUICK_JOIN;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r3) {
        com.yy.base.logger.m.o();
        this.a = (RoomListQuickJoinData) com.yy.base.utils.json.a.j(r3, RoomListQuickJoinData.class);     // Catch: Throwable -> L5
        return;
    L5:
        com.yy.base.logger.m.l("VoiceRoomTagConfigData", "parseConfig %s", new Object[]{r3});
    }
}
