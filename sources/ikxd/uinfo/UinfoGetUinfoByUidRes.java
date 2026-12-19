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
public final class UinfoGetUinfoByUidRes extends AndroidMessage<UinfoGetUinfoByUidRes, Builder> {
    public static final ProtoAdapter<UinfoGetUinfoByUidRes> ADAPTER = null;
    public static final Parcelable.Creator<UinfoGetUinfoByUidRes> CREATOR = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.uinfo.UInfoAndAccount#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UInfoAndAccount> account;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long timestamp;

    public static final class Builder extends Message.Builder<UinfoGetUinfoByUidRes, Builder> {
        public List<UInfoAndAccount> account;
        public long timestamp;

        public Builder() {
            this.account = Internal.newMutableList();
        }

        public Builder account(List<UInfoAndAccount> r1) {
            Internal.checkElementsNotNull(r1);
            this.account = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UinfoGetUinfoByUidRes build() {
            return new UinfoGetUinfoByUidRes(this.account, Long.valueOf(this.timestamp), super.buildUnknownFields());
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UinfoGetUinfoByUidRes> r0 = ProtoAdapter.newMessageAdapter(UinfoGetUinfoByUidRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TIMESTAMP = 0L;
    }

    public UinfoGetUinfoByUidRes(List<UInfoAndAccount> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UinfoGetUinfoByUidRes(List<UInfoAndAccount> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.account = Internal.immutableCopyOf("account", r2);
        this.timestamp = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UinfoGetUinfoByUidRes) == true) goto L8;
        return false;
    L8:
        UinfoGetUinfoByUidRes r6 = (UinfoGetUinfoByUidRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.account.equals(r6.account) == false) goto L15;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.account.hashCode()) * 37;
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
        r0.account = Internal.copyOf(this.account);
        r0.timestamp = this.timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
