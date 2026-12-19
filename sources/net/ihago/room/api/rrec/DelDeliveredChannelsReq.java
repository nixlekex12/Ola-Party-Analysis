package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DelDeliveredChannelsReq extends AndroidMessage<DelDeliveredChannelsReq, Builder> {
    public static final ProtoAdapter<DelDeliveredChannelsReq> ADAPTER = null;
    public static final Parcelable.Creator<DelDeliveredChannelsReq> CREATOR = null;
    public static final String DEFAULT_IMPORTED_AT = "";
    public static final Boolean DEFAULT_IS_SHORT_CID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String imported_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_short_cid;

    public static final class Builder extends Message.Builder<DelDeliveredChannelsReq, Builder> {
        public List<String> ids;
        public String imported_at;
        public boolean is_short_cid;

        public Builder() {
            this.ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DelDeliveredChannelsReq build() {
            return new DelDeliveredChannelsReq(this.ids, Boolean.valueOf(this.is_short_cid), this.imported_at, super.buildUnknownFields());
        }

        public Builder ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.ids = r1;
            return this;
        }

        public Builder imported_at(String r1) {
            this.imported_at = r1;
            return this;
        }

        public Builder is_short_cid(Boolean r1) {
            this.is_short_cid = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DelDeliveredChannelsReq> r0 = ProtoAdapter.newMessageAdapter(DelDeliveredChannelsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_SHORT_CID = Boolean.FALSE;
    }

    public DelDeliveredChannelsReq(List<String> r2, Boolean r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public DelDeliveredChannelsReq(List<String> r2, Boolean r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.ids = Internal.immutableCopyOf("ids", r2);
        this.is_short_cid = r3;
        this.imported_at = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DelDeliveredChannelsReq) == true) goto L8;
        return false;
    L8:
        DelDeliveredChannelsReq r6 = (DelDeliveredChannelsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.ids.equals(r6.ids) == false) goto L17;
        if (Internal.equals(this.is_short_cid, r6.is_short_cid) == false) goto L17;
        if (Internal.equals(this.imported_at, r6.imported_at) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.ids.hashCode()) * 37;
        Boolean r2 = this.is_short_cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.imported_at;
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
        r0.ids = Internal.copyOf(this.ids);
        r0.is_short_cid = this.is_short_cid.booleanValue();
        r0.imported_at = this.imported_at;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
