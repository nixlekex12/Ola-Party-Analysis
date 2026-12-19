package net.ihago.money.api.accumulate;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Reward extends AndroidMessage<Reward, Builder> {
    public static final ProtoAdapter<Reward> ADAPTER = null;
    public static final Parcelable.Creator<Reward> CREATOR = null;
    public static final Integer DEFAULT_AMOUNT = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_NAME = "";
    public static final RewardType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String name;

    @WireField(adapter = "net.ihago.money.api.accumulate.RewardType#ADAPTER", tag = 1)
    public final RewardType type;

    public static final class Builder extends Message.Builder<Reward, Builder> {
        private int _type_value;
        public int amount;
        public String icon_url;
        public int id;
        public String name;
        public RewardType type;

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
        public Reward build() {
            return new Reward(this.type, this._type_value, Integer.valueOf(this.id), Integer.valueOf(this.amount), this.name, this.icon_url, super.buildUnknownFields());
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder type(RewardType r2) {
            this.type = r2;
            if (r2 == RewardType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<Reward> r0 = ProtoAdapter.newMessageAdapter(Reward.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = RewardType.NONE;
        DEFAULT_ID = 0;
        DEFAULT_AMOUNT = 0;
    }

    public Reward(RewardType r9, int r10, Integer r11, Integer r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Reward(RewardType r2, int r3, Integer r4, Integer r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
        this.id = r4;
        this.amount = r5;
        this.name = r6;
        this.icon_url = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Reward) == true) goto L8;
        return false;
    L8:
        Reward r6 = (Reward) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L23;
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        if (Internal.equals(this.amount, r6.amount) == false) goto L23;
        if (Internal.equals(this.name, r6.name) == false) goto L23;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L23;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        RewardType r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._type_value) * 37;
        Integer r6 = this.id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.amount;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.icon_url;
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
        r0.id = this.id.intValue();
        r0.amount = this.amount.intValue();
        r0.name = this.name;
        r0.icon_url = this.icon_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
