package ikxd.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UinfoUpdateAvatarReq extends AndroidMessage<UinfoUpdateAvatarReq, Builder> {
    public static final ProtoAdapter<UinfoUpdateAvatarReq> ADAPTER = null;
    public static final Parcelable.Creator<UinfoUpdateAvatarReq> CREATOR = null;
    public static final String DEFAULT_AVATAR_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String avatar_url;

    public static final class Builder extends Message.Builder<UinfoUpdateAvatarReq, Builder> {
        public String avatar_url;

        public Builder() {
        }

        public Builder avatar_url(String r1) {
            this.avatar_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UinfoUpdateAvatarReq build() {
            return new UinfoUpdateAvatarReq(this.avatar_url, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<UinfoUpdateAvatarReq> r0 = ProtoAdapter.newMessageAdapter(UinfoUpdateAvatarReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UinfoUpdateAvatarReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public UinfoUpdateAvatarReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.avatar_url = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UinfoUpdateAvatarReq) == true) goto L8;
        return false;
    L8:
        UinfoUpdateAvatarReq r6 = (UinfoUpdateAvatarReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.avatar_url, r6.avatar_url) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.avatar_url;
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
        r0.avatar_url = this.avatar_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
