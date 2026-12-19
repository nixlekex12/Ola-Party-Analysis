package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ConveneInfo extends AndroidMessage<ConveneInfo, Builder> {
    public static final ProtoAdapter<ConveneInfo> ADAPTER = null;
    public static final Parcelable.Creator<ConveneInfo> CREATOR = null;
    public static final Boolean DEFAULT_PREFER = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameInfo#ADAPTER", tag = 1)
    public final GameInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean prefer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long timestamp;

    public static final class Builder extends Message.Builder<ConveneInfo, Builder> {
        public GameInfo info;
        public boolean prefer;
        public long timestamp;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ConveneInfo build() {
            return new ConveneInfo(this.info, Long.valueOf(this.timestamp), Boolean.valueOf(this.prefer), super.buildUnknownFields());
        }

        public Builder info(GameInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder prefer(Boolean r1) {
            this.prefer = r1.booleanValue();
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ConveneInfo> r0 = ProtoAdapter.newMessageAdapter(ConveneInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TIMESTAMP = 0L;
        DEFAULT_PREFER = Boolean.FALSE;
    }

    public ConveneInfo(GameInfo r2, Long r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ConveneInfo(GameInfo r2, Long r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.info = r2;
        this.timestamp = r3;
        this.prefer = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ConveneInfo) == true) goto L8;
        return false;
    L8:
        ConveneInfo r6 = (ConveneInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.info, r6.info) == false) goto L17;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L17;
        if (Internal.equals(this.prefer, r6.prefer) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        GameInfo r2 = this.info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.timestamp;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.prefer;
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
        r0.info = this.info;
        r0.timestamp = this.timestamp.longValue();
        r0.prefer = this.prefer.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
