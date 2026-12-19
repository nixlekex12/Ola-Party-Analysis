package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomBannerAttrsReq extends AndroidMessage<GetRoomBannerAttrsReq, Builder> {
    public static final ProtoAdapter<GetRoomBannerAttrsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomBannerAttrsReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 1)
    public final List<Integer> ids;

    public static final class Builder extends Message.Builder<GetRoomBannerAttrsReq, Builder> {
        public List<Integer> ids;

        public Builder() {
            this.ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomBannerAttrsReq build() {
            return new GetRoomBannerAttrsReq(this.ids, super.buildUnknownFields());
        }

        public Builder ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomBannerAttrsReq> r0 = ProtoAdapter.newMessageAdapter(GetRoomBannerAttrsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRoomBannerAttrsReq(List<Integer> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetRoomBannerAttrsReq(List<Integer> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.ids = Internal.immutableCopyOf("ids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomBannerAttrsReq) == true) goto L8;
        return false;
    L8:
        GetRoomBannerAttrsReq r6 = (GetRoomBannerAttrsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.ids.equals(r6.ids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.ids.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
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
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
