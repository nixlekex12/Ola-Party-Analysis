package ikxd.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UinfoUpdateAvatarRes extends AndroidMessage<UinfoUpdateAvatarRes, Builder> {
    public static final ProtoAdapter<UinfoUpdateAvatarRes> ADAPTER = null;
    public static final Parcelable.Creator<UinfoUpdateAvatarRes> CREATOR = null;
    public static final String DEFAULT_AVATAR_URL = "";
    public static final Long DEFAULT_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long timestamp;

    public static final class Builder extends Message.Builder<UinfoUpdateAvatarRes, Builder> {
        public String avatar_url;
        public long timestamp;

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
        public UinfoUpdateAvatarRes build() {
            return new UinfoUpdateAvatarRes(this.avatar_url, Long.valueOf(this.timestamp), super.buildUnknownFields());
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UinfoUpdateAvatarRes> r0 = ProtoAdapter.newMessageAdapter(UinfoUpdateAvatarRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TIMESTAMP = 0L;
    }

    public UinfoUpdateAvatarRes(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UinfoUpdateAvatarRes(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.avatar_url = r2;
        this.timestamp = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UinfoUpdateAvatarRes) == true) goto L8;
        return false;
    L8:
        UinfoUpdateAvatarRes r6 = (UinfoUpdateAvatarRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.avatar_url, r6.avatar_url) == false) goto L15;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.avatar_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.timestamp;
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
        r0.avatar_url = this.avatar_url;
        r0.timestamp = this.timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
