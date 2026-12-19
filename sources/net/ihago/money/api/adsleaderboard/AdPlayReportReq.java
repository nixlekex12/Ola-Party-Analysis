package net.ihago.money.api.adsleaderboard;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AdPlayReportReq extends AndroidMessage<AdPlayReportReq, Builder> {
    public static final ProtoAdapter<AdPlayReportReq> ADAPTER = null;
    public static final Parcelable.Creator<AdPlayReportReq> CREATOR = null;
    public static final String DEFAULT_AD_ID = "";
    public static final String DEFAULT_AD_TYPE = "";
    public static final String DEFAULT_LOCATION_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String ad_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String ad_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String location_id;

    public static final class Builder extends Message.Builder<AdPlayReportReq, Builder> {
        public String ad_id;
        public String ad_type;
        public String location_id;

        public Builder() {
        }

        public Builder ad_id(String r1) {
            this.ad_id = r1;
            return this;
        }

        public Builder ad_type(String r1) {
            this.ad_type = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AdPlayReportReq build() {
            return new AdPlayReportReq(this.ad_type, this.ad_id, this.location_id, super.buildUnknownFields());
        }

        public Builder location_id(String r1) {
            this.location_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AdPlayReportReq> r0 = ProtoAdapter.newMessageAdapter(AdPlayReportReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AdPlayReportReq(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AdPlayReportReq(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.ad_type = r2;
        this.ad_id = r3;
        this.location_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdPlayReportReq) == true) goto L8;
        return false;
    L8:
        AdPlayReportReq r6 = (AdPlayReportReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.ad_type, r6.ad_type) == false) goto L17;
        if (Internal.equals(this.ad_id, r6.ad_id) == false) goto L17;
        if (Internal.equals(this.location_id, r6.location_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.ad_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.ad_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.location_id;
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
        r0.ad_type = this.ad_type;
        r0.ad_id = this.ad_id;
        r0.location_id = this.location_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
