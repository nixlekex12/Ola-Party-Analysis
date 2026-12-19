package net.ihago.channel.srv.innerpk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PropAction extends AndroidMessage<PropAction, Builder> {
    public static final ProtoAdapter<PropAction> ADAPTER = null;
    public static final Parcelable.Creator<PropAction> CREATOR = null;
    public static final Long DEFAULT_SECONDS = null;
    public static final Integer DEFAULT_TYPE = null;
    public static final Float DEFAULT_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
    public final Float value;

    public static final class Builder extends Message.Builder<PropAction, Builder> {
        public long seconds;
        public int type;
        public float value;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PropAction build() {
            return new PropAction(Integer.valueOf(this.type), Long.valueOf(this.seconds), Float.valueOf(this.value), super.buildUnknownFields());
        }

        public Builder seconds(Long r3) {
            this.seconds = r3.longValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder value(Float r1) {
            this.value = r1.floatValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PropAction> r0 = ProtoAdapter.newMessageAdapter(PropAction.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_SECONDS = 0L;
        DEFAULT_VALUE = Float.valueOf(0.0f);
    }

    public PropAction(Integer r2, Long r3, Float r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PropAction(Integer r2, Long r3, Float r4, ByteString r5) {
        super(ADAPTER, r5);
        this.type = r2;
        this.seconds = r3;
        this.value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PropAction) == true) goto L8;
        return false;
    L8:
        PropAction r6 = (PropAction) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L17;
        if (Internal.equals(this.seconds, r6.seconds) == false) goto L17;
        if (Internal.equals(this.value, r6.value) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.seconds;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Float r9 = this.value;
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
        r0.type = this.type.intValue();
        r0.seconds = this.seconds.longValue();
        r0.value = this.value.floatValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
