package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.appconfigcenter.GetRoomBannersConfigReq;
import net.ihago.money.api.charm.GetEnterRankInfoReq;
import net.ihago.room.srv.follow.PullNoticeListReq;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFrontPageMoreReq extends AndroidMessage<GetFrontPageMoreReq, Builder> {
    public static final ProtoAdapter<GetFrontPageMoreReq> ADAPTER = null;
    public static final Parcelable.Creator<GetFrontPageMoreReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.GetRoomBannersConfigReq#ADAPTER", tag = 2)
    public final GetRoomBannersConfigReq banner;

    @WireField(adapter = "net.ihago.room.srv.follow.PullNoticeListReq#ADAPTER", tag = 1)
    public final PullNoticeListReq follow;

    @WireField(adapter = "net.ihago.room.api.rrec.GetGangupRoomPanelReq#ADAPTER", tag = 7)
    public final GetGangupRoomPanelReq gang_up;

    @WireField(adapter = "net.ihago.room.api.rrec.GetKTVRoomPanelReq#ADAPTER", tag = 5)
    public final GetKTVRoomPanelReq ktv;

    @WireField(adapter = "net.ihago.room.api.rrec.GetNearbyRoomPanelReq#ADAPTER", tag = 3)
    public final GetNearbyRoomPanelReq nearby;

    @WireField(adapter = "net.ihago.room.api.rrec.GetOpRoomPanelReq#ADAPTER", tag = 4)
    public final GetOpRoomPanelReq operate;

    @WireField(adapter = "net.ihago.money.api.charm.GetEnterRankInfoReq#ADAPTER", tag = 6)
    public final GetEnterRankInfoReq rank;

    public static final class Builder extends Message.Builder<GetFrontPageMoreReq, Builder> {
        public GetRoomBannersConfigReq banner;
        public PullNoticeListReq follow;
        public GetGangupRoomPanelReq gang_up;
        public GetKTVRoomPanelReq ktv;
        public GetNearbyRoomPanelReq nearby;
        public GetOpRoomPanelReq operate;
        public GetEnterRankInfoReq rank;

        public Builder() {
        }

        public Builder banner(GetRoomBannersConfigReq r1) {
            this.banner = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFrontPageMoreReq build() {
            return new GetFrontPageMoreReq(this.follow, this.banner, this.nearby, this.operate, this.ktv, this.rank, this.gang_up, super.buildUnknownFields());
        }

        public Builder follow(PullNoticeListReq r1) {
            this.follow = r1;
            return this;
        }

        public Builder gang_up(GetGangupRoomPanelReq r1) {
            this.gang_up = r1;
            return this;
        }

        public Builder ktv(GetKTVRoomPanelReq r1) {
            this.ktv = r1;
            return this;
        }

        public Builder nearby(GetNearbyRoomPanelReq r1) {
            this.nearby = r1;
            return this;
        }

        public Builder operate(GetOpRoomPanelReq r1) {
            this.operate = r1;
            return this;
        }

        public Builder rank(GetEnterRankInfoReq r1) {
            this.rank = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFrontPageMoreReq> r0 = ProtoAdapter.newMessageAdapter(GetFrontPageMoreReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFrontPageMoreReq(PullNoticeListReq r10, GetRoomBannersConfigReq r11, GetNearbyRoomPanelReq r12, GetOpRoomPanelReq r13, GetKTVRoomPanelReq r14, GetEnterRankInfoReq r15, GetGangupRoomPanelReq r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetFrontPageMoreReq(PullNoticeListReq r2, GetRoomBannersConfigReq r3, GetNearbyRoomPanelReq r4, GetOpRoomPanelReq r5, GetKTVRoomPanelReq r6, GetEnterRankInfoReq r7, GetGangupRoomPanelReq r8, ByteString r9) {
        super(ADAPTER, r9);
        this.follow = r2;
        this.banner = r3;
        this.nearby = r4;
        this.operate = r5;
        this.ktv = r6;
        this.rank = r7;
        this.gang_up = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFrontPageMoreReq) == true) goto L8;
        return false;
    L8:
        GetFrontPageMoreReq r6 = (GetFrontPageMoreReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.follow, r6.follow) == false) goto L25;
        if (Internal.equals(this.banner, r6.banner) == false) goto L25;
        if (Internal.equals(this.nearby, r6.nearby) == false) goto L25;
        if (Internal.equals(this.operate, r6.operate) == false) goto L25;
        if (Internal.equals(this.ktv, r6.ktv) == false) goto L25;
        if (Internal.equals(this.rank, r6.rank) == false) goto L25;
        if (Internal.equals(this.gang_up, r6.gang_up) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        PullNoticeListReq r2 = this.follow;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        GetRoomBannersConfigReq r6 = this.banner;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GetNearbyRoomPanelReq r9 = this.nearby;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GetOpRoomPanelReq r12 = this.operate;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GetKTVRoomPanelReq r15 = this.ktv;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        GetEnterRankInfoReq r18 = this.rank;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        GetGangupRoomPanelReq r21 = this.gang_up;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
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
