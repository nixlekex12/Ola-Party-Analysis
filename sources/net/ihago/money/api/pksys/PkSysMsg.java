package net.ihago.money.api.pksys;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PkSysMsg extends AndroidMessage<PkSysMsg, Builder> {
    public static final ProtoAdapter<PkSysMsg> ADAPTER = null;
    public static final Parcelable.Creator<PkSysMsg> CREATOR = null;
    public static final Long DEFAULT_MY_POWER = null;
    public static final Long DEFAULT_OTHER_POWER = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long my_power;

    @WireField(adapter = "net.ihago.money.api.pksys.BcLv#ADAPTER", tag = 10)
    public final BcLv my_stage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long other_power;

    @WireField(adapter = "net.ihago.money.api.pksys.BcLv#ADAPTER", tag = 12)
    public final BcLv other_stage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<PkSysMsg, Builder> {
        public Header header;
        public long my_power;
        public BcLv my_stage;
        public long other_power;
        public BcLv other_stage;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PkSysMsg build() {
            return new PkSysMsg(this.header, Integer.valueOf(this.uri), this.my_stage, this.other_stage, Long.valueOf(this.my_power), Long.valueOf(this.other_power), super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder my_power(Long r3) {
            this.my_power = r3.longValue();
            return this;
        }

        public Builder my_stage(BcLv r1) {
            this.my_stage = r1;
            return this;
        }

        public Builder other_power(Long r3) {
            this.other_power = r3.longValue();
            return this;
        }

        public Builder other_stage(BcLv r1) {
            this.other_stage = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    public static final enum LvUri extends Enum<LvUri> implements WireEnum {
        private static final /* synthetic */ LvUri[] $VALUES = null;
        public static final ProtoAdapter<LvUri> ADAPTER = null;
        public static final LvUri Lv = null;
        public static final LvUri Medal = null;
        public static final LvUri None = null;
        public static final LvUri PkRes = null;
        public static final LvUri UNRECOGNIZED = null;
        private final int value;

        static {
            LvUri r0 = new LvUri("None", 0, 0);
            None = r0;
            LvUri r1 = new LvUri("Lv", 1, 1);
            Lv = r1;
            LvUri r3 = new LvUri("Medal", 2, 2);
            Medal = r3;
            LvUri r5 = new LvUri("PkRes", 3, 3);
            PkRes = r5;
            LvUri r7 = new LvUri("UNRECOGNIZED", 4, -1);
            UNRECOGNIZED = r7;
            $VALUES = new LvUri[]{r0, r1, r3, r5, r7};
            ADAPTER = ProtoAdapter.newEnumAdapter(LvUri.class);
        }

        private LvUri(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static LvUri fromValue(int r1) {
            if (r1 == 0) goto L18;
            if (r1 == 1) goto L16;
            if (r1 == 2) goto L14;
            if (r1 == 3) goto L12;
            return UNRECOGNIZED;
        L12:
            return PkRes;
        L14:
            return Medal;
        L16:
            return Lv;
        L18:
            return None;
        }

        public static LvUri valueOf(String r1) {
            return (LvUri) Enum.valueOf(LvUri.class, r1);
        }

        public static LvUri[] values() {
            return (LvUri[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<PkSysMsg> r0 = ProtoAdapter.newMessageAdapter(PkSysMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
        DEFAULT_MY_POWER = 0L;
        DEFAULT_OTHER_POWER = 0L;
    }

    public PkSysMsg(Header r9, Integer r10, BcLv r11, BcLv r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public PkSysMsg(Header r2, Integer r3, BcLv r4, BcLv r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.header = r2;
        this.uri = r3;
        this.my_stage = r4;
        this.other_stage = r5;
        this.my_power = r6;
        this.other_power = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PkSysMsg) == true) goto L8;
        return false;
    L8:
        PkSysMsg r6 = (PkSysMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (Internal.equals(this.my_stage, r6.my_stage) == false) goto L23;
        if (Internal.equals(this.other_stage, r6.other_stage) == false) goto L23;
        if (Internal.equals(this.my_power, r6.my_power) == false) goto L23;
        if (Internal.equals(this.other_power, r6.other_power) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        BcLv r9 = this.my_stage;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        BcLv r12 = this.other_stage;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.my_power;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.other_power;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.my_stage = this.my_stage;
        r0.other_stage = this.other_stage;
        r0.my_power = this.my_power.longValue();
        r0.other_power = this.other_power.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
