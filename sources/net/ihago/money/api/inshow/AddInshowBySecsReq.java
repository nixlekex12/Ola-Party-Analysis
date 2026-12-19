package net.ihago.money.api.inshow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AddInshowBySecsReq extends AndroidMessage<AddInshowBySecsReq, Builder> {
    public static final ProtoAdapter<AddInshowBySecsReq> ADAPTER = null;
    public static final Parcelable.Creator<AddInshowBySecsReq> CREATOR = null;
    public static final Integer DEFAULT_INSHOW_ID = null;
    public static final Integer DEFAULT_SECS = null;
    public static final String DEFAULT_SEQ = "";
    public static final String DEFAULT_SOURCE = "";
    public static final String DEFAULT_TOKEN = "";
    public static final Boolean DEFAULT_TO_WEAR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer inshow_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer secs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String seq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean to_wear;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<AddInshowBySecsReq, Builder> {
        public int inshow_id;
        public int secs;
        public String seq;
        public String source;
        public boolean to_wear;
        public String token;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddInshowBySecsReq build() {
            return new AddInshowBySecsReq(Long.valueOf(this.uid), Integer.valueOf(this.inshow_id), this.token, Boolean.valueOf(this.to_wear), Integer.valueOf(this.secs), this.seq, this.source, super.buildUnknownFields());
        }

        public Builder inshow_id(Integer r1) {
            this.inshow_id = r1.intValue();
            return this;
        }

        public Builder secs(Integer r1) {
            this.secs = r1.intValue();
            return this;
        }

        public Builder seq(String r1) {
            this.seq = r1;
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder to_wear(Boolean r1) {
            this.to_wear = r1.booleanValue();
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AddInshowBySecsReq> r0 = ProtoAdapter.newMessageAdapter(AddInshowBySecsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_INSHOW_ID = 0;
        DEFAULT_TO_WEAR = Boolean.FALSE;
        DEFAULT_SECS = 0;
    }

    public AddInshowBySecsReq(Long r10, Integer r11, String r12, Boolean r13, Integer r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public AddInshowBySecsReq(Long r2, Integer r3, String r4, Boolean r5, Integer r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.uid = r2;
        this.inshow_id = r3;
        this.token = r4;
        this.to_wear = r5;
        this.secs = r6;
        this.seq = r7;
        this.source = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddInshowBySecsReq) == true) goto L8;
        return false;
    L8:
        AddInshowBySecsReq r6 = (AddInshowBySecsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.inshow_id, r6.inshow_id) == false) goto L25;
        if (Internal.equals(this.token, r6.token) == false) goto L25;
        if (Internal.equals(this.to_wear, r6.to_wear) == false) goto L25;
        if (Internal.equals(this.secs, r6.secs) == false) goto L25;
        if (Internal.equals(this.seq, r6.seq) == false) goto L25;
        if (Internal.equals(this.source, r6.source) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.inshow_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.token;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.to_wear;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.secs;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.seq;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.source;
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
        r0.uid = this.uid.longValue();
        r0.inshow_id = this.inshow_id.intValue();
        r0.token = this.token;
        r0.to_wear = this.to_wear.booleanValue();
        r0.secs = this.secs.intValue();
        r0.seq = this.seq;
        r0.source = this.source;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
