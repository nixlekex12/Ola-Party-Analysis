package net.matrix.advert.api.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AdSource extends AndroidMessage<AdSource, Builder> {
    public static final ProtoAdapter<AdSource> ADAPTER = null;
    public static final Parcelable.Creator<AdSource> CREATOR = null;
    public static final String DEFAULT_AD_ID = "";
    public static final Integer DEFAULT_AD_PLATFORM = null;
    public static final Long DEFAULT_PRIORITY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String ad_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer ad_platform;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long priority;

    public static final class Builder extends Message.Builder<AdSource, Builder> {
        public String ad_id;
        public int ad_platform;
        public long priority;

        public Builder() {
        }

        public Builder ad_id(String r1) {
            this.ad_id = r1;
            return this;
        }

        public Builder ad_platform(Integer r1) {
            this.ad_platform = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AdSource build() {
            return new AdSource(Integer.valueOf(this.ad_platform), this.ad_id, Long.valueOf(this.priority), super.buildUnknownFields());
        }

        public Builder priority(Long r3) {
            this.priority = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AdSource> r0 = ProtoAdapter.newMessageAdapter(AdSource.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AD_PLATFORM = 0;
        DEFAULT_PRIORITY = 0L;
    }

    public AdSource(Integer r2, String r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AdSource(Integer r2, String r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.ad_platform = r2;
        this.ad_id = r3;
        this.priority = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdSource) == true) goto L8;
        return false;
    L8:
        AdSource r6 = (AdSource) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.ad_platform, r6.ad_platform) == false) goto L17;
        if (Internal.equals(this.ad_id, r6.ad_id) == false) goto L17;
        if (Internal.equals(this.priority, r6.priority) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.ad_platform;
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
        Long r9 = this.priority;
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
        r0.ad_platform = this.ad_platform.intValue();
        r0.ad_id = this.ad_id;
        r0.priority = this.priority.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
