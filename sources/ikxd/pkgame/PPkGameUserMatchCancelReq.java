package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameUserMatchCancelReq extends AndroidMessage<PPkGameUserMatchCancelReq, Builder> {
    public static final ProtoAdapter<PPkGameUserMatchCancelReq> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameUserMatchCancelReq> CREATOR = null;
    public static final Long DEFAULT_TRIGGER_EVENT = null;
    public static final Long DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long trigger_event;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long type;

    public static final class Builder extends Message.Builder<PPkGameUserMatchCancelReq, Builder> {
        public long trigger_event;
        public long type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPkGameUserMatchCancelReq build() {
            return new PPkGameUserMatchCancelReq(Long.valueOf(this.type), Long.valueOf(this.trigger_event), super.buildUnknownFields());
        }

        public Builder trigger_event(Long r3) {
            this.trigger_event = r3.longValue();
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameUserMatchCancelReq> r0 = ProtoAdapter.newMessageAdapter(PPkGameUserMatchCancelReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0L;
        DEFAULT_TRIGGER_EVENT = 0L;
    }

    public PPkGameUserMatchCancelReq(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PPkGameUserMatchCancelReq(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.type = r2;
        this.trigger_event = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameUserMatchCancelReq) == true) goto L8;
        return false;
    L8:
        PPkGameUserMatchCancelReq r6 = (PPkGameUserMatchCancelReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L15;
        if (Internal.equals(this.trigger_event, r6.trigger_event) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.trigger_event;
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
        r0.type = this.type.longValue();
        r0.trigger_event = this.trigger_event.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
