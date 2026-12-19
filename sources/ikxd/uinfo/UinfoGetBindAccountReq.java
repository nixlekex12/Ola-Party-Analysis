package ikxd.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UinfoGetBindAccountReq extends AndroidMessage<UinfoGetBindAccountReq, Builder> {
    public static final ProtoAdapter<UinfoGetBindAccountReq> ADAPTER = null;
    public static final Parcelable.Creator<UinfoGetBindAccountReq> CREATOR = null;
    public static final String DEFAULT_ACCOUNT_TYPE = "";
    public static final String DEFAULT_BIND_ACCOUNT = "";
    public static final String DEFAULT_OWNER_ACCOUNT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String account_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String bind_account;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String owner_account;

    public static final class Builder extends Message.Builder<UinfoGetBindAccountReq, Builder> {
        public String account_type;
        public String bind_account;
        public String owner_account;

        public Builder() {
        }

        public Builder account_type(String r1) {
            this.account_type = r1;
            return this;
        }

        public Builder bind_account(String r1) {
            this.bind_account = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UinfoGetBindAccountReq build() {
            return new UinfoGetBindAccountReq(this.owner_account, this.bind_account, this.account_type, super.buildUnknownFields());
        }

        public Builder owner_account(String r1) {
            this.owner_account = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UinfoGetBindAccountReq> r0 = ProtoAdapter.newMessageAdapter(UinfoGetBindAccountReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UinfoGetBindAccountReq(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UinfoGetBindAccountReq(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.owner_account = r2;
        this.bind_account = r3;
        this.account_type = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UinfoGetBindAccountReq) == true) goto L8;
        return false;
    L8:
        UinfoGetBindAccountReq r6 = (UinfoGetBindAccountReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.owner_account, r6.owner_account) == false) goto L17;
        if (Internal.equals(this.bind_account, r6.bind_account) == false) goto L17;
        if (Internal.equals(this.account_type, r6.account_type) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.owner_account;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.bind_account;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.account_type;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.owner_account = this.owner_account;
        r0.bind_account = this.bind_account;
        r0.account_type = this.account_type;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
