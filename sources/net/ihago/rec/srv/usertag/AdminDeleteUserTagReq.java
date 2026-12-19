package net.ihago.rec.srv.usertag;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AdminDeleteUserTagReq extends AndroidMessage<AdminDeleteUserTagReq, Builder> {
    public static final ProtoAdapter<AdminDeleteUserTagReq> ADAPTER = null;
    public static final Parcelable.Creator<AdminDeleteUserTagReq> CREATOR = null;
    public static final String DEFAULT_TAG_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tag_id;

    public static final class Builder extends Message.Builder<AdminDeleteUserTagReq, Builder> {
        public String tag_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AdminDeleteUserTagReq build() {
            return new AdminDeleteUserTagReq(this.tag_id, super.buildUnknownFields());
        }

        public Builder tag_id(String r1) {
            this.tag_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AdminDeleteUserTagReq> r0 = ProtoAdapter.newMessageAdapter(AdminDeleteUserTagReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AdminDeleteUserTagReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public AdminDeleteUserTagReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.tag_id = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdminDeleteUserTagReq) == true) goto L8;
        return false;
    L8:
        AdminDeleteUserTagReq r6 = (AdminDeleteUserTagReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.tag_id, r6.tag_id) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tag_id;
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
        r0.tag_id = this.tag_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
