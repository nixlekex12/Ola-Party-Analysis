package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchByNearbyRequest extends AndroidMessage<MatchByNearbyRequest, Builder> {
    public static final ProtoAdapter<MatchByNearbyRequest> ADAPTER = null;
    public static final Parcelable.Creator<MatchByNearbyRequest> CREATOR = null;
    public static final Long DEFAULT_SELECT_SEX = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long select_sex;

    public static final class Builder extends Message.Builder<MatchByNearbyRequest, Builder> {
        public long select_sex;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchByNearbyRequest build() {
            return new MatchByNearbyRequest(Long.valueOf(this.select_sex), super.buildUnknownFields());
        }

        public Builder select_sex(Long r3) {
            this.select_sex = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MatchByNearbyRequest> r0 = ProtoAdapter.newMessageAdapter(MatchByNearbyRequest.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SELECT_SEX = 0L;
    }

    public MatchByNearbyRequest(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public MatchByNearbyRequest(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.select_sex = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchByNearbyRequest) == true) goto L8;
        return false;
    L8:
        MatchByNearbyRequest r6 = (MatchByNearbyRequest) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.select_sex, r6.select_sex) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.select_sex;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.select_sex = this.select_sex.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
