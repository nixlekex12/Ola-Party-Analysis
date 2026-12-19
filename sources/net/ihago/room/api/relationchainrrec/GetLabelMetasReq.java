package net.ihago.room.api.relationchainrrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class GetLabelMetasReq extends AndroidMessage<GetLabelMetasReq, Builder> {
    public static final ProtoAdapter<GetLabelMetasReq> ADAPTER = null;
    public static final Parcelable.Creator<GetLabelMetasReq> CREATOR = null;
    public static final Integer DEFAULT_LABEL_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = TJ.FLAG_FORCESSE2)
    public final Integer label_type;

    public static final class Builder extends Message.Builder<GetLabelMetasReq, Builder> {
        public int label_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLabelMetasReq build() {
            return new GetLabelMetasReq(Integer.valueOf(this.label_type), super.buildUnknownFields());
        }

        public Builder label_type(Integer r1) {
            this.label_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetLabelMetasReq> r0 = ProtoAdapter.newMessageAdapter(GetLabelMetasReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LABEL_TYPE = 0;
    }

    public GetLabelMetasReq(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetLabelMetasReq(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.label_type = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLabelMetasReq) == true) goto L8;
        return false;
    L8:
        GetLabelMetasReq r6 = (GetLabelMetasReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.label_type, r6.label_type) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.label_type;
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
        r0.label_type = this.label_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
