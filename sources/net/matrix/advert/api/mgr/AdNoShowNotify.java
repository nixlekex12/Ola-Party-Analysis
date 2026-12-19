package net.matrix.advert.api.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AdNoShowNotify extends AndroidMessage<AdNoShowNotify, Builder> {
    public static final ProtoAdapter<AdNoShowNotify> ADAPTER = null;
    public static final Parcelable.Creator<AdNoShowNotify> CREATOR = null;
    public static final Long DEFAULT_EXPIRED_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long expired_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> location_ids;

    public static final class Builder extends Message.Builder<AdNoShowNotify, Builder> {
        public long expired_time;
        public List<Long> location_ids;

        public Builder() {
            this.location_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AdNoShowNotify build() {
            return new AdNoShowNotify(this.location_ids, Long.valueOf(this.expired_time), super.buildUnknownFields());
        }

        public Builder expired_time(Long r3) {
            this.expired_time = r3.longValue();
            return this;
        }

        public Builder location_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.location_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AdNoShowNotify> r0 = ProtoAdapter.newMessageAdapter(AdNoShowNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPIRED_TIME = 0L;
    }

    public AdNoShowNotify(List<Long> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public AdNoShowNotify(List<Long> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.location_ids = Internal.immutableCopyOf("location_ids", r2);
        this.expired_time = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdNoShowNotify) == true) goto L8;
        return false;
    L8:
        AdNoShowNotify r6 = (AdNoShowNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.location_ids.equals(r6.location_ids) == false) goto L15;
        if (Internal.equals(this.expired_time, r6.expired_time) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.location_ids.hashCode()) * 37;
        Long r2 = this.expired_time;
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
        r0.location_ids = Internal.copyOf(this.location_ids);
        r0.expired_time = this.expired_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
