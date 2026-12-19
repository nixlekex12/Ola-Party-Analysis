package net.ihago.ymicro.api.interactivegamematch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportGameStateReq extends AndroidMessage<ReportGameStateReq, Builder> {
    public static final ProtoAdapter<ReportGameStateReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportGameStateReq> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final Integer DEFAULT_MATCH_TYPE = null;
    public static final String DEFAULT_OPPOSITE_CID = "";
    public static final Long DEFAULT_OPPOSITE_UID = null;
    public static final Long DEFAULT_RED_TEAM_UID = null;
    public static final String DEFAULT_SELF_CID = "";
    public static final Integer DEFAULT_STATE = null;
    public static final Integer DEFAULT_WINNER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer match_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String opposite_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long opposite_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long red_team_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String self_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer state;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer winner;

    public static final class Builder extends Message.Builder<ReportGameStateReq, Builder> {
        public String gid;
        public int match_type;
        public String opposite_cid;
        public long opposite_uid;
        public long red_team_uid;
        public String self_cid;
        public int state;
        public int winner;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportGameStateReq build() {
            return new ReportGameStateReq(Integer.valueOf(this.state), this.gid, this.self_cid, Long.valueOf(this.opposite_uid), this.opposite_cid, Integer.valueOf(this.match_type), Long.valueOf(this.red_team_uid), Integer.valueOf(this.winner), super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder match_type(Integer r1) {
            this.match_type = r1.intValue();
            return this;
        }

        public Builder opposite_cid(String r1) {
            this.opposite_cid = r1;
            return this;
        }

        public Builder opposite_uid(Long r3) {
            this.opposite_uid = r3.longValue();
            return this;
        }

        public Builder red_team_uid(Long r3) {
            this.red_team_uid = r3.longValue();
            return this;
        }

        public Builder self_cid(String r1) {
            this.self_cid = r1;
            return this;
        }

        public Builder state(Integer r1) {
            this.state = r1.intValue();
            return this;
        }

        public Builder winner(Integer r1) {
            this.winner = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ReportGameStateReq> r0 = ProtoAdapter.newMessageAdapter(ReportGameStateReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATE = 0;
        DEFAULT_OPPOSITE_UID = 0L;
        DEFAULT_MATCH_TYPE = 0;
        DEFAULT_RED_TEAM_UID = 0L;
        DEFAULT_WINNER = 0;
    }

    public ReportGameStateReq(Integer r11, String r12, String r13, Long r14, String r15, Integer r16, Long r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public ReportGameStateReq(Integer r2, String r3, String r4, Long r5, String r6, Integer r7, Long r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this.state = r2;
        this.gid = r3;
        this.self_cid = r4;
        this.opposite_uid = r5;
        this.opposite_cid = r6;
        this.match_type = r7;
        this.red_team_uid = r8;
        this.winner = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportGameStateReq) == true) goto L8;
        return false;
    L8:
        ReportGameStateReq r6 = (ReportGameStateReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.state, r6.state) == false) goto L27;
        if (Internal.equals(this.gid, r6.gid) == false) goto L27;
        if (Internal.equals(this.self_cid, r6.self_cid) == false) goto L27;
        if (Internal.equals(this.opposite_uid, r6.opposite_uid) == false) goto L27;
        if (Internal.equals(this.opposite_cid, r6.opposite_cid) == false) goto L27;
        if (Internal.equals(this.match_type, r6.match_type) == false) goto L27;
        if (Internal.equals(this.red_team_uid, r6.red_team_uid) == false) goto L27;
        if (Internal.equals(this.winner, r6.winner) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.state;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.gid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.self_cid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.opposite_uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.opposite_cid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.match_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.red_team_uid;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.winner;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.state = this.state.intValue();
        r0.gid = this.gid;
        r0.self_cid = this.self_cid;
        r0.opposite_uid = this.opposite_uid.longValue();
        r0.opposite_cid = this.opposite_cid;
        r0.match_type = this.match_type.intValue();
        r0.red_team_uid = this.red_team_uid.longValue();
        r0.winner = this.winner.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
