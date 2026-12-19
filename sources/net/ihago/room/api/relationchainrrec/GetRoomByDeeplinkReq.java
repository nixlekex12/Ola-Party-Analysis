package net.ihago.room.api.relationchainrrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomByDeeplinkReq extends AndroidMessage<GetRoomByDeeplinkReq, Builder> {
    public static final ProtoAdapter<GetRoomByDeeplinkReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomByDeeplinkReq> CREATOR = null;
    public static final String DEFAULT_CAMPAIGN = "";
    public static final String DEFAULT_DEEPLINK_URL = "";
    public static final String DEFAULT_GROUP = "";
    public static final String DEFAULT_MEDIA_SOURCE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String campaign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String deeplink_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String group;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String media_source;

    public static final class Builder extends Message.Builder<GetRoomByDeeplinkReq, Builder> {
        public String campaign;
        public String deeplink_url;
        public String group;
        public String media_source;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomByDeeplinkReq build() {
            return new GetRoomByDeeplinkReq(this.deeplink_url, this.media_source, this.campaign, this.group, super.buildUnknownFields());
        }

        public Builder campaign(String r1) {
            this.campaign = r1;
            return this;
        }

        public Builder deeplink_url(String r1) {
            this.deeplink_url = r1;
            return this;
        }

        public Builder group(String r1) {
            this.group = r1;
            return this;
        }

        public Builder media_source(String r1) {
            this.media_source = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomByDeeplinkReq> r0 = ProtoAdapter.newMessageAdapter(GetRoomByDeeplinkReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRoomByDeeplinkReq(String r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetRoomByDeeplinkReq(String r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.deeplink_url = r2;
        this.media_source = r3;
        this.campaign = r4;
        this.group = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomByDeeplinkReq) == true) goto L8;
        return false;
    L8:
        GetRoomByDeeplinkReq r6 = (GetRoomByDeeplinkReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.deeplink_url, r6.deeplink_url) == false) goto L19;
        if (Internal.equals(this.media_source, r6.media_source) == false) goto L19;
        if (Internal.equals(this.campaign, r6.campaign) == false) goto L19;
        if (Internal.equals(this.group, r6.group) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.deeplink_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.media_source;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.campaign;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.group;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.deeplink_url = this.deeplink_url;
        r0.media_source = this.media_source;
        r0.campaign = this.campaign;
        r0.group = this.group;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
