package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GuidanceInfo extends AndroidMessage<GuidanceInfo, Builder> {
    public static final ProtoAdapter<GuidanceInfo> ADAPTER = null;
    public static final Parcelable.Creator<GuidanceInfo> CREATOR = null;
    public static final Integer DEFAULT_GUIDANCE_TYPE = null;
    public static final Long DEFAULT_PARAM = null;
    public static final Integer DEFAULT_RANK = null;
    public static final Integer DEFAULT_RANK_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer guidance_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long param;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer rank_type;

    public static final class Builder extends Message.Builder<GuidanceInfo, Builder> {
        public int guidance_type;
        public long param;
        public int rank;
        public int rank_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GuidanceInfo build() {
            return new GuidanceInfo(Integer.valueOf(this.guidance_type), Integer.valueOf(this.rank_type), Integer.valueOf(this.rank), Long.valueOf(this.param), super.buildUnknownFields());
        }

        public Builder guidance_type(Integer r1) {
            this.guidance_type = r1.intValue();
            return this;
        }

        public Builder param(Long r3) {
            this.param = r3.longValue();
            return this;
        }

        public Builder rank(Integer r1) {
            this.rank = r1.intValue();
            return this;
        }

        public Builder rank_type(Integer r1) {
            this.rank_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GuidanceInfo> r0 = ProtoAdapter.newMessageAdapter(GuidanceInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GUIDANCE_TYPE = 0;
        DEFAULT_RANK_TYPE = 0;
        DEFAULT_RANK = 0;
        DEFAULT_PARAM = 0L;
    }

    public GuidanceInfo(Integer r7, Integer r8, Integer r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GuidanceInfo(Integer r2, Integer r3, Integer r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.guidance_type = r2;
        this.rank_type = r3;
        this.rank = r4;
        this.param = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GuidanceInfo) == true) goto L8;
        return false;
    L8:
        GuidanceInfo r6 = (GuidanceInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.guidance_type, r6.guidance_type) == false) goto L19;
        if (Internal.equals(this.rank_type, r6.rank_type) == false) goto L19;
        if (Internal.equals(this.rank, r6.rank) == false) goto L19;
        if (Internal.equals(this.param, r6.param) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.guidance_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.rank_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.rank;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.param;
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
        r0.guidance_type = this.guidance_type.intValue();
        r0.rank_type = this.rank_type.intValue();
        r0.rank = this.rank.intValue();
        r0.param = this.param.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
