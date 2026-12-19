package net.ihago.ymicro.srv.cpadvanced;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FriendSignMeta extends AndroidMessage<FriendSignMeta, Builder> {
    public static final ProtoAdapter<FriendSignMeta> ADAPTER = null;
    public static final Parcelable.Creator<FriendSignMeta> CREATOR = null;
    public static final Integer DEFAULT_FRIEND_SIGN_TYPE = null;
    public static final String DEFAULT_IMAGE = "";
    public static final Integer DEFAULT_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer friend_sign_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer level;

    public static final class Builder extends Message.Builder<FriendSignMeta, Builder> {
        public int friend_sign_type;
        public String image;
        public int level;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FriendSignMeta build() {
            return new FriendSignMeta(Integer.valueOf(this.friend_sign_type), Integer.valueOf(this.level), this.image, super.buildUnknownFields());
        }

        public Builder friend_sign_type(Integer r1) {
            this.friend_sign_type = r1.intValue();
            return this;
        }

        public Builder image(String r1) {
            this.image = r1;
            return this;
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FriendSignMeta> r0 = ProtoAdapter.newMessageAdapter(FriendSignMeta.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FRIEND_SIGN_TYPE = 0;
        DEFAULT_LEVEL = 0;
    }

    public FriendSignMeta(Integer r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public FriendSignMeta(Integer r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.friend_sign_type = r2;
        this.level = r3;
        this.image = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FriendSignMeta) == true) goto L8;
        return false;
    L8:
        FriendSignMeta r6 = (FriendSignMeta) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.friend_sign_type, r6.friend_sign_type) == false) goto L17;
        if (Internal.equals(this.level, r6.level) == false) goto L17;
        if (Internal.equals(this.image, r6.image) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.friend_sign_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.image;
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
        r0.friend_sign_type = this.friend_sign_type.intValue();
        r0.level = this.level.intValue();
        r0.image = this.image;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
