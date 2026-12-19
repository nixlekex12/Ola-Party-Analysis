package ikxd.cproxy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ProbeNotify extends AndroidMessage<ProbeNotify, Builder> {
    public static final ProtoAdapter<ProbeNotify> ADAPTER = null;
    public static final Parcelable.Creator<ProbeNotify> CREATOR = null;
    public static final Long DEFAULT_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long ts;

    public static final class Builder extends Message.Builder<ProbeNotify, Builder> {
        public long ts;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ProbeNotify build() {
            return new ProbeNotify(Long.valueOf(this.ts), super.buildUnknownFields());
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ProbeNotify> r0 = ProtoAdapter.newMessageAdapter(ProbeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TS = 0L;
    }

    public ProbeNotify(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public ProbeNotify(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.ts = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ProbeNotify) == true) goto L8;
        return false;
    L8:
        ProbeNotify r6 = (ProbeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.ts, r6.ts) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.ts;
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
        r0.ts = this.ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
