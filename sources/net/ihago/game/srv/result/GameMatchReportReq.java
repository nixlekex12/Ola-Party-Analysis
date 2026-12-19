package net.ihago.game.srv.result;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameMatchReportReq extends AndroidMessage<GameMatchReportReq, Builder> {
    public static final ProtoAdapter<GameMatchReportReq> ADAPTER = null;
    public static final Parcelable.Creator<GameMatchReportReq> CREATOR = null;
    public static final String DEFAULT_GAMEID = "";
    public static final Long DEFAULT_OPPOSITEUID = null;
    public static final String DEFAULT_ROOMID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String gameId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long oppositeUid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String roomId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<GameMatchReportReq, Builder> {
        public String gameId;
        public long oppositeUid;
        public String roomId;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameMatchReportReq build() {
            return new GameMatchReportReq(this.uids, this.roomId, Long.valueOf(this.oppositeUid), this.gameId, super.buildUnknownFields());
        }

        public Builder gameId(String r1) {
            this.gameId = r1;
            return this;
        }

        public Builder oppositeUid(Long r3) {
            this.oppositeUid = r3.longValue();
            return this;
        }

        public Builder roomId(String r1) {
            this.roomId = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameMatchReportReq> r0 = ProtoAdapter.newMessageAdapter(GameMatchReportReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPPOSITEUID = 0L;
    }

    public GameMatchReportReq(List<Long> r7, String r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GameMatchReportReq(List<Long> r2, String r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.roomId = r3;
        this.oppositeUid = r4;
        this.gameId = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameMatchReportReq) == true) goto L8;
        return false;
    L8:
        GameMatchReportReq r6 = (GameMatchReportReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L19;
        if (Internal.equals(this.roomId, r6.roomId) == false) goto L19;
        if (Internal.equals(this.oppositeUid, r6.oppositeUid) == false) goto L19;
        if (Internal.equals(this.gameId, r6.gameId) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        String r2 = this.roomId;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.oppositeUid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.gameId;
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
        r0.uids = Internal.copyOf(this.uids);
        r0.roomId = this.roomId;
        r0.oppositeUid = this.oppositeUid.longValue();
        r0.gameId = this.gameId;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
