package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyCreateTogetherReq extends AndroidMessage<FamilyCreateTogetherReq, Builder> {
    public static final ProtoAdapter<FamilyCreateTogetherReq> ADAPTER = null;
    public static final Parcelable.Creator<FamilyCreateTogetherReq> CREATOR = null;
    public static final Integer DEFAULT_FIRST_TYPE = null;
    public static final Boolean DEFAULT_IS_PRIVATE = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_SECOND_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer first_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_private;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer second_type;

    public static final class Builder extends Message.Builder<FamilyCreateTogetherReq, Builder> {
        public int first_type;
        public boolean is_private;
        public String name;
        public int second_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyCreateTogetherReq build() {
            return new FamilyCreateTogetherReq(Boolean.valueOf(this.is_private), this.name, Integer.valueOf(this.first_type), Integer.valueOf(this.second_type), super.buildUnknownFields());
        }

        public Builder first_type(Integer r1) {
            this.first_type = r1.intValue();
            return this;
        }

        public Builder is_private(Boolean r1) {
            this.is_private = r1.booleanValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder second_type(Integer r1) {
            this.second_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyCreateTogetherReq> r0 = ProtoAdapter.newMessageAdapter(FamilyCreateTogetherReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_PRIVATE = Boolean.FALSE;
        DEFAULT_FIRST_TYPE = 0;
        DEFAULT_SECOND_TYPE = 0;
    }

    public FamilyCreateTogetherReq(Boolean r7, String r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FamilyCreateTogetherReq(Boolean r2, String r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.is_private = r2;
        this.name = r3;
        this.first_type = r4;
        this.second_type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyCreateTogetherReq) == true) goto L8;
        return false;
    L8:
        FamilyCreateTogetherReq r6 = (FamilyCreateTogetherReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.is_private, r6.is_private) == false) goto L19;
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (Internal.equals(this.first_type, r6.first_type) == false) goto L19;
        if (Internal.equals(this.second_type, r6.second_type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_private;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.first_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.second_type;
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
        r0.is_private = this.is_private.booleanValue();
        r0.name = this.name;
        r0.first_type = this.first_type.intValue();
        r0.second_type = this.second_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
