package common;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BizAction extends AndroidMessage<BizAction, Builder> {
    public static final ProtoAdapter<BizAction> ADAPTER = null;
    public static final Parcelable.Creator<BizAction> CREATOR = null;
    public static final Long DEFAULT_ACTION = null;
    public static final String DEFAULT_KEY = "";
    public static final String DEFAULT_SNAME = "";
    public static final Long DEFAULT_VALID_TIME = null;
    public static final ByteString DEFAULT_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long valid_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 4)
    public final ByteString value;

    public static final class Builder extends Message.Builder<BizAction, Builder> {
        public long action;
        public String key;
        public String sname;
        public long valid_time;
        public ByteString value;

        public Builder() {
        }

        public Builder action(Long r3) {
            this.action = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BizAction build() {
            return new BizAction(Long.valueOf(this.action), this.sname, this.key, this.value, Long.valueOf(this.valid_time), super.buildUnknownFields());
        }

        public Builder key(String r1) {
            this.key = r1;
            return this;
        }

        public Builder sname(String r1) {
            this.sname = r1;
            return this;
        }

        public Builder valid_time(Long r3) {
            this.valid_time = r3.longValue();
            return this;
        }

        public Builder value(ByteString r1) {
            this.value = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BizAction> r0 = ProtoAdapter.newMessageAdapter(BizAction.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACTION = 0L;
        DEFAULT_VALUE = ByteString.EMPTY;
        DEFAULT_VALID_TIME = 0L;
    }

    public BizAction(Long r8, String r9, String r10, ByteString r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public BizAction(Long r2, String r3, String r4, ByteString r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.action = r2;
        this.sname = r3;
        this.key = r4;
        this.value = r5;
        this.valid_time = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BizAction) == true) goto L8;
        return false;
    L8:
        BizAction r6 = (BizAction) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.action, r6.action) == false) goto L21;
        if (Internal.equals(this.sname, r6.sname) == false) goto L21;
        if (Internal.equals(this.key, r6.key) == false) goto L21;
        if (Internal.equals(this.value, r6.value) == false) goto L21;
        if (Internal.equals(this.valid_time, r6.valid_time) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.action;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.sname;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.key;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ByteString r12 = this.value;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.valid_time;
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
        r0.action = this.action.longValue();
        r0.sname = this.sname;
        r0.key = this.key;
        r0.value = this.value;
        r0.valid_time = this.valid_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
