package net.ihago.money.api.roomnotify;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomMsg extends AndroidMessage<RoomMsg, Builder> {
    public static final ProtoAdapter<RoomMsg> ADAPTER = null;
    public static final Parcelable.Creator<RoomMsg> CREATOR = null;
    public static final Integer DEFAULT_EXPAND = null;
    public static final Integer DEFAULT_JUMP_TYPE = null;
    public static final String DEFAULT_SOURCE = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer expand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer jump_type;

    @WireField(adapter = "net.ihago.money.api.roomnotify.RoomMsgTypeNormal#ADAPTER", tag = 11)
    public final RoomMsgTypeNormal normal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer type;

    public static final class Builder extends Message.Builder<RoomMsg, Builder> {
        public int expand;
        public int jump_type;
        public RoomMsgTypeNormal normal;
        public String source;
        public int type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomMsg build() {
            return new RoomMsg(this.source, Integer.valueOf(this.type), Integer.valueOf(this.jump_type), Integer.valueOf(this.expand), this.normal, super.buildUnknownFields());
        }

        public Builder expand(Integer r1) {
            this.expand = r1.intValue();
            return this;
        }

        public Builder jump_type(Integer r1) {
            this.jump_type = r1.intValue();
            return this;
        }

        public Builder normal(RoomMsgTypeNormal r1) {
            this.normal = r1;
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomMsg> r0 = ProtoAdapter.newMessageAdapter(RoomMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_JUMP_TYPE = 0;
        DEFAULT_EXPAND = 0;
    }

    public RoomMsg(String r8, Integer r9, Integer r10, Integer r11, RoomMsgTypeNormal r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public RoomMsg(String r2, Integer r3, Integer r4, Integer r5, RoomMsgTypeNormal r6, ByteString r7) {
        super(ADAPTER, r7);
        this.source = r2;
        this.type = r3;
        this.jump_type = r4;
        this.expand = r5;
        this.normal = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomMsg) == true) goto L8;
        return false;
    L8:
        RoomMsg r6 = (RoomMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.source, r6.source) == false) goto L21;
        if (Internal.equals(this.type, r6.type) == false) goto L21;
        if (Internal.equals(this.jump_type, r6.jump_type) == false) goto L21;
        if (Internal.equals(this.expand, r6.expand) == false) goto L21;
        if (Internal.equals(this.normal, r6.normal) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.source;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.jump_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.expand;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        RoomMsgTypeNormal r15 = this.normal;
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
        r0.source = this.source;
        r0.type = this.type.intValue();
        r0.jump_type = this.jump_type.intValue();
        r0.expand = this.expand.intValue();
        r0.normal = this.normal;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
