package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BitRateUrl extends AndroidMessage<BitRateUrl, Builder> {
    public static final ProtoAdapter<BitRateUrl> ADAPTER = null;
    public static final Parcelable.Creator<BitRateUrl> CREATOR = null;
    public static final Long DEFAULT_BITRATE = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long bitrate;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url;

    public static final class Builder extends Message.Builder<BitRateUrl, Builder> {
        public long bitrate;
        public String url;

        public Builder() {
        }

        public Builder bitrate(Long r3) {
            this.bitrate = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BitRateUrl build() {
            return new BitRateUrl(Long.valueOf(this.bitrate), this.url, super.buildUnknownFields());
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BitRateUrl> r0 = ProtoAdapter.newMessageAdapter(BitRateUrl.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BITRATE = 0L;
    }

    public BitRateUrl(Long r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BitRateUrl(Long r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.bitrate = r2;
        this.url = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BitRateUrl) == true) goto L8;
        return false;
    L8:
        BitRateUrl r6 = (BitRateUrl) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.bitrate, r6.bitrate) == false) goto L15;
        if (Internal.equals(this.url, r6.url) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.bitrate;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url;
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
        r0.bitrate = this.bitrate.longValue();
        r0.url = this.url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
