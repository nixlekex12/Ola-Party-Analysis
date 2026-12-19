package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GrantedFreeEasyGiftNotify extends AndroidMessage<GrantedFreeEasyGiftNotify, Builder> {
    public static final ProtoAdapter<GrantedFreeEasyGiftNotify> ADAPTER = null;
    public static final Parcelable.Creator<GrantedFreeEasyGiftNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> gift_ids;

    public static final class Builder extends Message.Builder<GrantedFreeEasyGiftNotify, Builder> {
        public List<Long> gift_ids;

        public Builder() {
            this.gift_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GrantedFreeEasyGiftNotify build() {
            return new GrantedFreeEasyGiftNotify(this.gift_ids, super.buildUnknownFields());
        }

        public Builder gift_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.gift_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GrantedFreeEasyGiftNotify> r0 = ProtoAdapter.newMessageAdapter(GrantedFreeEasyGiftNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GrantedFreeEasyGiftNotify(List<Long> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GrantedFreeEasyGiftNotify(List<Long> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.gift_ids = Internal.immutableCopyOf("gift_ids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GrantedFreeEasyGiftNotify) == true) goto L8;
        return false;
    L8:
        GrantedFreeEasyGiftNotify r6 = (GrantedFreeEasyGiftNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.gift_ids.equals(r6.gift_ids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.gift_ids.hashCode();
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
        r0.gift_ids = Internal.copyOf(this.gift_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
