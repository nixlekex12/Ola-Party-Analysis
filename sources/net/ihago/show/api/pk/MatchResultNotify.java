package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchResultNotify extends AndroidMessage<MatchResultNotify, Builder> {
    public static final ProtoAdapter<MatchResultNotify> ADAPTER = null;
    public static final Parcelable.Creator<MatchResultNotify> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_OTHERCID = "";
    public static final Long DEFAULT_OTHERUID = null;
    public static final MatchStatus DEFAULT_STATUS = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _status_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String otherCID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long otherUID;

    @WireField(adapter = "net.ihago.show.api.pk.MatchStatus#ADAPTER", tag = 1)
    public final MatchStatus status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<MatchResultNotify, Builder> {
        private int _status_value;
        public String cid;
        public String otherCID;
        public long otherUID;
        public MatchStatus status;
        public long uid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchResultNotify build() {
            return new MatchResultNotify(this.status, this._status_value, Long.valueOf(this.uid), this.cid, Long.valueOf(this.otherUID), this.otherCID, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder otherCID(String r1) {
            this.otherCID = r1;
            return this;
        }

        public Builder otherUID(Long r3) {
            this.otherUID = r3.longValue();
            return this;
        }

        public Builder status(MatchStatus r2) {
            this.status = r2;
            if (r2 == MatchStatus.UNRECOGNIZED) goto L5;
            this._status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MatchResultNotify> r0 = ProtoAdapter.newMessageAdapter(MatchResultNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = MatchStatus.MatchStatus_None;
        DEFAULT_UID = 0L;
        DEFAULT_OTHERUID = 0L;
    }

    public MatchResultNotify(MatchStatus r9, int r10, Long r11, String r12, Long r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public MatchResultNotify(MatchStatus r2, int r3, Long r4, String r5, Long r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_STATUS.getValue();
        this.status = r2;
        this._status_value = r3;
        this.uid = r4;
        this.cid = r5;
        this.otherUID = r6;
        this.otherCID = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchResultNotify) == true) goto L8;
        return false;
    L8:
        MatchResultNotify r6 = (MatchResultNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.status, r6.status) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._status_value), Integer.valueOf(r6._status_value)) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.otherUID, r6.otherUID) == false) goto L23;
        if (Internal.equals(this.otherCID, r6.otherCID) == false) goto L23;
        return true;
    }

    public final int getStatusValue() {
        return this._status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        MatchStatus r2 = this.status;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._status_value) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.otherUID;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.otherCID;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.status = this.status;
        Builder.access$002(r0, this._status_value);
        r0.uid = this.uid.longValue();
        r0.cid = this.cid;
        r0.otherUID = this.otherUID.longValue();
        r0.otherCID = this.otherCID;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
