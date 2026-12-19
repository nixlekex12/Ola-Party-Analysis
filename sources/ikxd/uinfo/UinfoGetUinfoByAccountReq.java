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
public final class UinfoGetUinfoByAccountReq extends AndroidMessage<UinfoGetUinfoByAccountReq, Builder> {
    public static final ProtoAdapter<UinfoGetUinfoByAccountReq> ADAPTER = null;
    public static final Parcelable.Creator<UinfoGetUinfoByAccountReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> account;

    public static final class Builder extends Message.Builder<UinfoGetUinfoByAccountReq, Builder> {
        public List<String> account;

        public Builder() {
            this.account = Internal.newMutableList();
        }

        public Builder account(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.account = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UinfoGetUinfoByAccountReq build() {
            return new UinfoGetUinfoByAccountReq(this.account, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<UinfoGetUinfoByAccountReq> r0 = ProtoAdapter.newMessageAdapter(UinfoGetUinfoByAccountReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UinfoGetUinfoByAccountReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public UinfoGetUinfoByAccountReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.account = Internal.immutableCopyOf("account", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UinfoGetUinfoByAccountReq) == true) goto L8;
        return false;
    L8:
        UinfoGetUinfoByAccountReq r6 = (UinfoGetUinfoByAccountReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.account.equals(r6.account) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.account.hashCode();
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
        r0.account = Internal.copyOf(this.account);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
