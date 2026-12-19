package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyPrivilege extends AndroidMessage<FamilyPrivilege, Builder> {
    public static final ProtoAdapter<FamilyPrivilege> ADAPTER = null;
    public static final Parcelable.Creator<FamilyPrivilege> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final Boolean DEFAULT_HAVE = null;
    public static final String DEFAULT_LABEL = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean have;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    public static final class Builder extends Message.Builder<FamilyPrivilege, Builder> {
        public long amount;
        public boolean have;
        public String label;
        public int type;

        public Builder() {
        }

        public Builder amount(Long r3) {
            this.amount = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyPrivilege build() {
            return new FamilyPrivilege(Integer.valueOf(this.type), Long.valueOf(this.amount), this.label, Boolean.valueOf(this.have), super.buildUnknownFields());
        }

        public Builder have(Boolean r1) {
            this.have = r1.booleanValue();
            return this;
        }

        public Builder label(String r1) {
            this.label = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyPrivilege> r0 = ProtoAdapter.newMessageAdapter(FamilyPrivilege.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_AMOUNT = 0L;
        DEFAULT_HAVE = Boolean.FALSE;
    }

    public FamilyPrivilege(Integer r7, Long r8, String r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FamilyPrivilege(Integer r2, Long r3, String r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.type = r2;
        this.amount = r3;
        this.label = r4;
        this.have = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyPrivilege) == true) goto L8;
        return false;
    L8:
        FamilyPrivilege r6 = (FamilyPrivilege) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        if (Internal.equals(this.amount, r6.amount) == false) goto L19;
        if (Internal.equals(this.label, r6.label) == false) goto L19;
        if (Internal.equals(this.have, r6.have) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.amount;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.label;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.have;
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
        r0.type = this.type.intValue();
        r0.amount = this.amount.longValue();
        r0.label = this.label;
        r0.have = this.have.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
