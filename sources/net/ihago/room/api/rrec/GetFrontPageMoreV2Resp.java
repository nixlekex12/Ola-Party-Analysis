package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import net.ihago.money.api.appconfigcenter.GetRoomBannersConfigRsp;
import net.ihago.money.api.charm.GetEnterRankInfoRes;
import net.ihago.room.srv.follow.PullNoticeChannelListRes;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFrontPageMoreV2Resp extends AndroidMessage<GetFrontPageMoreV2Resp, Builder> {
    public static final ProtoAdapter<GetFrontPageMoreV2Resp> ADAPTER = null;
    public static final Parcelable.Creator<GetFrontPageMoreV2Resp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.GetRoomBannersConfigRsp#ADAPTER", tag = 4)
    public final GetRoomBannersConfigRsp banner;

    @WireField(adapter = "net.ihago.room.api.rrec.FrontpageConfig#ADAPTER", tag = 2)
    public final FrontpageConfig config;

    @WireField(adapter = "net.ihago.room.srv.follow.PullNoticeChannelListRes#ADAPTER", tag = 3)
    public final PullNoticeChannelListRes follow;

    @WireField(adapter = "net.ihago.room.api.rrec.GetGangupRoomPanelRes#ADAPTER", tag = 9)
    public final GetGangupRoomPanelRes gang_up;

    @WireField(adapter = "net.ihago.room.api.rrec.GetKTVChannelPanelResp#ADAPTER", tag = 7)
    public final GetKTVChannelPanelResp ktv;

    @WireField(adapter = "net.ihago.room.api.rrec.GetNearbyChannelPanelResp#ADAPTER", tag = 5)
    public final GetNearbyChannelPanelResp nearby;

    @WireField(adapter = "net.ihago.room.api.rrec.GetOpChannelPanelResp#ADAPTER", tag = 6)
    public final GetOpChannelPanelResp operate;

    @WireField(adapter = "net.ihago.money.api.charm.GetEnterRankInfoRes#ADAPTER", tag = 8)
    public final GetEnterRankInfoRes rank;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFrontPageMoreV2Resp, Builder> {
        public GetRoomBannersConfigRsp banner;
        public FrontpageConfig config;
        public PullNoticeChannelListRes follow;
        public GetGangupRoomPanelRes gang_up;
        public GetKTVChannelPanelResp ktv;
        public GetNearbyChannelPanelResp nearby;
        public GetOpChannelPanelResp operate;
        public GetEnterRankInfoRes rank;
        public Result result;

        public Builder() {
        }

        public Builder banner(GetRoomBannersConfigRsp r1) {
            this.banner = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFrontPageMoreV2Resp build() {
            return new GetFrontPageMoreV2Resp(this.result, this.config, this.follow, this.banner, this.nearby, this.operate, this.ktv, this.rank, this.gang_up, super.buildUnknownFields());
        }

        public Builder config(FrontpageConfig r1) {
            this.config = r1;
            return this;
        }

        public Builder follow(PullNoticeChannelListRes r1) {
            this.follow = r1;
            return this;
        }

        public Builder gang_up(GetGangupRoomPanelRes r1) {
            this.gang_up = r1;
            return this;
        }

        public Builder ktv(GetKTVChannelPanelResp r1) {
            this.ktv = r1;
            return this;
        }

        public Builder nearby(GetNearbyChannelPanelResp r1) {
            this.nearby = r1;
            return this;
        }

        public Builder operate(GetOpChannelPanelResp r1) {
            this.operate = r1;
            return this;
        }

        public Builder rank(GetEnterRankInfoRes r1) {
            this.rank = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFrontPageMoreV2Resp> r0 = ProtoAdapter.newMessageAdapter(GetFrontPageMoreV2Resp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFrontPageMoreV2Resp(Result r12, FrontpageConfig r13, PullNoticeChannelListRes r14, GetRoomBannersConfigRsp r15, GetNearbyChannelPanelResp r16, GetOpChannelPanelResp r17, GetKTVChannelPanelResp r18, GetEnterRankInfoRes r19, GetGangupRoomPanelRes r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GetFrontPageMoreV2Resp(Result r2, FrontpageConfig r3, PullNoticeChannelListRes r4, GetRoomBannersConfigRsp r5, GetNearbyChannelPanelResp r6, GetOpChannelPanelResp r7, GetKTVChannelPanelResp r8, GetEnterRankInfoRes r9, GetGangupRoomPanelRes r10, ByteString r11) {
        super(ADAPTER, r11);
        this.result = r2;
        this.config = r3;
        this.follow = r4;
        this.banner = r5;
        this.nearby = r6;
        this.operate = r7;
        this.ktv = r8;
        this.rank = r9;
        this.gang_up = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFrontPageMoreV2Resp) == true) goto L8;
        return false;
    L8:
        GetFrontPageMoreV2Resp r6 = (GetFrontPageMoreV2Resp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L29;
        if (Internal.equals(this.config, r6.config) == false) goto L29;
        if (Internal.equals(this.follow, r6.follow) == false) goto L29;
        if (Internal.equals(this.banner, r6.banner) == false) goto L29;
        if (Internal.equals(this.nearby, r6.nearby) == false) goto L29;
        if (Internal.equals(this.operate, r6.operate) == false) goto L29;
        if (Internal.equals(this.ktv, r6.ktv) == false) goto L29;
        if (Internal.equals(this.rank, r6.rank) == false) goto L29;
        if (Internal.equals(this.gang_up, r6.gang_up) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        FrontpageConfig r6 = this.config;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        PullNoticeChannelListRes r9 = this.follow;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GetRoomBannersConfigRsp r12 = this.banner;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GetNearbyChannelPanelResp r15 = this.nearby;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        GetOpChannelPanelResp r18 = this.operate;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        GetKTVChannelPanelResp r21 = this.ktv;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        GetEnterRankInfoRes r24 = this.rank;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        GetGangupRoomPanelRes r27 = this.gang_up;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.config = this.config;
        r0.follow = this.follow;
        r0.banner = this.banner;
        r0.nearby = this.nearby;
        r0.operate = this.operate;
        r0.ktv = this.ktv;
        r0.rank = this.rank;
        r0.gang_up = this.gang_up;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
