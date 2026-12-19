package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class RejectMatchInviteReq extends AndroidMessage<RejectMatchInviteReq, Builder> {
    public static final ProtoAdapter<RejectMatchInviteReq> ADAPTER = null;
    public static final Parcelable.Creator<RejectMatchInviteReq> CREATOR = null;
    public static final String DEFAULT_INVITE_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String invite_id;

    public static final class Builder extends Message.Builder<RejectMatchInviteReq, Builder> {
        public String invite_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RejectMatchInviteReq build() {
            return new RejectMatchInviteReq(this.invite_id, super.buildUnknownFields());
        }

        public Builder invite_id(String r1) {
            this.invite_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RejectMatchInviteReq> r0 = ProtoAdapter.newMessageAdapter(RejectMatchInviteReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RejectMatchInviteReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public RejectMatchInviteReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.invite_id = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RejectMatchInviteReq) == true) goto L8;
        return false;
    L8:
        RejectMatchInviteReq r6 = (RejectMatchInviteReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.invite_id, r6.invite_id) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.invite_id;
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
        r0.invite_id = this.invite_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
