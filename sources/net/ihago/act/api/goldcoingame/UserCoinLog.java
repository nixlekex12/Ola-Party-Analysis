package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UserCoinLog extends AndroidMessage<UserCoinLog, Builder> {
    public static final ProtoAdapter<UserCoinLog> ADAPTER = null;
    public static final Parcelable.Creator<UserCoinLog> CREATOR = null;
    public static final Integer DEFAULT_AMOUNT = null;
    public static final String DEFAULT_DETAILS = "";
    public static final Long DEFAULT_TIME = null;
    public static final String DEFAULT_TXT = "";
    public static final UserCoinLogType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String txt;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.UserCoinLogType#ADAPTER", tag = 1)
    public final UserCoinLogType type;

    public static final class Builder extends Message.Builder<UserCoinLog, Builder> {
        private int _type_value;
        public int amount;
        public String details;
        public long time;
        public String txt;
        public UserCoinLogType type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        public Builder amount(Integer r1) {
            this.amount = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserCoinLog build() {
            return new UserCoinLog(this.type, this._type_value, Integer.valueOf(this.amount), Long.valueOf(this.time), this.details, this.txt, super.buildUnknownFields());
        }

        public Builder details(String r1) {
            this.details = r1;
            return this;
        }

        public Builder time(Long r3) {
            this.time = r3.longValue();
            return this;
        }

        public Builder txt(String r1) {
            this.txt = r1;
            return this;
        }

        public Builder type(UserCoinLogType r2) {
            this.type = r2;
            if (r2 == UserCoinLogType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<UserCoinLog> r0 = ProtoAdapter.newMessageAdapter(UserCoinLog.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = UserCoinLogType.kLogInit;
        DEFAULT_AMOUNT = 0;
        DEFAULT_TIME = 0L;
    }

    public UserCoinLog(UserCoinLogType r9, int r10, Integer r11, Long r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public UserCoinLog(UserCoinLogType r2, int r3, Integer r4, Long r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
        this.amount = r4;
        this.time = r5;
        this.details = r6;
        this.txt = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserCoinLog) == true) goto L8;
        return false;
    L8:
        UserCoinLog r6 = (UserCoinLog) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L23;
        if (Internal.equals(this.amount, r6.amount) == false) goto L23;
        if (Internal.equals(this.time, r6.time) == false) goto L23;
        if (Internal.equals(this.details, r6.details) == false) goto L23;
        if (Internal.equals(this.txt, r6.txt) == false) goto L23;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        UserCoinLogType r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._type_value) * 37;
        Integer r6 = this.amount;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.details;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.txt;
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
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.amount = this.amount.intValue();
        r0.time = this.time.longValue();
        r0.details = this.details;
        r0.txt = this.txt;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
