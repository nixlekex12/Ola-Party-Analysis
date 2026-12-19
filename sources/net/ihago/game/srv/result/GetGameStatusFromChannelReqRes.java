package net.ihago.game.srv.result;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameStatusFromChannelReqRes extends AndroidMessage<GetGameStatusFromChannelReqRes, Builder> {
    public static final ProtoAdapter<GetGameStatusFromChannelReqRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGameStatusFromChannelReqRes> CREATOR = null;
    public static final Long DEFAULT_GAMEINNERSTATUS = null;
    public static final Boolean DEFAULT_ISPAID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long gameInnerStatus;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean isPaid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> players;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGameStatusFromChannelReqRes, Builder> {
        public long gameInnerStatus;
        public boolean isPaid;
        public List<Long> players;
        public Result result;

        public Builder() {
            this.players = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameStatusFromChannelReqRes build() {
            return new GetGameStatusFromChannelReqRes(this.result, Long.valueOf(this.gameInnerStatus), this.players, Boolean.valueOf(this.isPaid), super.buildUnknownFields());
        }

        public Builder gameInnerStatus(Long r3) {
            this.gameInnerStatus = r3.longValue();
            return this;
        }

        public Builder isPaid(Boolean r1) {
            this.isPaid = r1.booleanValue();
            return this;
        }

        public Builder players(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.players = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameStatusFromChannelReqRes> r0 = ProtoAdapter.newMessageAdapter(GetGameStatusFromChannelReqRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAMEINNERSTATUS = 0L;
        DEFAULT_ISPAID = Boolean.FALSE;
    }

    public GetGameStatusFromChannelReqRes(Result r7, Long r8, List<Long> r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetGameStatusFromChannelReqRes(Result r2, Long r3, List<Long> r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.gameInnerStatus = r3;
        this.players = Internal.immutableCopyOf("players", r4);
        this.isPaid = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameStatusFromChannelReqRes) == true) goto L8;
        return false;
    L8:
        GetGameStatusFromChannelReqRes r6 = (GetGameStatusFromChannelReqRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.gameInnerStatus, r6.gameInnerStatus) == false) goto L19;
        if (this.players.equals(r6.players) == false) goto L19;
        if (Internal.equals(this.isPaid, r6.isPaid) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.gameInnerStatus;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.players.hashCode()) * 37;
        Boolean r9 = this.isPaid;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.gameInnerStatus = this.gameInnerStatus.longValue();
        r0.players = Internal.copyOf(this.players);
        r0.isPaid = this.isPaid.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
