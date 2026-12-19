package net.ihago.rec.srv.usertag;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserTagEnum extends AndroidMessage<UserTagEnum, Builder> {
    public static final ProtoAdapter<UserTagEnum> ADAPTER = null;
    public static final Parcelable.Creator<UserTagEnum> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Map<Long, String> usertag_enum_inner;

    public static final class Builder extends Message.Builder<UserTagEnum, Builder> {
        public Map<Long, String> usertag_enum_inner;

        public Builder() {
            this.usertag_enum_inner = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserTagEnum build() {
            return new UserTagEnum(this.usertag_enum_inner, super.buildUnknownFields());
        }

        public Builder usertag_enum_inner(Map<Long, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.usertag_enum_inner = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UserTagEnum> r0 = ProtoAdapter.newMessageAdapter(UserTagEnum.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UserTagEnum(Map<Long, String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public UserTagEnum(Map<Long, String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.usertag_enum_inner = Internal.immutableCopyOf("usertag_enum_inner", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserTagEnum) == true) goto L8;
        return false;
    L8:
        UserTagEnum r6 = (UserTagEnum) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.usertag_enum_inner.equals(r6.usertag_enum_inner) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.usertag_enum_inner.hashCode();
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
        r0.usertag_enum_inner = Internal.copyOf(this.usertag_enum_inner);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
