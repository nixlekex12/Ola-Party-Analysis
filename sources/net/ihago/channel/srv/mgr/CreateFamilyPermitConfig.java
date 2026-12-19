package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CreateFamilyPermitConfig extends AndroidMessage<CreateFamilyPermitConfig, Builder> {
    public static final ProtoAdapter<CreateFamilyPermitConfig> ADAPTER = null;
    public static final Parcelable.Creator<CreateFamilyPermitConfig> CREATOR = null;
    public static final Long DEFAULT_USER_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_level;

    public static final class Builder extends Message.Builder<CreateFamilyPermitConfig, Builder> {
        public long user_level;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateFamilyPermitConfig build() {
            return new CreateFamilyPermitConfig(Long.valueOf(this.user_level), super.buildUnknownFields());
        }

        public Builder user_level(Long r3) {
            this.user_level = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CreateFamilyPermitConfig> r0 = ProtoAdapter.newMessageAdapter(CreateFamilyPermitConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_USER_LEVEL = 0L;
    }

    public CreateFamilyPermitConfig(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public CreateFamilyPermitConfig(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.user_level = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateFamilyPermitConfig) == true) goto L8;
        return false;
    L8:
        CreateFamilyPermitConfig r6 = (CreateFamilyPermitConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.user_level, r6.user_level) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.user_level;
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
        r0.user_level = this.user_level.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
