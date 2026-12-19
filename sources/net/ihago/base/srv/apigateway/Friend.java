package net.ihago.base.srv.apigateway;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Friend extends AndroidMessage<Friend, Builder> {
    public static final ProtoAdapter<Friend> ADAPTER = null;
    public static final Parcelable.Creator<Friend> CREATOR = null;
    public static final String DEFAULT_NICK_NAME = "";
    public static final String DEFAULT_PHONE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nick_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String phone;

    public static final class Builder extends Message.Builder<Friend, Builder> {
        public String nick_name;
        public String phone;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Friend build() {
            return new Friend(this.phone, this.nick_name, super.buildUnknownFields());
        }

        public Builder nick_name(String r1) {
            this.nick_name = r1;
            return this;
        }

        public Builder phone(String r1) {
            this.phone = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Friend> r0 = ProtoAdapter.newMessageAdapter(Friend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public Friend(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public Friend(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.phone = r2;
        this.nick_name = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Friend) == true) goto L8;
        return false;
    L8:
        Friend r6 = (Friend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.phone, r6.phone) == false) goto L15;
        if (Internal.equals(this.nick_name, r6.nick_name) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.phone;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.nick_name;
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
        r0.phone = this.phone;
        r0.nick_name = this.nick_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
