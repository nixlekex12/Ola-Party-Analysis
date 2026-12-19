package net.ihago.base.srv.switchs;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SetUserSwitchReq extends AndroidMessage<SetUserSwitchReq, Builder> {
    public static final ProtoAdapter<SetUserSwitchReq> ADAPTER = null;
    public static final Parcelable.Creator<SetUserSwitchReq> CREATOR = null;
    public static final Long DEFAULT_BIZ_ID = null;
    public static final Long DEFAULT_STATE = null;
    public static final String DEFAULT_SWITCH_ = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long biz_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long state;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String switch_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<SetUserSwitchReq, Builder> {
        public long biz_id;
        public long state;
        public String switch_;
        public long uid;

        public Builder() {
        }

        public Builder biz_id(Long r3) {
            this.biz_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetUserSwitchReq build() {
            return new SetUserSwitchReq(Long.valueOf(this.uid), Long.valueOf(this.biz_id), this.switch_, Long.valueOf(this.state), super.buildUnknownFields());
        }

        public Builder state(Long r3) {
            this.state = r3.longValue();
            return this;
        }

        public Builder switch_(String r1) {
            this.switch_ = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetUserSwitchReq> r0 = ProtoAdapter.newMessageAdapter(SetUserSwitchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_BIZ_ID = 0L;
        DEFAULT_STATE = 0L;
    }

    public SetUserSwitchReq(Long r7, Long r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SetUserSwitchReq(Long r2, Long r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.biz_id = r3;
        this.switch_ = r4;
        this.state = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetUserSwitchReq) == true) goto L8;
        return false;
    L8:
        SetUserSwitchReq r6 = (SetUserSwitchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.biz_id, r6.biz_id) == false) goto L19;
        if (Internal.equals(this.switch_, r6.switch_) == false) goto L19;
        if (Internal.equals(this.state, r6.state) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.biz_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.switch_;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.state;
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
        r0.uid = this.uid.longValue();
        r0.biz_id = this.biz_id.longValue();
        r0.switch_ = this.switch_;
        r0.state = this.state.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
