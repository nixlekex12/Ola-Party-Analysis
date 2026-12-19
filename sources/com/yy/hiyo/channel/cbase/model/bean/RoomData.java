package com.yy.hiyo.channel.cbase.model.bean;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.MediaData;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class RoomData {
    private EnterParam mEnterParam;
    private com.yy.hiyo.channel.cbase.model.bean.a mLockInfo;
    private MediaData mMediaData;

    @NonNull
    private ChannelPluginData mRoomGameInfo;
    private RoomInfo mRoomInfo;
    private SeatData mSeatData;
    private String topGroupId;

    static /* synthetic */ class a {
    }

    public static final class b {
        private RoomInfo a;
        private SeatData b;
        private ChannelPluginData c;
        private com.yy.hiyo.channel.cbase.model.bean.a d;
        private EnterParam e;
        private MediaData f;
        private String g;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ String a(b r0) {
            return r0.g;
        }

        static /* synthetic */ RoomInfo b(b r0) {
            return r0.a;
        }

        static /* synthetic */ SeatData c(b r0) {
            return r0.b;
        }

        static /* synthetic */ ChannelPluginData d(b r0) {
            return r0.c;
        }

        static /* synthetic */ com.yy.hiyo.channel.cbase.model.bean.a e(b r0) {
            return r0.d;
        }

        static /* synthetic */ EnterParam f(b r0) {
            return r0.e;
        }

        static /* synthetic */ MediaData g(b r0) {
            return r0.f;
        }

        public RoomData h() {
            return new RoomData(this, null);
        }

        public b i(EnterParam r1) {
            this.e = r1;
            return this;
        }

        public b j(com.yy.hiyo.channel.cbase.model.bean.a r1) {
            this.d = r1;
            return this;
        }

        public b k(MediaData r1) {
            this.f = r1;
            return this;
        }

        public b l(ChannelPluginData r1) {
            this.c = r1;
            return this;
        }

        public b m(RoomInfo r1) {
            this.a = r1;
            return this;
        }

        public b n(SeatData r1) {
            this.b = r1;
            return this;
        }

        public b o(String r1) {
            this.g = r1;
            return this;
        }
    }

    public RoomData() {
        this.mRoomGameInfo = new ChannelPluginData(10, "chat");
    }

    private RoomData(b r4) {
        this.mRoomGameInfo = new ChannelPluginData(10, "chat");
        setTopGroupId(b.a(r4));
        this.mRoomInfo = b.b(r4);
        this.mSeatData = b.c(r4);
        this.mRoomGameInfo = b.d(r4);
        this.mLockInfo = b.e(r4);
        this.mEnterParam = b.f(r4);
        this.mMediaData = b.g(r4);
    }

    /* synthetic */ RoomData(b r1, a r2) {
        this(r1);
    }

    public static b newBuilder() {
        return new b(null);
    }

    public EnterParam getEnterParam() {
        return this.mEnterParam;
    }

    @NonNull
    public ChannelPluginData getGameInfo() {
        return this.mRoomGameInfo;
    }

    public long getPlayManagerUid() {
        if (r.f(this.mSeatData.getSeatUidsList()) == false) goto L6;
        return 0;
    L6:
        return this.mSeatData.getSeatUidsList().get(0).longValue();
    }

    public ChannelPluginData getRoomGame() {
        return getGameInfo();
    }

    public String getRoomId() {
        return getRoomInfo().getId();
    }

    public RoomInfo getRoomInfo() {
        return this.mRoomInfo;
    }

    public SeatData getSeatData() {
        return this.mSeatData;
    }

    public boolean isInAssistGame() {
        String r0 = this.mRoomGameInfo.getPluginId();
        GameInfo r1 = ((i) ServiceManagerProxy.d().U(i.class)).getGameInfoByGid(r0);
        if (this.mRoomGameInfo.getMode() != 300) goto L8;
        if (r1 == null) goto L8;
        if (r1.isRoomAssistGame() == false) goto L8;
        return true;
    L8:
        return false;
    }

    public boolean isInBocaiGame() {
        String r0 = this.mRoomGameInfo.getPluginId();
        GameInfo r1 = ((i) ServiceManagerProxy.d().U(i.class)).getGameInfoByGid(r0);
        if (this.mRoomGameInfo.getMode() != 102) goto L8;
        if (r1 == null) goto L8;
        if (r1.isRoomBocaiGame() == false) goto L8;
        return true;
    L8:
        return false;
    }

    public boolean isInChessGame() {
        String r0 = this.mRoomGameInfo.getPluginId();
        GameInfo r1 = ((i) ServiceManagerProxy.d().U(i.class)).getGameInfoByGid(r0);
        if (r1 != null) goto L5;
    L7:
        return false;
    L5:
        if (r1.isRoomCheesGame() == false) goto L7;
        return true;
    }

    public boolean isInInteractiveGame() {
        if (this.mRoomGameInfo.mode != 103) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isKTVPlayManager(long r2) {
        if (this.mRoomInfo.isOwnerOrMaster(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (this.mRoomInfo.isAnchor(r2) == true) goto L8;
        return false;
    }

    public boolean isPlayManager(long r2) {
        if (this.mRoomInfo.isOwnerOrMaster(r2) == true) goto L7;
        if (this.mRoomInfo.isAnchor(r2) == true) goto L7;
    L9:
        return false;
    L7:
        if (this.mSeatData.isInFirstSeat(r2) == false) goto L9;
        return true;
    }

    public void setEnterParam(EnterParam r1) {
        this.mEnterParam = r1;
    }

    public void setRoomId(String r2) {
        if (getRoomInfo() == null) goto L6;
        getRoomInfo().setId(r2);
        return;
    }

    public void setTopGroupId(String r1) {
        this.topGroupId = r1;
    }

    public String toString() {
        return "RoomData{mRoomInfo=" + this.mRoomInfo + ", mSeatData=" + this.mSeatData + ", mRoomGameInfo=" + this.mRoomGameInfo + ", mLockInfo=" + this.mLockInfo + ", mEnterParam=" + this.mEnterParam + ", mMediaData=" + this.mMediaData + ", topGroupId=" + this.topGroupId + '}';
    }
}
