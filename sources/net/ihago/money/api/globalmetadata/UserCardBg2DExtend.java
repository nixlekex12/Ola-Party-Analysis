package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserCardBg2DExtend extends AndroidMessage<UserCardBg2DExtend, Builder> {
    public static final ProtoAdapter<UserCardBg2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<UserCardBg2DExtend> CREATOR = null;
    public static final String DEFAULT_BG_URL_BODY = "";
    public static final String DEFAULT_BG_URL_HEAD = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String bg_url_body;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String bg_url_head;

    public static final class Builder extends Message.Builder<UserCardBg2DExtend, Builder> {
        public String bg_url_body;
        public String bg_url_head;

        public Builder() {
        }

        public Builder bg_url_body(String r1) {
            this.bg_url_body = r1;
            return this;
        }

        public Builder bg_url_head(String r1) {
            this.bg_url_head = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserCardBg2DExtend build() {
            return new UserCardBg2DExtend(this.bg_url_head, this.bg_url_body, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<UserCardBg2DExtend> r0 = ProtoAdapter.newMessageAdapter(UserCardBg2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UserCardBg2DExtend(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UserCardBg2DExtend(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.bg_url_head = r2;
        this.bg_url_body = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserCardBg2DExtend) == true) goto L8;
        return false;
    L8:
        UserCardBg2DExtend r6 = (UserCardBg2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.bg_url_head, r6.bg_url_head) == false) goto L15;
        if (Internal.equals(this.bg_url_body, r6.bg_url_body) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.bg_url_head;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.bg_url_body;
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
        r0.bg_url_head = this.bg_url_head;
        r0.bg_url_body = this.bg_url_body;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
