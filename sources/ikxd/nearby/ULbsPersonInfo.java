package ikxd.nearby;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ULbsPersonInfo extends AndroidMessage<ULbsPersonInfo, Builder> {
    public static final ProtoAdapter<ULbsPersonInfo> ADAPTER = null;
    public static final Parcelable.Creator<ULbsPersonInfo> CREATOR = null;
    public static final Float DEFAULT_DIST = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float dist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<ULbsPersonInfo, Builder> {
        public float dist;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ULbsPersonInfo build() {
            return new ULbsPersonInfo(Float.valueOf(this.dist), Long.valueOf(this.uid), super.buildUnknownFields());
        }

        public Builder dist(Float r1) {
            this.dist = r1.floatValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ULbsPersonInfo> r0 = ProtoAdapter.newMessageAdapter(ULbsPersonInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DIST = Float.valueOf(0.0f);
        DEFAULT_UID = 0L;
    }

    public ULbsPersonInfo(Float r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ULbsPersonInfo(Float r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.dist = r2;
        this.uid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ULbsPersonInfo) == true) goto L8;
        return false;
    L8:
        ULbsPersonInfo r6 = (ULbsPersonInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.dist, r6.dist) == false) goto L15;
        if (Internal.equals(this.uid, r6.uid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Float r2 = this.dist;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.dist = this.dist.floatValue();
        r0.uid = this.uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
