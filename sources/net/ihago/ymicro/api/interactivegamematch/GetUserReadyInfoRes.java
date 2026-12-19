package net.ihago.ymicro.api.interactivegamematch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserReadyInfoRes extends AndroidMessage<GetUserReadyInfoRes, Builder> {
    public static final ProtoAdapter<GetUserReadyInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserReadyInfoRes> CREATOR = null;
    public static final Integer DEFAULT_MATCH_TYPE = null;
    public static final String DEFAULT_OPPOSITE_CID = "";
    public static final Long DEFAULT_OPPOSITE_UID = null;
    public static final Long DEFAULT_RED_TEAM_UID = null;
    public static final String DEFAULT_SELF_CID = "";
    public static final Integer DEFAULT_STATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer match_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String opposite_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long opposite_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long red_team_uid;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String self_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer state;

    public static final class Builder extends Message.Builder<GetUserReadyInfoRes, Builder> {
        public int match_type;
        public String opposite_cid;
        public long opposite_uid;
        public long red_team_uid;
        public Result result;
        public String self_cid;
        public int state;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserReadyInfoRes build() {
            return new GetUserReadyInfoRes(this.result, Integer.valueOf(this.state), this.self_cid, Long.valueOf(this.opposite_uid), this.opposite_cid, Integer.valueOf(this.match_type), Long.valueOf(this.red_team_uid), super.buildUnknownFields());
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

        public Builder result(Result r1) {
            this.result = r1;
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
    }

    static {
        ProtoAdapter<GetUserReadyInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetUserReadyInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATE = 0;
        DEFAULT_OPPOSITE_UID = 0L;
        DEFAULT_MATCH_TYPE = 0;
        DEFAULT_RED_TEAM_UID = 0L;
    }

    public GetUserReadyInfoRes(Result r10, Integer r11, String r12, Long r13, String r14, Integer r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetUserReadyInfoRes(Result r2, Integer r3, String r4, Long r5, String r6, Integer r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.state = r3;
        this.self_cid = r4;
        this.opposite_uid = r5;
        this.opposite_cid = r6;
        this.match_type = r7;
        this.red_team_uid = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserReadyInfoRes) == true) goto L8;
        return false;
    L8:
        GetUserReadyInfoRes r6 = (GetUserReadyInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.state, r6.state) == false) goto L25;
        if (Internal.equals(this.self_cid, r6.self_cid) == false) goto L25;
        if (Internal.equals(this.opposite_uid, r6.opposite_uid) == false) goto L25;
        if (Internal.equals(this.opposite_cid, r6.opposite_cid) == false) goto L25;
        if (Internal.equals(this.match_type, r6.match_type) == false) goto L25;
        if (Internal.equals(this.red_team_uid, r6.red_team_uid) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.state;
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
        r0.result = this.result;
        r0.state = this.state.intValue();
        r0.self_cid = this.self_cid;
        r0.opposite_uid = this.opposite_uid.longValue();
        r0.opposite_cid = this.opposite_cid;
        r0.match_type = this.match_type.intValue();
        r0.red_team_uid = this.red_team_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
