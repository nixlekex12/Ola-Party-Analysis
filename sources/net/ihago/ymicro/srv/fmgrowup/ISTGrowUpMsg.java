package net.ihago.ymicro.srv.fmgrowup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ISTGrowUpMsg extends AndroidMessage<ISTGrowUpMsg, Builder> {
    public static final ProtoAdapter<ISTGrowUpMsg> ADAPTER = null;
    public static final Parcelable.Creator<ISTGrowUpMsg> CREATOR = null;
    public static final Integer DEFAULT_MSG_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.srv.fmgrowup.MsgLevelUp#ADAPTER", tag = 2)
    public final MsgLevelUp msg_levelup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer msg_type;

    public static final class Builder extends Message.Builder<ISTGrowUpMsg, Builder> {
        public MsgLevelUp msg_levelup;
        public int msg_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ISTGrowUpMsg build() {
            return new ISTGrowUpMsg(Integer.valueOf(this.msg_type), this.msg_levelup, super.buildUnknownFields());
        }

        public Builder msg_levelup(MsgLevelUp r1) {
            this.msg_levelup = r1;
            return this;
        }

        public Builder msg_type(Integer r1) {
            this.msg_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ISTGrowUpMsg> r0 = ProtoAdapter.newMessageAdapter(ISTGrowUpMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MSG_TYPE = 0;
    }

    public ISTGrowUpMsg(Integer r2, MsgLevelUp r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ISTGrowUpMsg(Integer r2, MsgLevelUp r3, ByteString r4) {
        super(ADAPTER, r4);
        this.msg_type = r2;
        this.msg_levelup = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ISTGrowUpMsg) == true) goto L8;
        return false;
    L8:
        ISTGrowUpMsg r6 = (ISTGrowUpMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.msg_type, r6.msg_type) == false) goto L15;
        if (Internal.equals(this.msg_levelup, r6.msg_levelup) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.msg_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        MsgLevelUp r6 = this.msg_levelup;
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
        r0.msg_type = this.msg_type.intValue();
        r0.msg_levelup = this.msg_levelup;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
