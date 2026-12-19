package net.ihago.room.api.relationchainrrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DeeplinkInfo extends AndroidMessage<DeeplinkInfo, Builder> {
    public static final ProtoAdapter<DeeplinkInfo> ADAPTER = null;
    public static final Parcelable.Creator<DeeplinkInfo> CREATOR = null;
    public static final Long DEFAULT_AD_ID = null;
    public static final String DEFAULT_AD_NAME = "";
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long ad_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String ad_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    public static final class Builder extends Message.Builder<DeeplinkInfo, Builder> {
        public long ad_id;
        public String ad_name;
        public String url;

        public Builder() {
        }

        public Builder ad_id(Long r3) {
            this.ad_id = r3.longValue();
            return this;
        }

        public Builder ad_name(String r1) {
            this.ad_name = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DeeplinkInfo build() {
            return new DeeplinkInfo(Long.valueOf(this.ad_id), this.ad_name, this.url, super.buildUnknownFields());
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DeeplinkInfo> r0 = ProtoAdapter.newMessageAdapter(DeeplinkInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AD_ID = 0L;
    }

    public DeeplinkInfo(Long r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public DeeplinkInfo(Long r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.ad_id = r2;
        this.ad_name = r3;
        this.url = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeeplinkInfo) == true) goto L8;
        return false;
    L8:
        DeeplinkInfo r6 = (DeeplinkInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.ad_id, r6.ad_id) == false) goto L17;
        if (Internal.equals(this.ad_name, r6.ad_name) == false) goto L17;
        if (Internal.equals(this.url, r6.url) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.ad_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.ad_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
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
        r0.ad_id = this.ad_id.longValue();
        r0.ad_name = this.ad_name;
        r0.url = this.url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
