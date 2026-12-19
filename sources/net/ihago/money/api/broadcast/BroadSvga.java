package net.ihago.money.api.broadcast;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BroadSvga extends AndroidMessage<BroadSvga, Builder> {
    public static final ProtoAdapter<BroadSvga> ADAPTER = null;
    public static final Parcelable.Creator<BroadSvga> CREATOR = null;
    public static final Long DEFAULT_SVGA_HIGHT_PERCENT = null;
    public static final String DEFAULT_SVGA_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long svga_hight_percent;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String svga_url;

    public static final class Builder extends Message.Builder<BroadSvga, Builder> {
        public long svga_hight_percent;
        public String svga_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BroadSvga build() {
            return new BroadSvga(this.svga_url, Long.valueOf(this.svga_hight_percent), super.buildUnknownFields());
        }

        public Builder svga_hight_percent(Long r3) {
            this.svga_hight_percent = r3.longValue();
            return this;
        }

        public Builder svga_url(String r1) {
            this.svga_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BroadSvga> r0 = ProtoAdapter.newMessageAdapter(BroadSvga.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SVGA_HIGHT_PERCENT = 0L;
    }

    public BroadSvga(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BroadSvga(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.svga_url = r2;
        this.svga_hight_percent = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BroadSvga) == true) goto L8;
        return false;
    L8:
        BroadSvga r6 = (BroadSvga) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L15;
        if (Internal.equals(this.svga_hight_percent, r6.svga_hight_percent) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.svga_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.svga_hight_percent;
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
        r0.svga_url = this.svga_url;
        r0.svga_hight_percent = this.svga_hight_percent.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
