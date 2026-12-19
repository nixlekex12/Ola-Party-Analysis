package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RequirementInfo extends AndroidMessage<RequirementInfo, Builder> {
    public static final ProtoAdapter<RequirementInfo> ADAPTER = null;
    public static final Parcelable.Creator<RequirementInfo> CREATOR = null;
    public static final Long DEFAULT_CURRENT = null;
    public static final Long DEFAULT_LIMIT = null;
    public static final Integer DEFAULT_REQUIREMENT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long current;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer requirement_type;

    public static final class Builder extends Message.Builder<RequirementInfo, Builder> {
        public long current;
        public long limit;
        public int requirement_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RequirementInfo build() {
            return new RequirementInfo(Integer.valueOf(this.requirement_type), Long.valueOf(this.limit), Long.valueOf(this.current), super.buildUnknownFields());
        }

        public Builder current(Long r3) {
            this.current = r3.longValue();
            return this;
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        public Builder requirement_type(Integer r1) {
            this.requirement_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RequirementInfo> r0 = ProtoAdapter.newMessageAdapter(RequirementInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REQUIREMENT_TYPE = 0;
        DEFAULT_LIMIT = 0L;
        DEFAULT_CURRENT = 0L;
    }

    public RequirementInfo(Integer r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RequirementInfo(Integer r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.requirement_type = r2;
        this.limit = r3;
        this.current = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RequirementInfo) == true) goto L8;
        return false;
    L8:
        RequirementInfo r6 = (RequirementInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.requirement_type, r6.requirement_type) == false) goto L17;
        if (Internal.equals(this.limit, r6.limit) == false) goto L17;
        if (Internal.equals(this.current, r6.current) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.requirement_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.limit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.current;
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
        r0.requirement_type = this.requirement_type.intValue();
        r0.limit = this.limit.longValue();
        r0.current = this.current.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
