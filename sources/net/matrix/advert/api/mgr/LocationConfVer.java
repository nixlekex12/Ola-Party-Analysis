package net.matrix.advert.api.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LocationConfVer extends AndroidMessage<LocationConfVer, Builder> {
    public static final ProtoAdapter<LocationConfVer> ADAPTER = null;
    public static final Parcelable.Creator<LocationConfVer> CREATOR = null;
    public static final Long DEFAULT_LOCATION_ID = null;
    public static final String DEFAULT_STR_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long location_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String str_version;

    public static final class Builder extends Message.Builder<LocationConfVer, Builder> {
        public long location_id;
        public String str_version;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LocationConfVer build() {
            return new LocationConfVer(Long.valueOf(this.location_id), this.str_version, super.buildUnknownFields());
        }

        public Builder location_id(Long r3) {
            this.location_id = r3.longValue();
            return this;
        }

        public Builder str_version(String r1) {
            this.str_version = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LocationConfVer> r0 = ProtoAdapter.newMessageAdapter(LocationConfVer.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOCATION_ID = 0L;
    }

    public LocationConfVer(Long r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public LocationConfVer(Long r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.location_id = r2;
        this.str_version = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LocationConfVer) == true) goto L8;
        return false;
    L8:
        LocationConfVer r6 = (LocationConfVer) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.location_id, r6.location_id) == false) goto L15;
        if (Internal.equals(this.str_version, r6.str_version) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.location_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.str_version;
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
        r0.location_id = this.location_id.longValue();
        r0.str_version = this.str_version;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
