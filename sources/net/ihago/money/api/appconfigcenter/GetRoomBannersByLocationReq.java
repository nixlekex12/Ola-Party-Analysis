package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomBannersByLocationReq extends AndroidMessage<GetRoomBannersByLocationReq, Builder> {
    public static final ProtoAdapter<GetRoomBannersByLocationReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomBannersByLocationReq> CREATOR = null;
    public static final Integer DEFAULT_LOCATION = null;
    public static final Integer DEFAULT_TAB_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer tab_id;

    public static final class Builder extends Message.Builder<GetRoomBannersByLocationReq, Builder> {
        public int location;
        public int tab_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomBannersByLocationReq build() {
            return new GetRoomBannersByLocationReq(Integer.valueOf(this.location), Integer.valueOf(this.tab_id), super.buildUnknownFields());
        }

        public Builder location(Integer r1) {
            this.location = r1.intValue();
            return this;
        }

        public Builder tab_id(Integer r1) {
            this.tab_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomBannersByLocationReq> r0 = ProtoAdapter.newMessageAdapter(GetRoomBannersByLocationReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOCATION = 0;
        DEFAULT_TAB_ID = 0;
    }

    public GetRoomBannersByLocationReq(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetRoomBannersByLocationReq(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.location = r2;
        this.tab_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomBannersByLocationReq) == true) goto L8;
        return false;
    L8:
        GetRoomBannersByLocationReq r6 = (GetRoomBannersByLocationReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.location, r6.location) == false) goto L15;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.location;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.tab_id;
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
        r0.location = this.location.intValue();
        r0.tab_id = this.tab_id.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
