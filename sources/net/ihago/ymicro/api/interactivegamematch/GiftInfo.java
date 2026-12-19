package net.ihago.ymicro.api.interactivegamematch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftInfo extends AndroidMessage<GiftInfo, Builder> {
    public static final ProtoAdapter<GiftInfo> ADAPTER = null;
    public static final Parcelable.Creator<GiftInfo> CREATOR = null;
    public static final Long DEFAULT_GIFT_ID = null;
    public static final Integer DEFAULT_GRADE = null;
    public static final Boolean DEFAULT_IS_CONVENIENT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long gift_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer grade;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_convenient;

    public static final class Builder extends Message.Builder<GiftInfo, Builder> {
        public long gift_id;
        public int grade;
        public boolean is_convenient;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftInfo build() {
            return new GiftInfo(Long.valueOf(this.gift_id), Integer.valueOf(this.grade), Boolean.valueOf(this.is_convenient), super.buildUnknownFields());
        }

        public Builder gift_id(Long r3) {
            this.gift_id = r3.longValue();
            return this;
        }

        public Builder grade(Integer r1) {
            this.grade = r1.intValue();
            return this;
        }

        public Builder is_convenient(Boolean r1) {
            this.is_convenient = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftInfo> r0 = ProtoAdapter.newMessageAdapter(GiftInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_ID = 0L;
        DEFAULT_GRADE = 0;
        DEFAULT_IS_CONVENIENT = Boolean.FALSE;
    }

    public GiftInfo(Long r2, Integer r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GiftInfo(Long r2, Integer r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.gift_id = r2;
        this.grade = r3;
        this.is_convenient = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftInfo) == true) goto L8;
        return false;
    L8:
        GiftInfo r6 = (GiftInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L17;
        if (Internal.equals(this.grade, r6.grade) == false) goto L17;
        if (Internal.equals(this.is_convenient, r6.is_convenient) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.gift_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.grade;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_convenient;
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
        r0.gift_id = this.gift_id.longValue();
        r0.grade = this.grade.intValue();
        r0.is_convenient = this.is_convenient.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
