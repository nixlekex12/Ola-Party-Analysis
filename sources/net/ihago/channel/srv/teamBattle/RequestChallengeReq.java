package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RequestChallengeReq extends AndroidMessage<RequestChallengeReq, Builder> {
    public static final ProtoAdapter<RequestChallengeReq> ADAPTER = null;
    public static final Parcelable.Creator<RequestChallengeReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_DEFERUID = null;
    public static final String DEFAULT_TEAMID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long deferUID;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.GameVerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<GameVerInfo> gameVerInfos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String teamID;

    public static final class Builder extends Message.Builder<RequestChallengeReq, Builder> {
        public String cID;
        public long deferUID;
        public List<GameVerInfo> gameVerInfos;
        public String teamID;

        public Builder() {
            this.gameVerInfos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RequestChallengeReq build() {
            return new RequestChallengeReq(this.teamID, this.gameVerInfos, this.cID, Long.valueOf(this.deferUID), super.buildUnknownFields());
        }

        public Builder cID(String r1) {
            this.cID = r1;
            return this;
        }

        public Builder deferUID(Long r3) {
            this.deferUID = r3.longValue();
            return this;
        }

        public Builder gameVerInfos(List<GameVerInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.gameVerInfos = r1;
            return this;
        }

        public Builder teamID(String r1) {
            this.teamID = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RequestChallengeReq> r0 = ProtoAdapter.newMessageAdapter(RequestChallengeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DEFERUID = 0L;
    }

    public RequestChallengeReq(String r7, List<GameVerInfo> r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public RequestChallengeReq(String r2, List<GameVerInfo> r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.teamID = r2;
        this.gameVerInfos = Internal.immutableCopyOf("gameVerInfos", r3);
        this.cID = r4;
        this.deferUID = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RequestChallengeReq) == true) goto L8;
        return false;
    L8:
        RequestChallengeReq r6 = (RequestChallengeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.teamID, r6.teamID) == false) goto L19;
        if (this.gameVerInfos.equals(r6.gameVerInfos) == false) goto L19;
        if (Internal.equals(this.cID, r6.cID) == false) goto L19;
        if (Internal.equals(this.deferUID, r6.deferUID) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.teamID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.gameVerInfos.hashCode()) * 37;
        String r6 = this.cID;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.deferUID;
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
        r0.teamID = this.teamID;
        r0.gameVerInfos = Internal.copyOf(this.gameVerInfos);
        r0.cID = this.cID;
        r0.deferUID = this.deferUID.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
