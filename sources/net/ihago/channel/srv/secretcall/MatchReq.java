package net.ihago.channel.srv.secretcall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchReq extends AndroidMessage<MatchReq, Builder> {
    public static final ProtoAdapter<MatchReq> ADAPTER = null;
    public static final Parcelable.Creator<MatchReq> CREATOR = null;
    public static final Integer DEFAULT_MATCH_SEX = null;
    public static final String DEFAULT_SEQ_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer match_sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String seq_id;

    public static final class Builder extends Message.Builder<MatchReq, Builder> {
        public int match_sex;
        public String seq_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchReq build() {
            return new MatchReq(Integer.valueOf(this.match_sex), this.seq_id, super.buildUnknownFields());
        }

        public Builder match_sex(Integer r1) {
            this.match_sex = r1.intValue();
            return this;
        }

        public Builder seq_id(String r1) {
            this.seq_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MatchReq> r0 = ProtoAdapter.newMessageAdapter(MatchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MATCH_SEX = 0;
    }

    public MatchReq(Integer r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MatchReq(Integer r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.match_sex = r2;
        this.seq_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchReq) == true) goto L8;
        return false;
    L8:
        MatchReq r6 = (MatchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.match_sex, r6.match_sex) == false) goto L15;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.match_sex;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.seq_id;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.match_sex = this.match_sex.intValue();
        r0.seq_id = this.seq_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
