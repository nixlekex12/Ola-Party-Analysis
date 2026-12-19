package net.ihago.room.srv.micqueue;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetAutomaticOnMicReq extends AndroidMessage<SetAutomaticOnMicReq, Builder> {
    public static final ProtoAdapter<SetAutomaticOnMicReq> ADAPTER = null;
    public static final Parcelable.Creator<SetAutomaticOnMicReq> CREATOR = null;
    public static final Boolean DEFAULT_ISFORBID = null;
    public static final Integer DEFAULT_PLUGIN_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean isForbid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer plugin_type;

    public static final class Builder extends Message.Builder<SetAutomaticOnMicReq, Builder> {
        public boolean isForbid;
        public int plugin_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetAutomaticOnMicReq build() {
            return new SetAutomaticOnMicReq(Boolean.valueOf(this.isForbid), Integer.valueOf(this.plugin_type), super.buildUnknownFields());
        }

        public Builder isForbid(Boolean r1) {
            this.isForbid = r1.booleanValue();
            return this;
        }

        public Builder plugin_type(Integer r1) {
            this.plugin_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetAutomaticOnMicReq> r0 = ProtoAdapter.newMessageAdapter(SetAutomaticOnMicReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ISFORBID = Boolean.FALSE;
        DEFAULT_PLUGIN_TYPE = 0;
    }

    public SetAutomaticOnMicReq(Boolean r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SetAutomaticOnMicReq(Boolean r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.isForbid = r2;
        this.plugin_type = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetAutomaticOnMicReq) == true) goto L8;
        return false;
    L8:
        SetAutomaticOnMicReq r6 = (SetAutomaticOnMicReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.isForbid, r6.isForbid) == false) goto L15;
        if (Internal.equals(this.plugin_type, r6.plugin_type) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.isForbid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.plugin_type;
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
        r0.isForbid = this.isForbid.booleanValue();
        r0.plugin_type = this.plugin_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
