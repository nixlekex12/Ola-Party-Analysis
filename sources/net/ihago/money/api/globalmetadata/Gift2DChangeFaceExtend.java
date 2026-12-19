package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Gift2DChangeFaceExtend extends AndroidMessage<Gift2DChangeFaceExtend, Builder> {
    public static final ProtoAdapter<Gift2DChangeFaceExtend> ADAPTER = null;
    public static final Parcelable.Creator<Gift2DChangeFaceExtend> CREATOR = null;
    public static final Long DEFAULT_DURATION_SECONDS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long duration_seconds;

    public static final class Builder extends Message.Builder<Gift2DChangeFaceExtend, Builder> {
        public long duration_seconds;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Gift2DChangeFaceExtend build() {
            return new Gift2DChangeFaceExtend(Long.valueOf(this.duration_seconds), super.buildUnknownFields());
        }

        public Builder duration_seconds(Long r3) {
            this.duration_seconds = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Gift2DChangeFaceExtend> r0 = ProtoAdapter.newMessageAdapter(Gift2DChangeFaceExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DURATION_SECONDS = 0L;
    }

    public Gift2DChangeFaceExtend(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public Gift2DChangeFaceExtend(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.duration_seconds = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Gift2DChangeFaceExtend) == true) goto L8;
        return false;
    L8:
        Gift2DChangeFaceExtend r6 = (Gift2DChangeFaceExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.duration_seconds, r6.duration_seconds) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.duration_seconds;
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
        r0.duration_seconds = this.duration_seconds.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
