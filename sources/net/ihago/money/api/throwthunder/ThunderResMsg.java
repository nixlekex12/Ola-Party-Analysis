package net.ihago.money.api.throwthunder;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThunderResMsg extends AndroidMessage<ThunderResMsg, Builder> {
    public static final ProtoAdapter<ThunderResMsg> ADAPTER = null;
    public static final Parcelable.Creator<ThunderResMsg> CREATOR = null;
    public static final Boolean DEFAULT_IS_RUN = null;
    public static final Boolean DEFAULT_IS_STAND_UP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_run;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_stand_up;

    public static final class Builder extends Message.Builder<ThunderResMsg, Builder> {
        public UserInfo info;
        public boolean is_run;
        public boolean is_stand_up;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThunderResMsg build() {
            return new ThunderResMsg(this.info, Boolean.valueOf(this.is_stand_up), Boolean.valueOf(this.is_run), super.buildUnknownFields());
        }

        public Builder info(UserInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder is_run(Boolean r1) {
            this.is_run = r1.booleanValue();
            return this;
        }

        public Builder is_stand_up(Boolean r1) {
            this.is_stand_up = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ThunderResMsg> r0 = ProtoAdapter.newMessageAdapter(ThunderResMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_STAND_UP = r1;
        DEFAULT_IS_RUN = r1;
    }

    public ThunderResMsg(UserInfo r2, Boolean r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ThunderResMsg(UserInfo r2, Boolean r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.info = r2;
        this.is_stand_up = r3;
        this.is_run = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThunderResMsg) == true) goto L8;
        return false;
    L8:
        ThunderResMsg r6 = (ThunderResMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.info, r6.info) == false) goto L17;
        if (Internal.equals(this.is_stand_up, r6.is_stand_up) == false) goto L17;
        if (Internal.equals(this.is_run, r6.is_run) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_stand_up;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_run;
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
        r0.info = this.info;
        r0.is_stand_up = this.is_stand_up.booleanValue();
        r0.is_run = this.is_run.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
