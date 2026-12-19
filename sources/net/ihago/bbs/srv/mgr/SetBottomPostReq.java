package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SetBottomPostReq extends AndroidMessage<SetBottomPostReq, Builder> {
    public static final ProtoAdapter<SetBottomPostReq> ADAPTER = null;
    public static final Parcelable.Creator<SetBottomPostReq> CREATOR = null;
    public static final Integer DEFAULT_BOTTOM_TYPE = null;
    public static final Integer DEFAULT_OP_TYPE = null;
    public static final String DEFAULT_POST_ID = "";
    public static final Boolean DEFAULT_SET_INVISIBLE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer bottom_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer op_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String post_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean set_invisible;

    public static final class Builder extends Message.Builder<SetBottomPostReq, Builder> {
        public int bottom_type;
        public int op_type;
        public String post_id;
        public boolean set_invisible;

        public Builder() {
        }

        public Builder bottom_type(Integer r1) {
            this.bottom_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetBottomPostReq build() {
            return new SetBottomPostReq(this.post_id, Boolean.valueOf(this.set_invisible), Integer.valueOf(this.bottom_type), Integer.valueOf(this.op_type), super.buildUnknownFields());
        }

        public Builder op_type(Integer r1) {
            this.op_type = r1.intValue();
            return this;
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }

        public Builder set_invisible(Boolean r1) {
            this.set_invisible = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetBottomPostReq> r0 = ProtoAdapter.newMessageAdapter(SetBottomPostReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SET_INVISIBLE = Boolean.FALSE;
        DEFAULT_BOTTOM_TYPE = 0;
        DEFAULT_OP_TYPE = 0;
    }

    public SetBottomPostReq(String r7, Boolean r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SetBottomPostReq(String r2, Boolean r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.post_id = r2;
        this.set_invisible = r3;
        this.bottom_type = r4;
        this.op_type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetBottomPostReq) == true) goto L8;
        return false;
    L8:
        SetBottomPostReq r6 = (SetBottomPostReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L19;
        if (Internal.equals(this.set_invisible, r6.set_invisible) == false) goto L19;
        if (Internal.equals(this.bottom_type, r6.bottom_type) == false) goto L19;
        if (Internal.equals(this.op_type, r6.op_type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.post_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.set_invisible;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.bottom_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.op_type;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.post_id = this.post_id;
        r0.set_invisible = this.set_invisible.booleanValue();
        r0.bottom_type = this.bottom_type.intValue();
        r0.op_type = this.op_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
