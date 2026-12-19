package ikxd.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UinfoGetUinfoByAccountRes extends AndroidMessage<UinfoGetUinfoByAccountRes, Builder> {
    public static final ProtoAdapter<UinfoGetUinfoByAccountRes> ADAPTER = null;
    public static final Parcelable.Creator<UinfoGetUinfoByAccountRes> CREATOR = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long timestamp;

    @WireField(adapter = "ikxd.uinfo.UInfoAndAccount#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UInfoAndAccount> user_info;

    public static final class Builder extends Message.Builder<UinfoGetUinfoByAccountRes, Builder> {
        public long timestamp;
        public List<UInfoAndAccount> user_info;

        public Builder() {
            this.user_info = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UinfoGetUinfoByAccountRes build() {
            return new UinfoGetUinfoByAccountRes(this.user_info, Long.valueOf(this.timestamp), super.buildUnknownFields());
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder user_info(List<UInfoAndAccount> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UinfoGetUinfoByAccountRes> r0 = ProtoAdapter.newMessageAdapter(UinfoGetUinfoByAccountRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TIMESTAMP = 0L;
    }

    public UinfoGetUinfoByAccountRes(List<UInfoAndAccount> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UinfoGetUinfoByAccountRes(List<UInfoAndAccount> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.user_info = Internal.immutableCopyOf("user_info", r2);
        this.timestamp = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UinfoGetUinfoByAccountRes) == true) goto L8;
        return false;
    L8:
        UinfoGetUinfoByAccountRes r6 = (UinfoGetUinfoByAccountRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.user_info.equals(r6.user_info) == false) goto L15;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.user_info.hashCode()) * 37;
        Long r2 = this.timestamp;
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
        r0.user_info = Internal.copyOf(this.user_info);
        r0.timestamp = this.timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
