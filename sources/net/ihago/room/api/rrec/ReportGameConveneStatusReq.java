package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportGameConveneStatusReq extends AndroidMessage<ReportGameConveneStatusReq, Builder> {
    public static final ProtoAdapter<ReportGameConveneStatusReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportGameConveneStatusReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Integer DEFAULT_GAME_CONVENE_STATUS = null;
    public static final String DEFAULT_GAME_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer game_convene_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    public static final class Builder extends Message.Builder<ReportGameConveneStatusReq, Builder> {
        public String cid;
        public int game_convene_status;
        public String game_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportGameConveneStatusReq build() {
            return new ReportGameConveneStatusReq(this.game_id, this.cid, Integer.valueOf(this.game_convene_status), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder game_convene_status(Integer r1) {
            this.game_convene_status = r1.intValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReportGameConveneStatusReq> r0 = ProtoAdapter.newMessageAdapter(ReportGameConveneStatusReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAME_CONVENE_STATUS = 0;
    }

    public ReportGameConveneStatusReq(String r2, String r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ReportGameConveneStatusReq(String r2, String r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.game_id = r2;
        this.cid = r3;
        this.game_convene_status = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportGameConveneStatusReq) == true) goto L8;
        return false;
    L8:
        ReportGameConveneStatusReq r6 = (ReportGameConveneStatusReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L17;
        if (Internal.equals(this.cid, r6.cid) == false) goto L17;
        if (Internal.equals(this.game_convene_status, r6.game_convene_status) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.game_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.game_convene_status;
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
        r0.game_id = this.game_id;
        r0.cid = this.cid;
        r0.game_convene_status = this.game_convene_status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
