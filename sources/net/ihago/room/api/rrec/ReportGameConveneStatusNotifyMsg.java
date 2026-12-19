package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportGameConveneStatusNotifyMsg extends AndroidMessage<ReportGameConveneStatusNotifyMsg, Builder> {
    public static final ProtoAdapter<ReportGameConveneStatusNotifyMsg> ADAPTER = null;
    public static final Parcelable.Creator<ReportGameConveneStatusNotifyMsg> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer status;

    public static final class Builder extends Message.Builder<ReportGameConveneStatusNotifyMsg, Builder> {
        public String game_id;
        public int status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportGameConveneStatusNotifyMsg build() {
            return new ReportGameConveneStatusNotifyMsg(this.game_id, Integer.valueOf(this.status), super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ReportGameConveneStatusNotifyMsg> r0 = ProtoAdapter.newMessageAdapter(ReportGameConveneStatusNotifyMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0;
    }

    public ReportGameConveneStatusNotifyMsg(String r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ReportGameConveneStatusNotifyMsg(String r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.game_id = r2;
        this.status = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportGameConveneStatusNotifyMsg) == true) goto L8;
        return false;
    L8:
        ReportGameConveneStatusNotifyMsg r6 = (ReportGameConveneStatusNotifyMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L15;
        if (Internal.equals(this.status, r6.status) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.game_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.status;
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
        r0.game_id = this.game_id;
        r0.status = this.status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
