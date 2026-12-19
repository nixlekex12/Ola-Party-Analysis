package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class VerRange extends AndroidMessage<VerRange, Builder> {
    public static final ProtoAdapter<VerRange> ADAPTER = null;
    public static final Parcelable.Creator<VerRange> CREATOR = null;
    public static final String DEFAULT_MAX = "";
    public static final String DEFAULT_MIN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String min;

    public static final class Builder extends Message.Builder<VerRange, Builder> {
        public String max;
        public String min;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public VerRange build() {
            return new VerRange(this.min, this.max, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder max(String r1) {
            this.max = r1;
            return this;
        }

        public Builder min(String r1) {
            this.min = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<VerRange> r0 = ProtoAdapter.newMessageAdapter(VerRange.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public VerRange(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public VerRange(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.min = r2;
        this.max = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof VerRange) == true) goto L8;
        return false;
    L8:
        VerRange r6 = (VerRange) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.min, r6.min) == false) goto L15;
        if (Internal.equals(this.max, r6.max) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.min;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.max;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.min = this.min;
        r0.max = this.max;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
